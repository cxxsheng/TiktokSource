package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C08VK;
import X.InterfaceC1702260uI1;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.BasicReadSendStatusUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.StoryVideoReadSendStatusController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.UploadReadSendStatusUI;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UploadSendCellUI extends AbsCellUI<UploadSendState> implements C08VK, InterfaceC1702260uI1 {
    public ReadSendStatusController controller;
    public BasicReadSendStatusUI mUI;
    public ViewStub mView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.e4w;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public ViewGroup.LayoutParams getLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // X.C08VK
    public ViewStub getSendStatusStub() {
        ViewStub viewStub = this.mView;
        if (viewStub == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mView");
            return null;
        }
        return viewStub;
    }

    @Override // X.C08VK
    public boolean isWallpaperFinalSet() {
        UploadSendState mState = getMState();
        if (mState != null) {
            return mState.isWallpaperFinalSet();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        BasicReadSendStatusUI basicReadSendStatusUI = this.mUI;
        if (basicReadSendStatusUI != null) {
            basicReadSendStatusUI.detach();
        }
    }

    @Override // X.C08VK
    public void onViewClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.InterfaceC1702260uI1
    public void resendMsg(Message message) {
        Function1<Unit, Unit> clickListener;
        Intrinsics.checkNotNullParameter(message, "message");
        UploadSendState mState = getMState();
        if (mState != null && (clickListener = mState.getClickListener()) != null) {
            clickListener.invoke(Unit.INSTANCE);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1c11);
        this.mView = viewStub;
        return viewStub;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((UploadSendState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(UploadSendState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        if (message != null && message.isSelf() && !message.isRecalled() && !message.isDeleted()) {
            if (this.mUI == null && state.getStateContext() != null) {
                this.mUI = new UploadReadSendStatusUI(this, state.getStateContext());
            }
            if (this.controller == null) {
                this.controller = new StoryVideoReadSendStatusController(this);
            }
            ReadSendStatusController readSendStatusController = this.controller;
            if (readSendStatusController != null) {
                if (message.getMsgStatus() != 0 && message.getMsgStatus() != 1 && message.getMsgStatus() != 3) {
                    ViewStub viewStub = this.mView;
                    if (viewStub == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mView");
                        viewStub = null;
                    }
                    viewStub.setVisibility(8);
                    return;
                }
                readSendStatusController.LJIILJJIL(getMHolderContext().getActivity(), message);
                BasicReadSendStatusUI basicReadSendStatusUI = this.mUI;
                if (basicReadSendStatusUI == null) {
                    return;
                }
                basicReadSendStatusUI.LIZ(message, readSendStatusController);
            }
        }
    }
}
