package com.bytedance.android.livesdkapi.model;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class PlayerNameValuePair implements Cloneable, Serializable {
    public static final long serialVersionUID = -6437800749411518984L;
    public final String name;
    public final String value;

    public int hashCode1(int i, int i2) {
        return (i * 37) + i2;
    }

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public Object clone() {
        return super.clone();
    }

    public int hashCode() {
        return hashCode2(hashCode2(17, this.name), this.value);
    }

    public String toString() {
        if (this.value == null) {
            return this.name;
        }
        StringBuilder sb = new StringBuilder(this.name.length() + 1 + this.value.length());
        sb.append(this.name);
        sb.append("=");
        sb.append(this.value);
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerNameValuePair)) {
            return false;
        }
        PlayerNameValuePair playerNameValuePair = (PlayerNameValuePair) obj;
        if (this.name.equals(playerNameValuePair.name) && innerEquals(this.value, playerNameValuePair.value)) {
            return true;
        }
        return false;
    }

    public int hashCode2(int i, Object obj) {
        int iHashCode;
        if (obj != null) {
            iHashCode = obj.hashCode();
        } else {
            iHashCode = 0;
        }
        return hashCode1(i, iHashCode);
    }

    public boolean innerEquals(Object obj, Object obj2) {
        if (obj == null) {
            if (obj2 == null) {
                return true;
            }
            return false;
        }
        return obj.equals(obj2);
    }

    public PlayerNameValuePair(String str, String str2) {
        if (str != null) {
            this.name = str;
            this.value = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }
}
