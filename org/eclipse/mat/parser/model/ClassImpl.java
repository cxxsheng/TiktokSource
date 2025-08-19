package org.eclipse.mat.parser.model;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.collect.ArrayInt;
import org.eclipse.mat.collect.ArrayLong;
import org.eclipse.mat.parser.internal.SnapshotImpl;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.Field;
import org.eclipse.mat.snapshot.model.FieldDescriptor;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.NamedReference;
import org.eclipse.mat.snapshot.model.ObjectReference;
import org.eclipse.mat.snapshot.model.PseudoReference;
import org.eclipse.mat.util.IProgressListener;
import org.eclipse.mat.util.VoidProgressListener;

/* loaded from: classes49.dex */
public class ClassImpl extends AbstractObjectImpl implements IClass, Comparable<ClassImpl> {
    public static final long serialVersionUID = 22;
    public Serializable cacheEntry;
    public long classLoaderAddress;
    public int classLoaderId;
    public FieldDescriptor[] fields;
    public int instanceCount;
    public int instanceSize;
    public boolean isArrayType;
    public String name;
    public Field[] staticFields;
    public List<IClass> subClasses;
    public long superClassAddress;
    public int superClassId;
    public long totalSize;
    public int usedHeapSize;

    public Serializable getCacheEntry() {
        return this.cacheEntry;
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public long getClassLoaderAddress() {
        return this.classLoaderAddress;
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public int getClassLoaderId() {
        return this.classLoaderId;
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public int getHeapSizePerInstance() {
        return this.instanceSize;
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public String getName() {
        return this.name;
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public int getNumberOfObjects() {
        return this.instanceCount;
    }

    public long getSuperClassAddress() {
        return this.superClassAddress;
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public int getSuperClassId() {
        return this.superClassId;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl, org.eclipse.mat.snapshot.model.IObject
    public int getUsedHeapSize() {
        return this.usedHeapSize;
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public boolean isArrayType() {
        return this.isArrayType;
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public List<FieldDescriptor> getFieldDescriptors() {
        return Arrays.asList(this.fields);
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public List<Field> getStaticFields() {
        return Arrays.asList(this.staticFields);
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public List<IClass> getSubclasses() {
        List<IClass> list = this.subClasses;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return list;
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public boolean hasSuperClass() {
        if (this.superClassAddress != 0) {
            return true;
        }
        return false;
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public int[] getObjectIds() throws SnapshotException {
        try {
            return this.source.getIndexManager().c2objects().getObjectsOf(this.cacheEntry);
        } catch (IOException e) {
            throw new SnapshotException(e);
        }
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public ClassImpl getSuperClass() {
        try {
            if (this.superClassAddress != 0) {
                return (ClassImpl) this.source.getObject(this.superClassId);
            }
            return null;
        } catch (SnapshotException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public List<IClass> getAllSubclasses() {
        List<IClass> list = this.subClasses;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.subClasses.size() * 2);
            arrayList.addAll(this.subClasses);
            Iterator<IClass> it = this.subClasses.iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().getAllSubclasses());
            }
            return arrayList;
        }
        return new ArrayList();
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl, org.eclipse.mat.snapshot.model.IObject
    public String getTechnicalName() {
        StringBuilder sb = new StringBuilder(256);
        sb.append("class ");
        sb.append(getName());
        sb.append(" @ 0x");
        sb.append(Long.toHexString(getObjectAddress()));
        return sb.toString();
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl
    public ArrayLong getReferences() {
        ArrayLong arrayLong = new ArrayLong(this.staticFields.length);
        arrayLong.add(this.classInstance.getObjectAddress());
        long j = this.superClassAddress;
        if (j != 0) {
            arrayLong.add(j);
        }
        arrayLong.add(this.classLoaderAddress);
        int i = 0;
        while (true) {
            Field[] fieldArr = this.staticFields;
            if (i < fieldArr.length) {
                if (fieldArr[i].getValue() instanceof ObjectReference) {
                    arrayLong.add(((ObjectReference) this.staticFields[i].getValue()).getObjectAddress());
                }
                i++;
            } else {
                return arrayLong;
            }
        }
    }

    @Override // org.eclipse.mat.snapshot.model.IObject
    public List<NamedReference> getOutboundReferences() {
        LinkedList linkedList = new LinkedList();
        linkedList.add(new PseudoReference(this.source, this.classInstance.getObjectAddress(), "<class>"));
        long j = this.superClassAddress;
        if (j != 0) {
            linkedList.add(new PseudoReference(this.source, j, "<super>"));
        }
        linkedList.add(new PseudoReference(this.source, this.classLoaderAddress, "<classloader>"));
        int i = 0;
        while (true) {
            Field[] fieldArr = this.staticFields;
            if (i < fieldArr.length) {
                if (fieldArr[i].getValue() instanceof ObjectReference) {
                    ObjectReference objectReference = (ObjectReference) this.staticFields[i].getValue();
                    String name = this.staticFields[i].getName();
                    if (name.startsWith("<")) {
                        linkedList.add(new PseudoReference(this.source, objectReference.getObjectAddress(), name));
                    } else {
                        linkedList.add(new NamedReference(this.source, objectReference.getObjectAddress(), name));
                    }
                }
                i++;
            } else {
                return linkedList;
            }
        }
    }

    public void setCacheEntry(Serializable serializable) {
        this.cacheEntry = serializable;
    }

    public void setClassLoaderAddress(long j) {
        this.classLoaderAddress = j;
    }

    public void setClassLoaderIndex(int i) {
        this.classLoaderId = i;
    }

    public void setHeapSizePerInstance(int i) {
        this.instanceSize = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSuperClassIndex(int i) {
        this.superClassId = i;
    }

    public void setUsedHeapSize(int i) {
        this.usedHeapSize = i;
    }

    public void removeSubClass(ClassImpl classImpl) {
        this.subClasses.remove(classImpl);
    }

    public void addInstance(int i) {
        this.instanceCount++;
        this.totalSize += i;
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl
    public StringBuffer appendFields(StringBuffer stringBuffer) {
        super.appendFields(stringBuffer);
        stringBuffer.append(";name=");
        stringBuffer.append(getName());
        return stringBuffer;
    }

    public void removeInstance(int i) {
        this.instanceCount--;
        this.totalSize -= i;
    }

    public void addSubClass(ClassImpl classImpl) {
        if (this.subClasses == null) {
            this.subClasses = new ArrayList();
        }
        this.subClasses.add(classImpl);
    }

    @Override // java.lang.Comparable
    public int compareTo(ClassImpl classImpl) {
        long objectAddress = getObjectAddress();
        long objectAddress2 = classImpl.getObjectAddress();
        if (objectAddress > objectAddress2) {
            return 1;
        }
        if (objectAddress == objectAddress2) {
            return 0;
        }
        return -1;
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl
    public Field internalGetField(String str) {
        for (Field field : this.staticFields) {
            if (field.getName().equals(str)) {
                return field;
            }
        }
        return null;
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public boolean doesExtend(String str) {
        SnapshotImpl snapshotImpl;
        if (str.equals(this.name)) {
            return true;
        }
        if (hasSuperClass() && (snapshotImpl = this.source) != null) {
            return ((ClassImpl) snapshotImpl.getObject(this.superClassId)).doesExtend(str);
        }
        return false;
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl
    public void setSnapshot(ISnapshot iSnapshot) {
        super.setSnapshot(iSnapshot);
        for (Field field : this.staticFields) {
            if (field.getValue() instanceof ObjectReference) {
                field.setValue(new ObjectReference(iSnapshot, ((ObjectReference) field.getValue()).getObjectAddress()));
            }
        }
    }

    @Override // org.eclipse.mat.snapshot.model.IClass
    public long getRetainedHeapSizeOfObjects(boolean z, boolean z2, IProgressListener iProgressListener) {
        long heapSize = this.source.getRetainedSizeCache().get(getObjectId());
        if (heapSize <= 0 && z) {
            if (heapSize < 0 && z2) {
                return heapSize;
            }
            if (iProgressListener == null) {
                iProgressListener = new VoidProgressListener();
            }
            ArrayInt arrayInt = new ArrayInt();
            arrayInt.add(getObjectId());
            arrayInt.addAll(getObjectIds());
            if (!z2) {
                int[] retainedSet = this.source.getRetainedSet(arrayInt.toArray(), iProgressListener);
                if (iProgressListener.isCanceled()) {
                    return 0L;
                }
                heapSize = this.source.getHeapSize(retainedSet);
            } else {
                long minRetainedSize = this.source.getMinRetainedSize(arrayInt.toArray(), iProgressListener);
                if (iProgressListener.isCanceled()) {
                    return 0L;
                }
                heapSize = -minRetainedSize;
            }
            this.source.getRetainedSizeCache().put(getObjectId(), heapSize);
        }
        return heapSize;
    }

    public ClassImpl(long j, String str, long j2, long j3, Field[] fieldArr, FieldDescriptor[] fieldDescriptorArr) {
        super(-1, j, null);
        this.superClassId = -1;
        this.classLoaderId = -1;
        this.name = str;
        this.superClassAddress = j2;
        this.classLoaderAddress = j3;
        this.staticFields = fieldArr;
        this.fields = fieldDescriptorArr;
        this.instanceSize = -1;
        this.isArrayType = str.endsWith("[]");
    }
}
