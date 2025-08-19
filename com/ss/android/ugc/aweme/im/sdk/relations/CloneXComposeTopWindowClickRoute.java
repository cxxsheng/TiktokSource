package com.ss.android.ugc.aweme.im.sdk.relations;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CloneXComposeTopWindowClickRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public /* bridge */ /* synthetic */ Object doAction(Context context, String str, Bundle bundle) {
        m917doAction(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* renamed from: doAction, reason: collision with other method in class */
    public void m917doAction(Context context, String url, Bundle bundle) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return;
        }
        try {
            queryParameter = Uri.parse(url).getQueryParameter("enter_from");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.clo74", "doact", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (queryParameter == null) {
            queryParameter = "online_board_personal_avatar";
        }
        PlatformAbility.LIZIZ.getInteraction().LIZIZ(context, new ArrayList(), null, queryParameter);
    }
}
