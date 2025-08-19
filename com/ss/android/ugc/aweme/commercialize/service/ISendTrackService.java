package com.ss.android.ugc.aweme.commercialize.service;

import X.C930390aD4;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface ISendTrackService {
    public static final C930390aD4 LIZ = C930390aD4.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.commercialize.service.ISendTrackService$-CC, reason: invalid class name */
    /* loaded from: classes26.dex */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static ISendTrackService get() {
            ISendTrackService.LIZ.getClass();
            return C930390aD4.LIZ();
        }
    }

    void LIZ(String str, UrlModel urlModel, Long l, String str2);

    void LIZIZ(String str, Long l, String str2, JSONObject jSONObject);

    void track(String str, List<String> list, Long l, String str2);

    void track(String str, List<String> list, Long l, String str2, JSONObject jSONObject);
}
