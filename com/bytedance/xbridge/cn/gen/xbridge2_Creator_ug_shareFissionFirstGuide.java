package com.bytedance.xbridge.cn.gen;

import X.AbstractC1504310p8k;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.model.PendantAwardData;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge2_Creator_ug_shareFissionFirstGuide {
    public static IDLXBridgeMethod create() {
        return new AbstractC1504310p8k() { // from class: X.0p8m
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                final InterfaceC1504320p8l params = (InterfaceC1504320p8l) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle, awardAmount=");
                sb.append(params.getAwardAmount().intValue());
                ALog.i("ug.shareFissionFirstGuide", StringBuilderCache.release(sb));
                C537801wT.LIZIZ(new Runnable() { // from class: X.03ni
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PendantAwardData value;
                        int i;
                        int i2;
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        if (currentActivity == null) {
                            currentActivity = ActivityStack.getTopActivity();
                        }
                        C992703ne c992703ne = ShareFissionFeedVM.s;
                        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(currentActivity);
                        if (shareFissionFeedVMLIZ != null) {
                            QLiveData<String> qLiveData = shareFissionFeedVMLIZ.c;
                            if (qLiveData != null) {
                                qLiveData.setValue("lynx");
                            }
                            QLiveData<PendantAwardData> qLiveData2 = shareFissionFeedVMLIZ.e;
                            if (qLiveData2 != null) {
                                value = qLiveData2.getValue();
                            } else {
                                value = null;
                                if (shareFissionFeedVMLIZ == null) {
                                    return;
                                }
                            }
                            QLiveData<PendantAwardData> qLiveData3 = shareFissionFeedVMLIZ.e;
                            if (qLiveData3 != null) {
                                PendantAwardData.TaskStatus taskStatus = PendantAwardData.TaskStatus.DOING;
                                int iIntValue = params.getAwardAmount().intValue();
                                if (value != null) {
                                    i = value.LIZJ;
                                    i2 = value.LIZLLL;
                                } else {
                                    i = 0;
                                    i2 = 0;
                                }
                                qLiveData3.setValue(new PendantAwardData(taskStatus, iIntValue, i, i2, false));
                            }
                        }
                    }
                });
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1504340p8n.class), null, 2, null);
            }
        };
    }
}
