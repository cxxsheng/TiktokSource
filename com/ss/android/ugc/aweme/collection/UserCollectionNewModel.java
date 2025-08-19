package com.ss.android.ugc.aweme.collection;

import X.AbstractC1023460cdB;
import X.C02Q4;
import X.C1341780kub;
import X.C16KL;
import X.C20800516Ky;
import X.C410140Fvt;
import X.InterfaceC632602Sb;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.locallife.model.exception.NullValueException;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.collection.data.CollectionRequestCombiner;
import com.ss.android.ugc.aweme.collection.data.MixListCollectionResponse;
import com.ss.android.ugc.aweme.collection.data.PoiCollectionList;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UserCollectionNewModel extends AbstractC1023460cdB<C20800516Ky, List<? extends C20800516Ky>> {
    public final String a;
    public InterfaceC632602Sb b;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public UserCollectionNewModel() {
        this(null);
    }

    @Override // X.AbstractC1023460cdB
    public final List<C20800516Ky> getItems() {
        return (List) this.mData;
    }

    public UserCollectionNewModel(String str) {
        this.a = str;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        String string;
        Integer numLJFF;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = ProfileManager.VERSION;
        try {
            PoiSetting poiSettingLIZ = C16KL.LIZ();
            if (poiSettingLIZ == null || (numLJFF = poiSettingLIZ.LJFF()) == null || (string = numLJFF.toString()) == null) {
                string = "10";
            }
            CollectionRequestCombiner.LIZ = string;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.dat.col61", "crep", "com/bytedance/locallife/model/exception/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        HashMap map = new HashMap();
        if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
            str = "0";
        }
        map.put("location_permission", str);
        map.put("api_list", "/aweme/v1/aweme/listcollection/,/aweme/v1/mix/listcollection/,/aweme/v1/poi/listcollection/,/aweme/v2/shop/user/willing/list/,/aweme/v1/challenge/listcollection/,/aweme/v1/user/music/collect/,/aweme/v1/sticker/listcollection/,/aweme/v1/lvideo/collection/list/,/aweme/v1/microapp/collect/list/,/aweme/v1/series/collections/,/aweme/v1/cloudgame/listcollection/,/aweme/v1/book/listcollection/");
        map.put("cursor", "0");
        map.put("count", CollectionRequestCombiner.LIZ);
        map.put("poi_collect_sort_type", "0");
        map.put("enter_from", "mine_tab_collect");
        map.put("parent_enter_from", "click_video_history");
        CollectionRequestCombiner.CollectionCombineApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(CollectionRequestCombiner.CollectionCombineApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((CollectionRequestCombiner.CollectionCombineApi) objCreate).request(map).subscribeOn(Schedulers.io()).map(new AFunctionS443S0100000_9((AnonymousClass1) new Function1<SsResponse<String>, CollectionCombineModel>() { // from class: com.ss.android.ugc.aweme.collection.UserCollectionNewModel.refreshList.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CollectionCombineModel invoke(SsResponse<String> ssResponse) {
                SsResponse<String> it = ssResponse;
                Intrinsics.checkNotNullParameter(it, "it");
                GsonBuilder gsonBuilder = new GsonBuilder();
                gsonBuilder.registerTypeAdapter(AwemeCombineModel.class, new AwemeDeserializer());
                gsonBuilder.registerTypeAdapter(MixCombineModel.class, new MixDeserializer());
                gsonBuilder.registerTypeAdapter(PoiCombineModel.class, new PoiDeserializer());
                gsonBuilder.registerTypeAdapter(ShopCombineModel.class, new ShopDeserializer());
                gsonBuilder.registerTypeAdapter(ChallengeCombineModel.class, new ChallengeDeserializer());
                gsonBuilder.registerTypeAdapter(MusicCombineModel.class, new MusicDeserializer());
                gsonBuilder.registerTypeAdapter(StickerCombineModel.class, new StickerDeserializer());
                gsonBuilder.registerTypeAdapter(VideoCombineModel.class, new VideoDeserializer());
                gsonBuilder.registerTypeAdapter(MicroCombineModel.class, new MicroDeserializer());
                return (CollectionCombineModel) GsonProtectorUtils.fromJson(gsonBuilder.create(), it.body(), CollectionCombineModel.class);
            }
        }, 2)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 128), 12), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 129), 12));
    }

    /* loaded from: classes.dex */
    public static final class AwemeDeserializer implements JsonDeserializer<AwemeCombineModel> {
        @Override // com.google.gson.JsonDeserializer
        public final AwemeCombineModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonElement jsonElement2;
            JsonElement jsonElement3;
            if (jsonElement != null) {
                try {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    if (asJsonObject != null && (jsonElement2 = asJsonObject.get("http_code")) != null && jsonElement2.getAsInt() == 200) {
                        Gson gson = new Gson();
                        if (asJsonObject == null) {
                            jsonElement3 = null;
                        } else {
                            jsonElement3 = asJsonObject.get("body");
                        }
                        String json = gson.toJson(jsonElement3);
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDeserializer());
                        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanDeserializer());
                        return new AwemeCombineModel((FeedItemList) gsonBuilder.create().fromJson(json, FeedItemList.class));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.use69", "des2", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
                    return null;
                }
            }
            return new AwemeCombineModel(null);
        }
    }

    /* loaded from: classes.dex */
    public static final class ChallengeDeserializer implements JsonDeserializer<ChallengeCombineModel> {
        @Override // com.google.gson.JsonDeserializer
        public final ChallengeCombineModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonElement jsonElement2;
            JsonElement jsonElement3;
            if (jsonElement != null) {
                try {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    if (asJsonObject != null && (jsonElement2 = asJsonObject.get("http_code")) != null && jsonElement2.getAsInt() == 200) {
                        Gson gson = new Gson();
                        if (asJsonObject == null) {
                            jsonElement3 = null;
                        } else {
                            jsonElement3 = asJsonObject.get("body");
                        }
                        String json = gson.toJson(jsonElement3);
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDeserializer());
                        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanDeserializer());
                        return new ChallengeCombineModel((C410140Fvt) gsonBuilder.create().fromJson(json, C410140Fvt.class));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.use56", "des2", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
                    return null;
                }
            }
            return new ChallengeCombineModel(null);
        }
    }

    /* loaded from: classes.dex */
    public static final class MicroDeserializer implements JsonDeserializer<MicroCombineModel> {
        @Override // com.google.gson.JsonDeserializer
        public final MicroCombineModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonElement jsonElement2;
            JsonElement jsonElement3;
            if (jsonElement != null) {
                try {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    if (asJsonObject != null && (jsonElement2 = asJsonObject.get("http_code")) != null && jsonElement2.getAsInt() == 200) {
                        Gson gson = new Gson();
                        if (asJsonObject == null) {
                            jsonElement3 = null;
                        } else {
                            jsonElement3 = asJsonObject.get("body");
                        }
                        String json = gson.toJson(jsonElement3);
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDeserializer());
                        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanDeserializer());
                        return new MicroCombineModel((CollectedMicroAppListResponse) gsonBuilder.create().fromJson(json, CollectedMicroAppListResponse.class));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.use106", "des2", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
                    return null;
                }
            }
            return new MicroCombineModel(null);
        }
    }

    /* loaded from: classes.dex */
    public static final class MixDeserializer implements JsonDeserializer<MixCombineModel> {
        @Override // com.google.gson.JsonDeserializer
        public final MixCombineModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonElement jsonElement2;
            JsonElement jsonElement3;
            if (jsonElement != null) {
                try {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    if (asJsonObject != null && (jsonElement2 = asJsonObject.get("http_code")) != null && jsonElement2.getAsInt() == 200) {
                        Gson gson = new Gson();
                        if (asJsonObject == null) {
                            jsonElement3 = null;
                        } else {
                            jsonElement3 = asJsonObject.get("body");
                        }
                        String json = gson.toJson(jsonElement3);
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDeserializer());
                        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanDeserializer());
                        return new MixCombineModel((MixListCollectionResponse) gsonBuilder.create().fromJson(json, MixListCollectionResponse.class));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.use64", "des2", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
                    return null;
                }
            }
            return new MixCombineModel(null);
        }
    }

    /* loaded from: classes.dex */
    public static final class MusicDeserializer implements JsonDeserializer<MusicCombineModel> {
        @Override // com.google.gson.JsonDeserializer
        public final MusicCombineModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonElement jsonElement2;
            JsonElement jsonElement3;
            if (jsonElement != null) {
                try {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    if (asJsonObject != null && (jsonElement2 = asJsonObject.get("http_code")) != null && jsonElement2.getAsInt() == 200) {
                        Gson gson = new Gson();
                        if (asJsonObject == null) {
                            jsonElement3 = null;
                        } else {
                            jsonElement3 = asJsonObject.get("body");
                        }
                        String json = gson.toJson(jsonElement3);
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDeserializer());
                        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanDeserializer());
                        return new MusicCombineModel((CollectedMusicList) gsonBuilder.create().fromJson(json, CollectedMusicList.class));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.use71", "des2", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
                    return null;
                }
            }
            return new MusicCombineModel(null);
        }
    }

    /* loaded from: classes.dex */
    public static final class PoiDeserializer implements JsonDeserializer<PoiCombineModel> {
        @Override // com.google.gson.JsonDeserializer
        public final PoiCombineModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonElement jsonElement2;
            JsonElement jsonElement3;
            if (jsonElement != null) {
                try {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    if (asJsonObject != null && (jsonElement2 = asJsonObject.get("http_code")) != null && jsonElement2.getAsInt() == 200) {
                        Gson gson = new Gson();
                        if (asJsonObject == null) {
                            jsonElement3 = null;
                        } else {
                            jsonElement3 = asJsonObject.get("body");
                        }
                        String json = gson.toJson(jsonElement3);
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDeserializer());
                        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanDeserializer());
                        return new PoiCombineModel((PoiCollectionList) gsonBuilder.create().fromJson(json, PoiCollectionList.class));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.use108", "des2", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
                    return null;
                }
            }
            return new PoiCombineModel(null);
        }
    }

    /* loaded from: classes.dex */
    public static final class ShopDeserializer implements JsonDeserializer<ShopCombineModel> {
        @Override // com.google.gson.JsonDeserializer
        public final ShopCombineModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonElement jsonElement2;
            JsonElement jsonElement3;
            if (jsonElement != null) {
                try {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    if (asJsonObject != null && (jsonElement2 = asJsonObject.get("http_code")) != null && jsonElement2.getAsInt() == 200) {
                        Gson gson = new Gson();
                        if (asJsonObject == null) {
                            jsonElement3 = null;
                        } else {
                            jsonElement3 = asJsonObject.get("body");
                        }
                        String json = gson.toJson(jsonElement3);
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDeserializer());
                        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanDeserializer());
                        return new ShopCombineModel((CollectionGoodResponse) gsonBuilder.create().fromJson(json, CollectionGoodResponse.class));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.use104", "des2", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
                    return null;
                }
            }
            return new ShopCombineModel(null);
        }
    }

    /* loaded from: classes.dex */
    public static final class StickerDeserializer implements JsonDeserializer<StickerCombineModel> {
        @Override // com.google.gson.JsonDeserializer
        public final StickerCombineModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonElement jsonElement2;
            JsonElement jsonElement3;
            if (jsonElement != null) {
                try {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    if (asJsonObject != null && (jsonElement2 = asJsonObject.get("http_code")) != null && jsonElement2.getAsInt() == 200) {
                        Gson gson = new Gson();
                        if (asJsonObject == null) {
                            jsonElement3 = null;
                        } else {
                            jsonElement3 = asJsonObject.get("body");
                        }
                        String json = gson.toJson(jsonElement3);
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDeserializer());
                        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanDeserializer());
                        return new StickerCombineModel((C1341780kub) gsonBuilder.create().fromJson(json, C1341780kub.class));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.use76", "des2", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
                    return null;
                }
            }
            return new StickerCombineModel(null);
        }
    }

    /* loaded from: classes.dex */
    public static final class VideoDeserializer implements JsonDeserializer<VideoCombineModel> {
        @Override // com.google.gson.JsonDeserializer
        public final VideoCombineModel deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonElement jsonElement2;
            JsonElement jsonElement3;
            if (jsonElement != null) {
                try {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    if (asJsonObject != null && (jsonElement2 = asJsonObject.get("http_code")) != null && jsonElement2.getAsInt() == 200) {
                        Gson gson = new Gson();
                        if (asJsonObject == null) {
                            jsonElement3 = null;
                        } else {
                            jsonElement3 = asJsonObject.get("body");
                        }
                        String json = gson.toJson(jsonElement3);
                        GsonBuilder gsonBuilder = new GsonBuilder();
                        gsonBuilder.registerTypeAdapter(Integer.TYPE, new IntegerDeserializer());
                        gsonBuilder.registerTypeAdapter(Boolean.TYPE, new BooleanDeserializer());
                        return new VideoCombineModel((C02Q4) gsonBuilder.create().fromJson(json, C02Q4.class));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.use107", "des2", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
                    return null;
                }
            }
            return new VideoCombineModel(null);
        }
    }

    /* loaded from: classes.dex */
    public static final class BooleanDeserializer implements JsonDeserializer<Boolean> {
        @Override // com.google.gson.JsonDeserializer
        public final Boolean deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.use38", "des2", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
            }
            if (!Intrinsics.areEqual(json.getAsString(), "") && !Intrinsics.areEqual(json.getAsString(), "null")) {
                if (json.getAsNumber().intValue() != 0 && json.getAsInt() != 0) {
                    if (json.getAsNumber().intValue() == 1 || json.getAsInt() == 1) {
                        return Boolean.TRUE;
                    }
                    try {
                        return Boolean.valueOf(json.getAsBoolean());
                    } catch (UnsupportedOperationException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.col1.use38", "des2", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
                        throw new JsonSyntaxException(e2);
                    }
                }
                return Boolean.FALSE;
            }
            return Boolean.FALSE;
        }
    }

    /* loaded from: classes.dex */
    public static final class IntegerDeserializer implements JsonDeserializer<Integer> {
        @Override // com.google.gson.JsonDeserializer
        public final Integer deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.use40", "des2", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogUtil.LIZIZ("Deserializer bgv failed " + e);
            }
            if (!Intrinsics.areEqual(json.getAsString(), "") && !Intrinsics.areEqual(json.getAsString(), "null")) {
                if (Intrinsics.areEqual(json.getAsString(), "true")) {
                    return 1;
                }
                if (Intrinsics.areEqual(json.getAsString(), "false")) {
                    return 0;
                }
                try {
                    return Integer.valueOf(json.getAsInt());
                } catch (NumberFormatException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.col1.use40", "des2", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    throw new JsonSyntaxException(e2);
                }
            }
            return 0;
        }
    }
}
