package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class NumberOperationKt {
    public static final Integer toInt(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof String) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull((String) obj);
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        return null;
    }

    public static final Number LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof String) {
            try {
                if (StringsKt__StringsKt.contains$default((CharSequence) obj, (CharSequence) ".", false, 2, (Object) null)) {
                    return Double.valueOf(Double.parseDouble((String) obj));
                }
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.uti.num4", "tnum", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        if (!(obj instanceof Number)) {
            return null;
        }
        return (Number) obj;
    }
}
