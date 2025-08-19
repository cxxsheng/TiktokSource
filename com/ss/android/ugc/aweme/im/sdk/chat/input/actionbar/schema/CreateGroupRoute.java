package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C0FF8;
import X.C0FSW;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CreateGroupRoute extends BaseActionbarRoute {
    public static final C0FSW Companion = new Object() { // from class: X.0FSW
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return !TextUtils.isEmpty(getParam("invite_uid"));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.TRUE;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = getParam("invite_uid");
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "create_group_acb";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS481S0200000_8(context, this, 82));
        return Boolean.TRUE;
    }
}
