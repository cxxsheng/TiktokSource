package com.ss.android.ugc.aweme.setting.ui.action;

import X.C0W1A;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.router.route.IRouteAction;
import com.bytedance.scene.Scene;

/* loaded from: classes13.dex */
public final class FindMyWayCanBeSearchedByShareRouter implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String queryParameter = Uri.parse(str).getQueryParameter(Scene.SCENE_SERVICE);
        if (queryParameter == null) {
            queryParameter = "";
        }
        C0W1A.LIZ(queryParameter);
        return Boolean.TRUE;
    }
}
