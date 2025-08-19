package com.bytedance.android.livesdkapi.paramtransfer.produce;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.MetricTrackerData;
import com.bytedance.android.livesdkapi.paramtransfer.utils.RoomParamTransferUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class RoomParamsProduceManager {
    public JSONObject LIZ;
    public JSONObject LIZIZ;
    public List<MetricTrackerData> LIZJ;
    public List<BaseRoomParamsProducer> LIZLLL;
    public Function2<? super Set<?>, ? super Bundle, Unit> LJ;

    public final Function2<Set<?>, Bundle, Unit> getOnPutRoomParams() {
        return this.LJ;
    }

    public RoomParamsProduceManager() {
        RoomParamTransferUtils roomParamTransferUtils = RoomParamTransferUtils.INSTANCE;
        this.LIZ = roomParamTransferUtils.createJSONObject("{\"ecom_live_params\":{\"click\":{},\"common\":{},\"first_show\":{}},\"room_enter_params\":{\"click\":{},\"common\":{},\"first_show\":{}},\"live_extra_params\":{\"click\":{},\"common\":{},\"first_show\":{}},\"room_enter_ad_params\":{\"click\":{},\"common\":{},\"first_show\":{}},\"local_life_live_params\":{\"click\":{},\"common\":{},\"first_show\":{}},\"live_community_params\":{\"click\":{},\"common\":{},\"first_show\":{}}}", "", null);
        this.LIZIZ = roomParamTransferUtils.createJSONObject("{\"click\":{},\"common\":{},\"first_show\":{}}", "", null);
        this.LIZLLL = new ArrayList();
        this.LJ = new ALambdaS959S0100000_22(this, 24);
        LIZ();
    }

    public final void LIZ() {
        JSONObject jSONObjectOptJSONObject;
        List<BaseRoomParamsProducer> list = this.LIZLLL;
        if (list != null) {
            for (BaseRoomParamsProducer baseRoomParamsProducer : list) {
                if (Intrinsics.areEqual(baseRoomParamsProducer.LIZJ(), "live_event_params")) {
                    baseRoomParamsProducer.LIZIZ = this.LIZIZ;
                } else {
                    JSONObject jSONObject = this.LIZ;
                    if (jSONObject != null) {
                        jSONObjectOptJSONObject = jSONObject.optJSONObject(baseRoomParamsProducer.LIZJ());
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    baseRoomParamsProducer.LIZIZ = jSONObjectOptJSONObject;
                }
            }
        }
    }

    public final void addRoomParamsProducers(List<BaseRoomParamsProducer> list) {
        List<BaseRoomParamsProducer> list2;
        if (list != null && (list2 = this.LIZLLL) != null) {
            ((ArrayList) list2).addAll(list);
        }
    }
}
