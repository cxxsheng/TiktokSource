package kotlinx.coroutines.internal;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes6.dex */
public final /* synthetic */ class SystemPropsKt__SystemProps_commonKt {
    public static final String systemProp(String str, String str2) {
        String strSystemProp = SystemPropsKt.systemProp(str);
        if (strSystemProp != null) {
            return strSystemProp;
        }
        return str2;
    }

    public static final boolean systemProp(String str, boolean z) {
        String strSystemProp = SystemPropsKt.systemProp(str);
        if (strSystemProp != null) {
            return Boolean.parseBoolean(strSystemProp);
        }
        return z;
    }

    public static final int systemProp(String str, int i, int i2, int i3) {
        return (int) SystemPropsKt.systemProp(str, i, i2, i3);
    }

    public static final long systemProp(String str, long j, long j2, long j3) {
        String strSystemProp = SystemPropsKt.systemProp(str);
        if (strSystemProp == null) {
            return j;
        }
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strSystemProp);
        if (longOrNull != null) {
            long jLongValue = longOrNull.longValue();
            if (j2 <= jLongValue && jLongValue <= j3) {
                return jLongValue;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("System property '");
            sb.append(str);
            sb.append("' should be in range ");
            sb.append(j2);
            sb.append("..");
            sb.append(j3);
            sb.append(", but is '");
            sb.append(jLongValue);
            sb.append('\'');
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("System property '");
        sb2.append(str);
        sb2.append("' has unrecognized value '");
        sb2.append(strSystemProp);
        sb2.append('\'');
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalStateException(strRelease2);
    }

    public static /* synthetic */ int systemProp$default(String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = UserPublishActiveness.INVALID_VALUE;
        }
        return SystemPropsKt.systemProp(str, i, i2, i3);
    }

    public static /* synthetic */ long systemProp$default(String str, long j, long j2, long j3, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = 1;
        }
        if ((i & 8) != 0) {
            j3 = Long.MAX_VALUE;
        }
        return SystemPropsKt.systemProp(str, j, j2, j3);
    }
}
