package com.ss.android.ugc.aweme.im.group.impl.business.join.dialog;

import X.AbstractC1837100xnV;
import X.C1834800xjn;
import X.C1835810xlQ;
import X.C1837050xnQ;
import X.C1837120xnX;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.event.WillCloseHalfChatEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public class CommandEnterGroupDialog extends IMEnterGroupDialog {
    public static final C1834800xjn Companion = new Object() { // from class: X.0xjn
    };
    public boolean isWaitingForStartChatResult;

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public int getDialogType() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        AbstractC1837100xnV viewModel = getViewModel();
        Intrinsics.checkNotNull(viewModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.group.impl.business.join.vm.CommandViewModel");
        Function0<Unit> function0 = ((C1837120xnX) viewModel).N;
        if (function0 != null) {
            function0.invoke();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public void initViewModel() {
        AbstractC1837100xnV abstractC1837100xnV;
        if (getHost() != null && (abstractC1837100xnV = (AbstractC1837100xnV) ViewModelProviders.of(this).get(C1837120xnX.class)) != null) {
            setViewModel(abstractC1837100xnV);
            AbstractC1837100xnV viewModel = getViewModel();
            if (viewModel != null) {
                viewModel.hl1(getDialogParams(), getActivity());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public void setDefaultButtonText() {
        CharSequence text;
        Resources resources;
        DuxTextView confirmBtn = getConfirmBtn();
        if (confirmBtn != null) {
            Context context = getContext();
            if (context == null || (resources = context.getResources()) == null || (text = resources.getText(R.string.__res_0x7f11123e)) == null) {
                text = "";
            }
            confirmBtn.setText(text);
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

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog
    public void setDefaultUIWhenLoading() {
        String str;
        CharSequence text;
        Resources resources;
        DuxTextView confirmBtn = getConfirmBtn();
        if (confirmBtn != null) {
            confirmBtn.setEnabled(false);
        }
        C1837050xnQ dialogParams = getDialogParams();
        String str2 = null;
        if (dialogParams != null) {
            str = dialogParams.LJJIJIIJI;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            DuxTextView confirmBtn2 = getConfirmBtn();
            if (confirmBtn2 != null) {
                C1837050xnQ dialogParams2 = getDialogParams();
                if (dialogParams2 != null) {
                    str2 = dialogParams2.LJJIJIIJI;
                }
                confirmBtn2.setText(str2);
                return;
            }
            return;
        }
        DuxTextView confirmBtn3 = getConfirmBtn();
        if (confirmBtn3 == null) {
            return;
        }
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null || (text = resources.getText(R.string.__res_0x7f1140e4)) == null) {
            text = "";
        }
        confirmBtn3.setText(text);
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
                sb.append("join group and enter group fail: ");
                sb.append(error.LIZJ);
                function2.invoke(0, StringBuilderCache.release(sb));
            }
        }
    }
}
