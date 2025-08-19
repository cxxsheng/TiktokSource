package com.ss.android.ugc.gamora.editor.filter;

import X.C0R7N;
import X.C2268221DjV;
import X.C858903Hc;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes9.dex */
public final class EditFilterDataMigrationHelperKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(Activity activity, C0R7N editFilterApi) {
        Intent intent;
        String stringExtra;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(editFilterApi, "editFilterApi");
        if ((activity instanceof FragmentActivity) && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra("image_filter_id_from_external")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra)) != null) {
            intOrNull.intValue();
            C2268221DjV.LIZ().LJJZZI().LJI().LJIIL().LIZLLL().observe((LifecycleOwner) activity, new C858903Hc(new ALambdaS239S0300000_16(intOrNull, editFilterApi, activity, 343)));
        }
    }
}
