package com.ss.android.ugc.pendant_base.boxvideo;

import X.C1132990fTq;
import X.InterfaceC1131880fS3;
import X.InterfaceC518130KDo;
import X.InterfaceC518150KDq;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveAb;
import defpackage.w1;
import kotlin.jvm.internal.ALambdaS144S0400000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public final class UgLuckyCatTaskPagePendantTaskShowMethod extends w1 {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void handle(IBDXBridgeContext bridgeContext, final InterfaceC518150KDq params, CompletionBlock<InterfaceC518130KDo> callback) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            if (!LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                LuckyBirdServiceImpl.LIZ().LJII(params.getCycle(), params.getPendantConf(), params.getTaskStart());
                return;
            }
            ALog.i("UgLuckyCatTaskPagePendantTaskShowMethod", "start");
            if (PendantFactoryImpl.LJII().LIZIZ() == null) {
                GoldBoosterDowngradeImpl.LIZ().putPendantTask(new ALambdaS144S0400000_25(this, (UgLuckyCatTaskPagePendantTaskShowMethod) bridgeContext, (IBDXBridgeContext) params, (InterfaceC518150KDq) callback, (CompletionBlock<InterfaceC518130KDo>) 7));
                return;
            }
            if (params.getTaskStart()) {
                final String pendantConf = params.getPendantConf();
                if (StringExtKt.isNotNullOrEmpty(pendantConf) && pendantConf != null) {
                    if (PlayletIncentiveAb.LIZ()) {
                        ThreadUtils.getMainThreadHandler().postDelayed(new Runnable() { // from class: X.0fbX
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1131880fS3 interfaceC1131880fS3 = (InterfaceC1131880fS3) GoldPendantService.INSTANCE.query(InterfaceC1131880fS3.class);
                                if (interfaceC1131880fS3 != null) {
                                    interfaceC1131880fS3.LJJIJIL((C1132990fTq[]) GsonUtil.fromJson(pendantConf, new TypeToken<C1132990fTq[]>() { // from class: X.0fbZ
                                    }.getType()), params.getCycle());
                                }
                            }
                        }, 1500L);
                    } else {
                        InterfaceC1131880fS3 interfaceC1131880fS3 = (InterfaceC1131880fS3) GoldPendantService.INSTANCE.query(InterfaceC1131880fS3.class);
                        if (interfaceC1131880fS3 != null) {
                            interfaceC1131880fS3.LJJIJIL((C1132990fTq[]) GsonUtil.fromJson(pendantConf, new TypeToken<C1132990fTq[]>() { // from class: X.0fba
                            }.getType()), params.getCycle());
                        }
                    }
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC518130KDo.class));
                    ((InterfaceC518130KDo) xBaseModelCreateXModel).setCode(1);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "pendant data is null", null, 4, null);
                return;
            }
            InterfaceC1131880fS3 interfaceC1131880fS32 = (InterfaceC1131880fS3) GoldPendantService.INSTANCE.query(InterfaceC1131880fS3.class);
            if (interfaceC1131880fS32 != null) {
                interfaceC1131880fS32.LLILZIL();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.box.ugl1", "h", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ALog.i("UgLuckyCatTaskPagePendantTaskShowMethod", e.getMessage());
        }
    }
}
