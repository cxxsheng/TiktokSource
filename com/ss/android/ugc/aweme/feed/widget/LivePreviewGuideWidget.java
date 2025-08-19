package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC925730a5Y;
import X.C1EWD;
import X.C787810Uoa;
import X.C915890Zpg;
import X.C916910ZrK;
import X.C920120ZwV;
import X.C921650Zyy;
import X.C922100Zzh;
import X.C922180Zzp;
import X.InterfaceC787820Uob;
import X.InterfaceC921980ZzV;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS160S0100000_22;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.coupon.CouponServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdViewTagService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.area.PreviewOperateArea;
import com.ss.android.ugc.aweme.feed.experiments.LiveFeedEntranceAnimationOpt;
import com.ss.android.ugc.aweme.feed.experiments.LiveFeedEntranceAnimationOptV2;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewFluencyOptV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.viewmodel.FeedLiveTreasureViewModel;
import com.ss.android.ugc.aweme.feed.widget.entertip.LiveAutoEnterUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.config.FlavorConfig;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePreviewGuideWidget extends AbstractC925730a5Y implements InterfaceC787820Uob {
    public SimpleDraweeView A;
    public LinearLayout B;
    public ImageView C;
    public ImageView D;
    public FrameLayout o;
    public LottieAnimationView p;
    public ImageView q;
    public DmtTextView r;
    public PreviewOperateArea s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f10160t;
    public ViewGroup u;
    public Aweme v;
    public Room w;
    public AObjectS160S0100000_22 y;
    public FeedLiveTreasureViewModel z;
    public final C922100Zzh x = new C922100Zzh();
    public final int E = UnitUtils.dp2px(30.0d);
    public final int F = UnitUtils.dp2px(32.0d);

    @Override // X.InterfaceC787820Uob
    public final void S1(int i, ConvertPageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewGuideWidget";
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o6h;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C787810Uoa.LJII(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (LivePreviewFluencyOptV2.LIZ()) {
            return R.layout.__res_0x7f0d2237;
        }
        return R.layout.__res_0x7f0d2236;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ci() {
        super.ci();
        if (LiveFeedEntranceAnimationOpt.LIZ()) {
            LottieAnimationView lottieAnimationView = this.p;
            if (lottieAnimationView != null) {
                lottieAnimationView.pauseAnimation();
            }
            if (this.s != null) {
                PreviewOperateArea.LIZJ();
            }
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        LottieAnimationView lottieAnimationView = this.p;
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
        }
        if (this.s != null) {
            PreviewOperateArea.LIZJ();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        LottieAnimationView lottieAnimationView;
        super.onResume();
        if ((!LiveFeedEntranceAnimationOpt.LIZ() || this.j) && (lottieAnimationView = this.p) != null) {
            lottieAnimationView.resumeAnimation();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void bi() {
        super.bi();
        if (LiveFeedEntranceAnimationOpt.LIZ()) {
            LottieAnimationView lottieAnimationView = this.p;
            if (lottieAnimationView != null) {
                lottieAnimationView.resumeAnimation();
            }
            if (this.s != null && !PreviewOperateArea.LIZ() && this.s != null) {
                PreviewOperateArea.LIZIZ();
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        LottieAnimationView lottieAnimationView;
        super.hi();
        C922180Zzp c922180Zzp = this.x.LIZIZ;
        if (c922180Zzp != null) {
            c922180Zzp.onViewHolderUnSelected();
        }
        if (this.s != null) {
            PreviewOperateArea.LIZJ();
        }
        FrameLayout frameLayout = this.o;
        if (frameLayout != null) {
            frameLayout.setTranslationY(0.0f);
        }
        if (((Boolean) LiveFeedEntranceAnimationOptV2.LIZ.getValue()).booleanValue() && (lottieAnimationView = this.p) != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        AObjectS160S0100000_22 aObjectS160S0100000_22;
        super.Yh();
        if (LiveFeedEntranceAnimationOpt.LIZ() && !this.j) {
            LottieAnimationView lottieAnimationView = this.p;
            if (lottieAnimationView != null) {
                lottieAnimationView.pauseAnimation();
            }
            if (this.s != null) {
                PreviewOperateArea.LIZJ();
            }
        } else {
            LottieAnimationView lottieAnimationView2 = this.p;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.playAnimation();
            }
            if (this.s != null && !PreviewOperateArea.LIZ() && this.s != null) {
                PreviewOperateArea.LIZIZ();
            }
        }
        C922180Zzp c922180Zzp = this.x.LIZIZ;
        if (c922180Zzp != null) {
            c922180Zzp.LIZIZ();
        }
        FeedLiveTreasureViewModel feedLiveTreasureViewModel = this.z;
        if (feedLiveTreasureViewModel != null && (aObjectS160S0100000_22 = this.y) != null) {
            feedLiveTreasureViewModel.d.removeObserver(aObjectS160S0100000_22);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ti() {
        /*
            r6 = this;
            com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r6.Eh()
            com.ss.android.ugc.aweme.feed.widget.PreviewReplaceViewModel r1 = com.ss.android.ugc.aweme.feed.widget.PreviewReplaceViewModel.Companion.LIZ(r0)
            r3 = 0
            if (r1 == 0) goto Lae
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.v
            if (r0 == 0) goto Lae
            int r2 = java.lang.System.identityHashCode(r0)
            kotlin.Lazy r0 = r1.d
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r1.get(r0)
            X.07pa r0 = (X.C2023907pa) r0
            if (r0 == 0) goto Lae
            boolean r0 = r0.LIZ
        L29:
            r4 = 0
            if (r0 != 0) goto L8d
            X.0Zzh r5 = r6.x
            X.0Zzp r0 = r5.LIZIZ
            if (r0 == 0) goto L6b
            r0.unBind()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "unbind processor is "
            r1.append(r0)
            X.0Zzp r0 = r5.LIZIZ
            if (r0 == 0) goto L4c
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getCanonicalName()
            if (r0 != 0) goto L4e
        L4c:
            java.lang.String r0 = "undefine"
        L4e:
            r1.append(r0)
            java.lang.String r0 = ", hashcode = "
            r1.append(r0)
            X.0Zzp r0 = r5.LIZIZ
            if (r0 == 0) goto Lac
            int r0 = r0.hashCode()
        L5e:
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 3
            java.lang.String r0 = "LiveEntranceAreaManager"
            X.C1EWD.LIZJ(r1, r0, r2)
        L6b:
            r5.LIZIZ = r4
            r0 = -1
            r5.LIZ = r0
            com.ss.android.ugc.aweme.feed.area.PreviewOperateArea r0 = r6.s
            if (r0 == 0) goto L8d
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L8a
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.value = r0
        L8a:
            r2.getCallResult()
        L8d:
            X.C787810Uoa.LJII(r6)
            X.0a02 r0 = com.ss.android.ugc.aweme.feed.experiments.LiveFeedHWLayerOpt.LIZ()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Lab
            X.0a02 r0 = com.ss.android.ugc.aweme.feed.experiments.LiveFeedHWLayerOpt.LIZ()
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto Lab
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r6.r
            if (r0 == 0) goto Lab
            r0.setLayerType(r3, r4)
        Lab:
            return
        Lac:
            r0 = 0
            goto L5e
        Lae:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewGuideWidget.ti():void");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    public final void ui() {
        Room room = this.w;
        if (room == null) {
            return;
        }
        wi(true);
        ViewGroup viewGroup = this.u;
        if (viewGroup != null) {
            C915890Zpg.LJFF(viewGroup);
        }
        PreviewExposeData previewExposeData = room.exposeData;
        if (previewExposeData != null) {
            FlavorConfig flavorConfig = FlavorConfig.INSTANCE;
            flavorConfig.ensureFlavorSet();
            if (flavorConfig.getFlavor() == 1 && previewExposeData.getPreviewGuide() != null) {
                Eh().ql1().getValue().booleanValue();
                Map<String, String> mobMap = vi();
                if (this.s != null) {
                    boolean z = Eh() instanceof C920120ZwV;
                    Intrinsics.checkNotNullParameter(mobMap, "mobMap");
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                }
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    callScope2.getCallResult().value = Unit.INSTANCE;
                }
                callScope2.getCallResult();
                return;
            }
        }
        PreviewOperateArea previewOperateArea = this.s;
        if (previewOperateArea == null) {
            return;
        }
        C915890Zpg.LIZLLL(previewOperateArea);
    }

    public final Map<String, String> vi() {
        String ownerUserIdString;
        String idStr;
        String requestId;
        String groupId;
        AwemeRawAd awemeRawAdLIZIZ;
        List<String> list;
        PreviewExposeData previewExposeData;
        PreviewGuide previewGuide;
        List<String> rollTips;
        Object orNull;
        PreviewExposeData previewExposeData2;
        PreviewGuide previewGuide2;
        ImageModel icon;
        HashMap map = new HashMap();
        Room room = this.w;
        String str = "";
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        map.put("anchor_id", ownerUserIdString);
        Room room2 = this.w;
        if (room2 == null || (idStr = room2.getIdStr()) == null) {
            idStr = "";
        }
        map.put("room_id", idStr);
        Aweme aweme = this.v;
        if (aweme == null || (requestId = aweme.getRequestId()) == null) {
            requestId = "";
        }
        map.put("request_id", requestId);
        map.put("action_type", "click");
        map.put("enter_from_merge", CommonAdDataBaseUtils.LJJIII(this.v, Eh().j));
        map.put("enter_method", "live_cell");
        map.put("is_from_ad", String.valueOf(CommonAdDataBaseUtils.LJIIIZ(this.v)));
        map.put("search_type", Eh().j);
        Aweme aweme2 = this.v;
        if (aweme2 == null || (groupId = aweme2.getGroupId()) == null) {
            groupId = "";
        }
        map.put("group_id", groupId);
        Aweme aweme3 = this.v;
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            if (creativeIdStr != null) {
                str = creativeIdStr;
            }
            map.put("creative_id", str);
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            if (logExtra == null) {
                logExtra = "{}";
            }
            map.put("log_extra", logExtra);
            Room room3 = this.w;
            if (room3 != null && (previewExposeData2 = room3.exposeData) != null && (previewGuide2 = previewExposeData2.getPreviewGuide()) != null && (icon = previewGuide2.getIcon()) != null) {
                list = icon.mUrls;
            } else {
                list = null;
            }
            if (list != null && !list.isEmpty()) {
                map.put("icon_image", list.get(0));
            }
            Room room4 = this.w;
            if (room4 != null && (previewExposeData = room4.exposeData) != null && (previewGuide = previewExposeData.getPreviewGuide()) != null && (rollTips = previewGuide.getRollTips()) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(rollTips, 0)) != null) {
                map.put("button_text", orNull);
            }
        }
        return map;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        FrameLayout frameLayout;
        LottieAnimationView lottieAnimationView;
        ImageView imageView;
        DmtTextView dmtTextView;
        PreviewOperateArea previewOperateArea;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        SimpleDraweeView simpleDraweeView;
        LinearLayout linearLayout;
        ImageView imageView2;
        super.Wh();
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        ViewGroup viewGroup4 = this.containerView;
        ImageView imageView3 = null;
        if (viewGroup4 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.o05);
        } else {
            frameLayout = null;
        }
        this.o = frameLayout;
        ViewGroup viewGroup5 = this.containerView;
        if (viewGroup5 != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.n_z_res_0x7f0a5f46);
        } else {
            lottieAnimationView = null;
        }
        this.p = lottieAnimationView;
        ViewGroup viewGroup6 = this.containerView;
        if (viewGroup6 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.o_7_res_0x7f0a6616);
        } else {
            imageView = null;
        }
        this.q = imageView;
        ViewGroup viewGroup7 = this.containerView;
        if (viewGroup7 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id._2l__res_0x7f0ab9fa);
        } else {
            dmtTextView = null;
        }
        this.r = dmtTextView;
        ViewGroup viewGroup8 = this.containerView;
        if (viewGroup8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.bao);
        }
        ViewGroup viewGroup9 = this.containerView;
        if (viewGroup9 != null) {
            previewOperateArea = (PreviewOperateArea) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.o8_);
        } else {
            previewOperateArea = null;
        }
        this.s = previewOperateArea;
        ViewGroup viewGroup10 = this.containerView;
        if (viewGroup10 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.o5j);
        } else {
            viewGroup = null;
        }
        this.f10160t = viewGroup;
        ViewGroup viewGroup11 = this.containerView;
        if (viewGroup11 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.o1s);
        } else {
            viewGroup2 = null;
        }
        this.u = viewGroup2;
        ViewGroup viewGroup12 = this.containerView;
        if (viewGroup12 != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.n_1_res_0x7f0a5f48);
        } else {
            simpleDraweeView = null;
        }
        this.A = simpleDraweeView;
        ViewGroup viewGroup13 = this.containerView;
        if (viewGroup13 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup13, R.id.o5i);
        } else {
            linearLayout = null;
        }
        this.B = linearLayout;
        ViewGroup viewGroup14 = this.containerView;
        if (viewGroup14 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup14, R.id.o5n);
        } else {
            imageView2 = null;
        }
        this.C = imageView2;
        ViewGroup viewGroup15 = this.containerView;
        if (viewGroup15 != null) {
            imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup15, R.id.o5m);
        }
        this.D = imageView3;
        this.z = (FeedLiveTreasureViewModel) Nh(FeedLiveTreasureViewModel.class);
        C916910ZrK c916910ZrK = (C916910ZrK) Nh(C916910ZrK.class);
        if (c916910ZrK != null) {
            c916910ZrK.b = this.o;
            c916910ZrK.c = this.x;
        }
        Disposable disposableSubscribe = Eh().ql1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 421), 159));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
        Eh().q.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zzd
            @Override // X.InterfaceC921980ZzV
            public final String tag() {
                return "LivePreviewGuideWidgetProcess";
            }

            @Override // X.InterfaceC921980ZzV
            public final void LIZ(Bundle params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C922100Zzh c922100Zzh = this.LIZ.x;
                c922100Zzh.getClass();
                C922180Zzp c922180Zzp = c922100Zzh.LIZIZ;
                if (c922180Zzp != null) {
                    c922180Zzp.LIZLLL();
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v39, types: [T, kotlin.Unit] */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        Room room;
        PreviewExposeData previewExposeData;
        PreviewGuide previewGuide;
        int iIntValue;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        String canonicalName;
        int iHashCode;
        Aweme aweme;
        PreviewExposeData previewExposeData2;
        PreviewGuide previewGuide2;
        super.gi();
        if (this.s != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        Room room2 = this.w;
        if (((room2 != null && (previewExposeData2 = room2.exposeData) != null && (previewGuide2 = previewExposeData2.getPreviewGuide()) != null && previewGuide2.getType() == 10012) || ((room = this.w) != null && (previewExposeData = room.exposeData) != null && (previewGuide = previewExposeData.getPreviewGuide()) != null && previewGuide.getType() == 10001)) && (aweme = this.v) != null) {
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
            liveLogParamLJFF.LIZ = "homepage_hot";
            liveLogParamLJFF.LIZIZ = "live_cell";
            liveLogParamLJFF.LJ = "click";
            liveLogParamLJFF.LIZJ("icon_name", "gem_task");
            liveLogParamLJFF.LIZJ("icon_position", "feed_liveplay_btn");
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZIZ("livesdk_gem_icon_show", liveLogParamLJFF);
        }
        C922100Zzh c922100Zzh = this.x;
        Integer num = Eh().n;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        C922180Zzp c922180Zzp = c922100Zzh.LIZIZ;
        if (c922180Zzp != null) {
            c922180Zzp.onViewHolderSelected(iIntValue);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewHolderSelected processor is ");
            C922180Zzp c922180Zzp2 = c922100Zzh.LIZIZ;
            if (c922180Zzp2 == null || (canonicalName = c922180Zzp2.getClass().getCanonicalName()) == null) {
                canonicalName = "undefine";
            }
            sb.append(canonicalName);
            sb.append(", hashcode = ");
            C922180Zzp c922180Zzp3 = c922100Zzh.LIZIZ;
            if (c922180Zzp3 != null) {
                iHashCode = c922180Zzp3.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            C1EWD.LIZJ(3, "LiveEntranceAreaManager", StringBuilderCache.release(sb));
        }
        FeedLiveTreasureViewModel feedLiveTreasureViewModel = this.z;
        if (feedLiveTreasureViewModel != null) {
            feedLiveTreasureViewModel.Zk1();
        }
        wi(false);
        if (LiveFeedEntranceAnimationOpt.LIZ() && (lottieAnimationView = this.p) != null && !lottieAnimationView.isAnimating() && (lottieAnimationView2 = this.p) != null) {
            lottieAnimationView2.resumeAnimation();
        }
        DmtTextView dmtTextView = this.r;
        if (dmtTextView != null) {
            AdViewTagService.LIZJ().LIZIZ(dmtTextView, this.v, "feed_live_304", null);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Th(int i) {
        LottieAnimationView lottieAnimationView;
        super.Th(i);
        LottieAnimationView lottieAnimationView2 = this.p;
        if (lottieAnimationView2 != null && lottieAnimationView2.isAnimating() && LivePreviewFluencyOptV2.LIZ() && (lottieAnimationView = this.p) != null) {
            lottieAnimationView.pauseAnimation();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        super.Uh(i);
        C922180Zzp c922180Zzp = this.x.LIZIZ;
        if (c922180Zzp != null) {
            c922180Zzp.onHolderResume();
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.v);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isAdxCoinLiveAd()) {
            wi(false);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        super.Sh(i);
        if (this.s != null) {
            PreviewOperateArea.LIZJ();
        }
        C922180Zzp c922180Zzp = this.x.LIZIZ;
        if (c922180Zzp != null) {
            c922180Zzp.onPause();
        }
        LottieAnimationView lottieAnimationView = this.p;
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
        }
        C922180Zzp c922180Zzp2 = this.x.LIZIZ;
        if (c922180Zzp2 != null) {
            c922180Zzp2.onHolderPause();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Vh(int i) {
        LottieAnimationView lottieAnimationView;
        super.Vh(i);
        LottieAnimationView lottieAnimationView2 = this.p;
        if (lottieAnimationView2 != null && !lottieAnimationView2.isAnimating() && Eh().c && LivePreviewFluencyOptV2.LIZ() && (lottieAnimationView = this.p) != null) {
            lottieAnimationView.resumeAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0182  */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Qh(com.bytedance.android.livesdkapi.depend.model.live.Room r13) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewGuideWidget.Qh(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wi(boolean r19) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewGuideWidget.wi(boolean):void");
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        C920120ZwV c920120ZwV;
        List<String> list = LiveAutoEnterUtils.LIZ;
        Aweme aweme = null;
        if ((vHPreviewContext instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContext) != null) {
            aweme = c920120ZwV.x2;
        }
        return !LiveAutoEnterUtils.LIZLLL(vHPreviewContext, aweme);
    }

    @Override // X.InterfaceC787820Uob
    public final void Gg(int i, long j, ConvertPageType type) {
        AwemeRawAd awemeRawAdLIZIZ;
        String requestId;
        Intrinsics.checkNotNullParameter(type, "type");
        Aweme aweme = this.v;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            Aweme aweme2 = this.v;
            if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
                requestId = "";
            }
            if (StringUtilsKt.isNonNullOrEmpty(creativeIdStr) && StringUtilsKt.isNonNullOrEmpty(requestId)) {
                CouponServiceImpl.LJ().LIZIZ(creativeIdStr, requestId, "incentive_exchange_feeds", null);
            }
        }
    }
}
