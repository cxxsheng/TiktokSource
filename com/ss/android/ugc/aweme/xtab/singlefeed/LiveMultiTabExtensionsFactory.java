package com.ss.android.ugc.aweme.xtab.singlefeed;

import X.C1009230cGE;
import X.C1ER4;
import X.C1ER5;
import X.C1ER7;
import X.C1EWD;
import X.C2236211CXo;
import X.C281680AuB;
import X.C920400Zwx;
import X.C940420aTF;
import X.InterfaceC1009080cFz;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.live.settings.LiveFeedMultiTabDreamOptConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xtab.skylight.LiveXTabSkyLightPresenter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LiveMultiTabExtensionsFactory extends AbsLiveTabExtensionsFactory {
    public C1009230cGE i;
    public FullScreenFeedFragment j;

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory
    public final String LJJIIJ() {
        return "homepage_tablive-live_cell";
    }

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory
    public final String LJJIIJZLJL() {
        return "homepage_tablive_live_cell";
    }

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory
    public final String getEventType() {
        return "homepage_tablive";
    }

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory
    public final int getPageType() {
        return 49;
    }

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory, com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009080cFz LJJIFFI() {
        return new InterfaceC1009080cFz() { // from class: X.1ER8
            @Override // X.InterfaceC1009080cFz, X.InterfaceC994470bsQ
            public final String getChannelName() {
                return "live";
            }

            @Override // X.InterfaceC994470bsQ
            public final /* synthetic */ boolean isDarkMode() {
                return true;
            }

            @Override // X.InterfaceC994470bsQ
            public final boolean l3() {
                return true;
            }

            @Override // X.InterfaceC994470bsQ
            public final void s(String str, String str2) {
            }
        };
    }

    public final void LJJIJIIJI() {
        C1009230cGE c1009230cGE = this.i;
        boolean z = false;
        if (c1009230cGE != null && c1009230cGE.a) {
            z = true;
        }
        EventBusWrapper.post(new C920400Zwx(z));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory$getSkyViewProviderForDefault$1] */
    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory, com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final SkyViewProvider LJIJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new SkyViewProvider() { // from class: com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory$getSkyViewProviderForDefault$1
                public boolean a = true;
                public LiveXTabSkyLightPresenter b;

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final String CR() {
                    return "直播发现";
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final void WR(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider, X.InterfaceC994480bsR
                public final String f1() {
                    return "";
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final String fz() {
                    return "";
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final void qN() {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final boolean IQ() {
                    if (C2236211CXo.LIZ() && !LiveFeedMultiTabDreamOptConfig.LIZ()) {
                        return true;
                    }
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final boolean kJ() {
                    if (C2236211CXo.LIZ() && !LiveFeedMultiTabDreamOptConfig.LIZ()) {
                        return true;
                    }
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final void jT() {
                    this.c.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("enter_from_merge", "homepage_tablive");
                    bundle.putString("user_id", AccountProxyService.userService().getCurUserId());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_find_click", bundle, "com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory", "com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory", "logLiveFindClick", "()V", "0");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final void Ln(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final Drawable KQ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return context.getResources().getDrawable(R.drawable.__res_0x7f0842ec);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final void LJJIIJ(View view) {
                    if (view instanceof C1ER7) {
                        C1EWD.LIZJ(4, "LiveXTabSkyLight_", "onPageRefresh");
                        ((C1ER7) view).onPageRefresh();
                        LiveXTabSkyLightPresenter liveXTabSkyLightPresenter = this.b;
                        if (liveXTabSkyLightPresenter != null) {
                            liveXTabSkyLightPresenter.LIZ(true, false);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final void vg(View view) {
                    if (view instanceof C1ER7) {
                        ((C1ER7) view).LJIILIIL();
                        C1EWD.LIZJ(4, "LiveXTabSkyLight_", "onFragmentPause");
                        LiveXTabSkyLightPresenter liveXTabSkyLightPresenter = this.b;
                        if (liveXTabSkyLightPresenter != null) {
                            Disposable disposable = liveXTabSkyLightPresenter.LIZLLL;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            liveXTabSkyLightPresenter.LIZLLL = null;
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final void gF(View view) {
                    if (view instanceof C1ER7) {
                        ((C1ER7) view).LJIJJLI();
                        C1EWD.LIZJ(4, "LiveXTabSkyLight_", "onFragmentResume");
                        LiveXTabSkyLightPresenter liveXTabSkyLightPresenter = this.b;
                        if (liveXTabSkyLightPresenter != null) {
                            liveXTabSkyLightPresenter.LIZJ();
                        }
                    }
                    LiveMultiTabExtensionsFactory liveMultiTabExtensionsFactory = this.c;
                    C1009230cGE c1009230cGE = liveMultiTabExtensionsFactory.i;
                    if (c1009230cGE != null && c1009230cGE.b) {
                        liveMultiTabExtensionsFactory.LJJIIZI();
                    }
                    LiveMultiTabExtensionsFactory liveMultiTabExtensionsFactory2 = this.c;
                    C1009230cGE c1009230cGE2 = liveMultiTabExtensionsFactory2.i;
                    if (c1009230cGE2 != null && c1009230cGE2.a) {
                        liveMultiTabExtensionsFactory2.LJJIJ();
                    }
                    this.c.LJJIJIIJI();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final void Gf(C1ER5 controller, View view) {
                    LiveXTabSkyLightPresenter liveXTabSkyLightPresenter;
                    Intrinsics.checkNotNullParameter(controller, "controller");
                    if ((view instanceof C1ER7) && (liveXTabSkyLightPresenter = this.b) != null) {
                        liveXTabSkyLightPresenter.LJI = controller;
                    }
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final void Ot(View view, List<? extends Aweme> data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    LJJIIJ(view);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final void II(Context context, View view) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.c.LJJIIZI();
                    if (view instanceof C1ER7) {
                        ((C1ER7) view).LLII();
                        C1EWD.LIZJ(4, "LiveXTabSkyLight_", "onSkyViewHide");
                        LiveXTabSkyLightPresenter liveXTabSkyLightPresenter = this.b;
                        if (liveXTabSkyLightPresenter != null) {
                            Disposable disposable = liveXTabSkyLightPresenter.LIZLLL;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            liveXTabSkyLightPresenter.LIZLLL = null;
                        }
                    }
                    this.c.LJJIJIIJI();
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final View ec(Context context, InterfaceC1659530tB6 feedContext) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                    if (C2236211CXo.LIZ() && !LiveFeedMultiTabDreamOptConfig.LIZ()) {
                        LiveXTabSkyLightPresenter liveXTabSkyLightPresenter = new LiveXTabSkyLightPresenter();
                        this.b = liveXTabSkyLightPresenter;
                        liveXTabSkyLightPresenter.LJII = new ALambdaS877S0100000_46(this.c, 1005);
                        C940420aTF c940420aTF = new C940420aTF(context);
                        LiveMultiTabExtensionsFactory liveMultiTabExtensionsFactory = this.c;
                        LiveXTabSkyLightPresenter liveXTabSkyLightPresenter2 = this.b;
                        if (liveXTabSkyLightPresenter2 != null) {
                            liveXTabSkyLightPresenter2.LJ = c940420aTF;
                        }
                        c940420aTF.setSkylightShowingAction(new ALambdaS877S0100000_46(liveMultiTabExtensionsFactory, 1006));
                        return c940420aTF;
                    }
                    return null;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                public final void CO(Context context, String str, View view) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.c.LJJIJ();
                    if (view instanceof C1ER7) {
                        ((C1ER7) view).onSkyLightShow();
                        C1EWD.LIZJ(4, "LiveXTabSkyLight_", "onSkyViewShow");
                        LiveXTabSkyLightPresenter liveXTabSkyLightPresenter = this.b;
                        if (liveXTabSkyLightPresenter != null) {
                            liveXTabSkyLightPresenter.LIZJ();
                        }
                    }
                    this.c.LJJIJIIJI();
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[PHI: r4
                  0x0055: PHI (r4v2 com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment) = 
                  (r4v1 com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment)
                  (r4v3 com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment)
                 binds: [B:11:0x0036, B:17:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void yo(android.view.View r11, java.lang.String r12, java.lang.String r13) {
                    /*
                        r10 = this;
                        java.lang.String r3 = "livesdk_enter_homepage_tablive"
                        com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                        java.lang.String r1 = ""
                        if (r13 != 0) goto Lb
                        r13 = r1
                    Lb:
                        java.lang.String r0 = "enter_method"
                        r2.appendParam(r0, r13)
                        if (r12 != 0) goto L13
                        r12 = r1
                    L13:
                        java.lang.String r0 = "enter_from_merge"
                        r2.appendParam(r0, r12)
                        java.util.Map r4 = r2.builder()
                        java.lang.String r5 = "com.ss.android.ugc.aweme.xtab.LiveTabLogUtils"
                        java.lang.String r6 = "com.ss.android.ugc.aweme.xtab.LiveTabLogUtils"
                        java.lang.String r7 = "enterHomepageMultiTabLive"
                        java.lang.String r8 = "(Ljava/lang/String;Ljava/lang/String;)V"
                        java.lang.String r9 = "0"
                        com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
                        boolean r0 = r11 instanceof X.C1ER7
                        r3 = 0
                        if (r0 == 0) goto L93
                        com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory r2 = r10.c
                        android.content.Context r0 = r11.getContext()
                        com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment r4 = r2.j
                        if (r4 != 0) goto L55
                        android.app.Activity r1 = com.ss.android.ugc.aweme.base.utils.ViewUtils.getActivity(r0)
                        boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
                        if (r0 == 0) goto L74
                        androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
                        if (r1 == 0) goto L74
                        androidx.fragment.app.FragmentManager r1 = r1.getSupportFragmentManager()
                        java.lang.String r0 = "getSupportFragmentManager(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment r4 = r2.LJJIIZ(r1)
                        r2.j = r4
                        if (r4 == 0) goto L74
                    L55:
                        com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory r0 = r10.c
                        X.0cGE r1 = r0.i
                        if (r1 == 0) goto L74
                        androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r1.l
                        if (r0 == 0) goto L74
                        if (r1 == 0) goto L74
                        androidx.lifecycle.MutableLiveData<java.lang.Integer> r2 = r1.l
                        if (r2 == 0) goto L74
                        kotlin.jvm.internal.ALambdaS933S0100000_49 r1 = new kotlin.jvm.internal.ALambdaS933S0100000_49
                        r0 = 291(0x123, float:4.08E-43)
                        r1.<init>(r11, r0)
                        X.03EK r0 = new X.03EK
                        r0.<init>(r1)
                        r2.observe(r4, r0)
                    L74:
                        X.1ER7 r11 = (X.C1ER7) r11
                        r11.LLLFFI()
                        boolean r0 = r10.a
                        if (r0 != 0) goto L93
                        java.lang.String r2 = "LiveXTabSkyLight_"
                        java.lang.String r1 = "onPageEnter"
                        r0 = 4
                        X.C1EWD.LIZJ(r0, r2, r1)
                        com.ss.android.ugc.aweme.xtab.skylight.LiveXTabSkyLightPresenter r0 = r10.b
                        if (r0 == 0) goto L8c
                        r0.LIZ(r3, r3)
                    L8c:
                        com.ss.android.ugc.aweme.xtab.skylight.LiveXTabSkyLightPresenter r0 = r10.b
                        if (r0 == 0) goto L93
                        r0.LIZJ()
                    L93:
                        r10.a = r3
                        com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory r1 = r10.c
                        X.0cGE r0 = r1.i
                        r2 = 1
                        if (r0 == 0) goto La3
                        boolean r0 = r0.b
                        if (r0 != r2) goto La3
                        r1.LJJIIZI()
                    La3:
                        com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory r1 = r10.c
                        X.0cGE r0 = r1.i
                        if (r0 == 0) goto Lb0
                        boolean r0 = r0.a
                        if (r0 != r2) goto Lb0
                        r1.LJJIJ()
                    Lb0:
                        com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory r0 = r10.c
                        r0.LJJIJIIJI()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory$getSkyViewProviderForDefault$1.yo(android.view.View, java.lang.String, java.lang.String):void");
                }
            };
        }
        return (SkyViewProvider) callScope.getCallResult().value;
    }

    public final void LJJIIZI() {
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", "homepage_tablive");
        bundle.putString("user_id", AccountProxyService.userService().getCurUserId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_find_show", bundle, "com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory", "com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory", "logLiveFindShow", "()V", "0");
    }

    public final void LJJIJ() {
        C1009230cGE c1009230cGE = this.i;
        if ((c1009230cGE != null && c1009230cGE.a) || (!C1ER4.LIZ.getBoolean("live_tab_sky_has_auto_showed", false))) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from_merge", "homepage_xlive");
            bundle.putString("user_id", AccountProxyService.userService().getCurUserId());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_content_window_show", bundle, "com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory", "com.ss.android.ugc.aweme.xtab.singlefeed.LiveMultiTabExtensionsFactory", "logLiveSkylightShow", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory, com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final void LJIJJLI(C1009230cGE c1009230cGE) {
        this.i = c1009230cGE;
    }

    public final FullScreenFeedFragment LJJIIZ(FragmentManager fragmentManager) {
        boolean z;
        int size;
        List listLIZ = C281680AuB.LIZ(fragmentManager);
        if (listLIZ != null && !listLIZ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && listLIZ.size() - 1 >= 0) {
            while (true) {
                int i = size - 1;
                Fragment fragment = (Fragment) listLIZ.get(size);
                if (fragment instanceof FullScreenFeedFragment) {
                    FullScreenFeedFragment fullScreenFeedFragment = (FullScreenFeedFragment) fragment;
                    if (TextUtils.equals(fullScreenFeedFragment.d, "homepage_tablive")) {
                        return fullScreenFeedFragment;
                    }
                }
                if (fragment.isAdded()) {
                    FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                    FullScreenFeedFragment fullScreenFeedFragmentLJJIIZ = LJJIIZ(childFragmentManager);
                    if (fullScreenFeedFragmentLJJIIZ != null) {
                        return fullScreenFeedFragmentLJJIIZ;
                    }
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        return null;
    }
}
