package com.bytedance.xbridge.cn.gen;

import X.C0KQA;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge2_Creator_ug_shareFissionFeedVideo {
    public static IDLXBridgeMethod create() {
        return new C0KQA() { // from class: X.0KQB
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                final C0KQC params = (C0KQC) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle, enterFrom=");
                sb.append(params.getEnterFrom());
                ALog.i("ug.shareFissionFeedVideo", StringBuilderCache.release(sb));
                C537801wT.LIZIZ(new Runnable() { // from class: X.0fhW
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
                    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
                    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r3 = this;
                            X.0KQC r0 = r1
                            java.lang.String r2 = r0.getEnterFrom()
                            if (r2 == 0) goto L23
                            int r1 = r2.hashCode()
                            r0 = -973928238(0xffffffffc5f308d2, float:-7777.1025)
                            if (r1 == r0) goto L54
                            r0 = -934416123(0xffffffffc84df105, float:-210884.08)
                            if (r1 == r0) goto L49
                            r0 = 418680276(0x18f48dd4, float:6.321573E-24)
                            if (r1 != r0) goto L23
                            java.lang.String r0 = "revenue_record"
                            boolean r0 = r2.equals(r0)
                            if (r0 != 0) goto L5d
                        L23:
                            X.0KQC r0 = r1
                            java.lang.String r2 = r0.getEnterFrom()
                            if (r2 != 0) goto L2d
                            java.lang.String r2 = ""
                        L2d:
                            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                            android.app.Activity r1 = r0.getCurrentActivity()
                            if (r1 != 0) goto L39
                            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
                        L39:
                            X.03ne r0 = com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM.s
                            com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM r0 = X.C992203nZ.LIZ(r1)
                            if (r0 == 0) goto L48
                            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r0 = r0.g
                            if (r0 == 0) goto L48
                            r0.setValue(r2)
                        L48:
                            return
                        L49:
                            java.lang.String r0 = "retain"
                            boolean r0 = r2.equals(r0)
                            if (r0 == 0) goto L23
                            java.lang.String r2 = "pop"
                            goto L2d
                        L54:
                            java.lang.String r0 = "revenue_page"
                            boolean r0 = r2.equals(r0)
                            if (r0 != 0) goto L5d
                            goto L23
                        L5d:
                            java.lang.String r2 = "task"
                            goto L2d
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1141470fhW.run():void");
                    }
                });
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C0KQ9.class), null, 2, null);
            }
        };
    }
}
