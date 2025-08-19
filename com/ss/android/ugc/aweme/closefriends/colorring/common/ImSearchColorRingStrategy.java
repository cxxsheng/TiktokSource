package com.ss.android.ugc.aweme.closefriends.colorring.common;

import X.C1853130yDM;
import X.C1853170yDQ;
import X.C1853500yDx;
import X.C1877290yqK;
import X.C194921117s;
import X.InterfaceC1789650wYy;
import android.app.Activity;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImSearchColorRingStrategy implements InterfaceC1789650wYy {
    public static final ImSearchColorRingStrategy LIZ = new ImSearchColorRingStrategy();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(100));

    @Override // X.InterfaceC1789650wYy
    public final List<ColorRingScene> LIZJ() {
        return CollectionsKt__CollectionsJVMKt.listOf(ColorRingScene.IM_SEARCH_PAGE);
    }

    @Override // X.InterfaceC1789650wYy
    public final int LIZIZ(C1853130yDM c1853130yDM) {
        C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
        String str = c1853130yDM.LIZ;
        if (str == null) {
            str = "";
        }
        return c1853500yDx.LIZ(str);
    }

    @Override // X.InterfaceC1789650wYy
    public final C1877290yqK LIZ(C1853130yDM info) {
        float fApplyDimension;
        boolean z;
        Intrinsics.checkNotNullParameter(info, "info");
        int iLIZIZ = LIZIZ(info);
        int newMomentColorByUidWithScopeCheck = 0;
        if ((info instanceof C1853170yDQ) && !((C1853170yDQ) info).LIZLLL && !(!C194921117s.LIZIZ.LJIIJ()) && MomentService.INSTANCE.LIZJ() && iLIZIZ != 0) {
            if (iLIZIZ == 1) {
                if (IMProxy.get().getExperimentService().LJJ()) {
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    if (validTopActivity != null) {
                        newMomentColorByUidWithScopeCheck = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(validTopActivity, R.color.__res_0x7f0600f3);
                    }
                    fApplyDimension = TypedValue.applyDimension(1, (float) 2.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    z = true;
                }
                fApplyDimension = 0.0f;
                z = false;
            } else {
                if (iLIZIZ == 2) {
                    newMomentColorByUidWithScopeCheck = IMProxy.get().getMiscService().getNewMomentColorByUidWithScopeCheck(info.LIZ);
                    fApplyDimension = TypedValue.applyDimension(1, (float) 2.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    z = true;
                }
                fApplyDimension = 0.0f;
                z = false;
            }
        } else {
            fApplyDimension = 0.0f;
            z = false;
        }
        return new C1877290yqK(z, newMomentColorByUidWithScopeCheck, fApplyDimension, 0.0f, 0.0f, null, null, 120);
    }
}
