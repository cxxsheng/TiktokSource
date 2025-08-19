package com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework;

import X.C097C;
import X.C1090680eNb;
import X.InterfaceC841560Wt5;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPRootSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelContext;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes18.dex */
public final class LPPDynamicHeightModule extends LongPressPanelAbsModule {
    public final View g;
    public Job h;
    public boolean i;
    public final LPPDynamicHeightModule$homepageLayoutChangeListener$1 j;
    public final LPPRootSpace k;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPDynamicHeightModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        LiveData liveData;
        MutableLiveData<Long> mutableLiveData;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.p3b);
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = LJIJ().LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.u) != null) {
            mutableLiveData.observe(LJIJ().LIZJ(), new C097C(new ALambdaS497S0200000_24(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 93)));
        }
        LongPressPanelViewModel longPressPanelViewModelLIZLLL2 = LJIJ().LIZLLL();
        if (longPressPanelViewModelLIZLLL2 != null && (liveData = (LiveData) longPressPanelViewModelLIZLLL2.e.getValue()) != null) {
            liveData.observe(LJIJ().LIZJ(), new C097C(new ALambdaS908S0100000_24(this, 460)));
        }
    }

    public final void LJJIL(int i) {
        DuxBasePanelDialog duxBasePanelDialog;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Dialog dialog = LJIJ().LJFF;
        if ((dialog instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) dialog) != null) {
            duxBasePanelDialog.updateMaxExpandedHeight(i);
            LJIL().P0 = i;
            Window window = duxBasePanelDialog.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.requestLayout();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPDynamicHeightModule$homepageLayoutChangeListener$1] */
    public LPPDynamicHeightModule(View rootView, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = rootView;
        this.b = pUIManager;
        this.d = params;
        LongPressPanelContext longPressPanelContext = pUIManager.LIZIZ;
        Intrinsics.checkNotNullParameter(longPressPanelContext, "<set-?>");
        this.c = longPressPanelContext;
        this.i = true;
        this.j = new View.OnLayoutChangeListener() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPDynamicHeightModule$homepageLayoutChangeListener$1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View v, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                boolean z;
                Job job;
                Intrinsics.checkNotNullParameter(v, "v");
                LPPDynamicHeightModule lPPDynamicHeightModule = this.a;
                if (!lPPDynamicHeightModule.i) {
                    v.removeOnLayoutChangeListener(this);
                    return;
                }
                Job job2 = lPPDynamicHeightModule.h;
                if (job2 != null && job2.isActive()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && (job = this.a.h) != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                LPPDynamicHeightModule lPPDynamicHeightModule2 = this.a;
                lPPDynamicHeightModule2.h = BuildersKt__Builders_commonKt.launch$default((CoroutineScope) lPPDynamicHeightModule2.LJIJ().LJIIIIZZ.getValue(), null, null, new LPPDynamicHeightModule$homepageLayoutChangeListener$1$onLayoutChange$1(this.a, v, null), 3, null);
            }
        };
        this.k = LPPRootSpace.FRAMEWORK;
    }
}
