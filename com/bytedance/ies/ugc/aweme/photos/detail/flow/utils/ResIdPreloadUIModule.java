package com.bytedance.ies.ugc.aweme.photos.detail.flow.utils;

import X.C1688480tvn;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class ResIdPreloadUIModule extends ResIdUIModule {
    public final String a;

    public String LJIJ() {
        return this.a;
    }

    public ResIdPreloadUIModule(int i, ViewGroup.LayoutParams layoutParams) {
        super(i, layoutParams);
        this.a = "flow_page_normal_nita_view_v2";
    }

    public /* synthetic */ ResIdPreloadUIModule(int i, int i2) {
        this((i2 & 1) != 0 ? -1 : i, (ViewGroup.LayoutParams) null);
    }

    @Override // com.bytedance.ies.ugc.aweme.category.component.common.ResIdUIModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            View viewLIZ = C1688480tvn.LIZ(activity, LJIIZILJ(), LJIJ());
            if (viewLIZ != null) {
                return viewLIZ;
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LJIIZILJ(), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
