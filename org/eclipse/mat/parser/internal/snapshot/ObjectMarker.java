package org.eclipse.mat.parser.internal.snapshot;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Set;
import org.eclipse.mat.collect.BitField;
import org.eclipse.mat.parser.index.IIndexReader;
import org.eclipse.mat.parser.internal.Messages;
import org.eclipse.mat.parser.internal.util.IntStack;
import org.eclipse.mat.snapshot.ExcludedReferencesDescriptor;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.IObject;
import org.eclipse.mat.snapshot.model.NamedReference;
import org.eclipse.mat.util.IProgressListener;

/* loaded from: classes49.dex */
public class ObjectMarker {
    public boolean[] bits;
    public IIndexReader.IOne2ManyIndex outbound;
    public IProgressListener progressListener;
    public int[] roots;

    public class DfsThread implements Runnable {
        public CallbackRunnable _d_p;
        public int[] data = new int[10240];
        public IntStack rootsStack;
        public int size;

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                synchronized (this.rootsStack) {
                    ObjectMarker.this.progressListener.worked(1);
                    if (!ObjectMarker.this.progressListener.isCanceled()) {
                        if (this.rootsStack.size() > 0) {
                            this.data[0] = this.rootsStack.pop();
                            this.size = 1;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                while (true) {
                    int i = this.size;
                    if (i > 0) {
                        int[] iArr = this.data;
                        int i2 = i - 1;
                        this.size = i2;
                        for (int i3 : ObjectMarker.this.outbound.get(iArr[i2])) {
                            boolean[] zArr = ObjectMarker.this.bits;
                            if (!zArr[i3]) {
                                zArr[i3] = true;
                                int i4 = this.size;
                                int[] iArr2 = this.data;
                                if (i4 == iArr2.length) {
                                    int[] iArr3 = new int[iArr2.length << 1];
                                    System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
                                    this.data = iArr3;
                                }
                                int[] iArr4 = this.data;
                                int i5 = this.size;
                                this.size = i5 + 1;
                                iArr4[i5] = i3;
                            }
                        }
                    }
                }
            }
        }

        public DfsThread(IntStack intStack) {
            this.rootsStack = intStack;
        }
    }

    public int markSingleThreaded() {
        int[] iArr = new int[10240];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 : this.roots) {
            if (!this.bits[i4]) {
                if (i2 == iArr.length) {
                    int[] iArr2 = new int[iArr.length << 1];
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    iArr = iArr2;
                }
                iArr[i2] = i4;
                this.bits[i4] = true;
                i3++;
                i++;
                i2++;
            }
        }
        this.progressListener.beginTask(Messages.ObjectMarker_CalculateRetainedSize, i);
        while (i2 > 0) {
            i2--;
            int i5 = iArr[i2];
            if (i2 <= i) {
                i--;
                this.progressListener.worked(1);
                if (this.progressListener.isCanceled()) {
                    throw new IProgressListener.OperationCanceledException();
                }
            }
            for (int i6 : this.outbound.get(i5)) {
                if (!this.bits[i6]) {
                    if (i2 == iArr.length) {
                        int[] iArr3 = new int[iArr.length << 1];
                        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                        iArr = iArr3;
                    }
                    iArr[i2] = i6;
                    this.bits[i6] = true;
                    i3++;
                    i2++;
                }
            }
        }
        this.progressListener.done();
        return i3;
    }

    public void markMultiThreaded(int i) {
        IntStack intStack = new IntStack(this.roots.length);
        for (int i2 : this.roots) {
            if (!this.bits[i2]) {
                intStack.push(i2);
                this.bits[i2] = true;
            }
        }
        this.progressListener.beginTask(Messages.ObjectMarker_CalculateRetainedSize, intStack.size());
        Thread[] threadArr = new Thread[i];
        int i3 = 0;
        while (i3 < i) {
            DfsThread dfsThread = new DfsThread(intStack);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ObjectMarkerThread-");
            int i4 = i3 + 1;
            sb.append(i4);
            TransmitThread transmitThread = new TransmitThread(dfsThread, StringBuilderCache.release(sb));
            ThreadMethodProxy.start(transmitThread);
            threadArr[i3] = transmitThread;
            i3 = i4;
        }
        for (int i5 = 0; i5 < i; i5++) {
            ThreadMethodProxy.join(threadArr[i5]);
        }
        if (this.progressListener.isCanceled()) {
            return;
        }
        this.progressListener.done();
    }

    public int markSingleThreaded(ExcludedReferencesDescriptor[] excludedReferencesDescriptorArr, ISnapshot iSnapshot) {
        int i;
        BitField bitField = new BitField(iSnapshot.getSnapshotInfo().getNumberOfObjects());
        for (ExcludedReferencesDescriptor excludedReferencesDescriptor : excludedReferencesDescriptorArr) {
            for (int i2 : excludedReferencesDescriptor.getObjectIds()) {
                bitField.set(i2);
            }
        }
        int[] iArr = new int[10240];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 : this.roots) {
            if (!this.bits[i6]) {
                if (i4 == iArr.length) {
                    int[] iArr2 = new int[iArr.length << 1];
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    iArr = iArr2;
                }
                iArr[i4] = i6;
                this.bits[i6] = true;
                i5++;
                i3++;
                i4++;
            }
        }
        this.progressListener.beginTask(Messages.ObjectMarker_CalculateRetainedSize, i3);
        while (i4 > 0) {
            i4--;
            int i7 = iArr[i4];
            if (i4 <= i3) {
                i3--;
                this.progressListener.worked(1);
                if (this.progressListener.isCanceled()) {
                    throw new IProgressListener.OperationCanceledException();
                }
            }
            for (int i8 : this.outbound.get(i7)) {
                if (!this.bits[i8]) {
                    i = i4;
                    if (!refersOnlyThroughExcluded(i7, i8, excludedReferencesDescriptorArr, bitField, iSnapshot)) {
                        if (i == iArr.length) {
                            int[] iArr3 = new int[iArr.length << 1];
                            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                            iArr = iArr3;
                        }
                        i4 = i + 1;
                        iArr[i] = i8;
                        this.bits[i8] = true;
                        i5++;
                    }
                } else {
                    i = i4;
                }
                i4 = i;
            }
        }
        this.progressListener.done();
        return i5;
    }

    public ObjectMarker(int[] iArr, boolean[] zArr, IIndexReader.IOne2ManyIndex iOne2ManyIndex, IProgressListener iProgressListener) {
        this.roots = iArr;
        this.bits = zArr;
        this.outbound = iOne2ManyIndex;
        this.progressListener = iProgressListener;
    }

    private boolean refersOnlyThroughExcluded(int i, int i2, ExcludedReferencesDescriptor[] excludedReferencesDescriptorArr, BitField bitField, ISnapshot iSnapshot) {
        Set<String> fields;
        if (!bitField.get(i)) {
            return false;
        }
        IObject object = iSnapshot.getObject(i);
        int length = excludedReferencesDescriptorArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length) {
                ExcludedReferencesDescriptor excludedReferencesDescriptor = excludedReferencesDescriptorArr[i3];
                if (excludedReferencesDescriptor.contains(i)) {
                    fields = excludedReferencesDescriptor.getFields();
                    break;
                }
                i3++;
            } else {
                fields = null;
                break;
            }
        }
        if (fields == null) {
            return true;
        }
        long jMapIdToAddress = iSnapshot.mapIdToAddress(i2);
        for (NamedReference namedReference : object.getOutboundReferences()) {
            if (jMapIdToAddress == namedReference.getObjectAddress() && !fields.contains(namedReference.getName())) {
                return false;
            }
        }
        return true;
    }
}
