package com.ss.android.ugc.aweme.commercialize.service;

import X.C12YV;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class SendTrackServiceImpl implements ISendTrackService {
    public static volatile SendTrackServiceImpl LIZIZ;

    public static SendTrackServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (SendTrackServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SendTrackServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static ISendTrackService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISendTrackService.class, false);
        if (serviceFromMap != null) {
            return (ISendTrackService) serviceFromMap;
        }
        return LIZLLL();
    }

    public final void LJ(UrlModel urlModel, String str, long j) {
        C12YV.LIZJ("click", urlModel, Long.valueOf(j), str);
    }

    public final void LJFF(UrlModel urlModel, String str, long j) {
        C12YV.LIZJ("show", urlModel, Long.valueOf(j), str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ISendTrackService
    public final void LIZ(String str, UrlModel urlModel, Long l, String str2) {
        C12YV.LIZJ(str, urlModel, l, str2);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ISendTrackService
    public final void track(String str, List<String> list, Long l, String str2) {
        if (str == null) {
            return;
        }
        C12YV.LIZLLL(str, list, l, str2);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ISendTrackService
    public final void LIZIZ(String str, Long l, String str2, JSONObject jSONObject) {
        Pair pairLIZ = C12YV.LIZ(l, true, str, str2);
        if (((Boolean) pairLIZ.getFirst()).booleanValue()) {
            Intrinsics.checkNotNull(str);
            C12YV.LJFF(str, (List) pairLIZ.getSecond(), l, str2, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ISendTrackService
    public final void track(String trackLabel, List<String> list, Long l, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        C12YV.LJ(trackLabel, list, l, str, jSONObject);
    }
}
