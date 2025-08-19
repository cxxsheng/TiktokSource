package com.ss.android.ugc.aweme.interaction.barrage.widget;

import X.AbstractC1347520l3r;
import X.C0XNL;
import X.C0YR2;
import X.C1025120cfr;
import X.C1027220cjF;
import X.C1027860ckH;
import X.C114G;
import X.C1318760kJT;
import X.C1354850lFg;
import X.C16BA;
import X.C16EO;
import X.C16MC;
import X.C1994307ko;
import X.C207688168t;
import X.C562730LvQ;
import X.C930310aCw;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.models.PriceInfo;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class BarrageTagLayout extends AbstractC1347520l3r implements View.OnClickListener, C16MC {
    public static String o = "";
    public Map<Integer, View> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10930m;
    public VideoItemParams n;

    @Override // X.AbstractC1347520l3r
    public final void LIZIZ() {
    }

    @Override // X.AbstractC1347520l3r
    public final void LIZJ(C1318760kJT dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // X.AbstractC1347520l3r
    public int getLayout() {
        return R.layout.__res_0x7f0d1098;
    }

    private final C16BA getPoiBarrageHelper() {
        return (C16BA) this.f10930m.getValue();
    }

    @Override // X.C16MC
    public final void onClose() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        VideoItemParams videoItemParams = this.n;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
            feedPlayerContext.LJJIL(getMAweme());
        }
    }

    private final FeedItemFragmentVM getFeedItemVM() {
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams = this.n;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && !c1025120cfr.isDetached() && c1025120cfr.getActivity() != null) {
            return (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
        }
        return null;
    }

    private final Map<String, String> getProductBtmParams() throws JSONException {
        Fragment fragment;
        JSONObject jSONObject = new JSONObject();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        VideoItemParams videoItemParams = this.n;
        if (videoItemParams != null) {
            fragment = videoItemParams.fragment;
        } else {
            fragment = null;
        }
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams("c70244.d997032", pageFinderVia).entrySet()) {
            jSONObject.putOpt(entry.getKey(), entry.getValue());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(PrefetchConfigKt.toStringMap(jSONObject));
        return linkedHashMap;
    }

    @Override // X.AbstractC1347520l3r
    public final void LIZ(VideoItemParams videoItemParams) {
        super.LIZ(videoItemParams);
        this.n = videoItemParams;
        C114G.LIZIZ.LJI(getMAweme(), Integer.valueOf(getMAwemeFromPage()), getMEventType());
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJFF(this, view);
        } else {
            OperateMonitor.onClick(view, BarrageTagLayout.class.getName());
            LJFF(this, view);
        }
    }

    public static String LJI(Aweme aweme) {
        String extra;
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                String strOptString = new JSONObject(extra).optString("template_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                return strOptString;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.bar2", "gimtem1id", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }
        return "";
    }

    public final View LIZLLL(int i) {
        if (this.l == null) {
            this.l = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.l.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.l.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC1347520l3r, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.bar.w.bar2", "com_ss_android_ugc_aweme_interaction_barrage_widget_BarrageTagLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getMAweme()
            r3 = 0
            if (r0 == 0) goto Ldd
            com.ss.ugc.aweme.AwemeAigcStruct r0 = r0.aigcInfo
            if (r0 == 0) goto Ldd
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getMAweme()
            if (r0 == 0) goto La3
            com.ss.ugc.aweme.AwemeAigcStruct r0 = r0.aigcInfo
            if (r0 == 0) goto La3
            java.lang.String r4 = r0.extra
        L17:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r4)
            if (r0 == 0) goto Ldc
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r4)
            java.lang.String r0 = "lora_resource_type"
            java.lang.String r2 = r1.optString(r0)
            java.lang.String r0 = "lora_ai_ugc_type"
            r6.appendParam(r0, r2)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r4)
            java.lang.String r0 = "resource_type"
            java.lang.String r1 = r1.optString(r0)
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1)
            if (r0 == 0) goto L3f
            r2 = r1
        L3f:
            java.lang.String r0 = "create_format"
            r6.appendParam(r0, r2)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.aicreation.IAICreationService r2 = r0.aiCreationService()
            if (r2 == 0) goto L9e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getMAweme()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.ugc.aweme.AwemeAigcStruct r0 = r0.aigcInfo
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.aigcType
            java.lang.String r0 = r2.getAigcType(r0)
            if (r0 == 0) goto L8c
            int r1 = r0.length()
            if (r1 <= 0) goto L8c
        L6c:
            java.lang.String r1 = "lora_ai"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 != 0) goto L89
            java.lang.String r1 = "lora_ai_ugc"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 != 0) goto L89
            java.lang.String r2 = "album_pic"
        L7e:
            java.lang.String r1 = "aigc_type"
            r6.appendParam(r1, r0)
            java.lang.String r0 = "aigc_create_role_type"
            r6.appendParam(r0, r2)
            goto La6
        L89:
            java.lang.String r2 = "aigc_role"
            goto L7e
        L8c:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getMAweme()
            if (r0 == 0) goto La1
            com.ss.ugc.aweme.AwemeAigcStruct r0 = r0.aigcInfo
            if (r0 == 0) goto La1
            java.lang.String r0 = r0.source
        L98:
            java.lang.String r0 = r2.aigcInfoSourceToAigcType(r0)
            if (r0 != 0) goto L6c
        L9e:
            java.lang.String r0 = ""
            goto L6c
        La1:
            r0 = r3
            goto L98
        La3:
            r4 = r3
            goto L17
        La6:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lc6
            r1.<init>(r4)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r0 = "algorithm_label"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Throwable -> Lc6
            java.lang.Class<com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel> r0 = com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> Lc6
            com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel r0 = (com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel) r0     // Catch: java.lang.Throwable -> Lc6
            if (r0 == 0) goto Lbf
            java.util.Map r3 = r0.getAlgorithmLabelMobData()     // Catch: java.lang.Throwable -> Lc6
        Lbf:
            r6.appendParam(r3)     // Catch: java.lang.Throwable -> Lc6
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> Lc6
            goto Ld9
        Lc6:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.int1.bar.w.bar2"
            java.lang.String r0 = "appendAigcParams"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r6)
        Ld9:
            kotlin.Result.m1869exceptionOrNullimpl(r6)
        Ldc:
            return
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.barrage.widget.BarrageTagLayout.LJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder):void");
    }

    public final void LJIIJ(Aweme aweme) {
        String strLJIL;
        String priceTrackingInfo;
        String promotionId;
        Long lValueOf;
        PriceInfo priceInfoLJFF;
        Activity activity;
        String productId = null;
        if (getMPageType() == 0) {
            strLJIL = C16EO.LJIL(getMPageType(), aweme);
        } else {
            strLJIL = null;
        }
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && activity.getApplication() != null) {
            C562730LvQ c562730LvQ = C1994307ko.b;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            c562730LvQ.getClass();
            C562730LvQ.LIZ(context2).getFromGroupId();
        }
        if (!Intrinsics.areEqual(o, aweme.getAid())) {
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH = new C1027860ckH();
            ShopAnchorInfoExtra shopAnchorInfoExtraLIZ = C930310aCw.LIZ(aweme);
            if (shopAnchorInfoExtraLIZ != null && (priceInfoLJFF = shopAnchorInfoExtraLIZ.LJFF()) != null) {
                priceTrackingInfo = priceInfoLJFF.getPriceTrackingInfo();
            } else {
                priceTrackingInfo = null;
            }
            c1027860ckH.LJLJJI = priceTrackingInfo;
            c1027860ckH.LJI = aweme.getAuthorUid();
            c1027860ckH.LJJIIJ = "comment_cart_tag";
            SimplePromotion promotion = aweme.getPromotion();
            if (promotion != null) {
                promotionId = promotion.getPromotionId();
            } else {
                promotionId = null;
            }
            c1027860ckH.LJIIJJI = promotionId;
            if (aweme.getPromotion() != null) {
                lValueOf = Long.valueOf(r0.getPromotionSource());
            } else {
                lValueOf = null;
            }
            c1027860ckH.LJIIL = lValueOf;
            c1027860ckH.LJ = getMEventType();
            c1027860ckH.LJFF = aweme.getAid();
            c1027860ckH.LJIILLIIL = Integer.valueOf(aweme.getFollowStatus());
            c1027860ckH.LJJ = Long.valueOf(aweme.getFeedCount());
            SimplePromotion promotion2 = aweme.getPromotion();
            if (promotion2 != null) {
                productId = promotion2.getProductId();
            }
            c1027860ckH.LJJII = productId;
            c1027860ckH.LJJI = strLJIL;
            c1027860ckH.LIZIZ = C0YR2.LIZLLL(aweme, "product_entrance_show", getMEventType());
            c1027860ckH.LIZLLL = getProductBtmParams();
            iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show", c1027860ckH);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarrageTagLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new LinkedHashMap();
        this.f10930m = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(205));
    }

    public final void LJII(String str, String str2) {
        Activity activity;
        if (Intrinsics.areEqual(o, str2)) {
            return;
        }
        C207688168t c207688168t = new C207688168t(str);
        Aweme mAweme = getMAweme();
        String mEventType = getMEventType();
        Context context = getContext();
        Context context2 = null;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        c207688168t.LJFF(new C1354850lFg(activity, mAweme, mEventType));
        c207688168t.LJI(getMAweme(), "aweme");
        c207688168t.LJI("personal_homepage", "event_type");
        Context context3 = getContext();
        if (context3 instanceof Activity) {
            context2 = context3;
        }
        c207688168t.LJI(context2, "activity");
        c207688168t.LIZJ();
    }

    public final void LJIIIZ(String str, HashMap map) {
        String aid;
        String aid2;
        String[] customizedPropIds;
        AnchorInfo anchorInfo;
        String authorUid;
        String str2 = o;
        Aweme mAweme = getMAweme();
        String id = null;
        if (mAweme != null) {
            aid = mAweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str2, aid)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", getMEventType());
            Aweme mAweme2 = getMAweme();
            String str3 = "";
            if (mAweme2 == null || (aid2 = mAweme2.getAid()) == null) {
                aid2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid2);
            Aweme mAweme3 = getMAweme();
            if (mAweme3 != null && (authorUid = mAweme3.getAuthorUid()) != null) {
                str3 = authorUid;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str3);
            eventMapBuilderNewBuilder.appendParam("anchor_type", str);
            Aweme mAweme4 = getMAweme();
            if (mAweme4 != null && (anchorInfo = mAweme4.getAnchorInfo()) != null) {
                id = anchorInfo.getId();
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", id);
            if (map != null) {
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
            }
            Aweme mAweme5 = getMAweme();
            if (mAweme5 != null && (customizedPropIds = mAweme5.getCustomizedPropIds()) != null && customizedPropIds.length == 2) {
                eventMapBuilderNewBuilder.appendParam("customized_prop_id", customizedPropIds[1]);
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LJ(eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.barrage.widget.BarrageTagLayout", "com.ss.android.ugc.aweme.interaction.barrage.widget.BarrageTagLayout", "mobTagLayoutShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:232:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0687  */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.16BB] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.interaction.barrage.widget.BarrageTagLayout r34, android.view.View r35) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.barrage.widget.BarrageTagLayout.LJFF(com.ss.android.ugc.aweme.interaction.barrage.widget.BarrageTagLayout, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIIZZ(BarrageTagLayout barrageTagLayout, String str, String str2, String str3, HashMap map, int i) {
        String aid;
        String[] customizedPropIds;
        AnchorInfo anchorInfo;
        String authorUid;
        String id = null;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            map = null;
        }
        barrageTagLayout.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", barrageTagLayout.getMEventType());
        Aweme mAweme = barrageTagLayout.getMAweme();
        String str4 = "";
        if (mAweme == null || (aid = mAweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme mAweme2 = barrageTagLayout.getMAweme();
        if (mAweme2 != null && (authorUid = mAweme2.getAuthorUid()) != null) {
            str4 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str4);
        eventMapBuilderNewBuilder.appendParam("anchor_type", str);
        Aweme mAweme3 = barrageTagLayout.getMAweme();
        if (mAweme3 != null && (anchorInfo = mAweme3.getAnchorInfo()) != null) {
            id = anchorInfo.getId();
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", id);
        eventMapBuilderNewBuilder.appendParam("photo_mv_id", str2);
        if (str3 != null) {
            eventMapBuilderNewBuilder.appendParam("prop_id", str3);
        }
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        Aweme mAweme4 = barrageTagLayout.getMAweme();
        if (mAweme4 != null && (customizedPropIds = mAweme4.getCustomizedPropIds()) != null && customizedPropIds.length == 2) {
            eventMapBuilderNewBuilder.appendParam("customized_prop_id", customizedPropIds[1]);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        barrageTagLayout.LJ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.barrage.widget.BarrageTagLayout", "com.ss.android.ugc.aweme.interaction.barrage.widget.BarrageTagLayout", "mobTagLayoutClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }
}
