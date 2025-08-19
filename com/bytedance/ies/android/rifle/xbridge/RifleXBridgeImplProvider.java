package com.bytedance.ies.android.rifle.xbridge;

import X.C0KZO;
import X.C1500440p2V;
import X.C1500850p3A;
import X.C1502460p5l;
import X.C1502680p67;
import X.C1503210p6y;
import X.C1503280p75;
import X.C1503350p7C;
import X.C1503800p7v;
import X.C1504960p9n;
import X.C1505240pAF;
import X.C1506860pCr;
import X.C1512780pMP;
import X.C1512840pMV;
import X.C1513200pN5;
import X.C1513400pNP;
import X.C1513640pNn;
import X.C1514190pOg;
import X.C1514300pOr;
import X.C1514330pOu;
import X.C1514400pP1;
import X.C1514480pP9;
import X.C1514490pPA;
import X.C1514500pPB;
import X.C1514580pPJ;
import X.C1514720pPX;
import X.C1542900q8z;
import X.C1550860qLp;
import X.C18Q1;
import X.C18Q2;
import X.C21307518Jy;
import X.C523540KYj;
import X.C523810KZk;
import X.C524840KbP;
import X.InterfaceC1513460pNV;
import X.InterfaceC1514920pPr;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.bridge.XCheckPermissionMethod;
import com.bytedance.ies.xbridge.event.bridge.XPublishEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XSubscribeEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XUnsubscribeEventMethod;

/* loaded from: classes26.dex */
public final class RifleXBridgeImplProvider implements InterfaceC1514920pPr {
    public static final C1512780pMP Companion = new Object() { // from class: X.0pMP
    };
    public static InterfaceC1513460pNV depend;

    @Override // X.InterfaceC1514920pPr
    public void registerXBridge() {
        XBridge xBridge = XBridge.INSTANCE;
        xBridge.registerMethod(C1504960p9n.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(XCheckPermissionMethod.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1505240pAF.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1514190pOg.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1514330pOu.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1502460p5l.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(XPublishEventMethod.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1514300pOr.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1503350p7C.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1502680p67.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C523810KZk.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(XSubscribeEventMethod.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(XUnsubscribeEventMethod.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1513200pN5.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1514480pP9.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1550860qLp.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1512840pMV.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1514490pPA.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1514500pPB.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1514400pP1.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1513400pNP.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C0KZO.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C523540KYj.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1500850p3A.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C18Q2.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C524840KbP.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C18Q1.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1542900q8z.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1514580pPJ.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1514720pPX.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1513640pNn.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(XGetSettingsMethod.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1503800p7v.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1500440p2V.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C21307518Jy.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1506860pCr.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1503280p75.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        xBridge.registerMethod(C1503210p6y.class, XBridgePlatformType.ALL, "rifle_x_bridge");
    }

    @Override // X.InterfaceC1514920pPr
    public void setDepend(InterfaceC1513460pNV interfaceC1513460pNV) {
        depend = interfaceC1513460pNV;
    }
}
