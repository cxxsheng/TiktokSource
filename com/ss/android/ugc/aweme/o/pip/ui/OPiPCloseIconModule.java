package com.ss.android.ugc.aweme.o.pip.ui;

import X.C2291608rf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class OPiPCloseIconModule extends QUIModule {
    public final Function0<Unit> a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "OPiPCloseIconModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C2291608rf(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OPiPCloseIconModule(ViewGroup.LayoutParams layoutParams, Function0 clickAction) {
        super(R.id.smg, layoutParams);
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        this.a = clickAction;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setImageResource(R.drawable.__res_0x7f084afb);
        duxImageView.setBackgroundResource(R.drawable.__res_0x7f084afa);
        duxImageView.setScaleType(ImageView.ScaleType.CENTER);
        return duxImageView;
    }
}
