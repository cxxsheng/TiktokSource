package com.ss.android.ugc.aweme.fund.transfer.service;

import X.C0FQE;
import X.C0MRZ;
import X.C1299190jnu;
import X.C1512350pLi;
import X.C1723450uqC;
import X.C1729700v0H;
import X.C1754620veT;
import X.C1AXJ;
import X.C1AXP;
import X.C2184081ATb;
import X.C23435090c;
import X.InterfaceC1512360pLj;
import Y.AObjectS139S0300000_46;
import Y.AObjectS96S0200000_46;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.caijing.sdk.infra.base.api.plugin.event.ICJReporter;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.fund.base.utils.SelectPanelUtils;
import com.ss.android.ugc.aweme.fund.transfer.TransferReceiveActivity;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import com.ss.android.ugc.aweme.fund.transfer.service.TransferService;
import com.ss.android.ugc.aweme.fund.transfer.utils.TransferPaymentUtils;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferSendViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS121S0400000_46;
import kotlin.jvm.internal.ALambdaS242S1100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TransferService implements ITransferService {
    public static volatile TransferService LIZ;

    public static TransferService LIZIZ() {
        if (LIZ == null) {
            synchronized (TransferService.class) {
                if (LIZ == null) {
                    LIZ = new TransferService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.fund.transfer.service.ITransferService
    public final void LJFF() {
        TransferReceiveActivity.g = null;
    }

    public static ITransferService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITransferService.class, false);
        if (serviceFromMap != null) {
            return (ITransferService) serviceFromMap;
        }
        return LIZIZ();
    }

    public static void LJIIIIZZ() {
        ICJReporter iCJReporter = (ICJReporter) CJServiceManager.INSTANCE.getService(ICJReporter.class);
        if (iCJReporter != null) {
            iCJReporter.reportCJBizModuleStart("transfer", null);
        }
    }

    public static void LIZJ(FragmentActivity fragmentActivity, TransferSendParams transferSendParams) {
        try {
            TransferSendViewModel transferSendViewModelLIZ = C1299190jnu.LIZ(fragmentActivity);
            ((NextLiveData) transferSendViewModelLIZ.d.getValue()).observe(fragmentActivity, new AObjectS139S0300000_46(transferSendParams, transferSendViewModelLIZ, fragmentActivity, 1));
            ((NextLiveData) transferSendViewModelLIZ.e.getValue()).observe(fragmentActivity, new AObjectS139S0300000_46(transferSendParams, transferSendViewModelLIZ, fragmentActivity, 2));
            ((NextLiveData) transferSendViewModelLIZ.f.getValue()).observe(fragmentActivity, new AObjectS96S0200000_46(new LoadingDialog(fragmentActivity), transferSendViewModelLIZ, 5));
            transferSendViewModelLIZ.el1(transferSendParams);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.tra.se.tra66", "gtra3i", "java/lang/Throwable", ProfileManager.VERSION);
            C2184081ATb.LIZ(fragmentActivity, transferSendParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.fund.transfer.service.ITransferService
    public final void LIZLLL(FragmentActivity ctx, Message chatMessage, String orderNo) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        LJIIIIZZ();
        C1AXJ.LIZIZ(ctx, chatMessage, orderNo, "", "", "", null);
    }

    @Override // com.ss.android.ugc.aweme.fund.transfer.service.ITransferService
    public final void LJ(FragmentActivity ctx, Message chatMessage, String orderNo) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        C1AXJ.LIZ(chatMessage, orderNo, "");
    }

    @Override // com.ss.android.ugc.aweme.fund.transfer.service.ITransferService
    public final boolean LJI(final FragmentActivity activity, final String conversationId, final boolean z, final String entrance) {
        boolean z2;
        String str;
        boolean z3;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        LJIIIIZZ();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        if (ABManager.getInstance().getIntValue(true, "awepay_show_spilt_bill_entry", 31744, 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || conversationLJII == null || !conversationLJII.isGroupChat()) {
            str = "转账";
        } else {
            str = "转账收款";
        }
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            z3 = true;
        } else {
            z3 = false;
        }
        EventMapBuilder eventMapBuilderLIZJ = C1AXP.LIZJ("babus", z3);
        eventMapBuilderLIZJ.appendParam("button_name", str);
        C1AXP.LIZIZ(conversationId, eventMapBuilderLIZJ);
        eventMapBuilderLIZJ.appendParam("click_position", "转账");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chat_transfer_click", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logMenuClick", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
        Long lValueOf = null;
        if (conversationLJII != null && conversationLJII.getConversationShortId() > 0 && conversationLJII.getMemberCount() > 0) {
            if (EnterpriseServiceImpl.LJJJJLL().LIZLLL(C0FQE.LIZIZ())) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, C23435090c.LIZJ(R.string.__res_0x7f114c05), null, null, 0, false, null, false, 252, null);
                C0MRZ.LIZIZ("TransferService", "openChannel enterprise invalid");
                return false;
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, C23435090c.LIZJ(R.string.__res_0x7f114c32), null, null, 0, false, null, false, 252, null);
                C0MRZ.LIZIZ("TransferService", "openChannel teen mode on");
                return false;
            }
            if (ABManager.getInstance().getIntValue(true, "awepay_show_spilt_bill_entry", 31744, 0) == 1 && conversationLJII.isGroupChat()) {
                DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                duxActionSheetBuilder.addAction(C23435090c.LIZJ(R.string.__res_0x7f114219), null, new Function2<View, DialogFragment, Unit>() { // from class: com.ss.android.ugc.aweme.fund.transfer.service.TransferService$sendTransferByChannel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(View view, DialogFragment dialogFragment) {
                        DialogFragment dialog = dialogFragment;
                        Intrinsics.checkNotNullParameter(view, "<unused var>");
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        this.this$0.LJII(activity, conversationId, z, entrance);
                        dialog.dismiss();
                        C1AXP.LJ(conversationId, true);
                        return Unit.INSTANCE;
                    }
                });
                duxActionSheetBuilder.addAction(C23435090c.LIZJ(R.string.__res_0x7f114200), null, new ALambdaS242S1100000_46(this, conversationId, 1));
                duxActionSheetBuilder.build().show(activity.getSupportFragmentManager(), (String) null);
                EventMapBuilder eventMapBuilderLIZJ2 = C1AXP.LIZJ("babus", true);
                C1AXP.LIZIZ(conversationId, eventMapBuilderLIZJ2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("chat_money_pop_show", eventMapBuilderLIZJ2.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logSplitBillPopShow", "(Ljava/lang/String;Z)V", "0");
                return true;
            }
            return LJII(activity, conversationId, z, entrance);
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, C23435090c.LIZJ(R.string.__res_0x7f114c06), null, null, 0, false, null, false, 252, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openChannel conversation invalid: ");
        if (conversationLJII != null) {
            boolValueOf = Boolean.valueOf(conversationLJII.isTemp());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", ");
        if (conversationLJII != null) {
            lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
        }
        sb.append(lValueOf);
        C0MRZ.LIZIZ("TransferService", StringBuilderCache.release(sb));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.fund.transfer.service.ITransferService
    public final boolean LJII(final FragmentActivity activity, String conversationId, final boolean z, final String entrance) {
        boolean z2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        LJIIIIZZ();
        final Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
        String str = "wallet";
        if (!Intrinsics.areEqual(entrance, "wallet")) {
            str = "action_bar";
            if (!Intrinsics.areEqual(entrance, "action_bar")) {
                str = "babus";
            }
        }
        if (conversationLJII != null) {
            if (conversationLJII.isGroupChat()) {
                z2 = true;
            }
            LJIIIZ(activity, conversationLJII, str, z, entrance);
            return true;
        }
        z2 = false;
        if (z2) {
            if (conversationLJII.getConversationShortId() > 0 && conversationLJII.getMemberCount() > 0) {
                String conversationId2 = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                final TransferSendParams transferSendParams = new TransferSendParams(conversationId2, conversationLJII.getConversationShortId());
                transferSendParams.setTeaSource(str);
                transferSendParams.setEntrance(entrance);
                String conversationId3 = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
                C1512350pLi c1512350pLi = new C1512350pLi();
                c1512350pLi.LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "group_transfer"));
                c1512350pLi.LIZIZ = C23435090c.LIZJ(R.string.__res_0x7f114c23);
                c1512350pLi.LIZJ = Integer.valueOf(R.drawable.__res_0x7f080de0);
                SelectPanelUtils.LIZ(activity, conversationId3, c1512350pLi, new InterfaceC1512360pLj() { // from class: com.ss.android.ugc.aweme.fund.transfer.service.TransferService$sendTransfer$2
                    @Override // X.InterfaceC1512360pLj
                    public final void LIZIZ() {
                        DmtToast.makeNeutralToast(activity, R.string.__res_0x7f114c06).show();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("invokeSelectPanel failed: conversationId:");
                        sb.append(conversationLJII.getConversationId());
                        sb.append(", activity:");
                        sb.append(activity.getLocalClassName());
                        C0MRZ.LIZIZ("TransferService", StringBuilderCache.release(sb));
                        String conversationId4 = conversationLJII.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId4, "getConversationId(...)");
                        C1AXP.LIZLLL(conversationId4, entrance, "invokeSelectPanel failed", true);
                    }

                    @Override // X.InterfaceC1512360pLj
                    public final void LIZ(IMContact iMContact) {
                        ALambdaS121S0400000_46 aLambdaS121S0400000_46 = new ALambdaS121S0400000_46(transferSendParams, activity, this, conversationLJII, 2);
                        if (iMContact != null) {
                            aLambdaS121S0400000_46.invoke(iMContact);
                            return;
                        }
                        FragmentActivity fragmentActivity = activity;
                        Conversation conversation = conversationLJII;
                        String str2 = entrance;
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, C23435090c.LIZJ(R.string.__res_0x7f114c1a), null, null, 0, false, null, false, 252, null);
                        String conversationId4 = conversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId4, "getConversationId(...)");
                        C1AXP.LIZLLL(conversationId4, str2, C23435090c.LIZJ(R.string.__res_0x7f114c1a), true);
                    }
                });
                return true;
            }
            DmtToast.makeNeutralToast(activity, R.string.__res_0x7f114c06).show();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openChannel conversation invalid: ");
            sb.append(conversationLJII.isTemp());
            sb.append(", ");
            sb.append(conversationLJII.getConversationShortId());
            IMLog.e("TransferService", StringBuilderCache.release(sb));
            return false;
        }
        if (conversationLJII == null) {
            long jLJ = C1754620veT.LJ(conversationId);
            if (jLJ > 0) {
                final String str2 = str;
                C1723450uqC.LIZ().LIZJ(String.valueOf(jLJ), new IRequestListener<Conversation>() { // from class: X.0pLm
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        TransferService transferService = this.a;
                        FragmentActivity fragmentActivity = activity;
                        String str3 = str2;
                        boolean z3 = z;
                        String str4 = entrance;
                        transferService.getClass();
                        TransferService.LJIIIZ(fragmentActivity, conversation, str3, z3, str4);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, C23435090c.LIZJ(R.string.__res_0x7f114c06), null, null, 0, false, null, false, 252, null);
                        C1AXP.LIZLLL("", str2, "create single conversation failed", false);
                    }
                });
                return true;
            }
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, C23435090c.LIZJ(R.string.__res_0x7f114c06), null, null, 0, false, null, false, 252, null);
            C1AXP.LIZLLL("", str, "uid <= 0", false);
            return false;
        }
        LJIIIZ(activity, conversationLJII, str, z, entrance);
        return true;
    }

    public static void LJIIIZ(FragmentActivity fragmentActivity, Conversation conversation, String str, boolean z, String str2) {
        Pair pairLIZIZ = TransferPaymentUtils.LIZIZ(fragmentActivity, conversation, str, z, str2);
        if (!((Boolean) pairLIZIZ.getFirst()).booleanValue()) {
            return;
        }
        Intrinsics.checkNotNull(conversation);
        long jLJ = C1754620veT.LJ(conversation.getConversationId());
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        TransferSendParams transferSendParams = new TransferSendParams(conversationId, conversation.getConversationShortId());
        transferSendParams.setTeaSource(str);
        transferSendParams.setEntrance(str2);
        transferSendParams.setAvatar((String) pairLIZIZ.getSecond());
        transferSendParams.setNickname(C1729700v0H.LJIIZILJ("title.content.transfer_money", jLJ, null, null, null, 60));
        transferSendParams.setReceiverUid(C1754620veT.LJ(transferSendParams.getConversationId()));
        if (!transferSendParams.isValid()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, C23435090c.LIZJ(R.string.__res_0x7f114c04), null, null, 0, false, null, false, 252, null);
            String conversationId2 = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            C1AXP.LIZLLL(conversationId2, str, "params.isInValid", false);
            return;
        }
        LIZJ(fragmentActivity, transferSendParams);
    }
}
