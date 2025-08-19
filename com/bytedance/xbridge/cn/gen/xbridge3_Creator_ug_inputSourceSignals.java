package com.bytedance.xbridge.cn.gen;

import X.AbstractC1119400f7v;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.example.ug.explore.api.widget.signal.config.DesktopSignal;
import com.example.ug.explore.api.widget.signal.config.SignalInfo;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class xbridge3_Creator_ug_inputSourceSignals {
    public static IDLXBridgeMethod create() {
        return new AbstractC1119400f7v() { // from class: X.0f7u
            public static List LIZ(InterfaceC1119410f7w interfaceC1119410f7w) {
                ALog.i("InputSourceSignalsMethod", "Converting signals:");
                List<InterfaceC1119430f7y> signal = interfaceC1119410f7w.getSignal();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(signal, 10));
                for (InterfaceC1119430f7y interfaceC1119430f7y : signal) {
                    arrayList.add(new DesktopSignal(interfaceC1119430f7y.getConsumerScene(), new SignalInfo(interfaceC1119430f7y.getSignalInfo().getSignalSource(), interfaceC1119430f7y.getSignalInfo().getInfo())));
                }
                ALog.i("InputSourceSignalsMethod", "Converted desktop signals");
                return arrayList;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1119410f7w params = (InterfaceC1119410f7w) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    ALog.i("InputSourceSignalsMethod", "Received params");
                    C1118830f70.LIZJ(params.getSource(), LIZ(params), params.getOperationType());
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1119420f7x.class));
                    InterfaceC1119420f7x interfaceC1119420f7x = (InterfaceC1119420f7x) xBaseModelCreateXModel;
                    interfaceC1119420f7x.setCode(1);
                    interfaceC1119420f7x.setResult(Boolean.TRUE);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Processing success, inputSourceSignals is ");
                    sb.append(true);
                    ALog.i("InputSourceSignalsMethod", StringBuilderCache.release(sb));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (InterfaceC1119420f7x) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.js.inp10", "h", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Error occurred: ");
                    sb2.append(e.getMessage());
                    ALog.i("InputSourceSignalsMethod", StringBuilderCache.release(sb2));
                    InterfaceC1119420f7x interfaceC1119420f7x2 = (InterfaceC1119420f7x) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1119420f7x.class));
                    interfaceC1119420f7x2.setCode(0);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1119420f7x2, null, 2, null);
                }
            }
        };
    }
}
