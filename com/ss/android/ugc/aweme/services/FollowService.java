package com.ss.android.ugc.aweme.services;

import X.C19358710hi;
import X.C19358810hj;
import X.C19471010zp;
import X.InterfaceC19319110bK;
import X.InterfaceC19359610hr;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.IFollowService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;

/* loaded from: classes31.dex */
public class FollowService implements IFollowService {
    public static volatile FollowService singletonServiceImplInstanceOfSPI;

    public static FollowService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FollowService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FollowService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IFollowService createIFollowServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFollowService.class, z);
        if (serviceFromMap != null) {
            return (IFollowService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowService
    public void sendRequest(String str, String str2, int i, IFollowService.IFollowCallback iFollowCallback) {
        sendRequest(str, str2, i, 0, -1, iFollowCallback);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowService
    public void sendRequest(String str, String str2, int i, int i2, int i3, IFollowService.IFollowCallback iFollowCallback) {
        sendRequest(str, str2, i, i2, i3, false, iFollowCallback);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowService
    public void sendRequest(String str, String str2, int i, int i2, int i3, boolean z, IFollowService.IFollowCallback iFollowCallback) {
        sendRequest(str, str2, i, i2, i3, 0, z, iFollowCallback);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowService
    public void sendRequest(String str, String str2, int i, int i2, int i3, int i4, boolean z, IFollowService.IFollowCallback iFollowCallback) {
        sendRequest(str, str2, i, i2, i3, 0, z, -1, iFollowCallback);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.IFollowService
    public void sendRequest(String str, String str2, int i, int i2, int i3, int i4, boolean z, int i5, final IFollowService.IFollowCallback iFollowCallback) {
        C19471010zp c19471010zp = C19471010zp.LIZIZ;
        InterfaceC19319110bK interfaceC19319110bKLIZJ = c19471010zp.LIZJ();
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(str);
        c19358810hj.LIZIZ(str2);
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LIZJ = i;
        c19358710hi.LIZLLL = i2;
        c19358710hi.LJIJ = i5;
        c19358710hi.LJ = i3;
        c19358710hi.LJFF = i4;
        interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
        c19471010zp.LJJIIJZLJL(i, i2, i3, z);
        interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr() { // from class: com.ss.android.ugc.aweme.services.FollowService.1
            @Override // X.InterfaceC19359610hr
            public void onFollowFail(Exception exc) {
                IFollowService.IFollowCallback iFollowCallback2 = iFollowCallback;
                if (iFollowCallback2 != null) {
                    iFollowCallback2.onFollowFailed(exc);
                }
            }

            @Override // X.InterfaceC19359610hr
            public void onFollowSuccess(FollowStatus followStatus) {
                IFollowService.IFollowCallback iFollowCallback2 = iFollowCallback;
                if (iFollowCallback2 != null) {
                    iFollowCallback2.onFollowSuccess(followStatus);
                }
            }
        });
    }
}
