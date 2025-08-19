package com.ss.android.ugc.aweme.im.business.chat.feature.editrecallmsg;

import X.C0K4T;
import X.C558860LpB;
import X.InterfaceC577380Mdx;
import Y.AObjectS70S0200000_13;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.TextRecallRewriteExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RecallTextRewriteViewModel extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(508));
    public final Lazy b = LazyKt__LazyJVMKt.lazy((RecallTextRewriteViewModel$refreshRecalledMsg$2) new Function0<MutableLiveData<Map<String, ? extends Boolean>>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.editrecallmsg.RecallTextRewriteViewModel$refreshRecalledMsg$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Map<String, ? extends Boolean>> invoke() {
            return new MutableLiveData<>();
        }
    });
    public TransmitHandler c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        TransmitHandler transmitHandler = this.c;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
    }

    public final void Zk1(final Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (TextRecallRewriteExperiment.LIZ() && msg.isSelf() && msg.getMsgType() == 7 && msg.isRecalled()) {
            long jLIZ = C0K4T.LIZ(msg);
            if (jLIZ > 0) {
                if (this.c == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
                    QmiHandler.setName2(transmitHandler, "RecallTextRewriteViewModel_refreshRecalledMsg_refreshHandler");
                    this.c = transmitHandler;
                }
                TransmitHandler transmitHandler2 = this.c;
                if (transmitHandler2 != null) {
                    transmitHandler2.postDelayed(new Runnable() { // from class: X.0Mdw
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put(msg.getUuid(), Boolean.TRUE);
                            ((LiveData) this.a.b.getValue()).postValue(linkedHashMap);
                        }
                    }, jLIZ);
                }
            }
        }
    }

    public final void Yk1(LifecycleOwner lifecycleOwner, InterfaceC577380Mdx inputView) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(inputView, "inputView");
        ((LiveData) this.a.getValue()).setValue(null);
        ((LiveData) this.a.getValue()).observe(lifecycleOwner, new AObjectS70S0200000_13(inputView, lifecycleOwner, 5));
    }
}
