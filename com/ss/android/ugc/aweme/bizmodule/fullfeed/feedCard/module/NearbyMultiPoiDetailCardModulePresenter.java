package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module;

import O.O;
import X.AbstractC1011080cJD;
import X.AbstractC1011380cJh;
import X.AnonymousClass0198;
import X.C08Q5;
import X.C0GZC;
import X.C1010630cIU;
import X.C14HE;
import X.C1532100prZ;
import X.C920003bv;
import X.C997880bxv;
import X.InterfaceC1010510cII;
import X.InterfaceC1011390cJi;
import X.InterfaceC1148280fsV;
import X.InterfaceC1903800zX5;
import X.RunnableC1010120cHf;
import Y.AObserverS253S0100000_23;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.basic.utils.NearbyLifeCardHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiCardBgStyleHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiDetailCardModulePresenter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko.GeckoResourceLoader;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.MultiPoiTitleGradientDmtTextView;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.multipoicard.MultiPoiDetailCardContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard;
import com.ss.android.ugc.aweme.feed.model.nearby.UiStyle;
import com.ss.android.ugc.aweme.feed.model.nearby.UiStyleBgAB;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.vm.NearbyFeedCardVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyMultiPoiDetailCardModulePresenter extends AbstractC1011080cJD implements C08Q5 {
    public static final Map<String, Boolean> P0;
    public boolean A;
    public boolean B;
    public boolean D;
    public int F;
    public final Lazy H0;
    public final GeckoResourceLoader L0;
    public boolean S;
    public boolean T;
    public InterfaceC1148280fsV U;
    public InterfaceC1903800zX5 V;
    public AnimatorSet W;

    /* renamed from: X, reason: collision with root package name */
    public Animator f8742X;

    /* renamed from: Y, reason: collision with root package name */
    public final TransmitHandler f8743Y;
    public final RunnableC1010120cHf Z;
    public ConstraintLayout e;
    public SmartImageView f;
    public LottieAnimationView g;
    public MultiPoiDetailCardContainer h;
    public SmartImageView i;
    public MultiPoiTitleGradientDmtTextView j;
    public MultiPoiTitleGradientDmtTextView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f8744m;
    public View n;
    public ImageView o;
    public View p;
    public FrameLayout q;
    public SmartImageView r;
    public SmartImageView s;

    /* renamed from: t, reason: collision with root package name */
    public View f8745t;
    public View u;
    public SimplePoiInfoStruct x;
    public boolean y;
    public long z;
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(351));
    public int w = UiStyleBgAB.NORMAL.getValue();
    public int C = -1;
    public int E = 3;
    public int G = -1;
    public int H = -1;
    public int I = -1;

    /* renamed from: J, reason: collision with root package name */
    public int f8740J = -1;
    public int K = -1;
    public float L = -1.0f;
    public int M = -1;
    public int N = -1;

    /* renamed from: O, reason: collision with root package name */
    public float f8741O = -1.0f;
    public float P = -1.0f;
    public float Q = -1.0f;
    public float R = -1.0f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0779  */
    /* JADX WARN: Type inference failed for: r0v27, types: [android.widget.ImageView, androidx.appcompat.widget.AppCompatImageView] */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v98 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.multipoicard.MultiPoiDetailBtn] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.graphics.drawable.Drawable, android.graphics.drawable.GradientDrawable] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.animation.Animator, android.animation.AnimatorSet, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiDetailCardModulePresenter.X(com.ss.android.ugc.aweme.feed.model.nearby.NearbyMultiPoiDetailCard):void");
    }

    public final Integer Y() {
        SimplePoiInfoStruct simplePoiInfoStruct = this.x;
        if (simplePoiInfoStruct != null) {
            return simplePoiInfoStruct.getHue();
        }
        return null;
    }

    public final void e0() {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2 = this.g;
        if (lottieAnimationView2 != null && lottieAnimationView2.isAnimating() && (lottieAnimationView = this.g) != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    @Override // X.AbstractC1011080cJD
    public final void unBindSafe() {
        QmiHandler.removeCallbacks2(this.f8743Y, this.Z);
        AnimatorSet animatorSet = this.W;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        LottieAnimationView lottieAnimationView = this.g;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        this.V = null;
        this.U = null;
        this.y = false;
    }

    static {
        Boolean bool = Boolean.TRUE;
        P0 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("first_sort_id", bool), TuplesKt.to("second_sort_id", bool), TuplesKt.to("third_sort_id", bool));
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0cHf] */
    public NearbyMultiPoiDetailCardModulePresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NearbyMultiPoiDetailCardModulePresenter_<init>_mHandler");
        this.f8743Y = transmitHandler;
        this.Z = new Runnable() { // from class: X.0cHf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = NearbyMultiPoiCardBgStyleHelper.LIZ;
                if (NearbyMultiPoiCardBgStyleHelper.LJII(Integer.valueOf(this.a.w))) {
                    MultiPoiDetailCardContainer multiPoiDetailCardContainer = this.a.h;
                    if (multiPoiDetailCardContainer != null) {
                        multiPoiDetailCardContainer.LIZLLL();
                        return;
                    }
                    return;
                }
                MultiPoiDetailCardContainer multiPoiDetailCardContainer2 = this.a.h;
                if (multiPoiDetailCardContainer2 == null) {
                    return;
                }
                multiPoiDetailCardContainer2.LIZJ();
            }
        };
        this.H0 = LazyKt__LazyJVMKt.lazy(new Function0<LayerDrawable>() { // from class: com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.NearbyMultiPoiDetailCardModulePresenter$mListBgDefaultDrawable$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LayerDrawable invoke() {
                int[] iArrLIZ = NearbyMultiPoiCardBgStyleHelper.LIZ(3, (String[]) NearbyMultiPoiCardBgStyleHelper.LJFF.getValue());
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArrLIZ);
                NearbyMultiPoiDetailCardModulePresenter nearbyMultiPoiDetailCardModulePresenter = this.this$0;
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(UIUtils.dip2Px(nearbyMultiPoiDetailCardModulePresenter.getQContext().context(), 20.0f));
                if (Build.VERSION.SDK_INT >= 29) {
                    gradientDrawable.setColors(iArrLIZ, new float[]{0.0f, 0.07f, 1.0f});
                }
                LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
                NearbyMultiPoiDetailCardModulePresenter nearbyMultiPoiDetailCardModulePresenter2 = this.this$0;
                int iDip2Px = (int) UIUtils.dip2Px(nearbyMultiPoiDetailCardModulePresenter2.getQContext().context(), 16.0f);
                layerDrawable.setLayerInset(0, iDip2Px, (int) UIUtils.dip2Px(nearbyMultiPoiDetailCardModulePresenter2.getQContext().context(), 10.0f), iDip2Px, (int) UIUtils.dip2Px(nearbyMultiPoiDetailCardModulePresenter2.getQContext().context(), 50.0f));
                return layerDrawable;
            }
        });
        this.L0 = new GeckoResourceLoader("nearby_resource_multi_poi_detail_card");
    }

    @Override // X.AbstractC1011080cJD
    public final void T() {
        this.e = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pm1);
        this.f = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_j_res_0x7f0a593f);
        this.g = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p_4);
        this.h = (MultiPoiDetailCardContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.pm2);
        this.i = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_k_res_0x7f0a5940);
        this.j = (MultiPoiTitleGradientDmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2rb_res_0x7f0abac7);
        this.k = (MultiPoiTitleGradientDmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2rc_res_0x7f0abac8);
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._2ra_res_0x7f0abac6);
        this.f8744m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yqc);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yqb);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_m_res_0x7f0a5942);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.r1d);
        this.q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i2__res_0x7f0a3e1c);
        this.r = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_i_res_0x7f0a593e);
        this.s = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m_l_res_0x7f0a5941);
        this.f8745t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.yqf);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.i2_);
    }

    public final void Z(String str) {
        this.U = new InterfaceC1148280fsV() { // from class: X.0fsR
            public final /* synthetic */ String b = "/images/";

            @Override // com.airbnb.lottie.ImageAssetDelegate
            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
                if (lottieImageAsset == null) {
                    return null;
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = this.a.getQContext().context().getResources().getDisplayMetrics().densityDpi;
                try {
                    GeckoResourceLoader geckoResourceLoader = this.a.L0;
                    new StringBuilder();
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(geckoResourceLoader.LJFF(O.C(this.b, File.separator, lottieImageAsset.getFileName())), options);
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.mod.NearbyMultiPoiDetailCardModulePresenter$initLottie$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("MultiPoiDetailCardP", O.C("get lottie image res failed: ", lottieImageAsset.getFileName()));
                    return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                }
            }

            @Override // X.InterfaceC1148280fsV
            public final void fetchBitmapAsync(LottieImageAsset lottieImageAsset, InterfaceC1903780zX3<Bitmap> interfaceC1903780zX3) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = this.a.getQContext().context().getResources().getDisplayMetrics().densityDpi;
                try {
                    GeckoResourceLoader geckoResourceLoader = this.a.L0;
                    new StringBuilder();
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(geckoResourceLoader.LJFF(O.C(this.b, File.separator, lottieImageAsset.getFileName())), options);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                        ((C1903790zX4) interfaceC1903780zX3).onSuccess(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                    } else {
                        ((C1903790zX4) interfaceC1903780zX3).onFailed();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.mod.NearbyMultiPoiDetailCardModulePresenter$initLottie$1", "fetchBitmapAsync", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("MultiPoiDetailCardP", O.C("get lottie image res failed: ", lottieImageAsset.getFileName()));
                    ((C1903790zX4) interfaceC1903780zX3).onFailed();
                }
            }
        };
        this.V = new InterfaceC1903800zX5() { // from class: X.0cJF
            @Override // X.InterfaceC1903800zX5
            public final void LIZ(String str2) {
                final NearbyMultiPoiDetailCardModulePresenter nearbyMultiPoiDetailCardModulePresenter = this.LIZ;
                Runnable runnable = new Runnable() { // from class: X.0cJI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        nearbyMultiPoiDetailCardModulePresenter.S = false;
                    }
                };
                nearbyMultiPoiDetailCardModulePresenter.getClass();
                MainThreadExecutor.INSTANCE.LIZ(0L, runnable);
            }

            @Override // X.InterfaceC1903800zX5
            public final void LIZIZ(final LottieComposition lottieComposition) {
                final NearbyMultiPoiDetailCardModulePresenter nearbyMultiPoiDetailCardModulePresenter = this.LIZ;
                Runnable runnable = new Runnable() { // from class: X.0cJA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LottieAnimationView lottieAnimationView;
                        LottieComposition lottieComposition2 = lottieComposition;
                        if (lottieComposition2 != null) {
                            NearbyMultiPoiDetailCardModulePresenter nearbyMultiPoiDetailCardModulePresenter2 = nearbyMultiPoiDetailCardModulePresenter;
                            LottieAnimationView lottieAnimationView2 = nearbyMultiPoiDetailCardModulePresenter2.g;
                            if (lottieAnimationView2 != null) {
                                lottieAnimationView2.setComposition(lottieComposition2);
                            }
                            LottieAnimationView lottieAnimationView3 = nearbyMultiPoiDetailCardModulePresenter2.g;
                            if (lottieAnimationView3 != null) {
                                lottieAnimationView3.setImageAssetDelegate(nearbyMultiPoiDetailCardModulePresenter2.U);
                            }
                            LottieAnimationView lottieAnimationView4 = nearbyMultiPoiDetailCardModulePresenter2.g;
                            if (lottieAnimationView4 != null) {
                                lottieAnimationView4.setRepeatCount(-1);
                            }
                            LottieAnimationView lottieAnimationView5 = nearbyMultiPoiDetailCardModulePresenter2.g;
                            if (lottieAnimationView5 != null) {
                                lottieAnimationView5.useHardwareAcceleration(true);
                            }
                            nearbyMultiPoiDetailCardModulePresenter2.S = true;
                            if (nearbyMultiPoiDetailCardModulePresenter2.T && (lottieAnimationView = nearbyMultiPoiDetailCardModulePresenter2.g) != null && lottieAnimationView.getVisibility() == 0 && nearbyMultiPoiDetailCardModulePresenter2.S) {
                                lottieAnimationView.setProgress(0.0f);
                                lottieAnimationView.playAnimation();
                                nearbyMultiPoiDetailCardModulePresenter2.y = true;
                                if (!nearbyMultiPoiDetailCardModulePresenter2.A) {
                                    CrashlyticsWrapper.log("MultiPoiDetailCardP", "page not resume when res ready, pause immediately.");
                                    nearbyMultiPoiDetailCardModulePresenter2.e0();
                                }
                            }
                        }
                    }
                };
                nearbyMultiPoiDetailCardModulePresenter.getClass();
                MainThreadExecutor.INSTANCE.LIZ(0L, runnable);
            }
        };
        LottieCompositionFactory.fromJsonFileAsync(str, null, this.U, this.V);
    }

    public final void c0(MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView) {
        if (multiPoiTitleGradientDmtTextView == null) {
            return;
        }
        TextPaint paint = multiPoiTitleGradientDmtTextView.getPaint();
        if (paint != null) {
            paint.setShader(null);
        }
        multiPoiTitleGradientDmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.ConstTextInverse));
    }

    public final void i0(boolean z) {
        long j;
        AnimatorSet animatorSet = this.W;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView = this.j;
        if (multiPoiTitleGradientDmtTextView != null) {
            V(arrayList, multiPoiTitleGradientDmtTextView, z);
        }
        MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView2 = this.k;
        if (multiPoiTitleGradientDmtTextView2 != null) {
            V(arrayList, multiPoiTitleGradientDmtTextView2, z);
        }
        DmtTextView dmtTextView = this.l;
        if (dmtTextView != null) {
            V(arrayList, dmtTextView, z);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(arrayList);
        if (z) {
            j = 120;
        } else {
            j = 300;
        }
        animatorSet2.setDuration(j);
        this.W = animatorSet2;
        animatorSet2.start();
    }

    public final void a0(final boolean z) {
        int i;
        MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView = this.j;
        if (multiPoiTitleGradientDmtTextView != null) {
            float f = this.R;
            multiPoiTitleGradientDmtTextView.setShadowLayer(f, 0.0f, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40DE2727"));
        }
        MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView2 = this.k;
        if (multiPoiTitleGradientDmtTextView2 != null) {
            float f2 = this.R;
            multiPoiTitleGradientDmtTextView2.setShadowLayer(f2, 0.0f, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40DE2727"));
        }
        SmartImageView smartImageView = this.f;
        if (smartImageView != null) {
            smartImageView.setPlaceholderImage(R.drawable.__res_0x7f084a47);
        }
        if (AnonymousClass0198.LIZ()) {
            C1532100prZ.LIZ.LIZ("poi_card/nearby_multi_poi_list_bg_black_shadow.9.png").LIZJ(new ALambdaS909S0100000_25(this, 51), false);
        } else {
            ImageView imageView = this.o;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f084a49);
            }
        }
        W(-1, this.N, this.n);
        LottieAnimationView lottieAnimationView = this.g;
        if (lottieAnimationView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            lottieAnimationView.setVisibility(i);
        }
        this.S = false;
        Task.call(new Callable() { // from class: X.0cIH
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strLJFF;
                NearbyMultiPoiDetailCardModulePresenter nearbyMultiPoiDetailCardModulePresenter = this.a;
                nearbyMultiPoiDetailCardModulePresenter.L0.LJIIIZ(nearbyMultiPoiDetailCardModulePresenter.f, "/red_background.png", true, R.drawable.__res_0x7f084a47, null);
                NearbyMultiPoiDetailCardModulePresenter nearbyMultiPoiDetailCardModulePresenter2 = this.a;
                nearbyMultiPoiDetailCardModulePresenter2.L0.LJIIIZ(nearbyMultiPoiDetailCardModulePresenter2.i, "/red_heart.png", true, -1, null);
                if (z && (strLJFF = this.a.L0.LJFF("/red_lottie.json")) != null) {
                    this.a.Z(strLJFF);
                }
                return Unit.INSTANCE;
            }
        }, Task.BACKGROUND_EXECUTOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1011080cJD
    public final void observeVM(Fragment fragment) {
        if (fragment != 0) {
            Lazy lazy = NearbyMultiPoiCardBgStyleHelper.LIZ;
            if (NearbyMultiPoiCardBgStyleHelper.LJII(Integer.valueOf(this.w))) {
                ((InterfaceC1010510cII) this.v.getValue()).LIZ(fragment);
            }
            NearbyFeedCardVM nearbyFeedCardVM = (NearbyFeedCardVM) ViewModelProviders.of(fragment, ((QViewModelOwner) fragment).getFactory()).get(NearbyFeedCardVM.class);
            nearbyFeedCardVM.a.observe(fragment, new AObserverS253S0100000_23(this, 8));
            nearbyFeedCardVM.d.observe(fragment, new C0GZC(new ALambdaS907S0100000_23(this, 282)));
            nearbyFeedCardVM.e.observe(fragment, new AObserverS253S0100000_23(this, 9));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [X.0cIK] */
    @Override // X.AbstractC1011080cJD
    public final void U(AbstractC1011380cJh abstractC1011380cJh) throws Throwable {
        NearbyLifeCardStruct nearbyLifeCardStruct;
        int value;
        SimplePoiInfoStruct simplePoiInfoStruct;
        float f;
        float f2;
        float f3;
        int iDip2Px;
        int statusBarHeight;
        int i;
        float f4;
        int iDip2Px2;
        int statusBarHeight2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        float f5;
        int value2;
        Drawable drawable;
        ImageView imageView;
        String firstTitle;
        String secondTitle;
        Aweme aweme;
        int iIntValue;
        String lynxUrl;
        Integer hue;
        ConstraintLayout.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        FrameLayout.LayoutParams layoutParams4;
        int i2;
        List<SimplePoiInfoStruct> simplePoiInfos;
        Aweme aweme2;
        ViewGroup.LayoutParams layoutParams5 = null;
        if (abstractC1011380cJh != null && (aweme2 = abstractC1011380cJh.b) != null) {
            nearbyLifeCardStruct = aweme2.getNearbyLifeCardStruct();
        } else {
            nearbyLifeCardStruct = null;
        }
        NearbyMultiPoiDetailCard nearbyMultiPoiDetailCardLIZIZ = NearbyLifeCardHelper.LIZIZ(nearbyLifeCardStruct);
        this.C = this.L0.LIZJ() ? 1 : 0;
        if (nearbyMultiPoiDetailCardLIZIZ != null) {
            value = nearbyMultiPoiDetailCardLIZIZ.getUiStyleBgAB();
        } else {
            value = UiStyleBgAB.NORMAL.getValue();
        }
        this.w = value;
        if (nearbyMultiPoiDetailCardLIZIZ != null && (simplePoiInfos = nearbyMultiPoiDetailCardLIZIZ.getSimplePoiInfos()) != null) {
            simplePoiInfoStruct = simplePoiInfos.get(0);
        } else {
            simplePoiInfoStruct = null;
        }
        this.x = simplePoiInfoStruct;
        Context context = getQContext().context();
        this.M = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0708a3);
        Lazy lazy = NearbyMultiPoiCardBgStyleHelper.LIZ;
        int i3 = this.w;
        if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i3))) {
            f = 551.0f;
        } else if (NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i3))) {
            f = 550.0f;
        } else {
            f = 582.0f;
        }
        this.f8741O = UIUtils.dip2Px(context, f);
        int i4 = this.w;
        if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i4))) {
            f2 = 495.0f;
        } else if (NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i4))) {
            f2 = 491.0f;
        } else {
            f2 = 520.0f;
        }
        this.P = UIUtils.dip2Px(context, f2);
        int i5 = this.w;
        if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i5))) {
            f3 = 535.0f;
        } else if (NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i5))) {
            f3 = 531.0f;
        } else {
            f3 = 560.0f;
        }
        this.Q = UIUtils.dip2Px(context, f3);
        this.R = UIUtils.dip2Px(context, 2.0f);
        if (C14HE.LJIJ <= 0) {
            Context context2 = getQContext().context();
            C14HE c14he = C920003bv.LIZ;
            Context context3 = getQContext().context();
            c14he.getClass();
            iDip2Px = (int) UIUtils.dip2Px(context2, C14HE.LJIIJ(context3));
        } else {
            iDip2Px = 0;
        }
        if (C14HE.LJIIJJI() <= 0) {
            statusBarHeight = ScreenUtils.getStatusBarHeight();
        } else {
            statusBarHeight = 0;
        }
        int i6 = ((C14HE.LJIJI - iDip2Px) - statusBarHeight) - this.M;
        float f6 = 12.0f;
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            if (i6 < this.Q) {
                i2 = 2;
            } else {
                i2 = 3;
            }
            this.E = i2;
            b0(i2, context);
        } else {
            float f7 = i6;
            if (f7 < this.P) {
                i = 2;
            } else {
                i = 3;
            }
            this.E = i;
            if (f7 < this.f8741O) {
                b0(i, context);
            } else {
                this.F = 0;
                this.f8740J = (int) UIUtils.dip2Px(context, NearbyMultiPoiCardBgStyleHelper.LJ(0, this.w));
                this.K = (int) UIUtils.dip2Px(context, NearbyMultiPoiCardBgStyleHelper.LJFF(0, this.F, this.w));
                this.G = (int) UIUtils.dip2Px(context, NearbyMultiPoiCardBgStyleHelper.LIZLLL(this.F, this.w));
                if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(this.w))) {
                    f4 = 12.0f;
                } else {
                    f4 = 0.0f;
                }
                this.H = (int) UIUtils.dip2Px(context, f4);
                this.I = (int) UIUtils.dip2Px(context, NearbyMultiPoiCardBgStyleHelper.LIZJ(0, this.F, this.w));
                this.L = NearbyMultiPoiCardBgStyleHelper.LJI(this.F, this.w);
                this.N = (int) UIUtils.dip2Px(getQContext().context(), 62.0f);
            }
        }
        int i7 = this.E;
        for (String str : P0.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            P0.put(str, Boolean.FALSE);
        }
        if (i7 >= 1) {
            P0.put("first_sort_id", Boolean.TRUE);
            if (i7 >= 2) {
                P0.put("second_sort_id", Boolean.TRUE);
                if (i7 >= 3) {
                    P0.put("third_sort_id", Boolean.TRUE);
                }
            }
        }
        if (C14HE.LJIJ <= 0) {
            Context context4 = getQContext().context();
            C14HE c14he2 = C920003bv.LIZ;
            Context context5 = getQContext().context();
            c14he2.getClass();
            iDip2Px2 = (int) UIUtils.dip2Px(context4, C14HE.LJIIJ(context5));
            View view = this.p;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            View view2 = this.p;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            iDip2Px2 = 0;
        }
        if (C14HE.LJIIJJI() <= 0) {
            statusBarHeight2 = ScreenUtils.getStatusBarHeight();
        } else {
            statusBarHeight2 = 0;
        }
        ConstraintLayout constraintLayout = this.e;
        if (constraintLayout != null) {
            layoutParams = constraintLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams4 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams4.bottomMargin = iDip2Px2;
            ConstraintLayout constraintLayout2 = this.e;
            if (constraintLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams4);
            }
        }
        View view3 = this.f8744m;
        if (view3 != null) {
            layoutParams2 = view3.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams2.topMargin = statusBarHeight2 + this.M;
            View view4 = this.f8744m;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams2);
            }
        }
        W(-1, this.f8740J, this.l);
        W(this.K, -1, this.j);
        View view5 = this.f8745t;
        Context context6 = getQContext().context();
        Lazy lazy2 = NearbyMultiPoiCardBgStyleHelper.LIZ;
        int i8 = this.w;
        if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i8))) {
            f6 = 0.0f;
        } else if (NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i8))) {
            f6 = 50.0f;
        }
        W(-1, (int) UIUtils.dip2Px(context6, f6), view5);
        ImageView imageView2 = this.o;
        int i9 = this.H;
        int i10 = this.G;
        int i11 = this.I;
        if (imageView2 != null) {
            ViewGroup.LayoutParams layoutParams6 = imageView2.getLayoutParams();
            if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                if (i10 >= 0) {
                    marginLayoutParams.topMargin = i10;
                }
                if (i9 >= 0) {
                    marginLayoutParams.setMarginStart(i9);
                }
                if (i11 >= 0) {
                    marginLayoutParams.setMarginEnd(i11);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
            }
        }
        MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView = this.j;
        float f8 = this.L;
        if (multiPoiTitleGradientDmtTextView != null && f8 >= 0.0f) {
            multiPoiTitleGradientDmtTextView.setTextSize(1, f8);
        }
        MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView2 = this.k;
        float f9 = this.L;
        if (multiPoiTitleGradientDmtTextView2 != null && f9 >= 0.0f) {
            multiPoiTitleGradientDmtTextView2.setTextSize(1, f9);
        }
        View view6 = this.u;
        int i12 = this.w;
        if (!NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(i12)) && !NearbyMultiPoiCardBgStyleHelper.LJIIIZ(Integer.valueOf(i12))) {
            f5 = 4.0f;
        } else {
            f5 = 2.6f;
        }
        if (view6 != null && f5 >= 0.0f) {
            ViewGroup.LayoutParams layoutParams7 = view6.getLayoutParams();
            if ((layoutParams7 instanceof ConstraintLayout.LayoutParams) && (layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams7) != null) {
                layoutParams3.verticalWeight = f5;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams3);
            }
        }
        FrameLayout frameLayout = this.q;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        SmartImageView smartImageView = this.s;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView3 = this.k;
        if (multiPoiTitleGradientDmtTextView3 != null) {
            multiPoiTitleGradientDmtTextView3.setVisibility(0);
        }
        SmartImageView smartImageView2 = this.i;
        if (smartImageView2 != null) {
            smartImageView2.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView = this.g;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView4 = this.j;
        if (multiPoiTitleGradientDmtTextView4 != null) {
            multiPoiTitleGradientDmtTextView4.setPadding(0, 0, 0, 0);
        }
        c0(this.j);
        c0(this.k);
        f0(this.j, 0.0f);
        f0(this.k, 0.0f);
        f0(this.l, 0.0f);
        DmtTextView dmtTextView = this.l;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.ConstTextInverse));
        }
        DmtTextView dmtTextView2 = this.l;
        if (dmtTextView2 != null) {
            dmtTextView2.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
        if (NearbyMultiPoiCardBgStyleHelper.LJII(Integer.valueOf(this.w))) {
            FrameLayout frameLayout2 = this.q;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            AbstractC1011380cJh abstractC1011380cJh2 = this.d;
            if (abstractC1011380cJh2 != null && (aweme = abstractC1011380cJh2.b) != null) {
                InterfaceC1010510cII interfaceC1010510cII = (InterfaceC1010510cII) this.v.getValue();
                SimplePoiInfoStruct simplePoiInfoStruct2 = this.x;
                if (simplePoiInfoStruct2 != null && (hue = simplePoiInfoStruct2.getHue()) != null) {
                    iIntValue = hue.intValue();
                } else {
                    iIntValue = 0;
                }
                SimplePoiInfoStruct simplePoiInfoStruct3 = this.x;
                if (simplePoiInfoStruct3 != null) {
                    lynxUrl = simplePoiInfoStruct3.getLynxUrl();
                } else {
                    lynxUrl = null;
                }
                FrameLayout frameLayout3 = this.q;
                Intrinsics.checkNotNull(frameLayout3, "null cannot be cast to non-null type android.view.ViewGroup");
                interfaceC1010510cII.LIZIZ(iIntValue, aweme, lynxUrl, frameLayout3, new InterfaceC1011390cJi() { // from class: X.0cIK
                    @Override // X.InterfaceC1011390cJi
                    public final void LIZ() {
                    }
                }, null);
            }
            if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(this.w))) {
                Integer numY = Y();
                MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView5 = this.j;
                String str2 = "";
                if (nearbyMultiPoiDetailCardLIZIZ == null || (firstTitle = nearbyMultiPoiDetailCardLIZIZ.getFirstTitle()) == null) {
                    firstTitle = "";
                }
                d0(numY, multiPoiTitleGradientDmtTextView5, firstTitle, true);
                Integer numY2 = Y();
                MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView6 = this.k;
                if (nearbyMultiPoiDetailCardLIZIZ != null && (secondTitle = nearbyMultiPoiDetailCardLIZIZ.getSecondTitle()) != null) {
                    str2 = secondTitle;
                }
                d0(numY2, multiPoiTitleGradientDmtTextView6, str2, false);
                MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView7 = this.j;
                if (multiPoiTitleGradientDmtTextView7 != null) {
                    multiPoiTitleGradientDmtTextView7.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                }
                MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView8 = this.k;
                if (multiPoiTitleGradientDmtTextView8 != null) {
                    multiPoiTitleGradientDmtTextView8.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                }
                DmtTextView dmtTextView3 = this.l;
                if (dmtTextView3 != null) {
                    dmtTextView3.setTextColor(C997880bxv.LIZJ((String) ((SparseArray) NearbyMultiPoiCardBgStyleHelper.LIZJ.getValue()).get(NearbyMultiPoiCardBgStyleHelper.LIZIZ(Y()))));
                }
                f0(this.j, 0.05f);
                f0(this.k, 0.05f);
                f0(this.l, 0.05f);
            } else {
                SmartImageView smartImageView3 = this.s;
                if (smartImageView3 != null) {
                    smartImageView3.setVisibility(0);
                }
                MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView9 = this.k;
                if (multiPoiTitleGradientDmtTextView9 != null) {
                    multiPoiTitleGradientDmtTextView9.setVisibility(8);
                }
                DmtTextView dmtTextView4 = this.l;
                if (dmtTextView4 != null) {
                    dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"));
                }
                MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView10 = this.j;
                if (multiPoiTitleGradientDmtTextView10 != null) {
                    float f10 = this.R;
                    multiPoiTitleGradientDmtTextView10.setShadowLayer(f10, 0.0f, f10, C997880bxv.LIZJ((String) ((SparseArray) NearbyMultiPoiCardBgStyleHelper.LJ.getValue()).get(NearbyMultiPoiCardBgStyleHelper.LIZIZ(Y()))));
                }
                DmtTextView dmtTextView5 = this.l;
                if (dmtTextView5 != null) {
                    float f11 = this.R;
                    dmtTextView5.setShadowLayer(f11, 0.0f, f11, C997880bxv.LIZJ((String) ((SparseArray) NearbyMultiPoiCardBgStyleHelper.LJ.getValue()).get(NearbyMultiPoiCardBgStyleHelper.LIZIZ(Y()))));
                }
                MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView11 = this.j;
                if (multiPoiTitleGradientDmtTextView11 != null) {
                    multiPoiTitleGradientDmtTextView11.setPadding(0, (int) UIUtils.dip2Px(getQContext().context(), 51.0f), 0, 0);
                }
                SmartImageView smartImageView4 = this.s;
                if (smartImageView4 != null) {
                    layoutParams5 = smartImageView4.getLayoutParams();
                }
                if (!this.L0.LIZJ()) {
                    if (layoutParams5 != null) {
                        layoutParams5.height = (int) UIUtils.dip2Px(getQContext().context(), 160.0f);
                    }
                    SmartImageView smartImageView5 = this.s;
                    if (smartImageView5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView5, layoutParams5);
                    }
                    String[] strArr = (String[]) ((SparseArray) NearbyMultiPoiCardBgStyleHelper.LIZLLL.getValue()).get(NearbyMultiPoiCardBgStyleHelper.LIZIZ(Y()));
                    Intrinsics.checkNotNull(strArr);
                    int[] iArrLIZ = NearbyMultiPoiCardBgStyleHelper.LIZ(2, strArr);
                    if (iArrLIZ != null) {
                        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArrLIZ);
                        gradientDrawable.setCornerRadius(UIUtils.dip2Px(getQContext().context(), 26.0f));
                        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
                        layerDrawable.setLayerInset(0, 0, (int) UIUtils.dip2Px(getQContext().context(), 16.0f), 0, 0);
                        SmartImageView smartImageView6 = this.s;
                        if (smartImageView6 != null) {
                            smartImageView6.setImageDrawable(layerDrawable);
                        }
                    }
                } else {
                    if (layoutParams5 != null) {
                        layoutParams5.height = -2;
                    }
                    SmartImageView smartImageView7 = this.s;
                    if (smartImageView7 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView7, layoutParams5);
                    }
                    SmartImageView smartImageView8 = this.s;
                    if (smartImageView8 != null) {
                        smartImageView8.setAdjustViewBounds(true);
                    }
                    String str3 = String.format("/newUI2/cardBg%s.png", Arrays.copyOf(new Object[]{Integer.valueOf(NearbyMultiPoiCardBgStyleHelper.LIZIZ(Y()))}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    this.L0.LJIIIZ(this.s, str3, false, -1, null);
                }
            }
            if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(this.w))) {
                ImageView imageView3 = this.o;
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.__res_0x7f084a44);
                }
                SmartImageView smartImageView9 = this.r;
                if (smartImageView9 != null) {
                    smartImageView9.setVisibility(0);
                }
                this.L0.LJIIIZ(this.r, "/newUI1/whiteMask.png", false, R.drawable.__res_0x7f084a45, null);
            } else {
                if (!this.L0.LIZJ() && (drawable = (Drawable) this.H0.getValue()) != null && (imageView = this.o) != null) {
                    imageView.setImageDrawable(drawable);
                }
                String str4 = String.format("/newUI2/card_bg_%s.png", Arrays.copyOf(new Object[]{Integer.valueOf(NearbyMultiPoiCardBgStyleHelper.LIZIZ(Y()))}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                this.L0.LJIIIIZZ(this.o, str4, false, 320, -1);
            }
            SmartImageView smartImageView10 = this.i;
            if (smartImageView10 != null) {
                smartImageView10.setVisibility(8);
            }
        } else {
            this.D = false;
            if (nearbyMultiPoiDetailCardLIZIZ != null) {
                value2 = nearbyMultiPoiDetailCardLIZIZ.getUiStyle();
            } else {
                value2 = UiStyle.NORMAL.getValue();
            }
            if (value2 != UiStyle.NORMAL.getValue() && value2 == UiStyle.NORMAL_NO_ANIMATE.getValue()) {
                this.D = false;
                a0(false);
            } else {
                this.D = true;
                a0(true);
            }
        }
        ConstraintLayout constraintLayout3 = this.e;
        if (constraintLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(constraintLayout3, new View.OnLongClickListener() { // from class: X.0cHo
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view7) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view7);
                    }
                    OperateMonitor.onLongClick(view7, ViewOnLongClickListenerC1010210cHo.class.getName());
                    return LIZ(this, view7);
                }

                public static boolean LIZ(ViewOnLongClickListenerC1010210cHo viewOnLongClickListenerC1010210cHo, View view7) {
                    Aweme aweme3;
                    String simpleName = null;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC1010210cHo.toString());
                            sb.append(',');
                            if (view7 != null) {
                                simpleName = view7.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.mod.NearbyMultiPoiDetailCardModulePresenter$bindView$1", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_module_NearbyMultiPoiDetailCardModulePresenter$bindView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    NearbyMultiPoiDetailCardModulePresenter nearbyMultiPoiDetailCardModulePresenter = viewOnLongClickListenerC1010210cHo.a;
                    nearbyMultiPoiDetailCardModulePresenter.e0();
                    Context context7 = nearbyMultiPoiDetailCardModulePresenter.getQContext().context();
                    AbstractC1011380cJh abstractC1011380cJh3 = nearbyMultiPoiDetailCardModulePresenter.d;
                    if (abstractC1011380cJh3 != null && (aweme3 = abstractC1011380cJh3.b) != null) {
                        C1010630cIU.LIZ.getClass();
                        C1010630cIU.LIZLLL(context7, aweme3);
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        X(nearbyMultiPoiDetailCardLIZIZ);
    }

    public static void f0(DmtTextView dmtTextView, float f) {
        if (dmtTextView != null) {
            dmtTextView.setLetterSpacing(f);
        }
    }

    public final void b0(int i, Context context) {
        float f;
        this.F = 1;
        Lazy lazy = NearbyMultiPoiCardBgStyleHelper.LIZ;
        this.f8740J = (int) UIUtils.dip2Px(context, NearbyMultiPoiCardBgStyleHelper.LJ(1, this.w));
        this.K = (int) UIUtils.dip2Px(context, NearbyMultiPoiCardBgStyleHelper.LJFF(i, this.F, this.w));
        this.G = (int) UIUtils.dip2Px(context, NearbyMultiPoiCardBgStyleHelper.LIZLLL(this.F, this.w));
        if (NearbyMultiPoiCardBgStyleHelper.LJIIIIZZ(Integer.valueOf(this.w))) {
            f = 12.0f;
        } else {
            f = 0.0f;
        }
        this.H = (int) UIUtils.dip2Px(context, f);
        this.I = (int) UIUtils.dip2Px(context, NearbyMultiPoiCardBgStyleHelper.LIZJ(i, this.F, this.w));
        this.L = NearbyMultiPoiCardBgStyleHelper.LJI(this.F, this.w);
        this.N = (int) UIUtils.dip2Px(getQContext().context(), 52.0f);
    }

    public static void V(ArrayList arrayList, DmtTextView dmtTextView, boolean z) {
        float f;
        float[] fArr = new float[2];
        if (z) {
            f = 0.3f;
        } else {
            f = 0.0f;
        }
        fArr[0] = f;
        fArr[1] = 1.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dmtTextView, "alpha", fArr);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        arrayList.add(objectAnimatorOfFloat);
        if (!z) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dmtTextView, "translationY", 40.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    public static void W(int i, int i2, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view == null) {
            return;
        }
        if (i2 < 0 && i < 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (i2 >= 0) {
                marginLayoutParams.topMargin = i2;
            }
            if (i >= 0) {
                marginLayoutParams.setMarginStart(i);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    @Override // X.C08Q5
    public final void LLLLLJIL(int i, int i2, SimplePoiInfoStruct simplePoiInfoStruct) {
        Aweme aweme;
        if (i == 1) {
            e0();
            Context context = getQContext().context();
            AbstractC1011380cJh abstractC1011380cJh = this.d;
            if (abstractC1011380cJh != null && (aweme = abstractC1011380cJh.b) != null) {
                C1010630cIU.LIZ.getClass();
                C1010630cIU.LIZLLL(context, aweme);
                return;
            }
            return;
        }
        this.B = true;
    }

    public static void d0(Integer num, MultiPoiTitleGradientDmtTextView multiPoiTitleGradientDmtTextView, String text, boolean z) {
        int[] colors;
        if (z) {
            String[] strArr = (String[]) ((SparseArray) NearbyMultiPoiCardBgStyleHelper.LIZ.getValue()).get(NearbyMultiPoiCardBgStyleHelper.LIZIZ(num));
            Intrinsics.checkNotNull(strArr);
            colors = NearbyMultiPoiCardBgStyleHelper.LIZ(2, strArr);
        } else {
            String[] strArr2 = (String[]) ((SparseArray) NearbyMultiPoiCardBgStyleHelper.LIZIZ.getValue()).get(NearbyMultiPoiCardBgStyleHelper.LIZIZ(num));
            Intrinsics.checkNotNull(strArr2);
            colors = NearbyMultiPoiCardBgStyleHelper.LIZ(3, strArr2);
        }
        if (colors != null && multiPoiTitleGradientDmtTextView != null) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(colors, "colors");
            int length = colors.length;
            if (length >= 2 && length <= 3) {
                float[] fArr = new float[length];
                fArr[0] = 0.0f;
                if (length > 2) {
                    fArr[1] = 0.5f;
                }
                fArr[length - 1] = 1.0f;
                multiPoiTitleGradientDmtTextView.getPaint().setShader(new LinearGradient(multiPoiTitleGradientDmtTextView.getPaddingLeft(), 0.0f, multiPoiTitleGradientDmtTextView.getPaddingLeft() + multiPoiTitleGradientDmtTextView.getPaint().measureText(text), multiPoiTitleGradientDmtTextView.getTextSize(), colors, fArr, Shader.TileMode.CLAMP));
                multiPoiTitleGradientDmtTextView.invalidate();
            }
        }
    }
}
