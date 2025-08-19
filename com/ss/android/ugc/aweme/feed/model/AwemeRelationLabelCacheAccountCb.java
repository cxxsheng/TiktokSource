package com.ss.android.ugc.aweme.feed.model;

import X.C20440214rl;
import X.InterfaceC20452714tm;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class AwemeRelationLabelCacheAccountCb implements InterfaceC20452714tm {
    public static final AwemeRelationLabelCacheAccountCb INSTANCE = new AwemeRelationLabelCacheAccountCb();

    @Override // X.InterfaceC20452714tm
    public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
        Intrinsics.checkNotNullParameter(type, "type");
        boolean z = AwemeRelationLabelCache.hasClearedFromOnDes;
        IMLog iMLog = IMLog.LIZ;
        if (AwemeRelationLabelCache.LIZIZ()) {
            AwemeRelationLabelCache.LIZ(1);
            if (!AwemeRelationLabelCache.hasClearedFromOnDes) {
                IMLog.i("Label_cache not clear from onDes");
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "AwemeRelationLabelCache_onAccountChange");
                transmitHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.model.AwemeRelationLabelCache.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!AwemeRelationLabelCache.hasClearedFromOnDes) {
                            IMLog.i("Label_cache not clear from onDes after 5s");
                            TrackerAttributionWrapper.LIZLLL("label_cache_not_clear", "com.ss.android.ugc.aweme.feed.model.AwemeRelationLabelCache", "com.ss.android.ugc.aweme.feed.model.AwemeRelationLabelCache$1", "run", "()V", "0");
                        } else {
                            AwemeRelationLabelCache.hasClearedFromOnDes = false;
                        }
                    }
                }, 5000L);
                return;
            }
            AwemeRelationLabelCache.hasClearedFromOnDes = false;
        }
    }
}
