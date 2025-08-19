package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.deliversetofcards;

import X.C05I4;
import X.C0G0H;
import X.C0MFG;
import X.C0MFH;
import X.C0MUO;
import X.C0MXR;
import X.C1723450uqC;
import X.C1724700usD;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433414qf;
import X.C555440Ljf;
import X.C574100MWv;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CircleOptions;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.hlg.CollectCardStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollectCardContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class DeliverSetofCardsCellUI extends AbsCellUI<DeliverSetofCardsState> {
    public RemoteImageView background;
    public CollectCardContent content;
    public Message currentMessage;
    public int currentStatus;
    public boolean isSelfMessage;
    public C0MUO itemData;
    public View mask;
    public DuxTextView subTitle;
    public DuxTextView title;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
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
            return cellInteractLIZ.LJJJJIZL(DeliverSetofCardsCellLogic.class);
        }
        return null;
    }

    public final C0MUO getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.hlg.DeliverSetofCardsData");
        return (C0MUO) c0mxr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getClickSchema() {
        CollectCardContent collectCardContent;
        Message message;
        String localExtValue;
        C0MUO c0muo = this.itemData;
        if (c0muo == null || (message = c0muo.LIZ) == null || (localExtValue = message.getLocalExtValue("replace_schema")) == null) {
            C0MUO c0muo2 = this.itemData;
            if (c0muo2 != null && (collectCardContent = (CollectCardContent) c0muo2.LIZIZ) != null) {
                return collectCardContent.getSchema();
            }
            return null;
        }
        return localExtValue;
    }

    private final void logCardShowEvent() {
        String conversationId;
        String str;
        String str2;
        Message message;
        Message message2;
        Message message3;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C0MUO c0muo = this.itemData;
        String conversationId2 = null;
        if (c0muo != null && (message3 = c0muo.LIZ) != null) {
            conversationId = message3.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("params_for_activity", "ug_activity");
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("card_type", "sf_donate_luckycard_set");
        C0MUO c0muo2 = this.itemData;
        if (c0muo2 != null && (message2 = c0muo2.LIZ) != null) {
            conversationId2 = message2.getConversationId();
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId2);
        c1849320y7D.LJIL(this.currentStatus, "card_status");
        c1849320y7D.LJJIFFI("schema", getClickSchema());
        C0MUO c0muo3 = this.itemData;
        if (c0muo3 != null && (message = c0muo3.LIZ) != null && message.isSelf()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_self", str2);
        C1866710yZG.LJFF("chat_luckycard_show", c1849320y7D.builder());
    }

    public final void logCardClickEvent() {
        String conversationId;
        String str;
        String str2;
        Message message;
        Message message2;
        Message message3;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C0MUO c0muo = this.itemData;
        String conversationId2 = null;
        if (c0muo != null && (message3 = c0muo.LIZ) != null) {
            conversationId = message3.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("params_for_activity", "ug_activity");
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("card_type", "sf_donate_luckycard_set");
        C0MUO c0muo2 = this.itemData;
        if (c0muo2 != null && (message2 = c0muo2.LIZ) != null) {
            conversationId2 = message2.getConversationId();
        }
        c1849320y7D.LJJIFFI("conversation_id", conversationId2);
        c1849320y7D.LJIL(this.currentStatus, "card_status");
        c1849320y7D.LJJIFFI("schema", getClickSchema());
        C0MUO c0muo3 = this.itemData;
        if (c0muo3 != null && (message = c0muo3.LIZ) != null && message.isSelf()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_self", str2);
        C1866710yZG.LJFF("chat_luckycard_click", c1849320y7D.builder());
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onMessageUpdateEvent(C574100MWv event) {
        String string;
        Message message;
        Message message2;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        C0MUO c0muo = this.itemData;
        CollectCardContent collectCardContent = null;
        if (c0muo != null && (message2 = c0muo.LIZ) != null) {
            string = Long.valueOf(message2.getMsgId()).toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(str, string) && event.LIZIZ == 14202) {
            C0MUO c0muo2 = this.itemData;
            if (c0muo2 != null) {
                message = c0muo2.LIZ;
            } else {
                message = null;
            }
            if (event.LIZJ > this.currentStatus) {
                if (message != null) {
                    Map<String, String> localExt = message.getLocalExt();
                    if (localExt != null) {
                        localExt.put("status", String.valueOf(event.LIZJ));
                    }
                    Map<String, String> localExt2 = message.getLocalExt();
                    if (localExt2 != null) {
                        localExt2.put("replace_schema", event.LIZLLL);
                    }
                }
                IMInternalProxy.get().getMessageService().LJIIJ(message);
                C0MUO c0muo3 = this.itemData;
                if (c0muo3 != null) {
                    collectCardContent = (CollectCardContent) c0muo3.LIZIZ;
                }
                bindUI(message, collectCardContent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        this.title = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.title);
        this.subTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.uvg);
        this.background = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.ao2);
        this.mask = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.mask_view);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1729, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void bindUI(Message message, CollectCardContent collectCardContent) {
        int iLIZ;
        String subtitle;
        String localExtValue;
        if (collectCardContent != null) {
            if (message != null && (localExtValue = message.getLocalExtValue("status")) != null) {
                iLIZ = C0G0H.LIZ(localExtValue);
            } else {
                iLIZ = 0;
            }
            this.currentStatus = iLIZ;
            if (iLIZ == CollectCardStatus.VALID.getValue()) {
                View view = this.mask;
                if (view != null) {
                    view.setVisibility(8);
                }
                subtitle = collectCardContent.getSubtitle();
            } else if (iLIZ == CollectCardStatus.DONE.getValue()) {
                View view2 = this.mask;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                if (message != null && message.isSelf()) {
                    subtitle = "已被领完";
                } else {
                    subtitle = "已领取";
                }
            } else if (iLIZ == CollectCardStatus.MISSED.getValue()) {
                View view3 = this.mask;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                subtitle = "已被领完";
            } else if (iLIZ == CollectCardStatus.INVALID.getValue()) {
                View view4 = this.mask;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                subtitle = "活动已过期";
            } else {
                subtitle = "";
            }
            DuxTextView duxTextView = this.title;
            if (duxTextView != null) {
                duxTextView.setText(collectCardContent.getTitle());
            }
            DuxTextView duxTextView2 = this.subTitle;
            if (duxTextView2 != null) {
                duxTextView2.setText(subtitle);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.background);
            c555440Ljf.LIZ("cause_DeliverCardViewHolder");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(UnitExtKt.getDp2px(12.0f));
            c555440Ljf.LIZ.LJJ = builderNewBuilder.build();
            String backgroundUrl = collectCardContent.getBackgroundUrl();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = backgroundUrl;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((DeliverSetofCardsState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(DeliverSetofCardsState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MUO c0muo;
        Message message;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        CollectCardContent collectCardContent = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MUO) {
            c0muo = (C0MUO) c0mxr;
        } else {
            c0muo = null;
        }
        this.itemData = c0muo;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        C0MUO c0muo2 = this.itemData;
        if (c0muo2 != null) {
            message = c0muo2.LIZ;
            collectCardContent = (CollectCardContent) c0muo2.LIZIZ;
        } else {
            message = null;
        }
        bindUI(message, collectCardContent);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 27);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        C1724700usD.LJIILIIL(getCurrentMessage());
        logCardShowEvent();
    }
}
