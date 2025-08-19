package com.ss.android.ugc.aweme.ad.feed.quickpendant.uimodule;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BaseUIModule;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.presenter.normalad.PendantAnimFactory;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentMonitorLogService;
import com.ss.android.ugc.aweme.commercialize.service.IAdComponentMonitorLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SpecialSticker;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes40.dex */
public final class PendantImageModule extends BaseUIModule {
    public final List<BasePendantPresenter> b = CollectionsKt__CollectionsKt.listOf((Object[]) new BasePendantPresenter[]{new BasePendantPresenter() { // from class: X.18ko
        public final C21615119bm d = new C21615119bm();

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final boolean V(QModel qModel) {
            String strLIZ = C21417818l3.LIZ(qModel);
            if (!C21417818l3.LIZIZ(strLIZ, ProfileManager.VERSION)) {
                return false;
            }
            Intrinsics.checkNotNullParameter(strLIZ, "<this>");
            if (!StringsKt__StringsJVMKt.endsWith$default(strLIZ, ProfileManager.VERSION, false, 2, null)) {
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
                OperateMonitor.onClick(view, C21416318ko.class.getName());
                W(this, view);
            }
        }

        public static void W(C21416318ko c21416318ko, View view) {
            Context context;
            Aweme aweme;
            c21416318ko.getClass();
            C196Y c196y = C196Y.LIZIZ;
            String simpleName = null;
            if (view != null) {
                context = view.getContext();
            } else {
                context = null;
            }
            C21417318ky c21417318ky = c21416318ko.a;
            if (c21417318ky != null) {
                aweme = c21417318ky.c;
            } else {
                aweme = null;
            }
            c196y.LIZLLL(context, aweme, c21416318ko.d, 9, new InterfaceC1564960qiZ() { // from class: X.18kp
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
                    sb.append(c21416318ko.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.qui19.pre.bigday.BigDayImagePresenter", "com_ss_android_ugc_aweme_ad_feed_quickpendant_presenter_bigday_BigDayImagePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final void U(final Aweme aweme, String str, final boolean z) {
            UrlModel redImageUrl;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && (redImageUrl = awemeRawAdLIZIZ.getRedImageUrl()) != null) {
                final IAdComponentMonitorLogService iAdComponentMonitorLogServiceLJ = AdComponentMonitorLogService.LJ();
                C1883930z12.LIZ((SimpleDraweeView) getQuery().view(), redImageUrl, new BaseControllerListener<Object>() { // from class: X.0XZW
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str2, Throwable th) {
                        AwemeRawAd awemeRawAdLIZIZ2;
                        if (!z && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                            iAdComponentMonitorLogServiceLJ.LIZLLL(1, awemeRawAdLIZIZ2.getCreativeId(), "preload_result", awemeRawAdLIZIZ2.getLogExtra(), aweme.getAid());
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onSubmit(String str2, Object obj) {
                        AwemeRawAd awemeRawAdLIZIZ2;
                        if (!z && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                            iAdComponentMonitorLogServiceLJ.LIZLLL(-1, awemeRawAdLIZIZ2.getCreativeId(), "preload_start", awemeRawAdLIZIZ2.getLogExtra(), aweme.getAid());
                        }
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                        AwemeRawAd awemeRawAdLIZIZ2;
                        if (!z && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                            iAdComponentMonitorLogServiceLJ.LIZLLL(0, awemeRawAdLIZIZ2.getCreativeId(), "preload_result", awemeRawAdLIZIZ2.getLogExtra(), aweme.getAid());
                        }
                    }
                });
            }
        }
    }, new BasePendantPresenter() { // from class: X.18kx
        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final boolean V(QModel qModel) {
            return C21417818l3.LIZIZ(C21417818l3.LIZ(qModel), "3");
        }

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter, android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                W(this, view);
            } else {
                OperateMonitor.onClick(view, C21417218kx.class.getName());
                W(this, view);
            }
        }

        public static void W(C21417218kx c21417218kx, View view) {
            Aweme aweme;
            Context context;
            C21417318ky c21417318ky = c21417218kx.a;
            String simpleName = null;
            if (c21417318ky != null && (aweme = c21417318ky.c) != null) {
                C1978107iC.onEvent("click_torch_icon", c21417318ky.b, aweme, null);
                InterfaceC21417518l0 interfaceC21417518l0 = (InterfaceC21417518l0) c21417218kx.b.getValue();
                if (interfaceC21417518l0 != null) {
                    if (view != null) {
                        context = view.getContext();
                    } else {
                        context = null;
                    }
                    interfaceC21417518l0.LIZIZ(context, aweme);
                }
            }
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(c21417218kx.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.qui19.pre.DouPlusTorchPresenter", "com_ss_android_ugc_aweme_ad_feed_quickpendant_presenter_DouPlusTorchPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final void U(Aweme aweme, String str, boolean z) {
            UrlModel image;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            CommerceActivityStruct activityPendant = aweme.getActivityPendant();
            if (activityPendant != null && (image = activityPendant.getImage()) != null) {
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) getQuery().view();
                C1883930z12.LIZ(simpleDraweeView, image, new C1329280kaR(simpleDraweeView));
            }
            if (z) {
                C1978107iC.onEvent("show_torch_icon", str, aweme, null);
            }
        }
    }, new BasePendantPresenter() { // from class: X.18kv
        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        public final void onUnBind() {
            Aweme aweme;
            CommerceActivityStruct activityPendant;
            UrlModel image;
            super.onUnBind();
            C21417318ky c21417318ky = this.a;
            if (c21417318ky != null && (aweme = c21417318ky.c) != null && (activityPendant = aweme.getActivityPendant()) != null && (image = activityPendant.getImage()) != null) {
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) getQuery().view();
                C1883930z12.LIZ(simpleDraweeView, image, new C1329280kaR(simpleDraweeView));
            }
        }

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter, android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                W(this, view);
            } else {
                OperateMonitor.onClick(view, C21417018kv.class.getName());
                W(this, view);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean V(com.ss.android.ugc.aweme.kiwi.model.QModel r8) {
            /*
                r7 = this;
                java.lang.String r1 = X.C21417818l3.LIZ(r8)
                java.lang.String r0 = "2"
                boolean r0 = X.C21417818l3.LIZIZ(r1, r0)
                r6 = 0
                r5 = 2
                r4 = 0
                if (r0 == 0) goto L45
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                java.lang.String r0 = "1"
                boolean r0 = kotlin.text.StringsKt.endsWith$default(r1, r0, r4, r5, r6)
                if (r0 == 0) goto L45
                r3 = 1
            L1d:
                boolean r2 = r8 instanceof X.C21417318ky
                if (r2 == 0) goto L43
                r0 = r8
                X.18ky r0 = (X.C21417318ky) r0
                if (r0 == 0) goto L43
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.c
            L28:
                boolean r1 = X.C21417418kz.LIZ(r0)
                if (r2 == 0) goto L38
                X.18ky r8 = (X.C21417318ky) r8
                if (r8 == 0) goto L38
                int r0 = r8.e
                java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            L38:
                if (r1 == 0) goto L47
                if (r6 == 0) goto L42
                int r0 = r6.intValue()
                if (r0 == r5) goto L47
            L42:
                return r4
            L43:
                r0 = r6
                goto L28
            L45:
                r3 = 0
                goto L1d
            L47:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C21417018kv.V(com.ss.android.ugc.aweme.kiwi.model.QModel):boolean");
        }

        public static void W(C21417018kv c21417018kv, View view) {
            Aweme aweme;
            String str;
            Context context;
            C21417318ky c21417318ky = c21417018kv.a;
            String simpleName = null;
            if (c21417318ky != null && (aweme = c21417318ky.c) != null) {
                InterfaceC21417518l0 interfaceC21417518l0 = (InterfaceC21417518l0) c21417018kv.b.getValue();
                if (interfaceC21417518l0 != null) {
                    if (view != null) {
                        context = view.getContext();
                    } else {
                        context = null;
                    }
                    interfaceC21417518l0.LJI(context, aweme);
                }
                C21417318ky c21417318ky2 = c21417018kv.a;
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
                    sb.append(c21417018kv.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.qui19.pre.normalad.NormalAdImagePresenter", "com_ss_android_ugc_aweme_ad_feed_quickpendant_presenter_normalad_NormalAdImagePresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final void U(Aweme aweme, String str, boolean z) {
            UrlModel image;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            CommerceActivityStruct activityPendant = aweme.getActivityPendant();
            if (activityPendant != null) {
                image = activityPendant.getImage();
            } else {
                image = null;
            }
            RemoteImageView remoteImageView = (RemoteImageView) getQuery().view();
            C1883930z12.LIZ(remoteImageView, image, new C1329280kaR(remoteImageView) { // from class: X.18ku
                @Override // X.C1329280kaR, com.facebook.drawee.controller.ControllerListener
                public final /* bridge */ /* synthetic */ void onFinalImageSet(String str2, ImageInfo imageInfo, Animatable animatable) {
                    onFinalImageSet(str2, imageInfo, animatable);
                }

                @Override // X.C1329280kaR
                /* renamed from: LIZ */
                public final void onFinalImageSet(String str2, ImageInfo imageInfo, Animatable animatable) {
                    Aweme aweme2;
                    Aweme aweme3;
                    C21417318ky c21417318ky;
                    super.onFinalImageSet(str2, imageInfo, animatable);
                    C21417018kv c21417018kv = this;
                    C21417318ky c21417318ky2 = c21417018kv.a;
                    if (c21417318ky2 != null) {
                        aweme2 = c21417318ky2.c;
                    } else {
                        aweme2 = null;
                    }
                    if (C21417418kz.LIZ(aweme2)) {
                        PendantAnimFactory.LIZ(c21417018kv.getQuery().view()).invoke();
                    }
                    C21417018kv c21417018kv2 = this;
                    C21417318ky c21417318ky3 = c21417018kv2.a;
                    if (c21417318ky3 != null && (aweme3 = c21417318ky3.c) != null && aweme3.getActivityPendant() != null && (c21417318ky = c21417018kv2.a) != null && c21417318ky.a) {
                        C1978107iC.onEvent("show_brand_sticker", c21417318ky.b, c21417318ky.c, null);
                        C1978107iC.LIZ(c21417318ky.c, "show");
                    }
                }
            });
        }
    }, new BasePendantPresenter() { // from class: X.18kw
        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final boolean V(QModel qModel) {
            return C21417818l3.LIZIZ(C21417818l3.LIZ(qModel), "4");
        }

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter, android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                W(this, view);
            } else {
                OperateMonitor.onClick(view, C21417118kw.class.getName());
                W(this, view);
            }
        }

        public final void X(String str) {
            Aweme aweme;
            String stickerId;
            C21417318ky c21417318ky = this.a;
            if (c21417318ky != null && (aweme = c21417318ky.c) != null) {
                String str2 = c21417318ky.b;
                SpecialSticker specialSticker = aweme.getSpecialSticker();
                if (specialSticker != null) {
                    stickerId = specialSticker.getStickerId();
                } else {
                    stickerId = null;
                }
                C1978107iC.onEvent(str, str2, aweme, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sticker_id", stickerId)));
            }
        }

        public static void W(C21417118kw c21417118kw, View view) {
            Aweme aweme;
            InterfaceC21417518l0 interfaceC21417518l0;
            Context context;
            C21417318ky c21417318ky = c21417118kw.a;
            String simpleName = null;
            if (c21417318ky != null && (aweme = c21417318ky.c) != null && (interfaceC21417518l0 = (InterfaceC21417518l0) c21417118kw.b.getValue()) != null) {
                if (view != null) {
                    context = view.getContext();
                } else {
                    context = null;
                }
                if (interfaceC21417518l0.LJIIJ(context, aweme)) {
                    c21417118kw.X("click_brand_sticker");
                }
            }
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(c21417118kw.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.qui19.pre.StickerPendantPresenter", "com_ss_android_ugc_aweme_ad_feed_quickpendant_presenter_StickerPendantPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BasePendantPresenter
        public final void U(Aweme aweme, String str, boolean z) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            SpecialSticker specialSticker = aweme.getSpecialSticker();
            if (specialSticker != null) {
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) getQuery().view();
                C1883930z12.LIZ(simpleDraweeView, specialSticker.getIconUrl(), new C1329280kaR(simpleDraweeView));
            }
            if (z) {
                X("show_brand_sticker");
            }
        }
    }});

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PendantImageModule";
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.quickpendant.base.BaseUIModule
    public final List<BasePendantPresenter> LJIIZILJ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1e01, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
