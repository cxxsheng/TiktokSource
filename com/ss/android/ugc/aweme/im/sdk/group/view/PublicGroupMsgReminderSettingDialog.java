package com.ss.android.ugc.aweme.im.sdk.group.view;

import X.AbstractC1754990vf4;
import X.AbstractC1846960y3P;
import X.C0XNL;
import X.C1434605cj;
import X.C1485705ky;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1754300vdx;
import X.C1754620veT;
import X.C1754720ved;
import X.C1835270xkY;
import X.C1835300xkb;
import X.C1837890xom;
import X.C1837900xon;
import X.C1854550yFe;
import X.InterfaceC1710110uUg;
import Y.ACListenerS258S0200000_36;
import Y.ACListenerS35S0300000_36;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IMessageListService;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupMsgReinderSettingNewStyleDialog;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class PublicGroupMsgReminderSettingDialog extends BottomSheetDialogFragment implements View.OnClickListener {
    public static final C1835270xkY Companion = new C1835270xkY();
    public ImageView closeIv;
    public PublicGroupMsgPartRemindController controller;
    public View discardAllMsgLayout;
    public ImageView editIv;
    public String enterFrom;
    public boolean isGroupOwner;
    public boolean needFold;
    public Function1<? super Conversation, Unit> onDestroyCallback;
    public DmtTextView partRemindSubTitleTv;
    public View rcAllMsgLayout;
    public View rcPartMsgLayout;
    public DmtStatusView statusView;

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, Conversation conversation, boolean z, String str, String str2, Function1<? super Conversation, Unit> function1) {
        Companion.getClass();
        C1835270xkY.LIZ(fragmentManager, conversation, z, str, str2, function1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_im_sdk_group_view_PublicGroupMsgReminderSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public PublicGroupMsgReminderSettingDialog() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Conversation conversation;
        super.onDestroy();
        PublicGroupMsgPartRemindController publicGroupMsgPartRemindController = this.controller;
        if (publicGroupMsgPartRemindController != null && (conversation = publicGroupMsgPartRemindController.LIZLLL) != null) {
            Function1<? super Conversation, Unit> function1 = this.onDestroyCallback;
            if (function1 != null) {
                function1.invoke(conversation);
            }
            C1754300vdx.LIZ(conversation);
        }
    }

    public static final class PublicGroupMsgPartRemindController extends GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController {
        public final void LJII() {
            String conversationId;
            Conversation conversation = this.LIZLLL;
            if (conversation != null && conversation.isFolded()) {
                C1837900xon c1837900xonLIZ = C1837890xom.LIZ();
                Conversation conversation2 = this.LIZLLL;
                if (conversation2 == null || (conversationId = conversation2.getConversationId()) == null) {
                    conversationId = "";
                }
                c1837900xonLIZ.LIZIZ(conversationId, new IRequestListener<Conversation>() { // from class: X.0xke
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMLog.LIZJ(String.valueOf(iMError));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation3) {
                        this.a.LIZ.invoke(conversation3);
                        AbstractC1754990vf4 abstractC1754990vf4 = this.a.LJ;
                        if (abstractC1754990vf4 != null) {
                            abstractC1754990vf4.LJIILIIL(abstractC1754990vf4.LIZIZ());
                        }
                    }
                });
            }
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController
        public final void LJI(View v, String str) {
            String conversationId;
            String conversationId2;
            String conversationId3;
            String strLIZJ;
            String conversationId4;
            Intrinsics.checkNotNullParameter(v, "v");
            String strLIZLLL = GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController.LIZLLL(v.getId());
            new C1854550yFe();
            C1854550yFe.LLIIL(this.LIZLLL, strLIZLLL, str, false);
            if (this.LJFF == v.getId()) {
                this.LIZ.invoke(this.LIZLLL);
                return;
            }
            int id = v.getId();
            String conversationId5 = null;
            String str2 = "";
            if (id == R.id.wc9) {
                IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
                AbstractC1754990vf4 abstractC1754990vf4 = this.LJ;
                if (abstractC1754990vf4 != null) {
                    strLIZJ = abstractC1754990vf4.LIZJ();
                } else {
                    strLIZJ = null;
                }
                iMessageListServiceLJI.LJIJ(strLIZJ, true);
                LIZ(new ALambdaS920S0100000_36(this, 271), new ALambdaS920S0100000_36(this, 272), false);
                if (ImAbNewReportV2Experiment.LIZ()) {
                    Conversation conversation = this.LIZLLL;
                    if (conversation != null && (conversationId4 = conversation.getConversationId()) != null) {
                        str2 = conversationId4;
                    }
                    C1754720ved c1754720ved = new C1754720ved(str2);
                    if (Intrinsics.areEqual(str, "chat_setting")) {
                        c1754720ved.LJII();
                    } else {
                        c1754720ved.LJIIIZ();
                    }
                    c1754720ved.LJIIJ(false);
                    c1754720ved.report();
                }
                str2 = "all_msg";
            } else if (id == R.id.pgx) {
                Conversation conversation2 = this.LIZLLL;
                if (conversation2 != null && !conversation2.isMute()) {
                    LIZ(new ALambdaS920S0100000_36(this, 275), new ALambdaS920S0100000_36(this, 276), true);
                } else {
                    IMessageListService iMessageListServiceLJI2 = C1754270vdu.LJI();
                    Conversation conversation3 = this.LIZLLL;
                    if (conversation3 != null) {
                        conversationId2 = conversation3.getConversationId();
                    } else {
                        conversationId2 = null;
                    }
                    iMessageListServiceLJI2.LJIJ(conversationId2, true);
                    LIZIZ(this.LIZJ, "0", new ALambdaS920S0100000_36(this, 277), new ALambdaS920S0100000_36(this, 278));
                }
                if (ImAbNewReportV2Experiment.LIZ()) {
                    Conversation conversation4 = this.LIZLLL;
                    if (conversation4 != null && (conversationId3 = conversation4.getConversationId()) != null) {
                        str2 = conversationId3;
                    }
                    C1754720ved c1754720ved2 = new C1754720ved(str2);
                    if (Intrinsics.areEqual(str, "chat_setting")) {
                        c1754720ved2.LJII();
                    } else {
                        c1754720ved2.LJIIIZ();
                    }
                    c1754720ved2.LJIIJ(true);
                    c1754720ved2.report();
                }
                str2 = "mute";
            } else if (id == R.id.ppp) {
                LJFF(this.LIZJ, new ALambdaS920S0100000_36(this, 279));
                if (ImAbNewReportV2Experiment.LIZ()) {
                    Conversation conversation5 = this.LIZLLL;
                    if (conversation5 != null && (conversationId = conversation5.getConversationId()) != null) {
                        str2 = conversationId;
                    }
                    C1754720ved c1754720ved3 = new C1754720ved(str2);
                    if (Intrinsics.areEqual(str, "chat_setting")) {
                        c1754720ved3.LJII();
                    } else {
                        c1754720ved3.LJIIIZ();
                    }
                    c1754720ved3.LJIIJJI(this.LIZJ);
                    c1754720ved3.report();
                }
                str2 = "receive_important_msg_only";
            }
            Conversation conversation6 = this.LIZLLL;
            if (conversation6 != null) {
                conversationId5 = conversation6.getConversationId();
            }
            C1854550yFe.LLF(str, conversationId5, str2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PublicGroupMsgPartRemindController(Conversation conversation, Function1<? super Conversation, Unit> conversationChangeCallback, Function1<? super IMError, Unit> errorCallbackView) {
            List<C1434605cj> arrayList;
            String conversationId;
            List arrayList2;
            List<C1434605cj> mutableList;
            super(conversation, conversationChangeCallback, errorCallbackView);
            Intrinsics.checkNotNullParameter(conversationChangeCallback, "conversationChangeCallback");
            Intrinsics.checkNotNullParameter(errorCallbackView, "errorCallbackView");
            this.LIZLLL = conversation;
            ConversationModelImpl conversationModelImplLIZ = null;
            if (ConversationExtKt.LIZ(conversation)) {
                if (!ConversationExtKt.LLJJ(this.LIZLLL) && !ConversationExtKt.LLJILLL(this.LIZLLL)) {
                    Conversation conversation2 = this.LIZLLL;
                    mutableList = (conversation2 == null || (arrayList2 = ConversationExtKt.LJJLIL(conversation2)) == null) ? null : mutableList;
                    this.LIZJ = mutableList;
                } else {
                    arrayList2 = new ArrayList();
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (Intrinsics.areEqual(((C1434605cj) obj).LIZ, "mentioned_by_user")) {
                        arrayList3.add(obj);
                    }
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                this.LIZJ = mutableList;
            } else {
                if (!ConversationExtKt.LLJJ(this.LIZLLL) && !ConversationExtKt.LLJILLL(this.LIZLLL)) {
                    Conversation conversation3 = this.LIZLLL;
                    if (conversation3 != null) {
                        arrayList = ConversationExtKt.LJJLIL(conversation3);
                    } else {
                        arrayList = null;
                    }
                } else {
                    arrayList = new ArrayList<>();
                }
                this.LIZJ = arrayList;
            }
            Conversation conversation4 = this.LIZLLL;
            if (conversation4 != null && (conversationId = conversation4.getConversationId()) != null) {
                conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
            }
            this.LJ = conversationModelImplLIZ;
        }
    }

    private final void initParams() {
        String str;
        boolean z;
        Bundle arguments = getArguments();
        Object obj = null;
        if (arguments != null) {
            obj = arguments.get("enter_from");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        this.enterFrom = str;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z = arguments2.getBoolean("fold");
        } else {
            z = false;
        }
        this.needFold = z;
    }

    public final List<C1434605cj> getClearPartRemindList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("mentioned_by_user");
        arrayList.add("send_by_group_owner");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C1434605cj((String) it.next(), "0"));
        }
        return arrayList2;
    }

    @JvmStatic
    public static final String getSelectTypeFromConversation(Conversation conversation) {
        Companion.getClass();
        return C1835300xkb.LIZ(conversation);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new InnerDialog(this, context, getTheme());
    }

    /* loaded from: classes23.dex */
    public final class InnerDialog extends BottomSheetDialog {
        public final /* synthetic */ PublicGroupMsgReminderSettingDialog this$0;

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.transparent));
                viewFindViewById.getLayoutParams().height = -2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(PublicGroupMsgReminderSettingDialog publicGroupMsgReminderSettingDialog, Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = publicGroupMsgReminderSettingDialog;
        }
    }

    private final String getTextById(int i) throws Resources.NotFoundException {
        if (i == R.id.wc9) {
            Context context = getContext();
            if (context == null) {
                context = C1740710vI2.LIZJ();
            }
            String string = context.getResources().getString(R.string.__res_0x7f113b26);
            Intrinsics.checkNotNull(string);
            return string;
        }
        Context context2 = getContext();
        if (context2 == null) {
            context2 = C1740710vI2.LIZJ();
        }
        String string2 = context2.getResources().getString(R.string.__res_0x7f113b27);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    private final void initFoldButton(View view) {
        int i;
        int i2;
        String conversationId;
        Conversation conversation;
        Conversation conversation2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ja6);
        boolean z = false;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        final SwitchCompat switchCompat = (SwitchCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ja1);
        if (C1485705ky.LIZ()) {
            i = R.color.__res_0x7f0607ec;
        } else {
            i = R.color.__res_0x7f0607eb;
        }
        if (C1485705ky.LIZ()) {
            i2 = R.color.__res_0x7f0607ea;
        } else {
            i2 = R.color.__res_0x7f0607e9;
        }
        switchCompat.setTrackTintList(AppCompatResources.getColorStateList(requireContext(), i));
        switchCompat.setThumbTintList(AppCompatResources.getColorStateList(requireContext(), i2));
        PublicGroupMsgPartRemindController publicGroupMsgPartRemindController = this.controller;
        if (publicGroupMsgPartRemindController != null && (conversation2 = publicGroupMsgPartRemindController.LIZLLL) != null && conversation2.isFolded()) {
            z = true;
        }
        switchCompat.setChecked(z);
        PublicGroupMsgPartRemindController publicGroupMsgPartRemindController2 = this.controller;
        if (publicGroupMsgPartRemindController2 == null || (conversation = publicGroupMsgPartRemindController2.LIZLLL) == null || (conversationId = conversation.getConversationId()) == null) {
            conversationId = "";
        }
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
        conversationModelImplLIZ.LJFF(new InterfaceC1710110uUg() { // from class: X.0xfv
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onCreateConversation(Conversation conversation3) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDeleteConversation(Conversation conversation3, DeleteConversationInfo deleteConversationInfo) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDissolveConversation(Conversation conversation3) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLeaveConversation(Conversation conversation3) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLoadMember2(String str, List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onRemoveMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onTopMessageUpdate(Conversation conversation3) {
                IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation3);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ boolean onUpdateConversation(Conversation conversation3, UpdateConversationInfo updateConversationInfo) {
                return IConversationObserver.CC.$default$onUpdateConversation(this, conversation3, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation3, int i3) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation3, i3);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation3, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation3, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation3, int i3) {
                Intrinsics.checkNotNullParameter(conversation3, "conversation");
                switchCompat.setChecked(conversation3.isFolded());
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS35S0300000_36(switchCompat, this, conversationModelImplLIZ, 6));
    }

    public void com_ss_android_ugc_aweme_im_sdk_group_view_PublicGroupMsgReminderSettingDialog__onClick$___twin___(View view) {
        Conversation conversation;
        if (view == null) {
            return;
        }
        PublicGroupMsgPartRemindController publicGroupMsgPartRemindController = this.controller;
        if (publicGroupMsgPartRemindController != null && (conversation = publicGroupMsgPartRemindController.LIZLLL) != null && conversation.isFolded() && (view.getId() == R.id.ppp || view.getId() == R.id.wc9)) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextRequireContext);
            duxAlertDialogBuilder.title(getTextById(view.getId()));
            duxAlertDialogBuilder.message("接收消息，将不再折叠群聊");
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确定", new ACListenerS258S0200000_36(this, view, 4), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new DialogInterface.OnClickListener() { // from class: X.0xkZ
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
            return;
        }
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.statusView;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showLoading();
        }
        PublicGroupMsgPartRemindController publicGroupMsgPartRemindController2 = this.controller;
        if (publicGroupMsgPartRemindController2 == null) {
            return;
        }
        publicGroupMsgPartRemindController2.LJI(view, this.enterFrom);
    }

    private final void initView(View view) {
        Conversation conversation;
        Conversation conversation2;
        String strLIZLLL;
        if (this.controller == null) {
            dismissAllowingStateLoss();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wc9);
        this.rcAllMsgLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ppp);
        this.rcPartMsgLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vfn);
        Context context = getContext();
        if (context == null) {
            context = C1740710vI2.LIZJ();
        }
        textView.setText(context.getResources().getString(R.string.__res_0x7f113b28));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vfq);
        Context context2 = getContext();
        if (context2 == null) {
            context2 = C1740710vI2.LIZJ();
        }
        textView2.setText(context2.getResources().getString(R.string.__res_0x7f114606));
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f7k);
        Context context3 = getContext();
        if (context3 == null) {
            context3 = C1740710vI2.LIZJ();
        }
        textView3.setText(context3.getResources().getString(R.string.__res_0x7f1144c5));
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_0_res_0x7f0a4ca9);
        Context context4 = getContext();
        if (context4 == null) {
            context4 = C1740710vI2.LIZJ();
        }
        textView4.setText(context4.getResources().getString(R.string.__res_0x7f1144ef));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fmg).setVisibility(8);
        PublicGroupMsgPartRemindController publicGroupMsgPartRemindController = this.controller;
        Conversation conversation3 = null;
        if (publicGroupMsgPartRemindController != null) {
            conversation = publicGroupMsgPartRemindController.LIZLLL;
        } else {
            conversation = null;
        }
        if (!GroupConfigsManager.LJJZZIII(conversation)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eem).setVisibility(8);
            View view2 = this.rcPartMsgLayout;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pgx);
        this.discardAllMsgLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjk);
        this.closeIv = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2796));
        }
        this.editIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hga);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.statusView = dmtStatusView;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        if (this.isGroupOwner) {
            ImageView imageView2 = this.editIv;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        } else {
            ImageView imageView3 = this.editIv;
            if (imageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 2797));
            }
        }
        this.partRemindSubTitleTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2u3_res_0x7f0abb5c);
        PublicGroupMsgPartRemindController publicGroupMsgPartRemindController2 = this.controller;
        if (publicGroupMsgPartRemindController2 != null) {
            conversation2 = publicGroupMsgPartRemindController2.LIZLLL;
        } else {
            conversation2 = null;
        }
        changeSelectedViewPos(conversation2);
        if (this.needFold) {
            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_0_res_0x7f0a4ca9);
            Context context5 = getContext();
            if (context5 == null) {
                context5 = C1740710vI2.LIZJ();
            }
            textView5.setText(context5.getResources().getString(R.string.__res_0x7f1144ed));
            initFoldButton(view);
        }
        PublicGroupMsgPartRemindController publicGroupMsgPartRemindController3 = this.controller;
        if (publicGroupMsgPartRemindController3 != null) {
            strLIZLLL = GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController.LIZLLL(publicGroupMsgPartRemindController3.LJFF);
        } else {
            strLIZLLL = null;
        }
        new C1854550yFe();
        PublicGroupMsgPartRemindController publicGroupMsgPartRemindController4 = this.controller;
        if (publicGroupMsgPartRemindController4 != null) {
            conversation3 = publicGroupMsgPartRemindController4.LIZLLL;
        }
        C1854550yFe.LLIILII(conversation3, strLIZLLL, this.enterFrom);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void changeSelectedViewPos(com.bytedance.im.core.model.Conversation r8) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.view.PublicGroupMsgReminderSettingDialog.changeSelectedViewPos(com.bytedance.im.core.model.Conversation):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initParams();
        initView(view);
    }

    public static void com_ss_android_ugc_aweme_im_sdk_group_view_PublicGroupMsgReminderSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PublicGroupMsgReminderSettingDialog publicGroupMsgReminderSettingDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_im_sdk_group_view_PublicGroupMsgReminderSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(publicGroupMsgReminderSettingDialog, view);
        } else {
            OperateMonitor.onClick(view, publicGroupMsgReminderSettingDialog.getClass().getName());
            com_ss_android_ugc_aweme_im_sdk_group_view_PublicGroupMsgReminderSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(publicGroupMsgReminderSettingDialog, view);
        }
    }

    public PublicGroupMsgReminderSettingDialog(Conversation conversation, Function1<? super Conversation, Unit> function1) {
        this();
        this.isGroupOwner = ConversationExtKt.LIZ(conversation);
        this.controller = new PublicGroupMsgPartRemindController(conversation, new ALambdaS920S0100000_36(this, 269), new ALambdaS920S0100000_36(this, 270));
        this.onDestroyCallback = function1;
    }

    public static void com_ss_android_ugc_aweme_im_sdk_group_view_PublicGroupMsgReminderSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PublicGroupMsgReminderSettingDialog publicGroupMsgReminderSettingDialog, View view) {
        String simpleName;
        publicGroupMsgReminderSettingDialog.com_ss_android_ugc_aweme_im_sdk_group_view_PublicGroupMsgReminderSettingDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(publicGroupMsgReminderSettingDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.v.PublicGroupMsgReminderSettingDialog", "com_ss_android_ugc_aweme_im_sdk_group_view_PublicGroupMsgReminderSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, new AbstractC1846960y3P() { // from class: X.0y3K
            @Override // X.AbstractC1846960y3P
            public final boolean LIZIZ() {
                C1846920y3L.LIZ.getClass();
                return C1847050y3Y.LIZ();
            }

            @Override // X.AbstractC1846960y3P
            public final C1846730y32 LIZ(C1846740y33 fontMode) {
                Intrinsics.checkNotNullParameter(fontMode, "fontMode");
                return C1846920y3L.LIZ.LIZ(fontMode);
            }
        })), R.layout.__res_0x7f0d18ab, viewGroup, true);
    }

    private final void buildPartRemindText(boolean z, boolean z2, boolean z3) {
        String string;
        String string2;
        StringBuilder sb = new StringBuilder();
        String string3 = null;
        if (z) {
            Context context = getContext();
            if (context != null) {
                string2 = context.getString(R.string.__res_0x7f114603);
            } else {
                string2 = null;
            }
            sb.append(string2);
            sb.append("、");
        }
        if (z2) {
            Context context2 = getContext();
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f114601);
            } else {
                string = null;
            }
            sb.append(string);
            sb.append("、");
        }
        if (sb.length() > 0) {
            String string4 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            String string5 = StringsKt__StringsKt.removeRange((CharSequence) string4, sb.length() - 1, sb.length()).toString();
            DmtTextView dmtTextView = this.partRemindSubTitleTv;
            if (dmtTextView != null) {
                Context context3 = getContext();
                if (context3 != null) {
                    string3 = context3.getString(R.string.__res_0x7f114608, string5);
                }
                dmtTextView.setText(string3);
                return;
            }
            return;
        }
        IMLog.LIZJ("the sub title length is 0");
    }
}
