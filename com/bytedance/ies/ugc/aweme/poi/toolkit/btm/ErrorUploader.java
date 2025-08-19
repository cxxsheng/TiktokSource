package com.bytedance.ies.ugc.aweme.poi.toolkit.btm;

import X.C1002310c54;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.Npth;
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

    public static void LIZ(View view, String abcd) throws JSONException {
        String pageId;
        PageFinder pageFinderVia;
        Intrinsics.checkNotNullParameter(abcd, "abcd");
        if (view == null || (pageFinderVia = PageFinder.via(view)) == null || (pageId = BtmSDK.INSTANCE.getPageId(pageFinderVia)) == null) {
            pageId = "";
        }
        Npth.addTag("poi_btm", abcd);
        Npth.addTag("poi_btm_pageId", pageId);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("poi_btm", abcd);
        linkedHashMap.put("poi_btm_pageId", pageId);
        Ensure.ensureNotReachHere(new BtmException("POI_BTM_EXCEPTION"), "POI_BTM_EXCEPTION", linkedHashMap);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scene_type", "sendpoilog_btm_view_not_in_window");
        jSONObject.put("error_description", abcd);
        jSONObject.put("extra_string", pageId);
        C1002310c54.LIZLLL("poi_fata_error", jSONObject);
    }
}
