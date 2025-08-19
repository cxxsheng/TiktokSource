package com.ss.android.ugc.aweme.fund.redpacket.card;

import X.C0XNL;
import X.C1703870uKc;
import X.C1733990v7C;
import X.C1734030v7G;
import X.C1734130v7Q;
import X.C1AYK;
import X.C1AYN;
import X.C575070MaE;
import X.InterfaceC1702290uI4;
import X.InterfaceC1709500uTh;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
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
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.fund.redpacket.card.ShareRedPacketViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.model.PromotionStatus;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketChatViewModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.system.SystemNoticeMobHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS62S1300000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class ShareRedPacketViewHolder extends BasicViewHolder<C1703870uKc> {
    public RoundCornerFrameLayout M4;
    public DuxTextView N4;
    public DuxTextView O4;
    public RemoteImageView P4;
    public DuxTextView Q4;
    public View R4;
    public String S4;
    public final InterfaceC1702290uI4 T4;
    public final C1734030v7G U4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber("updatePromotionRPMessage", this.U4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
        EventCenter.unregisterJsEventSubscriber("updatePromotionRPMessage", this.U4);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        String groupType;
        GroupSessionInfo groupSessionInfo;
        super.onAttachedToWindow();
        if (!SystemNoticeMobHelper.LIZIZ(Z2())) {
            BaseContent baseContent = this.C1;
            if ((baseContent instanceof BaseRedPacketContent) && baseContent != null) {
                SessionInfo sessionInfo = this.n4;
                if (!(sessionInfo instanceof GroupSessionInfo) || (groupSessionInfo = (GroupSessionInfo) sessionInfo) == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                    groupType = "";
                }
                C1AYN.LJIILL(Z2(), baseContent, false, groupType);
            }
        }
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        View itemView;
        super.s3();
        final View view = this.y;
        if (view == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        } else {
            itemView = view;
        }
        this.N4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.O4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uqu);
        this.M4 = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rmr);
        this.Q4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wkq);
        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.R4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fam);
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.fund.redpacket.card.ShareRedPacketViewHolder$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ShareRedPacketViewHolder$initView$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ShareRedPacketViewHolder$initView$1 shareRedPacketViewHolder$initView$1, View view2) {
                    boolean z;
                    FragmentActivity fragmentActivity;
                    BaseRedPacketContent baseRedPacketContent;
                    GroupSessionInfo groupSessionInfo;
                    String groupType;
                    BaseRedPacketContent baseRedPacketContent2;
                    Integer numValueOf;
                    BaseRedPacketContent baseRedPacketContent3;
                    Integer numValueOf2;
                    View itemView2 = view;
                    if (itemView2 == null) {
                        itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    }
                    String simpleName = null;
                    if (!NoDoubleClickUtils.isDoubleClick(itemView2)) {
                        InterfaceC1702290uI4 interfaceC1702290uI4 = this.T4;
                        if (interfaceC1702290uI4 != null && !interfaceC1702290uI4.LIZJ()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            IMLog.e("ShareRedPacketViewHolder", "open redPacket double click or view invalid: false");
                            ShareRedPacketViewHolder shareRedPacketViewHolder = this;
                            BaseContent baseContent = shareRedPacketViewHolder.C1;
                            if (baseContent instanceof BaseRedPacketContent) {
                                baseRedPacketContent3 = (BaseRedPacketContent) baseContent;
                            } else {
                                baseRedPacketContent3 = null;
                            }
                            Message messageZ2 = shareRedPacketViewHolder.Z2();
                            if (baseRedPacketContent3 != null) {
                                numValueOf2 = Integer.valueOf(baseRedPacketContent3.getRedPacketType());
                            } else {
                                numValueOf2 = null;
                            }
                            C1AYN.LJIIL(messageZ2, numValueOf2, "open redPacket double click or view invalid");
                        } else {
                            Context context = itemView2.getContext();
                            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                                RedPacketChatViewModel redPacketChatViewModelLIZ = C1733990v7C.LIZ(fragmentActivity);
                                if (redPacketChatViewModelLIZ != null && redPacketChatViewModelLIZ.isLoading()) {
                                    IMLog.e("ShareRedPacketViewHolder", "open redPacket loading now");
                                    ShareRedPacketViewHolder shareRedPacketViewHolder2 = this;
                                    BaseContent baseContent2 = shareRedPacketViewHolder2.C1;
                                    if (baseContent2 instanceof BaseRedPacketContent) {
                                        baseRedPacketContent2 = (BaseRedPacketContent) baseContent2;
                                    } else {
                                        baseRedPacketContent2 = null;
                                    }
                                    Message messageZ22 = shareRedPacketViewHolder2.Z2();
                                    if (baseRedPacketContent2 != null) {
                                        numValueOf = Integer.valueOf(baseRedPacketContent2.getRedPacketType());
                                    } else {
                                        numValueOf = null;
                                    }
                                    C1AYN.LJIIL(messageZ22, numValueOf, "open redPacket loading now");
                                } else {
                                    Message messageZ23 = this.Z2();
                                    ShareRedPacketViewHolder shareRedPacketViewHolder3 = this;
                                    BaseContent baseContent3 = shareRedPacketViewHolder3.C1;
                                    if ((baseContent3 instanceof BaseRedPacketContent) && (baseRedPacketContent = (BaseRedPacketContent) baseContent3) != null) {
                                        SessionInfo sessionInfo = shareRedPacketViewHolder3.n4;
                                        if (sessionInfo instanceof GroupSessionInfo) {
                                            groupSessionInfo = (GroupSessionInfo) sessionInfo;
                                        } else {
                                            groupSessionInfo = null;
                                        }
                                        String str = "";
                                        if (groupSessionInfo == null || (groupType = groupSessionInfo.getGroupType()) == null) {
                                            groupType = "";
                                        }
                                        String orderNo = baseRedPacketContent.getOrderNo();
                                        if (TextUtils.isEmpty(orderNo)) {
                                            IMLog.e("ShareRedPacketViewHolder", "open redPacket orderNumber invalid");
                                            C1AYN.LJIILL(messageZ23, baseRedPacketContent, true, groupType);
                                            C1AYN.LJIIL(messageZ23, Integer.valueOf(baseRedPacketContent.getRedPacketType()), "orderNumber invalid");
                                        } else {
                                            if (orderNo != null) {
                                                str = orderNo;
                                            }
                                            C1AYK.LJ(fragmentActivity, messageZ23, str, new ALambdaS62S1300000_34(shareRedPacketViewHolder3, messageZ23, baseRedPacketContent, groupType, 0), new ALambdaS62S1300000_34(shareRedPacketViewHolder3, messageZ23, baseRedPacketContent, groupType, 1));
                                        }
                                    }
                                }
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(shareRedPacketViewHolder$initView$1.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.ShareRedPacketViewHolder$initView$1", "com_ss_android_ugc_aweme_fund_redpacket_card_ShareRedPacketViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0v7G] */
    public ShareRedPacketViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.T4 = (InterfaceC1702290uI4) InjectionViewModelKt.LIZJ(this, "message_handle_compatible");
        this.U4 = new JsEventSubscriber() { // from class: X.0v7G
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
                    if (TextUtils.equals(strOptString, String.valueOf(this.a.Z2().getMsgId()))) {
                        Map<String, String> localExt = this.a.Z2().getLocalExt();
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
                        Message messageZ2 = this.a.Z2();
                        final ShareRedPacketViewHolder shareRedPacketViewHolder = this.a;
                        IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.0v7K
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
                                BaseRedPacketContent baseRedPacketContent;
                                ShareRedPacketViewHolder shareRedPacketViewHolder2 = shareRedPacketViewHolder;
                                BaseContent baseContent = shareRedPacketViewHolder2.C1;
                                if ((baseContent instanceof BaseRedPacketContent) && (baseRedPacketContent = (BaseRedPacketContent) baseContent) != null) {
                                    shareRedPacketViewHolder2.o4(shareRedPacketViewHolder2.Z2(), baseRedPacketContent);
                                }
                            }
                        };
                        UpdateMessageParam.LJIIIIZZ.getClass();
                        UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                        builder.LIZLLL = true;
                        messageOperatorImplLIZ.LJIILIIL(messageZ2, iRequestListener, builder.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.ShareRedPacketViewHolder$updateMsgSubscriber$1", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("JsonSyntaxException: ");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    sb2.append(Unit.INSTANCE);
                    C0MRZ.LIZIZ("ShareRedPacketViewHolder", StringBuilderCache.release(sb2));
                    C559630LqQ.LJI(e, false, false, 14);
                }
            }
        };
    }

    @Subscribe
    public final void onRedPacketMsgUpdate(C1734130v7Q event) throws Resources.NotFoundException {
        BaseRedPacketContent baseRedPacketContent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, Z2().getUuid())) {
            BaseContent baseContent = this.C1;
            if ((baseContent instanceof BaseRedPacketContent) && (baseRedPacketContent = (BaseRedPacketContent) baseContent) != null) {
                o4(Z2(), baseRedPacketContent);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIS
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o4(com.bytedance.im.core.model.Message r16, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.card.ShareRedPacketViewHolder.o4(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        this.S4 = null;
        BaseRedPacketContent baseRedPacketContent = (BaseRedPacketContent) item.LIZIZ;
        if (baseRedPacketContent != null) {
            o4(item.LIZ, baseRedPacketContent);
        }
    }
}
