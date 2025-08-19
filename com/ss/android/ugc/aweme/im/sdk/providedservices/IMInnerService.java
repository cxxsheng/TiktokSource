package com.ss.android.ugc.aweme.im.sdk.providedservices;

import X.C1730050v0q;
import X.C20433714qi;
import X.C20437814rN;
import X.C20440214rl;
import X.InterfaceC20441014rt;
import X.InterfaceC20452714tm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.service.service.IIMInnerService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMInnerService implements IIMInnerService {
    public static volatile IMInnerService singletonServiceImplInstanceOfSPI;

    public static IMInnerService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (IMInnerService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new IMInnerService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMInnerService
    public Long getServerDeltaTime() {
        return ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
    }

    public static IIMInnerService createIIMInnerServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMInnerService.class, z);
        if (serviceFromMap != null) {
            return (IIMInnerService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMInnerService
    public void addAccountCallback(final InterfaceC20441014rt interfaceC20441014rt) {
        C20437814rN.LIZ().LIZ(new InterfaceC20452714tm() { // from class: com.ss.android.ugc.aweme.im.sdk.providedservices.IMInnerService.addAccountCallback.1

            /* renamed from: com.ss.android.ugc.aweme.im.sdk.providedservices.IMInnerService$addAccountCallback$1$WhenMappings */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[AccountChangeType.values().length];
                    try {
                        iArr[AccountChangeType.LOGIN.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.pro248.IMInnerService$addAccountCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AccountChangeType.LOGOUT.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.pro248.IMInnerService$addAccountCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AccountChangeType.SWITCH.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.pro248.IMInnerService$addAccountCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // X.InterfaceC20452714tm
            public void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
                InterfaceC20441014rt interfaceC20441014rt2;
                Intrinsics.checkNotNullParameter(type, "type");
                int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3 && (interfaceC20441014rt2 = interfaceC20441014rt) != null) {
                            interfaceC20441014rt2.LIZ();
                            return;
                        }
                        return;
                    }
                    InterfaceC20441014rt interfaceC20441014rt3 = interfaceC20441014rt;
                    if (interfaceC20441014rt3 == null) {
                        return;
                    }
                    interfaceC20441014rt3.onLogout();
                    return;
                }
                InterfaceC20441014rt interfaceC20441014rt4 = interfaceC20441014rt;
                if (interfaceC20441014rt4 == null) {
                    return;
                }
                interfaceC20441014rt4.onLogin();
            }
        });
    }
}
