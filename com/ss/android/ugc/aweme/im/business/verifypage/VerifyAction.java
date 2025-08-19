package com.ss.android.ugc.aweme.im.business.verifypage;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.sdk.verify.RealNameManager;

/* loaded from: classes54.dex */
public final class VerifyAction implements IRouteAction {
    public final String CODE = "code";
    public final String SCENCE = Scene.SCENE_SERVICE;

    public final String getCODE() {
        return this.CODE;
    }

    public final String getSCENCE() {
        return this.SCENCE;
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String string;
        String string2;
        if (bundle == null || (string = bundle.getString(this.CODE)) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (bundle == null || (string2 = bundle.getString(this.SCENCE)) == null) {
            string2 = "";
        }
        try {
            RealNameManager.LIZ(Integer.parseInt(string), string2);
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.verifypage.ver13", "op", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
