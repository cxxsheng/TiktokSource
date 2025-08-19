package com.bytedance.xbridge.cn.gen;

import X.AbstractC1146380fpR;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatGetWatchVideoTime {
    public static IDLXBridgeMethod create() {
        return new AbstractC1146380fpR() { // from class: X.0fpQ
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00cd  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00d2  */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r18, com.bytedance.ies.xbridge.model.idl.CompletionBlock r19, com.bytedance.ies.xbridge.XBridgePlatformType r20) {
                /*
                    r17 = this;
                    r6 = r18
                    X.0fpS r6 = (X.InterfaceC1146390fpS) r6
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "callback"
                    r3 = r19
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    java.lang.String r0 = "type"
                    r1 = r20
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.Class<com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService> r0 = com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService.class
                    java.lang.Object r0 = com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.getOrNull(r0)
                    com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService r0 = (com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService) r0
                    r2 = 0
                    if (r0 == 0) goto Ld7
                    X.0fjo r0 = r0.getWatchVideoService()
                    if (r0 == 0) goto Ld7
                    com.ss.android.ugc.aweme.watch_video_task.HomepageWatchVideoManager r0 = r0.LIZ()
                L2c:
                    java.lang.String r12 = r6.getTaskID()
                    java.lang.String r14 = r6.getTaskKey()
                    java.lang.String r13 = r6.getToken()
                    java.lang.String r15 = r6.getMark()
                    X.0fpN r11 = new X.0fpN
                    r16 = 240(0xf0, float:3.36E-43)
                    r11.<init>(r12, r13, r14, r15, r16)
                    if (r0 == 0) goto Ld4
                    X.0fpU r7 = r0.LIZ(r11)
                    if (r7 == 0) goto Ld5
                    long r0 = r7.LIZ
                    double r4 = (double) r0
                    r0 = 4652007308841189376(0x408f400000000000, double:1000.0)
                    double r4 = r4 / r0
                    java.lang.Double r8 = java.lang.Double.valueOf(r4)
                L58:
                    X.0fpY r1 = com.ss.android.ugc.aweme.watch_video_task.model.TaskState.Companion
                    if (r7 == 0) goto L60
                    com.ss.android.ugc.aweme.watch_video_task.model.TaskState r0 = r7.LIZIZ
                    if (r0 != 0) goto L62
                L60:
                    com.ss.android.ugc.aweme.watch_video_task.model.TaskState r0 = com.ss.android.ugc.aweme.watch_video_task.model.TaskState.UNKNOW
                L62:
                    r1.getClass()
                    boolean r7 = X.C1146450fpY.LIZ(r0)
                    r9 = 0
                    if (r8 == 0) goto Ld2
                    double r4 = r8.doubleValue()
                    int r0 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                    if (r0 < 0) goto Ld2
                    r5 = 1
                L76:
                    java.lang.Class<X.0fpT> r0 = X.InterfaceC1146400fpT.class
                    kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                    com.bytedance.ies.xbridge.model.idl.XBaseModel r4 = com.bytedance.ies.xbridge.utils.XBridgeKTXKt.createXModel(r0)
                    X.0fpT r4 = (X.InterfaceC1146400fpT) r4
                    if (r8 == 0) goto Lcd
                    r0 = r8
                L85:
                    r4.setCurrentTaskTime(r0)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
                    r4.setTaskCompleted(r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "handle, params="
                    r1.append(r0)
                    org.json.JSONObject r0 = r6.toJSON()
                    r1.append(r0)
                    java.lang.String r0 = ", taskData="
                    r1.append(r0)
                    r1.append(r11)
                    java.lang.String r0 = ", curWatchtime="
                    r1.append(r0)
                    r1.append(r8)
                    java.lang.String r0 = ", isFinished="
                    r1.append(r0)
                    r1.append(r7)
                    java.lang.String r0 = ", valid="
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "luckycatGetWatchVideoTime"
                    com.ss.android.agilelogger.ALog.d(r0, r1)
                    r0 = 2
                    com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r3, r4, r2, r0, r2)
                    return
                Lcd:
                    java.lang.Double r0 = java.lang.Double.valueOf(r9)
                    goto L85
                Ld2:
                    r5 = 0
                    goto L76
                Ld4:
                    r7 = r2
                Ld5:
                    r8 = r2
                    goto L58
                Ld7:
                    r0 = r2
                    goto L2c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1146370fpQ.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
            }
        };
    }
}
