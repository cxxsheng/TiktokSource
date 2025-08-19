package com.ss.android.ugc.aweme.profile.util;

import X.C806850VeC;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDialog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class EasySwitchAccountHelper {
    public static final EasySwitchAccountHelper LIZ = new EasySwitchAccountHelper();

    public static final class Cache {
        public static Map<String, Triple<Long, Boolean, Integer>> LIZ = new LinkedHashMap();
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(838));

        public static C806850VeC LIZ(String str) {
            C806850VeC c806850VeC;
            if (str == null) {
                return null;
            }
            try {
                Keva keva = (Keva) LIZIZ.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("user_info_data_cache_");
                sb.append(str);
                String string = keva.getString(StringBuilderCache.release(sb), "");
                Intrinsics.checkNotNull(string);
                if (StringsKt__StringsKt.isBlank(string) || (c806850VeC = (C806850VeC) GsonUtil.fromJson(string, C806850VeC.class)) == null) {
                    return null;
                }
                c806850VeC.LJIJ();
                return c806850VeC;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.eas", "gca", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(FragmentActivity fragmentActivity, String enterMethod, Map noticeCacheMap, boolean z, String source) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(noticeCacheMap, "noticeCacheMap");
        Intrinsics.checkNotNullParameter(source, "source");
        if (fragmentActivity == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(LIZ(fragmentActivity, enterMethod, source, noticeCacheMap, z, null, null));
    }

    @JvmStatic
    public static final EasySwitchAccountDialog LIZ(FragmentActivity context, String enterMethod, String source, Map noticeCacheMap, boolean z, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(noticeCacheMap, "noticeCacheMap");
        return new EasySwitchAccountDialog(context, "personal_homepage", enterMethod, source, noticeCacheMap, z, function1, function12);
    }
}
