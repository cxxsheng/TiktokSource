package com.ss.android.ugc.aweme.qrcode.preprocess;

import X.AbstractC2360531HLs;
import X.C20714915uy;
import X.C2077007y9;
import X.C2360451HLk;
import X.InterfaceC2360561HLv;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.qrcode.experiment.ScanCodeSettings;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes48.dex */
public final class CommonPreProcessStrategy extends AbstractC2360531HLs {
    public final InterfaceC2360561HLv LIZ;
    public final String LIZIZ;

    @Override // X.C1HM1
    public final String LIZ() {
        return this.LIZIZ;
    }

    public CommonPreProcessStrategy(InterfaceC2360561HLv presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.LIZ = presenter;
        this.LIZIZ = "CommonPreProcessStrategy";
    }

    @Override // X.AbstractC2360531HLs
    public final void LIZIZ(C20714915uy data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.LIZ.isViewValid()) {
            C2360451HLk.LIZIZ.getClass();
            C2360451HLk.LJ.LIZJ("视图已销毁");
            data.LJ = "CommonPreProcessStrategy";
            data.LJFF = true;
        }
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            C2360451HLk.LIZIZ.getClass();
            C2360451HLk.LJ.LIZJ("网络不可用");
            C2077007y9.LIZ(0L, AFLambdaS300S0000000_4.get$arr$(850));
            data.LJ = "CommonPreProcessStrategy";
            data.LJFF = true;
        }
        if (!ScanCodeSettings.LIZ().LIZIZ()) {
            String string = StringsKt__StringsKt.trim((CharSequence) data.LIZ).toString();
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            data.LIZ = string;
        }
        if (data.LJFF) {
            EventBus.getDefault().post(new HandleSuccessEvent(1, 0, null, 6, null));
        }
    }
}
