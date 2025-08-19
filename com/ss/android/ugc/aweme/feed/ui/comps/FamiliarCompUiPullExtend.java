package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C03EQ;
import X.C1004320c8J;
import X.C1025020cfh;
import X.C1025110cfq;
import X.C1214150hak;
import X.C14HE;
import X.C1655810t56;
import X.C1690660tzJ;
import X.C20637415iT;
import X.C20637615iV;
import X.C20637915iY;
import X.C788130Up6;
import X.C840820Wrt;
import X.InterfaceC1657920t8V;
import X.InterfaceC1659530tB6;
import X.InterfaceC20638115ia;
import X.InterfaceC20638415id;
import X.InterfaceC2348861GqH;
import X.InterfaceC2348901GqL;
import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes38.dex */
public final class FamiliarCompUiPullExtend extends FamiliarAbsComp implements InterfaceC1657920t8V, InterfaceC2348901GqL {
    public C20637915iY o;

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompUiPullExtend";
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJLJJLL() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene r1 = com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene.FAMILIAR_COMP_UI_PULL_EXTEND
            boolean r0 = com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp.LIZ()
            if (r0 == 0) goto L5d
            X.0cdD r0 = r5.LJLIL()
            if (r0 == 0) goto L68
            java.util.List r0 = r0.ct(r1)
        L12:
            r4 = 1
            if (r0 == 0) goto L6a
            int r0 = r0.size()
            if (r0 != 0) goto L6a
            X.0Up6 r3 = X.C788130Up6.LIZ
            java.lang.Class<X.0cfi> r1 = X.InterfaceC1025030cfi.class
            androidx.fragment.app.Fragment r0 = r5.getFragment()
            java.lang.String r2 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            r3.getClass()
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = X.C788130Up6.LJFF(r1, r0)
            X.0cfi r0 = (X.InterfaceC1025030cfi) r0
            if (r0 == 0) goto L6a
            X.112y r0 = r0.getIsShowEmptyGuideView()
            if (r0 == 0) goto L6a
            boolean r0 = r0.getIsShowEmptyGuideView()
            if (r0 != r4) goto L6a
            java.lang.Class<X.0cfi> r1 = X.InterfaceC1025030cfi.class
            androidx.fragment.app.Fragment r0 = r5.getFragment()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = X.C788130Up6.LJFF(r1, r0)
            X.0cfi r0 = (X.InterfaceC1025030cfi) r0
            if (r0 == 0) goto L71
            X.112y r0 = r0.getIsShowEmptyGuideView()
            if (r0 == 0) goto L71
            boolean r0 = r0.LIZIZ()
            if (r0 != r4) goto L71
            return r4
        L5d:
            X.0cdi r0 = X.C1025110cfq.LIZJ()
            if (r0 == 0) goto L68
            java.util.List r0 = r0.ct(r1)
            goto L12
        L68:
            r0 = 0
            goto L12
        L6a:
            int r0 = r5.LJJLIL()
            if (r0 != 0) goto L71
            return r4
        L71:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompUiPullExtend.LJLJJLL():boolean");
    }

    @Override // X.InterfaceC2348901GqL
    public final boolean shouldPullExtendLayoutIntercept() {
        C20637915iY c20637915iY;
        QArchLiveData<Boolean> qArchLiveData;
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if ((currentViewHolder == null || !currentViewHolder.getCleanMode()) && (!CleanModeService.INSTANCE.isCleanModeOn(getFragment(), getEventType()) || FeedVideoPlayerCtrlModeManager.LIZLLL(this.a))) {
            C20637415iT.LIZ.getClass();
            if (!C20637415iT.LIZIZ() && C20637615iV.LIZ() && IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).hasFamiliarTopData() && (c20637915iY = this.o) != null && c20637915iY.LIZJ == 1) {
                if (LJLJJLL()) {
                    return true;
                }
                C1655810t56 c1655810t56LJJZ = LJJZ();
                if (c1655810t56LJJZ != null && (qArchLiveData = c1655810t56LJJZ.S) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompUiPullExtend(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC1657920t8V
    public final void wI0(boolean z) {
        InterfaceC20638115ia interfaceC20638115ia;
        C20637915iY c20637915iY = this.o;
        if (c20637915iY != null && (interfaceC20638115ia = c20637915iY.LIZ) != null) {
            interfaceC20638115ia.setPullExtendEnabled(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C20637915iY c20637915iY = this.o;
        if (c20637915iY != null) {
            c20637915iY.LIZIZ(this.h, LJLJJLL());
        }
    }

    @Subscribe
    public final void onPublishMessage(C1004320c8J publishMessage) {
        C20637915iY c20637915iY;
        InterfaceC20638115ia interfaceC20638115ia;
        Intrinsics.checkNotNullParameter(publishMessage, "publishMessage");
        if (-1 == publishMessage.LIZ && (c20637915iY = this.o) != null && c20637915iY.LIZJ == 1 && (interfaceC20638115ia = c20637915iY.LIZ) != null) {
            interfaceC20638115ia.LJI();
        }
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [X.15ib] */
    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        String eventType;
        C1655810t56 c1655810t56LJJZ;
        MutableLiveData<Boolean> mutableLiveData;
        QArchLiveData<Boolean> qArchLiveData;
        ViewStub viewStub;
        int iRoundToInt;
        InterfaceC20638115ia interfaceC20638115ia;
        InterfaceC20638115ia interfaceC20638115ia2;
        InterfaceC20638115ia interfaceC20638115ia3;
        super.onViewCreated(view, bundle);
        if (view != null) {
            boolean zAreEqual = false;
            if (FamiliarTabService.INSTANCE.baseService().LLILZIL() && C20637615iV.LIZ()) {
                this.o = new C20637915iY((InterfaceC20638115ia) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u7w), this);
                if (C20637615iV.LIZ() && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lao)) != null) {
                    final View viewInflate = viewStub.inflate();
                    C1214150hak.LJIIIIZZ(viewInflate, UIUtils.getStatusBarHeight(viewInflate.getContext()) + ((int) UIUtils.dip2Px(viewInflate.getContext(), 12.0f)));
                    viewInflate.setVisibility(0);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.htu);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C840820Wrt.LIZJ(), R.color.__res_0x7f06011b)));
                    }
                    if (C14HE.LJIIJJI() == 0) {
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt = 0;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, iRoundToInt);
                    C20637915iY c20637915iY = this.o;
                    if (c20637915iY != null && (interfaceC20638115ia3 = c20637915iY.LIZ) != null) {
                        interfaceC20638115ia3.setEnableIntercept(true);
                    }
                    C20637915iY c20637915iY2 = this.o;
                    if (c20637915iY2 != null && (interfaceC20638115ia2 = c20637915iY2.LIZ) != null) {
                        interfaceC20638115ia2.setPullExtendEnabled(true);
                    }
                    C20637915iY c20637915iY3 = this.o;
                    if (c20637915iY3 != null && (interfaceC20638115ia = c20637915iY3.LIZ) != null) {
                        Intrinsics.checkNotNull(viewInflate);
                        final ?? r0 = new InterfaceC20638415id() { // from class: X.15ib
                            @Override // X.InterfaceC20638415id
                            public final void LIZ() {
                                InterfaceC20638415id interfaceC20638415id;
                                QArchLiveData<Boolean> qArchLiveData2;
                                QArchLiveData<Boolean> qArchLiveData3;
                                C1655810t56 c1655810t56LJJZ2 = this.a.LJJZ();
                                if (c1655810t56LJJZ2 != null && (qArchLiveData3 = c1655810t56LJJZ2.S) != null) {
                                    qArchLiveData3.setValue(Boolean.FALSE);
                                }
                                C1655810t56 c1655810t56LJJZ3 = this.a.LJJZ();
                                if (c1655810t56LJJZ3 != null && (qArchLiveData2 = c1655810t56LJJZ3.R) != null) {
                                    qArchLiveData2.setValue(Boolean.FALSE);
                                }
                                InterfaceC1025070cfm interfaceC1025070cfmLJI = C1025110cfq.LJI();
                                InterfaceC20637815iX interfaceC20637815iXUH0 = null;
                                if (interfaceC1025070cfmLJI != null) {
                                    interfaceC20637815iXUH0 = interfaceC1025070cfmLJI.UH0();
                                }
                                if ((interfaceC20637815iXUH0 instanceof InterfaceC20638415id) && (interfaceC20638415id = (InterfaceC20638415id) interfaceC20637815iXUH0) != null) {
                                    interfaceC20638415id.LIZ();
                                }
                            }

                            @Override // X.InterfaceC20638415id
                            public final void LIZIZ(boolean z) {
                                InterfaceC20638415id interfaceC20638415id;
                                QArchLiveData<Boolean> qArchLiveData2;
                                QArchLiveData<Boolean> qArchLiveData3;
                                C1655810t56 c1655810t56LJJZ2 = this.a.LJJZ();
                                if (c1655810t56LJJZ2 != null && (qArchLiveData3 = c1655810t56LJJZ2.S) != null) {
                                    qArchLiveData3.setValue(Boolean.TRUE);
                                }
                                C1655810t56 c1655810t56LJJZ3 = this.a.LJJZ();
                                if (c1655810t56LJJZ3 != null && (qArchLiveData2 = c1655810t56LJJZ3.R) != null) {
                                    qArchLiveData2.setValue(Boolean.TRUE);
                                }
                                InterfaceC1025070cfm interfaceC1025070cfmLJI = C1025110cfq.LJI();
                                InterfaceC20637815iX interfaceC20637815iXUH0 = null;
                                if (interfaceC1025070cfmLJI != null) {
                                    interfaceC20637815iXUH0 = interfaceC1025070cfmLJI.UH0();
                                }
                                if ((interfaceC20637815iXUH0 instanceof InterfaceC20638415id) && (interfaceC20638415id = (InterfaceC20638415id) interfaceC20637815iXUH0) != null) {
                                    interfaceC20638415id.LIZIZ(z);
                                }
                            }

                            @Override // X.InterfaceC20638415id
                            public final void LIZJ(float f) {
                                InterfaceC20638415id interfaceC20638415id;
                                QArchLiveData<Float> qArchLiveData2;
                                QArchLiveData<Boolean> qArchLiveData3;
                                QArchLiveData<Boolean> qArchLiveData4;
                                if (f == 0.0f) {
                                    C1655810t56 c1655810t56LJJZ2 = this.a.LJJZ();
                                    if (c1655810t56LJJZ2 != null && (qArchLiveData4 = c1655810t56LJJZ2.R) != null) {
                                        qArchLiveData4.setValue(Boolean.FALSE);
                                    }
                                    C1655810t56 c1655810t56LJJZ3 = this.a.LJJZ();
                                    if (c1655810t56LJJZ3 != null && (qArchLiveData3 = c1655810t56LJJZ3.S) != null) {
                                        qArchLiveData3.setValue(Boolean.FALSE);
                                    }
                                }
                                C1655810t56 c1655810t56LJJZ4 = this.a.LJJZ();
                                if (c1655810t56LJJZ4 != null && (qArchLiveData2 = c1655810t56LJJZ4.T) != null) {
                                    qArchLiveData2.setValue(Float.valueOf(f));
                                }
                                InterfaceC1025070cfm interfaceC1025070cfmLJI = C1025110cfq.LJI();
                                InterfaceC20637815iX interfaceC20637815iXUH0 = null;
                                if (interfaceC1025070cfmLJI != null) {
                                    interfaceC20637815iXUH0 = interfaceC1025070cfmLJI.UH0();
                                }
                                if ((interfaceC20637815iXUH0 instanceof InterfaceC20638415id) && (interfaceC20638415id = (InterfaceC20638415id) interfaceC20637815iXUH0) != null) {
                                    interfaceC20638415id.LIZJ(f);
                                }
                            }
                        };
                        interfaceC20638115ia.setHeaderController(new InterfaceC2348861GqH(viewInflate, r0) { // from class: X.15ic
                            public final View a;
                            public final InterfaceC20638415id b;
                            public final int c;
                            public C556690Llg d;

                            @Override // X.InterfaceC2348861GqH
                            public final float LJFF() {
                                return 1.3f;
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final void LJI() {
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final void LJII() {
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final void LJIIIIZZ() {
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final void LJIIJJI() {
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final void LJIIL(Context context) {
                                Intrinsics.checkNotNullParameter(context, "context");
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final int LJIILLIIL() {
                                return 0;
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final int LJIIZILJ() {
                                return this.c + ScreenUtils.getStatusBarHeight();
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final void LIZ() {
                                C556690Llg c556690Llg = this.d;
                                if (c556690Llg != null) {
                                    c556690Llg.setAlpha(0.0f);
                                }
                                InterfaceC20638415id interfaceC20638415id = this.b;
                                if (interfaceC20638415id != null) {
                                    interfaceC20638415id.LIZ();
                                }
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final float LIZIZ() {
                                return this.c + ScreenUtils.getStatusBarHeight();
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final void LJIIJ(Context context) {
                                Intrinsics.checkNotNullParameter(context, "context");
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final void LJIILL(RelativeLayout parent) {
                                Intrinsics.checkNotNullParameter(parent, "parent");
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final View LJIILIIL(Context context) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                this.a.setVisibility(8);
                                C556690Llg c556690Llg = new C556690Llg(context);
                                this.d = c556690Llg;
                                return c556690Llg;
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final boolean LIZLLL(int i) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("reachedJumpThreshold ");
                                sb.append(i);
                                StringBuilderCache.release(sb);
                                if (Math.abs(i) >= LIZIZ() / 3) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final void LJIIIZ(Context context, boolean z) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                C556690Llg c556690Llg = this.d;
                                if (c556690Llg != null) {
                                    c556690Llg.setAlpha(1.0f);
                                }
                                InterfaceC20638415id interfaceC20638415id = this.b;
                                if (interfaceC20638415id != null) {
                                    interfaceC20638415id.LIZIZ(z);
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(viewInflate, "tipViewContainer");
                                this.a = viewInflate;
                                this.b = r0;
                                this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 146, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final boolean LJ(float f, int i) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("shouldScrollHeader deltaY = ");
                                sb.append(f);
                                StringBuilderCache.release(sb);
                                if (Math.abs(i) > LIZIZ() && f >= 0.0f) {
                                    return false;
                                }
                                return true;
                            }

                            @Override // X.InterfaceC2348861GqH
                            public final void LJIILJJIL(float f, int i) {
                                int i2;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onPullDown totalLength = ");
                                sb.append(i);
                                sb.append(", slot = ");
                                sb.append(f);
                                StringBuilderCache.release(sb);
                                View view2 = this.a;
                                if (i < 0) {
                                    i2 = 0;
                                } else {
                                    i2 = 4;
                                }
                                view2.setVisibility(i2);
                                C556690Llg c556690Llg = this.d;
                                if (c556690Llg != null) {
                                    c556690Llg.setAlpha(Math.abs(i) / LIZIZ());
                                }
                                InterfaceC20638415id interfaceC20638415id = this.b;
                                if (interfaceC20638415id != null) {
                                    interfaceC20638415id.LIZJ(Math.abs(i / LIZIZ()));
                                }
                            }
                        });
                    }
                }
                C20637915iY c20637915iY4 = this.o;
                if (c20637915iY4 != null) {
                    C1025020cfh c1025020cfhLJL = LJL();
                    if (c1025020cfhLJL != null && (qArchLiveData = c1025020cfhLJL.a) != null) {
                        zAreEqual = Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE);
                    }
                    c20637915iY4.LIZIZ(zAreEqual, LJLJJLL());
                }
            }
        }
        LifecycleOwner lifecycleOwner = C1025110cfq.LIZIZ;
        if (lifecycleOwner != null) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(InterfaceC1657920t8V.class, this, lifecycleOwner);
        }
        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
        Fragment fragment = getFragment();
        FeedParam paramP = this.a.getParamP();
        if (paramP != null) {
            eventType = paramP.getEventType();
        } else {
            eventType = null;
        }
        iCleanModeExecutorLJJIIJ.observeNonHolderClean(fragment, eventType, new AObjectS179S0100000_42(this, 87));
        Fragment fragment2 = getFragment();
        if (fragment2 != null && (c1655810t56LJJZ = LJJZ()) != null && (mutableLiveData = c1655810t56LJJZ.y) != null) {
            mutableLiveData.observe(fragment2, new C03EQ(new ALambdaS926S0100000_42(this, 233)));
        }
    }
}
