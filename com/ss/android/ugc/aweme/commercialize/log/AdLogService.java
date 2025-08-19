package com.ss.android.ugc.aweme.commercialize.log;

import X.C12YT;
import X.C19811412Wn;
import X.C19818012Zb;
import X.C19818112Zc;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdLogService implements IAdLogService {
    public static volatile AdLogService LIZ;

    public static AdLogService LJII() {
        if (LIZ == null) {
            synchronized (AdLogService.class) {
                if (LIZ == null) {
                    LIZ = new AdLogService();
                }
            }
        }
        return LIZ;
    }

    public static IAdLogService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLogService.class, false);
        if (serviceFromMap != null) {
            return (IAdLogService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogService
    public final C19818112Zc LJ(String tag, AwemeRawAd awemeRawAd, String label, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        return C19818012Zb.LIZIZ(tag, label, awemeRawAd, str, Boolean.FALSE, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogService
    public final void LJFF(String tag, String label, String cid, JSONObject extJson) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(extJson, "extJson");
        Intrinsics.checkNotNullParameter(cid, "cid");
        C12YT.LIZ(tag, label, cid, null, 0L, extJson);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogService
    public final C19818112Zc onAdEventWithRefer(String tag, String label, AwemeRawAd awemeRawAd, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        C19818112Zc c19818112ZcLIZIZ = C19818012Zb.LIZIZ(tag, label, awemeRawAd, null, Boolean.FALSE, null);
        c19818112ZcLIZIZ.LIZLLL(str, "refer");
        return c19818112ZcLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogService
    public void onV1AdEvent(String tag, String label, JSONObject extJson, AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(extJson, "extJson");
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        C19811412Wn.onV1AdEvent(tag, label, extJson, awemeRawAd);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogService
    public final C19818112Zc LIZ(String tag, String label, String creativeId, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        return C19818012Zb.LIZJ(tag, label, creativeId, str, str2, str3, Boolean.FALSE, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogService
    public final C19818112Zc LIZIZ(String tag, String label, AwemeRawAd awemeRawAd, String str, Boolean bool, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        return C19818012Zb.LIZIZ(tag, label, awemeRawAd, str, bool, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogService
    public final void LIZLLL(String tag, String label, String creativeId, String str, long j, JSONObject extJson) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(extJson, "extJson");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        C12YT.LIZ(tag, label, creativeId, str, j, extJson);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogService
    public final C19818112Zc LIZJ(String tag, String label, String creativeId, String str, String str2, String str3, Boolean bool, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        return C19818012Zb.LIZJ(tag, label, creativeId, str, str2, str3, bool, jSONObject);
    }
}
