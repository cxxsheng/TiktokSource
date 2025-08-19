package com.ss.android.ugc.aweme.commercialize;

import X.AnonymousClass1980;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class LegacyCommercializeServiceImpl implements ILegacyCommercializeService {
    public static volatile LegacyCommercializeServiceImpl LIZIZ;
    public AdsUriJumperServiceImpl LIZ;

    public static LegacyCommercializeServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (LegacyCommercializeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LegacyCommercializeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.ILegacyCommercializeService
    public final IAdsUriJumperService LJIIIZ() {
        if (this.LIZ == null) {
            this.LIZ = new AdsUriJumperServiceImpl();
        }
        return this.LIZ;
    }

    public static ILegacyCommercializeService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILegacyCommercializeService.class, false);
        if (serviceFromMap != null) {
            return (ILegacyCommercializeService) serviceFromMap;
        }
        return LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    @Override // com.ss.android.ugc.aweme.commercialize.ILegacyCommercializeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean LJII(android.content.Context r5, com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.ad.container.api.IAdContainerService r3 = com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider.LIZ()
            X.0qRM r2 = new X.0qRM
            r2.<init>()
            r2.LIZ = r5
            r2.LJIIIIZZ = r6
            if (r6 == 0) goto L22
            boolean r0 = r6.isAd()
            r1 = 0
            if (r0 == 0) goto L23
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)
            if (r0 == 0) goto L23
            boolean r0 = r0.getUseOrdinaryWeb()
            if (r0 == 0) goto L23
        L22:
            r1 = 1
        L23:
            r2.LJ = r1
            X.0qRL r0 = r2.LIZ()
            boolean r0 = r3.LJIILIIL(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.LegacyCommercializeServiceImpl.LJII(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.ILegacyCommercializeService
    public final void LJIIJ(UrlModel urlModel, Long l, String str) {
        ISendTrackService.CC.get().LIZ("click", urlModel, l, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.ILegacyCommercializeService
    public final void LJIIIIZZ(Context context, Aweme aweme, String str) throws JSONException {
        AnonymousClass1980.LIZ.getClass();
        JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context, aweme, null, true);
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObjectLJIILJJIL.put("refer", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lfecom1adcl", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        AnonymousClass1980.LIZ.getClass();
        AnonymousClass1980.LJJZ(context, aweme, "click", jSONObjectLJIILJJIL);
    }
}
