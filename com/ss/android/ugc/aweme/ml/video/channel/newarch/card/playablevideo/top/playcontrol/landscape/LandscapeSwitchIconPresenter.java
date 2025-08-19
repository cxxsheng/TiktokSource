package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.landscape;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C1687070ttW;
import X.InterfaceC1687060ttV;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes28.dex */
public final class LandscapeSwitchIconPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 677));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 676));

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        AppCompatImageView appCompatImageView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        if (((InterfaceC1687060ttV) this.a.getValue()).LIZIZ()) {
            if (((InterfaceC1687060ttV) this.a.getValue()).LIZ() && (appCompatImageView = (AppCompatImageView) this.b.getValue()) != null) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f0848f3);
            }
            C0ME3 pageContext = getPageContext();
            pageContext.WE0(Reflection.getOrCreateKotlinClass(C1687070ttW.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 459));
        }
    }
}
