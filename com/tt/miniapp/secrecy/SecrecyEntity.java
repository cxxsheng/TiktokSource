package com.tt.miniapp.secrecy;

/* loaded from: classes4.dex */
public class SecrecyEntity {
    public int type;

    public int hashCode() {
        return this.type;
    }

    public SecrecyEntity(int i) {
        this.type = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && this.type == ((SecrecyEntity) obj).type) {
            return true;
        }
        return false;
    }
}
