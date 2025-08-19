package com.bytedance.android.shopping.abscontainer.arch.platform.toast;

import android.content.Context;
import android.text.TextUtils;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes53.dex */
public final class PlatformToast {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new PlatformToast$toast$1(context, str, null), 3, null);
    }
}
