package com.ss.android.ugc.aweme.social;

import X.InterfaceC419010GOi;
import X.InterfaceC685800QoR;
import X.InterfaceC687510QrC;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CameraAbilityRecordDependImp implements ISocialCameraRecordDepend {
    public static volatile CameraAbilityRecordDependImp LIZ;

    public static CameraAbilityRecordDependImp LIZLLL() {
        if (LIZ == null) {
            synchronized (CameraAbilityRecordDependImp.class) {
                if (LIZ == null) {
                    LIZ = new CameraAbilityRecordDependImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend
    public final View LIZ(ObjectContainer diContainer, String str) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        if (str == null) {
            return null;
        }
        Object objLJII = diContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) ((InterfaceC419010GOi) objLJII).B41(InterfaceC685800QoR.class);
        if (interfaceC685800QoR == null) {
            return null;
        }
        return interfaceC685800QoR.nj0(str);
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend
    public final void LIZIZ(ObjectContainer diContainer, CameraShootMode shootMode) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Object objLJII = diContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) ((InterfaceC419010GOi) objLJII).B41(InterfaceC687510QrC.class);
        if (interfaceC687510QrC != null) {
            interfaceC687510QrC.pG(0, shootMode, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.social.camera.depend.ISocialCameraRecordDepend
    public final void LIZJ(ObjectContainer diContainer, String str, boolean z, View view) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(view, "view");
        Object objLJII = diContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) ((InterfaceC419010GOi) objLJII).B41(InterfaceC685800QoR.class);
        if (interfaceC685800QoR != null) {
            interfaceC685800QoR.lj(view, str, z);
        }
    }
}
