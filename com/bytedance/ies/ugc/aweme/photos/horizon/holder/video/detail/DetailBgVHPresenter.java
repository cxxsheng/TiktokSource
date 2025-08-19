package com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.detail;

import X.C03IX;
import X.C1079290e5E;
import X.C1661000tDT;
import X.C1662890tGW;
import X.InterfaceC1072100dtd;
import X.InterfaceC1660220tCD;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.content.ContextCompat;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class DetailBgVHPresenter extends CommonVHPresenter {
    public final View p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailBgVHPresenter(C1662890tGW vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        View viewLIZIZ = this.e.LIZIZ(R.id.td1);
        this.p = viewLIZIZ;
        this.a.setBackground(ContextCompat.getDrawable(this.g, R.color.__res_0x7f060506));
        viewLIZIZ.setBackground(ContextCompat.getDrawable(this.g, R.color.__res_0x7f060506));
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        ChainLifecycleOwner chainLifecycleOwner;
        Intrinsics.checkNotNullParameter(struct, "struct");
        InterfaceC1660220tCD interfaceC1660220tCD = this.j.LIZJ;
        ActivityResultCaller activityResultCaller = null;
        if (interfaceC1660220tCD instanceof C1661000tDT) {
            activityResultCaller = ((C1661000tDT) interfaceC1660220tCD).a;
        }
        if ((activityResultCaller instanceof ChainLifecycleOwner) && (chainLifecycleOwner = (ChainLifecycleOwner) activityResultCaller) != null) {
            ((InterfaceC1072100dtd) C1079290e5E.LIZIZ.LJ(Reflection.getOrCreateKotlinClass(InterfaceC1072100dtd.class), new ALambdaS864S0100000_33(chainLifecycleOwner, 122)).getValue()).hO0().LIZLLL(this.d, new C03IX(new ALambdaS917S0100000_33(this, 111)));
        }
    }
}
