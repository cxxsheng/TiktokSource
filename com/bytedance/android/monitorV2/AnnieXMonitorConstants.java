package com.bytedance.android.monitorV2;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class AnnieXMonitorConstants {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AnnieXMonitorConstants$ANNIEX_VERSION_CODE$2) new Function0<Long>() { // from class: com.bytedance.android.monitorV2.AnnieXMonitorConstants$ANNIEX_VERSION_CODE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long j;
            Lazy lazy = AnnieXMonitorConstants.LIZ;
            try {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) "9.2.0", new String[]{"."}, false, 0, 6, (Object) null);
                StringBuilder sb = new StringBuilder();
                if (listSplit$default.size() >= 3) {
                    int i = 0;
                    for (Object obj : listSplit$default) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        String strRelease = (String) obj;
                        if (i != 0) {
                            if (i != 2) {
                                if (strRelease.length() < 2) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append('0');
                                    sb2.append(strRelease);
                                    strRelease = StringBuilderCache.release(sb2);
                                }
                                sb.append(strRelease);
                            } else {
                                String str = (String) StringsKt__StringsKt.split$default((CharSequence) strRelease, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null).get(0);
                                if (Integer.parseInt(str) <= 9) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append('0');
                                    sb3.append(str);
                                    sb.append(StringBuilderCache.release(sb3));
                                } else {
                                    sb.append(str);
                                }
                            }
                        } else {
                            sb.append(strRelease);
                        }
                        i = i2;
                    }
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "codeSb.toString()");
                j = Long.parseLong(string);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.ann55", "gvecod", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    thM1869exceptionOrNullimpl.getMessage();
                }
                j = 0;
            }
            return Long.valueOf(j);
        }
    });

    public static long LIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }
}
