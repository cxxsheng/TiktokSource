package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C05I4;
import X.C1707880uR5;
import X.C1854630yFm;
import Y.ACListenerS46S0200000_34;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StickerEmojiContent;
import com.ss.android.ugc.aweme.im.service.sub.emoji.XEmojiBiz;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class XEmojiGuideCellUI extends StubCellUI<XEmojiGuideState> {
    public String convId = "";
    public StickerEmojiContent stickerEmojiContent;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.lfd;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d198e;
    }

    public final String getXEmojiId() {
        StickerEmojiContent stickerEmojiContent = this.stickerEmojiContent;
        if (stickerEmojiContent == null) {
            return null;
        }
        return stickerEmojiContent.getXmojiId();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        if (getMMyView().getVisibility() == 0) {
            C1854630yFm.LJI(getXEmojiId());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        Context context = getMMyView().getContext();
        if (context instanceof FragmentActivity) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMMyView(), new ACListenerS46S0200000_34(this, context, 6));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((XEmojiGuideState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(XEmojiGuideState state, int i, List<? extends Object> payloads) {
        EmojiContent content;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        if (message != null && (content = state.getContent()) != null) {
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            this.convId = conversationId;
            if (content instanceof StickerEmojiContent) {
                this.stickerEmojiContent = (StickerEmojiContent) content;
            }
            if (!message.isSelf() && XEmojiBiz.LIZ(content)) {
                inflate();
                C1707880uR5.LJFF(getMMyView());
            } else {
                C1707880uR5.LIZLLL(getMMyView());
            }
        }
    }
}
