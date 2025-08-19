package com.ss.android.ugc.aweme.services;

import X.AbstractC1363490lTc;
import X.AnonymousClass1403;
import X.C12H5;
import X.C1363710lTy;
import X.C21626519dc;
import X.C858760Xfj;
import X.InterfaceC1293390jeY;
import X.InterfaceC1296730jjw;
import X.InterfaceC1351260l9t;
import X.InterfaceC1351350lA2;
import X.InterfaceC19870112i0;
import X.InterfaceC545900LMj;
import android.app.Dialog;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;

/* loaded from: classes44.dex */
public class BusinessComponentServiceImpl implements IBusinessComponentService {
    public static volatile BusinessComponentServiceImpl singletonServiceImplInstanceOfSPI;
    public InterfaceC545900LMj businessBridgeService;
    public InterfaceC1351260l9t detailPageOperatorProvider;
    public InterfaceC1293390jeY labService;
    public InterfaceC19870112i0 mIMBusinessService;

    public static BusinessComponentServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (BusinessComponentServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new BusinessComponentServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.services.IBusinessComponentService
    public InterfaceC1351350lA2 getMediumWebViewRefHolder() {
        return new InterfaceC1351350lA2() { // from class: X.1DYn
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IBusinessComponentService
    public C12H5 getMainHelperService() {
        return new C12H5() { // from class: X.1DYm
        };
    }

    @Override // com.ss.android.ugc.aweme.services.IBusinessComponentService
    public AnonymousClass1403 getAppStateReporter() {
        return HomepageComplexServiceImpl.LIZ().LJFF();
    }

    @Override // com.ss.android.ugc.aweme.services.IBusinessComponentService
    public InterfaceC545900LMj getBusinessBridgeService() {
        if (this.businessBridgeService == null) {
            this.businessBridgeService = new InterfaceC545900LMj() { // from class: X.19W7
                @Override // X.InterfaceC545900LMj
                public final C2271831DpK LIZ() {
                    return C2271831DpK.LIZ;
                }
            };
        }
        return this.businessBridgeService;
    }

    @Override // com.ss.android.ugc.aweme.services.IBusinessComponentService
    public InterfaceC1351260l9t getDetailPageOperatorProvider() {
        if (this.detailPageOperatorProvider == null) {
            this.detailPageOperatorProvider = new DetailPageOperatorProviderImpl();
        }
        return this.detailPageOperatorProvider;
    }

    @Override // com.ss.android.ugc.aweme.services.IBusinessComponentService
    public InterfaceC19870112i0 getIMBusinessService() {
        if (this.mIMBusinessService == null) {
            this.mIMBusinessService = new InterfaceC19870112i0() { // from class: X.12hy
            };
        }
        return this.mIMBusinessService;
    }

    @Override // com.ss.android.ugc.aweme.services.IBusinessComponentService
    public InterfaceC1293390jeY getLabService() {
        if (this.labService == null) {
            this.labService = new InterfaceC1293390jeY() { // from class: X.1DYl
            };
        }
        return this.labService;
    }

    @Override // com.ss.android.ugc.aweme.services.IBusinessComponentService
    public AbstractC1363490lTc getMaskLayerOptionsAdapter(Context context) {
        return new C1363710lTy(context);
    }

    public static IBusinessComponentService createIBusinessComponentServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBusinessComponentService.class, z);
        if (serviceFromMap != null) {
            return (IBusinessComponentService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.services.IBusinessComponentService
    public Dialog newOptionsDialog(Context context, LongPressDialogConfig longPressDialogConfig) {
        return OptionsDialogV2.newInstance(context, longPressDialogConfig);
    }

    @Override // com.ss.android.ugc.aweme.services.IBusinessComponentService
    public InterfaceC1296730jjw newScrollSwitchHelper(Context context, ScrollableViewPager scrollableViewPager, C858760Xfj c858760Xfj) {
        return new C21626519dc(context, scrollableViewPager, c858760Xfj);
    }
}
