package com.ss.android.ugc.aweme.services;

import X.C0QNW;
import X.C1A0W;
import X.InterfaceC410930FxA;
import X.InterfaceC497690JWy;
import X.InterfaceC527140Kf7;
import X.InterfaceC695210R8q;
import X.InterfaceC695350R9e;
import X.InterfaceC699510RPe;
import X.InterfaceC702090RZc;
import X.InterfaceC765030Tsw;
import X.InterfaceC765240TtH;
import X.InterfaceC765250TtI;
import com.ss.android.ugc.aweme.port.in.IAVShootMobService;
import com.ss.android.ugc.aweme.services.appcontext.IAVAppContextManager;
import com.ss.android.ugc.aweme.services.boe.IBOEService;

/* loaded from: classes11.dex */
public interface IFoundationAVServiceProxy {
    InterfaceC695350R9e getABService();

    IAVAppContextManager getAVAppContextManager();

    C0QNW getAVPluginService();

    InterfaceC497690JWy getAccountService();

    InterfaceC765240TtH getApplicationService();

    IBOEService getBOEService();

    InterfaceC765250TtI getBridgeService();

    InterfaceC702090RZc getChallengeService();

    InterfaceC527140Kf7 getDecompressService();

    InterfaceC410930FxA getIStickerPropService();

    InterfaceC765030Tsw getLocalHashTagService();

    C1A0W getLocationService();

    IAVShootMobService getShootMobService();

    InterfaceC695210R8q getSmartHarService();

    InterfaceC699510RPe getUiService();
}
