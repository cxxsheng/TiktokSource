package com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.flow;

import X.C1662890tGW;
import X.C1663080tGp;
import X.C867703Km;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DefaultBgPresenter extends CommonVHPresenter {
    public final ImageView p;

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        Intrinsics.checkNotNullParameter(struct, "struct");
    }

    public final void LJIIIZ(boolean z) {
        if (z) {
            this.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g, R.color.__res_0x7f06011b));
            this.p.setImageResource(R.drawable.__res_0x7f084bbf);
        } else {
            this.a.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g, R.color.__res_0x7f060004));
            this.p.setImageResource(R.drawable.__res_0x7f08347e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultBgPresenter(C1662890tGW vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lg0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.p = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        try {
            ViewModel viewModel = new ViewModelProvider(this.b).get((Class<ViewModel>) C1663080tGp.class);
            Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(outerOwner).get(VM::class.java)");
            C1663080tGp c1663080tGp = (C1663080tGp) viewModel;
            LJIIIZ(Intrinsics.areEqual(c1663080tGp.e.getValue(), Boolean.TRUE));
            if (!TiktokSkinHelper.isNightMode()) {
                c1663080tGp.f.LJI(this.b, new ALambdaS917S0100000_33(this, 100), new C867703Km(new ALambdaS917S0100000_33(this, 101)));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.hor.hol.ima.flo.DefaultBgPresenter", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
