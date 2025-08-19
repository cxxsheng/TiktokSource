package com.ss.android.ugc.aweme.im.feedguide.mob;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes45.dex */
public final class FeedImShareGuideStatistics {
    public static final Object LIZ = new Object();
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"lower_priority", "content_view_visible", "empty_share", "error_occur"});
    public static final ConcurrentHashMap<String, List<String>> LIZJ = new ConcurrentHashMap<>();

    public static void LIZ(String reasonType, String str, String str2, String str3, String str4, String str5, int i) {
        Object objCreateFailure;
        String str6 = str5;
        String str7 = str4;
        String str8 = str3;
        String str9 = str2;
        String str10 = str;
        Object obj = null;
        if ((i & 2) != 0) {
            str10 = null;
        }
        if ((i & 4) != 0) {
            str9 = null;
        }
        if ((i & 8) != 0) {
            str8 = null;
        }
        if ((i & 16) != 0) {
            str7 = null;
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        Intrinsics.checkNotNullParameter(reasonType, "reasonType");
        if (str10 != null) {
            if (!LIZIZ.contains(reasonType) && str9 == null) {
                return;
            }
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("fast_share_fail_statistics_settings", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.fee40.mob.fas14", "isena", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Boolean bool = (Boolean) obj;
            if (bool == null || bool.booleanValue()) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FeedImShareGuideStatistics$mobOnceFailShow$1(str10, reasonType, str9, str8, str7, str6, null), 2, null);
            }
        }
    }
}
