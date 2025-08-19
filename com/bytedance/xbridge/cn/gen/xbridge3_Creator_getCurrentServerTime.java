package com.bytedance.xbridge.cn.gen;

import X.AbstractC1497420oxd;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public class xbridge3_Creator_getCurrentServerTime {
    public static IDLXBridgeMethod create() {
        return new AbstractC1497420oxd() { // from class: X.0pAb
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1497430oxe.class));
                InterfaceC1497430oxe interfaceC1497430oxe = (InterfaceC1497430oxe) xBaseModelCreateXModel;
                long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
                if (currentTimeStamp <= 0) {
                    LuckyDogSettingsManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                    currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
                }
                long j = currentTimeStamp / 1000;
                if (j <= 0) {
                    C2309221FKj.LJ(1);
                }
                interfaceC1497430oxe.setCurrentServerTime(Long.valueOf(j));
                interfaceC1497430oxe.setCurrentServerTimeMills(Long.valueOf(IMProxy.get().getUtilService().LJIIJJI()));
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
