package com.ss.android.ugc.aweme.commerce.mall;

import X.InterfaceC283560AxD;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;

/* loaded from: classes20.dex */
public interface IECMallImmerseRefreshAbility extends InterfaceC283560AxD {
    public static final Companion Companion = Companion.LIZ;

    void onFinishRefresh();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        /* JADX WARN: Multi-variable type inference failed */
        public final IECMallImmerseRefreshAbility get(Activity activity) {
            IECMallImmerseService iECMallImmerseService;
            if (!(activity instanceof LifecycleOwner) || activity == 0 || (iECMallImmerseService = (IECMallImmerseService) ServiceManager.get().getService(IECMallImmerseService.class)) == null) {
                return null;
            }
            return (IECMallImmerseRefreshAbility) iECMallImmerseService.get(IECMallImmerseRefreshAbility.class, (LifecycleOwner) activity);
        }
    }
}
