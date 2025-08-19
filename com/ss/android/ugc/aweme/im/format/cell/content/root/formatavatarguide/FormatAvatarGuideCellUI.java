package com.ss.android.ugc.aweme.im.format.cell.content.root.formatavatarguide;

import X.C05I4;
import X.C0MYS;
import X.C1711350uWg;
import X.C1722340uoP;
import X.C1866710yZG;
import X.C2234501CQz;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1702450uIK;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatAvatarGuideCellUI extends AbsCellUI<FormatAvatarGuideState> implements InterfaceC1702450uIK {
    public TextView clickToManageTv;
    public TextView contentTv;
    public Message currentMessage;
    public final Lazy textDyDrawableBg$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 476));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    private final C1722340uoP getTextDyDrawableBg() {
        return (C1722340uoP) this.textDyDrawableBg$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // X.InterfaceC1702450uIK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C571770MNw provideBackgroundConfig() {
        /*
            r5 = this;
            X.0MNw r4 = new X.0MNw
            com.bytedance.im.core.model.Message r0 = r5.currentMessage
            r3 = 0
            if (r0 == 0) goto L16
            boolean r0 = r0.isSelf()
            r2 = 1
            if (r0 != r2) goto L16
        Le:
            r1 = 4
            r0 = 2131368261(0x7f0a1945, float:1.8356467E38)
            r4.<init>(r0, r2, r3, r1)
            return r4
        L16:
            r2 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.cell.content.root.formatavatarguide.FormatAvatarGuideCellUI.provideBackgroundConfig():X.0MNw");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewReuse(View newItemView) {
        Intrinsics.checkNotNullParameter(newItemView, "newItemView");
        super.onViewReuse(newItemView);
        getTextDyDrawableBg().LIZ = newItemView;
        getTextDyDrawableBg().LIZIZ = newItemView;
    }

    private final void updateContentBg(Message message) {
        int i;
        Message message2 = this.currentMessage;
        boolean z = false;
        if (message2 != null && message2.isSelf()) {
            z = true;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(z);
        if (z) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackground(getTextDyDrawableBg());
            }
        } else {
            View contentView2 = getMHolderContext().getContentView();
            if (contentView2 != null) {
                contentView2.setBackgroundResource(c0mysLIZ.LIZ);
            }
        }
        Context context = getItemView().getContext();
        if (message.isRecalled()) {
            i = c0mysLIZ.LJFF;
        } else {
            i = c0mysLIZ.LIZLLL;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        TextView textView = this.contentTv;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTv");
            textView = null;
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        mobDetailEntranceShowOrClick("format_detail_entrance_show");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.kcz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.contentTv = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.kco);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.clickToManageTv = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickToManageTv");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 2563));
    }

    private final void mobDetailEntranceShowOrClick(String str) {
        FormatRoom value;
        C1711350uWg c1711350uWg;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        String str2;
        String value2;
        C1711350uWg c1711350uWg2;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        C1711350uWg c1711350uWg3;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value3;
        FormatRoom.FormatUser formatInfo;
        Owner owner;
        C1711350uWg c1711350uWg4;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FormatPlayServiceLogic formatPlayServiceLogic = (FormatPlayServiceLogic) RipsDslKt.getRipsService(context, FormatPlayServiceLogic.class, RipsScene.ChatRoom);
        Long value4 = null;
        if (formatPlayServiceLogic != null && (c1711350uWg4 = formatPlayServiceLogic.e) != null && (interfaceC1162704ZyKl12 = c1711350uWg4.kl1()) != null) {
            value = interfaceC1162704ZyKl12.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        map.put("enter_from", "ai_private");
        map.put("enter_method", "scene_status_guidance");
        if (value != null && (owner = value.getOwner()) != null) {
            value4 = Long.valueOf(owner.getUserId());
        } else if (formatPlayServiceLogic != null && (c1711350uWg = formatPlayServiceLogic.e) != null && (interfaceC1702306eoJl1 = c1711350uWg.jl1()) != null) {
            value4 = interfaceC1702306eoJl1.getValue();
        }
        map.put("format_owner_id", String.valueOf(value4));
        map.put("avatar_activate_status", "2");
        if (formatPlayServiceLogic != null && (c1711350uWg3 = formatPlayServiceLogic.e) != null && (interfaceC1162704ZyKl1 = c1711350uWg3.kl1()) != null && (value3 = interfaceC1162704ZyKl1.getValue()) != null && (formatInfo = value3.getFormatInfo()) != null && Intrinsics.areEqual(formatInfo.isShow(), Boolean.TRUE)) {
            str2 = "open";
        } else {
            str2 = "private";
        }
        map.put("avatar_status", str2);
        if (formatPlayServiceLogic == null || (c1711350uWg2 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoAl1 = c1711350uWg2.al1()) == null || (value2 = interfaceC1702306eoAl1.getValue()) == null) {
            value2 = "0";
        }
        map.put("format_digital_human_id", value2);
        C1866710yZG.LJFF(str, map);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1218, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FormatAvatarGuideState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(FormatAvatarGuideState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message msg = state.getMsg();
        this.currentMessage = msg;
        if (msg != null) {
            updateContentBg(msg);
        }
        try {
            TextContent content = state.getContent();
            Unit unit = null;
            TextView textView = null;
            if (content != null) {
                TextView textView2 = this.contentTv;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentTv");
                    textView2 = null;
                }
                textView2.setText(content.getText());
                TextView textView3 = this.clickToManageTv;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clickToManageTv");
                } else {
                    textView = textView3;
                }
                textView.setText(content.getButtonText());
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ce.con4.roo.formatavatarguide.FormatAvatarGuideCellUI", "obista1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
