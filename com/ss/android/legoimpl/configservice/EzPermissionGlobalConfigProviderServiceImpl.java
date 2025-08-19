package com.ss.android.legoimpl.configservice;

import X.C0L19;
import X.C386701Vm;
import X.C386801Vn;
import X.C538550KxW;
import X.C538560KxX;
import X.C538590Kxa;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezpermission.core.global.EzPermissionGlobalConfig;
import com.bytedance.ies.ezpermission.util.IEzPermissionGlobalConfigProviderService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes49.dex */
public final class EzPermissionGlobalConfigProviderServiceImpl implements IEzPermissionGlobalConfigProviderService {
    public static volatile EzPermissionGlobalConfigProviderServiceImpl LIZJ;
    public final TransmitHandler LIZ;
    public C0L19 LIZIZ;

    public static EzPermissionGlobalConfigProviderServiceImpl LJIIIZ() {
        if (LIZJ == null) {
            synchronized (EzPermissionGlobalConfigProviderServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new EzPermissionGlobalConfigProviderServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ezpermission.util.IEzPermissionGlobalConfigProviderService
    public final void LIZ() {
    }

    @Override // com.bytedance.ies.ezpermission.util.IEzPermissionGlobalConfigProviderService
    public final void LIZIZ() {
    }

    @Override // com.bytedance.ies.ezpermission.util.IEzPermissionGlobalConfigProviderService
    public final void LJI() {
    }

    @Override // com.bytedance.ies.ezpermission.util.IEzPermissionGlobalConfigProviderService
    public final void LJII() {
    }

    @Override // com.bytedance.ies.ezpermission.util.IEzPermissionGlobalConfigProviderService
    public final C538560KxX LIZJ() {
        return new C538560KxX(this);
    }

    @Override // com.bytedance.ies.ezpermission.util.IEzPermissionGlobalConfigProviderService
    public final C538590Kxa LIZLLL() {
        return new C538590Kxa(this);
    }

    @Override // com.bytedance.ies.ezpermission.util.IEzPermissionGlobalConfigProviderService
    public final C538550KxW LJFF() {
        return new C538550KxW(this);
    }

    public EzPermissionGlobalConfigProviderServiceImpl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EzPermissionGlobalConfigProviderServiceImpl_<init>_handler");
        this.LIZ = transmitHandler;
    }

    public static IEzPermissionGlobalConfigProviderService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEzPermissionGlobalConfigProviderService.class, false);
        if (serviceFromMap != null) {
            return (IEzPermissionGlobalConfigProviderService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.bytedance.ies.ezpermission.util.IEzPermissionGlobalConfigProviderService
    public final EzPermissionGlobalConfig LJ() {
        if (C386701Vm.LIZ() && C386801Vn.LIZJ()) {
            return null;
        }
        return new EzPermissionGlobalConfig(null, null, null, null, null, null, null);
    }
}
