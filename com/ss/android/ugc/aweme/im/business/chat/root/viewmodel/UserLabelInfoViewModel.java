package com.ss.android.ugc.aweme.im.business.chat.root.viewmodel;

import X.C09DG;
import X.C09DH;
import X.C09DI;
import X.InterfaceC1725570utc;
import Y.ACallableS400S0100000_13;
import Y.ACallableS4S1000000_12;
import Y.AContinuationS659S0100000_4;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.single.IMUserLabelManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class UserLabelInfoViewModel extends ViewModel implements InterfaceC1725570utc {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(528));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(527));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(526));
    public final MutableLiveData<Message> d = new MutableLiveData<>();

    @Override // X.InterfaceC1725570utc
    public final int getPriority() {
        return 3;
    }

    @Override // X.InterfaceC1725570utc
    public final boolean yC(C09DI params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof C09DH) {
            C09DH c09dh = (C09DH) params;
            if (c09dh.LIZLLL != null && ConversationExtKt.LLJJIJI(c09dh.LIZJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Yk1(IMUser iMUser) {
        if (IMUserLabelManager.LJ(iMUser)) {
            IMLog.i("the label info is expired ");
            IMUserLabelManager.LIZ(new ALambdaS888S0100000_4(this, 267), iMUser);
        } else {
            IMLog.i("the label info is not expired ");
            Zk1(new ALambdaS888S0100000_4(this, 268), iMUser);
        }
    }

    public static void Zk1(final Function1 function1, IMUser iMUser) {
        String userLabelInfo;
        if (iMUser != null && (userLabelInfo = iMUser.getUserLabelInfo()) != null) {
            ImTask.callInBackground("UserLabelInfoViewModel_getLabelInfo2Title", new ACallableS4S1000000_12(userLabelInfo, 0)).continueWith(new Continuation() { // from class: X.02hZ
                /* JADX WARN: Multi-variable type inference failed */
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    Function1<String, Unit> function12;
                    if (task.isFaulted()) {
                        Function1<String, Unit> function13 = function1;
                        if (function13 != null) {
                            function13.invoke("");
                        }
                    } else if (task.isCompleted() && (function12 = function1) != 0) {
                        Object result = task.getResult();
                        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                        function12.invoke(result);
                    }
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        } else {
            function1.invoke("");
        }
    }

    @Override // X.InterfaceC1725570utc
    public final void Jx0(C09DI params, C09DG callback) {
        IMUser iMUser;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMLog.i("add user label card into messageList");
        if ((params instanceof C09DH) && (iMUser = ((C09DH) params).LIZLLL) != null) {
            ImTask.callInBackground("UserLabelInfoViewModel_getLabelCardMessage", new ACallableS400S0100000_13(iMUser, 10)).continueWith(new AContinuationS659S0100000_4(new ALambdaS227S0300000_4(this, params, callback, 18), 0), Task.UI_THREAD_EXECUTOR);
        } else {
            callback.onMessageCardCreatedFail(this);
        }
    }
}
