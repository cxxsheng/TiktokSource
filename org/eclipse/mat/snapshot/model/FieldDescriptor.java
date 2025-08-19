package org.eclipse.mat.snapshot.model;

import java.io.Serializable;

/* loaded from: classes49.dex */
public class FieldDescriptor implements Serializable {
    public static final long serialVersionUID = 2;
    public String name;
    public int type;

    public String getName() {
        return this.name;
    }

    public int getType() {
        return this.type;
    }

    public String getVerboseSignature() {
        int i = this.type;
        if (i == 2) {
            return "ref";
        }
        String str = IPrimitiveArray.TYPE[i];
        return str.substring(0, str.length() - 2);
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public FieldDescriptor(String str, int i) {
        this.name = str;
        this.type = i;
    }
}
