package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.shareredpacket;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MXR;
import X.C0MZ8;
import X.C1703870uKc;
import X.C1733970v7A;
import X.C1734010v7E;
import X.C1734130v7Q;
import X.C1AYN;
import X.C962810b3M;
import X.InterfaceC1702290uI4;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.fund.redpacket.model.PromotionStatus;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.shareredpacket.ShareRedPacketCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS610S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class ShareRedPacketCellUI extends AbsCellUI<ShareRedPacketState> {
    public static final C1733970v7A Companion = new Object() { // from class: X.0v7A
    };
    public RedPacketContent content;
    public View coverBg;
    public Message currentMessage;
    public RemoteImageView iconIv;
    public boolean isSelfMessage;
    public C1703870uKc itemData;
    public DuxTextView labelTv;
    public String lastRedPacketState;
    public RoundCornerFrameLayout msgRootLayout;
    public DuxTextView subTitleTv;
    public DuxTextView titleTv;
    public final Lazy messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 847));
    public final C1734010v7E updateMsgSubscriber = new JsEventSubscriber() { // from class: X.0v7E
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String jSONString;
            String strOptString;
            String str;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive updatePromotionRPMessage：");
            XReadableMap params = jsEvent.getParams();
            Integer numValueOf = null;
            if (params != null) {
                jSONString = FormatExtensionKtKt.toJSONString(params);
            } else {
                jSONString = null;
            }
            sb.append(jSONString);
            C0MRZ.LIZJ("ShareRedPacketViewHolder", StringBuilderCache.release(sb));
            try {
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    strOptString = XCollectionsKt.optString(params2, "message_id", "");
                } else {
                    strOptString = null;
                }
                XReadableMap params3 = jsEvent.getParams();
                if (params3 != null) {
                    XCollectionsKt.optString(params3, "conversation_id", "");
                }
                XReadableMap params4 = jsEvent.getParams();
                if (params4 != null) {
                    numValueOf = Integer.valueOf(XCollectionsKt.optInt(params4, "promotion_status", 0));
                }
                if (TextUtils.equals(strOptString, String.valueOf(this.a.getCurrentMessage().getMsgId()))) {
                    Map<String, String> localExt = this.a.getCurrentMessage().getLocalExt();
                    Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                    int value = PromotionStatus.PROMOTION_ALREADY.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value) {
                        str = "opened";
                    } else {
                        int value2 = PromotionStatus.PROMOTION_DUE.getValue();
                        if (numValueOf != null && numValueOf.intValue() == value2) {
                            str = "expired";
                        } else {
                            str = "unopened";
                        }
                    }
                    localExt.put("a:s_awe_red_packet_state", str);
                    MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                    Message currentMessage = this.a.getCurrentMessage();
                    final ShareRedPacketCellUI shareRedPacketCellUI = this.a;
                    IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.0v7D
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            String statusMsg;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("updateShareRPtMessage failed: ");
                            if (iMError != null) {
                                statusMsg = iMError.getStatusMsg();
                            } else {
                                statusMsg = null;
                            }
                            sb2.append(statusMsg);
                            C0MRZ.LIZIZ("ShareRedPacketViewHolder", StringBuilderCache.release(sb2));
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Message message) throws Resources.NotFoundException {
                            ShareRedPacketCellUI shareRedPacketCellUI2 = shareRedPacketCellUI;
                            RedPacketContent redPacketContent = shareRedPacketCellUI2.content;
                            if ((redPacketContent instanceof BaseRedPacketContent) && redPacketContent != null) {
                                shareRedPacketCellUI2.updateRedPacket(shareRedPacketCellUI2.getCurrentMessage(), redPacketContent);
                            }
                        }
                    };
                    UpdateMessageParam.LJIIIIZZ.getClass();
                    UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                    builder.LIZLLL = true;
                    messageOperatorImplLIZ.LJIILIIL(currentMessage, iRequestListener, builder.LIZ());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.onlymigration.shareredpacket.ShareRedPacketCellUI$updateMsgSubscriber$1", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("JsonSyntaxException: ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                sb2.append(Unit.INSTANCE);
                C0MRZ.LIZIZ("ShareRedPacketViewHolder", StringBuilderCache.release(sb2));
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    };
    public String uid = "";
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
    }

    public final void registerSubscriber() {
        EventCenter.registerJsEventSubscriber("updatePromotionRPMessage", this.updateMsgSubscriber);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        unRegisterSubscriber();
    }

    public final void unRegisterSubscriber() {
        EventCenter.unregisterJsEventSubscriber("updatePromotionRPMessage", this.updateMsgSubscriber);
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

    public final InterfaceC1702290uI4 getMessageHandle() {
        return (InterfaceC1702290uI4) this.messageHandle$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
        unRegisterSubscriber();
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShareRedPacketCellLogic.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String groupType;
        GroupSessionInfo groupSessionInfo;
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        if (!SystemNoticeMobHelper.LIZIZ(getCurrentMessage())) {
            RedPacketContent redPacketContent = this.content;
            if ((redPacketContent instanceof BaseRedPacketContent) && redPacketContent != null) {
                SessionInfo mSessionInfo = getMSessionInfo();
                if (!(mSessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) mSessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                    groupType = "";
                }
                C1AYN.LJIILL(getCurrentMessage(), redPacketContent, false, groupType);
            }
        }
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Subscribe
    public final void onRedPacketMsgUpdate(C1734130v7Q event) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, getCurrentMessage().getUuid())) {
            RedPacketContent redPacketContent = this.content;
            if ((redPacketContent instanceof BaseRedPacketContent) && redPacketContent != null) {
                updateRedPacket(getCurrentMessage(), redPacketContent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        View itemView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            itemView = getItemView();
        } else {
            itemView = contentView;
        }
        initViewRefs(itemView);
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS610S0200000_34 aLambdaS610S0200000_34 = new ALambdaS610S0200000_34(contentView, this, 28);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS610S0200000_34));
    }

    private final void initViewRefs(View view) {
        this.titleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.subTitleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uqu);
        this.msgRootLayout = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rmr);
        this.labelTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wkq);
        this.iconIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.coverBg = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fam);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C962810b3M.LIZIZ()) {
            i = R.layout.__res_0x7f0d19c3;
        } else {
            i = R.layout.__res_0x7f0d19c2;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateRedPacket(com.bytedance.im.core.model.Message r16, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.shareredpacket.ShareRedPacketCellUI.updateRedPacket(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((ShareRedPacketState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ShareRedPacketState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        C0MXR<?> c0mxr;
        C1703870uKc c1703870uKc;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C1703870uKc) {
            c1703870uKc = (C1703870uKc) c0mxr;
        } else {
            c1703870uKc = null;
        }
        this.itemData = c1703870uKc;
        Message msg$aweme_fund_impl_release = state.getMsg$aweme_fund_impl_release();
        Intrinsics.checkNotNull(msg$aweme_fund_impl_release);
        setCurrentMessage(msg$aweme_fund_impl_release);
        this.content = state.getContent$aweme_fund_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        this.uid = String.valueOf(getCurrentMessage().getSender());
        this.lastRedPacketState = null;
        RedPacketContent redPacketContent = this.content;
        if (redPacketContent != null) {
            updateRedPacket(getCurrentMessage(), redPacketContent);
        }
    }
}
