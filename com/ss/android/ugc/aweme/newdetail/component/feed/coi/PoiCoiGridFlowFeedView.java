package com.ss.android.ugc.aweme.newdetail.component.feed.coi;

import X.C0XNL;
import X.C1002310c54;
import X.C160M;
import X.C163O;
import X.C166C;
import X.C166Q;
import X.C167H;
import X.C1696880u9L;
import X.C16DW;
import X.C1909100zfd;
import X.InterfaceC1917140zsb;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.bundle.BundleDSLUtilKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.newdetail.component.feed.video.PoiFeedVideoView;
import com.ss.android.ugc.aweme.poi.coi.model.CoiDisplayInfo;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import com.ss.android.ugc.aweme.poi.model.CollectTextConfig;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import defpackage.v2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS993S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiCoiGridFlowFeedView extends BaseDitoView<C1909100zfd> implements InterfaceC1917140zsb {
    public final RoundedLinearLayout A;
    public final FrameLayout B;
    public final PoiCoiGridLocationView C;
    public final PoiCoiDynamicInfoView D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public PoiBundle H;
    public PoiDetail I;

    /* renamed from: J, reason: collision with root package name */
    public RelationPoiCommonItem f11431J;
    public String K;
    public String L;
    public final int M;
    public final View v;
    public boolean w;
    public int x;
    public Aweme y;
    public boolean z;

    @Override // X.InterfaceC1917140zsb
    public final boolean LJJIIJ() {
        return this.z;
    }

    @Override // X.InterfaceC1917140zsb
    public final boolean LJJIIZI() {
        return this.w;
    }

    @Override // X.InterfaceC1917140zsb
    public Aweme getAweme() {
        return this.y;
    }

    @Override // X.InterfaceC1917140zsb
    public int getStatus() {
        return this.x;
    }

    @Override // X.InterfaceC1917140zsb
    public final void LJJIJ() {
        getMVideoView().LJI();
    }

    @Override // X.InterfaceC1917140zsb
    public int getItemPosition() {
        return getPosition();
    }

    private final PoiCoiImageView getMCoiImgView() {
        return (PoiCoiImageView) this.F.getValue();
    }

    private final PoiFeedVideoView getMVideoView() {
        return (PoiFeedVideoView) this.E.getValue();
    }

    private final View getMask() {
        return (View) this.G.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B.setBackgroundResource(R.drawable.__res_0x7f084ce4);
    }

    @Override // X.InterfaceC1917140zsb
    public Rect getLocation() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], getWidth() + i, iArr[1] + getHeight());
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        String str = this.K;
        if (str != null) {
            C167H.LJFF(str);
        }
        String str2 = this.L;
        if (str2 != null) {
            C167H.LJFF(str2);
        }
        EventBusWrapper.unregister(this);
        getMVideoView().LJI();
    }

    @Override // X.InterfaceC1917140zsb
    public final void LJ() {
        RelationPoiCommonItem relationPoiCommonItem = this.f11431J;
        if (relationPoiCommonItem != null && relationPoiCommonItem.getCardType() == RelationPoiCommonItem.CardType.CARD_TYPE_VIDEO.getType()) {
            p shareInfo = getMVideoView().getShareInfo();
            if (shareInfo != null) {
                shareInfo.LJIIIIZZ("");
                return;
            }
            return;
        }
        RelationPoiCommonItem relationPoiCommonItem2 = this.f11431J;
        if (relationPoiCommonItem2 == null || relationPoiCommonItem2.getCardType() != RelationPoiCommonItem.CardType.CARD_TYPE_IMG.getType()) {
            return;
        }
        getMCoiImgView().LJIIL();
    }

    @Override // X.InterfaceC1917140zsb
    public Rect getPlayerLocation() {
        RelationPoiCommonItem relationPoiCommonItem = this.f11431J;
        if (relationPoiCommonItem != null && relationPoiCommonItem.getCardType() == RelationPoiCommonItem.CardType.CARD_TYPE_VIDEO.getType()) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.B, iArr);
            int i = iArr[0];
            return new Rect(i, iArr[1], this.B.getWidth() + i, iArr[1] + this.B.getHeight());
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        HashSet hashSet;
        RelationPoiCommonItem relationPoiCommonItem;
        super.onAttachedToWindow();
        Object obj = getDitoViewModel().z.get("coi_mob_set");
        if ((obj instanceof HashSet) && (hashSet = (HashSet) obj) != null && (relationPoiCommonItem = this.f11431J) != null && !CollectionsKt___CollectionsKt.contains(hashSet, relationPoiCommonItem)) {
            RelationPoiCommonItem relationPoiCommonItem2 = this.f11431J;
            Intrinsics.checkNotNull(relationPoiCommonItem2);
            hashSet.add(relationPoiCommonItem2);
            EventMapBuilder eventMapBuilderLIZ = C166C.LIZ(getPosition() + 1, this.f11431J, this.H);
            eventMapBuilderLIZ.appendParam("coi_style", "double");
            Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("poi_coi_card_show", mapBuilder);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        super.onCreate();
        this.K = C167H.LIZLLL(new HashMap());
        this.L = C167H.LIZLLL(new HashMap());
        Object obj = getDitoViewModel().z.get("poi_bundle");
        PoiDetail poiDetail = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.H = poiBundle;
        Object obj2 = getDitoViewModel().z.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        }
        this.I = poiDetail;
        EventBusWrapper.register(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        addView(this.v);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        RelationPoiCommonItem relationPoiCommonItemLIZJ;
        List<String> locationAnchorInfo;
        boolean z;
        String poiId;
        String str;
        String poiId2;
        Integer coiDisplayAB;
        Integer coiDisplayAB2;
        Integer coiDisplayAB3;
        super.LJJJJI();
        C1909100zfd model = getModel();
        if (model != null && (relationPoiCommonItemLIZJ = model.LIZJ()) != null) {
            this.f11431J = relationPoiCommonItemLIZJ;
            setAweme(relationPoiCommonItemLIZJ.getAweme());
            CoiDisplayInfo displayInfo = relationPoiCommonItemLIZJ.getDisplayInfo();
            if (displayInfo != null && (coiDisplayAB3 = displayInfo.getCoiDisplayAB()) != null && coiDisplayAB3.intValue() == 0) {
                this.A.setRadius(DimensUtilKt.getDp(6));
            } else {
                this.A.setRadius(0);
            }
            int cardType = relationPoiCommonItemLIZJ.getCardType();
            RelationPoiCommonItem.CardType cardType2 = RelationPoiCommonItem.CardType.CARD_TYPE_IMG;
            if (cardType == cardType2.getType()) {
                FrameLayout frameLayout = this.B;
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                layoutParams.height = (int) Math.ceil(this.M * 0.75d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            } else {
                FrameLayout frameLayout2 = this.B;
                ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                layoutParams2.height = (int) Math.ceil(this.M * 1.33d);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams2);
            }
            PoiCoiGridLocationView poiCoiGridLocationView = this.C;
            CoiDisplayInfo displayInfo2 = relationPoiCommonItemLIZJ.getDisplayInfo();
            String poiId3 = null;
            if (displayInfo2 != null) {
                locationAnchorInfo = displayInfo2.getLocationAnchorInfo();
            } else {
                locationAnchorInfo = null;
            }
            poiCoiGridLocationView.setLocationDistance(locationAnchorInfo);
            CoiDisplayInfo displayInfo3 = relationPoiCommonItemLIZJ.getDisplayInfo();
            if (displayInfo3 != null && (coiDisplayAB2 = displayInfo3.getCoiDisplayAB()) != null && coiDisplayAB2.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                this.D.setPadding(DimensUtilKt.getDp(4), DimensUtilKt.getDp(8), DimensUtilKt.getDp(4), DimensUtilKt.getDp(8));
            } else {
                this.D.setPadding(DimensUtilKt.getDp(8), DimensUtilKt.getDp(8), DimensUtilKt.getDp(8), DimensUtilKt.getDp(8));
            }
            this.D.D1(relationPoiCommonItemLIZJ.getDisplayInfo());
            if (relationPoiCommonItemLIZJ.getCardType() == cardType2.getType()) {
                if (this.B.getChildCount() > 0) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.B, 0);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof PoiFeedVideoView) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.B, 0);
                    }
                    if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof PoiCoiImageView)) {
                        this.B.addView(getMCoiImgView(), 0, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else {
                    this.B.addView(getMCoiImgView(), 0, new FrameLayout.LayoutParams(-1, -1));
                }
                CoiDisplayInfo displayInfo4 = relationPoiCommonItemLIZJ.getDisplayInfo();
                if ((displayInfo4 == null || (coiDisplayAB = displayInfo4.getCoiDisplayAB()) == null || coiDisplayAB.intValue() != 0) && !ViewKt.getChildren(this.B).contains(getMask())) {
                    this.B.addView(getMask(), new FrameLayout.LayoutParams(-1, -1));
                }
                Object tag = getMCoiImgView().getTag();
                SimplePoiInfoStruct poiInfo = relationPoiCommonItemLIZJ.getPoiInfo();
                if (poiInfo != null) {
                    poiId2 = poiInfo.getPoiId();
                } else {
                    poiId2 = null;
                }
                if (!Intrinsics.areEqual(tag, poiId2)) {
                    PoiCoiImageView mCoiImgView = getMCoiImgView();
                    SimplePoiInfoStruct poiInfo2 = relationPoiCommonItemLIZJ.getPoiInfo();
                    if (poiInfo2 != null) {
                        poiId3 = poiInfo2.getPoiId();
                    }
                    mCoiImgView.setTag(poiId3);
                    getMCoiImgView().LJI(relationPoiCommonItemLIZJ, "poi_coi_grid_image");
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS18S0200000_4(this, this, 271));
                return;
            }
            if (this.B.getChildCount() > 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.B, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof PoiCoiImageView) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.B, 0);
                }
                if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof PoiFeedVideoView)) {
                    FrameLayout frameLayout3 = this.B;
                    PoiFeedVideoView mVideoView = getMVideoView();
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams3.gravity = 17;
                    frameLayout3.addView(mVideoView, 0, layoutParams3);
                }
            }
            Object tag2 = getMVideoView().getTag();
            SimplePoiInfoStruct poiInfo3 = relationPoiCommonItemLIZJ.getPoiInfo();
            if (poiInfo3 != null) {
                poiId = poiInfo3.getPoiId();
            } else {
                poiId = null;
            }
            if (!Intrinsics.areEqual(tag2, poiId)) {
                PoiFeedVideoView mVideoView2 = getMVideoView();
                SimplePoiInfoStruct poiInfo4 = relationPoiCommonItemLIZJ.getPoiInfo();
                if (poiInfo4 != null) {
                    poiId3 = poiInfo4.getPoiId();
                }
                mVideoView2.setTag(poiId3);
                getMVideoView().setVisibility(8);
                Aweme aweme = relationPoiCommonItemLIZJ.getAweme();
                PoiFeedVideoView mVideoView3 = getMVideoView();
                mVideoView3.setVisibility(0);
                mVideoView3.setOnCoverFinalSet(new ALambdaS873S0100000_42(this, 414));
                mVideoView3.setClickAwemeListener(new ALambdaS477S0200000_4(this, aweme, 96));
                mVideoView3.setUpdateCoverLayoutParams(new ALambdaS993S0100000_4(this, 7));
                mVideoView3.setUpdateTextureViewSize((PoiCoiGridFlowFeedView$bindVideoView$2$4) new Function5<TextureView, Integer, Integer, Float, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.newdetail.component.feed.coi.PoiCoiGridFlowFeedView$bindVideoView$2$4
                    @Override // kotlin.jvm.functions.Function5
                    public /* bridge */ /* synthetic */ Unit invoke(TextureView textureView, Integer num, Integer num2, Float f, Integer num3) {
                        TextureView view = textureView;
                        int iIntValue = num.intValue();
                        num2.intValue();
                        float fFloatValue = f.floatValue();
                        int iIntValue2 = num3.intValue();
                        Intrinsics.checkNotNullParameter(view, "view");
                        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        layoutParams4.width = iIntValue;
                        layoutParams4.height = (int) ((iIntValue2 * iIntValue) / fFloatValue);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams4);
                        view.requestLayout();
                        return Unit.INSTANCE;
                    }
                });
                Map<String, String> mapBuilder = C166C.LIZJ(this.f11431J, this.H, "").builder();
                if (relationPoiCommonItemLIZJ.isRecommendCard()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                mapBuilder.put("is_recommend_card", str);
                mapBuilder.put("tab_name", "coi_video");
                mVideoView3.setVideoPlayMobParams(mapBuilder);
                mVideoView3.LIZ(aweme);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS6S0300000_4(this, this, relationPoiCommonItemLIZJ, 62));
        }
    }

    public void setAweme(Aweme aweme) {
        this.y = aweme;
    }

    @Override // X.InterfaceC1917140zsb
    public void setHalfShown(boolean z) {
        this.w = z;
    }

    @Override // X.InterfaceC1917140zsb
    public void setRandomSelected(boolean z) {
        this.z = z;
    }

    @Override // X.InterfaceC1917140zsb
    public void setStatus(int i) {
        this.x = i;
    }

    @Override // X.InterfaceC1917140zsb
    public final void LJJII(int i) {
        PoiFeedVideoView mVideoView = getMVideoView();
        mVideoView.LJIIJ(mVideoView.a);
    }

    @Override // X.InterfaceC1917140zsb
    public final void LJJIII(int i) {
        PoiFeedVideoView mVideoView = getMVideoView();
        p shareInfo = mVideoView.getShareInfo();
        if (shareInfo != null) {
            shareInfo.LJIIIIZZ("");
        }
        if (i != 0 && i != 1) {
            return;
        }
        mVideoView.LJIIJ(mVideoView.a);
    }

    public final void LJJJLIIL(String str) {
        EventMapBuilder eventMapBuilderLIZ = C166C.LIZ(getPosition() + 1, this.f11431J, this.H);
        eventMapBuilderLIZ.appendParam("click_area", str);
        eventMapBuilderLIZ.appendParam("coi_style", "double");
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_coi_double_card_click", mapBuilder);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.coi2.PoiCoiGridFlowFeedView", "com_ss_android_ugc_aweme_newdetail_component_feed_coi_PoiCoiGridFlowFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJJZI(Aweme aweme, String str) {
        String str2;
        String str3;
        String poiId;
        String backendType;
        String str4;
        String str5;
        String cityCode;
        String str6;
        String str7;
        String str8;
        CollectTextConfig collectTextConfig;
        String str9;
        String str10;
        if (aweme == null) {
            return;
        }
        C1696880u9L.LIZ(aweme);
        MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "coi_last_click_position");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("coi_last_click_position", getPosition());
        mutableLiveDataLJJJJZ.setValue(jSONObject);
        C1909100zfd model = getModel();
        Intrinsics.checkNotNull(model);
        C166Q.LIZJ("poi_coi_page", model);
        C16DW c16dw = new C16DW();
        PoiBundle poiBundle = this.H;
        String str11 = "";
        if (poiBundle == null || (str2 = poiBundle.poiId) == null) {
            str2 = "";
        }
        c16dw.LJ = str2;
        c16dw.LJFF = "click_coi_full_screen_btn";
        PoiBundle poiBundle2 = this.H;
        if (poiBundle2 == null || (str3 = poiBundle2.from) == null) {
            str3 = "";
        }
        c16dw.LJI = str3;
        c16dw.LJIIIIZZ = "poi_page";
        PoiDetail poiDetail = this.I;
        if (poiDetail == null || (poiId = poiDetail.getPoiId()) == null) {
            poiId = "";
        }
        c16dw.LJJIJL = poiId;
        PoiDetail poiDetail2 = this.I;
        String sortId = null;
        if (poiDetail2 != null) {
            backendType = poiDetail2.getBackendType();
        } else {
            backendType = null;
        }
        c16dw.LJJIJLIJ = backendType;
        PoiBundle poiBundle3 = this.H;
        if (poiBundle3 == null || (str4 = poiBundle3.awemeid) == null) {
            str4 = "";
        }
        c16dw.LJIILIIL = str4;
        if (poiBundle3 == null || (str5 = poiBundle3.poiId) == null) {
            str5 = "";
        }
        c16dw.LJIIL = str5;
        String str12 = getDitoViewModel().y.get("dito_trace_session_id");
        if (str12 == null) {
            str12 = "";
        }
        c16dw.LJJLIIIJL = str12;
        PoiDetail poiDetail3 = this.I;
        if (poiDetail3 != null) {
            cityCode = poiDetail3.getCityCode();
        } else {
            cityCode = null;
        }
        if (C160M.LIZJ(cityCode)) {
            str6 = ProfileManager.VERSION;
        } else {
            str6 = "0";
        }
        c16dw.LJJIL = str6;
        PoiBundle poiBundle4 = this.H;
        if (poiBundle4 != null) {
            str7 = poiBundle4.isIntentionPage;
        } else {
            str7 = null;
        }
        c16dw.LJJIJIL = str7;
        c16dw.LJJIJIIJIL = "from_recommend_coi";
        if (poiBundle4 != null) {
            str8 = poiBundle4.enterId;
        } else {
            str8 = null;
        }
        c16dw.LIZIZ = str8;
        PoiFeedParam poiFeedParamLIZIZ = c16dw.LIZIZ();
        PoiBundle poiBundle5 = this.H;
        if (poiBundle5 != null && (str10 = poiBundle5.fromGroupId) != null) {
            poiFeedParamLIZIZ.setFromGroupId(str10);
        }
        PoiDetail poiDetail4 = this.I;
        if (poiDetail4 != null) {
            collectTextConfig = poiDetail4.collectTextConfig;
        } else {
            collectTextConfig = null;
        }
        poiFeedParamLIZIZ.setCollectConfig(collectTextConfig);
        RelationPoiCommonItem relationPoiCommonItem = this.f11431J;
        if (relationPoiCommonItem != null) {
            sortId = relationPoiCommonItem.getSortId();
        }
        poiFeedParamLIZIZ.setSortId(sortId);
        C163O[] c163oArr = new C163O[10];
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        c163oArr[0] = BundleDSLUtilKt.LIZLLL("id", aid);
        c163oArr[1] = BundleDSLUtilKt.LIZIZ(10, "page_type");
        c163oArr[2] = BundleDSLUtilKt.LIZLLL("enter_from", "poi_page");
        c163oArr[3] = BundleDSLUtilKt.LIZLLL("enter_method", "coi_full_screen");
        c163oArr[4] = BundleDSLUtilKt.LIZLLL("video_from", "poi_coi_page");
        c163oArr[5] = BundleDSLUtilKt.LIZLLL("tab_name", "coi_video");
        c163oArr[6] = BundleDSLUtilKt.LIZLLL("refer", "poi_page");
        PoiBundle poiBundle6 = this.H;
        if (poiBundle6 != null && (str9 = poiBundle6.from) != null) {
            str11 = str9;
        }
        c163oArr[7] = BundleDSLUtilKt.LIZLLL("previous_page", str11);
        c163oArr[8] = BundleDSLUtilKt.LIZJ(poiFeedParamLIZIZ);
        c163oArr[9] = BundleDSLUtilKt.LIZIZ(aweme.photosCurPos, "photos_position");
        Bundle bundleLIZ = BundleDSLUtilKt.LIZ(c163oArr);
        LJJJLIIL(str);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//detail");
        smartRouteBuildRoute.withParam(bundleLIZ);
        FrameLayout frameLayout = this.B;
        smartRouteBuildRoute.withBundleAnimation(ActivityOptionsCompat.LIZ(frameLayout, frameLayout.getWidth(), this.B.getHeight()).toBundle());
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCoiGridFlowFeedView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d28cb, this, false);
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(context, 199));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(context, 436));
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(context, 415));
        int screenWidth = ((ScreenUtils.getScreenWidth(context) - DimensUtilKt.getDp(32)) - DimensUtilKt.getDp(8)) / 2;
        this.M = screenWidth;
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (!(layoutParams instanceof FrameLayout.LayoutParams) || (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) == null) ? new FrameLayout.LayoutParams(-1, -2) : layoutParams2;
        layoutParams2.width = screenWidth;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tzx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.A = (RoundedLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tzv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.B = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tzu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.C = (PoiCoiGridLocationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tzw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        PoiCoiDynamicInfoView poiCoiDynamicInfoView = (PoiCoiDynamicInfoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.D = poiCoiDynamicInfoView;
        poiCoiDynamicInfoView.setMinimumHeight((int) Math.ceil(screenWidth * 0.462d));
    }
}
