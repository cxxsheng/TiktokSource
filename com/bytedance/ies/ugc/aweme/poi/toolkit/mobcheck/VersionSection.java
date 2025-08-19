package com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public class VersionSection {

    @SerializedName("android_version")
    public final String androidVersion;
    public final Lazy isVersionSupport$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 208));

    @SerializedName("version")
    public final String version;

    public final boolean isVersionSupport() {
        return ((Boolean) this.isVersionSupport$delegate.getValue()).booleanValue();
    }

    public final boolean _isVersionSupport() {
        boolean z;
        boolean z2;
        String str = this.androidVersion;
        if (str == null) {
            str = this.version;
        }
        if (str != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 2) {
                return true;
            }
            if (((String) listSplit$default.get(0)).charAt(0) == '[') {
                z = true;
            } else if (((String) listSplit$default.get(0)).charAt(0) == '(') {
                z = false;
            }
            long jLIZ = LIZ(Long.MIN_VALUE, ((String) listSplit$default.get(0)).subSequence(1, ((String) listSplit$default.get(0)).length()).toString());
            if (((String) listSplit$default.get(1)).charAt(((String) listSplit$default.get(1)).length() - 1) == ']') {
                z2 = true;
            } else if (((String) listSplit$default.get(1)).charAt(((String) listSplit$default.get(1)).length() - 1) == ')') {
                z2 = false;
            }
            long jLIZ2 = LIZ(Long.MAX_VALUE, ((String) listSplit$default.get(1)).subSequence(0, ((String) listSplit$default.get(1)).length() - 1).toString());
            long versionCode = AppContextManager.INSTANCE.getVersionCode();
            if ((z && versionCode >= jLIZ) || versionCode > jLIZ) {
                if ((!z2 || versionCode > jLIZ2) && versionCode >= jLIZ2) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static long LIZ(long j, String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 3) {
            return j;
        }
        return (Long.parseLong((String) listSplit$default.get(0)) * 10000) + (Long.parseLong((String) listSplit$default.get(1)) * 100) + Long.parseLong((String) listSplit$default.get(2));
    }
}
