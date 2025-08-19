package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C1754050vdY;
import android.content.Context;
import android.os.Bundle;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VirtualAvatarEntryTopWindowClickRoute extends BaseActionbarRoute {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public /* bridge */ /* synthetic */ Object doAction(Context context, String str, Bundle bundle) {
        m922doAction(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* renamed from: doAction, reason: collision with other method in class */
    public void m922doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return;
        }
        C1754050vdY.LJ().LIZ.storeBoolean("show_virtual_entrance_dot", false);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getInteraction().LIZ(context, "message", "online_board_guide", null, platformAbility.getAccount().getCurUser(), false);
    }
}
