package com.ss.android.ugc.aweme.im.sdk.workbench.detail.conversation;

import X.C1865580yXR;
import X.InterfaceC1860130yOe;
import Y.ACallableS114S0200000_19;
import Y.AContinuationS679S0100000_34;
import android.os.Handler;
import android.os.Message;
import bolts.Task;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImWorkBenchCoopConversationIntervalSetting;
import com.ss.android.ugc.aweme.im.sdk.common.ListViewModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.bridge.WorkBenchNoticeBody;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.ConversationCardBody;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class WorkBenchConversationViewModel extends ListViewModel<C1865580yXR> implements InterfaceC1860130yOe {
    public static final long k = ((Number) ImWorkBenchCoopConversationIntervalSetting.LIZ.getValue()).longValue();
    public WorkBenchConversationFragment e;
    public boolean f;
    public long g;
    public long h;
    public final Function1<ConversationCardBody, C1865580yXR> i = new ALambdaS920S0100000_36(this, 431);
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 766));

    @Override // X.InterfaceC1860130yOe
    public final void L20(WorkBenchNoticeBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        List<ConversationCardBody> conversationList = body.getConversationList();
        if (conversationList != null && !conversationList.isEmpty()) {
            ImTask.callInBackground("WorkBenchConversationViewModel_onReceivedUpdateMsg", new ACallableS114S0200000_19(this, conversationList, 6)).continueWith(new AContinuationS679S0100000_34(this, 24), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void kl1(boolean z) {
        if (!this.f) {
            IMLog.i("canRequest = false");
            return;
        }
        QmiHandler.removeMessages2((Handler) this.j.getValue(), 20211202);
        Message messageObtainMessage = ((Handler) this.j.getValue()).obtainMessage(20211202);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        if (z) {
            ((Handler) this.j.getValue()).sendMessage(messageObtainMessage);
        } else {
            ((Handler) this.j.getValue()).sendMessageDelayed(messageObtainMessage, k - (System.currentTimeMillis() - this.g));
        }
    }
}
