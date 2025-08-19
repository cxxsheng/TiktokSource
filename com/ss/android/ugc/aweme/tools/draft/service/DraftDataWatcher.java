package com.ss.android.ugc.aweme.tools.draft.service;

import X.RunnableC427030Gi2;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS77S0210000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftDataWatcher implements IDraftDataWatcher {
    public final HashSet<IDraftDataWatcher.DraftDataCallback> LIZ = new HashSet<>();
    public final TransmitHandler LIZIZ;

    public DraftDataWatcher() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DraftDataWatcher_<init>_mMainHandler");
        this.LIZIZ = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher
    public final synchronized void registerListener(IDraftDataWatcher.DraftDataCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.add(callback);
    }

    @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher
    public final synchronized void unregisterListener(IDraftDataWatcher.DraftDataCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.remove(callback);
    }

    @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher
    public final synchronized void notifyDraftSave(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Iterator<IDraftDataWatcher.DraftDataCallback> it = this.LIZ.iterator();
        while (it.hasNext()) {
            this.LIZIZ.post(new RunnableC427030Gi2(new ALambdaS534S0200000_9(it.next(), draft, 52)));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher
    public final synchronized void notifyDraftUpdate(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Iterator<IDraftDataWatcher.DraftDataCallback> it = this.LIZ.iterator();
        while (it.hasNext()) {
            this.LIZIZ.post(new RunnableC427030Gi2(new ALambdaS534S0200000_9(it.next(), draft, 53)));
        }
    }

    @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher
    public final synchronized void notifyDraftDelete(List<? extends AwemeDraft> drafts, boolean z) {
        Intrinsics.checkNotNullParameter(drafts, "drafts");
        Iterator<IDraftDataWatcher.DraftDataCallback> it = this.LIZ.iterator();
        while (it.hasNext()) {
            this.LIZIZ.post(new RunnableC427030Gi2(new ALambdaS77S0210000_9(it.next(), (IDraftDataWatcher.DraftDataCallback) drafts, (List<? extends AwemeDraft>) z, true)));
        }
    }
}
