package com.ss.android.ugc.aweme.account.service.interceptor;

import X.C0VYZ;
import X.C1291480jbT;
import X.C800090VKa;
import X.C894903Uy;
import X.InterfaceC1115790f26;
import X.InterfaceC1291470jbS;
import android.app.Activity;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.bindmobile.GuideBindPhoneManager;
import com.ss.android.ugc.aweme.account.business.experiment.GuideBindPhoneExperiment;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BindPhonePartner implements InterfaceC1291470jbS, InterfaceC1115790f26 {
    public static final BindPhonePartner LIZ = new BindPhonePartner();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(323));

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        String scene = response.LIZ.LJFF.LIZ();
        if (GuideBindPhoneExperiment.LIZ(scene)) {
            Lazy lazy = LIZIZ;
            if (((C0VYZ) lazy.getValue()).LIZ() == 0 && GuideBindPhoneManager.LIZ(scene) && C800090VKa.LIZIZ() != null) {
                Activity activity = C800090VKa.LIZIZ();
                Intrinsics.checkNotNull(activity);
                String strLJFF = ((C0VYZ) lazy.getValue()).LJFF();
                if (strLJFF == null) {
                    strLJFF = "";
                }
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(scene, "scene");
                GuideBindPhoneManager.LJI(activity, strLJFF, scene);
            }
        }
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        String strLIZ = request.LIZIZ.LJFF.LIZ();
        if (GuideBindPhoneExperiment.LIZ(strLIZ)) {
            Lazy lazy = LIZIZ;
            if (((C0VYZ) lazy.getValue()).LIZ() == 1 && GuideBindPhoneManager.LIZ(strLIZ) && C800090VKa.LIZIZ() != null) {
                Activity activityLIZIZ = C800090VKa.LIZIZ();
                Intrinsics.checkNotNull(activityLIZIZ);
                String strLJFF = ((C0VYZ) lazy.getValue()).LJFF();
                if (strLJFF == null) {
                    strLJFF = "";
                }
                GuideBindPhoneManager.LJI(activityLIZIZ, strLJFF, strLIZ);
                ApiServerException apiServerException = new ApiServerException(-1578);
                apiServerException.setErrorMsg(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110851));
                throw apiServerException;
            }
        }
    }
}
