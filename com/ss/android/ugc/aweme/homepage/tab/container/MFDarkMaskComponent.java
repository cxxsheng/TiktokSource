package com.ss.android.ugc.aweme.homepage.tab.container;

import X.AbstractC21633419ej;
import X.AbstractC21647719h2;
import X.C039G;
import X.C03F1;
import X.C0O4K;
import X.C1100704Cc;
import X.C1BN0;
import X.C1BTG;
import X.C20092213cj;
import X.C2209551BTa;
import X.C2209671BTm;
import X.C2209681BTn;
import X.C2209721BTr;
import X.C565630M0g;
import X.InterfaceC1676930tdA;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentWatermarkServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentWatermarkService;
import com.ss.android.ugc.aweme.comment.services.WatermarkVersion;
import com.ss.android.ugc.aweme.homepage.experiment.HpMfWaterMaskExper;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MFDarkMaskComponent extends ViewBaseComponent<C2209671BTm> {
    public static final /* synthetic */ Collection l;
    public boolean d;
    public boolean e = true;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 268));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 767));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 792));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 793));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 791));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 790));

    static {
        ArrayList arrayList = new ArrayList(2);
        l = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), l);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFDarkMaskComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLIIIZ() {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        InterfaceC1676930tdA mFBarContainerAbility;
        if (this.e) {
            C1BTG c1btg = C1BTG.LIZIZ;
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c1btg.getClass();
                PLog.LJFF("MFDarkMaskComponent", "updateDarkMaskState blockByColdLaunch");
                return;
            }
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        boolean z = false;
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
            LLIIIL(false);
            return;
        }
        String[] strArr = HpMfWaterMaskExper.LIZ;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (strCurrentShowTab2 = topTabAbility.currentShowTab(true)) == null) {
            strCurrentShowTab2 = "";
        }
        if (!ArraysKt___ArraysKt.contains((String[]) HpMfWaterMaskExper.LIZIZ.getValue(), strCurrentShowTab2)) {
            LLIIIL(false);
            return;
        }
        if (!((AbstractC21633419ej) this.f.getValue()).isCurrentPager("page_feed")) {
            LLIIIL(false);
            return;
        }
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        InterfaceC1676930tdA mFBarContainerAbility2 = ezHomePage.getMFBarContainerAbility(getFragment());
        if (mFBarContainerAbility2 != null && mFBarContainerAbility2.cc() == 0 && ((mFBarContainerAbility = ezHomePage.getMFBarContainerAbility(getFragment())) == null || mFBarContainerAbility.kt0() >= 1.0f)) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateDarkMaskState, isTabVisible:");
        sb.append(z);
        sb.append(" visibility: ");
        sb.append(((C2209671BTm) getViewModel()).h.getValue());
        sb.append("  alpha:");
        sb.append(((C2209671BTm) getViewModel()).i.getValue());
        Log.i("MFDarkMaskComponent", StringBuilderCache.release(sb));
        LLIIIL(z);
        if (!this.d) {
            this.d = true;
            View view = this.b;
            if (view != null) {
                C1BTG.LIZIZ.LIZLLL("MFDarkMaskComponent", "updateDarkMaskState, do markOrRequest");
                CommentWatermarkService.LIZ.getClass();
                CommentWatermarkServiceImpl.LIZIZ().LIZ(WatermarkVersion.smooth_watermark, getActivity(), view);
            }
        }
    }

    public final void LLIIIL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("view visible:");
        sb.append(z);
        Log.i("MFDarkMaskComponent", StringBuilderCache.release(sb));
        View view = this.b;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJJII(view, z);
        }
    }

    @Subscribe
    public final void onDismissTitleTabEvent(C2209551BTa event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDismissTitleTabEvent show:");
        sb.append(event.LIZ);
        sb.append(" isVisibility:");
        boolean z = true;
        if (event.LIZIZ != 1) {
            z = false;
        }
        sb.append(z);
        c1btg.LIZLLL("MFDarkMaskComponent", StringBuilderCache.release(sb));
        ThreadUtils.LIZJ(200L, new Runnable() { // from class: X.1BTp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLIIIZ();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            C20092213cj.b.LJFF(this.g.getValue());
            AccountProxyService.get().addLoginOrLogoutListener((C2209681BTn) this.h.getValue());
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1((C2209721BTr) this.i.getValue());
            }
            Fragment fragment = getFragment();
            if (fragment != null) {
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                FragmentActivity activity = getActivity();
                c565630M0g.getClass();
                C565630M0g.LIZ(activity).vl1(fragment, (Observer) this.j.getValue(), "page_root", false);
            }
            ThreadUtils.LIZJ(20000L, (Runnable) this.k.getValue());
            Fragment fragment2 = getFragment();
            if (fragment2 != null) {
                ((C2209671BTm) getViewModel()).i.observe(fragment2, new C03F1(new ALambdaS905S0100000_21(this, 133)));
                ((C2209671BTm) getViewModel()).h.observe(fragment2, new C03F1(new ALambdaS905S0100000_21(this, 134)));
            }
            EventBusWrapper.register(this);
            return;
        }
        if (i == 202) {
            C20092213cj.b.LJI(this.g.getValue());
            AccountProxyService.get().removeLoginOrLogoutListener((C2209681BTn) this.h.getValue());
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.bH0((C2209721BTr) this.i.getValue());
            }
            ThreadUtils.LIZ((Runnable) this.k.getValue());
            EventBusWrapper.unregister(this);
        }
    }
}
