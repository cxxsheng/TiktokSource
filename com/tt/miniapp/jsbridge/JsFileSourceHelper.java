package com.tt.miniapp.jsbridge;

import com.bytedance.bdp.appbase.debug.DebugUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class JsFileSourceHelper {
    public static final JsFileSourceHelper INSTANCE = new JsFileSourceHelper();

    public final boolean isFromInBizBundle(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.startsWith$default(str, "biz", false, 2, null);
    }

    public final boolean isFromInIndustry(String str) {
        if (str == null) {
            return false;
        }
        return Intrinsics.areEqual(str, "industry");
    }

    public final boolean isFromInBundleLib(String str) {
        if (str == null) {
            return false;
        }
        if (!Intrinsics.areEqual(str, "ttjssdk") && !StringsKt__StringsJVMKt.startsWith$default(str, "biz", false, 2, null)) {
            return false;
        }
        return true;
    }

    public final boolean isFromInManual(String str) {
        if (str == null || !Intrinsics.areEqual(str, "manual") || !DebugUtil.DEBUG) {
            return false;
        }
        return true;
    }

    public final JsFileFromInfo parsePathFrom(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) path, '?', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return new JsFileFromInfo(path, null);
        }
        String strSubstring = path.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = path.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) strSubstring2, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 2, 2, (Object) null);
            if (listSplit$default.size() == 2 && Intrinsics.areEqual(listSplit$default.get(0), "from")) {
                return new JsFileFromInfo(strSubstring, (String) listSplit$default.get(1));
            }
        }
        return new JsFileFromInfo(path, null);
    }
}
