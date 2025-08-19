package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.C05I4;
import X.C1706430uOk;
import X.C1709040uSx;
import X.C1754270vdu;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService;
import com.ss.android.ugc.aweme.im.sdk.core.AIRobotReplyScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class AiMsgLikeCellUI extends AbsCellUI<AiMsgLikeState> {
    public C1706430uOk aiMsgLikeView;
    public final Lazy chatListApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 458));
    public ViewStub mViewStub;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._3_res_0x7f0a0670;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final void unbindBottomReply() {
        C1706430uOk c1706430uOk = this.aiMsgLikeView;
        if (c1706430uOk != null) {
            c1706430uOk.h = null;
        }
    }

    private final void hideAiLikeView() {
        C1706430uOk c1706430uOk = this.aiMsgLikeView;
        if (c1706430uOk != null) {
            c1706430uOk.setVisibility(8);
        }
    }

    public final ListLogicApi getChatListApi() {
        return (ListLogicApi) this.chatListApi$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        C1706430uOk c1706430uOk = this.aiMsgLikeView;
        if (c1706430uOk != null) {
            c1706430uOk.h = null;
        }
    }

    private final void showAiLikeView(AiMsgLikeState aiMsgLikeState) {
        C1706430uOk c1706430uOk;
        AIRobotReplyScene aIRobotReplySceneLIZIZ;
        CellInteract cellInteract;
        Message messageLJJIL;
        if (this.aiMsgLikeView == null) {
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            ViewStub viewStub = null;
            C1706430uOk c1706430uOk2 = null;
            if (cellInteractLIZ != null && (cellInteract = cellInteractLIZ.r) != null && (messageLJJIL = cellInteract.LJJIL()) != null) {
                aIRobotReplySceneLIZIZ = C1709040uSx.LIZIZ(messageLJJIL);
            } else {
                aIRobotReplySceneLIZIZ = null;
            }
            if (aIRobotReplySceneLIZIZ == AIRobotReplyScene.FORMAT_SINGLE) {
                IIMInternalFormatService iIMInternalFormatServiceLJ = C1754270vdu.LJ();
                ViewStub viewStub2 = this.mViewStub;
                if (viewStub2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
                    viewStub2 = null;
                }
                ExViewStub formatAiLikeView = iIMInternalFormatServiceLJ.getFormatAiLikeView(viewStub2, getMHolderContext().getContext());
                if (formatAiLikeView instanceof C1706430uOk) {
                    c1706430uOk2 = (C1706430uOk) formatAiLikeView;
                }
                this.aiMsgLikeView = c1706430uOk2;
            } else {
                ViewStub viewStub3 = this.mViewStub;
                if (viewStub3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
                } else {
                    viewStub = viewStub3;
                }
                this.aiMsgLikeView = new C1706430uOk(viewStub, getMHolderContext().getContext());
            }
        }
        C1706430uOk c1706430uOk3 = this.aiMsgLikeView;
        if (c1706430uOk3 != null) {
            c1706430uOk3.setVisibility(0);
        }
        if (aiMsgLikeState.getMsg() != null && (c1706430uOk = this.aiMsgLikeView) != null) {
            c1706430uOk.LIZJ(aiMsgLikeState.getMsg(), aiMsgLikeState.getShowPublish());
        }
        ListLogicApi chatListApi = getChatListApi();
        if (chatListApi != null && !chatListApi.longClickWindowsIsShowing()) {
            if (IMFormatFpsOptExp.LIZIZ()) {
                TimonTransmit.android_view_View_post(getItemView(), new Runnable() { // from class: X.0uOM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ListLogicApi chatListApi2 = this.a.getChatListApi();
                        if (chatListApi2 != null) {
                            chatListApi2.scrollToBottom("AiMsgLikeCellUI", true, null, -1);
                        }
                    }
                });
                return;
            }
            ListLogicApi chatListApi2 = getChatListApi();
            if (chatListApi2 == null) {
                return;
            }
            chatListApi2.startSmoothScrollToBottom("AiMsgLikeCellUI");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.mViewStub = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1a77);
        ViewStub viewStub2 = this.mViewStub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
            return null;
        }
        return viewStub2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AiMsgLikeState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(AiMsgLikeState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getCanShow()) {
            showAiLikeView(state);
        } else {
            hideAiLikeView();
        }
    }
}
