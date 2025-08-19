package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.AnonymousClass1454;
import X.C1679480thH;
import X.C1D7C;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceNewEntranceExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.PCResumeLongPressPanelEntranceExp;
import com.ss.android.ugc.aweme.feed.multi_device_resume.data.MultiDeviceResumeManager;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeUtils;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPMultiDeviceResumeModule extends LongPressPanelAbsModule {
    public static final Lazy<LPPFeedbackAndControlSpace> h = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(416));
    public final LPPFeedbackAndControlSpace g = h.getValue();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPMultiDeviceResumeModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        FragmentActivity fragmentActivity;
        String str;
        String string;
        String strLIZJ;
        String aid;
        Integer num;
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        Context context = LJIJ().LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        String requestId = null;
        if (activityLIZ instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityLIZ;
        } else {
            fragmentActivity = null;
        }
        Aweme awemeLIZ = anonymousClass1454.LIZ(fragmentActivity, LJIL().getAweme(), LJIL().b);
        String str2 = LJIL().b;
        int iIntValue = 0;
        if (awemeLIZ != null && awemeLIZ.isLive()) {
            str = "live";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        String str3 = LJIL().d;
        if (awemeLIZ != null && (num = awemeLIZ.duration) != null) {
            iIntValue = num.intValue();
        }
        String strValueOf = String.valueOf(iIntValue);
        if (awemeLIZ != null) {
            string = Integer.valueOf(awemeLIZ.getAwemeType()).toString();
            strLIZJ = AwemeExtensionsKt.LIZJ(awemeLIZ);
            aid = awemeLIZ.getAid();
            requestId = awemeLIZ.getRequestId();
        } else {
            string = null;
            strLIZJ = null;
            aid = null;
        }
        C1679480thH.LJIILL(str2, "trans_pannel", str, str3, strValueOf, string, strLIZJ, aid, 1, 1, requestId, false);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        FragmentActivity fragmentActivity;
        ArrayList<String> tabList;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C1D7C.LIZJ()) {
            return 8;
        }
        String str = params.b;
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        Context context = LJIJ().LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if (activityLIZ instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityLIZ;
        } else {
            fragmentActivity = null;
        }
        Aweme awemeLIZ = anonymousClass1454.LIZ(fragmentActivity, params.getAweme(), params.b);
        if ((!MultiDeviceResumeNewExperiment.LIZLLL() || ((((tabList = MultiDeviceNewEntranceExperiment.INSTANCE.getTabList()) == null || !tabList.contains(str)) && !Intrinsics.areEqual(str, "homepage_hot")) || !MultiDeviceResumeUtils.LIZ(awemeLIZ) || !AccountProxyService.userService().isLogin())) && !MultiDeviceResumeManager.LJI(awemeLIZ, str, PCResumeLongPressPanelEntranceExp.LIZ(awemeLIZ, str))) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        int iIntValue;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        if (MultiDeviceResumeNewExperiment.LIZLLL()) {
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082de7);
            if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                longPressPanelCommonItemViewLIZ.V1(drawableMutate, false);
            }
        } else {
            longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082d4e, false);
        }
        if (LJIL().LJI()) {
            iIntValue = MultiDeviceResumeExperiment.LIZ(true);
        } else {
            Lazy lazy2 = MultiDeviceResumeUtils.LIZ;
            iIntValue = ((Number) MultiDeviceResumeExperiment.LJFF.getValue()).intValue();
        }
        longPressPanelCommonItemViewLIZ.d2(iIntValue);
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 439));
        longPressPanelCommonItemViewLIZ.f2();
        return longPressPanelCommonItemViewLIZ;
    }
}
