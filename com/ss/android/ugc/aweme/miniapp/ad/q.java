package com.ss.android.ugc.aweme.miniapp.ad;

import android.content.Context;
import com.ss.android.ugc.aweme.miniapp.ad.MiniAppAdOpenUtils;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final /* synthetic */ class q implements MiniAppAdOpenUtils.DeepLinkLogFunction {
    public final /* synthetic */ AdInfo LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ Context LIZJ;
    public final /* synthetic */ JSONObject LIZLLL;

    public /* synthetic */ q(Context context, AdInfo adInfo, String str, JSONObject jSONObject) {
        this.LIZ = adInfo;
        this.LIZIZ = str;
        this.LIZJ = context;
        this.LIZLLL = jSONObject;
    }
}
