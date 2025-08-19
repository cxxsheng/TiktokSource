package com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension;

import X.C015O;
import X.C015Q;
import X.C01B4;
import X.C08X5;
import X.C0YR2;
import X.C1025740cgr;
import X.C1025820cgz;
import X.C1027020civ;
import X.C1027030ciw;
import X.C1027160cj9;
import X.C1027190cjC;
import X.C1027220cjF;
import X.C1027230cjG;
import X.C1027320cjP;
import X.C1027390cjW;
import X.C1027780ck9;
import X.C1027860ckH;
import X.C1028830clq;
import X.C1028840clr;
import X.C1028940cm1;
import X.C1029190cmQ;
import X.C1030410coO;
import X.C144W;
import X.C1690690tzM;
import X.C16B6;
import X.C19818112Zc;
import X.C1994307ko;
import X.C21629419e5;
import X.C21629519e6;
import X.C23583095u;
import X.C2396821IlR;
import X.C3146013t;
import X.C562730LvQ;
import X.C589700Mxp;
import X.C776770USi;
import X.C930390aD4;
import X.InterfaceC1013660cNN;
import X.InterfaceC21598119Xs;
import X.InterfaceC2238708j8;
import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.host.api.fresco.EmptyFrescoCallBack;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECFrescoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.commerce.anchor.IShopAnchorService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.ECAnchorComponent;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaDoubleAnchorInfo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedGrassEventMachine;
import com.ss.android.ugc.aweme.commerce.sdk.preload.ShopAnchorPreload;
import com.ss.android.ugc.aweme.commerce.sdk.videodetail.p021enum.ViewFromEnum;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;
import com.ss.android.ugc.aweme.commerce.service.preload.IShopAnchorPreload;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.AnchorDisplayInfo;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KFunction;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ShopFeedsAnchor extends BaseFeedsAnchor implements InterfaceC1013660cNN {
    public final int A;
    public final OnShowHeightChangeListener B;
    public final int C;
    public String C1;
    public long C2;
    public List<SimplePromotion> D;
    public SimplePromotion E;
    public ShopAnchorInfoExtra F;
    public C1027160cj9 G;
    public boolean G2;
    public final int H;
    public final RemoteImageView H0;
    public boolean H1;
    public final List<KFunction<Boolean>> H2;
    public final ViewGroup I;

    /* renamed from: J, reason: collision with root package name */
    public final ViewGroup f9047J;
    public final ViewGroup K;
    public final DmtTextView L;
    public final RemoteImageView L0;
    public final Lazy L1;
    public final DuxTextView M;
    public final DmtTextView N;

    /* renamed from: O, reason: collision with root package name */
    public final DmtTextView f9048O;
    public final DmtTextView P;
    public final View P0;
    public boolean P1;
    public boolean P2;
    public final View Q;
    public final View R;
    public final View S;
    public final ImageView T;
    public final TransmitHandler T1;
    public final ShopFeedsAnchor$cardInfoCallback$1 T2;
    public final DuxTextView U;
    public final View V;
    public final View V0;
    public InterfaceC2238708j8<C21629419e5> V1;
    public final View W;

    /* renamed from: X, reason: collision with root package name */
    public final View f9049X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f9050Y;
    public final View Z;
    public final DmtTextView b1;
    public ShopFeedsAnchor$bind$3 b2;
    public final View g1;
    public boolean g2;
    public final RemoteImageView p1;
    public boolean p2;
    public boolean u1;
    public String u2;
    public long v1;
    public boolean v2;
    public final Activity x;
    public String x1;
    public boolean x2;
    public final String y;
    public int y1;
    public String y2;
    public final FeedParam z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILIIL() {
        LJJLI();
    }

    public final void LJJJJI(Aweme aweme) {
        long jMin;
        CharSequence text;
        List<String> listLJIIJ;
        List<String> listLJIIJ2;
        List<String> listLJIIJ3;
        List<String> listLJIIJ4;
        String str;
        View view;
        View view2;
        List<String> listLJIIJ5;
        List<String> listLJIIJ6;
        List<String> listLJIIJ7;
        String str2;
        View view3;
        List<String> listLJIIJ8;
        String strLIZ;
        List<String> listLJIIJ9;
        String str3;
        List<String> listLJIIJ10;
        List<String> listLJIIJ11;
        String str4;
        List<String> listLJIIJ12;
        Boolean boolLJIJ;
        SimplePromotion promotion;
        List<UrlModel> elasticImages;
        UrlModel urlModel;
        AnchorInfo anchorInfo;
        UrlModel icon;
        List<String> listLJIIJ13;
        List<String> listLJIIJ14;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AnchorInfo anchorInfo2;
        UrlModel icon2;
        FrameLayout.LayoutParams layoutParams;
        List<String> listLJIIJ15;
        List<String> listLJIIJ16;
        String str5;
        View view4;
        List<String> listLJIIJ17;
        SimplePromotion promotion2;
        List<UrlModel> elasticImages2;
        UrlModel urlModel2;
        FrameLayout.LayoutParams layoutParams2;
        String titleTag;
        List<String> listLJIIJ18;
        String strLIZJ;
        AnchorInfo anchorInfo3;
        SimplePromotion promotion3;
        List<UrlModel> elasticImages3;
        UrlModel urlModel3;
        FrameLayout.LayoutParams layoutParams3;
        String titleTag2;
        List<String> listLJIIJ19;
        String strLIZJ2;
        AnchorInfo anchorInfo4;
        String titleTag3;
        List<String> listLJIIJ20;
        LinearLayout.LayoutParams layoutParams4;
        String strLIZJ3;
        AnchorInfo anchorInfo5;
        SimplePromotion promotion4;
        List<UrlModel> elasticImages4;
        UrlModel urlModel4;
        C1027160cj9 c1027160cj9;
        List<C1027190cjC> listLJIJI;
        View view5;
        List<C1027190cjC> listLJIJI2;
        C1027190cjC c1027190cjC;
        Integer numLIZ;
        List<C1027190cjC> listLJIJI3;
        C1027190cjC c1027190cjC2;
        List<C1027190cjC> listLJIJI4;
        C1027190cjC c1027190cjC3;
        Integer numLIZ2;
        List<C1027190cjC> listLJIJI5;
        C1027190cjC c1027190cjC4;
        ViewGroup viewGroupLJIJI;
        FrameLayout.LayoutParams layoutParams5;
        AnchorDisplayInfo displayInfo;
        Long playMillis;
        Integer num;
        AnchorInfo anchorInfo6;
        LJJIJ();
        View view6 = this.S;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        if (TextUtils.isEmpty((aweme == null || (anchorInfo6 = aweme.getAnchorInfo()) == null) ? null : anchorInfo6.getTitle())) {
            DmtTextView dmtTextViewLJIILL = LJIILL();
            SimplePromotion simplePromotion = this.E;
            dmtTextViewLJIILL.setText(simplePromotion != null ? simplePromotion.getShortTitle() : null);
        }
        LJJI(LJIIZILJ());
        LJJIFFI(LJIIJ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) LJIIJ().getText());
        sb.append('|');
        sb.append((Object) LJIILL().getText());
        this.C1 = StringBuilderCache.release(sb);
        if (aweme == null || (num = aweme.duration) == null) {
            jMin = 0;
            if (aweme != null) {
            }
            this.v1 = jMin;
            this.I.getLayoutParams().width = -2;
            ViewExtensionsKt.LIZLLL(this.I, 0, 0, C1030410coO.LIZIZ(), 0);
            if (LJIILL().getVisibility() == 0 || (text = LJIILL().getText()) == null || text.length() == 0) {
                LJIJ().setVisibility(8);
            }
            View view7 = this.P0;
            if (view7 != null) {
                view7.setVisibility(8);
            }
            RemoteImageView remoteImageView = this.H0;
            ViewGroup.LayoutParams layoutParams6 = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
            if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams5 = (FrameLayout.LayoutParams) layoutParams6) != null) {
                layoutParams5.gravity = 80;
                layoutParams5.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                RemoteImageView remoteImageView2 = this.H0;
                if (remoteImageView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams5);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("style: ");
            sb2.append(LJJJIL());
            sb2.append(", title: ");
            sb2.append(aweme != null ? aweme.getDesc() : null);
            ALog.d("ShopFeedsAnchor", StringBuilderCache.release(sb2));
            View view8 = this.g1;
            if (view8 != null) {
                view8.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIJJ(), R.id.t5__res_0x7f0a8427).setBackgroundResource(R.drawable.__res_0x7f0812dc);
            String str6 = "";
            switch (LJJJIL()) {
                case 2:
                case 3:
                    View view9 = this.W;
                    if (view9 != null) {
                        view9.setVisibility(8);
                    }
                    View view10 = this.R;
                    if (view10 != null) {
                        view10.setVisibility(8);
                    }
                    DmtTextView dmtTextView = this.N;
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(8);
                    }
                    LJIJI().setVisibility(8);
                    View view11 = this.Q;
                    if (view11 != null) {
                        view11.setVisibility(0);
                    }
                    DmtTextView dmtTextView2 = this.L;
                    if (dmtTextView2 != null) {
                        ShopAnchorInfoExtra shopAnchorInfoExtra = this.F;
                        if (shopAnchorInfoExtra != null && (listLJIIJ = shopAnchorInfoExtra.LJIIJ()) != null) {
                            strLIZIZ = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ, 0);
                        }
                        dmtTextView2.setText(strLIZIZ);
                        break;
                    }
                    break;
                case 4:
                    View view12 = this.W;
                    if (view12 != null) {
                        view12.setVisibility(8);
                    }
                    View view13 = this.Q;
                    if (view13 != null) {
                        view13.setVisibility(8);
                    }
                    LJIJI().setVisibility(8);
                    ShopAnchorInfoExtra shopAnchorInfoExtra2 = this.F;
                    if (shopAnchorInfoExtra2 != null && (listLJIIJ4 = shopAnchorInfoExtra2.LJIIJ()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ4, 1)) != null && str.length() != 0 && (view = this.R) != null) {
                        view.setVisibility(0);
                    }
                    DmtTextView dmtTextView3 = this.N;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setVisibility(0);
                    }
                    DmtTextView dmtTextView4 = this.L;
                    if (dmtTextView4 != null) {
                        ShopAnchorInfoExtra shopAnchorInfoExtra3 = this.F;
                        dmtTextView4.setText((shopAnchorInfoExtra3 == null || (listLJIIJ3 = shopAnchorInfoExtra3.LJIIJ()) == null) ? null : (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ3, 0));
                    }
                    DmtTextView dmtTextView5 = this.N;
                    if (dmtTextView5 != null) {
                        ShopAnchorInfoExtra shopAnchorInfoExtra4 = this.F;
                        if (shopAnchorInfoExtra4 != null && (listLJIIJ2 = shopAnchorInfoExtra4.LJIIJ()) != null) {
                            strLIZIZ = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ2, 1);
                        }
                        dmtTextView5.setText(strLIZIZ);
                        break;
                    }
                    break;
                case 5:
                    this.u1 = true;
                    View view14 = this.W;
                    if (view14 != null) {
                        view14.setVisibility(4);
                    }
                    DmtTextView dmtTextView6 = this.L;
                    if (dmtTextView6 != null) {
                        ShopAnchorInfoExtra shopAnchorInfoExtra5 = this.F;
                        if (shopAnchorInfoExtra5 != null && (listLJIIJ5 = shopAnchorInfoExtra5.LJIIJ()) != null) {
                            strLIZIZ = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ5, 0);
                        }
                        dmtTextView6.setText(strLIZIZ);
                    }
                    Object parent = this.I.getParent();
                    if ((parent instanceof View) && (view2 = (View) parent) != null) {
                        view2.setAlpha(0.0f);
                    }
                    TimonTransmit.android_view_View_post(this.I, new Runnable() { // from class: X.0cls
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            List<String> listLJIIJ21;
                            View view15;
                            Object parent2 = this.a.I.getParent();
                            String str7 = null;
                            if ((parent2 instanceof View) && (view15 = (View) parent2) != null) {
                                view15.setAlpha(1.0f);
                            }
                            int width = this.a.I.getWidth();
                            ShopFeedsAnchor shopFeedsAnchor = this.a;
                            if (width < shopFeedsAnchor.H) {
                                View view16 = shopFeedsAnchor.W;
                                if (view16 != null) {
                                    view16.setVisibility(8);
                                }
                                View view17 = this.a.Q;
                                if (view17 != null) {
                                    view17.setVisibility(0);
                                }
                                this.a.j.setVisibility(8);
                                return;
                            }
                            shopFeedsAnchor.u1 = false;
                            View view18 = shopFeedsAnchor.W;
                            if (view18 != null) {
                                view18.setVisibility(8);
                            }
                            DmtTextView dmtTextView7 = this.a.L;
                            if (dmtTextView7 != null) {
                                dmtTextView7.setText((CharSequence) null);
                            }
                            this.a.j.setVisibility(8);
                            DmtTextView dmtTextView8 = this.a.f9048O;
                            if (dmtTextView8 != null) {
                                dmtTextView8.setVisibility(0);
                            }
                            ShopFeedsAnchor shopFeedsAnchor2 = this.a;
                            DmtTextView dmtTextView9 = shopFeedsAnchor2.f9048O;
                            if (dmtTextView9 != null) {
                                ShopAnchorInfoExtra shopAnchorInfoExtra6 = shopFeedsAnchor2.F;
                                if (shopAnchorInfoExtra6 != null && (listLJIIJ21 = shopAnchorInfoExtra6.LJIIJ()) != null) {
                                    str7 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ21, 0);
                                }
                                dmtTextView9.setText(str7);
                            }
                            View view19 = this.a.S;
                            if (view19 != null) {
                                view19.setVisibility(8);
                            }
                            DmtTextView dmtTextView10 = this.a.P;
                            if (dmtTextView10 == null) {
                                return;
                            }
                            dmtTextView10.setVisibility(8);
                        }
                    });
                    break;
                case 6:
                    View view15 = this.W;
                    if (view15 != null) {
                        view15.setVisibility(8);
                    }
                    C1027160cj9 c1027160cj92 = this.G;
                    String strLIZIZ = c1027160cj92 != null ? c1027160cj92.LIZIZ() : null;
                    if (C1027390cjW.LIZ(strLIZIZ)) {
                        View view16 = this.f9049X;
                        if (view16 != null) {
                            view16.setVisibility(0);
                        }
                        DuxTextView duxTextView = this.M;
                        if (duxTextView != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append((char) 183);
                            sb3.append(strLIZIZ);
                            duxTextView.setText(StringBuilderCache.release(sb3));
                        }
                        LJJIIZI();
                    } else {
                        View view17 = this.f9049X;
                        if (view17 != null) {
                            view17.setVisibility(8);
                        }
                    }
                    LJIJI().setVisibility(8);
                    DmtTextView dmtTextView7 = this.f9048O;
                    if (dmtTextView7 != null) {
                        dmtTextView7.setVisibility(0);
                    }
                    DmtTextView dmtTextView8 = this.f9048O;
                    if (dmtTextView8 != null) {
                        ShopAnchorInfoExtra shopAnchorInfoExtra6 = this.F;
                        dmtTextView8.setText((shopAnchorInfoExtra6 == null || (listLJIIJ8 = shopAnchorInfoExtra6.LJIIJ()) == null) ? null : (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ8, 0));
                    }
                    ShopAnchorInfoExtra shopAnchorInfoExtra7 = this.F;
                    if (shopAnchorInfoExtra7 != null && (listLJIIJ7 = shopAnchorInfoExtra7.LJIIJ()) != null && (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ7, 1)) != null && str2.length() != 0 && (view3 = this.S) != null) {
                        view3.setVisibility(0);
                    }
                    DmtTextView dmtTextView9 = this.P;
                    if (dmtTextView9 != null) {
                        dmtTextView9.setVisibility(0);
                    }
                    DmtTextView dmtTextView10 = this.P;
                    if (dmtTextView10 != null) {
                        ShopAnchorInfoExtra shopAnchorInfoExtra8 = this.F;
                        if (shopAnchorInfoExtra8 != null && (listLJIIJ6 = shopAnchorInfoExtra8.LJIIJ()) != null) {
                            strLIZIZ = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ6, 1);
                        }
                        dmtTextView10.setText(strLIZIZ);
                        break;
                    }
                    break;
                case 7:
                    LJIIZILJ().setVisibility(8);
                    View view18 = this.W;
                    if (view18 != null) {
                        view18.setVisibility(8);
                    }
                    ViewGroup.LayoutParams layoutParams7 = LJIJI().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
                    layoutParams8.leftMargin = 0;
                    LJJLIIIIJ(layoutParams8);
                    layoutParams8.height = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIJI(), layoutParams8);
                    LJIJI().setVisibility(8);
                    View view19 = this.Z;
                    if (view19 != null) {
                        view19.setVisibility(0);
                    }
                    RemoteImageView remoteImageView3 = this.H0;
                    if (remoteImageView3 != null && !LJJI(remoteImageView3) && aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (icon = anchorInfo.getIcon()) != null) {
                        FrescoHelper.LJIIJJI(icon, remoteImageView3);
                    }
                    C1027160cj9 c1027160cj93 = this.G;
                    if (c1027160cj93 != null && (boolLJIJ = c1027160cj93.LJIJ()) != null) {
                        if (boolLJIJ.booleanValue()) {
                            RemoteImageView remoteImageView4 = this.L0;
                            if (remoteImageView4 != null && aweme != null && (promotion = aweme.getPromotion()) != null && (elasticImages = promotion.getElasticImages()) != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.first((List) elasticImages)) != null) {
                                FrescoHelper.LJIIJJI(urlModel, remoteImageView4);
                            }
                        } else {
                            RemoteImageView remoteImageView5 = this.L0;
                            if (remoteImageView5 != null) {
                                remoteImageView5.setVisibility(8);
                            }
                        }
                    }
                    ShopAnchorInfoExtra shopAnchorInfoExtra9 = this.F;
                    if (shopAnchorInfoExtra9 != null && (listLJIIJ11 = shopAnchorInfoExtra9.LJIIJ()) != null && (str4 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ11, 0)) != null && str4.length() != 0) {
                        DmtTextView dmtTextView11 = this.f9048O;
                        if (dmtTextView11 != null) {
                            dmtTextView11.setVisibility(0);
                        }
                        DmtTextView dmtTextView12 = this.f9048O;
                        if (dmtTextView12 != null) {
                            ShopAnchorInfoExtra shopAnchorInfoExtra10 = this.F;
                            dmtTextView12.setText((shopAnchorInfoExtra10 == null || (listLJIIJ12 = shopAnchorInfoExtra10.LJIIJ()) == null) ? null : (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ12, 0));
                        }
                    } else {
                        DmtTextView dmtTextView13 = this.f9048O;
                        if (dmtTextView13 != null) {
                            dmtTextView13.setVisibility(8);
                        }
                    }
                    ShopAnchorInfoExtra shopAnchorInfoExtra11 = this.F;
                    if (shopAnchorInfoExtra11 != null && (listLJIIJ9 = shopAnchorInfoExtra11.LJIIJ()) != null && (str3 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ9, 1)) != null && str3.length() != 0) {
                        View view20 = this.S;
                        if (view20 != null) {
                            view20.setVisibility(0);
                        }
                        DmtTextView dmtTextView14 = this.P;
                        if (dmtTextView14 != null) {
                            dmtTextView14.setVisibility(0);
                        }
                        DmtTextView dmtTextView15 = this.P;
                        if (dmtTextView15 != null) {
                            ShopAnchorInfoExtra shopAnchorInfoExtra12 = this.F;
                            dmtTextView15.setText((shopAnchorInfoExtra12 == null || (listLJIIJ10 = shopAnchorInfoExtra12.LJIIJ()) == null) ? null : (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ10, 1));
                        }
                    } else {
                        View view21 = this.S;
                        if (view21 != null) {
                            view21.setVisibility(8);
                        }
                        DmtTextView dmtTextView16 = this.P;
                        if (dmtTextView16 != null) {
                            dmtTextView16.setVisibility(8);
                        }
                    }
                    C1027160cj9 c1027160cj94 = this.G;
                    if (C1027390cjW.LIZ(c1027160cj94 != null ? c1027160cj94.LIZ() : null)) {
                        View view22 = this.P0;
                        if (view22 != null) {
                            view22.setVisibility(0);
                        }
                        DmtTextView dmtTextView17 = this.b1;
                        if (dmtTextView17 != null) {
                            C1027160cj9 c1027160cj95 = this.G;
                            if (c1027160cj95 != null && (strLIZ = c1027160cj95.LIZ()) != null) {
                                str6 = strLIZ;
                            }
                            dmtTextView17.setText(str6);
                            break;
                        }
                    } else {
                        View view23 = this.P0;
                        if (view23 != null) {
                            view23.setVisibility(8);
                            break;
                        }
                    }
                    break;
                case 8:
                    C589700Mxp.LJFF(LJIIZILJ());
                    View view24 = this.W;
                    if (view24 != null) {
                        C589700Mxp.LJFF(view24);
                    }
                    View view25 = this.Z;
                    if (view25 != null) {
                        C589700Mxp.LJIILJJIL(view25);
                    }
                    RemoteImageView remoteImageView6 = this.H0;
                    if (remoteImageView6 != null && aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null && (icon2 = anchorInfo2.getIcon()) != null) {
                        FrescoHelper.LJIIJJI(icon2, remoteImageView6);
                    }
                    C589700Mxp.LJFF(LJIJI());
                    ViewGroup.LayoutParams layoutParams9 = LJIJI().getLayoutParams();
                    if ((layoutParams9 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams9) != null) {
                        marginLayoutParams.leftMargin = 0;
                        LJJLIIIIJ(marginLayoutParams);
                    }
                    ShopAnchorInfoExtra shopAnchorInfoExtra13 = this.F;
                    String str7 = (shopAnchorInfoExtra13 == null || (listLJIIJ14 = shopAnchorInfoExtra13.LJIIJ()) == null) ? null : (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ14, 0);
                    ShopAnchorInfoExtra shopAnchorInfoExtra14 = this.F;
                    if (shopAnchorInfoExtra14 != null && (listLJIIJ13 = shopAnchorInfoExtra14.LJIIJ()) != null) {
                        strLIZIZ = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ13, 1);
                    }
                    if (str7 != null && C1027390cjW.LIZ(str7)) {
                        DmtTextView dmtTextView18 = this.f9048O;
                        if (dmtTextView18 != null) {
                            C589700Mxp.LJIILJJIL(dmtTextView18);
                        }
                        DmtTextView dmtTextView19 = this.f9048O;
                        if (dmtTextView19 != null) {
                            dmtTextView19.setText(str7);
                        }
                    } else {
                        DmtTextView dmtTextView20 = this.f9048O;
                        if (dmtTextView20 != null) {
                            C589700Mxp.LJFF(dmtTextView20);
                        }
                    }
                    if (strLIZIZ != null && C1027390cjW.LIZ(strLIZIZ)) {
                        View view26 = this.S;
                        if (view26 != null) {
                            C589700Mxp.LJIILJJIL(view26);
                        }
                        DmtTextView dmtTextView21 = this.P;
                        if (dmtTextView21 != null) {
                            C589700Mxp.LJIILJJIL(dmtTextView21);
                        }
                        DmtTextView dmtTextView22 = this.P;
                        if (dmtTextView22 != null) {
                            dmtTextView22.setText(strLIZIZ);
                            break;
                        }
                    } else {
                        View view27 = this.S;
                        if (view27 != null) {
                            C589700Mxp.LJFF(view27);
                        }
                        DmtTextView dmtTextView23 = this.P;
                        if (dmtTextView23 != null) {
                            C589700Mxp.LJFF(dmtTextView23);
                            break;
                        }
                    }
                    break;
                case 9:
                case 10:
                    ViewGroup.LayoutParams layoutParams10 = LJIIZILJ().getLayoutParams();
                    if (layoutParams10 instanceof FrameLayout.LayoutParams) {
                        layoutParams = (FrameLayout.LayoutParams) layoutParams10;
                        if (layoutParams != null) {
                            layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    } else {
                        layoutParams = null;
                    }
                    LJIIZILJ().setAlpha(1.0f);
                    LJIIZILJ().setVisibility(0);
                    if (layoutParams != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIIZILJ(), layoutParams);
                    }
                    RemoteImageView remoteImageView7 = this.p1;
                    if (remoteImageView7 != null) {
                        if (aweme != null && (promotion2 = aweme.getPromotion()) != null && (elasticImages2 = promotion2.getElasticImages()) != null && (urlModel2 = (UrlModel) CollectionsKt___CollectionsKt.first((List) elasticImages2)) != null) {
                            FrescoHelper.LJIIJJI(urlModel2, remoteImageView7);
                        }
                        remoteImageView7.setVisibility(8);
                    }
                    LJIJ().setVisibility(0);
                    ImageView imageView = this.T;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    DuxTextView duxTextView2 = this.U;
                    if (duxTextView2 != null) {
                        duxTextView2.setVisibility(8);
                    }
                    LJIJI().setVisibility(8);
                    DmtTextView dmtTextView24 = this.f9048O;
                    if (dmtTextView24 != null) {
                        dmtTextView24.setVisibility(0);
                    }
                    DmtTextView dmtTextView25 = this.f9048O;
                    if (dmtTextView25 != null) {
                        ShopAnchorInfoExtra shopAnchorInfoExtra15 = this.F;
                        dmtTextView25.setText((shopAnchorInfoExtra15 == null || (listLJIIJ17 = shopAnchorInfoExtra15.LJIIJ()) == null) ? null : (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ17, 0));
                    }
                    ShopAnchorInfoExtra shopAnchorInfoExtra16 = this.F;
                    if (shopAnchorInfoExtra16 != null && (listLJIIJ16 = shopAnchorInfoExtra16.LJIIJ()) != null && (str5 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ16, 1)) != null && str5.length() != 0 && (view4 = this.S) != null) {
                        view4.setVisibility(0);
                    }
                    DmtTextView dmtTextView26 = this.P;
                    if (dmtTextView26 != null) {
                        dmtTextView26.setVisibility(0);
                    }
                    DmtTextView dmtTextView27 = this.P;
                    if (dmtTextView27 != null) {
                        ShopAnchorInfoExtra shopAnchorInfoExtra17 = this.F;
                        if (shopAnchorInfoExtra17 != null && (listLJIIJ15 = shopAnchorInfoExtra17.LJIIJ()) != null) {
                            strLIZIZ = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ15, 1);
                        }
                        dmtTextView27.setText(strLIZIZ);
                        break;
                    }
                    break;
                case 11:
                    ViewGroup.LayoutParams layoutParams11 = LJIIZILJ().getLayoutParams();
                    if (layoutParams11 instanceof FrameLayout.LayoutParams) {
                        layoutParams2 = (FrameLayout.LayoutParams) layoutParams11;
                        if (layoutParams2 != null) {
                            layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    } else {
                        layoutParams2 = null;
                    }
                    LJIIZILJ().setAlpha(1.0f);
                    LJIIZILJ().setVisibility(0);
                    if (layoutParams2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIIZILJ(), layoutParams2);
                    }
                    RemoteImageView remoteImageView8 = this.p1;
                    if (remoteImageView8 != null) {
                        if (aweme != null && (promotion3 = aweme.getPromotion()) != null && (elasticImages3 = promotion3.getElasticImages()) != null && (urlModel3 = (UrlModel) CollectionsKt___CollectionsKt.first((List) elasticImages3)) != null) {
                            FrescoHelper.LJIIJJI(urlModel3, remoteImageView8);
                        }
                        remoteImageView8.setVisibility(8);
                    }
                    DmtTextView dmtTextViewLJIIJ = LJIIJ();
                    if (aweme == null || (anchorInfo3 = aweme.getAnchorInfo()) == null || (titleTag = anchorInfo3.getTitleTag()) == null) {
                        titleTag = "";
                    }
                    dmtTextViewLJIIJ.setText(titleTag);
                    LJIJ().setVisibility(8);
                    ImageView imageView2 = this.T;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    DmtTextView dmtTextViewLJIILL2 = LJIILL();
                    ShopAnchorInfoExtra shopAnchorInfoExtra18 = this.F;
                    if (shopAnchorInfoExtra18 != null && (strLIZJ = shopAnchorInfoExtra18.LIZJ()) != null) {
                        str6 = strLIZJ;
                    }
                    dmtTextViewLJIILL2.setText(str6);
                    DuxTextView duxTextView3 = this.U;
                    if (duxTextView3 != null) {
                        C1027160cj9 c1027160cj96 = this.G;
                        String strLJ = c1027160cj96 != null ? c1027160cj96.LJ() : null;
                        if (C1027390cjW.LIZ(strLJ)) {
                            duxTextView3.setVisibility(0);
                            DuxTextView duxTextView4 = this.U;
                            if (duxTextView4 != null) {
                                duxTextView4.setText(strLJ);
                            }
                        } else {
                            duxTextView3.setVisibility(8);
                        }
                    }
                    LJIJI().setVisibility(8);
                    DmtTextView dmtTextView28 = this.f9048O;
                    if (dmtTextView28 != null) {
                        dmtTextView28.setVisibility(0);
                    }
                    DmtTextView dmtTextView29 = this.f9048O;
                    if (dmtTextView29 != null) {
                        ShopAnchorInfoExtra shopAnchorInfoExtra19 = this.F;
                        if (shopAnchorInfoExtra19 != null && (listLJIIJ18 = shopAnchorInfoExtra19.LJIIJ()) != null) {
                            strLIZIZ = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ18, 0);
                        }
                        dmtTextView29.setText(strLIZIZ);
                        break;
                    }
                    break;
                case 12:
                    ViewGroup.LayoutParams layoutParams12 = LJIIZILJ().getLayoutParams();
                    if (layoutParams12 instanceof FrameLayout.LayoutParams) {
                        layoutParams3 = (FrameLayout.LayoutParams) layoutParams12;
                        if (layoutParams3 != null) {
                            layoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    } else {
                        layoutParams3 = null;
                    }
                    LJIIZILJ().setAlpha(1.0f);
                    LJIIZILJ().setVisibility(0);
                    if (layoutParams3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJIIZILJ(), layoutParams3);
                    }
                    RemoteImageView remoteImageView9 = this.p1;
                    if (remoteImageView9 != null) {
                        remoteImageView9.setVisibility(8);
                    }
                    DmtTextView dmtTextViewLJIIJ2 = LJIIJ();
                    if (aweme == null || (anchorInfo4 = aweme.getAnchorInfo()) == null || (titleTag2 = anchorInfo4.getTitleTag()) == null) {
                        titleTag2 = "";
                    }
                    dmtTextViewLJIIJ2.setText(titleTag2);
                    LJIJ().setVisibility(8);
                    ImageView imageView3 = this.T;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    DmtTextView dmtTextViewLJIILL3 = LJIILL();
                    ShopAnchorInfoExtra shopAnchorInfoExtra20 = this.F;
                    if (shopAnchorInfoExtra20 != null && (strLIZJ2 = shopAnchorInfoExtra20.LIZJ()) != null) {
                        str6 = strLIZJ2;
                    }
                    dmtTextViewLJIILL3.setText(str6);
                    DuxTextView duxTextView5 = this.U;
                    if (duxTextView5 != null) {
                        C1027160cj9 c1027160cj97 = this.G;
                        String strLJ2 = c1027160cj97 != null ? c1027160cj97.LJ() : null;
                        if (C1027390cjW.LIZ(strLJ2)) {
                            duxTextView5.setVisibility(0);
                            DuxTextView duxTextView6 = this.U;
                            if (duxTextView6 != null) {
                                duxTextView6.setText(strLJ2);
                            }
                        } else {
                            duxTextView5.setVisibility(8);
                        }
                    }
                    LJIJI().setVisibility(8);
                    DmtTextView dmtTextView30 = this.f9048O;
                    if (dmtTextView30 != null) {
                        dmtTextView30.setVisibility(0);
                    }
                    DmtTextView dmtTextView31 = this.f9048O;
                    if (dmtTextView31 != null) {
                        ShopAnchorInfoExtra shopAnchorInfoExtra21 = this.F;
                        if (shopAnchorInfoExtra21 != null && (listLJIIJ19 = shopAnchorInfoExtra21.LJIIJ()) != null) {
                            strLIZIZ = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ19, 0);
                        }
                        dmtTextView31.setText(strLIZIZ);
                        break;
                    }
                    break;
                case 13:
                    LJIIZILJ().setVisibility(8);
                    RemoteImageView remoteImageView10 = this.p1;
                    if (remoteImageView10 != null) {
                        if (aweme != null && (promotion4 = aweme.getPromotion()) != null && (elasticImages4 = promotion4.getElasticImages()) != null && (urlModel4 = (UrlModel) CollectionsKt___CollectionsKt.first((List) elasticImages4)) != null) {
                            FrescoHelper.LJIIJJI(urlModel4, remoteImageView10);
                        }
                        remoteImageView10.setVisibility(0);
                    }
                    DmtTextView dmtTextViewLJIIJ3 = LJIIJ();
                    if (aweme == null || (anchorInfo5 = aweme.getAnchorInfo()) == null || (titleTag3 = anchorInfo5.getTitleTag()) == null) {
                        titleTag3 = "";
                    }
                    dmtTextViewLJIIJ3.setText(titleTag3);
                    LJIJ().setVisibility(8);
                    ImageView imageView4 = this.T;
                    if (imageView4 != null) {
                        imageView4.setVisibility(0);
                    }
                    DmtTextView dmtTextViewLJIILL4 = LJIILL();
                    ShopAnchorInfoExtra shopAnchorInfoExtra22 = this.F;
                    if (shopAnchorInfoExtra22 != null && (strLIZJ3 = shopAnchorInfoExtra22.LIZJ()) != null) {
                        str6 = strLIZJ3;
                    }
                    dmtTextViewLJIILL4.setText(str6);
                    DuxTextView duxTextView7 = this.U;
                    if (duxTextView7 != null) {
                        C1027160cj9 c1027160cj98 = this.G;
                        String strLJ3 = c1027160cj98 != null ? c1027160cj98.LJ() : null;
                        if (C1027390cjW.LIZ(strLJ3)) {
                            duxTextView7.setVisibility(0);
                            DuxTextView duxTextView8 = this.U;
                            if (duxTextView8 != null) {
                                duxTextView8.setText(strLJ3);
                            }
                        } else {
                            duxTextView7.setVisibility(8);
                        }
                    }
                    ViewGroup viewGroupLJIJI2 = LJIJI();
                    if (viewGroupLJIJI2.getVisibility() != 0) {
                        viewGroupLJIJI2.setVisibility(0);
                    }
                    viewGroupLJIJI2.getLayoutParams().height = (int) UIUtils.sp2px(LJIJJ().getContext(), 17.0f);
                    viewGroupLJIJI2.setAlpha(1.0f);
                    ViewGroup.LayoutParams layoutParams13 = viewGroupLJIJI2.getLayoutParams();
                    if ((layoutParams13 instanceof LinearLayout.LayoutParams) && (layoutParams4 = (LinearLayout.LayoutParams) layoutParams13) != null) {
                        layoutParams4.setMargins(0, layoutParams4.topMargin, layoutParams4.rightMargin, layoutParams4.bottomMargin);
                    }
                    viewGroupLJIJI2.requestLayout();
                    DmtTextView dmtTextView32 = this.f9048O;
                    if (dmtTextView32 != null) {
                        dmtTextView32.setVisibility(0);
                    }
                    DmtTextView dmtTextView33 = this.f9048O;
                    if (dmtTextView33 != null) {
                        ShopAnchorInfoExtra shopAnchorInfoExtra23 = this.F;
                        if (shopAnchorInfoExtra23 != null && (listLJIIJ20 = shopAnchorInfoExtra23.LJIIJ()) != null) {
                            strLIZIZ = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ20, 0);
                        }
                        dmtTextView33.setText(strLIZIZ);
                        break;
                    }
                    break;
                case 14:
                    View view28 = this.W;
                    if (view28 != null) {
                        view28.setVisibility(8);
                    }
                    C1027160cj9 c1027160cj99 = this.G;
                    strLIZIZ = c1027160cj99 != null ? c1027160cj99.LIZIZ() : null;
                    if (C1027390cjW.LIZ(strLIZIZ)) {
                        View view29 = this.f9049X;
                        if (view29 != null) {
                            view29.setVisibility(0);
                        }
                        DuxTextView duxTextView9 = this.M;
                        if (duxTextView9 != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append((char) 183);
                            sb4.append(strLIZIZ);
                            duxTextView9.setText(StringBuilderCache.release(sb4));
                        }
                        LJJIIZI();
                    } else {
                        View view30 = this.f9049X;
                        if (view30 != null) {
                            view30.setVisibility(8);
                        }
                    }
                    LJIJI().setVisibility(8);
                    int iDip2Px = (int) UIUtils.dip2Px(LJIJJ().getContext(), 3.0f);
                    int iDip2Px2 = (int) UIUtils.dip2Px(LJIJJ().getContext(), 1.0f);
                    C1027160cj9 c1027160cj910 = this.G;
                    if (c1027160cj910 != null && (listLJIJI5 = c1027160cj910.LJIJI()) != null && (c1027190cjC4 = (C1027190cjC) CollectionsKt___CollectionsKt.getOrNull(listLJIJI5, 0)) != null) {
                        DmtTextView dmtTextView34 = this.f9048O;
                        if (dmtTextView34 != null) {
                            dmtTextView34.setVisibility(0);
                        }
                        DmtTextView dmtTextView35 = this.f9048O;
                        if (dmtTextView35 != null) {
                            dmtTextView35.setText(c1027190cjC4.LIZLLL());
                        }
                        Integer numLIZ3 = c1027190cjC4.LIZ();
                        if (numLIZ3 != null && numLIZ3.intValue() == 1) {
                            if (C08X5.LIZIZ()) {
                                DmtTextView dmtTextView36 = this.f9048O;
                                if (dmtTextView36 != null) {
                                    dmtTextView36.setTextSize(1, 10.0f);
                                }
                                DmtTextView dmtTextView37 = this.f9048O;
                                if (dmtTextView37 != null) {
                                    dmtTextView37.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                }
                            }
                            DmtTextView dmtTextView38 = this.f9048O;
                            if (dmtTextView38 != null) {
                                dmtTextView38.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.I.getResources(), R.color.__res_0x7f060891));
                            }
                            DmtTextView dmtTextView39 = this.f9048O;
                            if (dmtTextView39 != null) {
                                dmtTextView39.setBackgroundResource(R.drawable.__res_0x7f081155);
                            }
                            DmtTextView dmtTextView40 = this.f9048O;
                            if (dmtTextView40 != null) {
                                dmtTextView40.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
                            }
                            DmtTextView dmtTextView41 = this.f9048O;
                            if (dmtTextView41 != null) {
                                dmtTextView41.requestLayout();
                            }
                        }
                    }
                    C1027160cj9 c1027160cj911 = this.G;
                    if ((c1027160cj911 != null && (listLJIJI4 = c1027160cj911.LJIJI()) != null && (c1027190cjC3 = (C1027190cjC) CollectionsKt___CollectionsKt.getOrNull(listLJIJI4, 0)) != null && (numLIZ2 = c1027190cjC3.LIZ()) != null && numLIZ2.intValue() == 1) || ((c1027160cj9 = this.G) != null && (listLJIJI2 = c1027160cj9.LJIJI()) != null && (c1027190cjC = (C1027190cjC) CollectionsKt___CollectionsKt.getOrNull(listLJIJI2, 1)) != null && (numLIZ = c1027190cjC.LIZ()) != null && numLIZ.intValue() == 1)) {
                        View view31 = this.S;
                        if (view31 != null) {
                            view31.setVisibility(8);
                        }
                        DmtTextView dmtTextView42 = this.f9048O;
                        if (dmtTextView42 != null) {
                            IMExtKt.LJIILJJIL(dmtTextView42, iDip2Px);
                        }
                    } else {
                        C1027160cj9 c1027160cj912 = this.G;
                        if (c1027160cj912 != null && (listLJIJI = c1027160cj912.LJIJI()) != null && CollectionsKt___CollectionsKt.getOrNull(listLJIJI, 1) != null && (view5 = this.S) != null) {
                            view5.setVisibility(0);
                        }
                    }
                    C1027160cj9 c1027160cj913 = this.G;
                    if (c1027160cj913 != null && (listLJIJI3 = c1027160cj913.LJIJI()) != null && (c1027190cjC2 = (C1027190cjC) CollectionsKt___CollectionsKt.getOrNull(listLJIJI3, 1)) != null) {
                        DmtTextView dmtTextView43 = this.P;
                        if (dmtTextView43 != null) {
                            dmtTextView43.setVisibility(0);
                        }
                        DmtTextView dmtTextView44 = this.P;
                        if (dmtTextView44 != null) {
                            dmtTextView44.setText(c1027190cjC2.LIZLLL());
                        }
                        Integer numLIZ4 = c1027190cjC2.LIZ();
                        if (numLIZ4 != null && numLIZ4.intValue() == 1) {
                            if (C08X5.LIZIZ()) {
                                DmtTextView dmtTextView45 = this.P;
                                if (dmtTextView45 != null) {
                                    dmtTextView45.setTextSize(1, 10.0f);
                                }
                                DmtTextView dmtTextView46 = this.P;
                                if (dmtTextView46 != null) {
                                    dmtTextView46.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                }
                            }
                            DmtTextView dmtTextView47 = this.P;
                            if (dmtTextView47 != null) {
                                dmtTextView47.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.I.getResources(), R.color.__res_0x7f060891));
                            }
                            DmtTextView dmtTextView48 = this.P;
                            if (dmtTextView48 != null) {
                                dmtTextView48.setBackgroundResource(R.drawable.__res_0x7f081155);
                            }
                            DmtTextView dmtTextView49 = this.P;
                            if (dmtTextView49 != null) {
                                dmtTextView49.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
                            }
                            DmtTextView dmtTextView50 = this.P;
                            if (dmtTextView50 != null) {
                                dmtTextView50.requestLayout();
                                break;
                            }
                        }
                    }
                    break;
            }
            if (LJIJJLI() == QUIModuleBusinessScene.FEED_LAYER_MASK && LJIJJLI() == QUIModuleBusinessScene.FEED_PLAYER_CTRL && (viewGroupLJIJI = LJIJI()) != null) {
                viewGroupLJIJI.setVisibility(8);
            }
            LJJJLL();
            if (LJJIIJ()) {
                return;
            }
            LJJIII();
            return;
        }
        jMin = num.intValue();
        AnchorInfo anchorInfo7 = aweme.getAnchorInfo();
        if (anchorInfo7 != null && (displayInfo = anchorInfo7.getDisplayInfo()) != null && (playMillis = displayInfo.getPlayMillis()) != null) {
            jMin = Math.min(jMin, playMillis.longValue());
        }
        this.v1 = jMin;
        this.I.getLayoutParams().width = -2;
        ViewExtensionsKt.LIZLLL(this.I, 0, 0, C1030410coO.LIZIZ(), 0);
        if (LJIILL().getVisibility() == 0) {
        }
        LJIJ().setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x07fb  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0848  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x023b  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2171
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor.LJJ():void");
    }

    static {
        new Object() { // from class: X.0O3p
        };
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJII() {
        super.LJII();
        this.G2 = true;
    }

    @Override // X.InterfaceC1013660cNN
    public final void LIZJ() {
        this.T1.post(new Runnable() { // from class: X.0clu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.LJJJJL();
                C1027220cjF.LIZIZ().verifyABtestAnchor();
                if (C1028830clq.LJ(this.a.f8671m)) {
                    this.a.LJJJLZIJ(null, null, false);
                }
            }
        });
    }

    public final LiteShoppingCartAnchorHelper LJJJ() {
        return (LiteShoppingCartAnchorHelper) this.L1.getValue();
    }

    public final int LJJJIL() {
        ShopAnchorInfoExtra shopAnchorInfoExtra = this.F;
        if (shopAnchorInfoExtra != null) {
            return shopAnchorInfoExtra.LJIIJJI();
        }
        return 0;
    }

    @Override // X.InterfaceC1013660cNN
    public final String getAwemeId() {
        Aweme aweme = this.l;
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    public final String LJJIL() {
        if (LJJJIL() == 7) {
            C1027160cj9 c1027160cj9 = this.G;
            if (c1027160cj9 != null && Intrinsics.areEqual(c1027160cj9.LJIJ(), Boolean.TRUE)) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return null;
    }

    public final String LJJIZ() {
        String strLIZ = null;
        if (LJJJIL() != 7) {
            return null;
        }
        C1027160cj9 c1027160cj9 = this.G;
        if (c1027160cj9 != null) {
            strLIZ = c1027160cj9.LIZ();
        }
        if (C1027390cjW.LIZ(strLIZ)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final boolean LJJJJIZL() {
        if (!C21629519e6.LJJIJ(this.l) && !C21629519e6.LJJJIL(this.l)) {
            return false;
        }
        return true;
    }

    public final String LJJIJIL() {
        AnchorInfo anchorInfo;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            Integer type = anchorInfo.getType();
            int type2 = AnchorBusinessType.ORDER_SHOW_ANCHOR.getTYPE();
            if (type != null && type.intValue() == type2) {
                return "c70244.d224027";
            }
            return "c70244.d19180";
        }
        return "c70244.d19180";
    }

    public final String LJJJI() {
        AnchorInfo anchorInfo;
        String logExtra;
        JSONObject jSONObjectLJ;
        String strOptString;
        if (LJJJIL() == 7) {
            Aweme aweme = this.l;
            if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (logExtra = anchorInfo.getLogExtra()) == null || (jSONObjectLJ = C1027390cjW.LJ(logExtra)) == null || (strOptString = jSONObjectLJ.optString("product_title_type", "")) == null) {
                return "";
            }
            return strOptString;
        }
        return null;
    }

    public final void LJJLI() {
        List<String> listLJIIJ;
        IShoppingAnchorService iShoppingAnchorServiceLIZIZ = LJJJ().LIZIZ();
        if (iShoppingAnchorServiceLIZIZ != null) {
            iShoppingAnchorServiceLIZIZ.LIZIZ();
        }
        IShoppingAnchorService iShoppingAnchorServiceLIZIZ2 = LJJJ().LIZIZ();
        if (iShoppingAnchorServiceLIZIZ2 != null) {
            iShoppingAnchorServiceLIZIZ2.LIZJ();
        }
        ShopAnchorInfoExtra shopAnchorInfoExtra = this.F;
        if (shopAnchorInfoExtra != null && (listLJIIJ = shopAnchorInfoExtra.LJIIJ()) != null && !listLJIIJ.isEmpty() && !this.p2) {
            this.p2 = true;
            LJJIIZ();
            LJJJJJ(this.l, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onDestroyView() {
        String aid;
        C1027160cj9 c1027160cj9;
        super.onDestroyView();
        if (C1027020civ.LIZ() && (c1027160cj9 = this.G) != null && Intrinsics.areEqual(c1027160cj9.LJIIZILJ(), Boolean.TRUE)) {
            this.g2 = false;
        }
        LiteShoppingCartAnchorHelper liteShoppingCartAnchorHelperLJJJ = LJJJ();
        Aweme aweme = this.l;
        ShopFeedsAnchor$cardInfoCallback$1 callback = this.T2;
        liteShoppingCartAnchorHelperLJJJ.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        IShoppingAnchorService iShoppingAnchorServiceLIZIZ = liteShoppingCartAnchorHelperLJJJ.LIZIZ();
        if (iShoppingAnchorServiceLIZIZ != null) {
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            iShoppingAnchorServiceLIZIZ.LJIIJ(aid, callback);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        String aid;
        super.LJ();
        this.H1 = false;
        LiteShoppingCartAnchorHelper liteShoppingCartAnchorHelperLJJJ = LJJJ();
        Aweme aweme = this.l;
        ShopFeedsAnchor$cardInfoCallback$1 callback = this.T2;
        liteShoppingCartAnchorHelperLJJJ.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        IShoppingAnchorService iShoppingAnchorServiceLIZIZ = liteShoppingCartAnchorHelperLJJJ.LIZIZ();
        if (iShoppingAnchorServiceLIZIZ != null) {
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            iShoppingAnchorServiceLIZIZ.LJIIJ(aid, callback);
        }
        InterfaceC21598119Xs interfaceC21598119Xs = LJJJ().LIZIZ;
        if (interfaceC21598119Xs != null) {
            interfaceC21598119Xs.LJ();
        }
        LJJJJZ();
        View view = this.f9049X;
        if (view != null) {
            view.setVisibility(8);
        }
        this.x1 = "";
        ShopFeedsAnchor$bind$3 shopFeedsAnchor$bind$3 = this.b2;
        if (shopFeedsAnchor$bind$3 != null) {
            shopFeedsAnchor$bind$3.invoke();
        }
        this.a.setAlpha(1.0f);
        LJJJJZI(this, this.V);
        LJJJJZI(this, this.K);
        this.p2 = false;
        this.G2 = false;
        this.C2 = 0L;
        QmiHandler.removeMessages2(this.T1, 1);
        QmiHandler.removeMessages2(this.T1, 2);
        if (Intrinsics.areEqual(this.y, "homepage_hot")) {
            ECAnchorComponent.j = null;
        }
    }

    public final void LJJIIZI() {
        C1027160cj9 c1027160cj9;
        C776770USi c776770USiLIZJ;
        C776770USi c776770USiLIZJ2;
        C1027160cj9 c1027160cj92 = this.G;
        if (((c1027160cj92 != null && (c776770USiLIZJ2 = c1027160cj92.LIZJ()) != null && c776770USiLIZJ2.LIZJ() == 1) || ((c1027160cj9 = this.G) != null && (c776770USiLIZJ = c1027160cj9.LIZJ()) != null && c776770USiLIZJ.LIZ() == 1)) && !LJJIIJ()) {
            Iterator<KFunction<Boolean>> it = this.H2.iterator();
            while (it.hasNext() && !((Boolean) ((Function0) it.next()).invoke()).booleanValue()) {
            }
        }
    }

    public final void LJJIJIIJI() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LinearLayout linearLayout;
        if (C08X5.LIZIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.v_7_res_0x7f0a91aa);
            ViewGroup.LayoutParams layoutParams = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                ViewGroup viewGroup = this.b;
                if ((viewGroup instanceof LinearLayout) && (linearLayout = (LinearLayout) viewGroup) != null) {
                    linearLayout.setGravity(48);
                }
                float f = 6;
                IMExtKt.LJIILL(this.c, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[PHI: r2
      0x003a: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v2 java.lang.String) binds: [B:17:0x0038, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040 A[PHI: r2
      0x0040: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String), (r2v6 java.lang.String) binds: [B:11:0x0028, B:17:0x0038, B:19:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJJIJLIJ() {
        /*
            r6 = this;
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.LiteShoppingCartAnchorHelper r2 = r6.LJJJ()
            java.lang.String r1 = r6.y
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.l
            X.0clr r5 = r2.LIZ(r0, r1)
            if (r5 == 0) goto L66
            X.0cnt r0 = r5.LIZJ()
            if (r0 == 0) goto L66
            java.lang.String r0 = r0.LIZIZ()
        L1d:
            boolean r0 = X.C1027390cjW.LIZ(r0)
            java.lang.String r3 = ""
            if (r0 == 0) goto L64
            java.lang.String r2 = "balance_coupon"
        L27:
            r1 = 1
            if (r5 == 0) goto L40
            boolean r0 = r5.LJII()
            if (r0 == r1) goto L36
            boolean r0 = r5.LJI()
            if (r0 != r1) goto L3a
        L36:
            java.lang.String r2 = "allowance"
            if (r5 == 0) goto L40
        L3a:
            java.lang.String r1 = r5.LIZIZ()
            if (r1 != 0) goto L41
        L40:
            r1 = r3
        L41:
            java.lang.String r0 = "user_type"
            r4.put(r0, r1)
            boolean r0 = r6.v2
            if (r0 == 0) goto L63
            java.lang.String r0 = "coupon_name"
            r4.put(r0, r2)
            if (r5 == 0) goto L5e
            X.0cnt r0 = r5.LIZJ()
            if (r0 == 0) goto L5e
            java.lang.String r0 = r0.LIZ()
            if (r0 == 0) goto L5e
            r3 = r0
        L5e:
            java.lang.String r0 = "button_name"
            r4.put(r0, r3)
        L63:
            return r4
        L64:
            r2 = r3
            goto L27
        L66:
            r0 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor.LJJIJLIJ():java.util.Map");
    }

    public final void LJJIII() {
        if (SettingsManager.getInstance().getIntValue("anchor_auto_invisible_suffix", 1) == 1 && this.c.getVisibility() == 0 && this.d.getVisibility() == 0) {
            int width = this.c.getWidth() + IMExtKt.getLeftMargin(this.c) + IMExtKt.getRightMargin(this.d);
            Paint paint = new Paint();
            paint.setTextSize(this.d.getTextSize());
            float fMeasureText = paint.measureText(this.C1);
            DuxTextView duxTextView = this.M;
            if (duxTextView != null) {
                paint.setTextSize(duxTextView.getTextSize());
                if (this.H > width + fMeasureText + paint.measureText(duxTextView.getText().toString()) + IMExtKt.getLeftMargin(this.f9049X) + IMExtKt.getRightMargin(this.f9049X)) {
                    duxTextView.setVisibility(0);
                } else {
                    duxTextView.setVisibility(8);
                }
            }
        }
    }

    public final boolean LJJIIJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.v_7_res_0x7f0a91aa);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return true;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.invalidate();
        DuxTextView duxTextView = this.M;
        if (duxTextView != null) {
            duxTextView.invalidate();
        }
        View view = this.f9049X;
        if (view != null) {
            view.invalidate();
        }
        View view2 = (View) this.f9050Y.getValue();
        if (view2 != null) {
            view2.invalidate();
        }
        if (RangesKt___RangesKt.coerceAtLeast(LJJJJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.m9u)), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) + LJJJJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.pzr)) + LJJJJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.f_9_res_0x7f0a2ce0)) + LJJJJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._3p9_res_0x7f0ac0eb)) + LJJJJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.zhn)) < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 260.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return true;
        }
        return false;
    }

    public final void LJJJJZ() {
        FrameLayout.LayoutParams layoutParams;
        View view = this.V;
        if (view != null) {
            view.setTranslationX(0.0f);
            view.setAlpha(1.0f);
            C589700Mxp.LJIILJJIL(view);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = -2;
            }
            view.requestLayout();
        }
        View view2 = this.Z;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.P0;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        RemoteImageView remoteImageView = this.H0;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        RemoteImageView remoteImageView2 = this.H0;
        if (remoteImageView2 != null) {
            remoteImageView2.setAlpha(1.0f);
        }
        RemoteImageView remoteImageView3 = this.H0;
        if (remoteImageView3 != null) {
            remoteImageView3.setTranslationY(0.0f);
        }
        RemoteImageView remoteImageView4 = this.L0;
        if (remoteImageView4 != null) {
            remoteImageView4.setVisibility(0);
        }
        RemoteImageView remoteImageView5 = this.L0;
        if (remoteImageView5 != null) {
            remoteImageView5.setAlpha(0.0f);
        }
        RemoteImageView remoteImageView6 = this.L0;
        if (remoteImageView6 != null) {
            ViewGroup.LayoutParams layoutParams3 = remoteImageView6.getLayoutParams();
            layoutParams3.height = 0;
            layoutParams3.width = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView6, layoutParams3);
        }
        this.c.setVisibility(0);
        ViewGroup.LayoutParams layoutParams4 = this.c.getLayoutParams();
        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
            layoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ViewGroup.LayoutParams layoutParams5 = this.j.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        int iDip2Px = (int) UIUtils.dip2Px(this.a.getContext(), 26.0f);
        layoutParams6.leftMargin = iDip2Px;
        layoutParams6.setMarginStart(iDip2Px);
        layoutParams6.height = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, layoutParams6);
        DmtTextView dmtTextView = this.f9048O;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.I.getResources(), R.color.__res_0x7f060864));
        }
    }

    public final void LJJJLL() {
        String strLJ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String strLIZ;
        int iLJJJIL = LJJJIL();
        ViewGroup.LayoutParams layoutParams = null;
        if (iLJJJIL == 7) {
            C1027160cj9 c1027160cj9 = this.G;
            if (c1027160cj9 != null) {
                strLIZ = c1027160cj9.LIZ();
            } else {
                strLIZ = null;
            }
            if (C1027390cjW.LIZ(strLIZ)) {
                return;
            }
        } else {
            switch (iLJJJIL) {
            }
            return;
        }
        C1027160cj9 c1027160cj92 = this.G;
        if (c1027160cj92 == null || (strLJ = c1027160cj92.LJ()) == null) {
            strLJ = "";
        }
        if (strLJ.length() > 0) {
            View view = this.W;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.Q;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            DmtTextView dmtTextView = this.L;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            C1027160cj9 c1027160cj93 = this.G;
            if (c1027160cj93 != null && c1027160cj93.LJFF() == 1) {
                DmtTextView dmtTextView2 = this.L;
                if (dmtTextView2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('(');
                    sb.append(strLJ);
                    sb.append(')');
                    dmtTextView2.setText(StringBuilderCache.release(sb));
                }
            } else {
                DmtTextView dmtTextView3 = this.L;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(strLJ);
                }
            }
            DmtTextView dmtTextView4 = this.L;
            if (dmtTextView4 != null) {
                layoutParams = dmtTextView4.getLayoutParams();
            }
            if ((layoutParams instanceof LinearLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMargins(2, 0, 6, 0);
                DmtTextView dmtTextView5 = this.L;
                if (dmtTextView5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView5, marginLayoutParams);
                }
            }
        }
    }

    public final void LJJJJL() throws JSONException {
        String string;
        Aweme aweme;
        Pair<String, String> pairLJIILL;
        String aid;
        String productId;
        String authorUid;
        String first;
        SimplePromotion promotion;
        String str;
        JSONObject jSONObject;
        String str2;
        JSONObject jSONObject2 = this.f8671m;
        String str3 = "";
        if (jSONObject2 != null) {
            try {
                string = JSONObjectProtectorUtils.getString(jSONObject2, "request_id");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.ext1.sho4", "povigooe", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                string = "";
            }
            if (!TextUtils.isEmpty(string) && (aweme = this.l) != null) {
                aweme.setRequestId(string);
            }
        }
        LJJJ().LIZ(this.l, this.y);
        IShoppingAnchorService iShoppingAnchorServiceLIZIZ = LJJJ().LIZIZ();
        if (iShoppingAnchorServiceLIZIZ != null) {
            iShoppingAnchorServiceLIZIZ.LJII();
        }
        IShoppingAnchorService iShoppingAnchorServiceLIZIZ2 = LJJJ().LIZIZ();
        if (iShoppingAnchorServiceLIZIZ2 != null) {
            iShoppingAnchorServiceLIZIZ2.LIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAnchorAlienation: ");
        sb.append(this.x2);
        ALog.i("ShopFeedsAnchor", StringBuilderCache.release(sb));
        String second = null;
        SimplePromotion promotion2 = null;
        String str4 = "INVALID_ENTER_FROM";
        if (C01B4.LIZ()) {
            HashMap map = new HashMap();
            C23583095u c23583095u = C144W.LIZLLL;
            boolean z = this.G2;
            c23583095u.getClass();
            map.put("click_moment", C23583095u.LIZ(this.C2 / 1000, z));
            C1025820cgz c1025820cgz = new C1025820cgz();
            c1025820cgz.LJ = this.x2;
            c1025820cgz.LJFF = null;
            c1025820cgz.LJI = null;
            c1025820cgz.LJIIIIZZ = this.y2;
            FeedParam feedParamLIZ = this.z;
            if (feedParamLIZ == null) {
                C562730LvQ c562730LvQ = C1994307ko.b;
                Activity activity = this.x;
                c562730LvQ.getClass();
                feedParamLIZ = C562730LvQ.LIZ(activity);
            }
            try {
                jSONObject = new JSONObject(feedParamLIZ.getTracker());
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.an.pu.ext1.sho4", "povigooe", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("ecom_entrance_form", "");
            if (strOptString != null) {
                str3 = strOptString;
            }
            IShopAnchorService iShopAnchorServiceLIZ = C1027220cjF.LIZ();
            ViewGroup viewGroup = this.I;
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                promotion2 = aweme2.getPromotion();
            }
            String strLJJIJIIJIL = LJJIJIIJIL(false);
            if (TextUtils.isEmpty(str3)) {
                str3 = "video_cart_tag";
            }
            if (!TextUtils.isEmpty(this.y) && (str2 = this.y) != null) {
                str4 = str2;
            }
            iShopAnchorServiceLIZ.LIZLLL(viewGroup, aweme2, promotion2, strLJJIJIIJIL, null, "click_video_tag", str3, UGCMonitor.TYPE_VIDEO, str4, c1025820cgz, ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition(), null, false, this.B, LJJIJIL(), map, Boolean.FALSE);
            return;
        }
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.V1;
        if (interfaceC2238708j8 != null) {
            C21629419e5 c21629419e5 = new C21629419e5(30, this.l);
            c21629419e5.LJII = LJJIJIIJIL(false);
            c21629419e5.LJJII = this.x2;
            c21629419e5.LJJIIZ = null;
            c21629419e5.LJJIIJZLJL = null;
            if (C2396821IlR.LIZIZ.LJIILL()) {
                c21629419e5.LJJIFFI = Boolean.TRUE;
            }
            interfaceC2238708j8.onInternalEvent(c21629419e5);
        }
        if (C1027230cjG.LIZ()) {
            C1027320cjP c1027320cjP = C1027320cjP.LIZ;
            Aweme aweme3 = this.l;
            c1027320cjP.getClass();
            C1027160cj9 c1027160cj9LIZ = C1027320cjP.LIZ(aweme3);
            if (c1027160cj9LIZ != null) {
                pairLJIILL = c1027160cj9LIZ.LJIILL();
            } else {
                pairLJIILL = null;
            }
            if (!TextUtils.isEmpty(this.y) && (str = this.y) != null) {
                str4 = str;
            }
            IShopAnchorService iShopAnchorServiceLIZ2 = C1027220cjF.LIZ();
            Aweme aweme4 = this.l;
            if (aweme4 != null) {
                aid = aweme4.getAid();
            } else {
                aid = null;
            }
            Aweme aweme5 = this.l;
            if (aweme5 != null && (promotion = aweme5.getPromotion()) != null) {
                productId = promotion.getProductId();
            } else {
                productId = null;
            }
            Aweme aweme6 = this.l;
            if (aweme6 != null) {
                authorUid = aweme6.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (pairLJIILL != null) {
                first = pairLJIILL.getFirst();
                second = pairLJIILL.getSecond();
            } else {
                first = null;
            }
            iShopAnchorServiceLIZ2.LJ(aid, productId, authorUid, str4, "click_video_tag", first, second, this.l);
        }
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor$registerPendingAnimation$1$1] */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() throws JSONException {
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        List<ImageUrlStruct> list;
        int intValue;
        List<String> listLJIIJ;
        Video video;
        int iLIZLLL;
        int iLJIIIZ;
        Aweme aweme2;
        Video video2;
        Boolean boolValueOf;
        String string;
        String entranceInfo;
        super.LIZLLL();
        LJJJJLI("shop_feeds_anchor_old_select", "");
        InterfaceC21598119Xs interfaceC21598119Xs = LJJJ().LIZIZ;
        if (interfaceC21598119Xs != null) {
            interfaceC21598119Xs.LIZLLL();
        }
        List<SimplePromotion> list2 = this.D;
        if (list2 != null) {
            for (SimplePromotion simplePromotion : list2) {
                if (simplePromotion.getDirectShowShopDetail()) {
                    simplePromotion.setDirectShowShopDetail(false);
                    Bundle extras = this.x.getIntent().getExtras();
                    if (extras != null) {
                        boolValueOf = Boolean.valueOf(extras.getBoolean("video_jump_product_inner"));
                    } else {
                        boolValueOf = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        LJJJJL();
                    } else {
                        Bundle extras2 = this.x.getIntent().getExtras();
                        if (extras2 != null) {
                            string = extras2.getString("special_product_entrance_click_form");
                        } else {
                            string = null;
                        }
                        LJJJLZIJ(simplePromotion, string, true);
                        FeedParam feedParam = this.z;
                        if (feedParam != null) {
                            entranceInfo = feedParam.getEntranceInfo();
                        } else {
                            entranceInfo = null;
                        }
                        EventBusWrapper.post(new C1029190cmQ(entranceInfo, ViewFromEnum.PRODUCT_DETAIL_PAGE.getFrom(), System.currentTimeMillis()));
                    }
                }
            }
        }
        if (this.v1 > 0 && LJJJIL() > 0 && (aweme2 = this.l) != null && (video2 = aweme2.getVideo()) != null) {
            registerTask(video2.getDuration(), new Runnable() { // from class: X.0O3y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.setAlpha(0.0f);
                    ViewPropertyAnimator viewPropertyAnimatorAlpha = this.a.a.animate().alpha(1.0f);
                    viewPropertyAnimatorAlpha.setDuration(300L);
                    viewPropertyAnimatorAlpha.start();
                }
            }, Integer.valueOf((int) this.v1), Boolean.FALSE);
        }
        this.x2 = false;
        this.v2 = false;
        if (this.P2) {
            IShoppingAnchorService iShoppingAnchorServiceLIZIZ = LJJJ().LIZIZ();
            if (iShoppingAnchorServiceLIZIZ != null) {
                iShoppingAnchorServiceLIZIZ.LIZJ();
            }
            IShoppingAnchorService iShoppingAnchorServiceLIZIZ2 = LJJJ().LIZIZ();
            if (iShoppingAnchorServiceLIZIZ2 != null) {
                iShoppingAnchorServiceLIZIZ2.LJII();
            }
            IShoppingAnchorService iShoppingAnchorServiceLIZIZ3 = LJJJ().LIZIZ();
            if (iShoppingAnchorServiceLIZIZ3 != null) {
                iShoppingAnchorServiceLIZIZ3.LIZ();
            }
            IShoppingAnchorService iShoppingAnchorServiceLIZIZ4 = LJJJ().LIZIZ();
            if (iShoppingAnchorServiceLIZIZ4 != null) {
                iShoppingAnchorServiceLIZIZ4.LIZIZ();
            }
            ALog.i("ShopFeedsAnchor", "normal alienation logic");
            ShopAnchorInfoExtra shopAnchorInfoExtra = this.F;
            if (shopAnchorInfoExtra != null && (listLJIIJ = shopAnchorInfoExtra.LJIIJ()) != null && !listLJIIJ.isEmpty()) {
                if (C015O.LIZ() && TextUtils.equals("homepage_hot", this.y) && !LJJJJIZL()) {
                    Fragment feedItemFragment = getFeedItemFragment();
                    if (feedItemFragment != null) {
                        RecommendFeedGrassEventMachine.LIZJ.observe(feedItemFragment, new C1028940cm1(new Function1<PitayaDoubleAnchorInfo, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor$registerPendingAnimation$1$1
                            {
                                super(1);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
                            @Override // kotlin.jvm.functions.Function1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaDoubleAnchorInfo r5) {
                                /*
                                    r4 = this;
                                    com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaDoubleAnchorInfo r5 = (com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.PitayaDoubleAnchorInfo) r5
                                    r2 = 0
                                    if (r5 == 0) goto L45
                                    java.lang.String r0 = r5.getAwemeId()
                                    r3 = 1
                                    if (r0 == 0) goto L45
                                    boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                                    if (r0 != 0) goto L45
                                    com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor r0 = r4.this$0
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.l
                                    if (r0 == 0) goto L43
                                    java.lang.String r1 = r0.getAid()
                                L1c:
                                    if (r5 == 0) goto L41
                                    java.lang.String r0 = r5.getAwemeId()
                                L22:
                                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                                    if (r0 == 0) goto L45
                                    com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor r0 = r4.this$0
                                    android.view.ViewGroup r0 = r0.j
                                    int r0 = r0.getVisibility()
                                    if (r0 == 0) goto L45
                                    com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor r0 = r4.this$0
                                    r0.LJJIIZ()
                                    com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor r1 = r4.this$0
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.l
                                    r1.LJJJJJ(r0, r3)
                                L3e:
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                L41:
                                    r0 = r2
                                    goto L22
                                L43:
                                    r1 = r2
                                    goto L1c
                                L45:
                                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                    java.lang.String r0 = "Current id is:"
                                    r1.append(r0)
                                    com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor r0 = r4.this$0
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.l
                                    if (r0 == 0) goto L83
                                    java.lang.String r0 = r0.getAid()
                                L58:
                                    r1.append(r0)
                                    java.lang.String r0 = ", pitayaAid is: "
                                    r1.append(r0)
                                    if (r5 == 0) goto L66
                                    java.lang.String r2 = r5.getAwemeId()
                                L66:
                                    r1.append(r2)
                                    java.lang.String r0 = ", visible: "
                                    r1.append(r0)
                                    com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor r0 = r4.this$0
                                    android.view.ViewGroup r0 = r0.j
                                    int r0 = r0.getVisibility()
                                    r1.append(r0)
                                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                    java.lang.String r0 = "ShopFeedsAnchor"
                                    com.ss.android.agilelogger.ALog.i(r0, r1)
                                    goto L3e
                                L83:
                                    r0 = r2
                                    goto L58
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor$registerPendingAnimation$1$1.invoke(java.lang.Object):java.lang.Object");
                            }
                        }));
                    }
                } else {
                    Aweme aweme3 = this.l;
                    if (aweme3 != null && (video = aweme3.getVideo()) != null) {
                        int duration = video.getDuration();
                        ShopAnchorInfoExtra shopAnchorInfoExtra2 = this.F;
                        if (shopAnchorInfoExtra2 != null) {
                            iLIZLLL = (int) shopAnchorInfoExtra2.LIZLLL(this.v1, duration);
                            if (iLIZLLL > 0) {
                                registerTask(duration, new Runnable() { // from class: X.0clv
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (this.a.LJJJJIZL()) {
                                            this.a.LJJLI();
                                            return;
                                        }
                                        this.a.LJJIIZ();
                                        ShopFeedsAnchor shopFeedsAnchor = this.a;
                                        shopFeedsAnchor.LJJJJJ(shopFeedsAnchor.l, true);
                                    }
                                }, Integer.valueOf(iLIZLLL), Boolean.FALSE);
                            }
                        } else {
                            iLIZLLL = 0;
                        }
                        ShopAnchorInfoExtra shopAnchorInfoExtra3 = this.F;
                        if (shopAnchorInfoExtra3 != null) {
                            iLJIIIZ = (int) shopAnchorInfoExtra3.LJIIIZ(this.v1, duration);
                            if (iLJIIIZ > 0) {
                                registerTask(duration, new Runnable() { // from class: X.0clt
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        List<String> listLJIIJ2;
                                        String str;
                                        List<String> listLJIIJ3;
                                        String str2;
                                        ShopFeedsAnchor shopFeedsAnchor = this.a;
                                        if (shopFeedsAnchor.LJJJIL() == 3) {
                                            ShopAnchorInfoExtra shopAnchorInfoExtra4 = shopFeedsAnchor.F;
                                            String str3 = null;
                                            if (shopAnchorInfoExtra4 != null && (listLJIIJ2 = shopAnchorInfoExtra4.LJIIJ()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ2, 1)) != null && str.length() != 0) {
                                                ViewGroup viewGroup = shopFeedsAnchor.I;
                                                AutoTransition autoTransition = new AutoTransition();
                                                autoTransition.setDuration(350L);
                                                TransitionManager.beginDelayedTransition(viewGroup, autoTransition);
                                                ShopAnchorInfoExtra shopAnchorInfoExtra5 = shopFeedsAnchor.F;
                                                if (shopAnchorInfoExtra5 != null && (listLJIIJ3 = shopAnchorInfoExtra5.LJIIJ()) != null && (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ3, 1)) != null && str2.length() != 0) {
                                                    str3 = str2;
                                                }
                                                DmtTextView dmtTextView = shopFeedsAnchor.L;
                                                if (dmtTextView != null) {
                                                    dmtTextView.setText(str3);
                                                }
                                                shopFeedsAnchor.LJJJLL();
                                            }
                                        } else {
                                            shopFeedsAnchor.LJJJLL();
                                        }
                                        ShopFeedsAnchor shopFeedsAnchor2 = this.a;
                                        shopFeedsAnchor2.LJJJJJ(shopFeedsAnchor2.l, false);
                                    }
                                }, Integer.valueOf(iLJIIIZ), Boolean.FALSE);
                            }
                        } else {
                            iLJIIIZ = 0;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("registerPendingAnimation, firstDelayTime: ");
                        sb.append(iLIZLLL);
                        sb.append(", secondDelayTime: ");
                        sb.append(iLJIIIZ);
                        ALog.i("ShopFeedsAnchor", StringBuilderCache.release(sb));
                    }
                }
            }
        }
        this.T1.sendEmptyMessageDelayed(1, 4000L);
        if (ABManager.getInstance().getIntValue(true, "ecom_image_anchor_show_double_line_type", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z && LJJJJIZL() && (intValue = ABManager.getInstance().getIntValue(true, "ecom_image_anchor_show_double_line_delay", 31744, 0)) > 0) {
            this.T1.sendEmptyMessageDelayed(2, intValue * 1000);
        }
        if (C3146013t.LIZ() && LJJJJIZL() && (aweme = this.l) != null && (list = aweme.images) != null && list.size() == 1) {
            this.T1.sendEmptyMessageDelayed(2, 1000L);
        }
        if (CommonAdDataBaseUtils.LJJJJJL(this.y) && CommonAdDataBaseUtils.LJJJJL(this.l)) {
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme4 = this.l;
            if (aweme4 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow", null);
            c19818112ZcLJ.LIZLLL("cart", "refer");
            c19818112ZcLJ.LJIIIZ();
        }
        final Aweme aweme5 = this.l;
        if (aweme5 != null) {
            LJIL().setHeartBeat(500L);
            LJIL().registerObserverTask(new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor$onVideoViewHolderPageSelected$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                    long jLongValue = l.longValue();
                    IShopAnchorPreload iShopAnchorPreloadLJ = ShopAnchorPreload.LJ();
                    Aweme aweme6 = aweme5;
                    String aid = aweme6.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    iShopAnchorPreloadLJ.LIZ(aweme6, jLongValue, aid);
                    this.C2 = jLongValue;
                    return Unit.INSTANCE;
                }
            });
        }
        if (Intrinsics.areEqual(this.y, "homepage_hot")) {
            ECAnchorComponent.j = new WeakReference<>(this);
        }
    }

    public final void LJJIIZ() {
        ShopAnchorInfoExtra shopAnchorInfoExtra;
        List<String> listLJIIJ;
        String str;
        boolean zAreEqual;
        ShopAnchorInfoExtra shopAnchorInfoExtra2;
        List<String> listLJIIJ2;
        String str2;
        ShopAnchorInfoExtra shopAnchorInfoExtra3;
        List<String> listLJIIJ3;
        String str3;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        int width;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        float translationX;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t5__res_0x7f0a8427);
        int iLJJJIL = LJJJIL();
        if (iLJJJIL >= 2) {
            this.x2 = true;
        }
        QUIModuleBusinessScene qUIModuleBusinessScene = this.v;
        if (qUIModuleBusinessScene == QUIModuleBusinessScene.COMMENT) {
            return;
        }
        switch (iLJJJIL) {
            case 2:
            case 3:
                View view = this.V;
                if (view != null) {
                    width = view.getWidth();
                } else {
                    width = 0;
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(width, 0);
                valueAnimatorOfInt.setDuration(350L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0O3o
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        View view2;
                        Intrinsics.checkNotNullParameter(it, "it");
                        View view3 = this.a.V;
                        Object parent = null;
                        if (view3 != null) {
                            parent = view3.getParent();
                        }
                        if ((parent instanceof View) && (view2 = (View) parent) != null) {
                            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                            Object animatedValue = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                            layoutParams.width = ((Integer) animatedValue).intValue();
                            view2.requestLayout();
                        }
                    }
                });
                valueAnimatorOfInt.start();
                View view2 = this.V;
                if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null) {
                    View view3 = this.V;
                    if (view3 != null) {
                        translationX = view3.getTranslationX();
                    } else {
                        translationX = 0.0f - width;
                    }
                    ViewPropertyAnimator viewPropertyAnimatorTranslationX2 = viewPropertyAnimatorAlpha.translationX(translationX);
                    if (viewPropertyAnimatorTranslationX2 != null) {
                        viewPropertyAnimatorTranslationX2.setDuration(350L);
                    }
                }
                View view4 = this.W;
                if (view4 != null) {
                    view4.setVisibility(0);
                    view4.setAlpha(0.0f);
                    view4.animate().alpha(1.0f).setDuration(300L);
                    break;
                }
                break;
            case 4:
                ViewGroup viewGroup2 = this.K;
                if (viewGroup2 != null) {
                    AutoTransition autoTransition = new AutoTransition();
                    autoTransition.LIZIZ(1).excludeTarget((View) viewGroup2, false);
                    autoTransition.setOrdering(0);
                    autoTransition.setDuration(300L);
                    TransitionManager.beginDelayedTransition(viewGroup, autoTransition);
                    viewGroup2.setVisibility(8);
                }
                View view5 = this.W;
                if (view5 != null) {
                    float fDip2Px = UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 40.0f);
                    view5.setVisibility(0);
                    view5.setTranslationX(this.c.getWidth() + fDip2Px);
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view5.animate();
                    if (viewPropertyAnimatorAnimate2 != null && (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate2.translationX(0.0f)) != null) {
                        viewPropertyAnimatorTranslationX.start();
                        break;
                    }
                }
                break;
            case 5:
                if (!this.u1 || (qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_LAYER_MASK && qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_PLAYER_CTRL)) {
                    AutoTransition autoTransition2 = new AutoTransition();
                    autoTransition2.excludeTarget((View) this.j, true);
                    autoTransition2.setDuration(300L);
                    TransitionManager.beginDelayedTransition(viewGroup, autoTransition2);
                    ViewGroup viewGroup3 = this.j;
                    viewGroup3.setVisibility(0);
                    viewGroup3.setAlpha(0.0f);
                    ViewPropertyAnimator viewPropertyAnimatorAlpha2 = viewGroup3.animate().alpha(1.0f);
                    viewPropertyAnimatorAlpha2.setDuration(300L);
                    viewPropertyAnimatorAlpha2.start();
                    break;
                } else {
                    View view6 = this.W;
                    if (view6 != null) {
                        AutoTransition autoTransition3 = new AutoTransition();
                        autoTransition3.excludeTarget(view6, true);
                        autoTransition3.setDuration(300L);
                        TransitionManager.beginDelayedTransition(viewGroup, autoTransition3);
                        view6.setVisibility(0);
                        view6.setAlpha(0.0f);
                        view6.animate().alpha(1.0f).setDuration(350L);
                        break;
                    }
                }
                break;
            case 6:
                if (qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_LAYER_MASK && qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                    if (viewGroup != null) {
                        AutoTransition autoTransition4 = new AutoTransition();
                        autoTransition4.excludeTarget((View) this.j, true);
                        autoTransition4.setDuration(300L);
                        TransitionManager.beginDelayedTransition(viewGroup, autoTransition4);
                    }
                    ViewGroup viewGroup4 = this.j;
                    viewGroup4.setVisibility(0);
                    viewGroup4.setAlpha(0.0f);
                    viewGroup4.animate().alpha(1.0f).setDuration(300L);
                    LJJIJIIJI();
                    break;
                }
                break;
            case 7:
                if (qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_LAYER_MASK && qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                    C1027160cj9 c1027160cj9 = this.G;
                    if (c1027160cj9 != null) {
                        zAreEqual = Intrinsics.areEqual(c1027160cj9.LJIJ(), Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    if (zAreEqual && (shopAnchorInfoExtra3 = this.F) != null && (listLJIIJ3 = shopAnchorInfoExtra3.LJIIJ()) != null && (str3 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ3, 0)) != null && str3.length() != 0) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 17.0f);
                        valueAnimatorOfFloat.setDuration(300L);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0O3v
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                Object animatedValue = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                float fFloatValue = ((Float) animatedValue).floatValue() / 17.0f;
                                float f = (fFloatValue * 20.0f) + 20.0f;
                                ShopFeedsAnchor shopFeedsAnchor = this.a;
                                ViewGroup viewGroup5 = shopFeedsAnchor.j;
                                if (viewGroup5 != null) {
                                    if (viewGroup5.getVisibility() != 0) {
                                        viewGroup5.setVisibility(0);
                                    }
                                    ViewGroup.LayoutParams layoutParams = viewGroup5.getLayoutParams();
                                    Context context = shopFeedsAnchor.a.getContext();
                                    Object animatedValue2 = it.getAnimatedValue();
                                    Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                                    layoutParams.height = (int) UIUtils.sp2px(context, ((Float) animatedValue2).floatValue());
                                    viewGroup5.setAlpha(fFloatValue);
                                    ViewGroup.LayoutParams layoutParams2 = viewGroup5.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                                    layoutParams3.setMargins((int) UIUtils.dip2Px(shopFeedsAnchor.a.getContext(), 40.0f - f), layoutParams3.topMargin, layoutParams3.rightMargin, layoutParams3.bottomMargin);
                                    viewGroup5.requestLayout();
                                }
                                RemoteImageView remoteImageView = this.a.H0;
                                if (remoteImageView != null) {
                                    remoteImageView.setAlpha(1.0f - fFloatValue);
                                }
                                ShopFeedsAnchor shopFeedsAnchor2 = this.a;
                                RemoteImageView remoteImageView2 = shopFeedsAnchor2.L0;
                                if (remoteImageView2 != null) {
                                    remoteImageView2.getLayoutParams().height = (int) UIUtils.sp2px(shopFeedsAnchor2.a.getContext(), f);
                                    remoteImageView2.getLayoutParams().width = (int) UIUtils.sp2px(shopFeedsAnchor2.a.getContext(), f);
                                    remoteImageView2.setAlpha(fFloatValue);
                                    remoteImageView2.requestLayout();
                                }
                            }
                        });
                        valueAnimatorOfFloat.start();
                        break;
                    } else {
                        C1027160cj9 c1027160cj92 = this.G;
                        if ((c1027160cj92 == null || !Intrinsics.areEqual(c1027160cj92.LJIJ(), Boolean.TRUE)) && (shopAnchorInfoExtra2 = this.F) != null && (listLJIIJ2 = shopAnchorInfoExtra2.LJIIJ()) != null && (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ2, 0)) != null && str2.length() != 0) {
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 17.0f);
                            valueAnimatorOfFloat2.setDuration(300L);
                            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0O3w
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator it) {
                                    LinearLayout.LayoutParams layoutParams;
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    Object animatedValue = it.getAnimatedValue();
                                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    float fFloatValue = ((Float) animatedValue).floatValue() / 17.0f;
                                    ShopFeedsAnchor shopFeedsAnchor = this.a;
                                    ViewGroup viewGroup5 = shopFeedsAnchor.j;
                                    if (viewGroup5 != null) {
                                        if (viewGroup5.getVisibility() != 0) {
                                            viewGroup5.setVisibility(0);
                                        }
                                        ViewGroup.LayoutParams layoutParams2 = viewGroup5.getLayoutParams();
                                        Context context = shopFeedsAnchor.a.getContext();
                                        Object animatedValue2 = it.getAnimatedValue();
                                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                                        layoutParams2.height = (int) UIUtils.sp2px(context, ((Float) animatedValue2).floatValue());
                                        ViewGroup.LayoutParams layoutParams3 = viewGroup5.getLayoutParams();
                                        if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
                                            layoutParams.leftMargin = 0;
                                            layoutParams.setMarginStart(0);
                                        }
                                        viewGroup5.setAlpha(fFloatValue);
                                        viewGroup5.requestLayout();
                                    }
                                    ShopFeedsAnchor shopFeedsAnchor2 = this.a;
                                    RemoteImageView remoteImageView = shopFeedsAnchor2.H0;
                                    if (remoteImageView != null) {
                                        Context context2 = shopFeedsAnchor2.a.getContext();
                                        Object animatedValue3 = it.getAnimatedValue();
                                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                                        remoteImageView.setTranslationY(-UIUtils.sp2px(context2, ((Float) animatedValue3).floatValue()));
                                    }
                                }
                            });
                            valueAnimatorOfFloat2.start();
                            break;
                        }
                    }
                }
                break;
            case 8:
                if (qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_LAYER_MASK && (shopAnchorInfoExtra = this.F) != null && (listLJIIJ = shopAnchorInfoExtra.LJIIJ()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(listLJIIJ, 0)) != null && C1027390cjW.LIZ(str) && this.v != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat3.setDuration(300L);
                    valueAnimatorOfFloat3.addUpdateListener(new AUListenerS199S0100000_14(this, 23));
                    Intrinsics.checkNotNull(valueAnimatorOfFloat3);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new Animator.AnimatorListener() { // from class: X.0O3u
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            ViewGroup viewGroup5 = this.a.j;
                            if (viewGroup5 != null) {
                                viewGroup5.setAlpha(1.0f);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            ViewGroup viewGroup5 = this.a.j;
                            if (viewGroup5 != null) {
                                viewGroup5.setAlpha(1.0f);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            ViewGroup.MarginLayoutParams marginLayoutParams;
                            FrameLayout.LayoutParams layoutParams;
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            ViewGroup viewGroup5 = this.a.j;
                            ViewGroup.LayoutParams layoutParams2 = viewGroup5.getLayoutParams();
                            ViewGroup.LayoutParams layoutParams3 = null;
                            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                            } else {
                                marginLayoutParams = null;
                            }
                            if (marginLayoutParams != null) {
                                marginLayoutParams.height = -2;
                                marginLayoutParams.leftMargin = 0;
                                this.a.getClass();
                                marginLayoutParams.setMarginStart(0);
                            }
                            viewGroup5.setVisibility(0);
                            viewGroup5.setAlpha(0.0f);
                            RemoteImageView remoteImageView = this.a.H0;
                            if (remoteImageView != null) {
                                layoutParams3 = remoteImageView.getLayoutParams();
                            }
                            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                                layoutParams.gravity = 48;
                                layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                        }
                    });
                    valueAnimatorOfFloat3.start();
                    break;
                }
                break;
            case 9:
                viewGroup.setBackgroundResource(R.drawable.__res_0x7f085a42);
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 17.0f);
                valueAnimatorOfFloat4.setDuration(350L);
                valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0O40
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        FrameLayout.LayoutParams layoutParams;
                        LinearLayout.LayoutParams layoutParams2;
                        LinearLayout.LayoutParams layoutParams3;
                        LinearLayout.LayoutParams layoutParams4;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue() / 17.0f;
                        ViewGroup.LayoutParams layoutParams5 = this.a.c.getLayoutParams();
                        if (layoutParams5 instanceof FrameLayout.LayoutParams) {
                            layoutParams = (FrameLayout.LayoutParams) layoutParams5;
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams != null) {
                            layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5 + (7 * fFloatValue), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.c, layoutParams);
                        }
                        this.a.c.requestLayout();
                        ShopFeedsAnchor shopFeedsAnchor = this.a;
                        ViewGroup viewGroup5 = shopFeedsAnchor.j;
                        if (viewGroup5 != null) {
                            if (viewGroup5.getVisibility() != 0) {
                                viewGroup5.setVisibility(0);
                            }
                            ViewGroup.LayoutParams layoutParams6 = viewGroup5.getLayoutParams();
                            Context context = shopFeedsAnchor.a.getContext();
                            Object animatedValue2 = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                            layoutParams6.height = (int) UIUtils.sp2px(context, ((Float) animatedValue2).floatValue());
                            viewGroup5.setAlpha(fFloatValue);
                            ViewGroup.LayoutParams layoutParams7 = viewGroup5.getLayoutParams();
                            if ((layoutParams7 instanceof LinearLayout.LayoutParams) && (layoutParams4 = (LinearLayout.LayoutParams) layoutParams7) != null) {
                                layoutParams4.setMargins(0, layoutParams4.topMargin, layoutParams4.rightMargin, layoutParams4.bottomMargin);
                            }
                            viewGroup5.requestLayout();
                        }
                        ViewGroup viewGroup6 = this.a.b;
                        if (viewGroup6 != null) {
                            ViewGroup.LayoutParams layoutParams8 = viewGroup6.getLayoutParams();
                            if ((layoutParams8 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams8) != null) {
                                float f = 7 - (2 * fFloatValue);
                                layoutParams3.setMargins(layoutParams3.leftMargin, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), layoutParams3.rightMargin, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                            viewGroup6.requestLayout();
                        }
                        ShopFeedsAnchor shopFeedsAnchor2 = this.a;
                        View view7 = shopFeedsAnchor2.g1;
                        if (view7 != null) {
                            view7.setVisibility(0);
                            view7.setAlpha(fFloatValue);
                            ViewGroup.LayoutParams layoutParams9 = view7.getLayoutParams();
                            if ((layoutParams9 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams9) != null) {
                                layoutParams2.width = (int) UIUtils.sp2px(shopFeedsAnchor2.a.getContext(), fFloatValue * 48.0f);
                            }
                            view7.requestLayout();
                        }
                    }
                });
                valueAnimatorOfFloat4.start();
                break;
            case 10:
            case 11:
                viewGroup.setBackgroundResource(R.drawable.__res_0x7f085a42);
                ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 17.0f);
                valueAnimatorOfFloat5.setDuration(350L);
                valueAnimatorOfFloat5.addUpdateListener(new AUListenerS199S0100000_14(this, 22));
                valueAnimatorOfFloat5.start();
                break;
            case 12:
                viewGroup.setBackgroundResource(R.drawable.__res_0x7f085a42);
                ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 17.0f);
                valueAnimatorOfFloat6.setDuration(350L);
                valueAnimatorOfFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0O3z
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        FrameLayout.LayoutParams layoutParams;
                        LinearLayout.LayoutParams layoutParams2;
                        LinearLayout.LayoutParams layoutParams3;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue() / 17.0f;
                        ViewGroup.LayoutParams layoutParams4 = this.a.c.getLayoutParams();
                        if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                            layoutParams = (FrameLayout.LayoutParams) layoutParams4;
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams != null) {
                            layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4 + (16 * fFloatValue), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.c, layoutParams);
                        }
                        this.a.c.requestLayout();
                        ShopFeedsAnchor shopFeedsAnchor = this.a;
                        ViewGroup viewGroup5 = shopFeedsAnchor.j;
                        if (viewGroup5 != null) {
                            if (viewGroup5.getVisibility() != 0) {
                                viewGroup5.setVisibility(0);
                            }
                            ViewGroup.LayoutParams layoutParams5 = viewGroup5.getLayoutParams();
                            Context context = shopFeedsAnchor.a.getContext();
                            Object animatedValue2 = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                            layoutParams5.height = (int) UIUtils.sp2px(context, ((Float) animatedValue2).floatValue());
                            viewGroup5.setAlpha(fFloatValue);
                            ViewGroup.LayoutParams layoutParams6 = viewGroup5.getLayoutParams();
                            if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams6) != null) {
                                layoutParams3.setMargins(0, layoutParams3.topMargin, layoutParams3.rightMargin, layoutParams3.bottomMargin);
                            }
                            viewGroup5.requestLayout();
                        }
                        ViewGroup viewGroup6 = this.a.b;
                        if (viewGroup6 != null) {
                            ViewGroup.LayoutParams layoutParams7 = viewGroup6.getLayoutParams();
                            if ((layoutParams7 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams7) != null) {
                                float f = 7 - (2 * fFloatValue);
                                layoutParams2.setMargins(layoutParams2.leftMargin, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), layoutParams2.rightMargin, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                            viewGroup6.requestLayout();
                        }
                    }
                });
                valueAnimatorOfFloat6.start();
                break;
            case 14:
                if (qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_LAYER_MASK && qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                    if (viewGroup != null) {
                        viewGroup.requestLayout();
                        AutoTransition autoTransition5 = new AutoTransition();
                        autoTransition5.excludeTarget((View) this.j, true);
                        autoTransition5.setDuration(300L);
                        TransitionManager.beginDelayedTransition(viewGroup, autoTransition5);
                    }
                    ViewGroup viewGroup5 = this.j;
                    viewGroup5.requestLayout();
                    viewGroup5.setVisibility(0);
                    viewGroup5.setAlpha(0.0f);
                    viewGroup5.animate().alpha(1.0f).setDuration(300L);
                    LJJIJIIJI();
                    break;
                }
                break;
        }
        LJJJLL();
    }

    public final void LJJIJ() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int marginEnd;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int i;
        LJJJJJL(13.0f, this.f, this.d);
        LJJJJJL(11.0f, this.L, this.N);
        LJJJJJL(11.0f, this.f9048O, this.P);
        ViewGroup.LayoutParams layoutParams2 = this.j.getLayoutParams();
        ViewGroup.LayoutParams layoutParams3 = null;
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams3.width = -2;
            marginLayoutParams3.height = -2;
            ViewGroup.LayoutParams layoutParams4 = this.c.getLayoutParams();
            int i2 = layoutParams4.width;
            if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                i = ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin;
            } else {
                i = 0;
            }
            int i3 = i2 + i;
            marginLayoutParams3.leftMargin = i3;
            marginLayoutParams3.setMarginStart(i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, marginLayoutParams3);
        }
        if (C08X5.LIZIZ()) {
            float fLIZ = C08X5.LIZ();
            float f = 20;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(f * fLIZ);
            float f2 = 14 * fLIZ;
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(f2);
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(f2);
            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(12 * fLIZ);
            int iRoundToInt5 = MathKt__MathJVMKt.roundToInt(11 * fLIZ);
            float f3 = 6;
            this.I.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            this.b.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (iRoundToInt - 20) + 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.b.requestLayout();
            ViewGroup.LayoutParams layoutParams5 = this.c.getLayoutParams();
            float f4 = iRoundToInt;
            layoutParams5.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams5.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams5);
            this.d.setTextSize(1, iRoundToInt2);
            this.d.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            this.f.setTextSize(1, iRoundToInt3);
            this.f.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            DmtTextView dmtTextView = this.L;
            if (dmtTextView != null) {
                dmtTextView.setTextSize(1, iRoundToInt4);
            }
            DmtTextView dmtTextView2 = this.N;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextSize(1, iRoundToInt4);
            }
            DuxTextView duxTextView = this.M;
            if (duxTextView != null) {
                duxTextView.setTextSize(1, iRoundToInt4);
            }
            ViewGroup.LayoutParams layoutParams6 = this.j.getLayoutParams();
            if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 4.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int iRoundToInt6 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                RemoteImageView remoteImageView = this.c;
                if (remoteImageView != null) {
                    layoutParams3 = remoteImageView.getLayoutParams();
                }
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginEnd = marginLayoutParams2.getMarginEnd();
                } else {
                    marginEnd = 0;
                }
                marginLayoutParams.setMarginStart(iRoundToInt6 + marginEnd);
                this.j.requestLayout();
            }
            DmtTextView dmtTextView3 = this.f9048O;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextSize(1, iRoundToInt5);
            }
            DmtTextView dmtTextView4 = this.f9048O;
            if (dmtTextView4 != null) {
                dmtTextView4.setIncludeFontPadding(false);
            }
            DmtTextView dmtTextView5 = this.P;
            if (dmtTextView5 != null) {
                dmtTextView5.setTextSize(1, iRoundToInt5);
            }
            DmtTextView dmtTextView6 = this.P;
            if (dmtTextView6 != null) {
                dmtTextView6.setIncludeFontPadding(false);
            }
            RemoteImageView remoteImageView2 = this.H0;
            if (remoteImageView2 != null && (layoutParams = remoteImageView2.getLayoutParams()) != null) {
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                RemoteImageView remoteImageView3 = this.H0;
                if (remoteImageView3 != null) {
                    remoteImageView3.requestLayout();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x03bd A[EDGE_INSN: B:368:0x03bd->B:242:0x03bd BREAK  A[LOOP:4: B:221:0x0375->B:370:0x0375], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJII() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor.LJJII():java.lang.String");
    }

    public static void LJJLIIIIJ(ViewGroup.MarginLayoutParams marginLayoutParams) {
        marginLayoutParams.setMarginStart(0);
    }

    public final String LJJIJL(boolean z) {
        String strLJJIJIL = LJJIJIL();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strLJJIJIL, Boolean.valueOf(z));
        btmItemBuilder.withView(this.I);
        return btmSDK.createBtmId(btmItemBuilder.build());
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJFF(String str) {
        String aid;
        Aweme aweme = this.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid) && C3146013t.LIZ() && LJJJJIZL() && !this.p2) {
            this.T1.sendEmptyMessageDelayed(2, 1000L);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIIIIZZ(int i) {
        int intValue;
        if (C3146013t.LIZ() && LJJJJIZL() && i == (intValue = ABManager.getInstance().getIntValue(true, "ecom_image_anchor_show_double_line_count", 31744, 0)) && intValue > 0) {
            LJJLI();
        }
    }

    public final boolean LJJI(RemoteImageView remoteImageView) {
        ShopAnchorInfoExtra shopAnchorInfoExtra;
        Boolean boolValueOf;
        if (remoteImageView != null && (shopAnchorInfoExtra = this.F) != null && shopAnchorInfoExtra.LJIIIIZZ() == 6) {
            IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
            if (iECHostService != null) {
                boolValueOf = Boolean.valueOf(iECHostService.getRecommendStatus());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                remoteImageView.setImageResource(R.drawable.__res_0x7f0811e7);
                return true;
            }
        }
        return false;
    }

    public final void LJJIFFI(DmtTextView dmtTextView) {
        ShopAnchorInfoExtra shopAnchorInfoExtra;
        Boolean boolValueOf;
        if (dmtTextView != null && (shopAnchorInfoExtra = this.F) != null && shopAnchorInfoExtra.LJIIIIZZ() == 6) {
            IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
            if (iECHostService != null) {
                boolValueOf = Boolean.valueOf(iECHostService.getRecommendStatus());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                dmtTextView.setText(R.string.__res_0x7f111737);
            }
        }
    }

    public static int LJJJJ(View view) {
        int measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iCoerceAtLeast = 0;
        if (view == null) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd());
        }
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            measuredWidth = RangesKt___RangesKt.coerceAtLeast((int) textView.getPaint().measureText(textView.getText().toString()), textView.getMeasuredWidth()) + RangesKt___RangesKt.coerceAtLeast(textView.getCompoundPaddingLeft() + textView.getCompoundPaddingRight(), textView.getCompoundPaddingStart() + textView.getCompoundPaddingEnd());
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        return measuredWidth + iCoerceAtLeast;
    }

    public final String LJJIJIIJIL(boolean z) throws JSONException {
        String strLIZIZ;
        QUIModuleBusinessScene qUIModuleBusinessScene;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("title_info", this.C1);
        jSONObject.put("suffix_info", this.x1);
        jSONObject.put("btm_id", LJJIJL(z));
        try {
            jSONObject.put("opt_code", this.y2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.ext1.sho4", "gancext6i", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        if (C1027030ciw.LIZ()) {
            try {
                C1027320cjP c1027320cjP = C1027320cjP.LIZ;
                ShopAnchorInfoExtra shopAnchorInfoExtra = this.F;
                C1027160cj9 c1027160cj9 = this.G;
                c1027320cjP.getClass();
                jSONObject.put("shop_anchor_second_line_extra_ui_info", C1027320cjP.LIZJ(shopAnchorInfoExtra, c1027160cj9));
                ShopAnchorInfoExtra shopAnchorInfoExtra2 = this.F;
                if (shopAnchorInfoExtra2 != null) {
                    strLIZIZ = shopAnchorInfoExtra2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                jSONObject.put("shop_anchor_first_line_suffix_v2", strLIZIZ);
                jSONObject.put("shop_anchor_burying_use_ui_info", true);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.an.pu.ext1.sho4", "gancext6i", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2);
            }
        }
        C16B6 c16b6 = this.o;
        if (c16b6 != null && (qUIModuleBusinessScene = c16b6.LIZ) != null) {
            if (qUIModuleBusinessScene == QUIModuleBusinessScene.COMMENT) {
                jSONObject.put("show_from", "comment_panel");
            }
            if (qUIModuleBusinessScene == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                jSONObject.put("show_from", "title_toast");
            }
        }
        for (Map.Entry entry : ((LinkedHashMap) LJJIJLIJ()).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLIIL(java.lang.String r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.l
            if (r0 == 0) goto Le0
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Le0
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Le0
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.l
            java.lang.String r6 = "anchor_type"
            java.lang.String r5 = ""
            if (r0 == 0) goto Le8
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto Le8
            java.lang.String r1 = r0.getLogExtra()
            if (r1 == 0) goto Le8
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L34
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L34
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L34
            goto L47
        L34:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com2.sd.an.pu.ext1.sho4"
            java.lang.String r2 = "senadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L47:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Le6
            r4 = r5
        L4e:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r2 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.l
            r3 = 0
            if (r0 == 0) goto Le3
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L5b:
            java.lang.String r0 = "anchor"
            X.12Zc r2 = r2.LJ(r0, r1, r8, r3)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "click_label"
            r2.LIZLLL(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r7.y
            r2.LIZJ(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.l
            if (r0 == 0) goto L79
            java.lang.String r1 = r0.getAuthorUid()
            if (r1 != 0) goto L7a
        L79:
            r1 = r5
        L7a:
            java.lang.String r0 = "author_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.l
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L8f
            java.lang.String r1 = r0.getId()
            if (r1 != 0) goto L90
        L8f:
            r1 = r5
        L90:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.l
            if (r0 == 0) goto La0
            java.lang.String r0 = r0.getGroupId()
            if (r0 == 0) goto La0
            r5 = r0
        La0:
            java.lang.String r0 = "group_id"
            r2.LIZJ(r5, r0)
            r2.LIZJ(r4, r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.l
            if (r0 == 0) goto Le1
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Le1
            int r0 = r0.getStock_type()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lba:
            java.lang.String r0 = "stock_type"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.l
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Ld1
            com.ss.android.ugc.aweme.commercialize.model.AdEventData r0 = r0.getAdEventData()
            if (r0 == 0) goto Ld1
            java.lang.String r3 = r0.getHardtosoft()
        Ld1:
            java.lang.String r0 = "hardtosoft"
            r2.LIZJ(r3, r0)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        Le0:
            return
        Le1:
            r1 = r3
            goto Lba
        Le3:
            r1 = r3
            goto L5b
        Le6:
            if (r4 != 0) goto L4e
        Le8:
            r4 = r5
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor.LJJJLIIL(java.lang.String):void");
    }

    public final void LJJL(C1028840clr c1028840clr) {
        boolean z;
        CharSequence text;
        if (this.x2) {
            return;
        }
        this.x2 = true;
        final int width = 0;
        if (c1028840clr != null && c1028840clr.LIZ() == 3) {
            z = true;
        } else {
            z = false;
        }
        String strLIZLLL = null;
        if (z) {
            QUIModuleBusinessScene qUIModuleBusinessScene = this.v;
            if (qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_LAYER_MASK && qUIModuleBusinessScene != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                if (c1028840clr != null) {
                    strLIZLLL = c1028840clr.LIZLLL();
                }
                LJJJJLL("doubleline_text", strLIZLLL);
                View view = this.V;
                if (view != null) {
                    width = view.getWidth();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0O3t
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        View view2 = this.a.V;
                        if (view2 != null) {
                            int i = width;
                            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = Math.max((int) (i * (1.0f - fFloatValue)), 0);
                            }
                            view2.requestLayout();
                        }
                        ViewGroup viewGroup = this.a.j;
                        if (viewGroup != null) {
                            viewGroup.setAlpha(fFloatValue);
                        }
                    }
                });
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0O3q
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        View view2 = this.a.V;
                        if (view2 != null) {
                            C589700Mxp.LJFF(view2);
                        }
                        ViewGroup viewGroup = this.a.j;
                        if (viewGroup != null) {
                            viewGroup.setAlpha(1.0f);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        View view2 = this.a.V;
                        if (view2 != null) {
                            C589700Mxp.LJFF(view2);
                        }
                        ViewGroup viewGroup = this.a.j;
                        if (viewGroup != null) {
                            viewGroup.setAlpha(1.0f);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        FrameLayout.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        View view2 = this.a.V;
                        if (view2 != null) {
                            view2.setAlpha(0.0f);
                        }
                        ViewGroup viewGroup = this.a.j;
                        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                        ViewGroup.LayoutParams layoutParams3 = null;
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                        } else {
                            marginLayoutParams = null;
                        }
                        if (marginLayoutParams != null) {
                            marginLayoutParams.height = -2;
                            marginLayoutParams.leftMargin = 0;
                            this.a.getClass();
                            marginLayoutParams.setMarginStart(0);
                        }
                        viewGroup.setVisibility(0);
                        viewGroup.setAlpha(0.0f);
                        RemoteImageView remoteImageView = this.a.H0;
                        if (remoteImageView != null) {
                            layoutParams3 = remoteImageView.getLayoutParams();
                        }
                        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                            layoutParams.gravity = 48;
                            layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                    }
                });
                valueAnimatorOfFloat.start();
                return;
            }
            return;
        }
        this.v2 = true;
        ALog.i("ShopFeedsAnchor", "startExchangeCouponAnimation");
        QUIModuleBusinessScene qUIModuleBusinessScene2 = this.v;
        if (qUIModuleBusinessScene2 != QUIModuleBusinessScene.FEED_LAYER_MASK && qUIModuleBusinessScene2 != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
            DmtTextView dmtTextView = this.b1;
            if (dmtTextView != null && (text = dmtTextView.getText()) != null && text.length() != 0) {
                View view2 = this.P0;
                if (view2 != null) {
                    view2.setVisibility(0);
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 17.0f);
                    valueAnimatorOfFloat2.setDuration(300L);
                    valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0O3x
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            LinearLayout.LayoutParams layoutParams;
                            Intrinsics.checkNotNullParameter(it, "it");
                            Object animatedValue = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            float fFloatValue = ((Float) animatedValue).floatValue() / 17.0f;
                            ShopFeedsAnchor shopFeedsAnchor = this.a;
                            ViewGroup viewGroup = shopFeedsAnchor.j;
                            if (viewGroup.getVisibility() != 0) {
                                viewGroup.setVisibility(0);
                            }
                            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                            Context context = shopFeedsAnchor.a.getContext();
                            Object animatedValue2 = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                            layoutParams2.height = (int) UIUtils.sp2px(context, ((Float) animatedValue2).floatValue());
                            ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
                                layoutParams.leftMargin = 0;
                                layoutParams.setMarginStart(0);
                            }
                            viewGroup.setAlpha(fFloatValue);
                            viewGroup.requestLayout();
                            ShopFeedsAnchor shopFeedsAnchor2 = this.a;
                            RemoteImageView remoteImageView = shopFeedsAnchor2.H0;
                            if (remoteImageView != null) {
                                Context context2 = shopFeedsAnchor2.a.getContext();
                                Object animatedValue3 = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                                remoteImageView.setTranslationY(-UIUtils.sp2px(context2, ((Float) animatedValue3).floatValue()));
                            }
                        }
                    });
                    valueAnimatorOfFloat2.start();
                }
            } else {
                ValueAnimator valueAnimatorOfFloat22 = ValueAnimator.ofFloat(0.0f, 17.0f);
                valueAnimatorOfFloat22.setDuration(300L);
                valueAnimatorOfFloat22.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0O3x
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        LinearLayout.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue() / 17.0f;
                        ShopFeedsAnchor shopFeedsAnchor = this.a;
                        ViewGroup viewGroup = shopFeedsAnchor.j;
                        if (viewGroup.getVisibility() != 0) {
                            viewGroup.setVisibility(0);
                        }
                        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                        Context context = shopFeedsAnchor.a.getContext();
                        Object animatedValue2 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        layoutParams2.height = (int) UIUtils.sp2px(context, ((Float) animatedValue2).floatValue());
                        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                        if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
                            layoutParams.leftMargin = 0;
                            layoutParams.setMarginStart(0);
                        }
                        viewGroup.setAlpha(fFloatValue);
                        viewGroup.requestLayout();
                        ShopFeedsAnchor shopFeedsAnchor2 = this.a;
                        RemoteImageView remoteImageView = shopFeedsAnchor2.H0;
                        if (remoteImageView != null) {
                            Context context2 = shopFeedsAnchor2.a.getContext();
                            Object animatedValue3 = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                            remoteImageView.setTranslationY(-UIUtils.sp2px(context2, ((Float) animatedValue3).floatValue()));
                        }
                    }
                });
                valueAnimatorOfFloat22.start();
            }
        }
        LJJJJLI("product_entrance_show_lite_alienation", "");
        LJJ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        SimplePromotion promotion;
        boolean z;
        String authorUid;
        String aid;
        Integer numValueOf;
        String enterMethodValue;
        Long l;
        String str;
        String string;
        AnchorInfo anchorInfo;
        Integer type;
        Long l2;
        ShopAnchorInfoExtra shopAnchorInfoExtra;
        ShopAnchorInfoExtra shopAnchorInfoExtra2;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme = this.l;
        int adType = 0;
        if (aweme != null) {
            LJJJLIIL("anchor_ad_entrance_click");
            if (CommonAdDataBaseUtils.LJJJJJL(this.y) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getStock_type() == 1) {
                Aweme aweme2 = this.l;
                if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ2.getStock_type() == 1) {
                    LJJJLIIL("click");
                    ISendTrackService.LIZ.getClass();
                    C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ2.getClickTrackUrlList(), awemeRawAdLIZIZ2.getCreativeId(), awemeRawAdLIZIZ2.getLogExtra());
                }
            } else {
                C1027220cjF.LIZIZ().logCommerceTag(this.x, aweme, this.y);
            }
        }
        Aweme aweme3 = this.l;
        if (aweme3 != null && (promotion = aweme3.getPromotion()) != null) {
            ShopAnchorInfoExtra shopAnchorInfoExtra3 = this.F;
            if (shopAnchorInfoExtra3 != null && shopAnchorInfoExtra3.LJIIIIZZ() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z || (((shopAnchorInfoExtra = this.F) != null && shopAnchorInfoExtra.LJIIIIZZ() == 3) || ((shopAnchorInfoExtra2 = this.F) != null && shopAnchorInfoExtra2.LJIIIIZZ() == 6))) {
                ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                C1027860ckH c1027860ckH = new C1027860ckH();
                c1027860ckH.LJ = this.y;
                Aweme aweme4 = this.l;
                String string2 = null;
                if (aweme4 != null) {
                    authorUid = aweme4.getAuthorUid();
                } else {
                    authorUid = null;
                }
                c1027860ckH.LJI = authorUid;
                Aweme aweme5 = this.l;
                if (aweme5 != null) {
                    aid = aweme5.getAid();
                } else {
                    aid = null;
                }
                c1027860ckH.LJFF = aid;
                Aweme aweme6 = this.l;
                if (aweme6 != null) {
                    numValueOf = Integer.valueOf(aweme6.getFollowStatus());
                } else {
                    numValueOf = null;
                }
                c1027860ckH.LJIILLIIL = numValueOf;
                c1027860ckH.LJIIJJI = promotion.getPromotionId();
                FeedParam feedParam = this.z;
                if (feedParam != null) {
                    enterMethodValue = feedParam.getEnterMethodValue();
                } else {
                    enterMethodValue = null;
                }
                c1027860ckH.LJJZ = enterMethodValue;
                FeedParam feedParam2 = this.z;
                if (feedParam2 == null || (l2 = feedParam2.drawOrderSearch) == null || l2.longValue() != -1) {
                    FeedParam feedParam3 = this.z;
                    if (feedParam3 != null && (l = feedParam3.drawOrderSearch) != null) {
                        string2 = l.toString();
                    }
                    c1027860ckH.LJJZZI = string2;
                }
                c1027860ckH.LJIIL = Long.valueOf(promotion.getPromotionSource());
                c1027860ckH.LJJII = promotion.getProductId();
                if (C1028830clq.LJ(this.f8671m)) {
                    str = "comment_cart_tag";
                } else {
                    str = "video_cart_tag";
                }
                c1027860ckH.LJJIIJ = str;
                ShopAnchorInfoExtra shopAnchorInfoExtra4 = this.F;
                if (shopAnchorInfoExtra4 != null && shopAnchorInfoExtra4.LJIIIIZZ() == 6) {
                    c1027860ckH.LJJJJI = "mall_search";
                } else {
                    c1027860ckH.LJJJJI = "mall";
                }
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.l);
                if (awemeRawAdLIZIZ3 != null) {
                    adType = awemeRawAdLIZIZ3.getAdType();
                }
                c1027860ckH.LJJJJL = String.valueOf(adType);
                c1027860ckH.LJJLIIIJLJLI = LJJJI();
                c1027860ckH.LJJLIIIJLLLLLLLZ = LJJIZ();
                c1027860ckH.LJJLIIJ = LJJIL();
                HashMap map = new HashMap();
                map.putAll(CoCreatorUtils.LIZ(this.l));
                Aweme aweme7 = this.l;
                if (aweme7 == null || (anchorInfo = aweme7.getAnchorInfo()) == null || (type = anchorInfo.getType()) == null || (string = type.toString()) == null) {
                    string = "";
                }
                map.put("anchor_type", string);
                c1027860ckH.LIZLLL = map;
                iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_click", c1027860ckH);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01a7  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor.onClick(android.view.View):void");
    }

    public static void LJJJJJL(float f, TextView... textViewArr) {
        float fLIZ = FeedUiOptAB.LIZ(f);
        for (TextView textView : textViewArr) {
            if (textView != null) {
                textView.setTextSize(2, fLIZ);
            }
        }
    }

    public static void LJJJJZI(ShopFeedsAnchor shopFeedsAnchor, View view) {
        View view2;
        shopFeedsAnchor.getClass();
        if (view != null) {
            view.setTranslationX(0.0f);
            view.setAlpha(1.0f);
            view.setVisibility(0);
            Object parent = view.getParent();
            if ((parent instanceof View) && (view2 = (View) parent) != null) {
                view2.getLayoutParams().width = -2;
                view2.requestLayout();
            }
        }
    }

    public final void LJJJJLI(String str, String str2) {
        String strLJIILLIIL;
        if (!C015Q.LIZ()) {
            return;
        }
        Aweme aweme = this.l;
        String str3 = this.y;
        JSONObject jSONObject = this.f8671m;
        C1027160cj9 c1027160cj9 = this.G;
        if (c1027160cj9 == null || (strLJIILLIIL = c1027160cj9.LJIILLIIL()) == null) {
            strLJIILLIIL = "";
        }
        C1027780ck9.LIZ(str, aweme, str3, jSONObject, strLJIILLIIL, ProfileManager.VERSION, str2);
    }

    public final void LJJJJLL(String str, String str2) {
        String authorUid;
        String aid;
        Integer numValueOf;
        SimplePromotion promotion;
        C1025740cgr c1025740cgr = new C1025740cgr("product_entrance_show_withpic");
        c1025740cgr.LJ = this.y;
        Aweme aweme = this.l;
        String productId = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1025740cgr.LJFF = authorUid;
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        c1025740cgr.LJI = aid;
        Aweme aweme3 = this.l;
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1025740cgr.LJII = numValueOf;
        Aweme aweme4 = this.l;
        if (aweme4 != null && (promotion = aweme4.getPromotion()) != null) {
            productId = promotion.getProductId();
        }
        c1025740cgr.LJIIIIZZ = productId;
        c1025740cgr.LJIIIZ = str;
        c1025740cgr.LJIIJ = str2;
        c1025740cgr.LJI();
    }

    public final JSONObject LJJIIJZLJL(FeedParam feedParam, Aweme aweme) throws JSONException {
        boolean z;
        if (aweme != null) {
            JSONObject searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(aweme, this.x);
            Map<String, String> mapLIZLLL = C0YR2.LIZLLL(aweme, "product_entrance_click", feedParam.getEventType());
            if (searchParamsFromPipeline != null && !TextUtils.isEmpty(searchParamsFromPipeline.optString("search_id"))) {
                searchParamsFromPipeline = EventTrackingUtils.LIZJ(this.x, aweme, "product_entrance_click");
                try {
                    HashMap map = (HashMap) mapLIZLLL;
                    CharSequence charSequence = (CharSequence) map.get("search_id");
                    boolean z2 = false;
                    if (charSequence != null && charSequence.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        searchParamsFromPipeline.put("search_id", map.get("search_id"));
                    }
                    if (TextUtils.isEmpty(searchParamsFromPipeline.optString("search_result_id"))) {
                        CharSequence charSequence2 = (CharSequence) map.get("search_result_id");
                        if (charSequence2 == null || charSequence2.length() == 0) {
                            z2 = true;
                        }
                        if (!z2) {
                            searchParamsFromPipeline.put("search_result_id", map.get("search_result_id"));
                        }
                    }
                    searchParamsFromPipeline.put("search_method", "video_anchor");
                    return searchParamsFromPipeline;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.ext1.sho4", "con6seapar", "org/json/JSONException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
            return searchParamsFromPipeline;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ(com.ss.android.ugc.aweme.feed.model.Aweme r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor.LJJJJJ(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0220  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(org.json.JSONObject r12, com.ss.android.ugc.aweme.feed.model.Aweme r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor.LJIILLIIL(org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0114 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLZIJ(com.ss.android.ugc.aweme.commerce.model.SimplePromotion r53, java.lang.String r54, boolean r55) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor.LJJJLZIJ(com.ss.android.ugc.aweme.commerce.model.SimplePromotion, java.lang.String, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v78, types: [com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor$cardInfoCallback$1] */
    public ShopFeedsAnchor(ViewGroup parent, Activity activity, String str, FeedParam feedParam, int i, OnShowHeightChangeListener onShowHeightChangeListener, int i2) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.x = activity;
        this.y = str;
        this.z = feedParam;
        this.A = i;
        this.B = onShowHeightChangeListener;
        this.C = i2;
        this.H = (int) UIUtils.dip2Px(parent.getContext(), 260.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t5__res_0x7f0a8427);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.I = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f9047J = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.x8o);
        this.K = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.zxb);
        this.L = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.zhm);
        this.M = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.zhn);
        this.N = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.zhp);
        this.f9048O = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.zhq);
        this.P = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.zhr);
        this.Q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.f___res_0x7f0a2ce3);
        this.R = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.f_a_res_0x7f0a2ce5);
        this.S = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.f___res_0x7f0a2ce4);
        this.T = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.f___res_0x7f0a2ce1);
        this.U = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ir9);
        this.V = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ir5);
        this.W = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ir7);
        this.f9049X = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ir8);
        this.f9050Y = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(parent, 163));
        this.Z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.oo6);
        this.H0 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.m9x);
        this.L0 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.kzu);
        this.P0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ir6);
        this.V0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.f_v);
        this.b1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.pzu);
        this.g1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.al1);
        this.p1 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.kw7);
        this.x1 = "";
        this.C1 = "";
        this.L1 = LazyKt__LazyJVMKt.lazy((ShopFeedsAnchor$liteShoppingCartAnchorHelper$2) new Function0<LiteShoppingCartAnchorHelper>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor$liteShoppingCartAnchorHelper$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LiteShoppingCartAnchorHelper invoke() {
                return new LiteShoppingCartAnchorHelper();
            }
        });
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0cn1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return LIZ(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final boolean LIZ(Message it) {
                SimplePromotion promotion;
                List<UrlModel> elasticImages;
                UrlModel urlModel;
                Intrinsics.checkNotNullParameter(it, "it");
                int i3 = it.what;
                if (i3 != 1) {
                    if (i3 != 2) {
                        return false;
                    }
                    this.a.LJJLI();
                    return true;
                }
                Aweme aweme = this.a.l;
                if (aweme == null || (promotion = aweme.getPromotion()) == null || (elasticImages = promotion.getElasticImages()) == null || (urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) elasticImages)) == null) {
                    return true;
                }
                ECFrescoService eCFrescoService = ECFrescoService.INSTANCE;
                ECUrlModel eCUrlModel = new ECUrlModel();
                eCUrlModel.setUri(urlModel.getUri());
                eCUrlModel.setUrlList(urlModel.getUrlList());
                eCUrlModel.setUrlKey(urlModel.getUrlKey());
                Integer width = urlModel.getWidth();
                Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
                eCUrlModel.setWidth(width.intValue());
                Integer height = urlModel.getHeight();
                Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                eCUrlModel.setHeight(height.intValue());
                eCUrlModel.setSize(urlModel.getSize());
                eCUrlModel.setFileHash(urlModel.getFileHash());
                eCFrescoService.requestImage(eCUrlModel, new EmptyFrescoCallBack());
                return true;
            }
        });
        QmiHandler.setName2(transmitHandler, "ShopFeedsAnchor_<init>_mainHandler");
        this.T1 = transmitHandler;
        this.g2 = true;
        this.H2 = CollectionsKt__CollectionsKt.listOf((Object[]) new KFunction[]{new ShopFeedsAnchor$shopAnchorOverFlowFixers$1(this), new ShopFeedsAnchor$shopAnchorOverFlowFixers$2(this)});
        this.P2 = true;
        this.T2 = new Function1<C1028840clr, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor$cardInfoCallback$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1028840clr c1028840clr) {
                IShoppingAnchorService iShoppingAnchorServiceLIZIZ = this.this$0.LJJJ().LIZIZ();
                if (iShoppingAnchorServiceLIZIZ != null) {
                    iShoppingAnchorServiceLIZIZ.LIZJ();
                }
                IShoppingAnchorService iShoppingAnchorServiceLIZIZ2 = this.this$0.LJJJ().LIZIZ();
                if (iShoppingAnchorServiceLIZIZ2 != null) {
                    iShoppingAnchorServiceLIZIZ2.LJII();
                }
                IShoppingAnchorService iShoppingAnchorServiceLIZIZ3 = this.this$0.LJJJ().LIZIZ();
                if (iShoppingAnchorServiceLIZIZ3 != null) {
                    iShoppingAnchorServiceLIZIZ3.LIZ();
                }
                return Unit.INSTANCE;
            }
        };
    }
}
