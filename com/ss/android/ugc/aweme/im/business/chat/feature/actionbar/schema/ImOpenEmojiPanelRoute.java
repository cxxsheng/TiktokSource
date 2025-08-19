package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1734610v8C;
import X.C1734630v8E;
import X.C522410KUa;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* loaded from: classes29.dex */
public final class ImOpenEmojiPanelRoute implements IRouteAction {
    public static final C1734630v8E Companion = new Object() { // from class: X.0v8E
    };

    private final String getParam(String str, Uri uri, Bundle bundle) {
        if (bundle != null) {
            return bundle.getString(str);
        }
        if (uri != null) {
            return uri.getQueryParameter(str);
        }
        return null;
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        boolean z;
        Uri uri;
        int iLIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                uri = Uri.parse(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.imo7", "op", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            uri = null;
        }
        IMLog.i("ImOpenEmojiPanelRoute, uri = " + uri);
        if (uri == null) {
            return null;
        }
        String param = getParam("conversation_short_id", uri, bundle);
        if (param == null || param.length() == 0) {
            param = getParam("c_short_id", uri, bundle);
        }
        String param2 = getParam("target_tab", uri, bundle);
        if (param2 != null) {
            iLIZIZ = C522410KUa.LIZIZ(-1, param2);
        } else {
            iLIZIZ = 8;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImOpenEmojiPanelRoute, uri = ");
        sb.append(uri);
        sb.append(", cid = ");
        sb.append(param);
        sb.append(", targetTab = ");
        sb.append(iLIZIZ);
        IMLog.i(StringBuilderCache.release(sb));
        if (param == null || param.length() == 0) {
            return null;
        }
        EventBusWrapper.post(new C1734610v8C(param, iLIZIZ));
        return null;
    }
}
