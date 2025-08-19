package org.eclipse.mat.parser.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.collect.ArrayLong;
import org.eclipse.mat.parser.internal.Messages;
import org.eclipse.mat.snapshot.model.Field;
import org.eclipse.mat.snapshot.model.IObjectArray;
import org.eclipse.mat.snapshot.model.NamedReference;
import org.eclipse.mat.snapshot.model.ObjectReference;
import org.eclipse.mat.snapshot.model.PseudoReference;
import org.eclipse.mat.util.MessageUtil;

/* loaded from: classes49.dex */
public class ObjectArrayImpl extends AbstractArrayImpl implements IObjectArray {
    public static final long serialVersionUID = 2;

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl, org.eclipse.mat.snapshot.model.IObject
    public int getUsedHeapSize() {
        try {
            return getSnapshot().getHeapSize(getObjectId());
        } catch (SnapshotException unused) {
            return doGetUsedHeapSize(this.classInstance, this.length);
        }
    }

    @Override // org.eclipse.mat.snapshot.model.IObjectArray
    public long[] getReferenceArray() {
        try {
            return this.source.getHeapObjectReader().readObjectArrayContent(this, 0, getLength());
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SnapshotException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl
    public ArrayLong getReferences() {
        ArrayLong arrayLong = new ArrayLong(getLength() + 1);
        arrayLong.add(this.classInstance.getObjectAddress());
        for (long j : getReferenceArray()) {
            if (j != 0) {
                arrayLong.add(j);
            }
        }
        return arrayLong;
    }

    @Override // org.eclipse.mat.snapshot.model.IObject
    public List<NamedReference> getOutboundReferences() {
        ArrayList arrayList = new ArrayList(getLength() + 1);
        arrayList.add(new PseudoReference(this.source, this.classInstance.getObjectAddress(), "<class>"));
        long[] referenceArray = getReferenceArray();
        for (int i = 0; i < referenceArray.length; i++) {
            if (referenceArray[i] != 0) {
                arrayList.add(new NamedReference(this.source, referenceArray[i], "[" + i + ']'));
            }
        }
        return arrayList;
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl
    public Field internalGetField(String str) throws NumberFormatException {
        if (str.charAt(0) == '[' && str.charAt(str.length() - 1) == ']') {
            try {
                int i = Integer.parseInt(str.substring(1, str.length() - 1));
                if (i >= 0 && i <= this.length) {
                    return new Field(str, 2, new ObjectReference(this.source, this.source.getHeapObjectReader().readObjectArrayContent(this, i, 1)[0]));
                }
                throw new IndexOutOfBoundsException(MessageUtil.format(Messages.ObjectArrayImpl_forArray, Integer.valueOf(i), getTechnicalName()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (SnapshotException e2) {
                throw new RuntimeException(e2);
            }
        }
        return null;
    }

    public static int doGetUsedHeapSize(ClassImpl classImpl, int i) {
        return AbstractObjectImpl.alignUpTo8((classImpl.getHeapSizePerInstance() * 2) + 4 + (i * classImpl.getHeapSizePerInstance()));
    }

    @Override // org.eclipse.mat.snapshot.model.IObjectArray
    public long[] getReferenceArray(int i, int i2) {
        try {
            return this.source.getHeapObjectReader().readObjectArrayContent(this, i, i2);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SnapshotException e2) {
            throw new RuntimeException(e2);
        }
    }

    public ObjectArrayImpl(int i, long j, ClassImpl classImpl, int i2) {
        super(i, j, classImpl, i2);
    }
}
