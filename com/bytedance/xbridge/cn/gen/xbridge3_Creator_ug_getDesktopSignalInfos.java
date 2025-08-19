package com.bytedance.xbridge.cn.gen;

import X.AbstractC1119270f7i;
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
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes19.dex */
public class xbridge3_Creator_ug_getDesktopSignalInfos {
    public static IDLXBridgeMethod create() {
        return new AbstractC1119270f7i() { // from class: X.0f7h
            public static List LIZ(List list) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    DesktopSignal desktopSignal = (DesktopSignal) it.next();
                    InterfaceC1119290f7k interfaceC1119290f7k = (InterfaceC1119290f7k) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1119290f7k.class));
                    interfaceC1119290f7k.setConsumerScene(desktopSignal.getConsumerScene());
                    InterfaceC1119310f7m interfaceC1119310f7m = (InterfaceC1119310f7m) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1119310f7m.class));
                    interfaceC1119310f7m.setSignalSource(desktopSignal.getSignalInfo().getSignalSource());
                    interfaceC1119310f7m.setInfo(desktopSignal.getSignalInfo().getInfo());
                    interfaceC1119290f7k.setSignalInfo(interfaceC1119310f7m);
                    arrayList.add(interfaceC1119290f7k);
                }
                ALog.i("GetDesktopSignalInfosMethod", "Converted signals");
                return arrayList;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1119300f7l params = (InterfaceC1119300f7l) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                ALog.i("GetDesktopSignalInfosMethod", "Received params:");
                try {
                    List<DesktopSignal> listLIZ = C1118830f70.LIZ.LIZ(params.getSource(), params.getConsumerScene());
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1119280f7j.class));
                    InterfaceC1119280f7j interfaceC1119280f7j = (InterfaceC1119280f7j) xBaseModelCreateXModel;
                    interfaceC1119280f7j.setCode(1);
                    interfaceC1119280f7j.setResult(LIZ(listLIZ));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Processing success, QueueSignalStrategy, desktopSignalInfos is ");
                    sb.append(listLIZ);
                    ALog.i("GetDesktopSignalInfosMethod", StringBuilderCache.release(sb));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (InterfaceC1119280f7j) xBaseModelCreateXModel, null, 2, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.js.get68", "h", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Error occurred: ");
                    sb2.append(e.getMessage());
                    ALog.e("GetDesktopSignalInfosMethod", StringBuilderCache.release(sb2));
                    InterfaceC1119280f7j interfaceC1119280f7j2 = (InterfaceC1119280f7j) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1119280f7j.class));
                    interfaceC1119280f7j2.setCode(0);
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC1119280f7j2, null, 2, null);
                }
            }
        };
    }
}
