package com.ss.android.ugc.aweme.teen.commonfeed.photos.quick;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public abstract class TeenPhotosBaseModule extends QUIModule {
    public final int a;

    public abstract int LJIIZILJ();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean asyncUIOperated() {
        return true;
    }

    public TeenPhotosBaseModule(int i) {
        super(i);
        this.a = i;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = this.a;
        if (i > 0 && viewGroup != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, i)) != null && viewGroup2.getChildCount() > 0 && viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LJIIZILJ(), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
