package com.ss.android.ugc.aweme.newdetail.component.feed.ugc;

import X.C041T;
import X.C0HHR;
import X.C0T9N;
import X.C0XNL;
import X.C1001050c32;
import X.C1002310c54;
import X.C1015880cQx;
import X.C1279410jI0;
import X.C16FB;
import X.C16FC;
import X.C16FD;
import X.C16FK;
import X.C16FU;
import X.C16FW;
import X.C1909120zff;
import X.C1909360zg3;
import X.C1910320zhb;
import X.C1914650zoa;
import X.C2320308wI;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.CommentTabUgcFlowFeedView;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiDiggBuryCountView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.TagRateAggInfo;
import com.ss.android.ugc.aweme.poi.model.feed.PoiSimpleUserStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItemType;
import com.ss.android.ugc.aweme.poi.model.feed.RateTag;
import com.ss.android.ugc.aweme.poi.model.feed.RateTagBreakMode;
import com.ss.android.ugc.aweme.poi.model.feed.UserInfo;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.PoiUgcRateDecorateView;
import com.ss.android.ugc.aweme.poi.ugc.model.OperationType;
import com.ss.android.ugc.aweme.poi.ugc.ui.RateContentView;
import com.ss.android.ugc.aweme.poi.ugc.ui.RatePhotosView;
import com.ss.android.ugc.aweme.poi.ugc.util.PoiUgcCommentMobHelper;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS1026S0100000_42;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommentTabUgcFlowFeedView extends BaseDitoView<C1909120zff> {
    public final C16FB A;
    public Map<Integer, View> v;
    public PoiBundle w;
    public PoiDetail x;
    public C1909360zg3 y;
    public final Lazy z;

    private final List<RateTag> getScorePrefixTags() {
        return (List) this.z.getValue();
    }

    private final C16FC getUgcMobInfoManager() {
        return (C16FC) getDitoViewModel().z.get("ugc_mob_info_manager");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        CopyOnWriteArrayList<C16FU> copyOnWriteArrayList = C16FK.LIZ;
        C16FB listener = this.A;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C16FK.LIZ.remove(listener);
    }

    private final Set<String> getUniqueIdSet() {
        Set<String> set;
        Object obj = getDitoViewModel().z.get("uniqueIdSet");
        if (!TypeIntrinsics.isMutableSet(obj) || (set = (Set) obj) == null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            getDitoViewModel().z.put("uniqueIdSet", linkedHashSet);
            return linkedHashSet;
        }
        return set;
    }

    public final boolean LJJLIIIJILLIZJL() {
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        CommentColorMode commentColorModeLLIL = commentServiceLLLL.LLIL((FragmentActivity) context);
        if (commentColorModeLLIL == null) {
            commentColorModeLLIL = CommentColorMode.MODE_LIGHT;
        }
        if (commentColorModeLLIL == CommentColorMode.MODE_DARK) {
            return true;
        }
        return false;
    }

    public final void LJJL() throws JSONException {
        getDitoViewModel().g.LJJZ().setValue(getModel());
        MutableLiveData mutableLiveDataLJJJJZ = getDitoViewModel().g.LJJJJZ(1, "event_update_ugc_tag");
        JSONObject jSONObject = new JSONObject();
        Object obj = getDitoViewModel().z.get("selected_impression");
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        jSONObject.put("data", obj);
        mutableLiveDataLJJJJZ.setValue(jSONObject);
        for (C1910320zhb c1910320zhb : ((LinkedHashMap) getDitoViewModel().F).values()) {
            ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(this, 603);
            c1910320zhb.getClass();
            C1910320zhb.LJIJJ(aLambdaS888S0100000_4, c1910320zhb);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        C1909360zg3 c1909360zg3;
        super.onCreate();
        if (!getDitoViewModel().z.contains("poi_ugc_sub_score_opt_experiment")) {
            C1909360zg3 c1909360zg32 = new C1909360zg3();
            c1909360zg32.LIZLLL((C1910320zhb) ((LinkedHashMap) getDitoViewModel().q).get("ugc_feeds"));
            getDitoViewModel().z.put("poi_ugc_sub_score_opt_experiment", c1909360zg32);
            this.y = c1909360zg32;
        } else {
            Object obj = getDitoViewModel().z.get("poi_ugc_sub_score_opt_experiment");
            if (obj instanceof C1909360zg3) {
                c1909360zg3 = (C1909360zg3) obj;
            } else {
                c1909360zg3 = null;
            }
            this.y = c1909360zg3;
        }
        addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d28cd, this, false));
        EventBusWrapper.register(this);
        CopyOnWriteArrayList<C16FU> copyOnWriteArrayList = C16FK.LIZ;
        C16FB listener = this.A;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C16FK.LIZ.add(listener);
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        CommentColorMode commentColorModeLLIL = commentServiceLLLL.LLIL((FragmentActivity) context);
        if (commentColorModeLLIL == null) {
            commentColorModeLLIL = CommentColorMode.MODE_LIGHT;
        }
        View viewLJJJJZI = LJJJJZI(R.id.bk__res_0x7f0a0ea6);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        viewLJJJJZI.setBackgroundColor(CommentColorUtil.LIZ(context2, R.color.__res_0x7f060004, commentColorModeLLIL));
        PoiUgcUserInfoView poiUgcUserInfoView = (PoiUgcUserInfoView) LJJJJZI(R.id.zv7);
        if (poiUgcUserInfoView != null) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            int iLIZ = CommentColorUtil.LIZ(context3, R.color.__res_0x7f060187, commentColorModeLLIL);
            poiUgcUserInfoView.g = Integer.valueOf(iLIZ);
            DuxTextView duxTextView = poiUgcUserInfoView.f;
            if (duxTextView != null) {
                duxTextView.setTextColor(iLIZ);
            }
        }
        TextView textView = (TextView) LJJJJZI(R.id.content);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView.setTextColor(CommentColorUtil.LIZ(context4, R.color.TextPrimary, commentColorModeLLIL));
        TextView textView2 = (TextView) LJJJJZI(R.id.u5j);
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        textView2.setTextColor(CommentColorUtil.LIZ(context5, R.color.__res_0x7f060187, commentColorModeLLIL));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJZ() {
        String string;
        boolean z;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        PoiUgcFeedItem poiUgcFeedItemLIZJ3;
        C16FC ugcMobInfoManager;
        PoiUgcFeedItem poiUgcFeedItemLIZJ4;
        Long itemId;
        String string2;
        PoiUgcFeedItem poiUgcFeedItemLIZJ5;
        Long itemId2;
        super.LJJJJZ();
        getDitoViewModel().z.put("isSlideDownReportOpen", Boolean.TRUE);
        Set<String> uniqueIdSet = getUniqueIdSet();
        C1909120zff model = getModel();
        String str = "";
        if (model == null || (poiUgcFeedItemLIZJ5 = model.LIZJ()) == null || (itemId2 = poiUgcFeedItemLIZJ5.getItemId()) == null || (string = itemId2.toString()) == null) {
            string = "";
        }
        if (uniqueIdSet.contains(string)) {
            return;
        }
        Set<String> uniqueIdSet2 = getUniqueIdSet();
        C1909120zff model2 = getModel();
        if (model2 != null && (poiUgcFeedItemLIZJ4 = model2.LIZJ()) != null && (itemId = poiUgcFeedItemLIZJ4.getItemId()) != null && (string2 = itemId.toString()) != null) {
            str = string2;
        }
        uniqueIdSet2.add(str);
        C1909120zff model3 = getModel();
        if (model3 != null && (poiUgcFeedItemLIZJ3 = model3.LIZJ()) != null && (ugcMobInfoManager = getUgcMobInfoManager()) != null) {
            ugcMobInfoManager.LIZ(poiUgcFeedItemLIZJ3);
        }
        PoiUgcFeedItem poiUgcFeedItemLIZJ6 = null;
        C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(AFLambdaS401S0000000_42.get$arr$(75));
        C1909120zff model4 = getModel();
        if (model4 != null && (poiUgcFeedItemLIZJ2 = model4.LIZJ()) != null && poiUgcFeedItemLIZJ2.getItemType() == PoiUgcFeedItemType.POI_TAG_RATE.getValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c9108.d");
            C1909120zff model5 = getModel();
            if (model5 != null) {
                poiUgcFeedItemLIZJ = model5.LIZJ();
            } else {
                poiUgcFeedItemLIZJ = null;
            }
            sb.append(LJJLIIIIJ(poiUgcFeedItemLIZJ));
            sb.append("_content");
            C1015880cQx.LIZ(c1015880cQxLIZIZ, this, StringBuilderCache.release(sb), false, false, 24);
            Map<String, String> mapBuilder = LJJJZ().builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1015880cQxLIZIZ.LJ("show_poi_comment_content", mapBuilder);
        } else {
            Map<String, String> mapBuilder2 = LJJJZ().builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            c1015880cQxLIZIZ.LIZLLL("show_poi_comment_content_other", mapBuilder2);
        }
        C1909120zff model6 = getModel();
        if (model6 != null) {
            poiUgcFeedItemLIZJ6 = model6.LIZJ();
        }
        Integer numLJJLIIIIJ = LJJLIIIIJ(poiUgcFeedItemLIZJ6);
        if (numLJJLIIIIJ != null && numLJJLIIIIJ.intValue() == 4) {
            getDataCenter().LJJJJZ(1, "ugc_comment_intent_action").setValue(new JSONObject());
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        int iIntValue;
        boolean z;
        boolean zBooleanValue;
        String publishedTime;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Boolean bool;
        List<RateTag> scoreTags;
        super.LJJJJI();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        TagRateAggInfo tagRateAggInfo = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.w = poiBundle;
        Object obj2 = getDitoViewModel().z.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.x = poiDetail;
        C1909120zff model = getModel();
        if (model != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
            C1909120zff model2 = getModel();
            if (model2 != null) {
                poiUgcFeedItemLIZJ2 = model2.LIZJ();
            } else {
                poiUgcFeedItemLIZJ2 = null;
            }
            Integer numLJJLIIIIJ = LJJLIIIIJ(poiUgcFeedItemLIZJ2);
            boolean z2 = false;
            if (numLJJLIIIIJ != null) {
                iIntValue = numLJJLIIIIJ.intValue();
            } else {
                iIntValue = 0;
            }
            LJJJLZIJ(poiUgcFeedItemLIZJ);
            boolean zLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
            C1909360zg3 c1909360zg3 = this.y;
            if (c1909360zg3 != null && c1909360zg3.LIZJ == 0) {
                z = true;
            } else {
                z = false;
            }
            boolean z3 = !z;
            PoiUgcCellTagView poiUgcCellTagView = (PoiUgcCellTagView) LJJJJZI(R.id.t_6_res_0x7f0a8539);
            if (poiUgcCellTagView != null) {
                ArrayList arrayList = new ArrayList();
                List<RateTag> contentTags = poiUgcFeedItemLIZJ.getContentTags();
                if (contentTags == null) {
                    contentTags = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(contentTags);
                if ((!arrayList.isEmpty()) && (((scoreTags = poiUgcFeedItemLIZJ.getScoreTags()) == null || scoreTags.isEmpty()) && z3)) {
                    arrayList.addAll(0, getScorePrefixTags());
                }
                Map<String, String> mapBuilder = LJJJZ().builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                poiUgcCellTagView.LIZLLL(arrayList, mapBuilder, zLJJLIIIJILLIZJL);
            }
            PoiUgcCellTagView poiUgcCellTagView2 = (PoiUgcCellTagView) LJJJJZI(R.id.t_5_res_0x7f0a8538);
            if (poiUgcCellTagView2 != null) {
                ArrayList arrayList2 = new ArrayList();
                List<RateTag> scoreTags2 = poiUgcFeedItemLIZJ.getScoreTags();
                if (scoreTags2 == null) {
                    scoreTags2 = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList2.addAll(scoreTags2);
                if ((!arrayList2.isEmpty()) && z3) {
                    arrayList2.addAll(0, getScorePrefixTags());
                }
                Map<String, String> mapBuilder2 = LJJJZ().builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                poiUgcCellTagView2.LIZLLL(arrayList2, mapBuilder2, zLJJLIIIJILLIZJL);
            }
            Object obj3 = getDitoViewModel().z.get("show_rate_grade");
            if ((obj3 instanceof Boolean) && (bool = (Boolean) obj3) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                View viewLJJJJZI = LJJJJZI(R.id.content);
                ViewGroup.LayoutParams layoutParams = viewLJJJJZI.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = DimensUtilKt.getDp(8);
                    }
                } else {
                    marginLayoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJJJZI, marginLayoutParams);
            }
            RateContentView rateContentView = (RateContentView) LJJJJZI(R.id.content);
            Map<String, String> mapBuilder3 = LJJJZ().builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder3, "builder(...)");
            rateContentView.getClass();
            rateContentView.r = mapBuilder3;
            rateContentView.s = Integer.valueOf(iIntValue);
            rateContentView.LJJIII(poiUgcFeedItemLIZJ);
            RatePhotosView ratePhotosView = (RatePhotosView) LJJJJZI(R.id.s_u_res_0x7f0a7f17);
            ratePhotosView.setMarginScreenLeft(DimensUtilKt.getDp(60));
            ratePhotosView.setMarginScreenRight(DimensUtilKt.getDp(16));
            ratePhotosView.setItemSpace(DimensUtilKt.getDp(4));
            PoiBundle poiBundle2 = this.w;
            PoiDetail poiDetail2 = this.x;
            EventMapBuilder eventMapBuilderLJJJZ = LJJJZ();
            eventMapBuilderLJJJZ.appendParam("if_dislike_exist", 0);
            Map<String, String> mapBuilder4 = eventMapBuilderLJJJZ.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder4, "builder(...)");
            getDitoViewModel().y.get("dito_trace_session_id");
            ALambdaS1026S0100000_42 aLambdaS1026S0100000_42 = new ALambdaS1026S0100000_42(this, 11);
            C1909360zg3 c1909360zg32 = this.y;
            if (c1909360zg32 != null && c1909360zg32.LIZJ == 0) {
                z2 = true;
            }
            ratePhotosView.LIZIZ(poiUgcFeedItemLIZJ, poiBundle2, poiDetail2, null, mapBuilder4, iIntValue, aLambdaS1026S0100000_42, !z2, c1909360zg32);
            ((TextView) LJJJJZI(R.id.u5j)).setText("");
            if (C041T.LIZ(poiUgcFeedItemLIZJ.getPublishedTime()) || C041T.LIZ(poiUgcFeedItemLIZJ.getResidentLocation())) {
                if (C041T.LIZ(poiUgcFeedItemLIZJ.getResidentLocation())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(poiUgcFeedItemLIZJ.getPublishedTime());
                    sb.append((char) 183);
                    sb.append(poiUgcFeedItemLIZJ.getResidentLocation());
                    publishedTime = StringBuilderCache.release(sb);
                } else {
                    publishedTime = poiUgcFeedItemLIZJ.getPublishedTime();
                }
                ((TextView) LJJJJZI(R.id.u5j)).setText(publishedTime);
            }
            LJJJLL(poiUgcFeedItemLIZJ, iIntValue, null);
            LJJJLIIL(poiUgcFeedItemLIZJ, null);
        }
        Object obj4 = getDitoViewModel().z.get("key_tag_rate_agg_info");
        if (obj4 instanceof TagRateAggInfo) {
            tagRateAggInfo = (TagRateAggInfo) obj4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS18S0200000_4(this, tagRateAggInfo, 272));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final EventMapBuilder LJJJZ() {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        int iIntValue;
        String str;
        String str2;
        String uid;
        String aid;
        Long itemId;
        boolean z;
        String str3;
        String str4;
        String str5;
        HashMap map;
        String mobParams;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        PoiUgcFeedItem poiUgcFeedItemLIZJ3;
        String str6;
        int length;
        int size;
        PoiUgcFeedItem poiUgcFeedItemLIZJ4;
        String str7;
        PoiUgcFeedItem poiUgcFeedItemLIZJ5;
        String strOptString;
        PoiUgcFeedItem poiUgcFeedItemLIZJ6;
        PoiUgcFeedItem poiUgcFeedItemLIZJ7;
        List<UrlModel> images;
        PoiUgcFeedItem poiUgcFeedItemLIZJ8;
        String content;
        PoiUgcFeedItem poiUgcFeedItemLIZJ9;
        String content2;
        PoiUgcFeedItem poiUgcFeedItemLIZJ10;
        List<UrlModel> images2;
        PoiUgcFeedItem poiUgcFeedItemLIZJ11;
        PoiUgcFeedItem poiUgcFeedItemLIZJ12;
        PoiUgcFeedItem poiUgcFeedItemLIZJ13;
        PoiUgcFeedItem poiUgcFeedItemLIZJ14;
        PoiUgcFeedItem poiUgcFeedItemLIZJ15;
        Aweme awemeInfo;
        PoiUgcFeedItem poiUgcFeedItemLIZJ16;
        UserInfo userInfo;
        PoiSimpleUserStruct basicInfo;
        C1909120zff model = getModel();
        HashMap<String, String> map2 = null;
        if (model != null) {
            poiUgcFeedItemLIZJ = model.LIZJ();
        } else {
            poiUgcFeedItemLIZJ = null;
        }
        Integer numLJJLIIIIJ = LJJLIIIIJ(poiUgcFeedItemLIZJ);
        if (numLJJLIIIIJ != null) {
            iIntValue = numLJJLIIIIJ.intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue + 1;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiBundle poiBundle = this.w;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str);
        PoiBundle poiBundle2 = this.w;
        if (poiBundle2 != null) {
            str2 = poiBundle2.awemeid;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", str2);
        C1909120zff model2 = getModel();
        if (model2 != null && (poiUgcFeedItemLIZJ16 = model2.LIZJ()) != null && (userInfo = poiUgcFeedItemLIZJ16.getUserInfo()) != null && (basicInfo = userInfo.getBasicInfo()) != null) {
            uid = basicInfo.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("rate_author_id", uid);
        C1909120zff model3 = getModel();
        if (model3 != null && (poiUgcFeedItemLIZJ15 = model3.LIZJ()) != null && (awemeInfo = poiUgcFeedItemLIZJ15.getAwemeInfo()) != null) {
            aid = awemeInfo.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        C1909120zff model4 = getModel();
        if (model4 != null && (poiUgcFeedItemLIZJ14 = model4.LIZJ()) != null) {
            itemId = poiUgcFeedItemLIZJ14.getItemId();
        } else {
            itemId = null;
        }
        eventMapBuilderNewBuilder.appendParam("rate_id", String.valueOf(itemId));
        eventMapBuilderNewBuilder.appendParam("order", i);
        C1909120zff model5 = getModel();
        if (model5 != null && (poiUgcFeedItemLIZJ13 = model5.LIZJ()) != null && poiUgcFeedItemLIZJ13.isAnonymous()) {
            z = true;
        } else {
            z = false;
        }
        String str8 = "0";
        if (z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("if_public", str3);
        C1909120zff model6 = getModel();
        if (model6 == null || (poiUgcFeedItemLIZJ12 = model6.LIZJ()) == null || !poiUgcFeedItemLIZJ12.getCanDelete()) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_self_comment", str4);
        C1909120zff model7 = getModel();
        if (model7 == null || (poiUgcFeedItemLIZJ11 = model7.LIZJ()) == null || !poiUgcFeedItemLIZJ11.getCanDelete()) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("if_self_comment", str5);
        C1909120zff model8 = getModel();
        if (model8 != null && (poiUgcFeedItemLIZJ3 = model8.LIZJ()) != null && poiUgcFeedItemLIZJ3.getItemType() == PoiUgcFeedItemType.POI_TAG_RATE.getValue()) {
            C1909120zff model9 = getModel();
            if (model9 == null || (poiUgcFeedItemLIZJ10 = model9.LIZJ()) == null || (images2 = poiUgcFeedItemLIZJ10.getImages()) == null || images2.isEmpty()) {
                str6 = "0";
            } else {
                str6 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("has_pic", str6);
            C1909120zff model10 = getModel();
            if (model10 != null && (poiUgcFeedItemLIZJ9 = model10.LIZJ()) != null && (content2 = poiUgcFeedItemLIZJ9.getContent()) != null && content2.length() != 0) {
                str8 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("has_text", str8);
            C1909120zff model11 = getModel();
            if (model11 != null && (poiUgcFeedItemLIZJ8 = model11.LIZJ()) != null && (content = poiUgcFeedItemLIZJ8.getContent()) != null) {
                length = content.length();
            } else {
                length = 0;
            }
            eventMapBuilderNewBuilder.appendParam("text_length", length);
            C1909120zff model12 = getModel();
            if (model12 != null && (poiUgcFeedItemLIZJ7 = model12.LIZJ()) != null && (images = poiUgcFeedItemLIZJ7.getImages()) != null) {
                size = images.size();
            } else {
                size = 0;
            }
            eventMapBuilderNewBuilder.appendParam("pic_cnt", size);
            C1909120zff model13 = getModel();
            if (model13 != null) {
                poiUgcFeedItemLIZJ4 = model13.LIZJ();
            } else {
                poiUgcFeedItemLIZJ4 = null;
            }
            eventMapBuilderNewBuilder.appendParam("if_valid_comment", PoiUgcCommentMobHelper.LIZIZ(poiUgcFeedItemLIZJ4));
            C1909120zff model14 = getModel();
            if (model14 != null && (poiUgcFeedItemLIZJ6 = model14.LIZJ()) != null && poiUgcFeedItemLIZJ6.getHasContentDiggedByRequestUser()) {
                str7 = "already_like";
            } else {
                C1909120zff model15 = getModel();
                if (model15 != null && (poiUgcFeedItemLIZJ5 = model15.LIZJ()) != null && poiUgcFeedItemLIZJ5.getHasContentBuriedByRequestUser()) {
                    str7 = "already_dislike";
                } else {
                    str7 = "no_like_or_dislike";
                }
            }
            eventMapBuilderNewBuilder.appendParam("comment_like_status", str7);
            JSONObject jSONObject = (JSONObject) getDataCenter().LJJJJZ(1, "live_data_current_tag_impression").getValue();
            if (jSONObject != null) {
                strOptString = jSONObject.optString("text");
            } else {
                strOptString = null;
            }
            eventMapBuilderNewBuilder.appendParam("tag_name", strOptString);
        }
        PoiBundle poiBundle3 = this.w;
        if (poiBundle3 != null) {
            map2 = poiBundle3.ugcMobParams;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
        try {
            C1909120zff model16 = getModel();
            if (model16 == null || (poiUgcFeedItemLIZJ2 = model16.LIZJ()) == null || (mobParams = poiUgcFeedItemLIZJ2.getMobParams()) == null) {
                mobParams = "";
            }
            Map<String, Object> map3 = JsonExtKt.toMap(new JSONObject(mobParams));
            if (!(map3 instanceof HashMap) || (map = (HashMap) map3) == null) {
                map = new HashMap();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.com77", "bucom1ep", "java/lang/Exception", ProfileManager.VERSION);
            map = new HashMap();
        }
        for (Map.Entry entry : map.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public final Integer LJJLIIIIJ(PoiUgcFeedItem poiUgcFeedItem) {
        if (poiUgcFeedItem != null) {
            return poiUgcFeedItem.getOrderIndex();
        }
        return null;
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.com77", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_CommentTabUgcFlowFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void updateUgcItemEvent(C16FD ugcOperation) throws JSONException {
        Long itemId;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        Intrinsics.checkNotNullParameter(ugcOperation, "ugcOperation");
        int i = ugcOperation.LIZ;
        PoiUgcFeedItem poiUgcFeedItem = ugcOperation.LIZIZ;
        C1909120zff model = getModel();
        if (model != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
            itemId = poiUgcFeedItemLIZJ.getItemId();
        } else {
            itemId = null;
        }
        if (Intrinsics.areEqual(itemId, poiUgcFeedItem.getItemId())) {
            if (i == OperationType.DELETE.ordinal()) {
                LJJL();
            } else if (i == OperationType.SET_ANONYMOUS.ordinal()) {
                LJJLIIIJJIZ(poiUgcFeedItem);
            } else {
                OperationType operationType = OperationType.DIGG_RELATED;
                if (i == operationType.ordinal()) {
                    LJJLIIIJLLLLLLLZ(poiUgcFeedItem, operationType);
                } else {
                    OperationType operationType2 = OperationType.BURY_RELATED;
                    if (i == operationType2.ordinal()) {
                        LJJLIIIJLLLLLLLZ(poiUgcFeedItem, operationType2);
                    }
                }
            }
        }
        if (i == OperationType.DIGG_RELATED.ordinal() || i == OperationType.BURY_RELATED.ordinal()) {
            PoiUgcCommentMobHelper.LIZ = Boolean.FALSE;
        }
    }

    public final void LJJJLZIJ(PoiUgcFeedItem poiUgcFeedItem) {
        UrlModel avatar;
        String nickName;
        Object objCreateFailure;
        PoiSimpleUserStruct basicInfo;
        RemoteImageView remoteImageView = (RemoteImageView) LJJJJZI(R.id.avatar);
        UserInfo userInfo = poiUgcFeedItem.getUserInfo();
        if (userInfo != null && (basicInfo = userInfo.getBasicInfo()) != null) {
            avatar = basicInfo.getAvatar();
        } else {
            avatar = null;
        }
        FrescoHelper.LJIIJJI(avatar, remoteImageView);
        View viewLJJJJZI = LJJJJZI(R.id.avatar);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJJJZI, new ACListenerS4S0300000_2(viewLJJJJZI, this, poiUgcFeedItem, NitaOptAB.OPEN_ALL));
        PoiUgcUserInfoView poiUgcUserInfoView = (PoiUgcUserInfoView) LJJJJZI(R.id.zv7);
        if (poiUgcUserInfoView != null) {
            UserInfo userInfo2 = poiUgcFeedItem.getUserInfo();
            Map<String, String> mapBuilder = LJJJZ().builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            boolean zLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
            ALambdaS527S0200000_2 aLambdaS527S0200000_2 = new ALambdaS527S0200000_2(this, poiUgcFeedItem, 46);
            if (userInfo2 != null) {
                poiUgcUserInfoView.setWidthRemaining(poiUgcUserInfoView.getMaxWidth());
                poiUgcUserInfoView.LIZLLL(userInfo2.getUserTags(), mapBuilder, zLJJLIIIJILLIZJL);
                Context context = poiUgcUserInfoView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DuxTextView duxTextView = new DuxTextView(context, null, 0);
                PoiSimpleUserStruct basicInfo2 = userInfo2.getBasicInfo();
                if (basicInfo2 == null || (nickName = basicInfo2.getNickName()) == null) {
                    nickName = "";
                }
                duxTextView.setText(nickName);
                Integer num = poiUgcUserInfoView.g;
                if (num != null) {
                    duxTextView.setTextColor(num.intValue());
                } else {
                    try {
                        CommentService.LIZ.getClass();
                        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                        Context context2 = duxTextView.getContext();
                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        CommentColorMode commentColorModeLLIL = commentServiceLLLL.LLIL((FragmentActivity) context2);
                        if (commentColorModeLLIL == null) {
                            commentColorModeLLIL = CommentColorMode.MODE_LIGHT;
                        }
                        Context context3 = duxTextView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        duxTextView.setTextColor(CommentColorUtil.LIZ(context3, R.color.__res_0x7f060285, commentColorModeLLIL));
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.f.u.poi132", "biusi", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                duxTextView.setTextSize(13.0f);
                duxTextView.setMaxLines(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(duxTextView, aLambdaS527S0200000_2, 832));
                poiUgcUserInfoView.f = duxTextView;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                ViewExtensionFunctionsKt.setMargin(poiUgcUserInfoView, (int) UIUtils.dip2Px(poiUgcUserInfoView.getContext(), 8.0f), 0, (int) UIUtils.dip2Px(poiUgcUserInfoView.getContext(), 8.0f), 0);
                DuxTextView duxTextView2 = poiUgcUserInfoView.f;
                if (duxTextView2 != null) {
                    poiUgcUserInfoView.LIZJ(duxTextView2, duxTextView2.getText().toString(), RateTagBreakMode.BREAK_MODE_END.getMode(), 400);
                }
                if (poiUgcUserInfoView.getChildCount() > 0) {
                    poiUgcUserInfoView.addView(poiUgcUserInfoView.f, 0, layoutParams);
                } else {
                    poiUgcUserInfoView.addView(poiUgcUserInfoView.f, layoutParams);
                }
            }
        }
    }

    public final void LJJLIIIJJIZ(PoiUgcFeedItem poiUgcFeedItem) {
        JsonObject asJsonObject;
        String str;
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        UserInfo userInfo;
        PoiUgcFeedItem poiUgcFeedItemLIZJ3;
        PoiSimpleUserStruct basicInfo;
        UrlModel avatar;
        List<String> urlList;
        DitoNode ditoNode;
        C1279410jI0 data;
        JsonObject jsonObject;
        JsonObject asJsonObject2;
        JsonObject asJsonObject3;
        String nickName;
        String uri;
        PoiSimpleUserStruct basicInfo2;
        UrlModel avatar2;
        PoiSimpleUserStruct basicInfo3;
        DitoNode ditoNode2;
        C1279410jI0 data2;
        JsonObject jsonObject2;
        try {
            C1909120zff model = getModel();
            if (model != null && (ditoNode2 = model.LIZIZ.LIZ) != null && (data2 = ditoNode2.getData()) != null && (jsonObject2 = data2.LIZ) != null) {
                jsonObject2.addProperty("is_anonymous", Boolean.valueOf(poiUgcFeedItem.isAnonymous()));
            }
            C1909120zff model2 = getModel();
            PoiSimpleUserStruct basicInfo4 = null;
            if (model2 != null && (ditoNode = model2.LIZIZ.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonObject2 = jsonObject.getAsJsonObject("user_info")) != null && (asJsonObject3 = asJsonObject2.getAsJsonObject("user_basic_info")) != null) {
                UserInfo userInfo2 = poiUgcFeedItem.getUserInfo();
                if (userInfo2 != null && (basicInfo3 = userInfo2.getBasicInfo()) != null) {
                    nickName = basicInfo3.getNickName();
                } else {
                    nickName = null;
                }
                asJsonObject3.addProperty("nickname", nickName);
                asJsonObject = asJsonObject3.getAsJsonObject("avatar_thumb");
                if (asJsonObject != null) {
                    UserInfo userInfo3 = poiUgcFeedItem.getUserInfo();
                    if (userInfo3 != null && (basicInfo2 = userInfo3.getBasicInfo()) != null && (avatar2 = basicInfo2.getAvatar()) != null) {
                        uri = avatar2.getUri();
                    } else {
                        uri = null;
                    }
                    asJsonObject.addProperty("uri", uri);
                }
            } else {
                asJsonObject = null;
            }
            JsonArray jsonArray = new JsonArray();
            UserInfo userInfo4 = poiUgcFeedItem.getUserInfo();
            if (userInfo4 != null && (basicInfo = userInfo4.getBasicInfo()) != null && (avatar = basicInfo.getAvatar()) != null && (urlList = avatar.getUrlList()) != null) {
                str = urlList.get(0);
            } else {
                str = null;
            }
            jsonArray.add(str);
            if (asJsonObject != null) {
                asJsonObject.add("url_list", jsonArray);
            }
            C1909120zff model3 = getModel();
            if (model3 != null && (poiUgcFeedItemLIZJ3 = model3.LIZJ()) != null) {
                poiUgcFeedItemLIZJ3.setAnonymous(poiUgcFeedItem.isAnonymous());
            }
            C1909120zff model4 = getModel();
            if (model4 != null && (poiUgcFeedItemLIZJ2 = model4.LIZJ()) != null && (userInfo = poiUgcFeedItemLIZJ2.getUserInfo()) != null) {
                UserInfo userInfo5 = poiUgcFeedItem.getUserInfo();
                if (userInfo5 != null) {
                    basicInfo4 = userInfo5.getBasicInfo();
                }
                userInfo.setBasicInfo(basicInfo4);
            }
            C1909120zff model5 = getModel();
            if (model5 != null && (poiUgcFeedItemLIZJ = model5.LIZJ()) != null) {
                LJJJLZIJ(poiUgcFeedItemLIZJ);
            }
            LJJLIIIJLJLI(poiUgcFeedItem);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.com77", "uanosta", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJJLIIIJLJLI(PoiUgcFeedItem poiUgcFeedItem) {
        Object rawData;
        Object rawData2;
        JsonObject asJsonObject;
        PoiSimpleUserStruct basicInfo;
        UrlModel avatar;
        List<String> urlList;
        C1279410jI0 data;
        JsonObject jsonObject;
        JsonObject asJsonObject2;
        JsonObject asJsonObject3;
        String nickName;
        String uri;
        PoiSimpleUserStruct basicInfo2;
        UrlModel avatar2;
        PoiSimpleUserStruct basicInfo3;
        C1279410jI0 data2;
        JsonObject jsonObject2;
        C1279410jI0 data3;
        JsonObject jsonObject3;
        C1279410jI0 data4;
        JsonObject jsonObject4;
        C1279410jI0 data5;
        JsonObject jsonObject5;
        try {
            for (C1910320zhb c1910320zhb : ((LinkedHashMap) getDitoViewModel().F).values()) {
                ArrayList arrayList = new ArrayList();
                AFLambdaS401S0000000_42 aFLambdaS401S0000000_42 = AFLambdaS401S0000000_42.get$arr$(76);
                c1910320zhb.getClass();
                C1910320zhb.LJI(arrayList, aFLambdaS401S0000000_42, c1910320zhb);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1910320zhb c1910320zhb2 = (C1910320zhb) it.next();
                    DitoNode ditoNode = c1910320zhb2.LIZ;
                    String str = null;
                    if (ditoNode != null) {
                        rawData = ditoNode.getRawData();
                    } else {
                        rawData = null;
                    }
                    if (rawData instanceof PoiUgcFeedItem) {
                        DitoNode ditoNode2 = c1910320zhb2.LIZ;
                        if (ditoNode2 != null) {
                            rawData2 = ditoNode2.getRawData();
                        } else {
                            rawData2 = null;
                        }
                        Intrinsics.checkNotNull(rawData2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem");
                        if (Intrinsics.areEqual(((PoiUgcFeedItem) rawData2).getItemId(), poiUgcFeedItem.getItemId())) {
                            DitoNode ditoNode3 = c1910320zhb2.LIZ;
                            if (ditoNode3 != null && (data5 = ditoNode3.getData()) != null && (jsonObject5 = data5.LIZ) != null) {
                                jsonObject5.addProperty("has_content_digged_by_request_user", Boolean.valueOf(poiUgcFeedItem.getHasContentDiggedByRequestUser()));
                            }
                            DitoNode ditoNode4 = c1910320zhb2.LIZ;
                            if (ditoNode4 != null && (data4 = ditoNode4.getData()) != null && (jsonObject4 = data4.LIZ) != null) {
                                jsonObject4.addProperty("has_content_buried_by_request_user", Boolean.valueOf(poiUgcFeedItem.getHasContentBuriedByRequestUser()));
                            }
                            DitoNode ditoNode5 = c1910320zhb2.LIZ;
                            if (ditoNode5 != null && (data3 = ditoNode5.getData()) != null && (jsonObject3 = data3.LIZ) != null) {
                                jsonObject3.addProperty("digged_count", Integer.valueOf(poiUgcFeedItem.getDiggedCount()));
                            }
                            DitoNode ditoNode6 = c1910320zhb2.LIZ;
                            if (ditoNode6 != null && (data2 = ditoNode6.getData()) != null && (jsonObject2 = data2.LIZ) != null) {
                                jsonObject2.addProperty("is_anonymous", Boolean.valueOf(poiUgcFeedItem.isAnonymous()));
                            }
                            DitoNode ditoNode7 = c1910320zhb2.LIZ;
                            if (ditoNode7 != null && (data = ditoNode7.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonObject2 = jsonObject.getAsJsonObject("user_info")) != null && (asJsonObject3 = asJsonObject2.getAsJsonObject("user_basic_info")) != null) {
                                UserInfo userInfo = poiUgcFeedItem.getUserInfo();
                                if (userInfo != null && (basicInfo3 = userInfo.getBasicInfo()) != null) {
                                    nickName = basicInfo3.getNickName();
                                } else {
                                    nickName = null;
                                }
                                asJsonObject3.addProperty("nickname", nickName);
                                asJsonObject = asJsonObject3.getAsJsonObject("avatar_thumb");
                                if (asJsonObject != null) {
                                    UserInfo userInfo2 = poiUgcFeedItem.getUserInfo();
                                    if (userInfo2 != null && (basicInfo2 = userInfo2.getBasicInfo()) != null && (avatar2 = basicInfo2.getAvatar()) != null) {
                                        uri = avatar2.getUri();
                                    } else {
                                        uri = null;
                                    }
                                    asJsonObject.addProperty("uri", uri);
                                }
                            } else {
                                asJsonObject = null;
                            }
                            JsonArray jsonArray = new JsonArray();
                            UserInfo userInfo3 = poiUgcFeedItem.getUserInfo();
                            if (userInfo3 != null && (basicInfo = userInfo3.getBasicInfo()) != null && (avatar = basicInfo.getAvatar()) != null && (urlList = avatar.getUrlList()) != null) {
                                str = urlList.get(0);
                            }
                            jsonArray.add(str);
                            if (asJsonObject != null) {
                                asJsonObject.add("url_list", jsonArray);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.com77", "ucarat", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJJLIIIJ(Context context, PoiUgcFeedItem poiUgcFeedItem) {
        String str = null;
        C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(new ALambdaS926S0100000_42(this, 342));
        Map<String, String> mapBuilder = LJJJZ().builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1015880cQxLIZIZ.LIZJ("click_poi_comment_author_head", mapBuilder);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_head");
        PoiBundle poiBundle = this.w;
        if (poiBundle != null) {
            str = poiBundle.enterId;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str);
        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
        C1002310c54.LIZJ("enter_personal_detail", mapBuilder2);
        if (poiUgcFeedItem.isAnonymous()) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f116aee).show();
            return;
        }
        UserInfo userInfo = poiUgcFeedItem.getUserInfo();
        if (userInfo == null) {
            return;
        }
        SmartRouter.buildRoute(context, userInfo.getRedirectUrl()).open();
    }

    public final void LJJJLIIL(PoiUgcFeedItem poiUgcFeedItem, OperationType operationType) {
        boolean z;
        final int i;
        boolean z2;
        boolean z3;
        Drawable drawable;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Drawable drawable2;
        int i2;
        C1909360zg3 c1909360zg3 = this.y;
        if (c1909360zg3 != null && c1909360zg3.LIZJ == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View viewLJJJJZI = LJJJJZI(R.id.zs6);
            if (viewLJJJJZI != null) {
                viewLJJJJZI.setVisibility(8);
                return;
            }
            return;
        }
        if (operationType != null && operationType != OperationType.BURY_RELATED && operationType != OperationType.DIGG_RELATED) {
            return;
        }
        if (C1914650zoa.LIZ == 2) {
            i = R.string.__res_0x7f1169a3;
        } else {
            i = R.string.__res_0x7f1169a2;
        }
        PoiDiggBuryCountView poiDiggBuryCountView = (PoiDiggBuryCountView) LJJJJZI(R.id.zs6);
        if (poiDiggBuryCountView != null) {
            poiDiggBuryCountView.setVisibility(0);
            String string = poiDiggBuryCountView.getContext().getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            poiDiggBuryCountView.setText(string);
            poiDiggBuryCountView.setShowCount(false);
            poiDiggBuryCountView.setClipChildren(false);
            poiDiggBuryCountView.setClipToPadding(false);
            poiDiggBuryCountView.getIconSwitcher().getCurrentView().setScaleX(1.0f);
            poiDiggBuryCountView.getIconSwitcher().getCurrentView().setScaleY(1.0f);
            if (operationType == OperationType.BURY_RELATED) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (C1914650zoa.LIZIZ()) {
                poiDiggBuryCountView.setUsingIconSwitcher(z2);
            }
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = poiDiggBuryCountView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            CommentColorMode commentColorModeLLIL = commentServiceLLLL.LLIL((FragmentActivity) context);
            if (commentColorModeLLIL == null) {
                commentColorModeLLIL = CommentColorMode.MODE_LIGHT;
            }
            if (commentColorModeLLIL == CommentColorMode.MODE_DARK) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (poiUgcFeedItem.getHasContentBuriedByRequestUser()) {
                if (C1914650zoa.LIZIZ()) {
                    Resources resources = poiDiggBuryCountView.getContext().getResources();
                    if (z3) {
                        i2 = R.drawable.__res_0x7f084d3c;
                    } else {
                        i2 = R.drawable.__res_0x7f084d3b;
                    }
                    drawable2 = ResourcesCompat.getDrawable(resources, i2, null);
                } else {
                    drawable2 = ResourcesCompat.getDrawable(poiDiggBuryCountView.getContext().getResources(), R.drawable.__res_0x7f084d24, null);
                }
                poiDiggBuryCountView.setIcon(drawable2);
            } else {
                if (C1914650zoa.LIZIZ()) {
                    if (z3) {
                        drawable = ResourcesCompat.getDrawable(poiDiggBuryCountView.getContext().getResources(), R.drawable.__res_0x7f084d3f, null);
                    } else {
                        drawable = ResourcesCompat.getDrawable(poiDiggBuryCountView.getContext().getResources(), R.drawable.__res_0x7f084d40, null);
                    }
                } else {
                    drawable = ResourcesCompat.getDrawable(poiDiggBuryCountView.getContext().getResources(), R.drawable.__res_0x7f084d24, null);
                }
                poiDiggBuryCountView.setIcon(drawable);
            }
            poiDiggBuryCountView.setIconSize(DimensUtilKt.getDp(16));
            poiDiggBuryCountView.setTextCountSize(13.0f);
            ViewGroup.LayoutParams layoutParams = poiDiggBuryCountView.getIconIv().getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = DimensUtilKt.getDp(1);
            }
            poiDiggBuryCountView.setShowText(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiDiggBuryCountView, new ACListenerS4S0300000_2(poiDiggBuryCountView, this, poiUgcFeedItem, 125));
        }
        C0HHR.LJ(LJJJJZI(R.id.zs6), new C0T9N() { // from class: X.05Io
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
                info.setContentDescription(this.LIZ.getContext().getString(i));
            }
        });
    }

    public final void LJJLIIIJLLLLLLLZ(PoiUgcFeedItem poiUgcFeedItem, OperationType operationType) {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        int iIntValue;
        PoiUgcRateDecorateView poiUgcRateDecorateView;
        PoiUgcFeedItem poiUgcFeedItemLIZJ3;
        PoiUgcFeedItem poiUgcFeedItemLIZJ4;
        PoiUgcFeedItem poiUgcFeedItemLIZJ5;
        DitoNode ditoNode;
        C1279410jI0 data;
        JsonObject jsonObject;
        DitoNode ditoNode2;
        C1279410jI0 data2;
        JsonObject jsonObject2;
        DitoNode ditoNode3;
        C1279410jI0 data3;
        JsonObject jsonObject3;
        try {
            C1909120zff model = getModel();
            if (model != null && (ditoNode3 = model.LIZIZ.LIZ) != null && (data3 = ditoNode3.getData()) != null && (jsonObject3 = data3.LIZ) != null) {
                jsonObject3.addProperty("has_content_digged_by_request_user", Boolean.valueOf(poiUgcFeedItem.getHasContentDiggedByRequestUser()));
            }
            C1909120zff model2 = getModel();
            if (model2 != null && (ditoNode2 = model2.LIZIZ.LIZ) != null && (data2 = ditoNode2.getData()) != null && (jsonObject2 = data2.LIZ) != null) {
                jsonObject2.addProperty("has_content_buried_by_request_user", Boolean.valueOf(poiUgcFeedItem.getHasContentBuriedByRequestUser()));
            }
            C1909120zff model3 = getModel();
            if (model3 != null && (ditoNode = model3.LIZIZ.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null) {
                jsonObject.addProperty("digged_count", Integer.valueOf(poiUgcFeedItem.getDiggedCount()));
            }
            C1909120zff model4 = getModel();
            if (model4 != null && (poiUgcFeedItemLIZJ5 = model4.LIZJ()) != null) {
                poiUgcFeedItemLIZJ5.setHasContentDiggedByRequestUser(poiUgcFeedItem.getHasContentDiggedByRequestUser());
            }
            C1909120zff model5 = getModel();
            if (model5 != null && (poiUgcFeedItemLIZJ4 = model5.LIZJ()) != null) {
                poiUgcFeedItemLIZJ4.setHasContentBuriedByRequestUser(poiUgcFeedItem.getHasContentBuriedByRequestUser());
            }
            C1909120zff model6 = getModel();
            if (model6 != null && (poiUgcFeedItemLIZJ3 = model6.LIZJ()) != null) {
                poiUgcFeedItemLIZJ3.setDiggedCount(poiUgcFeedItem.getDiggedCount());
            }
            C1909120zff model7 = getModel();
            if (model7 != null && (poiUgcFeedItemLIZJ = model7.LIZJ()) != null) {
                C1909120zff model8 = getModel();
                if (model8 != null) {
                    poiUgcFeedItemLIZJ2 = model8.LIZJ();
                } else {
                    poiUgcFeedItemLIZJ2 = null;
                }
                Integer numLJJLIIIIJ = LJJLIIIIJ(poiUgcFeedItemLIZJ2);
                if (numLJJLIIIIJ != null) {
                    iIntValue = numLJJLIIIIJ.intValue();
                } else {
                    iIntValue = 0;
                }
                LJJJLL(poiUgcFeedItemLIZJ, iIntValue, operationType);
                LJJJLIIL(poiUgcFeedItemLIZJ, operationType);
                RatePhotosView ratePhotosView = (RatePhotosView) LJJJJZI(R.id.s_u_res_0x7f0a7f17);
                if (ratePhotosView != null && (poiUgcRateDecorateView = ratePhotosView.f11758m) != null) {
                    poiUgcRateDecorateView.H1(operationType);
                }
            }
            LJJLIIIJLJLI(poiUgcFeedItem);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.com77", "udigsta", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJJLI(final PoiUgcFeedItem poiUgcFeedItem, final String str, final boolean z) {
        if (AccountProxyService.userService().isLogin()) {
            LJJLIIIJJI(poiUgcFeedItem, str, z);
        } else {
            AccountProxyService.showLogin(C2320308wI.LIZ(this), "poi_page", "click_favorite_poi", null, new AccountProxyService.OnLoginCallback() { // from class: X.16FS
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LJJLIIIJJI(poiUgcFeedItem, str, z);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.16FB] */
    public CommentTabUgcFlowFeedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(432));
        this.A = new C16FW() { // from class: X.16FB
            @Override // X.C16FU
            public final void LIZIZ(C16FJ params) throws JSONException {
                Long itemId;
                PoiUgcFeedItem poiUgcFeedItemLIZJ;
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZIZ;
                C1909120zff model = this.LIZ.getModel();
                if (model != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
                    itemId = poiUgcFeedItemLIZJ.getItemId();
                } else {
                    itemId = null;
                }
                if (Intrinsics.areEqual(str, String.valueOf(itemId))) {
                    this.LIZ.LJJL();
                }
            }

            @Override // X.C16FU
            public final void LIZ(C16FJ params) {
                Long itemId;
                CommentTabUgcFlowFeedView commentTabUgcFlowFeedView;
                C1909120zff model;
                PoiUgcFeedItem poiUgcFeedItemLIZJ;
                UserInfo userInfo;
                PoiSimpleUserStruct basicInfo;
                String uri;
                PoiUgcFeedItem poiUgcFeedItemLIZJ2;
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZIZ;
                C1909120zff model2 = this.LIZ.getModel();
                List<String> urlList = null;
                if (model2 != null && (poiUgcFeedItemLIZJ2 = model2.LIZJ()) != null) {
                    itemId = poiUgcFeedItemLIZJ2.getItemId();
                } else {
                    itemId = null;
                }
                if (Intrinsics.areEqual(str, String.valueOf(itemId)) && (model = (commentTabUgcFlowFeedView = this.LIZ).getModel()) != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
                    PoiSimpleUserStruct poiSimpleUserStruct = params.LJIIIZ;
                    if (poiSimpleUserStruct != null && (userInfo = poiUgcFeedItemLIZJ.getUserInfo()) != null && (basicInfo = userInfo.getBasicInfo()) != null) {
                        basicInfo.setNickName(poiSimpleUserStruct.getNickName());
                        UrlModel avatar = basicInfo.getAvatar();
                        if (avatar != null) {
                            UrlModel avatar2 = poiSimpleUserStruct.getAvatar();
                            if (avatar2 != null) {
                                uri = avatar2.getUri();
                            } else {
                                uri = null;
                            }
                            avatar.setUri(uri);
                        }
                        UrlModel avatar3 = basicInfo.getAvatar();
                        if (avatar3 != null) {
                            UrlModel avatar4 = poiSimpleUserStruct.getAvatar();
                            if (avatar4 != null) {
                                urlList = avatar4.getUrlList();
                            }
                            avatar3.setUrlList(urlList);
                        }
                        poiUgcFeedItemLIZJ.setAnonymous(true);
                    }
                    commentTabUgcFlowFeedView.LJJLIIIJJIZ(poiUgcFeedItemLIZJ);
                }
            }

            @Override // X.C16FU
            public final void LIZJ(C16FJ params) throws JSONException {
                Long itemId;
                Integer num;
                PoiUgcFeedItem poiUgcFeedItemLIZJ;
                Intrinsics.checkNotNullParameter(params, "params");
                String str = params.LIZIZ;
                C1909120zff model = this.LIZ.getModel();
                Integer intOrNull = null;
                if (model != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
                    itemId = poiUgcFeedItemLIZJ.getItemId();
                } else {
                    itemId = null;
                }
                if (Intrinsics.areEqual(str, String.valueOf(itemId))) {
                    CommentTabUgcFlowFeedView commentTabUgcFlowFeedView = this.LIZ;
                    commentTabUgcFlowFeedView.getClass();
                    String str2 = params.LIZLLL;
                    if (str2 != null) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
                    }
                    String str3 = params.LIZJ;
                    if (str3 == null) {
                        return;
                    }
                    switch (str3.hashCode()) {
                        case -903623980:
                            if (!str3.equals("dislike_cancel")) {
                                return;
                            }
                            num = 4;
                            break;
                        case 3321751:
                            if (!str3.equals("like")) {
                                return;
                            }
                            num = 1;
                            break;
                        case 1190532130:
                            if (!str3.equals("like_cancel")) {
                                return;
                            }
                            num = 2;
                            break;
                        case 1671642405:
                            if (!str3.equals("dislike")) {
                                return;
                            }
                            num = 3;
                            break;
                        default:
                            return;
                    }
                    if (num == null) {
                        return;
                    }
                    commentTabUgcFlowFeedView.LJJLIIJ(num.intValue(), intOrNull, null, false, false);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[PHI: r6
      0x0043: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:14:0x0041, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJI(com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem r14, java.lang.String r15, boolean r16) {
        /*
            r13 = this;
            r11 = r14
            if (r16 == 0) goto L73
            boolean r0 = r11.getHasContentDiggedByRequestUser()
            if (r0 == 0) goto L71
            r5 = 2
        La:
            java.lang.Long r0 = r11.getItemId()
            if (r0 == 0) goto L70
            long r2 = r0.longValue()
            X.16Ff r0 = com.ss.android.ugc.aweme.poi.rate.api.PoiCommentDiggApi.LIZ
            r0.getClass()
            r0 = 0
            com.ss.android.ugc.aweme.framework.services.IRetrofitService r1 = com.ss.android.ugc.aweme.services.RetrofitService.createIRetrofitServicebyMonsterPlugin(r0)
            java.lang.String r0 = com.ss.android.constants.CommonConstants.LIZIZ
            com.ss.android.ugc.aweme.framework.services.IRetrofit r1 = r1.createNewRetrofit(r0)
            java.lang.Class<com.ss.android.ugc.aweme.poi.rate.api.PoiCommentDiggApi> r0 = com.ss.android.ugc.aweme.poi.rate.api.PoiCommentDiggApi.class
            java.lang.Object r1 = r1.create(r0)
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.ugc.aweme.poi.rate.api.PoiCommentDiggApi r1 = (com.ss.android.ugc.aweme.poi.rate.api.PoiCommentDiggApi) r1
            int r4 = r11.getItemType()
            r8 = r13
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r8.w
            java.lang.String r7 = ""
            if (r0 == 0) goto L40
            java.lang.String r6 = r0.from
            if (r6 != 0) goto L43
        L40:
            r6 = r7
            if (r0 == 0) goto L48
        L43:
            java.lang.String r0 = r0.poiId
            if (r0 == 0) goto L48
            r7 = r0
        L48:
            io.reactivex.Observable r0 = r1.diggUgcItem(r2, r4, r5, r6, r7)
            io.reactivex.Observable r4 = com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt.io2main(r0)
            kotlin.jvm.internal.ALambdaS26S1201000_42 r7 = new kotlin.jvm.internal.ALambdaS26S1201000_42
            r12 = 0
            r10 = r15
            r9 = r5
            r7.<init>(r8, r9, r10, r11, r12)
            Y.AConsumerS129S0100000_42 r3 = new Y.AConsumerS129S0100000_42
            r0 = 76
            r3.<init>(r7, r0)
            kotlin.jvm.internal.ALambdaS888S0100000_4 r2 = new kotlin.jvm.internal.ALambdaS888S0100000_4
            r0 = 604(0x25c, float:8.46E-43)
            r2.<init>(r8, r0)
            Y.AConsumerS129S0100000_42 r1 = new Y.AConsumerS129S0100000_42
            r0 = 76
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
        L70:
            return
        L71:
            r5 = 1
            goto La
        L73:
            boolean r0 = r11.getHasContentBuriedByRequestUser()
            if (r0 == 0) goto L7b
            r5 = 4
            goto La
        L7b:
            r5 = 3
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.CommentTabUgcFlowFeedView.LJJLIIIJJI(com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem, java.lang.String, boolean):void");
    }

    public final void LJJJLL(final PoiUgcFeedItem poiUgcFeedItem, int i, OperationType operationType) {
        final int i2;
        boolean z;
        boolean z2;
        Drawable drawable;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Boolean bool;
        if (operationType != null && operationType != OperationType.DIGG_RELATED && operationType != OperationType.BURY_RELATED) {
            return;
        }
        boolean zBooleanValue = false;
        if (C1914650zoa.LIZ == 2) {
            i2 = R.string.__res_0x7f1169a1;
        } else {
            i2 = R.string.__res_0x7f1169a0;
        }
        final PoiDiggBuryCountView poiDiggBuryCountView = (PoiDiggBuryCountView) LJJJJZI(R.id.zs7);
        poiDiggBuryCountView.setCountFormat(AFLambdaS382S0000000_24.get$arr$(102));
        String string = poiDiggBuryCountView.getContext().getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        poiDiggBuryCountView.setText(string);
        poiDiggBuryCountView.setCount(poiUgcFeedItem.getDiggedCount());
        if (poiUgcFeedItem.getDiggedCount() > 0) {
            z = true;
        } else {
            z = false;
        }
        poiDiggBuryCountView.setShowCount(z);
        poiDiggBuryCountView.setClipChildren(false);
        poiDiggBuryCountView.setClipToPadding(false);
        poiDiggBuryCountView.getIconSwitcher().getCurrentView().setScaleX(1.0f);
        poiDiggBuryCountView.getIconSwitcher().getCurrentView().setScaleY(1.0f);
        if (operationType == OperationType.DIGG_RELATED) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C1914650zoa.LIZIZ()) {
            poiDiggBuryCountView.setUsingIconSwitcher(z2);
        }
        if (poiUgcFeedItem.getHasContentDiggedByRequestUser()) {
            if (C1914650zoa.LIZIZ()) {
                if (z2) {
                    LottieTask<LottieComposition> lottieTaskFromAsset = LottieCompositionFactory.fromAsset(poiDiggBuryCountView.getContext(), "poi_ugc_comment_digg_v2.json");
                    lottieTaskFromAsset.addListener(new LottieListener() { // from class: X.16Fd
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) {
                            LottieComposition lottieComposition = (LottieComposition) obj;
                            if (poiUgcFeedItem.getHasContentDiggedByRequestUser()) {
                                PoiDiggBuryCountView poiDiggBuryCountView2 = poiDiggBuryCountView;
                                LottieDrawable lottieDrawable = new LottieDrawable();
                                lottieDrawable.setComposition(lottieComposition);
                                lottieDrawable.setRepeatCount(0);
                                lottieDrawable.playAnimation();
                                poiDiggBuryCountView2.setIcon(lottieDrawable);
                                poiDiggBuryCountView.getIconSwitcher().getCurrentView().setScaleX(1.3f);
                                poiDiggBuryCountView.getIconSwitcher().getCurrentView().setScaleY(1.3f);
                            }
                        }
                    });
                    lottieTaskFromAsset.addFailureListener(new LottieListener() { // from class: X.16FH
                        @Override // com.airbnb.lottie.LottieListener
                        public final void onResult(Object obj) {
                            if (poiUgcFeedItem.getHasContentDiggedByRequestUser()) {
                                PoiDiggBuryCountView poiDiggBuryCountView2 = poiDiggBuryCountView;
                                poiDiggBuryCountView2.setIcon(ResourcesCompat.getDrawable(poiDiggBuryCountView2.getContext().getResources(), R.drawable.__res_0x7f084d49, null));
                            }
                        }
                    });
                } else {
                    poiDiggBuryCountView.setIcon(ResourcesCompat.getDrawable(poiDiggBuryCountView.getContext().getResources(), R.drawable.__res_0x7f084d49, null));
                }
            } else {
                poiDiggBuryCountView.setIcon(ResourcesCompat.getDrawable(poiDiggBuryCountView.getContext().getResources(), R.drawable.__res_0x7f084cf2, null));
            }
            poiDiggBuryCountView.setTextCountColor(ResourcesCompat.getColor(poiDiggBuryCountView.getResources(), R.color.__res_0x7f06023a, null));
        } else {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = poiDiggBuryCountView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            CommentColorMode commentColorModeLLIL = commentServiceLLLL.LLIL((FragmentActivity) context);
            if (commentColorModeLLIL == null) {
                commentColorModeLLIL = CommentColorMode.MODE_LIGHT;
            }
            if (C1914650zoa.LIZIZ()) {
                if (commentColorModeLLIL == CommentColorMode.MODE_DARK) {
                    drawable = ResourcesCompat.getDrawable(poiDiggBuryCountView.getContext().getResources(), R.drawable.__res_0x7f084d4c, null);
                } else {
                    drawable = ResourcesCompat.getDrawable(poiDiggBuryCountView.getContext().getResources(), R.drawable.__res_0x7f084d4d, null);
                }
            } else {
                drawable = ResourcesCompat.getDrawable(poiDiggBuryCountView.getContext().getResources(), R.drawable.__res_0x7f084cf3, null);
            }
            poiDiggBuryCountView.setIcon(drawable);
            Context context2 = poiDiggBuryCountView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            poiDiggBuryCountView.setTextCountColor(CommentColorUtil.LIZ(context2, R.color.__res_0x7f060198, commentColorModeLLIL));
        }
        poiDiggBuryCountView.setIconSize(DimensUtilKt.getDp(16));
        poiDiggBuryCountView.setTextCountSize(13.0f);
        Object obj = getDitoViewModel().z.get("show_rate_grade");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        }
        poiDiggBuryCountView.setShowText(zBooleanValue);
        ImageView iconIv = poiDiggBuryCountView.getIconIv();
        if (iconIv != null) {
            ViewGroup.LayoutParams layoutParams = iconIv.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = DimensUtilKt.getDp(1);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiDiggBuryCountView, new ACListenerS4S0300000_2(poiDiggBuryCountView, this, poiUgcFeedItem, 126));
        C0HHR.LJ(LJJJJZI(R.id.zs7), new C0T9N() { // from class: X.05Ip
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
                info.setContentDescription(this.LIZ.getContext().getString(i2));
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, java.lang.String] */
    public final void LJJLIIJ(int i, Integer num, String str, boolean z, boolean z2) throws JSONException {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        int diggedCount;
        OperationType operationType;
        String str2;
        Long itemId;
        Long itemId2;
        String str3;
        PoiUgcFeedItem poiUgcFeedItemLIZJ2;
        String str4;
        PoiUgcFeedItem poiUgcFeedItemLIZJ3;
        PoiUgcFeedItem poiUgcFeedItemLIZJ4;
        int diggedCount2;
        int diggedCount3;
        C1909120zff model = getModel();
        if (model != null && (poiUgcFeedItemLIZJ = model.LIZJ()) != null) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            operationType = null;
                        } else {
                            poiUgcFeedItemLIZJ.setHasContentBuriedByRequestUser(false);
                            operationType = OperationType.BURY_RELATED;
                        }
                    } else {
                        if (poiUgcFeedItemLIZJ.getHasContentDiggedByRequestUser()) {
                            if (num != null) {
                                diggedCount3 = num.intValue();
                            } else {
                                diggedCount3 = poiUgcFeedItemLIZJ.getDiggedCount() - 1;
                            }
                            poiUgcFeedItemLIZJ.setDiggedCount(Math.max(0, diggedCount3));
                        }
                        poiUgcFeedItemLIZJ.setHasContentDiggedByRequestUser(false);
                        poiUgcFeedItemLIZJ.setHasContentBuriedByRequestUser(true);
                        operationType = OperationType.BURY_RELATED;
                    }
                } else {
                    poiUgcFeedItemLIZJ.setHasContentDiggedByRequestUser(false);
                    if (num != null) {
                        diggedCount2 = num.intValue();
                    } else {
                        diggedCount2 = poiUgcFeedItemLIZJ.getDiggedCount() - 1;
                    }
                    poiUgcFeedItemLIZJ.setDiggedCount(Math.max(0, diggedCount2));
                    operationType = OperationType.DIGG_RELATED;
                }
            } else {
                poiUgcFeedItemLIZJ.setHasContentDiggedByRequestUser(true);
                poiUgcFeedItemLIZJ.setHasContentBuriedByRequestUser(false);
                if (num != null) {
                    diggedCount = num.intValue();
                } else {
                    diggedCount = poiUgcFeedItemLIZJ.getDiggedCount() + 1;
                }
                poiUgcFeedItemLIZJ.setDiggedCount(diggedCount);
                operationType = OperationType.DIGG_RELATED;
            }
            if (z2) {
                if (i != 1 && i != 3) {
                    str2 = "cancel";
                } else {
                    str2 = "like";
                }
                EventMapBuilder eventMapBuilderLJJJZ = LJJJZ();
                eventMapBuilderLJJJZ.appendParam("click_type", str2);
                eventMapBuilderLJJJZ.appendParam("comment_pic_status", str);
                C1909120zff model2 = getModel();
                if (model2 != null && (poiUgcFeedItemLIZJ4 = model2.LIZJ()) != null) {
                    itemId = poiUgcFeedItemLIZJ4.getItemId();
                } else {
                    itemId = null;
                }
                PoiUgcFeedItem poiUgcFeedItem = PoiUgcCommentMobHelper.LIZIZ;
                if (poiUgcFeedItem != null) {
                    itemId2 = poiUgcFeedItem.getItemId();
                } else {
                    itemId2 = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(itemId, itemId2);
                String str5 = ProfileManager.VERSION;
                if (!zAreEqual) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                eventMapBuilderLJJJZ.appendParam("is_hint_rate", str3);
                if (!Intrinsics.areEqual(PoiUgcCommentMobHelper.LIZ, Boolean.TRUE)) {
                    str5 = "0";
                }
                eventMapBuilderLJJJZ.appendParam("is_first_click", str5);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                if (i != 1 && i != 2) {
                    if (i != 3 && i != 4) {
                        str4 = "";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("c9108.d");
                        C1909120zff model3 = getModel();
                        if (model3 != null) {
                            poiUgcFeedItemLIZJ3 = model3.LIZJ();
                        } else {
                            poiUgcFeedItemLIZJ3 = null;
                        }
                        sb.append(LJJLIIIIJ(poiUgcFeedItemLIZJ3));
                        sb.append("_dislike");
                        objectRef.element = StringBuilderCache.release(sb);
                        str4 = "click_poi_comment_dislike";
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("c9108.d");
                    C1909120zff model4 = getModel();
                    if (model4 != null) {
                        poiUgcFeedItemLIZJ2 = model4.LIZJ();
                    } else {
                        poiUgcFeedItemLIZJ2 = null;
                    }
                    sb2.append(LJJLIIIIJ(poiUgcFeedItemLIZJ2));
                    sb2.append("_like");
                    objectRef.element = StringBuilderCache.release(sb2);
                    str4 = "click_poi_comment_like";
                }
                C1015880cQx c1015880cQxLIZIZ = new C1001050c32(null).LIZIZ().LIZIZ(new ALambdaS477S0200000_4(this, (CommentTabUgcFlowFeedView) objectRef, (Ref.ObjectRef<String>) 97));
                Map<String, String> mapBuilder = eventMapBuilderLJJJZ.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1015880cQxLIZIZ.LIZJ(str4, mapBuilder);
            }
            if (operationType != null) {
                if (z) {
                    EventBusWrapper.post(new C16FD(operationType.ordinal(), poiUgcFeedItemLIZJ, ""));
                } else {
                    updateUgcItemEvent(new C16FD(operationType.ordinal(), poiUgcFeedItemLIZJ, ""));
                }
            }
        }
    }
}
