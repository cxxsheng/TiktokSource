package org.eclipse.mat.parser.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.collect.ArrayLong;
import org.eclipse.mat.collect.HashMapIntObject;
import org.eclipse.mat.collect.IteratorInt;
import org.eclipse.mat.parser.internal.SnapshotImpl;
import org.eclipse.mat.snapshot.model.Field;
import org.eclipse.mat.snapshot.model.GCRootInfo;
import org.eclipse.mat.snapshot.model.IInstance;
import org.eclipse.mat.snapshot.model.NamedReference;
import org.eclipse.mat.snapshot.model.ObjectReference;
import org.eclipse.mat.snapshot.model.PseudoReference;
import org.eclipse.mat.snapshot.model.ThreadToLocalReference;

/* loaded from: classes49.dex */
public class InstanceImpl extends AbstractObjectImpl implements IInstance {
    public static final long serialVersionUID = 1;
    public volatile List<Field> fields;
    public volatile Map<String, Field> name2field;

    @Override // org.eclipse.mat.snapshot.model.IInstance
    public List<Field> getFields() {
        if (this.fields == null) {
            readFully();
        }
        return this.fields;
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl, org.eclipse.mat.snapshot.model.IObject
    public long getObjectAddress() {
        try {
            long objectAddress = super.getObjectAddress();
            if (objectAddress == Long.MIN_VALUE) {
                long jMapIdToAddress = this.source.mapIdToAddress(getObjectId());
                setObjectAddress(jMapIdToAddress);
                return jMapIdToAddress;
            }
            return objectAddress;
        } catch (SnapshotException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl, org.eclipse.mat.snapshot.model.IObject
    public int getObjectId() {
        try {
            int objectId = super.getObjectId();
            if (objectId < 0) {
                int iMapAddressToId = this.source.mapAddressToId(getObjectAddress());
                setObjectId(iMapAddressToId);
                return iMapAddressToId;
            }
            return objectId;
        } catch (SnapshotException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl, org.eclipse.mat.snapshot.model.IObject
    public int getUsedHeapSize() {
        try {
            return getSnapshot().getHeapSize(getObjectId());
        } catch (SnapshotException unused) {
            return this.classInstance.getHeapSizePerInstance();
        }
    }

    public synchronized void readFully() {
        if (this.fields != null) {
            return;
        }
        try {
            InstanceImpl instanceImpl = (InstanceImpl) this.source.getHeapObjectReader().read(getObjectId(), this.source);
            setObjectAddress(instanceImpl.getObjectAddress());
            this.fields = instanceImpl.fields;
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SnapshotException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl
    public ArrayLong getReferences() {
        HashMapIntObject<XGCRootInfo[]> hashMapIntObject;
        List<Field> fields = getFields();
        ArrayLong arrayLong = new ArrayLong(fields.size() + 1);
        arrayLong.add(this.classInstance.getObjectAddress());
        HashMapIntObject<HashMapIntObject<XGCRootInfo[]>> rootsPerThread = this.source.getRootsPerThread();
        if (rootsPerThread != null && (hashMapIntObject = rootsPerThread.get(getObjectId())) != null) {
            IteratorInt iteratorIntKeys = hashMapIntObject.keys();
            while (iteratorIntKeys.hasNext()) {
                arrayLong.add(hashMapIntObject.get(iteratorIntKeys.next())[0].getObjectAddress());
            }
        }
        for (Field field : fields) {
            if (field.getValue() instanceof ObjectReference) {
                arrayLong.add(((ObjectReference) field.getValue()).getObjectAddress());
            }
        }
        return arrayLong;
    }

    @Override // org.eclipse.mat.snapshot.model.IObject
    public List<NamedReference> getOutboundReferences() {
        HashMapIntObject<XGCRootInfo[]> hashMapIntObject;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PseudoReference(this.source, this.classInstance.getObjectAddress(), "<class>"));
        HashMapIntObject<HashMapIntObject<XGCRootInfo[]>> rootsPerThread = this.source.getRootsPerThread();
        if (rootsPerThread != null && (hashMapIntObject = rootsPerThread.get(getObjectId())) != null) {
            IteratorInt iteratorIntKeys = hashMapIntObject.keys();
            while (iteratorIntKeys.hasNext()) {
                int next = iteratorIntKeys.next();
                XGCRootInfo[] xGCRootInfoArr = hashMapIntObject.get(next);
                SnapshotImpl snapshotImpl = this.source;
                long objectAddress = xGCRootInfoArr[0].getObjectAddress();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("<");
                sb.append(GCRootInfo.getTypeSetAsString(xGCRootInfoArr));
                sb.append(">");
                arrayList.add(new ThreadToLocalReference(snapshotImpl, objectAddress, StringBuilderCache.release(sb), next, xGCRootInfoArr));
            }
        }
        for (Field field : getFields()) {
            if (field.getValue() instanceof ObjectReference) {
                arrayList.add(new NamedReference(this.source, ((ObjectReference) field.getValue()).getObjectAddress(), field.getName()));
            }
        }
        return arrayList;
    }

    public void setFields(List<Field> list) {
        this.fields = list;
    }

    @Override // org.eclipse.mat.snapshot.model.IInstance
    public Field getField(String str) {
        return internalGetField(str);
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl
    public Field internalGetField(String str) {
        if (this.name2field == null) {
            List<Field> fields = getFields();
            HashMap map = new HashMap(fields.size());
            for (Field field : fields) {
                map.put(field.getName(), field);
            }
            this.name2field = map;
        }
        return this.name2field.get(str);
    }

    public InstanceImpl(int i, long j, ClassImpl classImpl, List<Field> list) {
        super(i, j, classImpl);
        this.fields = list;
    }
}
