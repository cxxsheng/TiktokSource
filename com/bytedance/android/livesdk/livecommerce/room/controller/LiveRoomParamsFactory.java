package com.bytedance.android.livesdk.livecommerce.room.controller;

import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.model.response.RoomInfo;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class LiveRoomParamsFactory implements AbsBaseParams.Factory {
    public final String LIZ;
    public final ECRoomState LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;
    public final Function0<String> LJFF;
    public final Function0<Boolean> LJI;
    public final Function0<Unit> LJII;
    public final Function0<Boolean> LJIIIIZZ;
    public final Function0<Integer> LJIIIZ;
    public final Function0<RoomInfo> LJIIJ;
    public final JSONObject LJIIJJI;
    public final Function0<Integer> LJIIL;

    @Override // com.bytedance.android.ec.common.api.jump.model.AbsBaseParams.Factory
    public final <T extends AbsBaseParams> T create(KClass<T> modelClass) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(modelClass, Reflection.getOrCreateKotlinClass(LiveRoomParams.class))) {
            String roomId = this.LIZIZ.getRoomId();
            String str = this.LIZ;
            String roomAnchorId = this.LIZIZ.getRoomAnchorId();
            String roomAnchorSecId = this.LIZIZ.getRoomAnchorSecId();
            ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 187);
            String str2 = this.LIZLLL;
            Map<String, String> reportParams = this.LIZIZ.getReportParams();
            return new LiveRoomParams(roomId, str, roomAnchorId, roomAnchorSecId, aLambdaS845S0100000_14, str2, reportParams, this.LIZIZ.getEnterRoomParams(), this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, roomId, roomAnchorId, roomAnchorSecId, reportParams, this.LJIIJ, this.LJIIJJI, this.LJIIL);
        }
        Object objNewInstance = JvmClassMappingKt.getJavaClass((KClass) modelClass).newInstance();
        Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
        return (T) objNewInstance;
    }

    public LiveRoomParamsFactory(String roomUniqueKey, ECRoomState roomState, Function0<Boolean> isLiveRoomPortraitMode, String ecomSceneId, JSONObject jSONObject, Function0<String> hourlyPurchaseShopId, Function0<Boolean> shouldShowAddressNotice, Function0<Unit> hasShowNoticeInShop, Function0<Boolean> isHourArrivedRoom, Function0<Integer> roomType, Function0<RoomInfo> roomInfo, JSONObject jSONObject2, Function0<Integer> instantType) {
        Intrinsics.checkNotNullParameter(roomUniqueKey, "roomUniqueKey");
        Intrinsics.checkNotNullParameter(roomState, "roomState");
        Intrinsics.checkNotNullParameter(isLiveRoomPortraitMode, "isLiveRoomPortraitMode");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(hourlyPurchaseShopId, "hourlyPurchaseShopId");
        Intrinsics.checkNotNullParameter(shouldShowAddressNotice, "shouldShowAddressNotice");
        Intrinsics.checkNotNullParameter(hasShowNoticeInShop, "hasShowNoticeInShop");
        Intrinsics.checkNotNullParameter(isHourArrivedRoom, "isHourArrivedRoom");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(instantType, "instantType");
        this.LIZ = roomUniqueKey;
        this.LIZIZ = roomState;
        this.LIZJ = isLiveRoomPortraitMode;
        this.LIZLLL = ecomSceneId;
        this.LJ = jSONObject;
        this.LJFF = hourlyPurchaseShopId;
        this.LJI = shouldShowAddressNotice;
        this.LJII = hasShowNoticeInShop;
        this.LJIIIIZZ = isHourArrivedRoom;
        this.LJIIIZ = roomType;
        this.LJIIJ = roomInfo;
        this.LJIIJJI = jSONObject2;
        this.LJIIL = instantType;
    }
}
