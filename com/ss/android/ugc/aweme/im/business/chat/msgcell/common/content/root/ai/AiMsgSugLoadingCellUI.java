package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.C05I4;
import X.C1709040uSx;
import X.C1754270vdu;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.ailike.AIMsgSugLoadingView;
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
public final class AiMsgSugLoadingCellUI extends AbsCellUI<AiMsgSugLoadingState> {
    public AIMsgSugLoadingView aiMsgSugLoadingView;
    public final Lazy chatListApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 459));
    public ViewStub mViewStub;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._4_res_0x7f0a0671;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final ListLogicApi getChatListApi() {
        return (ListLogicApi) this.chatListApi$delegate.getValue();
    }

    private final void hideAiSugLoadingView() {
        AIMsgSugLoadingView aIMsgSugLoadingView = this.aiMsgSugLoadingView;
        if (aIMsgSugLoadingView != null) {
            LottieAnimationView lottieAnimationView = null;
            QmiHandler.removeCallbacksAndMessages2((Handler) aIMsgSugLoadingView.b.getValue(), null);
            aIMsgSugLoadingView.setVisibility(8);
            LottieAnimationView lottieAnimationView2 = aIMsgSugLoadingView.a;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animView");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            lottieAnimationView.pauseAnimation();
        }
    }

    private final void unbindBottomReply() {
        AIMsgSugLoadingView aIMsgSugLoadingView = this.aiMsgSugLoadingView;
        if (aIMsgSugLoadingView != null) {
            LottieAnimationView lottieAnimationView = null;
            QmiHandler.removeCallbacksAndMessages2((Handler) aIMsgSugLoadingView.b.getValue(), null);
            LottieAnimationView lottieAnimationView2 = aIMsgSugLoadingView.a;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animView");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            lottieAnimationView.pauseAnimation();
            aIMsgSugLoadingView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        AIMsgSugLoadingView aIMsgSugLoadingView = this.aiMsgSugLoadingView;
        if (aIMsgSugLoadingView != null) {
            LottieAnimationView lottieAnimationView = null;
            QmiHandler.removeCallbacksAndMessages2((Handler) aIMsgSugLoadingView.b.getValue(), null);
            LottieAnimationView lottieAnimationView2 = aIMsgSugLoadingView.a;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("animView");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            lottieAnimationView.pauseAnimation();
            aIMsgSugLoadingView.setVisibility(8);
        }
    }

    private final void showAiSugLoadingView(AiMsgSugLoadingState aiMsgSugLoadingState) {
        final AIMsgSugLoadingView aIMsgSugLoadingView;
        AIRobotReplyScene aIRobotReplySceneLIZIZ;
        AIMsgSugLoadingView aIMsgSugLoadingView2;
        CellInteract cellInteract;
        Message messageLJJIL;
        if (this.aiMsgSugLoadingView == null) {
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (cellInteract = cellInteractLIZ.r) != null && (messageLJJIL = cellInteract.LJJIL()) != null) {
                aIRobotReplySceneLIZIZ = C1709040uSx.LIZIZ(messageLJJIL);
            } else {
                aIRobotReplySceneLIZIZ = null;
            }
            if (aIRobotReplySceneLIZIZ == AIRobotReplyScene.FORMAT_SINGLE) {
                IIMInternalFormatService iIMInternalFormatServiceLJ = C1754270vdu.LJ();
                ViewStub viewStub = this.mViewStub;
                if (viewStub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
                    viewStub = null;
                }
                ExViewStub formatAiSugLoadingView = iIMInternalFormatServiceLJ.getFormatAiSugLoadingView(viewStub, getMHolderContext().getContext());
                if (formatAiSugLoadingView instanceof AIMsgSugLoadingView) {
                    aIMsgSugLoadingView2 = (AIMsgSugLoadingView) formatAiSugLoadingView;
                } else {
                    aIMsgSugLoadingView2 = null;
                }
                this.aiMsgSugLoadingView = aIMsgSugLoadingView2;
            } else {
                ViewStub viewStub2 = this.mViewStub;
                if (viewStub2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
                    viewStub2 = null;
                }
                this.aiMsgSugLoadingView = new AIMsgSugLoadingView(viewStub2, getMHolderContext().getContext());
            }
        }
        AIMsgSugLoadingView aIMsgSugLoadingView3 = this.aiMsgSugLoadingView;
        if (aIMsgSugLoadingView3 != null) {
            aIMsgSugLoadingView3.setVisibility(0);
        }
        if (aiMsgSugLoadingState.getMsg() != null && (aIMsgSugLoadingView = this.aiMsgSugLoadingView) != null) {
            Message msg = aiMsgSugLoadingState.getMsg();
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (aIMsgSugLoadingView.getParentView() != null) {
                aIMsgSugLoadingView.setVisibility(0);
                LottieAnimationView lottieAnimationView = aIMsgSugLoadingView.a;
                if (lottieAnimationView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("animView");
                    lottieAnimationView = null;
                }
                lottieAnimationView.playAnimation();
                QmiHandler.removeCallbacksAndMessages2((Handler) aIMsgSugLoadingView.b.getValue(), null);
                ((Handler) aIMsgSugLoadingView.b.getValue()).postDelayed(new Runnable() { // from class: X.0MXd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AIMsgSugLoadingView aIMsgSugLoadingView4 = aIMsgSugLoadingView;
                        LottieAnimationView lottieAnimationView2 = null;
                        QmiHandler.removeCallbacksAndMessages2((Handler) aIMsgSugLoadingView4.b.getValue(), null);
                        aIMsgSugLoadingView4.setVisibility(8);
                        LottieAnimationView lottieAnimationView3 = aIMsgSugLoadingView4.a;
                        if (lottieAnimationView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("animView");
                        } else {
                            lottieAnimationView2 = lottieAnimationView3;
                        }
                        lottieAnimationView2.pauseAnimation();
                    }
                }, 5000L);
            }
        }
        ListLogicApi chatListApi = getChatListApi();
        if (chatListApi != null && !chatListApi.longClickWindowsIsShowing()) {
            if (IMFormatFpsOptExp.LIZIZ()) {
                TimonTransmit.android_view_View_post(getItemView(), new Runnable() { // from class: X.0uOI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ListLogicApi chatListApi2 = this.a.getChatListApi();
                        if (chatListApi2 != null) {
                            chatListApi2.scrollToBottom("AiMsgSugLoadingCellUI", true, null, -1);
                        }
                    }
                });
                return;
            }
            ListLogicApi chatListApi2 = getChatListApi();
            if (chatListApi2 == null) {
                return;
            }
            chatListApi2.startSmoothScrollToBottom("AiMsgSugLoadingCellUI");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.mViewStub = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1a78);
        ViewStub viewStub2 = this.mViewStub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewStub");
            return null;
        }
        return viewStub2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AiMsgSugLoadingState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(AiMsgSugLoadingState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getCanShow()) {
            showAiSugLoadingView(state);
        } else {
            hideAiSugLoadingView();
        }
    }
}
