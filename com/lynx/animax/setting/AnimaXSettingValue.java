package com.lynx.animax.setting;

import X.C1783330wOm;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes30.dex */
public final class AnimaXSettingValue {
    public final String LIZ;
    public final Collection<String> LIZIZ;
    public final SettingType LIZJ;

    public enum SettingType {
        STRING,
        COLLECTION,
        BOOLEAN,
        LONG,
        DOUBLE
    }

    public final Collection<String> LIZ() {
        if (this.LIZJ == SettingType.COLLECTION) {
            return this.LIZIZ;
        }
        return Collections.emptyList();
    }

    public final String LIZIZ() {
        if (this.LIZJ == SettingType.STRING) {
            return this.LIZ;
        }
        return "";
    }

    public final boolean LIZJ() {
        if (this.LIZJ == SettingType.COLLECTION) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (this.LIZJ == SettingType.STRING) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{type=");
        sb.append(this.LIZJ.name());
        sb.append(", value=");
        int i = C1783330wOm.LIZ[this.LIZJ.ordinal()];
        String str = "";
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            sb.append("");
                        } else {
                            sb.append((Object) "0.0");
                        }
                    } else {
                        sb.append((Object) "0");
                    }
                } else {
                    sb.append((Object) "false");
                }
            } else if (this.LIZIZ != null) {
                sb.append('[');
                Collection<String> collection = this.LIZIZ;
                StringBuilder sb2 = new StringBuilder();
                Iterator<String> it = collection.iterator();
                if (it.hasNext()) {
                    while (true) {
                        sb2.append((CharSequence) it.next());
                        if (!it.hasNext()) {
                            break;
                        }
                        sb2.append((CharSequence) ", ");
                    }
                }
                sb.append(sb2.toString());
                sb.append(']');
            } else {
                sb.append("[]");
            }
        } else {
            String str2 = this.LIZ;
            if (str2 != null) {
                str = str2;
            }
            sb.append(str);
        }
        sb.append("}");
        return sb.toString();
    }

    public AnimaXSettingValue(String str) {
        this.LIZ = str;
        this.LIZJ = SettingType.STRING;
    }

    public AnimaXSettingValue(Collection<String> collection) {
        this.LIZIZ = collection;
        this.LIZJ = SettingType.COLLECTION;
    }
}
