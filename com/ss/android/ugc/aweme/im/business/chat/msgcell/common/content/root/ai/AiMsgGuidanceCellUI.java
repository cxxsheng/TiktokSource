package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.AbstractC1706170uOK;
import X.C05I4;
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
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.ailike.AIMsgGuidanceView;
import com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService;
import com.ss.android.ugc.aweme.im.sdk.core.AIRobotReplyScene;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class AiMsgGuidanceCellUI extends AbsCellUI<AiMsgGuidanceState> {
    public AbstractC1706170uOK aiMsgGuidanceView;
    public final Lazy chatListApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 457));
    public ViewStub mViewStub;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._2_res_0x7f0a066f;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final void hideAiGuidanceView() {
        AbstractC1706170uOK abstractC1706170uOK = this.aiMsgGuidanceView;
        if (abstractC1706170uOK != null) {
            abstractC1706170uOK.LIZLLL();
        }
    }

    private final void unbindBottomReply() {
        AbstractC1706170uOK abstractC1706170uOK = this.aiMsgGuidanceView;
        if (abstractC1706170uOK != null) {
            abstractC1706170uOK.LJ();
        }
    }

    public final ListLogicApi getChatListApi() {
        return (ListLogicApi) this.chatListApi$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        AbstractC1706170uOK abstractC1706170uOK = this.aiMsgGuidanceView;
        if (abstractC1706170uOK != null) {
            abstractC1706170uOK.LJ();
        }
    }

    private final void showAiGuidanceView(AiMsgGuidanceState aiMsgGuidanceState) {
        AbstractC1706170uOK abstractC1706170uOK;
        AIRobotReplyScene aIRobotReplySceneLIZIZ;
        CellInteract cellInteract;
        Message messageLJJIL;
        if (this.aiMsgGuidanceView == null) {
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            ViewStub viewStub = null;
            AbstractC1706170uOK abstractC1706170uOK2 = null;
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
                ExViewStub formatAiGuidanceView = iIMInternalFormatServiceLJ.getFormatAiGuidanceView(viewStub2, getMHolderContext().getContext());
                if (formatAiGuidanceView instanceof AbstractC1706170uOK) {
                    abstractC1706170uOK2 = (AbstractC1706170uOK) formatAiGuidanceView;
                }
                this.aiMsgGuidanceView = abstractC1706170uOK2;
            } else {
                ViewStub viewStub3 = this.mViewStub;
                if (viewStub3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
                } else {
                    viewStub = viewStub3;
                }
                this.aiMsgGuidanceView = new AIMsgGuidanceView(viewStub, getMHolderContext().getContext());
            }
        }
        AbstractC1706170uOK abstractC1706170uOK3 = this.aiMsgGuidanceView;
        if (abstractC1706170uOK3 != null) {
            abstractC1706170uOK3.setVisibility(0);
        }
        if (aiMsgGuidanceState.getMsg() != null && (abstractC1706170uOK = this.aiMsgGuidanceView) != null) {
            abstractC1706170uOK.LIZJ(aiMsgGuidanceState.getMsg());
        }
        ListLogicApi chatListApi = getChatListApi();
        if (chatListApi != null && !chatListApi.longClickWindowsIsShowing()) {
            if (IMFormatFpsOptExp.LIZIZ()) {
                TimonTransmit.android_view_View_post(getItemView(), new Runnable() { // from class: X.0uOJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ListLogicApi chatListApi2 = this.a.getChatListApi();
                        if (chatListApi2 != null) {
                            chatListApi2.scrollToBottom("AiMsgGuidanceCellUI", true, null, -1);
                        }
                    }
                });
                return;
            }
            ListLogicApi chatListApi2 = getChatListApi();
            if (chatListApi2 == null) {
                return;
            }
            chatListApi2.startSmoothScrollToBottom("AiMsgGuidanceCellUI");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.mViewStub = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1a76);
        EventBusWrapper.register(this);
        ViewStub viewStub2 = this.mViewStub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
            return null;
        }
        return viewStub2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AiMsgGuidanceState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(AiMsgGuidanceState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getCanShow()) {
            showAiGuidanceView(state);
        } else {
            hideAiGuidanceView();
        }
    }
}
