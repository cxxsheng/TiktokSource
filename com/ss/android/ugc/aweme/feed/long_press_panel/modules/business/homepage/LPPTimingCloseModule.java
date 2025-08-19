package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C09A6;
import X.C1090710eNe;
import X.C1090720eNf;
import X.C1214150hak;
import X.C1318380kIr;
import X.C1327170kX2;
import X.C2317308vo;
import X.C841600Wt9;
import X.C954403hT;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.api.experiments.TimingCloseAwemeWhiteSettings;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPIconOptimize;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.api.LPPModuleItemStruct;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS54S1300000_24;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class LPPTimingCloseModule extends LongPressPanelAbsModule {
    public LongPressPanelCommonItemView g;
    public final IAntiAddictionService h = ComplianceServiceProvider.antiAddictionService();
    public final List<String> i;
    public final List<String> j;
    public final List<String> k;
    public Job l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f9903m;
    public final Function1<View, Unit> n;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPTimingCloseModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_TIMING_CLOSE;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIJIIJIL() {
        Job job = this.l;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.l = null;
        EventBusWrapper.unregister(this);
    }

    public LPPTimingCloseModule() {
        String[] strArr = new String[24];
        int i = 0;
        int i2 = 0;
        do {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append("小时");
            strArr[i2] = StringBuilderCache.release(sb);
            i2++;
        } while (i2 < 24);
        this.i = ArraysKt___ArraysKt.toList(strArr);
        String[] strArr2 = new String[60];
        for (int i3 = 0; i3 < 60; i3++) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i3);
            sb2.append("分钟");
            strArr2[i3] = StringBuilderCache.release(sb2);
        }
        this.j = ArraysKt___ArraysKt.toList(strArr2);
        String[] strArr3 = new String[59];
        do {
            StringBuilder sb3 = StringBuilderCache.get();
            int i4 = i + 1;
            sb3.append(i4);
            sb3.append("分钟");
            strArr3[i] = StringBuilderCache.release(sb3);
            i = i4;
        } while (i < 59);
        this.k = ArraysKt___ArraysKt.toList(strArr3);
        this.n = new ALambdaS912S0100000_28(this, 108);
    }

    public final void LJJIL() {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("pre_page", "long_press");
        Aweme aweme = getAweme();
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("timing_close_customize_panel_cancel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPTimingCloseModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPTimingCloseModule", "reportCancelCustomSelectTimePanel", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = params.getAweme();
        if (aweme == null || aweme.isAd() || !PortraitSupportTimingCloseExp.LIZ() || !this.h.LJIILIIL() || !ArraysKt___ArraysKt.contains((int[]) TimingCloseAwemeWhiteSettings.LIZIZ.getValue(), aweme.getAwemeType())) {
            return 8;
        }
        return 0;
    }

    public final void LJJJJI(Function0<Unit> function0) {
        Job job = this.l;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.l = null;
        this.l = C2317308vo.LIZ((int) this.h.LJJIZ(), LifecycleOwnerKt.getLifecycleScope(LJIJ().LIZJ()), new ALambdaS885S0100000_1(function0, (Function0<Unit>) BalanceExecutionNormalLow.ID), new ALambdaS859S0100000_28(function0, (Function0<Unit>) 234), 16);
    }

    @Subscribe
    public final void onTimingCloseChange(C09A6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        DuxTextView duxTextView = this.f9903m;
        if (duxTextView != null) {
            duxTextView.setText(C1327170kX2.LIZ(this.h.LJIJI()));
            if (event.LIZ) {
                LJJJJI(new ALambdaS553S0200000_28(this, duxTextView, 40));
                return;
            }
            Job job = this.l;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.l = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIIZI(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        C1318380kIr c1318380kIrLJIJI = this.h.LJIJI();
        String strLIZ = C1327170kX2.LIZ(c1318380kIrLJIJI);
        C1090720eNf c1090720eNfLIZ = C1090710eNe.LIZ(context, LJIL());
        if (!c1318380kIrLJIJI.LIZJ) {
            strLIZ = context.getResources().getString(R.string.__res_0x7f118ba1);
            Intrinsics.checkNotNull(strLIZ);
        }
        c1090720eNfLIZ.L1(strLIZ);
        if (c1318380kIrLJIJI.LIZJ) {
            c1090720eNfLIZ.H1(R.drawable.__res_0x7f082abd);
        } else {
            c1090720eNfLIZ.E1(R.drawable.__res_0x7f082abd);
        }
        LJJIJL(c1090720eNfLIZ, this.n);
        if (c1318380kIrLJIJI.LIZJ) {
            LJJJJI(new ALambdaS553S0200000_28(c1090720eNfLIZ, this, 38));
        }
        return c1090720eNfLIZ;
    }

    public static void LJJJIL(FragmentActivity fragmentActivity, String str) {
        DuxToastV2.INSTANCE.LJFF(fragmentActivity, new DuxToastContent.DuxToastTextContent(str), new C954403hT(DuxUnitExtensionKt.dp2px(56)), new DuxToastTopLocation(0, DuxUnitExtensionKt.dp2px(86)), 3000, true, false, false);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        this.g = C841600Wt9.LIZ(context, LJIL());
        C1318380kIr c1318380kIrLJIJI = this.h.LJIJI();
        String strLIZ = C1327170kX2.LIZ(c1318380kIrLJIJI);
        LongPressPanelCommonItemView longPressPanelCommonItemView = this.g;
        if (longPressPanelCommonItemView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switcher");
            longPressPanelCommonItemView = null;
        }
        if (LPPIconOptimize.LIZ() && !LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082abe;
        } else if (LPPIconOptimize.LIZ() && LJIL().LIZ()) {
            i = R.drawable.__res_0x7f082abf;
        } else {
            i = R.drawable.__res_0x7f082abd;
        }
        longPressPanelCommonItemView.T1(i, false);
        String string = context.getResources().getString(R.string.__res_0x7f118ba1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        longPressPanelCommonItemView.e2(string);
        LPPModuleItemStruct lPPModuleItemStruct = this.e;
        if (lPPModuleItemStruct != null) {
            lPPModuleItemStruct.getItemId();
        }
        longPressPanelCommonItemView.P1(new ALambdaS54S1300000_24(context, strLIZ, this, c1318380kIrLJIJI, 2));
        C1214150hak.LJII(longPressPanelCommonItemView.Q1(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        LJJIJL(longPressPanelCommonItemView, this.n);
        LongPressPanelCommonItemView longPressPanelCommonItemView2 = this.g;
        if (longPressPanelCommonItemView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switcher");
            return null;
        }
        return longPressPanelCommonItemView2;
    }

    public final void LJJIZ(String str, String str2, String str3) {
        String aid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("pre_page", "long_press");
        Aweme aweme = getAweme();
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = getAweme();
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("time_status", str2);
        eventMapBuilderNewBuilder.appendParam("click_status", str3);
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("timing_close_setting_click_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPTimingCloseModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPTimingCloseModule", "reportSelectTimeCloseOption", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
