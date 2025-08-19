package com.ss.android.ugc.aweme.homepage.popview.service;

import X.C1232540i4P;
import X.C2243501Ckj;
import X.InterfaceC19819512Zq;
import X.InterfaceC19822612aL;
import com.ss.android.ugc.aweme.api.popview.CommonForceTrigger;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.DialogMonitorSDK;
import com.ss.android.ugc.aweme.homepage.popview.ab.MessageReachCommonDialogDisableExp;
import com.ss.android.ugc.aweme.homepage.popview.registry.ForceCommonPopViewRegistry;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class DynamicPopViewServiceImpl implements IDynamicPopViewService {
    public static volatile DynamicPopViewServiceImpl LIZ;

    public static DynamicPopViewServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DynamicPopViewServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DynamicPopViewServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService
    public final boolean LJII() {
        return C1232540i4P.LJ;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService
    public final String LJFF() {
        DialogMonitorSDK.INSTANCE.getClass();
        return DialogMonitorSDK.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService
    public final boolean LJIIIIZZ() {
        return !((Boolean) MessageReachCommonDialogDisableExp.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService
    public final InterfaceC19819512Zq LJI() {
        if (((Boolean) MessageReachCommonDialogDisableExp.LIZ.getValue()).booleanValue()) {
            return null;
        }
        return new C2243501Ckj();
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewService
    public final InterfaceC19822612aL LJ(String componentId, CommonForceTrigger trigger) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return new ForceCommonPopViewRegistry(componentId, trigger);
    }
}
