package org.eclipse.mat.parser.model;

import java.util.ArrayList;
import java.util.List;
import org.eclipse.mat.collect.ArrayInt;
import org.eclipse.mat.parser.internal.SnapshotImpl;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.Field;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.IClassLoader;
import org.eclipse.mat.snapshot.registry.ClassSpecificNameResolverRegistry;
import org.eclipse.mat.util.IProgressListener;
import org.eclipse.mat.util.VoidProgressListener;

/* loaded from: classes49.dex */
public class ClassLoaderImpl extends InstanceImpl implements IClassLoader {
    public static final long serialVersionUID = 1;
    public volatile transient List<IClass> definedClasses;

    @Override // org.eclipse.mat.snapshot.model.IClassLoader
    public List<IClass> getDefinedClasses() {
        List<IClass> listDoGetDefinedClasses;
        List<IClass> list = this.definedClasses;
        if (list == null) {
            synchronized (this) {
                listDoGetDefinedClasses = doGetDefinedClasses(this.source, getObjectId());
                this.definedClasses = listDoGetDefinedClasses;
            }
            return listDoGetDefinedClasses;
        }
        return list;
    }

    @Override // org.eclipse.mat.parser.model.InstanceImpl
    public synchronized void readFully() {
        if (getObjectAddress() == 0) {
            setFields(new ArrayList());
        } else {
            super.readFully();
        }
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl, org.eclipse.mat.snapshot.model.IObject
    public String getClassSpecificName() {
        String classLoaderLabel = this.source.getClassLoaderLabel(getObjectId());
        if ("__none__".equals(classLoaderLabel) && (classLoaderLabel = ClassSpecificNameResolverRegistry.resolve(this)) != null) {
            this.source.setClassLoaderLabel(getObjectId(), classLoaderLabel);
        }
        return classLoaderLabel;
    }

    public static final List<IClass> doGetDefinedClasses(ISnapshot iSnapshot, int i) {
        ArrayList arrayList = new ArrayList();
        for (IClass iClass : iSnapshot.getClasses()) {
            if (iClass.getClassLoaderId() == i) {
                arrayList.add(iClass);
            }
        }
        return arrayList;
    }

    @Override // org.eclipse.mat.snapshot.model.IClassLoader
    public long getRetainedHeapSizeOfObjects(boolean z, boolean z2, IProgressListener iProgressListener) {
        return doGetRetainedHeapSizeOfObjects(this.source, getObjectId(), z, z2, iProgressListener);
    }

    public ClassLoaderImpl(int i, long j, ClassImpl classImpl, List<Field> list) {
        super(i, j, classImpl, list);
    }

    public static final long doGetRetainedHeapSizeOfObjects(ISnapshot iSnapshot, int i, boolean z, boolean z2, IProgressListener iProgressListener) {
        SnapshotImpl snapshotImpl = (SnapshotImpl) iSnapshot;
        long heapSize = snapshotImpl.getRetainedSizeCache().get(i);
        if (heapSize <= 0 && z) {
            if (heapSize < 0 && z2) {
                return heapSize;
            }
            if (iProgressListener == null) {
                iProgressListener = new VoidProgressListener();
            }
            ArrayInt arrayInt = new ArrayInt();
            arrayInt.add(i);
            for (IClass iClass : doGetDefinedClasses(iSnapshot, i)) {
                arrayInt.add(iClass.getObjectId());
                arrayInt.addAll(iClass.getObjectIds());
            }
            if (!z2) {
                int[] retainedSet = iSnapshot.getRetainedSet(arrayInt.toArray(), iProgressListener);
                if (iProgressListener.isCanceled()) {
                    return 0L;
                }
                heapSize = iSnapshot.getHeapSize(retainedSet);
            } else {
                long minRetainedSize = iSnapshot.getMinRetainedSize(arrayInt.toArray(), iProgressListener);
                if (iProgressListener.isCanceled()) {
                    return 0L;
                }
                heapSize = -minRetainedSize;
            }
            snapshotImpl.getRetainedSizeCache().put(i, heapSize);
        }
        return heapSize;
    }
}
