package org.apache.commons.imaging;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class ImageWriteException extends ImagingException {
    public static final long serialVersionUID = -1;

    public ImageWriteException(String str) {
        super(str);
    }

    public static String getType(Object obj) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof Object[]) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Object[]: ");
            sb.append(((Object[]) obj).length);
            sb.append("]");
            return StringBuilderCache.release(sb);
        }
        if (obj instanceof char[]) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[char[]: ");
            sb2.append(((char[]) obj).length);
            sb2.append("]");
            return StringBuilderCache.release(sb2);
        }
        if (obj instanceof byte[]) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[byte[]: ");
            sb3.append(((byte[]) obj).length);
            sb3.append("]");
            return StringBuilderCache.release(sb3);
        }
        if (obj instanceof short[]) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[short[]: ");
            sb4.append(((short[]) obj).length);
            sb4.append("]");
            return StringBuilderCache.release(sb4);
        }
        if (obj instanceof int[]) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[int[]: ");
            sb5.append(((int[]) obj).length);
            sb5.append("]");
            return StringBuilderCache.release(sb5);
        }
        if (obj instanceof long[]) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[long[]: ");
            sb6.append(((long[]) obj).length);
            sb6.append("]");
            return StringBuilderCache.release(sb6);
        }
        if (obj instanceof float[]) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("[float[]: ");
            sb7.append(((float[]) obj).length);
            sb7.append("]");
            return StringBuilderCache.release(sb7);
        }
        if (obj instanceof double[]) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("[double[]: ");
            sb8.append(((double[]) obj).length);
            sb8.append("]");
            return StringBuilderCache.release(sb8);
        }
        if (obj instanceof boolean[]) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("[boolean[]: ");
            sb9.append(((boolean[]) obj).length);
            sb9.append("]");
            return StringBuilderCache.release(sb9);
        }
        return obj.getClass().getName();
    }

    public ImageWriteException(String str, Throwable th) {
        super(str, th);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ImageWriteException(String str, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append(" (");
        sb.append(getType(obj));
        sb.append(")");
        super(StringBuilderCache.release(sb));
    }
}
