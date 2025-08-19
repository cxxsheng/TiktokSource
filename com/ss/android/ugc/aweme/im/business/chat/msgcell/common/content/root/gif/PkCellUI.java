package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C05EB;
import X.C05I4;
import X.C1706800uPL;
import X.C1711330uWe;
import X.C1719280ujT;
import X.C1723450uqC;
import X.C1724620us5;
import X.C1848800y6N;
import X.C2348771Gq8;
import X.InterfaceC2348781Gq9;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PkCellUI extends AbsCellUI<PkState> {
    public EmojiContent content;
    public String convId;
    public C05EB pkBtnViewStub;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.te5;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public ViewGroup.LayoutParams getLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UExKt.dp(40), (int) UExKt.dp(40));
        layoutParams.setMarginStart((int) UExKt.dp(7));
        layoutParams.gravity = 16;
        return layoutParams;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        BaseImComponent baseImComponentLJIILJJIL;
        StateHelper stateHelper = StateHelper.LIZ;
        Context context = getMHolderContext().getContext();
        stateHelper.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        C1719280ujT c1719280ujTLIZ = C1711330uWe.LIZ(context);
        C05EB c05eb = null;
        if (c1719280ujTLIZ != null) {
            baseImComponentLJIILJJIL = c1719280ujTLIZ.LJIILJJIL(C1706800uPL.class);
        } else {
            baseImComponentLJIILJJIL = null;
        }
        C1706800uPL c1706800uPL = (C1706800uPL) baseImComponentLJIILJJIL;
        if (c1706800uPL != null) {
            C05EB c05eb2 = this.pkBtnViewStub;
            if (c05eb2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pkBtnViewStub");
            } else {
                c05eb = c05eb2;
            }
            c1706800uPL.LJIJI(c05eb);
        }
    }

    public final void onPKClick() {
        String str;
        String str2;
        EmojiContent emojiContent = this.content;
        if (!(emojiContent instanceof EmojiContent)) {
            emojiContent = null;
        }
        final EmojiContent emojiContentCopy = EmojiContent.copy(false, emojiContent);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.convId);
        if (conversationLJII == null) {
            return;
        }
        if (ConversationExtKt.LJZI(conversationLJII)) {
            str = "creator_fans";
        } else if (ConversationExtKt.LLIIJI(conversationLJII)) {
            str = "fans";
        } else {
            str = "";
        }
        if (conversationLJII.isGroupChat()) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        String str3 = C1848800y6N.LIZ;
        C1848800y6N.LJJZZIII(str, str2);
        final C1724620us5 c1724620us5 = new C1724620us5();
        c1724620us5.LJJII = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("has_enter_chat_time", "true"));
        new C2348771Gq8(getMMyView().getContext(), new InterfaceC2348781Gq9() { // from class: X.0uPG
            @Override // X.InterfaceC2348781Gq9
            public final void sendMsg() {
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LIZ.LIZIZ = this.LIZ.convId;
                c1743650vMmLIZIZ.LJI(c1724620us5);
                c1743650vMmLIZIZ.LJIIJ(emojiContentCopy);
                c1743650vMmLIZIZ.LJII();
            }
        }).sendMsg();
    }

    private final void bindPK(PkState pkState) {
        Boolean boolIsSender;
        String chatType;
        BaseImComponent baseImComponentLJIILJJIL;
        Message message = pkState.getMessage();
        if (message != null && (boolIsSender = pkState.isSender()) != null) {
            boolean zBooleanValue = boolIsSender.booleanValue();
            C05EB c05eb = null;
            if (Intrinsics.areEqual(pkState.getSupportRandomEmojiPK(), Boolean.TRUE)) {
                String groupType = pkState.getGroupType();
                if (groupType == null || (chatType = pkState.getChatType()) == null) {
                    return;
                }
                StateHelper stateHelper = StateHelper.LIZ;
                Context context = getMHolderContext().getContext();
                stateHelper.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                C1719280ujT c1719280ujTLIZ = C1711330uWe.LIZ(context);
                if (c1719280ujTLIZ != null) {
                    baseImComponentLJIILJJIL = c1719280ujTLIZ.LJIILJJIL(C1706800uPL.class);
                } else {
                    baseImComponentLJIILJJIL = null;
                }
                C1706800uPL c1706800uPL = (C1706800uPL) baseImComponentLJIILJJIL;
                if (c1706800uPL != null) {
                    long orderIndex = message.getOrderIndex();
                    C05EB c05eb2 = this.pkBtnViewStub;
                    if (c05eb2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pkBtnViewStub");
                    } else {
                        c05eb = c05eb2;
                    }
                    c1706800uPL.LJIJ(zBooleanValue, orderIndex, c05eb, groupType, chatType);
                    return;
                }
                C05EB c05eb3 = this.pkBtnViewStub;
                if (c05eb3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pkBtnViewStub");
                    c05eb3 = null;
                }
                if (c05eb3.hasInflate()) {
                    C05EB c05eb4 = this.pkBtnViewStub;
                    if (c05eb4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pkBtnViewStub");
                        c05eb4 = null;
                    }
                    View realView = c05eb4.getRealView();
                    if (realView != null) {
                        realView.setVisibility(8);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GONE:");
                    C05EB c05eb5 = this.pkBtnViewStub;
                    if (c05eb5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pkBtnViewStub");
                    } else {
                        c05eb = c05eb5;
                    }
                    sb.append(c05eb);
                    sb.append(",1");
                    StringBuilderCache.release(sb);
                    return;
                }
                return;
            }
            C05EB c05eb6 = this.pkBtnViewStub;
            if (c05eb6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pkBtnViewStub");
            } else {
                c05eb = c05eb6;
            }
            c05eb.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1cf6);
        C05EB c05eb = new C05EB(viewStub);
        c05eb.a = new PkCellUI$onCreateView$1$1(this);
        this.pkBtnViewStub = c05eb;
        return viewStub;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((PkState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(PkState state, int i, List<? extends Object> payloads) {
        String conversationId;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        C05EB c05eb = null;
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        this.convId = conversationId;
        this.content = state.getEmojiContent();
        C05EB c05eb2 = this.pkBtnViewStub;
        if (c05eb2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pkBtnViewStub");
        } else {
            c05eb = c05eb2;
        }
        state.getMessage();
        c05eb.getClass();
        bindPK(state);
    }
}
