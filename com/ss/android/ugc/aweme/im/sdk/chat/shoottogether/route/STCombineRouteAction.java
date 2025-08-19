package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.route;

import X.C0MHJ;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;

/* loaded from: classes6.dex */
public final class STCombineRouteAction implements IRouteAction {
    public static final C0MHJ Companion = new Object() { // from class: X.0MHJ
    };

    private final String getParam(String str, Uri uri, Bundle bundle) {
        try {
            if (bundle != null) {
                return bundle.getString(str);
            }
            if (uri != null) {
                return uri.getQueryParameter(str);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.sho19.rou.stc", "gpar", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    @Override // com.bytedance.router.route.IRouteAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object open(android.content.Context r16, java.lang.String r17, android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.route.STCombineRouteAction.open(android.content.Context, java.lang.String, android.os.Bundle):java.lang.Object");
    }
}
