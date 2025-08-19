package com.ss.android.ugc.aweme.homepage.combine.impl;

import X.C548960LYd;
import X.C561390LtG;
import X.C561400LtH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.homepage.combine.CombineRequestScene;
import com.ss.android.ugc.aweme.homepage.combine.IHomeCombineService;
import com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataManager;
import com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineDataStorage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes6.dex */
public final class HomeCombineServiceImpl implements IHomeCombineService {
    public static volatile HomeCombineServiceImpl LIZ;

    public static HomeCombineServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (HomeCombineServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomeCombineServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.combine.IHomeCombineService
    public final boolean LIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.homepage.combine.IHomeCombineService
    public final void initData() {
        Object objCreateFailure;
        int iIntValue;
        Integer numLIZ;
        HomeCombineDataManager homeCombineDataManager = HomeCombineDataManager.LIZ;
        homeCombineDataManager.getClass();
        EventBusWrapper.register(homeCombineDataManager);
        HomeCombineDataManager.LJII = NetworkStateManager.getInstance().LIZ();
        Keva keva = HomeCombineDataStorage.LIZ;
        Object obj = null;
        try {
            String string = HomeCombineDataStorage.LIZ.getString("frequency_config", null);
            if (string == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = (C548960LYd) ((Gson) HomeCombineDataStorage.LIZIZ.getValue()).fromJson(string, C548960LYd.class);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.com14.dat.hom20", "gfrecon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        C548960LYd c548960LYd = (C548960LYd) obj;
        if (c548960LYd == null) {
            c548960LYd = new C548960LYd(null, null, null, null);
        }
        HomeCombineDataManager.LJIIJJI = c548960LYd;
        C548960LYd c548960LYd2 = HomeCombineDataManager.LJIIJJI;
        if (c548960LYd2 != null && (numLIZ = c548960LYd2.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 3600;
        }
        HomeCombineDataManager.LIZ.getClass();
        HomeCombineDataManager.LJI(iIntValue * 1000);
        HomeCombineDataManager.LIZLLL(CombineRequestScene.COLD_LAUNCH);
        ActivityStack.addAppBackGroundListener((C561390LtG) HomeCombineDataManager.LJIILIIL.getValue());
        AccountProxyService.get().addLoginOrLogoutListener((C561400LtH) HomeCombineDataManager.LJIIL.getValue());
    }
}
