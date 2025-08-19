package com.bytedance.ies.android.loki_base.utils;

import X.C0G92;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.ies.android.loki_api.host.TemplateResource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TemplateResourceUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qyr] */
    public static final void actionWhenTemplateInfoReady(IHostResourceLoadDepend iHostResourceLoadDepend, String str, final Function1<? super TemplateResource, Unit> actions, final Function1<? super String, Unit> failActions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(failActions, "failActions");
        if (iHostResourceLoadDepend != 0 && str != null) {
            iHostResourceLoadDepend.LIZIZ(str, new C0G92() { // from class: X.0qyr
                @Override // X.C0G92
                public final void LIZ(TemplateResource tr) {
                    Intrinsics.checkNotNullParameter(tr, "tr");
                    actions.invoke(tr);
                }
            });
        }
    }
}
