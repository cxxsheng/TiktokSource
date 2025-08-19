package com.ss.android.ugc.aweme.search.ai.specificbiz.service;

import X.C0Z8X;
import X.C3268018l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService;
import com.ss.android.ugc.aweme.search.icon.DynamicImageSetting;
import com.ss.android.ugc.aweme.search.icon.SearchImageHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAiUiService implements ISearchAiUiService {
    public static volatile SearchAiUiService LIZ;

    public static SearchAiUiService LJFF() {
        if (LIZ == null) {
            synchronized (SearchAiUiService.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiUiService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService
    public final boolean LIZLLL() {
        boolean z = C3268018l.LIZ;
        return C3268018l.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService
    public final String LJ() {
        LinkedTreeMap<String, String> linkedTreeMap;
        Map<String, LinkedTreeMap<String, String>> mapLIZ = DynamicImageSetting.LIZ();
        if (mapLIZ != null && (linkedTreeMap = mapLIZ.get("ai_entrance_button")) != null) {
            return linkedTreeMap.get(MiPushMessage.KEY_TITLE);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService
    public final Drawable LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SearchImageHelper.LIZIZ(context, "ai_vision_panel_title", true, false, 8);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService
    public final Drawable LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SearchImageHelper.LIZIZ(context, "ai_top1_loading", false, false, 12);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService
    public final String LIZJ(Context context) {
        LinkedTreeMap<String, String> linkedTreeMap;
        LinkedTreeMap<String, String> linkedTreeMap2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0Z8X.LIZ(context)) {
            Map<String, LinkedTreeMap<String, String>> mapLIZ = DynamicImageSetting.LIZ();
            if (mapLIZ != null && (linkedTreeMap2 = mapLIZ.get("ai_entrance_button")) != null) {
                return linkedTreeMap2.get("dark_url");
            }
            return null;
        }
        Map<String, LinkedTreeMap<String, String>> mapLIZ2 = DynamicImageSetting.LIZ();
        if (mapLIZ2 != null && (linkedTreeMap = mapLIZ2.get("ai_entrance_button")) != null) {
            return linkedTreeMap.get("light_url");
        }
        return null;
    }
}
