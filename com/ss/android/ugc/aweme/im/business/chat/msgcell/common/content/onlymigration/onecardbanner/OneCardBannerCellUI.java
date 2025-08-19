package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.onecardbanner;

import X.C05I4;
import X.C0MYS;
import X.C1730700v1t;
import X.C1730720v1v;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.onecard.card.BdpCard;
import com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback;
import com.bytedance.bdp.app.onecard.card.OneCard;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.model.ImOneCardViewContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.OneCardRoundedFrameLayout;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class OneCardBannerCellUI extends AbsCellUI<OneCardBannerState> implements Observer<ChatRoomState> {
    public static final C1730720v1v Companion = new Object() { // from class: X.0v1v
    };
    public ImOneCardViewContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public FrameLayout oneCardView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(OneCardBannerCellLogic.class);
        }
        return null;
    }

    public final FrameLayout getOneCardContainer() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), getContainerId());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        onChatRoomStateChange(t2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    private final void onChatRoomStateChange(ChatRoomState chatRoomState) {
        OneCardRoundedFrameLayout oneCardRoundedFrameLayout;
        boolean z;
        FrameLayout oneCardContainer = getOneCardContainer();
        if ((oneCardContainer instanceof OneCardRoundedFrameLayout) && (oneCardRoundedFrameLayout = (OneCardRoundedFrameLayout) oneCardContainer) != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            oneCardRoundedFrameLayout.setIntercept(z);
        }
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(message.isSelf());
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19fb, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((OneCardBannerState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(OneCardBannerState state, int i, List<? extends Object> payloads) {
        int iIntValue;
        ViewGroup viewGroup;
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
        final Message currentMessage = getCurrentMessage();
        ImOneCardViewContent imOneCardViewContent = this.content;
        if (imOneCardViewContent != null) {
            final FrameLayout oneCardContainer = getOneCardContainer();
            final String schema = imOneCardViewContent.getSchema();
            if (schema == null) {
                schema = "";
            }
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String width = imOneCardViewContent.getWidth();
            int iIntValue2 = 0;
            if (width != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(width)) != null) {
                iIntValue = intOrNull2.intValue();
            } else {
                iIntValue = 0;
            }
            int iLJ = ZoomUtils.LJ(context, iIntValue);
            Context context2 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String height = imOneCardViewContent.getHeight();
            if (height != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(height)) != null) {
                iIntValue2 = intOrNull.intValue();
            }
            IMViewExtKt.LIZIZ(oneCardContainer, ZoomUtils.LJ(context2, iIntValue2));
            IMViewExtKt.LJIIIZ(oneCardContainer, iLJ);
            View viewLIZIZ = C1730700v1t.LIZIZ(currentMessage, schema);
            if (viewLIZIZ != null) {
                ViewParent parent = viewLIZIZ.getParent();
                if ((parent instanceof FrameLayout) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZIZ);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(oneCardContainer);
                oneCardContainer.addView(viewLIZIZ);
                return;
            }
            OneCard oneCard = OneCard.INSTANCE;
            Context context3 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            BdpCard bdpCardCreateCard = oneCard.createCard(context3);
            bdpCardCreateCard.setCallHostMethodHandler(C1730700v1t.LIZ(currentMessage, getMSessionInfo(), schema));
            bdpCardCreateCard.load(schema, new BdpCardLoadCallback() { // from class: X.0v20
                @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
                public final void onStageInfo(String stage, Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    IMLog.i("OneCardBannerViewHolder", "bdpOneCard.onStageInfo()");
                }

                @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
                public final void onSuccess(BdpCard bdpCard, String str) {
                    Intrinsics.checkNotNullParameter(bdpCard, "bdpCard");
                    IMLog.i("OneCardBannerViewHolder", "bdpOneCard.onSuccess()");
                    this.LIZ.oneCardView = bdpCard;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(oneCardContainer);
                    oneCardContainer.addView(this.LIZ.oneCardView);
                    String str2 = schema;
                    Message message = currentMessage;
                    FrameLayout frameLayout = this.LIZ.oneCardView;
                    Intrinsics.checkNotNull(frameLayout, "null cannot be cast to non-null type android.view.View");
                    C1730700v1t.LIZJ(frameLayout, str2, message);
                }

                @Override // com.bytedance.bdp.app.onecard.card.BdpCardLoadCallback
                public final void onFail(int i2, String str, Exception exc) {
                    String message;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bdpOneCard.load() fail: code: ");
                    sb.append(i2);
                    sb.append(", msg: ");
                    sb.append(str);
                    sb.append(", e: ");
                    if (exc != null) {
                        message = exc.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    IMLog.e("OneCardBannerViewHolder", StringBuilderCache.release(sb));
                }
            });
        }
    }
}
