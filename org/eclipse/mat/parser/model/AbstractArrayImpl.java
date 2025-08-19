package org.eclipse.mat.parser.model;

import org.eclipse.mat.snapshot.model.IArray;

/* loaded from: classes49.dex */
public abstract class AbstractArrayImpl extends AbstractObjectImpl implements IArray {
    public static final long serialVersionUID = 2;
    public Object info;
    public int length;

    public Object getInfo() {
        return this.info;
    }

    @Override // org.eclipse.mat.snapshot.model.IArray
    public int getLength() {
        return this.length;
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl, org.eclipse.mat.snapshot.model.IObject
    public String getTechnicalName() {
        StringBuilder sb = new StringBuilder(256);
        String name = getClazz().getName();
        int iIndexOf = name.indexOf(91);
        if (iIndexOf < 0) {
            sb.append(name);
        } else {
            int i = iIndexOf + 1;
            sb.append(name.subSequence(0, i));
            sb.append(getLength());
            sb.append(name.substring(i));
        }
        sb.append(" @ 0x");
        sb.append(Long.toHexString(getObjectAddress()));
        return sb.toString();
    }

    public void setInfo(Object obj) {
        this.info = obj;
    }

    public void setLength(int i) {
        this.length = i;
    }

    @Override // org.eclipse.mat.parser.model.AbstractObjectImpl
    public StringBuffer appendFields(StringBuffer stringBuffer) {
        super.appendFields(stringBuffer);
        stringBuffer.append(";length=");
        stringBuffer.append(this.length);
        return stringBuffer;
    }

    public AbstractArrayImpl(int i, long j, ClassImpl classImpl, int i2) {
        super(i, j, classImpl);
        this.length = i2;
    }
}
