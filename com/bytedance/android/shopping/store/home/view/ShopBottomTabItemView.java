package com.bytedance.android.shopping.store.home.view;

import X.C0DU9;
import X.C0NRZ;
import X.C0XNL;
import X.C598220NRp;
import X.C601480Nbj;
import X.C601530Nbo;
import X.C603390Neo;
import X.RunnableC601550Nbq;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.tabkit.ExtensionsKt;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ShopBottomTabItemView extends C601480Nbj {
    public final long k;
    public final Function0<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<C603390Neo> f7249m;
    public final Lazy n;
    public boolean o;
    public boolean p;
    public final Lazy q;
    public final RunnableC601550Nbq r;
    public ECUrlModel s;

    @Override // X.AbstractC601490Nbk
    public int getResourceId() {
        return R.layout.__res_0x7f0d0e9e;
    }

    public final Function0<C603390Neo> getCurrentTabFunc() {
        return this.f7249m;
    }

    public final Function0<Boolean> getEnableLiveTabPredict() {
        return this.l;
    }

    public final long getMonitorId() {
        return this.k;
    }

    private final boolean getEnableLiveTabOpt() {
        return ((Boolean) this.q.getValue()).booleanValue();
    }

    private final boolean getHitLiveTabExperiment() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    public final boolean LJI() {
        C603390Neo c603390NeoInvoke = this.f7249m.invoke();
        if (c603390NeoInvoke == null) {
            return false;
        }
        Integer numLJIILIIL = c603390NeoInvoke.LJIILIIL();
        int type = TabEnum.LIVE_TAB.getType();
        if (numLJIILIIL == null || numLJIILIIL.intValue() != type) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC601490Nbk
    public final void LIZLLL() {
        C603390Neo tab = getTab();
        if (tab != null) {
            Integer numLJIILIIL = tab.LJIILIIL();
            int type = TabEnum.MEMBER_TAB.getType();
            if (numLJIILIIL != null && numLJIILIIL.intValue() == type) {
                TimonTransmit.android_view_View_removeCallbacks(this, this.r);
                TimonTransmit.android_view_View_postDelayed(this, this.r, 60000L);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C603390Neo tab = getTab();
        if (tab != null) {
            Integer numLJIILIIL = tab.LJIILIIL();
            int type = TabEnum.MEMBER_TAB.getType();
            if (numLJIILIIL != null && numLJIILIIL.intValue() == type) {
                TimonTransmit.android_view_View_removeCallbacks(this, this.r);
            }
        }
    }

    @Override // X.C601480Nbj, X.AbstractC601490Nbk, X.C601510Nbm, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.ShopBottomTabItemView", "com_bytedance_android_shopping_store_home_view_ShopBottomTabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C601480Nbj
    public final void LJ(ECUrlModel eCUrlModel) {
        C601530Nbo tabStyle;
        ECUrlModel eCUrlModelLIZIZ;
        C601530Nbo tabStyle2;
        ECUrlModel eCUrlModelLIZIZ2;
        C603390Neo tab = getTab();
        if (tab != null && tab.LJIILLIIL()) {
            if (LJI() && LIZJ()) {
                this.f.setVisibility(8);
                this.g.setVisibility(8);
                C603390Neo tab2 = getTab();
                if (tab2 != null) {
                    ECSPService.INSTANCE.setBoolean(ExtensionsKt.LJIIIIZZ(tab2), true);
                }
            }
            if (getEnableLiveTabOpt()) {
                if (this.o) {
                    this.o = false;
                    ExtensionsKt.LJFF(getIconView(), R.drawable.__res_0x7f0828f1);
                    Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
                    C0NRZ.LIZ().LIZ(this.k, TaskPriority.AFTER_FIRST_SCREEN, new ALambdaS845S0100000_14(this, 436));
                    return;
                }
                if (!this.p) {
                    return;
                }
                C601530Nbo tabStyle3 = getTabStyle();
                if ((tabStyle3 == null || (eCUrlModelLIZIZ2 = tabStyle3.LIZ()) == null) && ((tabStyle2 = getTabStyle()) == null || (eCUrlModelLIZIZ2 = tabStyle2.LIZIZ()) == null)) {
                    return;
                }
                LJFF(getIconView(), eCUrlModelLIZIZ2);
                return;
            }
            C601530Nbo tabStyle4 = getTabStyle();
            if ((tabStyle4 == null || (eCUrlModelLIZIZ = tabStyle4.LIZ()) == null) && ((tabStyle = getTabStyle()) == null || (eCUrlModelLIZIZ = tabStyle.LIZIZ()) == null)) {
                return;
            }
            LJFF(getIconView(), eCUrlModelLIZIZ);
            return;
        }
        super.LJ(eCUrlModel);
    }

    public final void LJFF(ECDraweeView eCDraweeView, ECUrlModel eCUrlModel) {
        if (Intrinsics.areEqual(this.s, eCUrlModel)) {
            return;
        }
        this.s = eCUrlModel;
        ExtensionsKt.LJ(ImageHelper.INSTANCE, eCDraweeView, eCUrlModel);
    }

    @Override // X.C601480Nbj, X.AbstractC601490Nbk, X.C601510Nbm
    public final void LIZ(boolean z, boolean z2) {
        C598220NRp c598220NRp;
        ECUrlModel eCUrlModelLJ;
        super.LIZ(z, z2);
        if (getHitLiveTabExperiment() && this.l.invoke().booleanValue()) {
            C603390Neo tab = getTab();
            if (tab != null) {
                c598220NRp = tab.LJIL;
            } else {
                c598220NRp = null;
            }
            C603390Neo tab2 = getTab();
            if (tab2 != null) {
                Integer numLJIILIIL = tab2.LJIILIIL();
                int type = TabEnum.LIVE_TAB.getType();
                if (numLJIILIIL != null && numLJIILIIL.intValue() == type) {
                    return;
                }
            }
            if (z || !LJI() || c598220NRp == null || (eCUrlModelLJ = c598220NRp.LJ()) == null) {
                return;
            }
            ECDraweeView draweeView = getIconView();
            Intrinsics.checkNotNullParameter(draweeView, "draweeView");
            if (Intrinsics.areEqual(this.j, eCUrlModelLJ)) {
                return;
            }
            this.j = eCUrlModelLJ;
            ExtensionsKt.LJI(getIconView(), eCUrlModelLJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Nbq] */
    public ShopBottomTabItemView(Context context, long j, Function0<Boolean> enableLiveTabPredict, Function0<C603390Neo> currentTabFunc) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enableLiveTabPredict, "enableLiveTabPredict");
        Intrinsics.checkNotNullParameter(currentTabFunc, "currentTabFunc");
        this.k = j;
        this.l = enableLiveTabPredict;
        this.f7249m = currentTabFunc;
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(407));
        getIconView().setAutoPlayAnimation(true);
        if (!getHitLiveTabExperiment()) {
            C0DU9.LJ(getTitleTV(), false, 0, 0, 0, 5);
        }
        this.o = true;
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(406));
        this.r = new Runnable() { // from class: X.0Nbq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getBubbleView().setVisibility(8);
            }
        };
    }
}
