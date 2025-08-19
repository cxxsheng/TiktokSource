package com.ss.android.ugc.aweme.im.format.rips.profit.voicechat.card;

import X.C05I4;
import X.C1710880uVv;
import X.C1711350uWg;
import X.C2234501CQz;
import X.C838080WnT;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import Y.ACListenerS9S0300000_8;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatVoiceChatCellUI extends AbsCellUI<FormatVoiceChatState> {
    public RemoteImageView iconView;
    public View rootContainer;
    public DuxTextView subTitle;
    public DuxTextView titleView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.nxa);
        this.titleView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._4yn_res_0x7f0ac88a);
        this.subTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._4ym_res_0x7f0ac889);
    }

    public final void openVoiceChatPage(String str) {
        String value;
        String value2;
        long jLongValue;
        C1711350uWg c1711350uWg;
        InterfaceC1162704Zy<Map<String, String>> interfaceC1162704ZyDl1;
        Map<String, String> value3;
        String str2;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value4;
        Owner owner;
        C1711350uWg c1711350uWg2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1;
        C1711350uWg c1711350uWg3;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        C1711350uWg c1711350uWg4;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        C1711350uWg c1711350uWg5;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FormatPlayServiceLogic formatPlayServiceLogic = (FormatPlayServiceLogic) RipsDslKt.getRipsService(context, FormatPlayServiceLogic.class, RipsScene.ChatRoom);
        String value5 = null;
        if (formatPlayServiceLogic != null && (c1711350uWg5 = formatPlayServiceLogic.e) != null && (interfaceC1702306eoFl1 = c1711350uWg5.fl1()) != null) {
            value5 = interfaceC1702306eoFl1.getValue();
        }
        String str3 = "";
        if (value5 == null) {
            value5 = "";
        }
        if (formatPlayServiceLogic == null || (c1711350uWg4 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoGl1 = c1711350uWg4.gl1()) == null || (value = interfaceC1702306eoGl1.getValue()) == null) {
            value = "";
        }
        if (formatPlayServiceLogic == null || (c1711350uWg3 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoAl1 = c1711350uWg3.al1()) == null || (value2 = interfaceC1702306eoAl1.getValue()) == null) {
            value2 = "";
        }
        long userId = 0;
        if (formatPlayServiceLogic != null && (c1711350uWg2 = formatPlayServiceLogic.e) != null && (interfaceC1162204ZtIl1 = c1711350uWg2.il1()) != null) {
            jLongValue = interfaceC1162204ZtIl1.getValue().longValue();
        } else {
            jLongValue = 0;
            if (formatPlayServiceLogic != null) {
            }
            if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1162704ZyDl1 = c1711350uWg.dl1()) != null && (value3 = interfaceC1162704ZyDl1.getValue()) != null && (str2 = value3.get("session_id")) != null) {
                str3 = str2;
            }
            C838080WnT c838080WnT = new C838080WnT(value5, value, value2, userId, jLongValue, str3);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getItemView().getContext(), str);
            smartRouteBuildRoute.withParam(c838080WnT.LIZ());
            smartRouteBuildRoute.open();
        }
        C1711350uWg c1711350uWg6 = formatPlayServiceLogic.e;
        if (c1711350uWg6 != null && (interfaceC1162704ZyKl1 = c1711350uWg6.kl1()) != null && (value4 = interfaceC1162704ZyKl1.getValue()) != null && (owner = value4.getOwner()) != null) {
            userId = owner.getUserId();
        }
        if (formatPlayServiceLogic != null) {
            str3 = str2;
        }
        C838080WnT c838080WnT2 = new C838080WnT(value5, value, value2, userId, jLongValue, str3);
        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(getItemView().getContext(), str);
        smartRouteBuildRoute2.withParam(c838080WnT2.LIZ());
        smartRouteBuildRoute2.open();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C1710880uVv.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1262, itemView, false, -1);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1262, itemView, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        }
        this.rootContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FormatVoiceChatState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(FormatVoiceChatState state, int i, List<? extends Object> payloads) {
        String title;
        String icon;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        RemoteImageView remoteImageView = this.iconView;
        String subTitle = null;
        if (remoteImageView != null) {
            FormatVoiceChatContent content = state.getContent();
            if (content != null) {
                icon = content.getIcon();
            } else {
                icon = null;
            }
            remoteImageView.setImageURI(icon);
        }
        DuxTextView duxTextView = this.titleView;
        if (duxTextView != null) {
            FormatVoiceChatContent content2 = state.getContent();
            if (content2 != null) {
                title = content2.getTitle();
            } else {
                title = null;
            }
            duxTextView.setText(title);
        }
        DuxTextView duxTextView2 = this.subTitle;
        if (duxTextView2 != null) {
            FormatVoiceChatContent content3 = state.getContent();
            if (content3 != null) {
                subTitle = content3.getSubTitle();
            }
            duxTextView2.setText(subTitle);
        }
        View view = this.rootContainer;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS9S0300000_8(view, state, this, 3));
        }
    }
}
