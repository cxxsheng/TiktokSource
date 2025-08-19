package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.formatcard;

import X.C05I4;
import X.C0MFH;
import X.C1707520uQV;
import X.C1707560uQZ;
import X.C1709400uTX;
import X.C1711350uWg;
import X.C1866710yZG;
import X.C571770MNw;
import X.C964690b6O;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatClickMsgLoggerLogic;
import com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.formataitextstream.FormatTextStreamCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.formatcard.FormatCardCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class FormatCardCellUI extends FormatTextStreamCellUI {
    public static final C1707520uQV Companion = new Object() { // from class: X.0uQV
    };
    public IMMsgTextView contentTextView;
    public AvatarImageView creatorAvatarView;
    public TextView creatorNameTv;
    public C1707560uQZ formatCardInfo;
    public boolean isLogged;
    public final Lazy playServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 838));
    public final Lazy clickMsgServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 837));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public int textContainerResId() {
        return R.layout.__res_0x7f0d1220;
    }

    private final FormatPlayServiceLogic getPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.playServiceLogic$delegate.getValue();
    }

    public final FormatClickMsgLoggerLogic getClickMsgServiceLogic() {
        return (FormatClickMsgLoggerLogic) this.clickMsgServiceLogic$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.c5t, false, false, 6);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.formataitextstream.FormatTextStreamCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream.AITextStreamCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.creatorNameTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.ob2);
        this.creatorAvatarView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.a7__res_0x7f0a0bf4);
        this.contentTextView = (IMMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.content_layout);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream.AITextStreamCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void setTextData(TextOnlyState state) {
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView;
        Intrinsics.checkNotNullParameter(state, "state");
        super.setTextData(state);
        IMMsgTextView iMMsgTextView = this.contentTextView;
        if (iMMsgTextView != null && (richTextSpanInterceptNoTextView = iMMsgTextView.getRichTextSpanInterceptNoTextView()) != null) {
            richTextSpanInterceptNoTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.TextSecondary));
        }
    }

    private final void mobFormatEntranceShow(FormatPlayServiceLogic formatPlayServiceLogic, Message message) {
        String value;
        String value2;
        String conversationId;
        Long value3;
        Long value4;
        String strLJIIIZ;
        C1711350uWg c1711350uWg;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        C1711350uWg c1711350uWg2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1;
        C1711350uWg c1711350uWg3;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        String value5;
        C1711350uWg c1711350uWg4;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        C1711350uWg c1711350uWg5;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        if (formatPlayServiceLogic == null || (c1711350uWg5 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoFl1 = c1711350uWg5.fl1()) == null || (value = interfaceC1702306eoFl1.getValue()) == null) {
            value = "";
        }
        linkedHashMap.put("enter_from", value);
        if (formatPlayServiceLogic == null || (c1711350uWg4 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoGl1 = c1711350uWg4.gl1()) == null || (value2 = interfaceC1702306eoGl1.getValue()) == null) {
            value2 = "";
        }
        linkedHashMap.put("enter_method", value2);
        if (message == null || (conversationId = message.getConversationId()) == null) {
            conversationId = "";
        }
        linkedHashMap.put("conversation_id", conversationId);
        if (formatPlayServiceLogic != null && (c1711350uWg3 = formatPlayServiceLogic.e) != null && (interfaceC1702306eoAl1 = c1711350uWg3.al1()) != null && (value5 = interfaceC1702306eoAl1.getValue()) != null) {
            str = value5;
        }
        linkedHashMap.put("format_digital_human_id", str);
        Long lValueOf = null;
        if (formatPlayServiceLogic != null && (c1711350uWg2 = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtIl1 = c1711350uWg2.il1()) != null) {
            value3 = interfaceC1162204ZtIl1.getValue();
        } else {
            value3 = null;
        }
        linkedHashMap.put("format_id", String.valueOf(value3));
        if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1702306eoJl1 = c1711350uWg.jl1()) != null) {
            value4 = interfaceC1702306eoJl1.getValue();
        } else {
            value4 = null;
        }
        linkedHashMap.put("format_owner_id", String.valueOf(value4));
        if (message != null) {
            strLJIIIZ = C1709400uTX.LJIIIZ(message);
        } else {
            strLJIIIZ = null;
        }
        linkedHashMap.put("format_card_req_id", String.valueOf(strLJIIIZ));
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        }
        linkedHashMap.put("format_card_message_id", String.valueOf(lValueOf));
        C1866710yZG.LJFF("format_entrance_show", linkedHashMap);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextOnlyState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.Object, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyCellUI
    public void onBindState(TextOnlyState state, int i, List<? extends Object> payloads) {
        String aiExt;
        C964690b6O c964690b6OLIZ;
        List<String> listLIZ;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState(state, i, payloads);
        TextContent content = state.getContent();
        String str2 = "";
        if (content == null || (aiExt = content.getAiExt()) == null) {
            aiExt = "";
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        try {
            this.formatCardInfo = (C1707560uQZ) GsonUtil.fromJson(JSONObjectProtectorUtils.getString(new JSONObject(aiExt), "ai_creator_uid_info"), C1707560uQZ.class);
            ?? string = JSONObjectProtectorUtils.getString(new JSONObject(aiExt), "user_query_text");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            objectRef.element = string;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.ce.con4.onlymigration.formatcard.FormatCardCellUI", "obista1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1707560uQZ c1707560uQZ = this.formatCardInfo;
        if (c1707560uQZ == null) {
            return;
        }
        TextView textView = this.creatorNameTv;
        if (textView != null) {
            String strLIZLLL = c1707560uQZ.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            textView.setText(strLIZLLL);
        }
        AvatarImageView avatarImageView = this.creatorAvatarView;
        C1707560uQZ c1707560uQZ2 = this.formatCardInfo;
        if (c1707560uQZ2 != null && (c964690b6OLIZ = c1707560uQZ2.LIZ()) != null && (listLIZ = c964690b6OLIZ.LIZ()) != null && (str = listLIZ.get(0)) != null) {
            str2 = str;
        }
        ImFrescoHelper.LIZIZ(avatarImageView, str2, "FormatAvatarUI");
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0uQY
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) throws JSONException {
                Message curMessage;
                long jLIZIZ;
                long jLIZJ;
                String strLJIIIZ;
                Long lValueOf;
                Integer numLJII;
                String text;
                TextContent content2;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                try {
                    Message curMessage2 = this.a.getCurMessage();
                    if ((curMessage2 == null || !C1708980uSr.LJIIJ(curMessage2)) && ((curMessage = this.a.getCurMessage()) == null || !CommonExtKt.LJJJJJL(curMessage))) {
                        return;
                    }
                    C1707560uQZ c1707560uQZ3 = this.a.formatCardInfo;
                    long msgId = 0;
                    if (c1707560uQZ3 != null) {
                        jLIZIZ = c1707560uQZ3.LIZIZ();
                    } else {
                        jLIZIZ = 0;
                    }
                    C1707560uQZ c1707560uQZ4 = this.a.formatCardInfo;
                    if (c1707560uQZ4 != null) {
                        jLIZJ = c1707560uQZ4.LIZJ();
                    } else {
                        jLIZJ = 0;
                    }
                    JSONObject jSONObject = new JSONObject();
                    FormatCardCellUI formatCardCellUI = this.a;
                    Message curMessage3 = formatCardCellUI.getCurMessage();
                    if (curMessage3 != null) {
                        strLJIIIZ = C1709400uTX.LJIIIZ(curMessage3);
                    } else {
                        strLJIIIZ = null;
                    }
                    jSONObject.put("format_card_req_id", strLJIIIZ);
                    Message curMessage4 = formatCardCellUI.getCurMessage();
                    if (curMessage4 != null) {
                        lValueOf = Long.valueOf(curMessage4.getMsgId());
                    } else {
                        lValueOf = null;
                    }
                    jSONObject.put("format_card_message_id", String.valueOf(lValueOf));
                    Bundle bundle = new Bundle();
                    bundle.putString("log_extra", URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "UTF-8"));
                    Bundle bundle2 = new Bundle();
                    JSONObject jSONObject2 = new JSONObject();
                    Ref.ObjectRef<String> objectRef2 = objectRef;
                    FormatCardCellUI formatCardCellUI2 = this.a;
                    jSONObject2.put("query", objectRef2.element);
                    Message curMessage5 = formatCardCellUI2.getCurMessage();
                    if (curMessage5 != null && (numLJII = C1708980uSr.LJII(curMessage5)) != null && numLJII.intValue() == 2) {
                        TextOnlyState mState = formatCardCellUI2.getMState();
                        if (mState == null || (content2 = mState.getContent()) == null || (text = content2.getText()) == null) {
                            text = "";
                        }
                        jSONObject2.put("response", text);
                    }
                    bundle2.putString("enter_from", "chat");
                    bundle2.putString("enter_method", "format_card");
                    FormatClickMsgLoggerLogic clickMsgServiceLogic = this.a.getClickMsgServiceLogic();
                    if (clickMsgServiceLogic != null) {
                        Message curMessage6 = this.a.getCurMessage();
                        if (curMessage6 != null) {
                            msgId = curMessage6.getMsgId();
                        }
                        if (!Intrinsics.areEqual(clickMsgServiceLogic.e.get(Long.valueOf(msgId)), Boolean.TRUE)) {
                            bundle.putString("sayhi_data", URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), "UTF-8"));
                        }
                    }
                    IIMInternalFormatService iIMInternalFormatServiceLJ = C1754270vdu.LJ();
                    Context context = this.a.getItemView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iIMInternalFormatServiceLJ.enterFormat(context, jLIZJ, jLIZIZ, bundle, bundle2);
                    FormatClickMsgLoggerLogic clickMsgServiceLogic2 = this.a.getClickMsgServiceLogic();
                    if (clickMsgServiceLogic2 != null) {
                        clickMsgServiceLogic2.onEvent(new C1707580uQb(this.a.getCurMessage(), "chat", null));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.onlymigration.formatcard.FormatCardCellUI$onBindState$2", "onContentViewClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (!this.isLogged) {
            mobFormatEntranceShow(getPlayServiceLogic(), getCurMessage());
            this.isLogged = true;
        }
    }
}
