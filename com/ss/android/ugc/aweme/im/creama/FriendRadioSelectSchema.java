package com.ss.android.ugc.aweme.im.creama;

import X.C1844230xz0;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;

/* loaded from: classes31.dex */
public final class FriendRadioSelectSchema implements IRouteAction {
    public static final C1844230xz0 Companion = new Object() { // from class: X.0xz0
    };

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        Uri uri = Uri.parse(str);
        Bundle bundle2 = new Bundle();
        String queryParameter = uri.getQueryParameter("enter_from");
        String queryParameter2 = uri.getQueryParameter("action_type");
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("pineapple", false);
        bundle2.putString("enter_from", queryParameter);
        bundle2.putBoolean("pineapple", booleanQueryParameter);
        bundle2.putString("action_type", queryParameter2);
        bundle2.putString("origin_scheme", str);
        bundle2.putInt("key_member_list_type", 38);
        EnterRelationParams.V2.getClass();
        EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(38, null);
        builderLIZ.LIZ.f10894Y = 0;
        builderLIZ.LIZ(bundle2);
        RelationSelectActivity.Z3(context, builderLIZ.LIZ);
        return null;
    }
}
