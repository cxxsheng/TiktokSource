package com.ss.android.ugc.aweme.ad.feed.quickpendant.uimodule;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BaseUIModule;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.presenter.normalad.PendantAnimFactory;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes28.dex */
public final class PendantLottieModule extends BaseUIModule {
    public final List<BasePendantPresenter> b = CollectionsKt__CollectionsKt.listOf((Object[]) new BasePendantPresenter[]{new BasePendantPresenter() { // from class: X.18kq
        public final C21615119bm d = new C21615119bm();

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final boolean V(QModel qModel) {
            String strLIZ = C21417818l3.LIZ(qModel);
            if (!C21417818l3.LIZIZ(strLIZ, ProfileManager.VERSION)) {
                return false;
            }
            Intrinsics.checkNotNullParameter(strLIZ, "<this>");
            if (!StringsKt__StringsJVMKt.endsWith$default(strLIZ, "2", false, 2, null)) {
                return false;
            }
            return true;
        }

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter, android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                W(this, view);
            } else {
                OperateMonitor.onClick(view, C21416518kq.class.getName());
                W(this, view);
            }
        }

        public static void W(C21416518kq c21416518kq, View view) {
            Context context;
            Aweme aweme;
            c21416518kq.getClass();
            C196Y c196y = C196Y.LIZIZ;
            String simpleName = null;
            if (view != null) {
                context = view.getContext();
            } else {
                context = null;
            }
            C21417318ky c21417318ky = c21416518kq.a;
            if (c21417318ky != null) {
                aweme = c21417318ky.c;
            } else {
                aweme = null;
            }
            c196y.LIZLLL(context, aweme, c21416518kq.d, 9, new InterfaceC1564960qiZ() { // from class: X.18kr
                @Override // X.InterfaceC1564960qiZ
                public final void LIZ(int i) {
                }

                @Override // X.InterfaceC1564960qiZ
                public final /* synthetic */ void LIZIZ() {
                }
            });
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(c21416518kq.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.qui19.pre.bigday.BigDayLottiePresenter", "com_ss_android_ugc_aweme_ad_feed_quickpendant_presenter_bigday_BigDayLottiePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final void U(Aweme aweme, String str, boolean z) {
            String redSourceUrl;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            BasePendantPresenter.Companion companion = BasePendantPresenter.c;
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                redSourceUrl = awemeRawAdLIZIZ.getRedSourceUrl();
            } else {
                redSourceUrl = null;
            }
            AnimationImageView animationImageView = (AnimationImageView) getQuery().view();
            companion.getClass();
            BasePendantPresenter.Companion.LIZ(aweme, redSourceUrl, animationImageView, z, null);
        }
    }, new BasePendantPresenter() { // from class: X.18ks
        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter, android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                W(this, view);
            } else {
                OperateMonitor.onClick(view, C21416718ks.class.getName());
                W(this, view);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean V(com.ss.android.ugc.aweme.kiwi.model.QModel r8) {
            /*
                r7 = this;
                java.lang.String r2 = X.C21417818l3.LIZ(r8)
                java.lang.String r1 = "2"
                boolean r0 = X.C21417818l3.LIZIZ(r2, r1)
                r6 = 0
                r5 = 2
                r4 = 0
                if (r0 == 0) goto L43
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                boolean r0 = kotlin.text.StringsKt.endsWith$default(r2, r1, r4, r5, r6)
                if (r0 == 0) goto L43
                r3 = 1
            L1b:
                boolean r2 = r8 instanceof X.C21417318ky
                if (r2 == 0) goto L41
                r0 = r8
                X.18ky r0 = (X.C21417318ky) r0
                if (r0 == 0) goto L41
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
            L26:
                boolean r1 = X.C21417418kz.LIZ(r0)
                if (r2 == 0) goto L36
                X.18ky r8 = (X.C21417318ky) r8
                if (r8 == 0) goto L36
                int r0 = r8.e
                java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            L36:
                if (r1 == 0) goto L45
                if (r6 == 0) goto L40
                int r0 = r6.intValue()
                if (r0 == r5) goto L45
            L40:
                return r4
            L41:
                r0 = r6
                goto L26
            L43:
                r3 = 0
                goto L1b
            L45:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C21416718ks.V(com.ss.android.ugc.aweme.kiwi.model.QModel):boolean");
        }

        public static void W(C21416718ks c21416718ks, View view) {
            Aweme aweme;
            String str;
            Context context;
            C21417318ky c21417318ky = c21416718ks.a;
            String simpleName = null;
            if (c21417318ky != null && (aweme = c21417318ky.c) != null) {
                InterfaceC21417518l0 interfaceC21417518l0 = (InterfaceC21417518l0) c21416718ks.b.getValue();
                if (interfaceC21417518l0 != null) {
                    if (view != null) {
                        context = view.getContext();
                    } else {
                        context = null;
                    }
                    interfaceC21417518l0.LJI(context, aweme);
                }
                C21417318ky c21417318ky2 = c21416718ks.a;
                if (c21417318ky2 != null) {
                    str = c21417318ky2.b;
                } else {
                    str = null;
                }
                C1978107iC.onEvent("click_brand_sticker", str, aweme, null);
                C1978107iC.LIZ(aweme, "click");
            }
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(c21416718ks.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.qui19.pre.normalad.NormalAdLottiePresenter", "com_ss_android_ugc_aweme_ad_feed_quickpendant_presenter_normalad_NormalAdLottiePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final void U(Aweme aweme, String str, boolean z) {
            Aweme aweme2;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            C21417318ky c21417318ky = this.a;
            String sourceUrlLottie = null;
            if (c21417318ky != null) {
                aweme2 = c21417318ky.c;
            } else {
                aweme2 = null;
            }
            if (C21417418kz.LIZ(aweme2)) {
                getQuery().view().setAlpha(0.0f);
            }
            BasePendantPresenter.Companion companion = BasePendantPresenter.c;
            CommerceActivityStruct activityPendant = aweme.getActivityPendant();
            if (activityPendant != null) {
                sourceUrlLottie = activityPendant.getSourceUrlLottie();
            }
            AnimationImageView animationImageView = (AnimationImageView) getQuery().view();
            Runnable runnable = new Runnable() { // from class: X.18kt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Aweme aweme3;
                    C21416718ks c21416718ks = this.a;
                    C21417318ky c21417318ky2 = c21416718ks.a;
                    if (c21417318ky2 != null) {
                        aweme3 = c21417318ky2.c;
                    } else {
                        aweme3 = null;
                    }
                    if (C21417418kz.LIZ(aweme3)) {
                        View view = c21416718ks.getQuery().view();
                        PendantAnimFactory.LIZ(view).invoke();
                        view.setAlpha(1.0f);
                    }
                    C21417318ky c21417318ky3 = this.a.a;
                    if (c21417318ky3 != null) {
                        C1978107iC.onEvent("show_brand_sticker", c21417318ky3.b, c21417318ky3.c, null);
                        C1978107iC.LIZ(c21417318ky3.c, "show");
                    }
                }
            };
            companion.getClass();
            BasePendantPresenter.Companion.LIZ(aweme, sourceUrlLottie, animationImageView, z, runnable);
        }
    }});

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PendantLottieModule";
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BaseUIModule
    public final List<BasePendantPresenter> LJIIZILJ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1e02, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
