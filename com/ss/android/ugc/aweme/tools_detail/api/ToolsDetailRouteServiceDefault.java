package com.ss.android.ugc.aweme.tools_detail.api;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ToolsDetailRouteServiceDefault implements ToolsDetailRouteService {
    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService
    public final void LIZ(Context context, Aweme aweme, String image_template_id, String str, String enterFrom, String groupId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(image_template_id, "image_template_id");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService
    public final void LIZIZ(Context context, Aweme aweme, Bundle extras, String str, String str2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(extras, "extras");
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService
    public final void LIZJ(Bundle bundle, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService
    public final void LIZLLL(Context context, String mvId, String enterFrom, String groupId, int i, String str, int i2, String mvSource, int i3, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(mvSource, "mvSource");
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService
    public final void LJ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }
}
