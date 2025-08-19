package com.ss.android.ugc.aweme.pad_impl.channel.child.page;

import X.C10B6;
import X.C10BA;
import X.C10CH;
import X.C10CJ;
import X.C10DO;
import X.C192408109b;
import X.C20191713sm;
import X.C810570VkC;
import Y.ASListenerS12S0200000_38;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class PadChildrenGridTabFragment extends BasePadGridTabFragment {
    public final Lazy H;

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d204a;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/channel/child/page/PadChildrenGridTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PadChildrenGridTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.common.PadBaseFragment
    public final String getTabName() {
        return "homepage_pad_kids";
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final ChannelDataViewModel FV() {
        return (ChannelDataViewModel) this.H.getValue();
    }

    public PadChildrenGridTabFragment() {
        EventBusWrapper.register(this);
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 457));
    }

    public final int PV() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        return Math.max(breakPointClassLJIIIZ.LIZIZ.LIZ / C192408109b.LIZ(breakPointClassLJIIIZ).LIZJ, 1);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public void BV() {
        super.BV();
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), this.B);
        }
        View view = this.q;
        if (view != null) {
            view.setAlpha(0.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void IV() {
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            C10B6 c10b6 = new C10B6(this.n, this.r, recyclerView, (ChannelDataViewModel) this.H.getValue(), C810570VkC.LIZIZ(this));
            this.E = c10b6;
            c10b6.G = PV();
            C10CJ fromPage = EV();
            Intrinsics.checkNotNullParameter(fromPage, "fromPage");
            c10b6.F = fromPage;
            this.f11494t = c10b6;
            int iPV = PV();
            PadChildrenGridTabFragment$getMyLayoutManager$1 padChildrenGridTabFragment$getMyLayoutManager$1 = new PadChildrenGridTabFragment$getMyLayoutManager$1(iPV, this.n.LIZ, C810570VkC.LIZIZ(this));
            padChildrenGridTabFragment$getMyLayoutManager$1.setSpanSizeLookup(new C10DO(this, iPV));
            this.u = padChildrenGridTabFragment$getMyLayoutManager$1;
            recyclerView.setLayoutManager(padChildrenGridTabFragment$getMyLayoutManager$1);
            recyclerView.setAdapter(this.f11494t);
            recyclerView.setHasFixedSize(true);
            recyclerView.addOnScrollListener(new ASListenerS12S0200000_38(this, recyclerView, 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment
    public final void OV(BreakPointClass currentWindowClass) {
        Intrinsics.checkNotNullParameter(currentWindowClass, "currentWindowClass");
        int iPV = PV();
        PadChildrenGridTabFragment$getMyLayoutManager$1 padChildrenGridTabFragment$getMyLayoutManager$1 = new PadChildrenGridTabFragment$getMyLayoutManager$1(iPV, this.n.LIZ, C810570VkC.LIZIZ(this));
        padChildrenGridTabFragment$getMyLayoutManager$1.setSpanSizeLookup(new C10DO(this, iPV));
        this.u = padChildrenGridTabFragment$getMyLayoutManager$1;
        RecyclerView recyclerView = this.w;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(padChildrenGridTabFragment$getMyLayoutManager$1);
        }
        C10BA c10ba = this.f11494t;
        if (c10ba != null) {
            c10ba.G = PV();
            c10ba.LLLLZIL();
        }
    }

    public void RV(int i) {
        int iPx2dip = UIUtils.px2dip(getContext(), i);
        if (iPx2dip >= 0) {
            if (iPx2dip < 101) {
                if (1 != 0) {
                    View view = this.q;
                    if (view != null) {
                        view.setAlpha(iPx2dip / 100);
                        return;
                    }
                    return;
                }
                if (iPx2dip <= 100) {
                    if (iPx2dip >= 0) {
                        return;
                    }
                }
            }
            View view2 = this.q;
            if (view2 == null) {
                return;
            }
            view2.setAlpha(1.0f);
            return;
        }
        View view3 = this.q;
        if (view3 == null) {
            return;
        }
        view3.setAlpha(0.0f);
    }

    @Override // X.C1B2O
    public void vV(long j) {
        List<C10CJ> list = C10CH.LIZ;
        if (C10CH.LIZIZ(this.n, null)) {
            StayTimeEvent stayTimeEvent = new StayTimeEvent();
            stayTimeEvent.LJJJJZ = String.valueOf(j);
            stayTimeEvent.LIZJ = "homepage_pad_kids";
            stayTimeEvent.LIZLLL = "homepage_pad_kids";
            stayTimeEvent.LJJLI = this.f;
            stayTimeEvent.LJJLIIIJ = this.h;
            stayTimeEvent.LJJLIIIIJ = this.g;
            if (C20191713sm.LIZJ()) {
                stayTimeEvent.LJJLIIIJILLIZJL = C20191713sm.LIZ;
                stayTimeEvent.LJJLIIIJJI = MobEventParamsKey.EnterMethod.getValue();
                stayTimeEvent.LJJLIIIJJIZ = C20191713sm.LIZJ;
            }
            stayTimeEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }
}
