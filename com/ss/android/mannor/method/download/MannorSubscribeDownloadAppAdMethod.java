package com.ss.android.mannor.method.download;

import X.AbstractC21494718xS;
import X.C21505818zF;
import X.InterfaceC1565110qio;
import X.InterfaceC21504018yx;
import X.InterfaceC21504318z0;
import X.InterfaceC21510018zv;
import Y.ARunnableS378S0100000_42;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS162S0400000_44;
import kotlin.jvm.internal.ALambdaS66S0500000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MannorSubscribeDownloadAppAdMethod extends AbstractC21494718xS {
    public final TransmitHandler LIZIZ;

    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "mannor.subscribeAppAd";
    }

    public MannorSubscribeDownloadAppAdMethod() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MannorSubscribeDownloadAppAdMethod_<init>_uiHandler");
        this.LIZIZ = transmitHandler;
    }

    public final void LIZLLL() {
        final ILokiBus iLokiBus;
        MannorContextProviderFactory mannorContextProviderFactory;
        C21505818zF c21505818zF;
        Context context;
        Object objCreateFailure;
        IMannorDownloadHandler iMannorDownloadHandlerLIZ;
        InterfaceC21504018yx interfaceC21504018yx;
        MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
        Object obj = null;
        if (mannorContextProviderFactory2 != null && (iLokiBus = (ILokiBus) mannorContextProviderFactory2.LIZIZ(ILokiBus.class)) != null && (mannorContextProviderFactory = this.LIZ) != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null && (context = c21505818zF.LIZ) != null) {
            MannorContextProviderFactory mannorContextProviderFactory3 = this.LIZ;
            if (mannorContextProviderFactory3 == null || (interfaceC21504018yx = (InterfaceC21504018yx) mannorContextProviderFactory3.LIZIZ(InterfaceC21504018yx.class)) == null || (iMannorDownloadHandlerLIZ = interfaceC21504018yx.LIZ(iLokiBus)) == null) {
                try {
                    Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.mannor.ability.download.DefaultMannorDownloadHandler").getConstructor(Context.class, InterfaceC21504318z0.class).newInstance(context, new InterfaceC21504318z0() { // from class: X.18yy
                    });
                    if (objNewInstance instanceof IMannorDownloadHandler) {
                        objCreateFailure = (IMannorDownloadHandler) objNewInstance;
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.man1.met.do.MannorSubscribeDownloadAppAdMethod", "getDefaultMannorDownloadHandler", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                iMannorDownloadHandlerLIZ = (IMannorDownloadHandler) obj;
            }
            c21505818zF.LJIILIIL = iMannorDownloadHandlerLIZ;
        }
    }

    public final void LIZJ(JSONObject params) {
        C21505818zF c21505818zF;
        Context context;
        Intrinsics.checkNotNullParameter(params, "params");
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null && (context = c21505818zF.LIZ) != null) {
            IMannorDownloadHandler iMannorDownloadHandler = c21505818zF.LJIILIIL;
            if (iMannorDownloadHandler == null) {
                LJ(new ALambdaS162S0400000_44(this, c21505818zF, context, params, 4));
            } else {
                iMannorDownloadHandler.subscribe(context, params);
            }
        }
    }

    public final void LJ(Function0<Unit> function0) {
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            function0.invoke();
        } else {
            this.LIZIZ.post(new ARunnableS378S0100000_42(function0, 1));
        }
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        C21505818zF c21505818zF;
        Context context;
        IMannorDownloadHandler iMannorDownloadHandler;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory = this.LIZ;
        if (mannorContextProviderFactory != null && (c21505818zF = (C21505818zF) mannorContextProviderFactory.LIZIZ(C21505818zF.class)) != null && (context = c21505818zF.LIZ) != null) {
            if (c21505818zF != null && c21505818zF.LJIILIIL != null) {
                if (c21505818zF != null && (iMannorDownloadHandler = c21505818zF.LJIILIIL) != null) {
                    iMannorDownloadHandler.subscribe(context, params);
                    iReturn.onSuccess(new JSONObject());
                    return;
                } else {
                    iReturn.onFailed(0, "jsdownload manager missing");
                    return;
                }
            }
            LJ(new ALambdaS66S0500000_44(this, c21505818zF, context, params, iReturn, 0));
        }
    }
}
