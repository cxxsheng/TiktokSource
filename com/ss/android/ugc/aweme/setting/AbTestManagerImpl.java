package com.ss.android.ugc.aweme.setting;

import com.ss.android.ugc.MonsterSingleTon;
import java.util.concurrent.ExecutionException;

/* loaded from: classes21.dex */
public final class AbTestManagerImpl implements IAbTestManager {
    public static volatile AbTestManagerImpl singletonServiceImplInstanceOfSPI;
    public final /* synthetic */ AbTestManager $$delegate_0 = AbTestManager.getInstance();

    public static AbTestManagerImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (AbTestManagerImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new AbTestManagerImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.setting.IAbTestManager
    public void addAbTestDataListener(IAbTestDataListener iAbTestDataListener) {
        this.$$delegate_0.addAbTestDataListener(iAbTestDataListener);
    }

    @Override // com.ss.android.ugc.aweme.setting.IAbTestManager
    public void loadData() {
        this.$$delegate_0.loadData();
    }

    @Override // com.ss.android.ugc.aweme.setting.IAbTestManager
    public void onAbTestCompleteEvent(boolean z) {
        this.$$delegate_0.onAbTestCompleteEvent(z);
    }

    @Override // com.ss.android.ugc.aweme.setting.IAbTestManager
    public void reloadData() throws ExecutionException, InterruptedException {
        this.$$delegate_0.reloadData();
    }

    @Override // com.ss.android.ugc.aweme.setting.IAbTestManager
    public void removeAbTestDataListener(IAbTestDataListener iAbTestDataListener) {
        this.$$delegate_0.removeAbTestDataListener(iAbTestDataListener);
    }

    public static IAbTestManager createIAbTestManagerbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAbTestManager.class, z);
        if (serviceFromMap != null) {
            return (IAbTestManager) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
