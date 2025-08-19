package com.ss.android.ugc.aweme.setting.ui.action;

import X.C0W06;
import X.C0XNL;
import X.C2397761Imx;
import X.C511650JvE;
import X.InterfaceC821540W4n;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public final class ChatBlockDurationItemAction extends C0W06 {
    public final CommonItemView c;
    public final Lazy d;

    @Override // X.C0W08
    public final boolean isVisible() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ChatBlockDurationItemAction.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting] */
    public final void LIZ(final long j) {
        ChatBlockSetting chatBlockSettingLJIIJ;
        final Ref.LongRef longRef = new Ref.LongRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC821540W4n spService = IMProxy.get().getSpService();
        if (spService != null && (chatBlockSettingLJIIJ = spService.LJIIJ()) != null) {
            longRef.element = chatBlockSettingLJIIJ.LJ();
            objectRef.element = new ChatBlockSetting(chatBlockSettingLJIIJ.LIZIZ(), chatBlockSettingLJIIJ.LIZJ(), j * 86400, chatBlockSettingLJIIJ.LIZLLL(), new ArrayList(), chatBlockSettingLJIIJ.LIZ(), chatBlockSettingLJIIJ.LJI());
        }
        if (longRef.element == j) {
            return;
        }
        this.b.Zk1((ChatBlockSetting) objectRef.element, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.setting.ui.action.ChatBlockDurationItemAction$changeChatBlockStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                InterfaceC821540W4n spService2;
                if (bool.booleanValue() && objectRef.element != null) {
                    DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f117efe).show();
                    IIMService iIMService = IMProxy.get();
                    if (iIMService != null && (spService2 = iIMService.getSpService()) != null) {
                        spService2.LIZ(GsonUtil.toJson(objectRef.element));
                    }
                    PrivacySettingViewModel privacySettingViewModel = this.b;
                    ChatBlockSetting chatBlockSetting = objectRef.element;
                    Intrinsics.checkNotNull(chatBlockSetting);
                    privacySettingViewModel.getClass();
                    PrivacySettingViewModel.il1(chatBlockSetting);
                    ChatBlockDurationItemAction chatBlockDurationItemAction = this;
                    long j2 = longRef.element;
                    long j3 = j;
                    chatBlockDurationItemAction.getClass();
                    if (j2 != j3) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("set_message_block_time", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "privacy_setting"), TuplesKt.to("previous_page", chatBlockDurationItemAction.d.getValue()), TuplesKt.to("block_time", String.valueOf(j3))), "com.ss.android.ugc.aweme.setting.ui.action.ChatBlockDurationItemAction", "com.ss.android.ugc.aweme.setting.ui.action.ChatBlockDurationItemAction", "mobCustomBlockDiff", "(JJ)V", "0");
                    }
                } else {
                    DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f117d7e).show();
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBlockDurationItemAction(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragmentActivity, 568));
        this.b.getClass();
        PrivacySettingViewModel.cl1().observe(fragmentActivity, new C511650JvE(new ALambdaS903S0100000_19(this, 596)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(ChatBlockDurationItemAction chatBlockDurationItemAction, View view) {
        long jLongValue;
        Dialog dialog;
        Long lValueOf;
        chatBlockDurationItemAction.getClass();
        ClickUtils.LIZ.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && !chatBlockDurationItemAction.a.isFinishing()) {
            ArrayList arrayList = new ArrayList();
            chatBlockDurationItemAction.b.getClass();
            ChatBlockSetting chatBlockSetting = (ChatBlockSetting) PrivacySettingViewModel.cl1().getValue();
            if (chatBlockSetting != null && (lValueOf = Long.valueOf(chatBlockSetting.LJ())) != null) {
                jLongValue = lValueOf.longValue() / 86400;
            } else {
                jLongValue = 3;
            }
            ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = C2397761Imx.LIZIZ.createSettingControlItemDialog(chatBlockDurationItemAction.a, (int) jLongValue, arrayList, null, null, null);
            String string = chatBlockDurationItemAction.a.getString(R.string.__res_0x7f117b7b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iSettingControlItemDialogCreateSettingControlItemDialog.setHeader(string);
            ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(iSettingControlItemDialogCreateSettingControlItemDialog, chatBlockDurationItemAction, 1018);
            ItemData.Builder builder = new ItemData.Builder();
            String string2 = chatBlockDurationItemAction.a.getString(R.string.__res_0x7f117b7e);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            builder.withTitle(string2);
            builder.withViewId(R.id.xxv);
            builder.withItemValue(3);
            builder.withItemOnClickListener(aCListenerS16S0200000_2);
            arrayList.add(builder.build());
            ItemData.Builder builder2 = new ItemData.Builder();
            String string3 = chatBlockDurationItemAction.a.getString(R.string.__res_0x7f117b7d);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            builder2.withTitle(string3);
            builder2.withViewId(R.id.xya);
            builder2.withItemOnClickListener(aCListenerS16S0200000_2);
            builder2.withItemValue(7);
            arrayList.add(builder2.build());
            ItemData.Builder builder3 = new ItemData.Builder();
            String string4 = chatBlockDurationItemAction.a.getString(R.string.__res_0x7f117b7a);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            builder3.withTitle(string4);
            builder3.withViewId(R.id.xx__res_0x7f0a9c4c);
            builder3.withItemOnClickListener(aCListenerS16S0200000_2);
            builder3.withItemValue(30);
            arrayList.add(builder3.build());
            if ((iSettingControlItemDialogCreateSettingControlItemDialog instanceof Dialog) && (dialog = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(chatBlockDurationItemAction.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.ChatBlockDurationItemAction", "com_ss_android_ugc_aweme_setting_ui_action_ChatBlockDurationItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
