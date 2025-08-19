package com.ss.android.ugc.aweme.im.group.impl.business.join.dialog;

import X.AbstractC1837100xnV;
import X.C1835810xlQ;
import X.C1836850xn6;
import X.C1836930xnE;
import X.C1837050xnQ;
import X.C1837110xnW;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo;
import com.ss.android.ugc.aweme.im.service.event.WillCloseHalfChatEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public class ConfirmEnterGroupDialog extends IMEnterGroupDialog {
    public static final C1836930xnE Companion = new Object() { // from class: X.0xnE
    };
    public Function0<Unit> dismissCallBack;
    public boolean isWaitingForStartChatResult;

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public int getDialogType() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Function0<Unit> function0 = this.dismissCallBack;
        if (function0 != null) {
            function0.invoke();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public void initViewModel() {
        AbstractC1837100xnV abstractC1837100xnV;
        if (getHost() != null && (abstractC1837100xnV = (AbstractC1837100xnV) ViewModelProviders.of(this).get(C1837110xnW.class)) != null) {
            setViewModel(abstractC1837100xnV);
            AbstractC1837100xnV viewModel = getViewModel();
            if (viewModel != null) {
                viewModel.hl1(getDialogParams(), getActivity());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public void setDefaultUIWhenLoading() {
        MutableLiveData<Integer> mutableLiveData;
        String joinText;
        GroupVerifyInfo groupVerifyInfo;
        C1836850xn6 enterGroupDelegate = getEnterGroupDelegate();
        if (enterGroupDelegate != null) {
            AbstractC1837100xnV viewModel = getViewModel();
            if (viewModel != null && (groupVerifyInfo = viewModel.D) != null) {
                joinText = groupVerifyInfo.getJoinText();
            } else {
                joinText = null;
            }
            enterGroupDelegate.LJ = joinText;
        }
        AbstractC1837100xnV viewModel2 = getViewModel();
        if (viewModel2 != null && (mutableLiveData = viewModel2.E) != null) {
            mutableLiveData.setValue(5);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public boolean shouldDismissAfterCallStartChat() {
        C1837050xnQ dialogParams;
        String str;
        C1837050xnQ dialogParams2 = getDialogParams();
        if (dialogParams2 != null && dialogParams2.LJJIIZI && (dialogParams = getDialogParams()) != null && dialogParams.LJJIII) {
            C1837050xnQ dialogParams3 = getDialogParams();
            if (dialogParams3 != null) {
                str = dialogParams3.LJIIZILJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "micro_game")) {
                EventBusWrapper.register(this);
                this.isWaitingForStartChatResult = true;
                return false;
            }
        }
        return super.shouldDismissAfterCallStartChat();
    }

    public final void setDismissCallBack(Function0<Unit> function0) {
        this.dismissCallBack = function0;
    }

    @Subscribe
    public final void onOpenHalfChatEvent(WillCloseHalfChatEvent event) {
        Function2<? super Integer, ? super String, Unit> function2;
        Intrinsics.checkNotNullParameter(event, "event");
        dismissAllowingStateLoss();
        C1837050xnQ dialogParams = getDialogParams();
        if (dialogParams != null && (function2 = dialogParams.LJJIJL) != null) {
            function2.invoke(0, "join group and enter group success");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public void onStartChatFailed(C1835810xlQ error) {
        Function2<? super Integer, ? super String, Unit> function2;
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.isWaitingForStartChatResult) {
            dismissAllowingStateLoss();
            C1837050xnQ dialogParams = getDialogParams();
            if (dialogParams != null && (function2 = dialogParams.LJJIJL) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("join group and enter group fail：");
                sb.append(error.LIZJ);
                function2.invoke(0, StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f12070e);
        }
    }
}
