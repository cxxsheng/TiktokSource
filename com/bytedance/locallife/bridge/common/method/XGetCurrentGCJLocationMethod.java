package com.bytedance.locallife.bridge.common.method;

import X.C1493410orA;
import X.C15MI;
import X.C15MV;
import X.C15MW;
import X.C16BW;
import X.C16BZ;
import X.C1908300zeL;
import X.C20548615Mb;
import X.InterfaceC1912620zlJ;
import X.InterfaceC20774916Bc;
import X.InterfaceC20775016Bd;
import X.InterfaceC835740Wjh;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class XGetCurrentGCJLocationMethod extends C16BW implements C15MW, StatefulMethod {
    public static final /* synthetic */ int j = 0;
    public CompletionBlock<C16BZ> d;
    public Context e;
    public boolean f;
    public boolean g;
    public String h;
    public int i;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    public final void LIZJ() {
        Context context = this.e;
        if (context instanceof Activity) {
            int i = 1;
            if (!HostServiceUtilsKt.LJJIIZI().LIZLLL()) {
                this.i = 1;
                HostServiceUtilsKt.LJJIIZI().LJIIIZ((Activity) context, TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_requestpermission"), new ALambdaS873S0100000_42(this, 95), new ALambdaS873S0100000_42(this, 96));
                return;
            }
            if (this.g) {
                String str = this.h;
                if (str != null && str.length() != 0) {
                    C15MI c15miLJJIIZI = HostServiceUtilsKt.LJJIIZI();
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_handleAlreadyGranted_forceLocate_with_auth_new");
                    tokenCertWith.auth(str);
                    c15miLJJIIZI.LJIIJJI(tokenCertWith, this);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                HostServiceUtilsKt.LJJIIZI().LJIIJJI(TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_handleAlreadyGranted_forceLocate"), this);
                return;
            }
            C1908300zeL c1908300zeLLJIIIIZZ = HostServiceUtilsKt.LJJIIZI().LJIIIIZZ(TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_handleAlreadyGranted_getLocationFromCache"));
            if (c1908300zeLLJIIIIZZ == null || !c1908300zeLLJIIIIZZ.LIZ()) {
                i = 0;
            }
            LJFF(c1908300zeLLJIIIIZZ, i, null);
            return;
        }
        LIZLLL();
    }

    public final void LIZLLL() {
        if (HostServiceUtilsKt.LJJIIZI().LJFF()) {
            if (this.g) {
                String str = this.h;
                if (str != null && str.length() != 0) {
                    C15MI c15miLJJIIZI = HostServiceUtilsKt.LJJIIZI();
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-getCurrentGCJLocation_xbridge_silent_true_forcelocate_true_with_auth_new");
                    tokenCertWith.auth(str);
                    c15miLJJIIZI.LJIIJJI(tokenCertWith, this);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                HostServiceUtilsKt.LJJIIZI().LJIIJJI(TokenCert.Companion.with("bpea-getCurrentGCJLocation_xbridge_silent_true_forcelocate_true"), this);
                return;
            }
            HostServiceUtilsKt.LJJIIZI().LJIILL(TokenCert.Companion.with("bpea-getCurrentGCJLocation_Xjsb_silent_getcache"), new C20548615Mb(this));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLocationWithoutDialog...未通过定位前置校验！isLocationPermissionsGranted = ");
        sb.append(HostServiceUtilsKt.LJJIIZI().LIZLLL());
        sb.append(", isLocationServiceEnabled = ");
        sb.append(HostServiceUtilsKt.LJJIIZI().LIZJ());
        LJFF(null, 0, StringBuilderCache.release(sb));
    }

    @Override // X.C15MW
    public final void LIZ(C1908300zeL c1908300zeL) {
        int i = 1;
        if (!c1908300zeL.LIZ()) {
            i = 0;
        }
        LJFF(c1908300zeL, i, null);
    }

    @Override // X.C15MW
    public final void LIZIZ(C15MV locationException) {
        Intrinsics.checkNotNullParameter(locationException, "locationException");
        LJFF(null, 0, null);
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public final void handle(InterfaceC20775016Bd params, CompletionBlock<C16BZ> callback, XBridgePlatformType type) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            this.e = C1493410orA.LIZ(getContextProviderFactory());
            this.d = callback;
            boolean z2 = true;
            if (params.getSilent().intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            Number forceLocate = params.getForceLocate();
            if (forceLocate == null || forceLocate.intValue() != 1) {
                z2 = false;
            }
            this.g = z2;
            this.h = params.getForceLocateAuth();
            this.f = false;
            if (!z) {
                LIZJ();
            } else {
                LIZLLL();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.br.com.met.xge9", "h", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
        }
    }

    public final void LJFF(C1908300zeL c1908300zeL, int i, String str) {
        String str2;
        String string;
        String string2;
        String str3;
        String string3;
        String str4;
        String cityCode;
        String string4;
        HostServiceUtilsKt.LJIIIIZZ().e("TAGGG", "onResponse被执行...");
        if (this.f) {
            return;
        }
        String currentCityCode = HostServiceUtilsKt.LJIILL().getCurrentCityCode();
        if (!HostServiceUtilsKt.LJJIIZI().LJFF()) {
            str2 = "";
        } else {
            str2 = "0";
        }
        InterfaceC20774916Bc interfaceC20774916Bc = (InterfaceC20774916Bc) XBridgeKTXKt.createXModel(InterfaceC20774916Bc.class);
        if (c1908300zeL == null || (string = Double.valueOf(c1908300zeL.LIZ).toString()) == null) {
            string = str2;
        }
        interfaceC20774916Bc.setLatitude(string);
        if (c1908300zeL == null || (string2 = Double.valueOf(c1908300zeL.LIZIZ).toString()) == null) {
            string2 = str2;
        }
        interfaceC20774916Bc.setLongitude(string2);
        interfaceC20774916Bc.setPopSelect(Integer.valueOf(this.i));
        interfaceC20774916Bc.setCityCode(currentCityCode);
        interfaceC20774916Bc.setCityName(HostServiceUtilsKt.LJIILL().getCurrentCityName());
        CompletionBlock<C16BZ> completionBlock = null;
        if (c1908300zeL != null) {
            str3 = c1908300zeL.LIZJ;
        } else {
            str3 = null;
        }
        interfaceC20774916Bc.setRealCityName(str3);
        C16BZ c16bz = (C16BZ) XBridgeKTXKt.createXModel(C16BZ.class);
        if (c1908300zeL == null || (string3 = Double.valueOf(c1908300zeL.LIZ).toString()) == null) {
            string3 = str2;
        }
        c16bz.setLatitude(string3);
        if (c1908300zeL != null && (string4 = Double.valueOf(c1908300zeL.LIZIZ).toString()) != null) {
            str2 = string4;
        }
        c16bz.setLongitude(str2);
        c16bz.setPopSelect(Integer.valueOf(this.i));
        c16bz.setCityCode(currentCityCode);
        c16bz.setCityName(HostServiceUtilsKt.LJIILL().getCurrentCityName());
        if (c1908300zeL != null) {
            str4 = c1908300zeL.LIZJ;
        } else {
            str4 = null;
        }
        c16bz.setRealCityName(str4);
        c16bz.setData(interfaceC20774916Bc);
        c16bz.setCode(Integer.valueOf(i));
        if (str == null) {
            str = "";
        }
        c16bz.setDesc(str);
        InterfaceC835740Wjh interfaceC835740WjhLJJJJIZL = HostServiceUtilsKt.LJJJJIZL();
        boolean z = false;
        if (interfaceC835740WjhLJJJJIZL != null && interfaceC835740WjhLJJJJIZL.LJIIZILJ()) {
            z = true;
        }
        if (!z) {
            HostServiceUtilsKt.LJIIIIZZ().e("TAGGG", "抖音场景...");
            CompletionBlock<C16BZ> completionBlock2 = this.d;
            if (completionBlock2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bridgeCallback");
            } else {
                completionBlock = completionBlock2;
            }
            completionBlock.onRawSuccess(c16bz);
        } else {
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("头条场景... ");
            sb.append(c16bz.getCityCode());
            sb.append(", ");
            InterfaceC20774916Bc data = c16bz.getData();
            if (data != null) {
                cityCode = data.getCityCode();
            } else {
                cityCode = null;
            }
            sb.append(cityCode);
            interfaceC1912620zlJLJIIIIZZ.e("TAGGG", StringBuilderCache.release(sb));
            CompletionBlock<C16BZ> completionBlock3 = this.d;
            if (completionBlock3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bridgeCallback");
                completionBlock3 = null;
            }
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, c16bz, null, 2, null);
        }
        this.f = true;
    }
}
