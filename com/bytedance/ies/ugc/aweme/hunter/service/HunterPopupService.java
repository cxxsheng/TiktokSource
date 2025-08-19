package com.bytedance.ies.ugc.aweme.hunter.service;

import X.C0CZZ;
import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.popup.HunterPopup;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class HunterPopupService implements IHunterPopupService {
    public static volatile HunterPopupService LIZIZ;

    public static HunterPopupService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (HunterPopupService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HunterPopupService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.hunter.service.IHunterPopupService
    public final void LIZ(Context context, Uri uri, C0CZZ c0czz) {
        String str;
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        HunterPopup.Companion companion = HunterPopup.Companion;
        JSONObject jSONObject = null;
        if (c0czz != null) {
            str = c0czz.LIZ;
            jSONObject = c0czz.LIZIZ;
        } else {
            str = null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (c0czz == null || (linkedHashMap = c0czz.LIZJ) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        companion.showPopup(context, uri, null, new HunterDynamicData(str, jSONObject, null, linkedHashMap2, linkedHashMap, null, new LinkedHashMap(), null, 512), null);
    }
}
