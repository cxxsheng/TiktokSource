package com.ss.android.ugc.aweme.im.sdk.relations;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SchoolDailyTopWindowClickRoute extends BaseActionbarRoute {
    public boolean isUpdate;
    public int position;
    public String schoolId = "";

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public /* bridge */ /* synthetic */ Object doAction(Context context, String str, Bundle bundle) {
        m921doAction(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* renamed from: doAction, reason: collision with other method in class */
    public void m921doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return;
        }
        this.isUpdate = bundle.getBoolean("has_updated");
        this.schoolId = String.valueOf(bundle.getString("school_id"));
        PlatformAbility.LIZIZ.getSchool().LJ((Activity) context, this.schoolId, new ALambdaS903S0100000_19(context, 503));
    }
}
