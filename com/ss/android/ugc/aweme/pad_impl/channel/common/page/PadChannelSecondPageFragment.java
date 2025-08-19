package com.ss.android.ugc.aweme.pad_impl.channel.common.page;

import X.C10B6;
import X.C10BA;
import X.C10CF;
import X.C10CH;
import X.C10CJ;
import X.C10DI;
import X.C192408109b;
import X.C810570VkC;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS12S0200000_38;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadChannelSecondPageFragment extends BasePadGridTabFragment {
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 564));
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 490));

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d2053;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/channel/common/page/PadChannelSecondPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PadChannelSecondPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final String getTabName() {
        return "二级页";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final ChannelDataViewModel FV() {
        return (ChannelDataViewModel) this.I.getValue();
    }

    public final int PV() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        return Math.max(breakPointClassLJIIIZ.LIZIZ.LIZ / C192408109b.LIZ(breakPointClassLJIIIZ).LIZJ, 1);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void IV() {
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            C10B6 c10b6 = new C10B6(this.n, this.r, recyclerView, FV(), C810570VkC.LIZIZ(this));
            c10b6.G = PV();
            C10CJ fromPage = EV();
            Intrinsics.checkNotNullParameter(fromPage, "fromPage");
            c10b6.F = fromPage;
            this.E = c10b6;
            this.f11494t = c10b6;
            int iPV = PV();
            PadChannelSecondPageFragment$getMyLayoutManager$1 padChannelSecondPageFragment$getMyLayoutManager$1 = new PadChannelSecondPageFragment$getMyLayoutManager$1(iPV, C810570VkC.LIZIZ(this));
            padChannelSecondPageFragment$getMyLayoutManager$1.setSpanSizeLookup(new C10DI(this, iPV));
            this.u = padChannelSecondPageFragment$getMyLayoutManager$1;
            recyclerView.setLayoutManager(padChannelSecondPageFragment$getMyLayoutManager$1);
            recyclerView.setAdapter(this.f11494t);
            recyclerView.setHasFixedSize(true);
            recyclerView.setItemViewCacheSize(0);
            recyclerView.addOnScrollListener(new ASListenerS12S0200000_38(this, recyclerView, 2));
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        super.initView();
        View view = getView();
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.suf)) != null) {
            textView.setText(this.r);
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sue)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 3305));
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.suw)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft(), ((Number) this.H.getValue()).intValue(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
        }
    }

    @Override // X.C1B2O
    public final void vV(long j) {
        List<C10CJ> list = C10CH.LIZ;
        if (C10CH.LIZIZ(this.n, EV())) {
            C10CF.LJIIIIZZ(this.n, EV(), this.r, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void OV(BreakPointClass currentWindowClass) {
        Intrinsics.checkNotNullParameter(currentWindowClass, "currentWindowClass");
        int iPV = PV();
        PadChannelSecondPageFragment$getMyLayoutManager$1 padChannelSecondPageFragment$getMyLayoutManager$1 = new PadChannelSecondPageFragment$getMyLayoutManager$1(iPV, C810570VkC.LIZIZ(this));
        padChannelSecondPageFragment$getMyLayoutManager$1.setSpanSizeLookup(new C10DI(this, iPV));
        this.u = padChannelSecondPageFragment$getMyLayoutManager$1;
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(padChannelSecondPageFragment$getMyLayoutManager$1);
        }
        C10BA c10ba = this.f11494t;
        if ((c10ba instanceof C10B6) && c10ba != null) {
            c10ba.G = PV();
            c10ba.LLLLZIL();
        }
    }
}
