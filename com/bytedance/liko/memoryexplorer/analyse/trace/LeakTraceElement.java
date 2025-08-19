package com.bytedance.liko.memoryexplorer.analyse.trace;

import com.bytedance.liko.memoryexplorer.util.MemorySizeFormat;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Locale;

/* loaded from: classes49.dex */
public final class LeakTraceElement implements Serializable {
    public static final long serialVersionUID = -1439235519530611998L;
    public String address = "";
    public final String className;
    public final String extra;
    public long getUsedHeapSize;
    public final Holder holder;
    public String objectId;
    public final String referenceName;
    public long retainedHeapSize;
    public final Type type;

    public enum Holder {
        OBJECT,
        CLASS,
        THREAD,
        ARRAY
    }

    /* loaded from: classes48.dex */
    public enum Type {
        INSTANCE_FIELD,
        STATIC_FIELD,
        LOCAL
    }

    public String toString() {
        return format(true, false);
    }

    public String format(boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        Holder holder = this.holder;
        if (holder == Holder.ARRAY || holder == Holder.THREAD) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.holder.name().toLowerCase(Locale.US));
            sb2.append(" ");
            sb.append(StringBuilderCache.release(sb2));
        }
        sb.append(this.className);
        String str = this.referenceName;
        if (str != null) {
            if (z) {
                if (z2) {
                    sb.insert(0, str);
                    sb.insert(this.referenceName.length(), " -> ");
                } else {
                    sb.append(".");
                    sb.append(this.referenceName);
                }
            }
        } else {
            String str2 = this.address;
            if (str2 != null && str2.length() > 1) {
                sb.append(String.format(" (%s) instance (%s)", this.address, MemorySizeFormat.formatMB(this.retainedHeapSize)));
            } else {
                sb.append(" instance");
            }
        }
        if (this.extra != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" ");
            sb3.append(this.extra);
            sb.append(StringBuilderCache.release(sb3));
        }
        return sb.toString();
    }

    public LeakTraceElement(String str, Type type, Holder holder, String str2, String str3) {
        this.referenceName = str;
        this.type = type;
        this.holder = holder;
        this.className = str2;
        this.extra = str3;
    }
}
