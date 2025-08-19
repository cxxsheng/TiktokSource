package com.bytedance.locallife.biz.btm;

import X.C1015280cPz;
import android.view.View;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ErrorUploader {
    public static final /* synthetic */ int LIZ = 0;

    public static final class BtmException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BtmException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public static void LIZ(View view, String abcd, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(abcd, "abcd");
        String strLJ = HostServiceUtilsKt.LJIIL().LJ(view, obj);
        HostServiceUtilsKt.LJJLIIIJJI().LIZ("poi_btm", abcd);
        HostServiceUtilsKt.LJJLIIIJJI().LIZ("poi_btm_pageId", strLJ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("poi_btm", abcd);
        linkedHashMap.put("poi_btm_pageId", strLJ);
        HostServiceUtilsKt.LJJLIIIJJI().ensureNotReachHere(new BtmException("POI_BTM_EXCEPTION"), "POI_BTM_EXCEPTION", linkedHashMap);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scene_type", "sendpoilog_btm_view_not_in_window");
        jSONObject.put("error_description", abcd);
        jSONObject.put("extra_string", strLJ);
        C1015280cPz.LIZLLL("poi_fata_error", jSONObject);
    }
}
