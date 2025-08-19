package com.ss.android.ugc.aweme.commercialize.button;

import X.AnonymousClass1916;
import X.AnonymousClass1976;
import X.C0XNL;
import X.C1025120cfr;
import X.C1031830cqg;
import X.C1060680dbD;
import X.C10787043q;
import X.C1227850hwq;
import X.C12KN;
import X.C13HR;
import X.C146D;
import X.C1569790qqM;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import X.C1573050qvc;
import X.C1673130tX2;
import X.C1673830tYA;
import X.C191Y;
import X.C192H;
import X.C196G;
import X.C196J;
import X.C1I11;
import X.C20288214Jx;
import X.C21403518ik;
import X.C21426618mT;
import X.C215289197c;
import X.C21615119bm;
import X.C877410YNk;
import X.C951690alQ;
import X.InterfaceC1297170jke;
import Y.AObjectS205S0200000_44;
import Y.ARunnableS21S0110000_44;
import Y.ARunnableS380S0100000_44;
import Y.ARunnableS47S0101000_44;
import Y.ARunnableS93S0300000_44;
import Y.AUListenerS192S0100000_4;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.auto_tracker.config.TrackShowMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ForegroundActivityMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.ab.AdComponentBigFontExp4;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.feed.exp.NativeButtonDescChangeExp;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.button.ButtonAdBottomLabelView;
import com.ss.android.ugc.aweme.commercialize.button.shinestyle.BrandShineStyleManager;
import com.ss.android.ugc.aweme.commercialize.button.shinestyle.ShineGradientDraweeView;
import com.ss.android.ugc.aweme.commercialize.experiment.BottomLabelViewFoldOptAB;
import com.ss.android.ugc.aweme.commercialize.experiment.ChangeColorConfig;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonChangeColorExp;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonShowWithBlingAnimAB;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonStyleAB;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.IPadHomepageGridService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.homepage.grid.PadHomepageGridServiceImpl;
import com.ss.android.ugc.aweme.settings.CheckNativeButtonSettings;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class ButtonAdBottomLabelView extends FrameLayout {
    public static final /* synthetic */ int V = 0;
    public int A;
    public String B;
    public boolean C;
    public boolean D;
    public C196G E;
    public boolean F;
    public final int G;
    public final int H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f9130J;
    public C1673130tX2 K;
    public BrandShineStyleManager L;
    public ShineGradientDraweeView M;
    public ShineGradientDraweeView N;

    /* renamed from: O, reason: collision with root package name */
    public Observer<C1I11> f9131O;
    public Observer<BreakPointUpdate> P;
    public C146D Q;
    public AnonymousClass1976 R;
    public final Map<String, Object> S;
    public final Map<String, Object> T;
    public String U;
    public ButtonAdBottomLabelView a;
    public boolean b;
    public FrameLayout c;
    public ImageView d;
    public TextView e;
    public TextView f;
    public View g;
    public View h;
    public ImageView i;
    public ObjectAnimator j;
    public ObjectAnimator k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final Context f9132m;
    public String n;
    public ARunnableS21S0110000_44 o;
    public ARunnableS380S0100000_44 p;
    public C21615119bm q;
    public Aweme r;
    public ARunnableS380S0100000_44 s;

    /* renamed from: t, reason: collision with root package name */
    public ARunnableS47S0101000_44 f9133t;
    public C196J u;
    public LottieAnimationView v;
    public View w;
    public boolean x;
    public boolean y;
    public boolean z;

    public int getDefaultColor() {
        return this.A;
    }

    public int getDisplayMode() {
        return this.l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.196J] */
    private DownloadStatusChangeListener getStatusChangeListener() {
        if (this.u == null) {
            this.u = new DownloadStatusChangeListener() { // from class: X.196J
                public DownloadModel a;

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onIdle() {
                    String buttonText;
                    AwemeRawAd awemeRawAdLIZIZ;
                    ButtonAdBottomLabelView buttonAdBottomLabelView = this.b;
                    Aweme aweme = buttonAdBottomLabelView.r;
                    if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (buttonText = awemeRawAdLIZIZ.getButtonText()) == null) {
                        buttonText = "";
                    }
                    buttonAdBottomLabelView.LJIILLIIL(buttonText);
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
                    ButtonAdBottomLabelView buttonAdBottomLabelView = this.b;
                    buttonAdBottomLabelView.l = 4;
                    String string = buttonAdBottomLabelView.f9132m.getString(R.string.__res_0x7f11733e);
                    buttonAdBottomLabelView.LJIILL();
                    buttonAdBottomLabelView.clearAnimation();
                    buttonAdBottomLabelView.LJIJI(0.6f, buttonAdBottomLabelView.A, 0);
                    buttonAdBottomLabelView.g.setVisibility(0);
                    buttonAdBottomLabelView.h.setVisibility(0);
                    buttonAdBottomLabelView.f.setVisibility(0);
                    buttonAdBottomLabelView.f.setText("0%");
                    buttonAdBottomLabelView.f.setContentDescription("0%");
                    buttonAdBottomLabelView.e.setVisibility(0);
                    buttonAdBottomLabelView.e.setText(string);
                    buttonAdBottomLabelView.i.setVisibility(8);
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
                    ButtonAdBottomLabelView buttonAdBottomLabelView = this.b;
                    buttonAdBottomLabelView.l = 2;
                    buttonAdBottomLabelView.LJIILL();
                    buttonAdBottomLabelView.LJ();
                    buttonAdBottomLabelView.g.setVisibility(8);
                    buttonAdBottomLabelView.h.setVisibility(8);
                    buttonAdBottomLabelView.f.setVisibility(0);
                    buttonAdBottomLabelView.f.setText(R.string.__res_0x7f11149b);
                    TextView textView = buttonAdBottomLabelView.f;
                    textView.setContentDescription(textView.getText());
                    buttonAdBottomLabelView.e.setVisibility(8);
                    buttonAdBottomLabelView.i.setVisibility(8);
                    buttonAdBottomLabelView.LJIJI(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(buttonAdBottomLabelView.r)), 0);
                    InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
                    if (downloadDepend != null) {
                        downloadDepend.LIZIZ(this.a);
                    }
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onInstalled(DownloadShortInfo downloadShortInfo) {
                    ButtonAdBottomLabelView buttonAdBottomLabelView = this.b;
                    buttonAdBottomLabelView.l = 3;
                    buttonAdBottomLabelView.LJIILL();
                    buttonAdBottomLabelView.LJ();
                    buttonAdBottomLabelView.g.setVisibility(8);
                    buttonAdBottomLabelView.h.setVisibility(8);
                    buttonAdBottomLabelView.f.setVisibility(0);
                    if (CommonAdDataBaseUtils.LJJJJJL(buttonAdBottomLabelView.B)) {
                        buttonAdBottomLabelView.f.setText(R.string.open_immediately);
                    } else {
                        buttonAdBottomLabelView.f.setText(R.string.__res_0x7f1164b7);
                    }
                    TextView textView = buttonAdBottomLabelView.f;
                    textView.setContentDescription(textView.getText());
                    buttonAdBottomLabelView.e.setVisibility(8);
                    buttonAdBottomLabelView.i.setVisibility(8);
                    buttonAdBottomLabelView.LJIJI(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(buttonAdBottomLabelView.r)), 0);
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                    this.a = downloadModel;
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
                    ButtonAdBottomLabelView buttonAdBottomLabelView = this.b;
                    buttonAdBottomLabelView.l = 4;
                    String string = buttonAdBottomLabelView.f9132m.getString(R.string.__res_0x7f111f0a);
                    buttonAdBottomLabelView.LJIILL();
                    buttonAdBottomLabelView.LJIJI(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(buttonAdBottomLabelView.r)), 0);
                    buttonAdBottomLabelView.g.setVisibility(8);
                    buttonAdBottomLabelView.h.setVisibility(8);
                    buttonAdBottomLabelView.f.setVisibility(0);
                    buttonAdBottomLabelView.f.setText(string);
                    buttonAdBottomLabelView.f.setContentDescription(string);
                    buttonAdBottomLabelView.e.setVisibility(8);
                    buttonAdBottomLabelView.i.setVisibility(8);
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
                    long j;
                    this.b.l = 4;
                    StringBuilder sb = StringBuilderCache.get();
                    long j2 = downloadShortInfo.currentBytes;
                    long j3 = 0;
                    if ((j2 >> 20) >= 0) {
                        j = j2 >> 20;
                    } else {
                        j = 0;
                    }
                    sb.append(j);
                    sb.append("M/");
                    long j4 = downloadShortInfo.totalBytes;
                    if ((j4 >> 20) >= 0) {
                        j3 = j4 >> 20;
                    }
                    sb.append(j3);
                    sb.append("M");
                    String strRelease = StringBuilderCache.release(sb);
                    ButtonAdBottomLabelView buttonAdBottomLabelView = this.b;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.b.f9132m.getString(R.string.__res_0x7f112640));
                    sb2.append(i);
                    sb2.append("%");
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("(");
                    sb3.append(strRelease);
                    sb3.append(")");
                    String strRelease3 = StringBuilderCache.release(sb3);
                    buttonAdBottomLabelView.LJIILL();
                    buttonAdBottomLabelView.g.setVisibility(0);
                    buttonAdBottomLabelView.h.setVisibility(0);
                    buttonAdBottomLabelView.f.setVisibility(0);
                    buttonAdBottomLabelView.f.setText(strRelease2);
                    buttonAdBottomLabelView.f.setContentDescription(buttonAdBottomLabelView.getResources().getString(R.string.__res_0x7f111c4b, strRelease2));
                    buttonAdBottomLabelView.e.setVisibility(0);
                    buttonAdBottomLabelView.e.setText(strRelease3);
                    buttonAdBottomLabelView.i.setVisibility(8);
                    ButtonAdBottomLabelView buttonAdBottomLabelView2 = this.b;
                    buttonAdBottomLabelView2.LJIJI(0.6f, buttonAdBottomLabelView2.A, 0);
                    buttonAdBottomLabelView2.LJIILL();
                    ObjectAnimator objectAnimator = buttonAdBottomLabelView2.j;
                    if (objectAnimator != null && objectAnimator.isRunning()) {
                        return;
                    }
                    buttonAdBottomLabelView2.g.setBackgroundResource(R.drawable.__res_0x7f08150f);
                    buttonAdBottomLabelView2.h.setBackgroundResource(R.drawable.__res_0x7f08150f);
                    int screenWidth = UIUtils.getScreenWidth(buttonAdBottomLabelView2.f9132m);
                    float f = -screenWidth;
                    float f2 = screenWidth;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(buttonAdBottomLabelView2.g, "translationX", f, f2);
                    buttonAdBottomLabelView2.j = objectAnimatorOfFloat;
                    objectAnimatorOfFloat.setDuration(4000L);
                    buttonAdBottomLabelView2.j.setRepeatCount(-1);
                    buttonAdBottomLabelView2.j.start();
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(buttonAdBottomLabelView2.h, "translationX", f, f2);
                    buttonAdBottomLabelView2.k = objectAnimatorOfFloat2;
                    objectAnimatorOfFloat2.setDuration(4000L);
                    buttonAdBottomLabelView2.k.setStartDelay(1000L);
                    buttonAdBottomLabelView2.k.setRepeatCount(-1);
                    buttonAdBottomLabelView2.k.start();
                }
            };
        }
        return this.u;
    }

    public final boolean LJIILJJIL() {
        int i = this.l;
        if (i == 2 || i == 4 || i == 3) {
            return true;
        }
        return false;
    }

    public String getButtonText() {
        return this.f.getText().toString();
    }

    private String getExtraJson() {
        if (this.U == null) {
            HashMap map = new HashMap();
            map.put("sub_refer", "button_native");
            this.U = GsonUtil.toJson(map);
        }
        return this.U;
    }

    public int getBackGroundColor() {
        int i = this.A;
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            return ((ColorDrawable) background).getColor();
        }
        return i;
    }

    public final void LJ() {
        ObjectAnimator objectAnimator = this.j;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.g.clearAnimation();
        }
        ObjectAnimator objectAnimator2 = this.k;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
            this.h.clearAnimation();
        }
        View view = this.g;
        if (view != null) {
            view.setBackgroundDrawable(null);
        }
        View view2 = this.h;
        if (view2 != null) {
            view2.setBackgroundDrawable(null);
        }
    }

    public final void LJI() {
        if (LJIJJ() && !LJIILJJIL()) {
            C21426618mT.LIZIZ("NativeButton", "执行直接算色逻辑");
            Lazy lazy = ComponentTraceHelper.LIZ;
            ComponentTraceHelper.LJFF(this.r, AdFeedComponentEnum.NATIVE_BUTTON, 5, null);
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(this.r));
            if (this.z && this.y) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.A;
            }
            LJIJI(1.0f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 0);
            this.b = true;
        }
    }

    public final boolean LJIIJJI() {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.r);
        if (awemeRawAdLIZIZ == null || !AdComponentBigFontExp4.LIZ() || !awemeRawAdLIZIZ.isHardAd() || C21403518ik.LIZ(awemeRawAdLIZIZ) != 1 || awemeRawAdLIZIZ.getRit() != 40001) {
            return false;
        }
        return true;
    }

    public final boolean LJIIL() {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.Q.getAweme());
        if ((awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getShowButtonSeconds() == 9999) || AnonymousClass1916.LIZ(this.Q, false, false) == -1) {
            return false;
        }
        return true;
    }

    public final boolean LJIILIIL() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = this.r;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.getDynamicEnable() || NativeButtonChangeColorExp.LIZ.getValue() == null || getDisplayMode() != 1) {
            return false;
        }
        return true;
    }

    public final void LJIJ() {
        C1573050qvc c1573050qvc;
        C1673830tYA<C20288214Jx> c1673830tYA;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.Q.getFragment(), null, true);
        if (viewModelProviderLIZ != null && (c1573050qvc = (C1573050qvc) viewModelProviderLIZ.get(C1573050qvc.class)) != null && (c1673830tYA = c1573050qvc.a) != null) {
            c1673830tYA.setValue(new C20288214Jx("NativeButton", ""));
        }
    }

    public int getAdjustWidth() {
        float fMin;
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            fMin = UIUtils.dip2Px(getContext(), 500.0f);
        } else {
            DuxWindowAdaptManager.INSTANCE.getClass();
            fMin = Math.min((DuxWindowAdaptManager.LJI(null).LIZJ - this.G) - this.H, UIUtils.dip2Px(getContext(), 500.0f));
        }
        return (int) fMin;
    }

    public int getShowSeconds() {
        int realShowSeconds = getRealShowSeconds();
        C191Y c191yLIZ = C1569790qqM.LIZ(this.Q.getFragment());
        if (c191yLIZ != null && c191yLIZ.Yk1() && c191yLIZ.e.LJII > 0) {
            realShowSeconds -= c191yLIZ.c * 1000;
        }
        if (realShowSeconds < 0) {
            return 0;
        }
        return realShowSeconds;
    }

    private int getRealShowSeconds() {
        AwemeRawAd awemeRawAdLIZIZ;
        if (LJIILJJIL() || CommonAdDataBaseUtils.LJJLJ(this.r) || CommonAdDataBaseUtils.LJJJIL(this.r)) {
            return 0;
        }
        if ((CommonAdDataBaseUtils.LJJJ(this.r) && !CommonAdDataBaseUtils.LJJJI(this.r) && CommonAdDataBaseUtils.LJIILLIIL(this.r).getNewStyleInfo() != null && CommonAdDataBaseUtils.LJIILLIIL(this.r).getNewStyleInfo().isEcommerceCircleStyle() && CommonAdDataBaseUtils.LJIILLIIL(this.r).getClickArea() != null && CommonAdDataBaseUtils.LJIILLIIL(this.r).getClickArea().getStyleEdition() == 2) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.r)) == null) {
            return 0;
        }
        return awemeRawAdLIZIZ.getShowButtonSeconds() * 1000;
    }

    public final void LJIIIIZZ() {
        if (CommonAdDataBaseUtils.LJLIIIL(this.r)) {
            return;
        }
        setDownloadUrl(CommonAdDataBaseUtils.LJIILIIL(this.r));
        AdDownloadModel adDownloadModelCreateDownloadModel = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().createDownloadModel(this.f9132m, AwemeRawAdExtensions.LIZIZ(this.r));
        adDownloadModelCreateDownloadModel.setSdkMonitorScene("ad_feed_button");
        AppDownloadServiceDelegate.LJIIL().getDownloadDepend().getDownloader().bind(this.f9132m, hashCode(), getStatusChangeListener(), adDownloadModelCreateDownloadModel);
    }

    public final boolean LJIJJ() {
        if (CommonAdDataBaseUtils.LJJIJIL(this.r)) {
            return true;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.r);
        if (awemeRawAdLIZIZ == null) {
            return false;
        }
        if (!CommonAdDataBaseUtils.LJL(this.r) && awemeRawAdLIZIZ.getImageAdData() != null && awemeRawAdLIZIZ.getImageAdData().getAdType() == 3 && awemeRawAdLIZIZ.getImageAdData().getChangeColorPosition() == awemeRawAdLIZIZ.getImageAdData().getShowButtonPosition()) {
            return false;
        }
        if (awemeRawAdLIZIZ.getAnimationType() == 1 || awemeRawAdLIZIZ.getAnimationType() == 3) {
            return true;
        }
        return false;
    }

    public final void LJIL() {
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.i != null && this.d != null && NativeButtonStyleAB.LIZ(this.r) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.r)) != null && !TextUtils.isEmpty(awemeRawAdLIZIZ.getButtonIcon())) {
            this.i.setVisibility(8);
            this.d.setVisibility(0);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(awemeRawAdLIZIZ.getButtonIcon());
            lightenImageRequestBuilderLoad.with(this.f9132m);
            lightenImageRequestBuilderLoad.intoImageView(this.d);
            lightenImageRequestBuilderLoad.callerId("ad_native_button");
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0kC4
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    this.LIZIZ.d.setVisibility(8);
                }
            });
        }
    }

    public final void LJJ() {
        int i = this.l;
        if (i != 4 && i != 3) {
            LJIILL();
            LJ();
            this.g.setVisibility(0);
            this.g.setBackgroundResource(R.drawable.__res_0x7f081281);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.g, "translationX", -r3, UIUtils.getScreenWidth(this.f9132m));
            this.j = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1500L);
            this.j.setRepeatCount(0);
            this.j.start();
        }
    }

    public int getColorChangeSeconds() {
        Aweme aweme = this.r;
        if (aweme != null && aweme.isAd() && (AwemeRawAdExtensions.LIZIZ(this.r).getAnimationType() == 3 || AwemeRawAdExtensions.LIZIZ(this.r).getAnimationType() == 1)) {
            int iMax = Math.max(getShowSeconds(), AwemeRawAdExtensions.LIZIZ(this.r).getShowButtonColorSeconds() * 1000);
            if (LJIIL()) {
                return 0;
            }
            C191Y c191yLIZ = C1569790qqM.LIZ(this.Q.getFragment());
            if (c191yLIZ == null || !c191yLIZ.Yk1() || c191yLIZ.e.LJII <= 0) {
                return iMax;
            }
            return iMax - (c191yLIZ.c * 1000);
        }
        return getShowSeconds();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Observer<C1I11> observer;
        super.onDetachedFromWindow();
        if (!TextUtils.isEmpty(this.n)) {
            AppDownloadServiceDelegate.LJIIL().getDownloadDepend().getDownloader().unbind(this.n, hashCode());
            this.n = null;
        }
        LJ();
        if (BottomLabelViewFoldOptAB.LIZ() == 2 && (observer = this.f9131O) != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
            this.f9131O = null;
        }
        Observer<BreakPointUpdate> observer2 = this.P;
        if (observer2 != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJ(observer2);
            this.P = null;
        }
    }

    public final void LJII() {
        ImageView imageView;
        ImageView imageView2;
        if (((Boolean) CheckNativeButtonSettings.LIZ.getValue()).booleanValue()) {
            EnsureManager.ensureTrue(this.F);
        }
        C21426618mT.LIZIZ("NativeButton", "被destroy");
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(this.r, AdFeedComponentEnum.NATIVE_BUTTON, 6, null);
        this.b = false;
        ARunnableS21S0110000_44 aRunnableS21S0110000_44 = this.o;
        if (aRunnableS21S0110000_44 != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, aRunnableS21S0110000_44);
        }
        ARunnableS380S0100000_44 aRunnableS380S0100000_44 = this.s;
        if (aRunnableS380S0100000_44 != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, aRunnableS380S0100000_44);
        }
        C196G c196g = this.E;
        if (c196g != null) {
            C215289197c.LIZJ(c196g);
            this.E = null;
        }
        Observer<C1I11> observer = this.f9131O;
        if (observer != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJJ(observer);
            this.f9131O = null;
        }
        Observer<BreakPointUpdate> observer2 = this.P;
        if (observer2 != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJ(observer2);
            this.P = null;
        }
        C12KN.LIZJ(this);
        if (LJIILIIL()) {
            if (this.f != null && (imageView2 = this.i) != null) {
                imageView2.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse)));
                this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
            }
            C1673130tX2 c1673130tX2 = this.K;
            if (c1673130tX2 != null) {
                c1673130tX2.LIZJ();
                this.K = null;
            }
        }
        if (this.i != null && this.d != null && NativeButtonStyleAB.LIZ(this.r)) {
            if (this.i.getVisibility() != 0) {
                this.i.setVisibility(0);
            }
            if (this.d.getVisibility() != 8) {
                this.d.setVisibility(8);
            }
        }
        if (this.L != null) {
            if (this.f != null && (imageView = this.i) != null) {
                imageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse)));
                this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
            }
            this.L.LIZJ();
            this.L = null;
        }
    }

    public final void LJJIFFI() {
        float f;
        if (this.v == null) {
            return;
        }
        if (LJIJJ() && !this.b && !LJIILJJIL()) {
            f = 0.6f;
        } else {
            f = 1.0f;
        }
        if (CommonAdDataBaseUtils.LJJZ(this.r)) {
            this.v.setVisibility(0);
            if (!CommonAdDataBaseUtils.LJJJJZI(this.r)) {
                LJIJI(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c3d), 0);
            }
            LJIIZILJ(getResources().getString(R.string.__res_0x7f118cfe));
            return;
        }
        if (CommonAdDataBaseUtils.LJJLJ(this.r)) {
            this.v.setVisibility(8);
            LJIJI(f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(this.r)), 0);
            LJIIZILJ(AdShowUtilsServiceImpl.LJI().LIZIZ(getContext(), this.r));
        } else {
            if (!AwemeRawAdExtensions.LJIIIIZZ(this.r) || !CommonAdDataBaseUtils.LJJJJJL(this.B)) {
                return;
            }
            LJIIZILJ(C877410YNk.LJI(getContext(), AwemeRawAdExtensions.LIZIZ(this.r), getContext().getDrawable(R.drawable.__res_0x7f081f87)));
        }
    }

    public final void LIZ() {
        String creativeIdStr;
        IPadHomepageGridService iPadHomepageGridServiceLJFF;
        FrameLayout frameLayout = this.c;
        if (frameLayout == null) {
            return;
        }
        final ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.r);
        if (awemeRawAdLIZIZ == null) {
            creativeIdStr = "0";
        } else {
            creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        }
        int iLIZ = C215289197c.LIZ(getContext());
        if (PadCommonServiceImpl.LIZJ().isPad() || (FoldCommonServiceImpl.LJFF().isFoldDevice() && BottomLabelViewFoldOptAB.LIZ() == 0)) {
            if ((this.Q.getFragment() instanceof C1025120cfr) && this.Q.getEventType() != null) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadHomepageGridService.class, false);
                if (serviceFromMap != null) {
                    iPadHomepageGridServiceLJFF = (IPadHomepageGridService) serviceFromMap;
                } else {
                    iPadHomepageGridServiceLJFF = PadHomepageGridServiceImpl.LJFF();
                }
                iPadHomepageGridServiceLJFF.LIZ(this.Q.getFragment(), this.Q.getEventType(), new AObjectS205S0200000_44(this, layoutParams, 0));
            }
            layoutParams.width = getAdjustWidth();
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            layoutParams2.width = layoutParams.width;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "adtrace_try_show", creativeIdStr, null, null, null, null));
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(layoutParams.width), "width");
            c1570200qr1LIZ.LJIILIIL.LIZJ(ProfileManager.VERSION, "is_check_ui");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(iLIZ), "screen_width");
            c1570200qr1LIZ.LJIILIIL.LIZJ(ProfileManager.VERSION, "is_fit_old");
            c1570200qr1LIZ.LIZIZ();
        } else if (FoldCommonServiceImpl.LJFF().isFoldDevice()) {
            Observer<C1I11> observer = this.f9131O;
            if (observer != null) {
                DuxWindowAdaptManager.INSTANCE.getClass();
                DuxWindowAdaptManager.LJIJJ(observer);
                this.f9131O = null;
            }
            if (BottomLabelViewFoldOptAB.LIZ() == 1) {
                C1227850hwq c1227850hwq = new C1227850hwq((View) null);
                c1227850hwq.LIZIZ = 3;
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0jkJ
                    @Override // X.InterfaceC1297170jke
                    public final void onChange(C1I11 c1i11) {
                        ButtonAdBottomLabelView buttonAdBottomLabelView = this.LIZ;
                        ViewGroup.LayoutParams layoutParams3 = layoutParams;
                        int adjustWidth = buttonAdBottomLabelView.getAdjustWidth();
                        if (adjustWidth != layoutParams3.width) {
                            layoutParams3.width = adjustWidth;
                            ViewGroup.LayoutParams layoutParams4 = buttonAdBottomLabelView.getLayoutParams();
                            layoutParams4.width = layoutParams3.width;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buttonAdBottomLabelView, layoutParams4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buttonAdBottomLabelView.c, layoutParams3);
                        }
                    }
                };
                duxWindowAdaptManager.getClass();
                this.f9131O = DuxWindowAdaptManager.LJ(c1227850hwq, true, interfaceC1297170jke);
            } else if (BottomLabelViewFoldOptAB.LIZ() == 2) {
                C1227850hwq c1227850hwq2 = new C1227850hwq((View) null);
                c1227850hwq2.LIZIZ = 3;
                DuxWindowAdaptManager duxWindowAdaptManager2 = DuxWindowAdaptManager.INSTANCE;
                InterfaceC1297170jke interfaceC1297170jke2 = new InterfaceC1297170jke(this) { // from class: X.0jkI
                    public final WeakReference<ButtonAdBottomLabelView> LIZ;

                    {
                        this.LIZ = new WeakReference<>(this);
                    }

                    @Override // X.InterfaceC1297170jke
                    public final void onChange(C1I11 c1i11) {
                        ButtonAdBottomLabelView buttonAdBottomLabelView;
                        FrameLayout frameLayout2;
                        try {
                            WeakReference<ButtonAdBottomLabelView> weakReference = this.LIZ;
                            if (weakReference == null || (buttonAdBottomLabelView = weakReference.get()) == null || (frameLayout2 = buttonAdBottomLabelView.c) == null) {
                                return;
                            }
                            ViewGroup.LayoutParams layoutParams3 = frameLayout2.getLayoutParams();
                            int adjustWidth = buttonAdBottomLabelView.getAdjustWidth();
                            if (adjustWidth != layoutParams3.width) {
                                layoutParams3.width = adjustWidth;
                                ViewGroup.LayoutParams layoutParams4 = buttonAdBottomLabelView.getLayoutParams();
                                layoutParams4.width = layoutParams3.width;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buttonAdBottomLabelView, layoutParams4);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams3);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.but.but3", "ocha", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
                duxWindowAdaptManager2.getClass();
                this.f9131O = DuxWindowAdaptManager.LJ(c1227850hwq2, true, interfaceC1297170jke2);
            } else if (BottomLabelViewFoldOptAB.LIZ() == 3) {
                Observer<BreakPointUpdate> observer2 = this.P;
                if (observer2 != null) {
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    DuxWindowAdaptManager.LJIJ(observer2);
                    this.P = null;
                }
                BreakPointConfig breakPointConfig = new BreakPointConfig(getContext());
                DuxWindowAdaptManager duxWindowAdaptManager3 = DuxWindowAdaptManager.INSTANCE;
                OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0jkK
                    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                    public final void onChange(BreakPointUpdate breakPointUpdate) {
                        ButtonAdBottomLabelView buttonAdBottomLabelView = this.a;
                        ViewGroup.LayoutParams layoutParams3 = layoutParams;
                        int adjustWidth = buttonAdBottomLabelView.getAdjustWidth();
                        if (adjustWidth != layoutParams3.width) {
                            layoutParams3.width = adjustWidth;
                            ViewGroup.LayoutParams layoutParams4 = buttonAdBottomLabelView.getLayoutParams();
                            layoutParams4.width = layoutParams3.width;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buttonAdBottomLabelView, layoutParams4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buttonAdBottomLabelView.c, layoutParams3);
                        }
                    }
                };
                duxWindowAdaptManager3.getClass();
                this.P = DuxWindowAdaptManager.LIZIZ(breakPointConfig, true, onBreakPointChangeListener);
            }
            layoutParams.width = getAdjustWidth();
            ViewGroup.LayoutParams layoutParams3 = getLayoutParams();
            layoutParams3.width = layoutParams.width;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams3);
            C1570200qr1 c1570200qr1LIZ2 = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "adtrace_try_show", creativeIdStr, null, null, null, null));
            c1570200qr1LIZ2.LJIILIIL.LIZJ(Integer.valueOf(layoutParams.width), "width");
            c1570200qr1LIZ2.LJIILIIL.LIZJ(ProfileManager.VERSION, "is_check_ui");
            c1570200qr1LIZ2.LJIILIIL.LIZJ(Integer.valueOf(iLIZ), "screen_width");
            c1570200qr1LIZ2.LJIILIIL.LIZJ(ProfileManager.VERSION, "is_fit_old");
            c1570200qr1LIZ2.LIZIZ();
        } else {
            layoutParams.width = (iLIZ - this.G) - this.H;
            C1570200qr1 c1570200qr1LIZ3 = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "adtrace_try_show", creativeIdStr, null, null, null, null));
            c1570200qr1LIZ3.LJIILIIL.LIZJ(Integer.valueOf(layoutParams.width), "width");
            c1570200qr1LIZ3.LJIILIIL.LIZJ(ProfileManager.VERSION, "is_check_ui");
            c1570200qr1LIZ3.LJIILIIL.LIZJ(Integer.valueOf(iLIZ), "screen_width");
            c1570200qr1LIZ3.LJIILIIL.LIZJ("0", "is_fit_old");
            c1570200qr1LIZ3.LIZIZ();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
    }

    public final void LJIILL() {
        View viewInflate;
        if (!this.x) {
            this.a = this;
            if (getContext() == null || !(getContext() instanceof Activity) || (viewInflate = AdViewPreloadServiceImpl.LJ().LIZLLL((Activity) getContext(), R.layout.__res_0x7f0d095e, "FeedAd_ButtonAdBottomLabelView", null, false, 0)) == null) {
                viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d095e, null);
            }
            addView(viewInflate);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            layoutParams.height = (int) (UIUtils.dip2Px(getContext(), 34.0f) + 0.5d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
            this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.iv4);
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.gee);
            this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.gei);
            this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.pyq);
            this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.pyi);
            this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._0o8_res_0x7f0aadc8);
            this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.gd__res_0x7f0a2dad);
            this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ge4);
            this.v = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._01__res_0x7f0aafec);
            C10787043q.LIZ(this);
            this.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.gej);
            this.f9130J = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.pyf);
            this.M = (ShineGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.b_3_res_0x7f0a133e);
            this.N = (ShineGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.b_4_res_0x7f0a133f);
            if (CommonAdUtilsKt.LIZLLL() > 1.0f) {
                C1031830cqg.LIZJ(this.f, CommonAdUtilsKt.LIZLLL());
                ImageView imageView = this.d;
                if (imageView != null) {
                    C1031830cqg.LIZ(CommonAdUtilsKt.LIZLLL(), imageView);
                }
            }
            if (LJIIJJI()) {
                C1031830cqg.LIZJ(this.e, CommonAdUtilsKt.LIZLLL());
            }
            this.x = true;
        }
    }

    private void setDownloadUrl(String str) {
        this.n = str;
    }

    public void setCompatNABtn(boolean z) {
        this.D = z;
    }

    public void setDefaultColor(int i) {
        this.A = i;
    }

    public void setVisibilityChangedListener(AnonymousClass1976 anonymousClass1976) {
        this.R = anonymousClass1976;
    }

    public static double LJIIJ(double d) {
        if (CommonAdUtilsKt.LIZLLL() > 1.0f) {
            return d * CommonAdUtilsKt.LIZLLL();
        }
        return d;
    }

    public final void LJFF(int i) {
        if (!AwemeRawAdExtensions.LJIIJ(this.r) && !this.b) {
            ARunnableS380S0100000_44 aRunnableS380S0100000_44 = this.s;
            if (aRunnableS380S0100000_44 != null) {
                TimonTransmit.android_view_View_removeCallbacks(this, aRunnableS380S0100000_44);
            }
            if (this.s == null) {
                this.s = new ARunnableS380S0100000_44(this, 38);
            }
            long j = i;
            if (0 >= j) {
                LJI();
            } else {
                TimonTransmit.android_view_View_postDelayed(this, this.s, LJIIIZ(j));
            }
        }
    }

    public final long LJIIIZ(long j) {
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.r);
        if (awemeSplashInfoLJIILLIIL != null && !awemeSplashInfoLJIILLIIL.isShown()) {
            if (awemeSplashInfoLJIILLIIL.getNewStyleInfo() == null || !awemeSplashInfoLJIILLIIL.getNewStyleInfo().isEcommerceCircleStyle()) {
                return 0L;
            }
            return j - 0;
        }
        return j - 0;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.but.ButtonAdBottomLabelView", "com_ss_android_ugc_aweme_commercialize_button_ButtonAdBottomLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILLIIL(String str) {
        LJIILL();
        LJ();
        this.l = 0;
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        if (((Boolean) NativeButtonDescChangeExp.LIZ.getValue()).booleanValue() && !TextUtils.isEmpty(CommonAdUtilsKt.LJFF(this.r)) && !str.equals(CommonAdUtilsKt.LJFF(this.r))) {
            this.f.setText(CommonAdUtilsKt.LJFF(this.r));
        } else {
            this.f.setText(str);
        }
        this.f.setContentDescription(str);
        this.e.setVisibility(8);
        this.i.setVisibility(0);
    }

    public final void LJIIZILJ(CharSequence charSequence) {
        LJIILL();
        this.l = 1;
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        this.f.setVisibility(0);
        if (((Boolean) NativeButtonDescChangeExp.LIZ.getValue()).booleanValue() && !TextUtils.isEmpty(CommonAdUtilsKt.LJFF(this.r)) && !charSequence.equals(CommonAdUtilsKt.LJFF(this.r))) {
            this.f.setText(CommonAdUtilsKt.LJFF(this.r));
        } else {
            this.f.setText(charSequence);
        }
        this.f.setContentDescription(charSequence);
        this.f.setAlpha(1.0f);
        this.e.setVisibility(8);
    }

    public final void LJIJJLI(int i) {
        if (!this.C && !AwemeRawAdExtensions.LJIIJ(this.r) && !AwemeRawAdExtensions.LJIILJJIL(this.r) && !AwemeRawAdExtensions.LJ(this.r)) {
            if ((!C13HR.LIZ(this.r) && AwemeRawAdExtensions.LIZLLL(this.r) && !this.D) || this.a.getVisibility() == 8) {
                return;
            }
            ARunnableS21S0110000_44 aRunnableS21S0110000_44 = this.o;
            if (aRunnableS21S0110000_44 != null) {
                TimonTransmit.android_view_View_removeCallbacks(this, aRunnableS21S0110000_44);
            }
            if (this.o == null) {
                this.o = new ARunnableS21S0110000_44(this, 3);
            }
            long j = i;
            if (0 >= j) {
                TimonTransmit.android_view_View_post(this, this.o);
            } else {
                TimonTransmit.android_view_View_postDelayed(this, this.o, j - 0);
            }
        }
    }

    public final void LJJI(boolean z) {
        int iDip2Px;
        LJIJ();
        if (!this.C && this.a.getVisibility() != 8) {
            LJIILL();
            C21426618mT.LIZIZ("NativeButton", "执行实际展示逻辑");
            Lazy lazy = ComponentTraceHelper.LIZ;
            ComponentTraceHelper.LJFF(this.r, AdFeedComponentEnum.NATIVE_BUTTON, 2, null);
            if (this.q.isAd()) {
                LIZIZ(this, new ARunnableS21S0110000_44(this, z, 2));
            }
            if (!LargeFontModeService.LIZ().isLargeFontMode()) {
                iDip2Px = (int) (UIUtils.dip2Px(getContext(), 5.0f) + 0.5d);
            } else {
                iDip2Px = 0;
            }
            AdShowUtilsServiceImpl.LJI().LIZJ(this.a, iDip2Px, 300, true);
            if (!LargeFontModeService.LIZ().isLargeFontMode()) {
                int iDip2Px2 = (int) (UIUtils.dip2Px(getContext(), 5.0f) + 0.5d);
                UIUtils.expandClickRegion(this, 0, iDip2Px2, 0, iDip2Px2);
            }
            this.C = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(X.C146D r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.r
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r3 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            r2 = 1
            if (r3 == 0) goto L1d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.r
            boolean r0 = X.C13HR.LIZ(r0)
            if (r0 != 0) goto L1f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.r
            boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZLLL(r0)
            if (r0 == 0) goto L1f
            boolean r0 = r4.D
            if (r0 != 0) goto L1f
        L1d:
            r2 = 0
        L1e:
            return r2
        L1f:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.r
            boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJIILJJIL(r0)
            if (r0 != 0) goto L1d
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.r
            boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJ(r0)
            if (r0 != 0) goto L1d
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.r
            java.lang.String r0 = r4.B
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJLIIL(r1, r0)
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.r
            int r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJIJL(r0)
            if (r0 < 0) goto L74
            if (r0 == r2) goto L51
            goto L1d
        L44:
            int r1 = r3.getAnimationType()
            r0 = 3
            if (r1 != r0) goto L74
            int r0 = r4.getShowSeconds()
            if (r0 > 0) goto L74
        L51:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            boolean r0 = com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager.LJIILJJIL(r1)
            if (r0 != 0) goto L6b
            boolean r0 = X.C1567550qmk.LIZIZ(r1)
            if (r0 != 0) goto L6b
            boolean r0 = X.C193E.LIZJ(r5)
            if (r0 == 0) goto L1e
        L6b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.r
            boolean r0 = X.C193E.LIZ(r0)
            if (r0 == 0) goto L1d
            return r2
        L74:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r4.r
            com.ss.android.ugc.aweme.commercialize.utils.IAdDataBaseUtils r0 = com.ss.android.ugc.aweme.commercialize.AdDataBaseUtilsImpl.LIZ()
            boolean r0 = r0.LJII(r1)
            if (r0 == 0) goto L1d
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.button.ButtonAdBottomLabelView.LIZLLL(X.146D):boolean");
    }

    public final void LIZJ(C146D c146d) {
        int i;
        this.Q = c146d;
        this.F = true;
        this.r = c146d.getAweme();
        this.B = c146d.getEventType();
        C21615119bm c21615119bmLIZLLL = c146d.LIZLLL();
        this.q = c21615119bmLIZLLL;
        c21615119bmLIZLLL.LIZJ(c146d.getContext(), c146d.getAweme());
        C21426618mT.LIZIZ("NativeButton", "执行bind 判断具备显示条件");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.r);
        if (awemeRawAdLIZIZ != null) {
            this.y = awemeRawAdLIZIZ.getAppointmentStatus();
            this.z = TextUtils.equals(awemeRawAdLIZIZ.getType(), "live_appoint");
        }
        LJIILL();
        LJIL();
        ((HashMap) this.S).clear();
        ((HashMap) this.S).put("tag", "draw_ad");
        ((HashMap) this.S).put("label", "auto_othershow");
        ((HashMap) this.S).put("refer", "button");
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.r);
        if (awemeRawAdLIZIZ2 != null) {
            ((HashMap) this.S).put("creative_id", awemeRawAdLIZIZ2.getCreativeId());
            ((HashMap) this.S).put("log_extra", awemeRawAdLIZIZ2.getLogExtra());
            ((HashMap) this.S).put("group_id", awemeRawAdLIZIZ2.getGroupId());
        }
        ((HashMap) this.S).put("ad_extra_data", getExtraJson());
        ((HashMap) this.T).clear();
        ((HashMap) this.T).put("tag", "draw_ad");
        ((HashMap) this.T).put("label", "auto_realtimeclick");
        ((HashMap) this.T).put("refer", "button");
        if (awemeRawAdLIZIZ2 != null) {
            ((HashMap) this.T).put("creative_id", awemeRawAdLIZIZ2.getCreativeId());
            ((HashMap) this.T).put("log_extra", awemeRawAdLIZIZ2.getLogExtra());
            ((HashMap) this.T).put("group_id", awemeRawAdLIZIZ2.getGroupId());
        }
        Aweme aweme = this.r;
        HashMap map = new HashMap();
        if (aweme != null && aweme.getAuthor() != null) {
            map.put("author_id", aweme.getAuthor().getUid());
            map.put("anchor_id", aweme.getAuthor().getUid());
            long id = aweme.getAuthor().roomId;
            if (id == 0 && aweme.getLiveRoom() != null) {
                id = aweme.getLiveRoom().getId();
            }
            map.put("room_id", String.valueOf(id));
        }
        map.put("sub_refer", "button_native");
        ((HashMap) this.T).put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
        C1060680dbD c1060680dbD = new C1060680dbD();
        Map<String, ? extends Object> params = this.S;
        Intrinsics.checkNotNullParameter(params, "params");
        c1060680dbD.LJ = params;
        Map<String, ? extends Object> params2 = this.T;
        Intrinsics.checkNotNullParameter(params2, "params");
        c1060680dbD.LJFF = params2;
        TrackShowMode mode = TrackShowMode.ONCE;
        Intrinsics.checkNotNullParameter(mode, "mode");
        c1060680dbD.LIZJ = mode;
        C12KN.LIZIZ(this, c1060680dbD.LIZ());
        LIZ();
        setVisibility(0);
        String strLIZIZ = AdShowUtilsServiceImpl.LJI().LIZIZ(getContext(), this.r);
        if (AwemeRawAdExtensions.LJII(this.r)) {
            LJIILLIIL(strLIZIZ);
        } else if (AwemeRawAdExtensions.LJIIIIZZ(this.r) && CommonAdDataBaseUtils.LJJJJJL(this.B)) {
            LJIIZILJ(C877410YNk.LJI(getContext(), awemeRawAdLIZIZ, getContext().getDrawable(R.drawable.__res_0x7f081f87)));
        } else {
            boolean zLJIJJ = LJIJJ();
            if (this.z && this.y && awemeRawAdLIZIZ != null) {
                strLIZIZ = awemeRawAdLIZIZ.getClickedBtnText();
            }
            if (zLJIJJ) {
                strLIZIZ = this.f9132m.getString(R.string.__res_0x7f110e49, strLIZIZ);
            }
            LJIIZILJ(strLIZIZ);
        }
        LJJIFFI();
        if (awemeRawAdLIZIZ != null && AwemeRawAdExtensions.LJI(this.r)) {
            LiveAdOuterService.LJIIL().LJFF(awemeRawAdLIZIZ.getAdxCoinCoolSec() * 1000);
        }
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
        if (NativeButtonStyleAB.LIZ(this.r)) {
            Context context = getContext();
            if (!NativeButtonStyleAB.LIZ(this.r) && ((Number) NativeButtonStyleAB.LIZ.getValue()).intValue() != 2) {
                i = 34;
            } else {
                i = 36;
            }
            layoutParams2.height = (int) LJIIJ(UIUtils.dip2Px(context, i));
            layoutParams.width = (int) LJIIJ(UIUtils.dip2Px(getContext(), 20.0f));
            layoutParams.height = (int) LJIIJ(UIUtils.dip2Px(getContext(), 20.0f));
            setBackgroundResource(R.drawable.__res_0x7f080e2e);
            this.f9130J.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601ae));
            this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601ae));
            this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601ae));
            this.i.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601ae));
        } else if (CommonAdUtilsKt.LJIIJ(this.r) && awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getUseAuroraPortal() == 1) {
            layoutParams2.height = (int) LJIIJ(UIUtils.dip2Px(getContext(), 36.0f));
            layoutParams.width = (int) LJIIJ(UIUtils.dip2Px(getContext(), 16.0f));
            layoutParams.height = (int) LJIIJ(UIUtils.dip2Px(getContext(), 16.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(getContext(), 8.0f));
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06175f));
            setBackground(gradientDrawable);
            this.f9130J.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600b5));
            this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060097));
            this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
            this.i.clearColorFilter();
        } else {
            layoutParams2.height = (int) LJIIJ(UIUtils.dip2Px(getContext(), 34.0f) + 0.5d);
            layoutParams.width = (int) LJIIJ(UIUtils.dip2Px(getContext(), 15.0f));
            layoutParams.height = (int) LJIIJ(UIUtils.dip2Px(getContext(), 16.0f));
            setBackgroundResource(R.drawable.__res_0x7f084252);
            this.f9130J.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600b5));
            this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060097));
            this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
            this.i.clearColorFilter();
        }
        if (LJIIJJI()) {
            layoutParams2.height = (int) UIUtils.dip2Px(getContext(), 36.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, layoutParams);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        AnonymousClass1976 anonymousClass1976 = this.R;
        if (anonymousClass1976 != null) {
            anonymousClass1976.onChanged();
        }
    }

    public ButtonAdBottomLabelView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.S = new HashMap();
        this.T = new HashMap();
        this.f9132m = context;
        setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0WtL
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                if (Build.VERSION.SDK_INT >= 28) {
                    accessibilityNodeInfo.setTooltipText(context.getResources().getString(R.string.__res_0x7f110ec1));
                }
            }
        });
        setDefaultColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601cd));
        this.G = context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070313);
        this.H = context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070314);
    }

    public final void LIZIZ(View view, Runnable runnable) {
        if (runnable == null || view == null || !ViewCompat.isAttachedToWindow(view)) {
            return;
        }
        if (ViewUtils.LJII(view) && !AppMonitor.INSTANCE.isAppBackground() && ForegroundActivityMonitor.LIZ(view.getContext()) != 2) {
            runnable.run();
            C192H.LIZIZ(this.Q.getAweme(), "na_btn", ProfileManager.VERSION);
        } else {
            TimonTransmit.android_view_View_postDelayed(view, new ARunnableS93S0300000_44(this, view, runnable, 3), 100L);
        }
    }

    public final void LJIJI(float f, int i, int i2) {
        int i3;
        Boolean bool;
        int iIntValue;
        final int iIntValue2;
        Integer animDuration;
        Integer shotTimeInterval;
        int i4 = i2;
        final float f2 = f;
        if (NativeButtonStyleAB.LIZ(this.r)) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.r);
        final GradientDrawable gradientDrawable = new GradientDrawable();
        if (CommonAdUtilsKt.LJIIJ(this.r) && awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getUseAuroraPortal() == 1) {
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(getContext(), 8.0f));
        } else {
            Context context = getContext();
            if (!NativeButtonStyleAB.LIZ(this.r) && ((Number) NativeButtonStyleAB.LIZ.getValue()).intValue() != 2) {
                i3 = 4;
            } else {
                i3 = 8;
            }
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(context, i3));
        }
        if (CommonAdDataBaseUtils.LJJZ(this.r)) {
            this.v.setVisibility(0);
            if (!CommonAdDataBaseUtils.LJJJJZI(this.r)) {
                i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c3d);
                f2 = 1.0f;
            }
            i4 = 0;
        } else {
            this.v.setVisibility(8);
        }
        final int iLJ = SplashAdServices.LIZIZ().LJ(this.r);
        if (iLJ == -1) {
            iLJ = i;
        }
        if (f2 == 1.0f && LJIILIIL()) {
            gradientDrawable.setColor(getDefaultColor());
            setBackground(gradientDrawable);
            Lazy lazy = NativeButtonChangeColorExp.LIZ;
            if (lazy.getValue() != null) {
                ChangeColorConfig changeColorConfig = (ChangeColorConfig) lazy.getValue();
                if (changeColorConfig != null && (shotTimeInterval = changeColorConfig.getShotTimeInterval()) != null) {
                    iIntValue = shotTimeInterval.intValue() * 1000;
                } else {
                    iIntValue = -1;
                }
                ChangeColorConfig changeColorConfig2 = (ChangeColorConfig) lazy.getValue();
                if (changeColorConfig2 != null && (animDuration = changeColorConfig2.getAnimDuration()) != null) {
                    iIntValue2 = animDuration.intValue() * 100;
                } else {
                    iIntValue2 = -1;
                }
                if (this.K == null) {
                    this.K = new C1673130tX2();
                }
                this.K.LIZIZ(this.Q, iIntValue, new Function1() { // from class: X.08lP
                    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
                    @Override // kotlin.jvm.functions.Function1
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object invoke(java.lang.Object r16) {
                        /*
                            Method dump skipped, instructions count: 251
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2252808lP.invoke(java.lang.Object):java.lang.Object");
                    }
                });
                return;
            }
        }
        if (this.L != null) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.r);
            if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.getUseAuroraPortal() == 1 && iLJ != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000") && !this.L.LIZIZ() && f2 == 1.0f) {
                this.L.LIZLLL(iLJ);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.6f, 1.0f);
                valueAnimatorOfFloat.setDuration(500L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 66));
                valueAnimatorOfFloat.start();
                bool = Boolean.TRUE;
            } else {
                bool = Boolean.FALSE;
            }
            if (bool.booleanValue()) {
                return;
            }
        }
        if (i4 == 0) {
            gradientDrawable.setColor(iLJ);
            setBackground(gradientDrawable);
            this.f.setAlpha(f2);
            this.i.setAlpha(f2);
            if (NativeButtonShowWithBlingAnimAB.LIZ(this.r)) {
                LJJ();
                return;
            }
            return;
        }
        gradientDrawable.setColor(getBackGroundColor());
        long j = i4;
        C10787043q.LIZJ(this, gradientDrawable, getBackGroundColor(), iLJ, j);
        this.f.animate().alpha(f2).setDuration(j).start();
        this.i.animate().alpha(f2).setDuration(j).start();
        if (!NativeButtonShowWithBlingAnimAB.LIZ(this.r)) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(this, new ARunnableS380S0100000_44(this, 39), j);
    }
}
