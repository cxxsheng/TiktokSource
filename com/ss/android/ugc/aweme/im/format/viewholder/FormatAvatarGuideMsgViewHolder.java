package com.ss.android.ugc.aweme.im.format.viewholder;

import X.C0MYS;
import X.C0MYZ;
import X.C0XNL;
import X.C1711350uWg;
import X.C1722340uoP;
import X.C1866710yZG;
import X.C579170Mgq;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1709500uTh;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class FormatAvatarGuideMsgViewHolder extends BasicViewHolder<C579170Mgq> {
    public TextView M4;
    public TextView N4;
    public final RecyclerView O4;
    public final Lazy P4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean I2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C571770MNw O3() {
        /*
            r5 = this;
            X.0MNw r4 = new X.0MNw
            com.bytedance.im.core.model.Message r0 = r5.Z2()
            r3 = 0
            if (r0 == 0) goto L18
            boolean r0 = r0.isSelf()
            r2 = 1
            if (r0 != r2) goto L18
        L10:
            r1 = 4
            r0 = 2131369336(0x7f0a1d78, float:1.8358647E38)
            r4.<init>(r0, r2, r3, r1)
            return r4
        L18:
            r2 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.viewholder.FormatAvatarGuideMsgViewHolder.O3():X.0MNw");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kcz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.M4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kco);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.N4 = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickToManageTv");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatAvatarGuideMsgViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.O4 = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.P4 = LazyKt__LazyJVMKt.lazy(new ALambdaS559S0200000_34(itemView, this, 69));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP, android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            o4(view, this);
        } else {
            OperateMonitor.onClick(view, FormatAvatarGuideMsgViewHolder.class.getName());
            o4(view, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        int i;
        FormatRoom value;
        C1711350uWg c1711350uWg;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        String str;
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
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        if (this.u2) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZ((C1722340uoP) this.P4.getValue());
            }
        } else {
            ContentViewContainer contentViewContainer2 = this.x;
            if (contentViewContainer2 != null) {
                contentViewContainer2.LIZIZ(c0mysLIZ.LIZ);
            }
        }
        Context context = this.itemView.getContext();
        if (msg.isRecalled()) {
            i = c0mysLIZ.LJFF;
        } else {
            boolean z = this.u2;
            i = c0mysLIZ.LIZLLL;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        TextView textView = this.M4;
        Long value4 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentTv");
            textView = null;
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        FormatPlayServiceLogic formatPlayServiceLogic = (FormatPlayServiceLogic) RipsDslKt.getRipsService(context2, FormatPlayServiceLogic.class, RipsScene.ChatRoom);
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
            str = "open";
        } else {
            str = "private";
        }
        map.put("avatar_status", str);
        if (formatPlayServiceLogic == null || (c1711350uWg2 = formatPlayServiceLogic.e) == null || (interfaceC1702306eoAl1 = c1711350uWg2.al1()) == null || (value2 = interfaceC1702306eoAl1.getValue()) == null) {
            value2 = "0";
        }
        map.put("format_digital_human_id", value2);
        C1866710yZG.LJFF("format_detail_entrance_show", map);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new C0MYZ();
    }

    public static void o4(View v, FormatAvatarGuideMsgViewHolder formatAvatarGuideMsgViewHolder) throws JSONException {
        formatAvatarGuideMsgViewHolder.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        super.onClick(v);
        int id = v.getId();
        TextView textView = formatAvatarGuideMsgViewHolder.N4;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickToManageTv");
            textView = null;
        }
        if (id == textView.getId()) {
            HashMap map = new HashMap();
            map.put("enter_from", "ai_private");
            map.put("enter_method", "scene_status_guidance");
            map.put(Scene.SCENE_SERVICE, "im_doppe_single_chat");
            IFormatSDKService formatSDKService = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
            if (formatSDKService != null) {
                Context context = formatAvatarGuideMsgViewHolder.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                formatSDKService.openMyManagerPage(context, map);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + formatAvatarGuideMsgViewHolder.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.vie.for53", "com_ss_android_ugc_aweme_im_format_viewholder_FormatAvatarGuideMsgViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        try {
            TextContent textContent = (TextContent) item.LIZIZ;
            Unit unit = null;
            TextView textView = null;
            if (textContent != null) {
                TextView textView2 = this.M4;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentTv");
                    textView2 = null;
                }
                textView2.setText(textContent.getText());
                TextView textView3 = this.N4;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clickToManageTv");
                } else {
                    textView = textView3;
                }
                textView.setText(textContent.getButtonText());
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.vie.for53", "bicom", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
