package com.ss.android.ugc.aweme.im.sdk.group.view;

import X.AbstractC1754990vf4;
import X.C0XNL;
import X.C1434605cj;
import X.C1754270vdu;
import X.C1754300vdx;
import X.C1754620veT;
import X.C1835290xka;
import X.C1835300xkb;
import X.C1837890xom;
import X.C1837900xon;
import X.C1846930y3M;
import X.C1854550yFe;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IMessageListService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImFoldedBoxExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class GroupMsgReinderSettingNewStyleDialog extends BottomSheetDialogFragment implements View.OnClickListener {
    public static final C1835290xka Companion = new Object() { // from class: X.0xka
    };
    public ImageView closeIv;
    public GroupMsgPartRemindController controller;
    public View discardAllMsgLayout;
    public ImageView editIv;
    public String enterFrom;
    public boolean isGroupOwner;
    public View moveToBoxLayout;
    public Function1<? super Conversation, Unit> onDestroyCallback;
    public DmtTextView partRemindSubTitleTv;
    public View rcAllMsgLayout;
    public View rcPartMsgLayout;
    public DmtStatusView statusView;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_im_sdk_group_view_GroupMsgReinderSettingNewStyleDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public GroupMsgReinderSettingNewStyleDialog() {
    }

    private final void initParams() {
        String str;
        Bundle arguments = getArguments();
        Object obj = null;
        if (arguments != null) {
            obj = arguments.get("enter_from");
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        this.enterFrom = str;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Conversation conversation;
        super.onDestroy();
        GroupMsgPartRemindController groupMsgPartRemindController = this.controller;
        if (groupMsgPartRemindController != null && (conversation = groupMsgPartRemindController.LIZLLL) != null) {
            Function1<? super Conversation, Unit> function1 = this.onDestroyCallback;
            if (function1 != null) {
                function1.invoke(conversation);
            }
            C1754300vdx.LIZ(conversation);
        }
    }

    private final void handleMovetoBox() {
        GroupMsgPartRemindController groupMsgPartRemindController = this.controller;
        Conversation conversation = null;
        if (groupMsgPartRemindController != null && groupMsgPartRemindController.LIZLLL != null) {
            if (groupMsgPartRemindController != null) {
                conversation = groupMsgPartRemindController.LIZLLL;
            }
            Intrinsics.checkNotNull(conversation);
            if (ABImFoldedBoxExp.enableGroupType(conversation)) {
                View view = this.moveToBoxLayout;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.moveToBoxLayout;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, this);
                }
            }
        }
    }

    public static class GroupMsgPartRemindController {
        public final Function1<Conversation, Unit> LIZ;
        public final Function1<IMError, Unit> LIZIZ;
        public List<C1434605cj> LIZJ;
        public Conversation LIZLLL;
        public AbstractC1754990vf4 LJ;
        public int LJFF;

        public static String LIZLLL(int i) {
            return i == R.id.wc9 ? "all" : i == R.id.pgx ? "reject" : i == R.id.ppp ? "essential" : i == R.id.pl__res_0x7f0a67ff ? "fold" : "unknown";
        }

        public final Pair<Boolean, List<Boolean>> LJ() {
            boolean z;
            boolean z2;
            boolean z3;
            List<C1434605cj> list = this.LIZJ;
            if (list != null) {
                z = false;
                z2 = false;
                z3 = false;
                for (C1434605cj c1434605cj : list) {
                    if (Intrinsics.areEqual(c1434605cj.LIZIZ, ProfileManager.VERSION)) {
                        String str = c1434605cj.LIZ;
                        if (Intrinsics.areEqual(str, "mentioned_by_user")) {
                            z = true;
                            z2 = true;
                        } else if (Intrinsics.areEqual(str, "send_by_group_owner")) {
                            z = true;
                            z3 = true;
                        } else {
                            z = true;
                        }
                    }
                }
            } else {
                z = false;
                z2 = false;
                z3 = false;
            }
            return new Pair<>(Boolean.valueOf(z), CollectionsKt__CollectionsKt.mutableListOf(Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.FALSE));
        }

        public final void LJFF(List<C1434605cj> list, Function1<? super Conversation, Unit> function1) {
            String strLIZJ;
            this.LIZJ = list;
            IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
            AbstractC1754990vf4 abstractC1754990vf4 = this.LJ;
            if (abstractC1754990vf4 != null) {
                strLIZJ = abstractC1754990vf4.LIZJ();
            } else {
                strLIZJ = null;
            }
            iMessageListServiceLJI.LJIJ(strLIZJ, true);
            Conversation conversation = this.LIZLLL;
            if (conversation != null && !conversation.isMute()) {
                LIZ(new ALambdaS509S0200000_36(this, (GroupMsgPartRemindController) function1, (Function1<? super Conversation, Unit>) 43), new ALambdaS920S0100000_36(this, 259), true);
            } else {
                LIZIZ(this.LIZJ, ProfileManager.VERSION, new ALambdaS509S0200000_36(this, (GroupMsgPartRemindController) function1, (Function1<? super Conversation, Unit>) 44), new ALambdaS920S0100000_36(this, 260));
            }
        }

        public void LJI(View v, String str) {
            String strLIZJ;
            AbstractC1754990vf4 abstractC1754990vf4;
            Conversation conversationLIZIZ;
            String strLIZJ2;
            Intrinsics.checkNotNullParameter(v, "v");
            String strLIZLLL = LIZLLL(v.getId());
            new C1854550yFe();
            C1854550yFe.LLIIL(this.LIZLLL, strLIZLLL, str, false);
            if (this.LJFF == v.getId()) {
                this.LIZ.invoke(this.LIZLLL);
                return;
            }
            int id = v.getId();
            String str2 = "";
            String conversationId = null;
            if (id == R.id.wc9) {
                IMessageListService iMessageListServiceLJI = C1754270vdu.LJI();
                AbstractC1754990vf4 abstractC1754990vf42 = this.LJ;
                if (abstractC1754990vf42 != null) {
                    conversationId = abstractC1754990vf42.LIZJ();
                }
                iMessageListServiceLJI.LJIJ(conversationId, true);
                LIZ(new ALambdaS920S0100000_36(this, 261), new ALambdaS920S0100000_36(this, 262), false);
            } else if (id == R.id.pgx) {
                Conversation conversation = this.LIZLLL;
                if (conversation != null && !conversation.isMute()) {
                    LIZ(new ALambdaS920S0100000_36(this, 265), new ALambdaS920S0100000_36(this, 266), true);
                } else {
                    IMessageListService iMessageListServiceLJI2 = C1754270vdu.LJI();
                    Conversation conversation2 = this.LIZLLL;
                    if (conversation2 != null) {
                        conversationId = conversation2.getConversationId();
                    }
                    iMessageListServiceLJI2.LJIJ(conversationId, true);
                    LIZIZ(this.LIZJ, "0", new ALambdaS920S0100000_36(this, 267), new ALambdaS920S0100000_36(this, 268));
                }
            } else if (id == R.id.ppp) {
                LJFF(this.LIZJ, null);
            } else if (id == R.id.pl__res_0x7f0a67ff) {
                C1837900xon c1837900xonLIZ = C1837890xom.LIZ();
                AbstractC1754990vf4 abstractC1754990vf43 = this.LJ;
                if (abstractC1754990vf43 == null || (strLIZJ = abstractC1754990vf43.LIZJ()) == null) {
                    strLIZJ = "";
                }
                c1837900xonLIZ.LIZ(strLIZJ, new IRequestListener<Conversation>() { // from class: X.0xkd
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        this.a.LIZIZ.invoke(iMError);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation3) {
                        this.a.LIZ.invoke(conversation3);
                    }
                });
            }
            if (v.getId() != R.id.pl__res_0x7f0a67ff && (abstractC1754990vf4 = this.LJ) != null && (conversationLIZIZ = abstractC1754990vf4.LIZIZ()) != null && conversationLIZIZ.isFolded()) {
                C1837900xon c1837900xonLIZ2 = C1837890xom.LIZ();
                AbstractC1754990vf4 abstractC1754990vf44 = this.LJ;
                if (abstractC1754990vf44 != null && (strLIZJ2 = abstractC1754990vf44.LIZJ()) != null) {
                    str2 = strLIZJ2;
                }
                c1837900xonLIZ2.LIZIZ(str2, new IRequestListener<Conversation>() { // from class: X.0xkc
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMLog.LIZJ(String.valueOf(iMError));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation3) {
                        this.a.LIZ.invoke(conversation3);
                    }
                });
            }
        }

        public final void LIZ(final Function1 successCallback, final Function1 errorCallback, boolean z) {
            Intrinsics.checkNotNullParameter(successCallback, "successCallback");
            Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
            AbstractC1754990vf4 abstractC1754990vf4 = this.LJ;
            if (abstractC1754990vf4 != null) {
                abstractC1754990vf4.LJ(z, new IRequestListener<Conversation>() { // from class: X.0Ehy
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        successCallback.invoke(conversation);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        IMLog.LIZJ("the mute status fail ");
                        errorCallback.invoke(iMError);
                    }
                });
            }
        }

        public final void LIZJ(List<C1434605cj> list, final Function1<? super Conversation, Unit> successCallback, final Function1<? super IMError, Unit> errorCallback) {
            Conversation conversation;
            Intrinsics.checkNotNullParameter(successCallback, "successCallback");
            Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
            if (list != null && (conversation = this.LIZLLL) != null) {
                ConversationExtKt.LJFF(list, conversation, new IRequestListener<Conversation>() { // from class: X.0Ji5
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation2) {
                        successCallback.invoke(conversation2);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        errorCallback.invoke(iMError);
                        IMLog.LIZJ("the changePartMsgReminderSetting fail");
                    }
                });
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public GroupMsgPartRemindController(Conversation conversation, Function1<? super Conversation, Unit> conversationChangeCallback, Function1<? super IMError, Unit> errorCallbackView) {
            List<C1434605cj> listLJJLIL;
            String conversationId;
            List<C1434605cj> mutableList;
            Intrinsics.checkNotNullParameter(conversationChangeCallback, "conversationChangeCallback");
            Intrinsics.checkNotNullParameter(errorCallbackView, "errorCallbackView");
            this.LIZ = conversationChangeCallback;
            this.LIZIZ = errorCallbackView;
            this.LJFF = -1;
            this.LIZLLL = conversation;
            ConversationModelImpl conversationModelImplLIZ = null;
            if (ConversationExtKt.LIZ(conversation)) {
                Conversation conversation2 = this.LIZLLL;
                if (conversation2 != null) {
                    List<C1434605cj> listLJJLIL2 = ConversationExtKt.LJJLIL(conversation2);
                    ArrayList arrayList = new ArrayList();
                    for (C1434605cj c1434605cj : listLJJLIL2) {
                        if (Intrinsics.areEqual(c1434605cj.LIZ, "mentioned_by_user")) {
                            arrayList.add(c1434605cj);
                        }
                    }
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                } else {
                    mutableList = null;
                }
                this.LIZJ = mutableList;
            } else {
                Conversation conversation3 = this.LIZLLL;
                if (conversation3 != null) {
                    listLJJLIL = ConversationExtKt.LJJLIL(conversation3);
                } else {
                    listLJJLIL = null;
                }
                this.LIZJ = listLJJLIL;
            }
            Conversation conversation4 = this.LIZLLL;
            if (conversation4 != null && (conversationId = conversation4.getConversationId()) != null) {
                conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
            }
            this.LJ = conversationModelImplLIZ;
        }

        public final void LIZIZ(List<C1434605cj> list, String status, Function1<? super Conversation, Unit> successCallback, Function1<? super IMError, Unit> errorCallback) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(successCallback, "successCallback");
            Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
            if (list != null) {
                for (C1434605cj c1434605cj : list) {
                    c1434605cj.getClass();
                    c1434605cj.LIZIZ = status;
                }
                LIZJ(list, new ALambdaS896S0100000_12((Function1) successCallback, (Function1<? super Long, Unit>) 434), new ALambdaS896S0100000_12((Function1) errorCallback, (Function1<? super Long, Unit>) 435));
            }
        }
    }

    @JvmStatic
    public static final String getSelectTypeFromConversation(Conversation conversation) {
        Companion.getClass();
        return C1835300xkb.LIZ(conversation);
    }

    public void com_ss_android_ugc_aweme_im_sdk_group_view_GroupMsgReinderSettingNewStyleDialog__onClick$___twin___(View view) {
        if (view == null) {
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
        GroupMsgPartRemindController groupMsgPartRemindController = this.controller;
        if (groupMsgPartRemindController != null) {
            groupMsgPartRemindController.LJI(view, this.enterFrom);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new InnerDialog(this, context, getTheme());
    }

    /* loaded from: classes23.dex */
    public final class InnerDialog extends BottomSheetDialog {
        public final /* synthetic */ GroupMsgReinderSettingNewStyleDialog this$0;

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
        public InnerDialog(GroupMsgReinderSettingNewStyleDialog groupMsgReinderSettingNewStyleDialog, Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = groupMsgReinderSettingNewStyleDialog;
        }
    }

    private final void initView(View view) {
        Conversation conversation;
        Conversation conversation2;
        String strLIZLLL;
        View view2;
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
        GroupMsgPartRemindController groupMsgPartRemindController = this.controller;
        Conversation conversation3 = null;
        if (groupMsgPartRemindController != null) {
            conversation = groupMsgPartRemindController.LIZLLL;
        } else {
            conversation = null;
        }
        if (!GroupConfigsManager.LJJZZIII(conversation) && (view2 = this.rcPartMsgLayout) != null) {
            view2.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pgx);
        this.discardAllMsgLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this);
        }
        this.moveToBoxLayout = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pl__res_0x7f0a67ff);
        handleMovetoBox();
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjk);
        this.closeIv = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2789));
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 2790));
            }
        }
        this.partRemindSubTitleTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2u3_res_0x7f0abb5c);
        GroupMsgPartRemindController groupMsgPartRemindController2 = this.controller;
        if (groupMsgPartRemindController2 != null) {
            conversation2 = groupMsgPartRemindController2.LIZLLL;
        } else {
            conversation2 = null;
        }
        changeSelectedViewPos(conversation2);
        GroupMsgPartRemindController groupMsgPartRemindController3 = this.controller;
        if (groupMsgPartRemindController3 != null) {
            strLIZLLL = GroupMsgPartRemindController.LIZLLL(groupMsgPartRemindController3.LJFF);
        } else {
            strLIZLLL = null;
        }
        new C1854550yFe();
        GroupMsgPartRemindController groupMsgPartRemindController4 = this.controller;
        if (groupMsgPartRemindController4 != null) {
            conversation3 = groupMsgPartRemindController4.LIZLLL;
        }
        C1854550yFe.LLIILII(conversation3, strLIZLLL, this.enterFrom);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void changeSelectedViewPos(com.bytedance.im.core.model.Conversation r8) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.view.GroupMsgReinderSettingNewStyleDialog.changeSelectedViewPos(com.bytedance.im.core.model.Conversation):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initParams();
        initView(view);
    }

    public static void com_ss_android_ugc_aweme_im_sdk_group_view_GroupMsgReinderSettingNewStyleDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(GroupMsgReinderSettingNewStyleDialog groupMsgReinderSettingNewStyleDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_im_sdk_group_view_GroupMsgReinderSettingNewStyleDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(groupMsgReinderSettingNewStyleDialog, view);
        } else {
            OperateMonitor.onClick(view, groupMsgReinderSettingNewStyleDialog.getClass().getName());
            com_ss_android_ugc_aweme_im_sdk_group_view_GroupMsgReinderSettingNewStyleDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(groupMsgReinderSettingNewStyleDialog, view);
        }
    }

    public GroupMsgReinderSettingNewStyleDialog(Conversation conversation, Function1<? super Conversation, Unit> function1) {
        this();
        this.isGroupOwner = ConversationExtKt.LIZ(conversation);
        this.controller = new GroupMsgPartRemindController(conversation, new ALambdaS920S0100000_36(this, 253), new ALambdaS920S0100000_36(this, 254));
        this.onDestroyCallback = function1;
    }

    public static void com_ss_android_ugc_aweme_im_sdk_group_view_GroupMsgReinderSettingNewStyleDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(GroupMsgReinderSettingNewStyleDialog groupMsgReinderSettingNewStyleDialog, View view) {
        String simpleName;
        groupMsgReinderSettingNewStyleDialog.com_ss_android_ugc_aweme_im_sdk_group_view_GroupMsgReinderSettingNewStyleDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(groupMsgReinderSettingNewStyleDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.v.GroupMsgReinderSettingNewStyleDialog", "com_ss_android_ugc_aweme_im_sdk_group_view_GroupMsgReinderSettingNewStyleDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846930y3M.LIZ)), R.layout.__res_0x7f0d18ab, viewGroup, true);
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
                    string3 = context3.getString(R.string.__res_0x7f114607, string5);
                }
                dmtTextView.setText(string3);
                return;
            }
            return;
        }
        IMLog.LIZJ("the sub title length is 0");
    }

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, Conversation conversation, String enterFrom, String selectTypeMob, Function1<? super Conversation, Unit> function1) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(selectTypeMob, "selectTypeMob");
        if (fragmentManager != null) {
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("GroupMsgReminderSettingDialog");
            if (!(fragmentFindFragmentByTag instanceof GroupMsgReinderSettingNewStyleDialog) || fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = new GroupMsgReinderSettingNewStyleDialog(conversation, function1);
            }
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", enterFrom);
            fragmentFindFragmentByTag.setArguments(bundle);
            if (!fragmentFindFragmentByTag.isAdded()) {
                if (TextUtils.isEmpty(selectTypeMob)) {
                    selectTypeMob = C1835300xkb.LIZ(conversation);
                }
                C1854550yFe.LJ(conversation, enterFrom, selectTypeMob);
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(fragmentFindFragmentByTag, "GroupMsgReminderSettingDialog");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }
}
