package com.ss.android.ugc.aweme.im.sdk.group.review;

import X.C0FXF;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C557210LmW;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* loaded from: classes54.dex */
public final class EnterGroupApplyFloatingBarClickAction implements IRouteAction {
    public static final C0FXF Companion = new Object() { // from class: X.0FXF
    };
    public static final IMModuleTag TAG = IMModuleTag.NewFloatingBarClick;

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        IMModuleTag iMModuleTag = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open: url: ");
        sb.append(str);
        sb.append(", extra: ");
        sb.append(bundle);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("enter_from");
                if (queryParameter != null && queryParameter.length() != 0) {
                    String queryParameter2 = uri.getQueryParameter("conversation_id");
                    if (queryParameter2 != null && queryParameter2.length() != 0) {
                        Activity activityLJ = C1740710vI2.LJ();
                        if (activityLJ != null && C1723450uqC.LIZ().LJII(queryParameter2) != null) {
                            C557210LmW.LIZ(activityLJ, queryParameter2, queryParameter);
                        }
                        return null;
                    }
                    IMLog2.LIZJ(TAG, "open: cid is null or empty");
                    return null;
                }
                IMLog2.LIZJ(TAG, "open: enter_from is null or empty");
                return null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.rev3.EnterGroupApplyFloatingBarClickAction", "op", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZJ(TAG, String.valueOf(e.getMessage()));
        }
        return null;
    }
}
