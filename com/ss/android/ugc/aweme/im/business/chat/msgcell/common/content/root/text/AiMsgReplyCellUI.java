package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import X.C1702470uIM;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AiMsgReplyCellUI extends AbsCellUI<AiMsgReplyState> {
    public C1702470uIM bottomBackReply;
    public ViewStub viewStub;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.b94;
    }

    private final void unbindBottomReply() {
        C1702470uIM c1702470uIM = this.bottomBackReply;
        if (c1702470uIM != null) {
            c1702470uIM.b = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unbindBottomReply();
    }

    private final void hideReplyBtn() {
        C1702470uIM c1702470uIM = this.bottomBackReply;
        if (c1702470uIM != null) {
            c1702470uIM.setVisibility(8);
        }
    }

    private final void showReplyBtn(AiMsgReplyState aiMsgReplyState) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        C1702470uIM c1702470uIM;
        if (this.bottomBackReply == null) {
            ViewStub viewStub = this.viewStub;
            if (viewStub == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewStub");
                viewStub = null;
            }
            this.bottomBackReply = new C1702470uIM(viewStub);
        }
        if (aiMsgReplyState.getMsg() != null && (c1702470uIM = this.bottomBackReply) != null) {
            Message currentMessage = aiMsgReplyState.getMsg();
            Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
            c1702470uIM.b = currentMessage;
        }
        C1702470uIM c1702470uIM2 = this.bottomBackReply;
        if (c1702470uIM2 != null) {
            c1702470uIM2.setVisibility(0);
        }
        C1702470uIM c1702470uIM3 = this.bottomBackReply;
        if (c1702470uIM3 != null) {
            boolean zIsWallpaperFinalSet = aiMsgReplyState.isWallpaperFinalSet();
            View parentView = c1702470uIM3.getParentView();
            if (parentView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.lay)) != null) {
                if (zIsWallpaperFinalSet) {
                    i = R.drawable.im_bg_back_quick_reply_icon_wallpaper;
                } else {
                    i = R.drawable.im_bg_back_quick_reply_icon;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.viewStub = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1ba2);
        ViewStub viewStub2 = this.viewStub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStub");
            return null;
        }
        return viewStub2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AiMsgReplyState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(AiMsgReplyState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getCanShow()) {
            showReplyBtn(state);
        } else {
            hideReplyBtn();
        }
    }
}
