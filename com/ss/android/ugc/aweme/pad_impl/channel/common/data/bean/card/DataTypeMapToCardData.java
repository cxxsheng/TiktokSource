package com.ss.android.ugc.aweme.pad_impl.channel.common.data.bean.card;

import X.C0CYO;
import X.C10AW;
import X.C10B1;
import X.C10C9;
import X.C10CG;
import X.C1315710kEY;
import X.C19244510Am;
import X.C19244810Ap;
import X.C19245710Ay;
import X.C19245910Ba;
import X.C19247810Bt;
import X.C409550Fuw;
import X.C409560Fux;
import X.C411130FxU;
import X.C427090Gi8;
import X.C831120WcF;
import X.C941770aVQ;
import X.InterfaceC19245210At;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.bean.episode.EpisodeInfo;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelSectionHeaderType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.SeriesStructV2;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DataTypeMapToCardData {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(461));
    public static final Map<Integer, Class<?>> LIZIZ = MapsKt__MapsKt.mapOf(new Pair(Integer.valueOf(PadChannelSectionHeaderType.NORMAL.getValue()), C10AW.class), new Pair(Integer.valueOf(PadChannelSectionHeaderType.MIX.getValue()), C10AW.class), new Pair(Integer.valueOf(PadChannelSectionHeaderType.REFRESH.getValue()), C10AW.class), new Pair(Integer.valueOf(PadChannelSectionHeaderType.FILTER.getValue()), C411130FxU.class), new Pair(Integer.valueOf(PadChannelSectionHeaderType.NEW_YEAR_SHOW.getValue()), C10AW.class), new Pair(Integer.valueOf(PadChannelSectionHeaderType.LIMITED_TIME_FREE.getValue()), C10AW.class), new Pair(Integer.valueOf(PadChannelSectionHeaderType.BUTTON.getValue()), C10AW.class), new Pair(Integer.valueOf(PadChannelSectionHeaderType.MORE.getValue()), C10AW.class), new Pair(Integer.valueOf(PadChannelSectionHeaderType.CHILD_AWEME_MORE.getValue()), C10AW.class), new Pair(Integer.valueOf(PadChannelSectionHeaderType.NO.getValue()), null));
    public static final Map<Integer, Class<?>> LIZJ = MapsKt__MapsKt.mapOf(new Pair(Integer.valueOf(PadChannelCardDataType.AWEME.getValue()), Aweme.class), new Pair(Integer.valueOf(PadChannelCardDataType.XIGUA.getValue()), C409550Fuw.class), new Pair(Integer.valueOf(PadChannelCardDataType.CAMPAIGN.getValue()), C409560Fux.class), new Pair(Integer.valueOf(PadChannelCardDataType.EPISODE.getValue()), EpisodeInfo.class), new Pair(Integer.valueOf(PadChannelCardDataType.SERIES.getValue()), SeriesStructV2.class), new Pair(Integer.valueOf(PadChannelCardDataType.APPOINTMENT.getValue()), C427090Gi8.class), new Pair(Integer.valueOf(PadChannelCardDataType.BANNER.getValue()), C10C9.class), new Pair(Integer.valueOf(PadChannelCardDataType.VAJRA.getValue()), C0CYO.class), new Pair(Integer.valueOf(PadChannelCardDataType.LIVE_ROOM.getValue()), Room.class), new Pair(Integer.valueOf(PadChannelCardDataType.LONG_VIDEO.getValue()), C10CG.class), new Pair(Integer.valueOf(PadChannelCardDataType.MINI_GAME.getValue()), C19245910Ba.class), new Pair(Integer.valueOf(PadChannelCardDataType.HISTORY.getValue()), C831120WcF.class), new Pair(Integer.valueOf(PadChannelCardDataType.TEEN_ALBUM.getValue()), C1315710kEY.class), new Pair(Integer.valueOf(PadChannelCardDataType.SKYLIGHT_GAME.getValue()), C19245710Ay.class), new Pair(Integer.valueOf(PadChannelCardDataType.SKYLIGHT_LIVE.getValue()), C10B1.class), new Pair(Integer.valueOf(PadChannelCardDataType.WEBCAST_LIVE_BANNER.getValue()), C941770aVQ.class), new Pair(Integer.valueOf(PadChannelCardDataType.BANNER_LIVE_REPLAY.getValue()), C941770aVQ.class));
    public static final JsonDeserializer<C19244810Ap> LIZLLL;
    public static final JsonDeserializer<C19244510Am> LJ;
    public static final Gson LJFF;

    static {
        JsonDeserializer jsonDeserializer = new JsonDeserializer() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.common.data.bean.card.DataTypeMapToCardData$deserializer$1
            @Override // com.google.gson.JsonDeserializer
            public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
                Integer numValueOf;
                Integer numValueOf2;
                JsonElement jsonElement2;
                JsonElement jsonElement3;
                Object objFromJson;
                C19247810Bt c19247810Bt;
                JsonElement jsonElement4;
                JsonElement jsonElement5;
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                if (asJsonObject != null && (jsonElement5 = asJsonObject.get("data_type")) != null) {
                    numValueOf = Integer.valueOf(jsonElement5.getAsInt());
                } else {
                    numValueOf = null;
                }
                if (asJsonObject != null && (jsonElement4 = asJsonObject.get("card_style")) != null) {
                    numValueOf2 = Integer.valueOf(jsonElement4.getAsInt());
                } else {
                    numValueOf2 = null;
                }
                if (asJsonObject != null) {
                    jsonElement2 = asJsonObject.get("card_data");
                } else {
                    jsonElement2 = null;
                }
                if (asJsonObject != null) {
                    jsonElement3 = asJsonObject.get("cover_label_info");
                } else {
                    jsonElement3 = null;
                }
                if (jsonElement2 != null) {
                    Map<Integer, Class<?>> map = DataTypeMapToCardData.LIZJ;
                    if (map.containsKey(numValueOf)) {
                        Class<?> cls = map.get(numValueOf);
                        if (cls != null) {
                            objFromJson = GsonProtectorUtils.fromJson(GsonUtil.getGson(), jsonElement2, (Class<Object>) cls);
                        } else {
                            objFromJson = null;
                        }
                        try {
                            c19247810Bt = (C19247810Bt) GsonProtectorUtils.fromJson(GsonUtil.getGson(), jsonElement3, C19247810Bt.class);
                        } catch (JsonSyntaxException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.dat.be.car.DataTypeMapToCardData$deserializer$1", "des2", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(6, "DataTypeMapToCardData", e.getMessage());
                            c19247810Bt = null;
                        }
                        Intrinsics.checkNotNull(numValueOf2);
                        int iIntValue = numValueOf2.intValue();
                        Intrinsics.checkNotNull(numValueOf);
                        return new C19244810Ap(null, iIntValue, numValueOf.intValue(), objFromJson, null, null, 0, c19247810Bt);
                    }
                }
                return GsonProtectorUtils.fromJson(GsonUtil.getGson(), (JsonElement) asJsonObject, C19244810Ap.class);
            }
        };
        LIZLLL = jsonDeserializer;
        JsonDeserializer jsonDeserializer2 = new JsonDeserializer() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.common.data.bean.card.DataTypeMapToCardData$sectionHeaderDeserializer$1
            @Override // com.google.gson.JsonDeserializer
            public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
                Integer numValueOf;
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                InterfaceC19245210At interfaceC19245210At = null;
                if (asJsonObject != null) {
                    JsonElement jsonElement2 = asJsonObject.get("header_type");
                    if (jsonElement2 != null) {
                        numValueOf = Integer.valueOf(jsonElement2.getAsInt());
                    } else {
                        numValueOf = null;
                        if (asJsonObject != null) {
                        }
                    }
                    JsonElement jsonElement3 = asJsonObject.get("header_data");
                    if (jsonElement3 != null) {
                        Map<Integer, Class<?>> map = DataTypeMapToCardData.LIZIZ;
                        if (map.containsKey(numValueOf)) {
                            Class<?> cls = map.get(numValueOf);
                            if (cls != null) {
                                interfaceC19245210At = (InterfaceC19245210At) GsonProtectorUtils.fromJson(GsonUtil.getGson(), jsonElement3, (Class) cls);
                            }
                            return new C19244510Am(numValueOf, interfaceC19245210At);
                        }
                    }
                }
                return GsonProtectorUtils.fromJson(GsonUtil.getGson(), (JsonElement) asJsonObject, C19244510Am.class);
            }
        };
        LJ = jsonDeserializer2;
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(C19244810Ap.class, jsonDeserializer);
        gsonBuilder.registerTypeAdapter(C19244510Am.class, jsonDeserializer2);
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        LJFF = gsonCreate;
    }

    public static Object LIZ(Class service) {
        Intrinsics.checkNotNullParameter(service, "service");
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        return iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).addConverterFactory(GsonConverterFactory.create(LJFF)).build().create(service);
    }
}
