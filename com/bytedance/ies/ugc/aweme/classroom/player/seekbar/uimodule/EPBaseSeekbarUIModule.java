package com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule;

import X.C843180Wvh;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class EPBaseSeekbarUIModule extends QUIModule {
    public final C843180Wvh a;
    public QIPresenter b;

    public abstract int LJIIZILJ();

    public abstract QIPresenter LJIJ();

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (this.b == null) {
            this.b = LJIJ();
        }
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LJIIZILJ(), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EPBaseSeekbarUIModule(int i, ViewGroup.LayoutParams layoutParams, C843180Wvh config) {
        super(i, layoutParams);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }
}
