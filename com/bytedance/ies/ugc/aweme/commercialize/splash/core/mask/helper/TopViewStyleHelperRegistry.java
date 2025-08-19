package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper;

import X.AbstractC21338218Vt;
import X.C01AM;
import X.C21350718aE;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewDoubleSurfaceAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.ugc.aweme.commercialize.splash.view.BDASplashBlingRoundLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ad.splash.core.ui.delegate.SplashAdButtonTouchDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public abstract class TopViewStyleHelperRegistry {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopViewStyleHelperRegistry[] $VALUES;
    public static final TopViewStyleHelperRegistry CARD;
    public static final TopViewStyleHelperRegistry FRAME;
    public static final TopViewStyleHelperRegistry LOKI;
    public static final TopViewStyleHelperRegistry SDK_HANDLER;
    public static final TopViewStyleHelperRegistry TOP_LIVE_DIRECT;
    public static final TopViewStyleHelperRegistry WAVE_BUTTON;

    public TopViewStyleHelperRegistry() {
        throw null;
    }

    public static EnumEntries<TopViewStyleHelperRegistry> getEntries() {
        return $ENTRIES;
    }

    public abstract AbstractC21338218Vt createStyleHelper(ViewGroup viewGroup, Aweme aweme);

    public abstract boolean isAvailable(Aweme aweme);

    public static TopViewStyleHelperRegistry[] values() {
        return (TopViewStyleHelperRegistry[]) $VALUES.clone();
    }

    static {
        TopViewStyleHelperRegistry topViewStyleHelperRegistry = new TopViewStyleHelperRegistry("LOKI", 0) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry.LOKI
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public boolean isAvailable(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return CommonAdDataBaseUtils.LJJJZ(aweme);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public AbstractC21338218Vt createStyleHelper(ViewGroup rootView, Aweme aweme) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return new TopViewLokiStyleHelper();
            }
        };
        LOKI = topViewStyleHelperRegistry;
        TopViewStyleHelperRegistry topViewStyleHelperRegistry2 = new TopViewStyleHelperRegistry("TOP_LIVE_DIRECT", 1) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry.TOP_LIVE_DIRECT
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public boolean isAvailable(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return CommonAdDataBaseUtils.LJJLIIIJLJLI(aweme);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public AbstractC21338218Vt createStyleHelper(ViewGroup rootView, Aweme aweme) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                boolean z = C01AM.LIZ;
                if (C01AM.LIZ) {
                    return new TopViewSdkStyleHelper(aweme);
                }
                return new AbstractC21338218Vt() { // from class: X.18aD
                    public static final /* synthetic */ int LJ = 0;
                    public C2233708iK LIZLLL;

                    @Override // X.AbstractC21338218Vt
                    public final String LIZJ() {
                        return "AwemeLiveDirectStyleHelper";
                    }

                    @Override // X.AbstractC21338218Vt
                    public final int LIZLLL() {
                        return 501;
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [X.08iK, X.18aY] */
                    @Override // X.AbstractC21338218Vt
                    public final void LJI(C18Y5 styleContext) {
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        ?? r0 = new AbstractC21352718aY() { // from class: X.08iK
                            @Override // X.AbstractC21352718aY
                            public final long LIZJ() {
                                return 1000L;
                            }

                            @Override // X.AbstractC21352718aY
                            public final String LJ() {
                                return "TopLiveDirectTransitAnime";
                            }

                            @Override // X.AbstractC21352718aY
                            public final boolean LJFF(C18Y5 styleContext2) {
                                Intrinsics.checkNotNullParameter(styleContext2, "styleContext");
                                return true;
                            }

                            /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
                            @Override // X.AbstractC21352718aY
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final boolean LJIIIIZZ(X.C18Y5 r13) {
                                /*
                                    Method dump skipped, instructions count: 328
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C2233708iK.LJIIIIZZ(X.18Y5):boolean");
                            }
                        };
                        this.LIZLLL = r0;
                        r0.LJIIIZ(styleContext);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r8v0, types: [X.18Zn] */
                    @Override // X.AbstractC21338218Vt
                    public final void LJ(final C18Y5 styleContext) throws Resources.NotFoundException {
                        String backgroundColor;
                        AwemeSplashInfo splashInfo;
                        AwemeSplashInfo.ClickArea clickArea;
                        String sensitivityInfo;
                        C21355518b0 c21355518b0;
                        AwemeSplashInfo splashInfo2;
                        AwemeSplashInfo.ClickArea clickArea2;
                        AwemeSplashInfo.ClickArea.ClickExtraSize clickExtraSize;
                        AwemeRawAd awemeRawAdLIZIZ;
                        AwemeSplashInfo splashInfo3;
                        AwemeSplashInfo.ClickArea clickArea3;
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        AwemeSplashMask root = styleContext.LIZ;
                        Aweme aweme2 = styleContext.LIZIZ;
                        final ?? r8 = new InterfaceC21351218aJ() { // from class: X.18Zn
                            @Override // X.InterfaceC21351218aJ
                            public final void LIZIZ(float f, float f2) {
                                styleContext.LJI.LIZ().LIZ(f, f2, null, null);
                            }

                            @Override // X.InterfaceC21351218aJ
                            public final void LIZJ(float f, float f2, HashMap map, HashMap map2) {
                                String ownerUserIdString;
                                IRoom liveRoom;
                                IRoom liveRoom2;
                                Room room;
                                String strValueOf = "";
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(styleContext.LIZLLL, R.id.p23);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag("toplive_splash");
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.performClick();
                                    C21330818Sx.LIZ(23);
                                } else {
                                    C21330818Sx.LIZ(22);
                                    SplashAdLogger.SHOW.e("AwemeLiveDirectStyleHelper", "feed click view is null");
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                Aweme aweme3 = styleContext.LIZIZ;
                                if (aweme3 == null || aweme3.getLiveRoom() == null || (liveRoom2 = aweme3.getLiveRoom()) == null || (room = AwemeUtilsKt.toRoom(liveRoom2)) == null) {
                                    ownerUserIdString = "";
                                } else {
                                    ownerUserIdString = room.getOwnerUserIdString();
                                    Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                                }
                                linkedHashMap.put("anchor_id", ownerUserIdString);
                                Aweme aweme4 = styleContext.LIZIZ;
                                if (aweme4 != null && aweme4.getLiveRoom() != null && (liveRoom = aweme4.getLiveRoom()) != null) {
                                    strValueOf = String.valueOf(liveRoom.getRoomId());
                                }
                                linkedHashMap.put("room_id", strValueOf);
                                styleContext.LJI.LIZ().LIZJ(f, f2, null, linkedHashMap, null);
                            }
                        };
                        Intrinsics.checkNotNullParameter(root, "root");
                        RelativeLayout clickAreaRoot = C2234108iO.LIZ(root);
                        Intrinsics.checkNotNullParameter(clickAreaRoot, "clickAreaRoot");
                        LayoutInflater.from(clickAreaRoot.getContext()).inflate(R.layout.__res_0x7f0d2104, clickAreaRoot);
                        final BDASplashBlingRoundLayout bDASplashBlingRoundLayout = (BDASplashBlingRoundLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.bpb);
                        if (bDASplashBlingRoundLayout != null) {
                            ViewGroup.LayoutParams layoutParams = bDASplashBlingRoundLayout.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = (int) UIUtils.dip2Px(clickAreaRoot.getContext(), 50.0f);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bDASplashBlingRoundLayout, layoutParams);
                                int iDip2Px = (int) UIUtils.dip2Px(clickAreaRoot.getContext(), 36.0f);
                                bDASplashBlingRoundLayout.setPadding(iDip2Px, 0, iDip2Px, 0);
                            }
                            bDASplashBlingRoundLayout.setBackground(ContextCompat.getDrawable(clickAreaRoot.getContext(), R.drawable.__res_0x7f080d8b));
                        }
                        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.iv5);
                        if (viewGroup != null) {
                            LottieAnimationView lottieAnimationView = new LottieAnimationView(viewGroup.getContext());
                            lottieAnimationView.setId(R.id.n_z_res_0x7f0a5f46);
                            SceneContextHookUtil.setViewInvokePoint(lottieAnimationView, "com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.AwemeLiveDirectStyleHelper.bindLiveDirectStyle()");
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C1501905na.LIZIZ(16), C1501905na.LIZIZ(16));
                            layoutParams2.setMarginEnd(C1501905na.LIZIZ(8));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, layoutParams2);
                            lottieAnimationView.setAnimation("feed_live_volume_icon_lottie.json");
                            lottieAnimationView.setRepeatCount(-1);
                            lottieAnimationView.playAnimation();
                            viewGroup.addView(lottieAnimationView, 0);
                        }
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.n_z_res_0x7f0a5f46);
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.a07);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        }
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._1x2_res_0x7f0ab589);
                        String string = clickAreaRoot.getContext().getResources().getString(R.string.__res_0x7f11148f);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        if (textView != null) {
                            textView.setText(string);
                            textView.setTextSize(20.0f);
                        }
                        final C21355518b0 c21355518b02 = null;
                        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (splashInfo3 = awemeRawAdLIZIZ.getSplashInfo()) != null && (clickArea3 = splashInfo3.getClickArea()) != null) {
                            backgroundColor = clickArea3.getBackgroundColor();
                        } else {
                            backgroundColor = null;
                        }
                        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("button background color is ");
                        sb.append(backgroundColor);
                        splashAdLogger.d("AwemeLiveDirectStyleHelper", StringBuilderCache.release(sb));
                        if (backgroundColor != null) {
                            try {
                                if (backgroundColor.length() != 0) {
                                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor);
                                    if (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor != 0) {
                                        Drawable background = clickAreaRoot.getBackground();
                                        Intrinsics.checkNotNullExpressionValue(background, "getBackground(...)");
                                        if (background instanceof GradientDrawable) {
                                            ((GradientDrawable) background).setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.mas.h.awe89", "bilivdir1sty", "java/lang/Exception", ProfileManager.VERSION);
                                SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("parse button background color error: ");
                                sb2.append(e);
                                splashAdLogger2.d("AwemeLiveDirectStyleHelper", StringBuilderCache.release(sb2));
                            }
                        }
                        if (bDASplashBlingRoundLayout != null) {
                            final Rect rect = new Rect();
                            if (aweme2 != null) {
                                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                                if (awemeRawAdLIZIZ2 != null && (splashInfo2 = awemeRawAdLIZIZ2.getSplashInfo()) != null && (clickArea2 = splashInfo2.getClickArea()) != null && (clickExtraSize = clickArea2.getClickExtraSize()) != null) {
                                    rect.set(clickExtraSize.getLeft(), clickExtraSize.getTop(), clickExtraSize.getRight(), clickExtraSize.getBottom());
                                }
                                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2);
                                if (awemeRawAdLIZIZ3 != null && (splashInfo = awemeRawAdLIZIZ3.getSplashInfo()) != null && (clickArea = splashInfo.getClickArea()) != null && (sensitivityInfo = clickArea.getSensitivityInfo()) != null && sensitivityInfo.length() != 0) {
                                    try {
                                        C21355518b0 c21355518b0LIZ = C21352118aS.LIZ(new JSONObject(sensitivityInfo));
                                        Result.m1866constructorimpl(c21355518b0LIZ);
                                        c21355518b0 = c21355518b0LIZ;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.co.mas.h.awe89", "bilivdir1sty", "java/lang/Throwable", ProfileManager.VERSION);
                                        Object objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                        c21355518b0 = objCreateFailure;
                                    }
                                    if (!Result.m1872isFailureimpl(c21355518b0)) {
                                        c21355518b02 = c21355518b0;
                                    }
                                    c21355518b02 = c21355518b02;
                                }
                            }
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(root, new SplashAdButtonTouchDelegate(bDASplashBlingRoundLayout, rect, c21355518b02) { // from class: X.18aG
                                @Override // com.ss.android.ad.splash.core.ui.delegate.SplashAdButtonTouchDelegate
                                public final void LIZ(float f, float f2) {
                                    r8.LIZJ(f, f2, null, null);
                                }

                                @Override // com.ss.android.ad.splash.core.ui.delegate.SplashAdButtonTouchDelegate
                                public final void LIZIZ(float f, float f2) {
                                    r8.LIZIZ(f, f2);
                                }
                            });
                        }
                        C21330818Sx.LIZ(20);
                    }

                    @Override // X.AbstractC21338218Vt
                    public final void LJII(C18Y5 styleContext, boolean z2) {
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        C2233708iK c2233708iK = this.LIZLLL;
                    }
                };
            }
        };
        TOP_LIVE_DIRECT = topViewStyleHelperRegistry2;
        TopViewStyleHelperRegistry topViewStyleHelperRegistry3 = new TopViewStyleHelperRegistry("CARD", 2) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry.CARD
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public boolean isAvailable(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return CommonAdDataBaseUtils.LJJJJJ(aweme);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public AbstractC21338218Vt createStyleHelper(ViewGroup rootView, Aweme aweme) {
                AwemeSplashInfo splashInfo;
                AwemeSplashInfo.MaterialArea materialArea;
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Map<String, Float> map = CommonAdUtilsKt.LIZ;
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null && (materialArea = splashInfo.getMaterialArea()) != null && materialArea.isCardFallBackStyle()) {
                    return new TopViewCardStyleFallbackHelper(aweme);
                }
                return new TopViewCardStyleHelper(aweme);
            }
        };
        CARD = topViewStyleHelperRegistry3;
        TopViewStyleHelperRegistry topViewStyleHelperRegistry4 = new TopViewStyleHelperRegistry("FRAME", 3) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry.FRAME
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public boolean isAvailable(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return CommonAdDataBaseUtils.LJJJLZIJ(aweme);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public AbstractC21338218Vt createStyleHelper(ViewGroup rootView, Aweme aweme) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (((Boolean) TopViewDoubleSurfaceAB.LIZ.getValue()).booleanValue()) {
                    return new TopViewFrameStyleHelper(aweme);
                }
                return new TopViewFrameStyleFallbackHelper(aweme);
            }
        };
        FRAME = topViewStyleHelperRegistry4;
        TopViewStyleHelperRegistry topViewStyleHelperRegistry5 = new TopViewStyleHelperRegistry("SDK_HANDLER", 4) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry.SDK_HANDLER
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public boolean isAvailable(Aweme aweme) {
                boolean zIsSlideStyle;
                AwemeSplashInfo awemeSplashInfoLJIILLIIL;
                AwemeSplashInfo awemeSplashInfoLJIILLIIL2;
                AwemeSplashInfo awemeSplashInfoLJIILLIIL3;
                AwemeSplashInfo.NewStyleInfo newStyleInfo;
                JSONObject jsonObject;
                AwemeSplashInfo.NewStyleInfo newStyleInfo2;
                AwemeSplashInfo.NewStyleInfo newStyleInfo3;
                AwemeSplashInfo.NewStyleInfo newStyleInfo4;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeSplashInfo awemeSplashInfoLJIILLIIL4 = CommonAdDataBaseUtils.LJIILLIIL(aweme);
                if (awemeSplashInfoLJIILLIIL4 != null && (newStyleInfo4 = awemeSplashInfoLJIILLIIL4.getNewStyleInfo()) != null) {
                    zIsSlideStyle = newStyleInfo4.isSlideStyle();
                } else {
                    zIsSlideStyle = false;
                }
                if (!zIsSlideStyle && (((awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme)) == null || (newStyleInfo3 = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) == null || !newStyleInfo3.isGoodsCardStyle()) && (((awemeSplashInfoLJIILLIIL2 = CommonAdDataBaseUtils.LJIILLIIL(aweme)) == null || (newStyleInfo2 = awemeSplashInfoLJIILLIIL2.getNewStyleInfo()) == null || !newStyleInfo2.isGiftMeetStyle()) && ((awemeSplashInfoLJIILLIIL3 = CommonAdDataBaseUtils.LJIILLIIL(aweme)) == null || (newStyleInfo = awemeSplashInfoLJIILLIIL3.getNewStyleInfo()) == null || (jsonObject = newStyleInfo.getJsonObject()) == null || jsonObject.length() <= 1 || newStyleInfo.getStyle() <= 0)))) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public AbstractC21338218Vt createStyleHelper(ViewGroup rootView, Aweme aweme) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return new TopViewSdkStyleHelper(aweme);
            }
        };
        SDK_HANDLER = topViewStyleHelperRegistry5;
        TopViewStyleHelperRegistry topViewStyleHelperRegistry6 = new TopViewStyleHelperRegistry("WAVE_BUTTON", 5) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry.WAVE_BUTTON
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public boolean isAvailable(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewStyleHelperRegistry
            public AbstractC21338218Vt createStyleHelper(ViewGroup rootView, Aweme aweme) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                boolean z = C01AM.LIZ;
                if (C01AM.LIZ) {
                    return new TopViewSdkStyleHelper(aweme);
                }
                return new C21350718aE();
            }
        };
        WAVE_BUTTON = topViewStyleHelperRegistry6;
        TopViewStyleHelperRegistry[] topViewStyleHelperRegistryArr = {topViewStyleHelperRegistry, topViewStyleHelperRegistry2, topViewStyleHelperRegistry3, topViewStyleHelperRegistry4, topViewStyleHelperRegistry5, topViewStyleHelperRegistry6};
        $VALUES = topViewStyleHelperRegistryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(topViewStyleHelperRegistryArr);
    }

    public static TopViewStyleHelperRegistry valueOf(String str) {
        return (TopViewStyleHelperRegistry) Enum.valueOf(TopViewStyleHelperRegistry.class, str);
    }

    public TopViewStyleHelperRegistry(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
