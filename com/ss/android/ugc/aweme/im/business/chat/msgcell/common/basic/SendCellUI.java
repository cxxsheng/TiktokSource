package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C08VK;
import X.C0MYI;
import X.C2171008Vt;
import X.InterfaceC1702260uI1;
import X.InterfaceC2170908Vs;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.ReadSendStatusUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class SendCellUI extends AbsCellUI<SendState> implements C08VK, InterfaceC1702260uI1 {
    public final Lazy controller$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 316));
    public C0MYI mUI;
    public ViewStub mView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k_2_res_0x7f0a4cab;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public ViewGroup.LayoutParams getLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public InterfaceC2170908Vs provideController() {
        return new ReadSendStatusController(this);
    }

    private final InterfaceC2170908Vs getController() {
        return (InterfaceC2170908Vs) this.controller$delegate.getValue();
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
        SendState mState = getMState();
        if (mState != null) {
            return mState.isWallpaperFinalSet();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        C0MYI c0myi = this.mUI;
        if (c0myi != null) {
            c0myi.detach();
        }
    }

    @Override // X.C08VK
    public void onViewClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public C0MYI provideUI(C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new ReadSendStatusUI(this, stateContext);
    }

    @Override // X.InterfaceC1702260uI1
    public void resendMsg(Message message) {
        Function1<Unit, Unit> clickListener;
        Intrinsics.checkNotNullParameter(message, "message");
        SendState mState = getMState();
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
        onBindState((SendState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(SendState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        if (message != null && message.isSelf() && !message.isRecalled() && !message.isDeleted()) {
            if (this.mUI == null && state.getStateContext() != null) {
                this.mUI = provideUI(state.getStateContext());
            }
            IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send cell bind ");
            sb.append(message.getMsgStatus());
            sb.append(' ');
            sb.append(message.getUuid());
            ViewStub viewStub = null;
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (message.getMsgStatus() != 1 && message.getMsgStatus() != 3) {
                ViewStub viewStub2 = this.mView;
                if (viewStub2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mView");
                } else {
                    viewStub = viewStub2;
                }
                viewStub.setVisibility(8);
                C0MYI c0myi = this.mUI;
                if (c0myi != null) {
                    c0myi.detach();
                    return;
                }
                return;
            }
            getController().LJIILJJIL(getMHolderContext().getActivity(), message);
            C0MYI c0myi2 = this.mUI;
            if (c0myi2 == null) {
                return;
            }
            c0myi2.LIZ(message, getController());
        }
    }
}
