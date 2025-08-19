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
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LiveXTabExtensionsFactory extends AbsLiveTabExtensionsFactory {
    public C1009230cGE i;
    public FullScreenFeedFragment j;

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory
    public final String LJJIIJ() {
        return "homepage_xlive-live_cell";
    }

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory
    public final String LJJIIJZLJL() {
        return "homepage_xlive_live_cell";
    }

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory
    public final String getEventType() {
        return "homepage_xlive";
    }

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory
    public final int getPageType() {
        return 46;
    }

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory, com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final SkyViewProvider LJIJ() {
        return new SkyViewProvider() { // from class: com.ss.android.ugc.aweme.xtab.singlefeed.LiveXTabExtensionsFactory$getSkyViewProvider$1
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
                bundle.putString("enter_from_merge", "homepage_xlive");
                bundle.putString("user_id", AccountProxyService.userService().getCurUserId());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_find_click", bundle, "com.ss.android.ugc.aweme.xtab.singlefeed.LiveXTabExtensionsFactory", "com.ss.android.ugc.aweme.xtab.singlefeed.LiveXTabExtensionsFactory", "logLiveFindClick", "()V", "0");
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
                    C1EWD.LIZJ(4, "LiveXTabSkyLight_", "onFragmentPause");
                    ((C1ER7) view).LJIILIIL();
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
                    C1EWD.LIZJ(4, "LiveXTabSkyLight_", "onFragmentResume");
                    ((C1ER7) view).LJIJJLI();
                    LiveXTabSkyLightPresenter liveXTabSkyLightPresenter = this.b;
                    if (liveXTabSkyLightPresenter != null) {
                        liveXTabSkyLightPresenter.LIZJ();
                    }
                }
                LiveXTabExtensionsFactory liveXTabExtensionsFactory = this.c;
                C1009230cGE c1009230cGE = liveXTabExtensionsFactory.i;
                if (c1009230cGE != null && c1009230cGE.b) {
                    liveXTabExtensionsFactory.LJJIIZI();
                }
                LiveXTabExtensionsFactory liveXTabExtensionsFactory2 = this.c;
                C1009230cGE c1009230cGE2 = liveXTabExtensionsFactory2.i;
                if (c1009230cGE2 != null && c1009230cGE2.a) {
                    liveXTabExtensionsFactory2.LJJIJ();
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
                    C1EWD.LIZJ(4, "LiveXTabSkyLight_", "onSkyViewHide");
                    ((C1ER7) view).LLII();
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
                    liveXTabSkyLightPresenter.LJII = new ALambdaS877S0100000_46(this.c, 1007);
                    C940420aTF c940420aTF = new C940420aTF(context);
                    LiveXTabExtensionsFactory liveXTabExtensionsFactory = this.c;
                    LiveXTabSkyLightPresenter liveXTabSkyLightPresenter2 = this.b;
                    if (liveXTabSkyLightPresenter2 != null) {
                        liveXTabSkyLightPresenter2.LJ = c940420aTF;
                    }
                    c940420aTF.setSkylightShowingAction(new ALambdaS877S0100000_46(liveXTabExtensionsFactory, 1008));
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
            /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00cd A[PHI: r5
              0x00cd: PHI (r5v5 com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment) = 
              (r5v4 com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment)
              (r5v6 com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment)
             binds: [B:41:0x00ae, B:47:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0131 A[PHI: r14 r15
              0x0131: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v7 java.lang.String) binds: [B:76:0x012d, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]
              0x0131: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v8 java.lang.String) binds: [B:76:0x012d, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void yo(android.view.View r13, java.lang.String r14, java.lang.String r15) {
                /*
                    Method dump skipped, instructions count: 326
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.singlefeed.LiveXTabExtensionsFactory$getSkyViewProvider$1.yo(android.view.View, java.lang.String, java.lang.String):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory, com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory
    public final InterfaceC1009080cFz LJJIFFI() {
        return new InterfaceC1009080cFz() { // from class: X.1ER9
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

    public final void LJJIIZI() {
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", "homepage_xlive");
        bundle.putString("user_id", AccountProxyService.userService().getCurUserId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_find_show", bundle, "com.ss.android.ugc.aweme.xtab.singlefeed.LiveXTabExtensionsFactory", "com.ss.android.ugc.aweme.xtab.singlefeed.LiveXTabExtensionsFactory", "logLiveFindShow", "()V", "0");
    }

    public final void LJJIJ() {
        C1009230cGE c1009230cGE = this.i;
        if ((c1009230cGE != null && c1009230cGE.a) || (!C1ER4.LIZ.getBoolean("live_tab_sky_has_auto_showed", false))) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from_merge", "homepage_xlive");
            bundle.putString("user_id", AccountProxyService.userService().getCurUserId());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_content_window_show", bundle, "com.ss.android.ugc.aweme.xtab.singlefeed.LiveXTabExtensionsFactory", "com.ss.android.ugc.aweme.xtab.singlefeed.LiveXTabExtensionsFactory", "logLiveSkylightShow", "()V", "0");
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
                    if (TextUtils.equals(fullScreenFeedFragment.d, "homepage_xlive")) {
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
