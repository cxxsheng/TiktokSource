package com.ss.android.ugc.aweme.commercialize.profile.impl;

import X.C085A;
import X.C0XNL;
import X.C0YX3;
import X.C1031830cqg;
import X.C1033110csk;
import X.C1034350cuk;
import X.C1069490dpQ;
import X.C10788043r;
import X.C11B4;
import X.C1544500qBZ;
import X.C19354010gx;
import X.C193I;
import X.C19774212If;
import X.C19774512Ii;
import X.C19818112Zc;
import X.C21403518ik;
import X.C879350YUw;
import X.InterfaceC1564960qiZ;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.settings.ButtonTextConfig;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.profile.impl.ProfileAdBottomLayout;
import com.ss.android.ugc.aweme.commercialize.service.AdLargeFontServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class ProfileAdBottomLayout extends AbsProfileAdBottomLayout {
    public final LinearLayout g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Animator f9201m;
    public C19774512Ii n;
    public final C19774212If o;

    @Override // X.InterfaceC19353910gw
    public final void unBind() {
        LIZIZ();
    }

    public final void LIZIZ() {
        Animator animator = this.f9201m;
        if (animator != null) {
            Intrinsics.checkNotNull(animator);
            if (animator.isRunning()) {
                Animator animator2 = this.f9201m;
                if (animator2 != null) {
                    animator2.cancel();
                }
                Animator animator3 = this.f9201m;
                if (animator3 != null) {
                    animator3.removeAllListeners();
                }
                this.f9201m = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.12Ii] */
    @Override // X.InterfaceC19353910gw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R0() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = r9.e
            if (r8 == 0) goto L6a
            boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJII(r8)
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r2 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            r7 = 0
            if (r1 == 0) goto L6b
            com.ss.android.ugc.aweme.feed.model.PkgInfos r0 = r1.getPkgInfos()
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.feed.model.PkgInfos r0 = r1.getPkgInfos()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.getJumpWeb()
            if (r0 == 0) goto L6b
            r0 = 1
        L29:
            boolean r0 = X.C193I.LJIILIIL(r2, r0)
            if (r0 != 0) goto L6a
            com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService r0 = com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate.LJIIL()
            X.12Ic r6 = r0.getDownloadDepend()
            com.ss.android.download.api.ITTDownloader r5 = r6.getDownloader()
            android.content.Context r4 = r9.d
            android.widget.TextView r0 = r9.LIZ()
            int r3 = r0.hashCode()
            X.12Ii r0 = r9.n
            if (r0 != 0) goto L50
            X.12Ii r0 = new X.12Ii
            r0.<init>()
            r9.n = r0
        L50:
            X.12Ii r2 = r9.n
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            android.content.Context r1 = r9.d
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            com.ss.android.downloadad.api.download.AdDownloadModel r1 = r6.createDownloadModel(r1, r0)
            if (r1 == 0) goto L67
            java.lang.String r0 = "ad_profile_button"
            r1.setSdkMonitorScene(r0)
            r7 = r1
        L67:
            r5.bind(r4, r3, r2, r7)
        L6a:
            return
        L6b:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.profile.impl.ProfileAdBottomLayout.R0():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    @Override // X.InterfaceC19353910gw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w1() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r5.e
            if (r4 == 0) goto L50
            boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJII(r4)
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r3 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
            r2 = 0
            if (r1 == 0) goto L51
            com.ss.android.ugc.aweme.feed.model.PkgInfos r0 = r1.getPkgInfos()
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.feed.model.PkgInfos r0 = r1.getPkgInfos()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.getJumpWeb()
            if (r0 == 0) goto L51
            r0 = 1
        L29:
            boolean r0 = X.C193I.LJIILIIL(r3, r0)
            if (r0 != 0) goto L50
            com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService r0 = com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate.LJIIL()
            X.12Ic r0 = r0.getDownloadDepend()
            com.ss.android.download.api.ITTDownloader r1 = r0.getDownloader()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
            if (r0 == 0) goto L45
            java.lang.String r2 = r0.getDownloadUrl()
        L45:
            android.widget.TextView r0 = r5.LIZ()
            int r0 = r0.hashCode()
            r1.unbind(r2, r0)
        L50:
            return
        L51:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.profile.impl.ProfileAdBottomLayout.w1():void");
    }

    @Override // X.InterfaceC19353910gw
    public final void LJZI() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this);
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value, this);
        C10788043r.LIZ((View) this.j.getValue());
        Object value2 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        C10788043r.LIZ((View) value2);
        C10788043r.LIZ((View) this.h.getValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.j.getValue(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.h.getValue(), this);
        ButtonTextConfig buttonTextConfigLIZ = C1069490dpQ.LIZ(2);
        if (buttonTextConfigLIZ != null) {
            C1034350cuk.LIZ(LIZ(), buttonTextConfigLIZ);
            View view = (View) this.h.getValue();
            if (view != null) {
                float fLIZIZ = C085A.LIZIZ(buttonTextConfigLIZ.getImageSize());
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = (int) fLIZIZ;
                }
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = (int) fLIZIZ;
                }
                view.requestLayout();
            }
        }
        float fLIZ = AdLargeFontServiceImpl.LIZIZ().LIZ();
        if (fLIZ > 1.0f) {
            TextView textView = (TextView) this.i.getValue();
            Intrinsics.checkNotNullExpressionValue(textView, "<get-adBottomTitle>(...)");
            C1031830cqg.LIZJ(textView, fLIZ);
            C1031830cqg.LIZJ(LIZ(), fLIZ);
            TextView textView2 = (TextView) this.k.getValue();
            Intrinsics.checkNotNullExpressionValue(textView2, "<get-txtHomePageBottomTextual>(...)");
            C1031830cqg.LIZJ(textView2, fLIZ);
            View view2 = (View) this.h.getValue();
            Intrinsics.checkNotNullExpressionValue(view2, "<get-adBottomAvatar>(...)");
            C1031830cqg.LIZ(fLIZ, view2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.xx);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            C1031830cqg.LIZ(fLIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C1031830cqg.LIZ(fLIZ, this.g);
            ViewGroup.LayoutParams layoutParams3 = this.g.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.bottomMargin = (int) (marginLayoutParams.bottomMargin * fLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, marginLayoutParams);
        }
    }

    @Override // X.InterfaceC19353910gw
    public final void LLJZ(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        FrescoHelper.LJIIJJI(urlModel, (RemoteImageView) this.h.getValue());
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, ProfileAdBottomLayout.class.getName());
            LIZJ(this, view);
        }
    }

    public static String LIZLLL(View view) {
        String str;
        int id = view.getId();
        if (id == R.id.xv) {
            str = "c357159.d86930";
        } else if (id == R.id.xy) {
            str = "c357159.d407551";
        } else if (id != R.id.x1) {
            str = "";
        } else {
            str = "c357159.d252266";
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createJumpSourceBtmToken(str, pageFinderVia, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.12If] */
    public ProfileAdBottomLayout(LinearLayout adBottomLayout) {
        super(adBottomLayout);
        Intrinsics.checkNotNullParameter(adBottomLayout, "adBottomLayout");
        this.g = adBottomLayout;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 482));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 484));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 483));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 485));
        this.l = "";
        this.o = new InterfaceC1564960qiZ() { // from class: X.12If
            @Override // X.InterfaceC1564960qiZ
            public final /* synthetic */ void LIZIZ() {
            }

            @Override // X.InterfaceC1564960qiZ
            public final void LIZ(int i) {
                AdDownloadEventConfig adDownloadEventConfigLJIIJJI;
                long jLongValue;
                Long creativeId;
                ProfileAdBottomLayout profileAdBottomLayout = this.LIZ;
                Aweme aweme = profileAdBottomLayout.e;
                if (aweme != null && AwemeRawAdExtensions.LJII(aweme)) {
                    if (C193I.LJIIJJI(profileAdBottomLayout.l)) {
                        adDownloadEventConfigLJIIJJI = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJFF(AwemeRawAdExtensions.LIZIZ(aweme), "homepage_ad", "button");
                        Intrinsics.checkNotNull(adDownloadEventConfigLJIIJJI);
                    } else {
                        adDownloadEventConfigLJIIJJI = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJIIJJI(AwemeRawAdExtensions.LIZIZ(aweme));
                        Intrinsics.checkNotNull(adDownloadEventConfigLJIIJJI);
                    }
                    InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
                    downloadDepend.LJIIL(adDownloadEventConfigLJIIJJI, "profile_ad_bottom");
                    ITTDownloader downloader = downloadDepend.getDownloader();
                    String strLIZIZ = C193I.LIZIZ(AwemeRawAdExtensions.LIZIZ(aweme));
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                        jLongValue = creativeId.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    downloader.action(strLIZIZ, jLongValue, 2, adDownloadEventConfigLJIIJJI, downloadDepend.LJIIZILJ(AwemeRawAdExtensions.LIZIZ(aweme)));
                }
            }
        };
    }

    @Override // X.InterfaceC19353910gw
    public final void LLJL(int i) {
        LIZIZ();
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i2 = layoutParams2.bottomMargin;
        int i3 = -(this.g.getMeasuredHeight() + 1);
        if (i2 >= 0) {
            ValueAnimator valueAnimatorLIZIZ = C10788043r.LIZIZ(i2, i3, i, this.g);
            this.f9201m = valueAnimatorLIZIZ;
            valueAnimatorLIZIZ.start();
        } else {
            if (i2 <= i3) {
                return;
            }
            layoutParams2.bottomMargin = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams2);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ad_ui_abnormal_component", "profile_bottom");
                Result.m1866constructorimpl(jSONObject.put("ad_ui_abnormal_type", "hide_anim_abnormal"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pr.im.pro197", "lani1abn", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend == null) {
                return;
            }
            iAppLogDepend.onEventV3Json("ad_ui_abnormal", jSONObject);
        }
    }

    @Override // X.InterfaceC19353910gw
    public final void LJJZZI(boolean z) throws JSONException {
        LIZIZ();
        ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        int i = ((FrameLayout.LayoutParams) layoutParams).bottomMargin;
        if (i < 0) {
            ValueAnimator valueAnimatorLIZIZ = C10788043r.LIZIZ(i, 0, 300, this.g);
            this.f9201m = valueAnimatorLIZIZ;
            valueAnimatorLIZIZ.start();
        }
        if (z) {
            AwemeRawAd awemeRawAdLIZIZ = null;
            if (C193I.LJIIJJI(this.l)) {
                Aweme aweme = this.e;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                }
                C1033110csk c1033110csk = new C1033110csk();
                c1033110csk.LIZ = awemeRawAdLIZIZ;
                c1033110csk.LIZIZ = "button";
                JSONObject jSONObjectLIZ = c1033110csk.LIZ();
                if (awemeRawAdLIZIZ != null) {
                    C19818112Zc c19818112ZcLIZIZ = AdLogService.LJI().LIZIZ("homepage_ad", "othershow", awemeRawAdLIZIZ, null, Boolean.FALSE, null);
                    c19818112ZcLIZIZ.LJIIJ(jSONObjectLIZ);
                    c19818112ZcLIZIZ.LJIIIZ();
                    return;
                }
                return;
            }
            Aweme aweme2 = this.e;
            if (aweme2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
            }
            C1033110csk c1033110csk2 = new C1033110csk();
            c1033110csk2.LIZ = awemeRawAdLIZIZ;
            JSONObject jSONObjectLIZ2 = c1033110csk2.LIZ();
            if (awemeRawAdLIZIZ == null) {
                return;
            }
            C19818112Zc c19818112ZcLIZIZ2 = AdLogService.LJI().LIZIZ("homepage_ad", "button_show", awemeRawAdLIZIZ, null, Boolean.FALSE, null);
            c19818112ZcLIZIZ2.LJIIJ(jSONObjectLIZ2);
            c19818112ZcLIZIZ2.LJIIIZ();
        }
    }

    @Override // X.InterfaceC19353910gw
    public final void LLIIIJ(C19354010gx adBottomParams) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        User author;
        C11B4 c11b4;
        Activity activity;
        Intrinsics.checkNotNullParameter(adBottomParams, "adBottomParams");
        this.e = adBottomParams.LIZIZ;
        this.d = adBottomParams.LIZ;
        this.f = adBottomParams.LIZLLL;
        C10788043r.LIZ(LIZ());
        TextView textViewLIZ = LIZ();
        float fDp2px = UnitUtils.dp2px(2.0d);
        Aweme aweme = this.e;
        AwemeRawAd awemeRawAdLIZIZ3 = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        textViewLIZ.setBackground(new C879350YUw(fDp2px, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C193I.LIZ(awemeRawAdLIZIZ))));
        LIZ().setText(C0YX3.LIZ(this.d, this.e, false));
        C21403518ik c21403518ik = C21403518ik.LIZ;
        Aweme aweme2 = this.e;
        c21403518ik.getClass();
        if (C21403518ik.LIZJ(aweme2) && (c11b4 = this.f) != null) {
            Context context = this.d;
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            c11b4.LIZJ(activity);
        }
        String str = adBottomParams.LIZJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        this.l = str;
        TextView textView = (TextView) this.i.getValue();
        Aweme aweme3 = this.e;
        if (aweme3 != null && aweme3.isAd() && (author = aweme3.getAuthor()) != null) {
            String nickname = author.getNickname();
            if (!TextUtils.isEmpty(nickname)) {
                str2 = nickname;
            }
        }
        textView.setText(str2);
        Aweme aweme4 = this.e;
        if (aweme4 != null && AwemeRawAdExtensions.LIZIZ(aweme4) != null) {
            Aweme aweme5 = this.e;
            if (aweme5 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5);
            } else {
                awemeRawAdLIZIZ2 = null;
            }
            if (!TextUtils.isEmpty(C193I.LIZLLL(awemeRawAdLIZIZ2))) {
                TextView textView2 = (TextView) this.k.getValue();
                Aweme aweme6 = this.e;
                if (aweme6 != null) {
                    awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme6);
                }
                textView2.setText(C193I.LIZLLL(awemeRawAdLIZIZ3));
            }
        }
        R0();
    }

    public static void LIZJ(ProfileAdBottomLayout profileAdBottomLayout, View view) {
        Integer numValueOf;
        C11B4 c11b4;
        profileAdBottomLayout.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.xx) {
                C11B4 c11b42 = profileAdBottomLayout.f;
                if (c11b42 != null) {
                    c11b42.LIZLLL();
                }
                profileAdBottomLayout.LLJL(300);
            } else if (numValueOf.intValue() != R.id.x0 && numValueOf.intValue() != R.id.xy && numValueOf.intValue() != R.id.xv) {
                if (numValueOf.intValue() == R.id.x1 && (c11b4 = profileAdBottomLayout.f) != null) {
                    c11b4.LIZ(profileAdBottomLayout.e, profileAdBottomLayout.o, profileAdBottomLayout.l, LIZLLL(view));
                }
            } else {
                C11B4 c11b43 = profileAdBottomLayout.f;
                if (c11b43 != null) {
                    c11b43.LIZIZ(profileAdBottomLayout.e, profileAdBottomLayout.o, profileAdBottomLayout.l, LIZLLL(view));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(profileAdBottomLayout.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pr.im.pro197", "com_ss_android_ugc_aweme_commercialize_profile_impl_ProfileAdBottomLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
