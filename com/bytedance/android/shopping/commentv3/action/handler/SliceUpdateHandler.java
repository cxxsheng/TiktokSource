package com.bytedance.android.shopping.commentv3.action.handler;

import X.AbstractC20562515Rk;
import X.C15SU;
import X.C20562215Rh;
import X.C20563315Rs;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.shopping.commentv3.action.ActionType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SliceUpdateHandler extends AbstractC20562515Rk<C15SU> {
    public static final Map<String, SlcTemplateViewInfo> LJI = new LinkedHashMap();
    public final String LJFF = ActionType.SLICE_UPDATE.getType();

    @Override // X.AbstractC20562515Rk
    public final String LIZIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC20562515Rk
    public final void LJ(C20562215Rh handleActionParams) {
        Map<?, ?> mapLIZIZ;
        SlcTemplateViewInfo slcTemplateViewInfo;
        Object obj;
        Intrinsics.checkNotNullParameter(handleActionParams, "handleActionParams");
        String strLIZJ = C20563315Rs.LIZJ(handleActionParams.LIZ);
        if (strLIZJ == null || (mapLIZIZ = C20563315Rs.LIZIZ(handleActionParams.LIZ)) == null || (slcTemplateViewInfo = (SlcTemplateViewInfo) ((LinkedHashMap) LJI).get(strLIZJ)) == null) {
            return;
        }
        Map<String, Object> dataCtx = slcTemplateViewInfo.getTemplateContext().getDataCtx();
        Map map = null;
        if (dataCtx != null) {
            obj = dataCtx.get("data");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            map = (Map) obj;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(String.valueOf(entry.getKey()), entry.getValue());
            }
        }
        for (Map.Entry<?, ?> entry2 : mapLIZIZ.entrySet()) {
            linkedHashMap.put(String.valueOf(entry2.getKey()), entry2.getValue());
        }
        slcTemplateViewInfo.bindData(SliceRender.LIZ(linkedHashMap), strLIZJ);
    }

    public static final class Companion {
        public static SlcCommonAction LIZ(String sliceId, Map inComingData) {
            Intrinsics.checkNotNullParameter(sliceId, "sliceId");
            Intrinsics.checkNotNullParameter(inComingData, "inComingData");
            return new SlcCommonAction(ActionType.SLICE_UPDATE.getType(), MapsKt__MapsKt.mapOf(TuplesKt.to("slice_id", sliceId), TuplesKt.to("incoming_data", inComingData)));
        }

        public static void LIZIZ(String sliceId, SlcTemplateViewInfo slice) {
            Intrinsics.checkNotNullParameter(sliceId, "sliceId");
            Intrinsics.checkNotNullParameter(slice, "slice");
            Map<String, SlcTemplateViewInfo> map = SliceUpdateHandler.LJI;
            CollectionsKt__MutableCollectionsKt.removeAll(((LinkedHashMap) map).entrySet(), new ALambdaS891S0100000_7(slice, 296));
            map.put(sliceId, slice);
        }
    }
}
