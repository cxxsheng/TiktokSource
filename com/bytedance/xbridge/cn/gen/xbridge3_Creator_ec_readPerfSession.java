package com.bytedance.xbridge.cn.gen;

import X.AbstractC592250N4q;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes7.dex */
public class xbridge3_Creator_ec_readPerfSession {
    public static IDLXBridgeMethod create() {
        return new AbstractC592250N4q() { // from class: X.0N4i
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            public final void LIZ(CompletionBlock completionBlock, String str) {
                completionBlock.onFailure(0, str, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC592190N4k.class)));
            }

            public static void LIZIZ(C592110N4c c592110N4c, CompletionBlock completionBlock) {
                ArrayList arrayList;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC592190N4k.class));
                InterfaceC592190N4k interfaceC592190N4k = (InterfaceC592190N4k) xBaseModelCreateXModel;
                interfaceC592190N4k.setCommon(c592110N4c.LIZ);
                LinkedHashMap<String, C592120N4d> linkedHashMap = c592110N4c.LIZJ;
                if (linkedHashMap != null) {
                    arrayList = new ArrayList(linkedHashMap.size());
                    Iterator<Map.Entry<String, C592120N4d>> it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getValue().LIZIZ());
                    }
                } else {
                    arrayList = null;
                }
                interfaceC592190N4k.setStages(arrayList);
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0034 A[Catch: all -> 0x004b, TryCatch #0 {all -> 0x004b, blocks: (B:7:0x0027, B:9:0x002d, B:12:0x003c, B:14:0x0045, B:13:0x0042, B:10:0x0034), top: B:21:0x0027 }] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r6, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r7, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r8) {
                /*
                    r5 = this;
                    X.0N4l r7 = (X.InterfaceC592200N4l) r7
                    java.lang.String r0 = "bridgeContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "callback"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r2 = r7.getSessionId()
                    java.lang.String r1 = r7.getStage()
                    boolean r0 = kotlin.text.StringsKt.isBlank(r2)
                    if (r0 == 0) goto L25
                    java.lang.String r0 = "invalid session id"
                    r5.LIZ(r8, r0)
                L24:
                    return
                L25:
                    if (r1 == 0) goto L34
                    boolean r0 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Throwable -> L4b
                    if (r0 != 0) goto L34
                    com.bytedance.android.ec.opt.session.ECPerfSessionManager r0 = com.bytedance.android.ec.opt.session.ECPerfSessionManager.LIZ     // Catch: java.lang.Throwable -> L4b
                    X.0N4c r0 = r0.LIZJ(r2, r1)     // Catch: java.lang.Throwable -> L4b
                    goto L3a
                L34:
                    com.bytedance.android.ec.opt.session.ECPerfSessionManager r0 = com.bytedance.android.ec.opt.session.ECPerfSessionManager.LIZ     // Catch: java.lang.Throwable -> L4b
                    X.0N4c r0 = r0.LIZIZ(r2)     // Catch: java.lang.Throwable -> L4b
                L3a:
                    if (r0 != 0) goto L42
                    java.lang.String r0 = "no session info"
                    r5.LIZ(r8, r0)     // Catch: java.lang.Throwable -> L4b
                    goto L45
                L42:
                    LIZIZ(r0, r8)     // Catch: java.lang.Throwable -> L4b
                L45:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4b
                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4b
                    goto L5e
                L4b:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.e.co.hy.bri.ECPerfSessionReadXMethod"
                    java.lang.String r0 = "h"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r0)
                L5e:
                    java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
                    if (r0 == 0) goto L24
                    java.lang.String r1 = "read session fail: "
                    java.lang.String r0 = r0.getMessage()
                    java.lang.String r0 = O.O.C(r1, r0)
                    r5.LIZ(r8, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C592170N4i.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
