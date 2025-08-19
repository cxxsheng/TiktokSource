package com.ss.android.ugc.aweme.socialnotice.view.transmit.general;

import X.C2241731Chs;
import X.C2242301Cin;
import X.C2242381Civ;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class InteractiveCFDiggTransmit extends C2242381Civ {
    public static void LJIILIIL(BaseNotice baseNotice, FragmentActivity fragmentActivity, Function1 function1) {
        LifecycleCoroutineScope lifecycleScope;
        if (!(fragmentActivity instanceof LifecycleOwner) || fragmentActivity == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragmentActivity)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InteractiveCFDiggTransmit$doPreCheck$1(baseNotice, function1, null), 2, null);
    }

    @Override // X.C2242381Civ
    public final void LJ(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        LJIILIIL(notice, (FragmentActivity) activity, new ALambdaS270S0300000_48(this, notice, activity, 24));
    }

    @Override // X.C2242381Civ
    public final void LJI(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        LJIILIIL(notice, (FragmentActivity) activity, new ALambdaS270S0300000_48(this, notice, activity, 25));
    }

    public static SmartRoute LJIIL(boolean z, String str, BaseNotice baseNotice, Activity activity) {
        String strLJIILJJIL;
        if (baseNotice.interactiveGeneralNoticeStruct == null || TextUtils.isEmpty(str)) {
            return null;
        }
        if (!z) {
            Uri uri = Uri.parse(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uri.getScheme());
            sb.append("://");
            sb.append(uri.getHost());
            sb.append(uri.getPath());
            str = StringBuilderCache.release(sb);
        }
        JSONObject jSONObjectPut = new JSONObject().put("account_type", C2241731Chs.LJ(baseNotice));
        SmartRoute smartRouteLIZJ = C2242381Civ.LIZJ(activity, baseNotice, str);
        if (smartRouteLIZJ != null) {
            smartRouteLIZJ.withParam("feed_param_log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
        } else {
            smartRouteLIZJ = null;
        }
        C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
        if (c2242301Cin != null && (strLJIILJJIL = c2242301Cin.LJIILJJIL()) != null && StringsKt__StringsKt.contains$default((CharSequence) strLJIILJJIL, (CharSequence) "aweme/detail", false, 2, (Object) null) && smartRouteLIZJ != null) {
            smartRouteLIZJ.withParam("origin_type_notice", "notice");
        }
        return smartRouteLIZJ;
    }
}
