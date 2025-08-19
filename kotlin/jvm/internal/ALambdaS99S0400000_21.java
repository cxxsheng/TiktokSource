package kotlin.jvm.internal;

import X.C0Y1S;
import X.C0YME;
import X.C0YMF;
import X.C0YNF;
import X.C0ZHL;
import X.C866380Xs1;
import X.C898510Z6o;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.interaction.InteractionCollectPresenter;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectView;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalLoadModule;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.anchor.NormalAnchorMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.settings.EcomSearchEntranceInfoSettings;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ALambdaS99S0400000_21 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS99S0400000_21 aLambdaS99S0400000_21, Object obj) {
        CollectHelper collectHelper = (CollectHelper) aLambdaS99S0400000_21.l2;
        Aweme aweme = (Aweme) aLambdaS99S0400000_21.l0;
        collectHelper.LIZ(aweme, new ALambdaS140S0400000_21(aweme, collectHelper, (C866380Xs1) aLambdaS99S0400000_21.l3, (CollectActionPresenter) aLambdaS99S0400000_21.l1, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS99S0400000_21 aLambdaS99S0400000_21, Object obj) {
        InteractionCollectPresenter interactionCollectPresenter = (InteractionCollectPresenter) aLambdaS99S0400000_21.l3;
        CollectHelper collectHelper = interactionCollectPresenter.j;
        if (collectHelper != null) {
            Aweme aweme = (Aweme) aLambdaS99S0400000_21.l0;
            collectHelper.LIZ(aweme, new ALambdaS140S0400000_21(aweme, interactionCollectPresenter, (SearchCardParams) aLambdaS99S0400000_21.l2, (CollectView) aLambdaS99S0400000_21.l1, 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS99S0400000_21 aLambdaS99S0400000_21, Object obj) {
        NormalAnchorInfo.TrackEventInfo[] clickEventInfo;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        String openUrl = ((NormalAnchorInfo.StrongButtonInfo) aLambdaS99S0400000_21.l0).getOpenUrl();
        if (openUrl != null) {
            SearchRouter searchRouter = SearchRouter.LIZ;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SearchRouter.LIZ(searchRouter, context, openUrl).LIZ();
        }
        ItemMobParam itemMobParam = (ItemMobParam) aLambdaS99S0400000_21.l1;
        NormalAnchorInfo normalAnchorInfo = (NormalAnchorInfo) aLambdaS99S0400000_21.l2;
        Aweme aweme = (Aweme) aLambdaS99S0400000_21.l3;
        String buttonText = ((NormalAnchorInfo.StrongButtonInfo) aLambdaS99S0400000_21.l0).getButtonText();
        if (buttonText == null) {
            buttonText = "";
        }
        C0Y1S.LIZ(itemMobParam, normalAnchorInfo, aweme, buttonText);
        NormalAnchorInfo.TrackInfo trackInfo = ((NormalAnchorInfo.StrongButtonInfo) aLambdaS99S0400000_21.l0).getTrackInfo();
        if (trackInfo != null && (clickEventInfo = trackInfo.getClickEventInfo()) != null) {
            for (NormalAnchorInfo.TrackEventInfo trackEventInfo : clickEventInfo) {
                String trackName = trackEventInfo.getTrackName();
                if (trackName != null) {
                    NormalAnchorMobEvent normalAnchorMobEvent = new NormalAnchorMobEvent(trackName);
                    HashMap<String, Object> trackDict = trackEventInfo.getTrackDict();
                    if (trackDict != null) {
                        for (Map.Entry<String, Object> entry : trackDict.entrySet()) {
                            if (!entry.getValue().getClass().isPrimitive() && !(entry.getValue() instanceof String)) {
                                normalAnchorMobEvent.LIZLLL(entry.getKey(), FormatExtensionKtKt.toJSONString(entry.getValue()));
                            } else {
                                normalAnchorMobEvent.LIZLLL(entry.getKey(), entry.getValue().toString());
                            }
                        }
                    }
                    normalAnchorMobEvent.post();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS99S0400000_21 aLambdaS99S0400000_21, Object obj) {
        NormalAnchorInfo.TrackEventInfo[] clickEventInfo;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        String openUrl = ((NormalAnchorInfo.StrongButtonInfo) aLambdaS99S0400000_21.l0).getOpenUrl();
        if (openUrl != null) {
            SearchRouter searchRouter = SearchRouter.LIZ;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SearchRouter.LIZ(searchRouter, context, openUrl).LIZ();
        }
        ItemMobParam itemMobParam = (ItemMobParam) aLambdaS99S0400000_21.l1;
        NormalAnchorInfo normalAnchorInfo = (NormalAnchorInfo) aLambdaS99S0400000_21.l2;
        Aweme aweme = (Aweme) aLambdaS99S0400000_21.l3;
        String buttonText = ((NormalAnchorInfo.StrongButtonInfo) aLambdaS99S0400000_21.l0).getButtonText();
        if (buttonText == null) {
            buttonText = "";
        }
        C0Y1S.LIZ(itemMobParam, normalAnchorInfo, aweme, buttonText);
        NormalAnchorInfo.TrackInfo trackInfo = ((NormalAnchorInfo.StrongButtonInfo) aLambdaS99S0400000_21.l0).getTrackInfo();
        if (trackInfo != null && (clickEventInfo = trackInfo.getClickEventInfo()) != null) {
            for (NormalAnchorInfo.TrackEventInfo trackEventInfo : clickEventInfo) {
                String trackName = trackEventInfo.getTrackName();
                if (trackName != null) {
                    NormalAnchorMobEvent normalAnchorMobEvent = new NormalAnchorMobEvent(trackName);
                    HashMap<String, Object> trackDict = trackEventInfo.getTrackDict();
                    if (trackDict != null) {
                        for (Map.Entry<String, Object> entry : trackDict.entrySet()) {
                            if (!entry.getValue().getClass().isPrimitive() && !(entry.getValue() instanceof String)) {
                                normalAnchorMobEvent.LIZLLL(entry.getKey(), FormatExtensionKtKt.toJSONString(entry.getValue()));
                            } else {
                                normalAnchorMobEvent.LIZLLL(entry.getKey(), entry.getValue().toString());
                            }
                        }
                    }
                    normalAnchorMobEvent.post();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS99S0400000_21 aLambdaS99S0400000_21, Object obj) throws JSONException {
        String entranceInfoString;
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj2 = it.get("to");
        if (obj2 instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj2;
            if (jSONArray.length() == 2 && Intrinsics.areEqual(jSONArray.get(0), "track.client.entrance_info") && Intrinsics.areEqual(jSONArray.get(1), "api.sku.entrance_info")) {
                if (EcomSearchEntranceInfoSettings.isOpen()) {
                    IEntranceInfo iEntranceInfo = (IEntranceInfo) ((Ref.ObjectRef) aLambdaS99S0400000_21.l1).element;
                    if (iEntranceInfo != null) {
                        entranceInfoString = iEntranceInfo.getEntranceInfoString();
                    } else {
                        entranceInfoString = null;
                    }
                    it.put("data", entranceInfoString);
                } else {
                    it.put("data", (JSONObject) aLambdaS99S0400000_21.l0);
                }
            }
            JSONArray jSONArray2 = (JSONArray) obj2;
            if (jSONArray2.length() == 1 && Intrinsics.areEqual(jSONArray2.get(0), "track.client")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("page_name", C0YNF.LIZLLL(((C0YMF) aLambdaS99S0400000_21.l3).LIZ.getContext()));
                jSONObject.put("is_shopping_cart", ProfileManager.VERSION);
                it.put("data", jSONObject);
            }
            JSONArray jSONArray3 = (JSONArray) obj2;
            if (jSONArray3.length() == 1 && Intrinsics.areEqual(jSONArray3.get(0), "api.add.extra")) {
                Map linkedHashMap = (Map) GsonProtectorUtils.fromJson(GsonUtil.getGson(), it.optString("data", "utf-8"), new TypeToken<Map<String, Object>>() { // from class: X.01o9
                }.getType());
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                C0YMF c0ymf = (C0YMF) aLambdaS99S0400000_21.l3;
                JSONObject jSONObject2 = (JSONObject) aLambdaS99S0400000_21.l2;
                linkedHashMap.remove("cart_track");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("carrier_source", C0YNF.LIZLLL(c0ymf.LIZ.getContext()));
                jsonObject.addProperty("source_method", "cart");
                jsonObject.addProperty("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                linkedHashMap.put("cart_track", jsonObject);
                it.put("data", GsonUtil.toJson(linkedHashMap));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS99S0400000_21 aLambdaS99S0400000_21, Object obj) throws JSONException {
        String entranceInfoString;
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj2 = it.get("to");
        if (obj2 instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj2;
            if (jSONArray.length() == 2 && Intrinsics.areEqual(jSONArray.get(0), "track.client.entrance_info") && Intrinsics.areEqual(jSONArray.get(1), "api.sku.entrance_info")) {
                if (EcomSearchEntranceInfoSettings.isOpen()) {
                    IEntranceInfo iEntranceInfo = (IEntranceInfo) ((Ref.ObjectRef) aLambdaS99S0400000_21.l1).element;
                    if (iEntranceInfo != null) {
                        entranceInfoString = iEntranceInfo.getEntranceInfoString();
                    } else {
                        entranceInfoString = null;
                    }
                    it.put("data", entranceInfoString);
                } else {
                    it.put("data", (JSONObject) aLambdaS99S0400000_21.l0);
                }
            }
            JSONArray jSONArray2 = (JSONArray) obj2;
            if (jSONArray2.length() == 1 && Intrinsics.areEqual(jSONArray2.get(0), "track.client")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("page_name", C0YNF.LIZLLL(((C0YME) aLambdaS99S0400000_21.l3).LIZIZ.getContext()));
                jSONObject.put("is_shopping_cart", ProfileManager.VERSION);
                it.put("data", jSONObject);
            }
            JSONArray jSONArray3 = (JSONArray) obj2;
            if (jSONArray3.length() == 1 && Intrinsics.areEqual(jSONArray3.get(0), "api.add.extra")) {
                Map linkedHashMap = (Map) GsonProtectorUtils.fromJson(GsonUtil.getGson(), it.optString("data", "utf-8"), new TypeToken<Map<String, Object>>() { // from class: X.01oA
                }.getType());
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                C0YME c0yme = (C0YME) aLambdaS99S0400000_21.l3;
                JSONObject jSONObject2 = (JSONObject) aLambdaS99S0400000_21.l2;
                linkedHashMap.remove("cart_track");
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("carrier_source", C0YNF.LIZLLL(c0yme.LIZIZ.getContext()));
                jsonObject.addProperty("source_method", "cart");
                jsonObject.addProperty("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                linkedHashMap.put("cart_track", jsonObject);
                it.put("data", GsonUtil.toJson(linkedHashMap));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS99S0400000_21 r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS99S0400000_21.invoke$5(kotlin.jvm.internal.ALambdaS99S0400000_21, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0400000_21(InteractionCollectPresenter interactionCollectPresenter, Aweme aweme, SearchCardParams searchCardParams, CollectView collectView, int i) {
        super(1);
        this.$t = i;
        this.l3 = interactionCollectPresenter;
        this.l0 = aweme;
        this.l2 = searchCardParams;
        this.l1 = collectView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S0400000_21(Ref.ObjectRef objectRef, Ref.ObjectRef<IEntranceInfo> objectRef2, JSONObject jSONObject, C0YMF c0ymf, JSONObject jSONObject2) {
        super(1);
        this.$t = jSONObject2;
        this.l1 = objectRef;
        this.l0 = objectRef2;
        this.l3 = jSONObject;
        this.l2 = c0ymf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S0400000_21(Ref.ObjectRef objectRef, Ref.ObjectRef<C898510Z6o> objectRef2, LinkedHashMap<Integer, AiCardClientDataHolder> linkedHashMap, C0ZHL c0zhl, SearchAiOriginalLoadModule searchAiOriginalLoadModule) {
        super(1);
        this.$t = searchAiOriginalLoadModule;
        this.l0 = objectRef;
        this.l1 = objectRef2;
        this.l2 = linkedHashMap;
        this.l3 = c0zhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0400000_21(NormalAnchorInfo.StrongButtonInfo strongButtonInfo, ItemMobParam itemMobParam, NormalAnchorInfo normalAnchorInfo, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l0 = strongButtonInfo;
        this.l1 = itemMobParam;
        this.l2 = normalAnchorInfo;
        this.l3 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS99S0400000_21(Ref.ObjectRef objectRef, Ref.ObjectRef<IEntranceInfo> objectRef2, JSONObject jSONObject, C0YME c0yme, JSONObject jSONObject2) {
        super(1);
        this.$t = jSONObject2;
        this.l1 = objectRef;
        this.l0 = objectRef2;
        this.l3 = jSONObject;
        this.l2 = c0yme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS99S0400000_21(CollectHelper collectHelper, Aweme aweme, C866380Xs1 c866380Xs1, CollectActionPresenter collectActionPresenter, int i) {
        super(1);
        this.$t = i;
        this.l2 = collectHelper;
        this.l0 = aweme;
        this.l3 = c866380Xs1;
        this.l1 = collectActionPresenter;
    }
}
