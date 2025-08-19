package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send;

import X.C0XNL;
import X.C1034400cup;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1835940xld;
import X.C1835990xli;
import X.C20782516Ea;
import X.C2246001Col;
import X.C2348771Gq8;
import X.C853520XTn;
import X.InterfaceC2348781Gq9;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS552S0100000_28;
import Y.AComparatorS77S0000000_24;
import Y.ADListenerS718S0100000_36;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfPublicGroupSelectData;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.AbsChoosableBottomSheetDialog;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.GroupInfoStruct;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting.SelfFansBatchOperationDialog;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.widgets.BatchOperationChooseView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.widgets.BatchOperationEditView;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SelfFansGroupBatchSendDialog extends AbsChoosableBottomSheetDialog implements TextWatcher {
    public static final C1835990xli Companion = new Object() { // from class: X.0xli
    };
    public final FragmentActivity activity;
    public BatchSendAlertDialog alertDialog;
    public final List<GroupInfoStruct> fansGroupList;
    public Function3<? super List<? extends IMContact>, ? super List<? extends IMContact>, ? super AbsChoosableBottomSheetDialog, Unit> gotoSelectActivityListener;
    public String inputContent;
    public final int maxShow;
    public final ArrayList<C1034400cup> selectableFansGroupList;
    public Triple<? extends List<? extends IMConversation>, Integer, String> stateForRecover;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final Function3<List<? extends IMContact>, List<? extends IMContact>, AbsChoosableBottomSheetDialog, Unit> getGotoSelectActivityListener() {
        return this.gotoSelectActivityListener;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.AbsChoosableBottomSheetDialog
    public String getInputContent() {
        return this.inputContent;
    }

    public final Triple<List<IMConversation>, Integer, String> getStateForRecover() {
        return this.stateForRecover;
    }

    public final void onSelectStateChanged() {
        checkBtnState();
    }

    private final int getHeightPx() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return DimensUtilKt.dp2Px(context, 360.0f);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        BatchSendAlertDialog batchSendAlertDialog;
        this.gotoSelectActivityListener = null;
        BatchSendAlertDialog batchSendAlertDialog2 = this.alertDialog;
        if (batchSendAlertDialog2 != null && batchSendAlertDialog2.isShowing() && (batchSendAlertDialog = this.alertDialog) != null) {
            batchSendAlertDialog.dismiss();
        }
        super.dismiss();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.AbsChoosableBottomSheetDialog
    public List<IMConversation> getSelectedGroup() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1034400cup> it = this.selectableFansGroupList.iterator();
        while (it.hasNext()) {
            C1034400cup next = it.next();
            SelfFansBatchOperationDialog.Companion.getClass();
            IMConversation iMConversationLIZ = C1835940xld.LIZ(next);
            arrayList.add(iMConversationLIZ);
            if (next.LIZLLL) {
                arrayList2.add(iMConversationLIZ);
            }
        }
        return arrayList2;
    }

    public final void onMoreClick() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1034400cup> it = this.selectableFansGroupList.iterator();
        while (it.hasNext()) {
            C1034400cup next = it.next();
            SelfFansBatchOperationDialog.Companion.getClass();
            IMConversation iMConversationLIZ = C1835940xld.LIZ(next);
            arrayList.add(iMConversationLIZ);
            if (next.LIZLLL) {
                arrayList2.add(iMConversationLIZ);
            }
        }
        gotoSelectActivity(arrayList, arrayList2);
    }

    private final void checkBtnState() {
        int i;
        String str;
        ArrayList<C1034400cup> arrayList = this.selectableFansGroupList;
        boolean z = false;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            i = 0;
        } else {
            Iterator<C1034400cup> it = arrayList.iterator();
            i = 0;
            while (it.hasNext()) {
                if (it.next().LIZLLL && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        TextView textView = (TextView) findViewById(R.id.ei9);
        if (i > 0 && !TextUtils.isEmpty(this.inputContent)) {
            z = true;
        }
        textView.setEnabled(z);
        if (i != 0 && i != 1) {
            str = "分别发送";
        } else {
            str = "发送";
        }
        ((TextView) findViewById(R.id.ei9)).setText(str);
    }

    public final void doBatchSend() {
        ArrayList<C1034400cup> arrayList = this.selectableFansGroupList;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1034400cup> it = arrayList.iterator();
        while (it.hasNext()) {
            C1034400cup next = it.next();
            if (next.LIZLLL) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            final C1034400cup c1034400cup = (C1034400cup) it2.next();
            final String str = c1034400cup.LIZ;
            new C2348771Gq8(getContext(), new InterfaceC2348781Gq9() { // from class: X.0uSo
                @Override // X.InterfaceC2348781Gq9
                public final void sendMsg() {
                    String str2 = this.LIZ.inputContent;
                    Intrinsics.checkNotNull(str2);
                    ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
                    LinkedHashMap<String, Integer> linkedHashMapLJ = EmojiServiceProxy.get().LJ(str2);
                    boolean zLIZJ = EmojiServiceProxy.get().LIZJ(str2, linkedHashMapLJ);
                    String str3 = C1848800y6N.LIZ;
                    C1848800y6N.LLIIZ(str, smartAdapter.getEmojiResourceMd5(), linkedHashMapLJ, zLIZJ, "chat", "", "group", null, null);
                    TextContent textContentObtain = TextContent.obtain(str2, 700, C1717520ugd.LIZ(str, null));
                    Intrinsics.checkNotNullExpressionValue(textContentObtain, "obtain(...)");
                    C1034400cup c1034400cup2 = c1034400cup;
                    C1744080vNT.LIZ(c1034400cup2, c1034400cup2.LIZ, LinkScene.BATCH_OPERATOR);
                    C1744080vNT.LJI(c1034400cup, textContentObtain, LinkScene.BATCH_OPERATOR);
                    C532230KnK.LIZIZ(textContentObtain, str);
                    C1724620us5 c1724620us5 = new C1724620us5();
                    c1724620us5.LJIILLIIL = false;
                    C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                    HashMap map = new HashMap();
                    map.put("a:is_im_batch", ProfileManager.VERSION);
                    c1743650vMmLIZIZ.LIZ.LIZIZ = str;
                    c1743650vMmLIZIZ.LJIIJ(textContentObtain);
                    c1743650vMmLIZIZ.LJI(c1724620us5);
                    c1743650vMmLIZIZ.LIZ.LJFF = map;
                    c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0uSn
                        @Override // X.InterfaceC1709990uUU
                        public final void LIZ(Conversation conversation, Message msg) {
                            Intrinsics.checkNotNullParameter(conversation, "conversation");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                            Intrinsics.checkNotNullParameter(conversation, "conversation");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            Intrinsics.checkNotNullParameter(error, "error");
                        }

                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
                        }

                        @Override // X.InterfaceC1754480veF
                        public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
                        }

                        @Override // X.InterfaceC1709990uUU
                        public final /* synthetic */ void LJ(Conversation conversation, List list, Map map2) {
                        }
                    });
                }
            }).sendMsg();
        }
        C1745020vOz.LJIIIIZZ(getContext(), getContext().getString(R.string.__res_0x7f114964), 0, 12);
        dismiss();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.AbsChoosableBottomSheetDialog
    public int getIsAllOrNoneSelected() {
        ArrayList<C1034400cup> arrayList = this.selectableFansGroupList;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<C1034400cup> it = arrayList.iterator();
            while (it.hasNext()) {
                if (!it.next().LIZLLL) {
                    ArrayList<C1034400cup> arrayList2 = this.selectableFansGroupList;
                    if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
                        return 0;
                    }
                    Iterator<C1034400cup> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (it2.next().LIZLLL) {
                            return -1;
                        }
                    }
                    return 0;
                }
            }
        }
        return 1;
    }

    public final void showBatchSendAlertDialog() {
        ArrayList<C1034400cup> arrayList = this.selectableFansGroupList;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1034400cup> it = arrayList.iterator();
        while (it.hasNext()) {
            C1034400cup next = it.next();
            if (next.LIZLLL) {
                arrayList2.add(next);
            }
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS77S0000000_24(9));
        if (this.alertDialog == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BatchSendAlertDialog batchSendAlertDialog = new BatchSendAlertDialog(context, listSortedWith.size(), ((C1034400cup) listSortedWith.get(0)).LIZIZ);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(batchSendAlertDialog, new ADListenerS718S0100000_36(this, 9));
            batchSendAlertDialog.setOnSendClickListener(new SelfFansGroupBatchSendDialog$showBatchSendAlertDialog$2$2(this));
            this.alertDialog = batchSendAlertDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(batchSendAlertDialog);
        }
    }

    public final void setGotoSelectActivityListener(Function3<? super List<? extends IMContact>, ? super List<? extends IMContact>, ? super AbsChoosableBottomSheetDialog, Unit> function3) {
        this.gotoSelectActivityListener = function3;
    }

    public final void setStateForRecover(Triple<? extends List<? extends IMConversation>, Integer, String> triple) {
        this.stateForRecover = triple;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        if (editable != null) {
            string = editable.toString();
        } else {
            string = null;
        }
        this.inputContent = string;
        checkBtnState();
    }

    private final void recover(Triple<? extends List<? extends IMConversation>, Integer, String> triple) {
        List<? extends IMConversation> first = triple.getFirst();
        int iIntValue = triple.getSecond().intValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(first, 10));
        for (IMConversation iMConversation : first) {
            arrayList.add(new SelfPublicGroupSelectData(iMConversation.getConversationId(), iMConversation.getSelectTime()));
        }
        updateSelectedGroup(arrayList, iIntValue);
        ((BatchOperationEditView) findViewById(R.id.bqs)).setContent(triple.getThird());
    }

    public final void checkSendPolicy(Function0<Unit> function0) {
        int iLIZ = C2246001Col.LIZ();
        if (iLIZ != 10) {
            if (iLIZ != 30) {
                if (iLIZ != 40) {
                    if (iLIZ != 20) {
                        if (iLIZ == 21) {
                            SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(getContext());
                            if (sharedPrefHelperLIZIZ.LJ("im_fake_bind_phone_key", false)) {
                                function0.invoke();
                                return;
                            }
                            sharedPrefHelperLIZIZ.LJIIIZ(Boolean.TRUE, "im_fake_bind_phone_key");
                            sharedPrefHelperLIZIZ.LIZ();
                            C20782516Ea.LIZIZ(getContext(), getContext().getResources().getString(R.string.__res_0x7f113bb4), getContext().getResources().getString(R.string.__res_0x7f113bb3), new ACListenerS552S0100000_28(function0, 9), new DialogInterface.OnClickListener() { // from class: X.0xlf
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    C20782516Ea.LIZ();
                                }
                            });
                            return;
                        }
                        return;
                    }
                    C20782516Ea.LIZIZ(getContext(), getContext().getResources().getString(R.string.__res_0x7f113bb4), getContext().getResources().getString(R.string.__res_0x7f113bb3), new ACListenerS552S0100000_28(function0, 8), new DialogInterface.OnClickListener() { // from class: X.0xle
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            C20782516Ea.LIZ();
                        }
                    });
                    return;
                }
                C20782516Ea.LIZIZ(getContext(), getContext().getResources().getString(R.string.__res_0x7f113bb4), getContext().getResources().getString(R.string.__res_0x7f113bb2), new DialogInterface.OnClickListener() { // from class: X.0xlj
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                    }
                }, new DialogInterface.OnClickListener() { // from class: X.0xlh
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        C20782516Ea.LIZ();
                    }
                });
                return;
            }
            C20782516Ea.LIZIZ(getContext(), getContext().getResources().getString(R.string.__res_0x7f113bb4), getContext().getResources().getString(R.string.__res_0x7f113bb3), new ACListenerS552S0100000_28(function0, 10), new DialogInterface.OnClickListener() { // from class: X.0xlg
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C20782516Ea.LIZ();
                }
            });
            return;
        }
        function0.invoke();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            C853520XTn.LJIILL(window);
        }
        setContentView(R.layout.__res_0x7f0d17a8);
        ArrayList<C1034400cup> arrayList = this.selectableFansGroupList;
        List<GroupInfoStruct> list = this.fansGroupList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (GroupInfoStruct groupInfoStruct : list) {
            Long groupId = groupInfoStruct.getGroupId();
            String str = "";
            if (groupId == null || (string = groupId.toString()) == null) {
                string = "";
            }
            String avatar = groupInfoStruct.getAvatar();
            if (avatar == null) {
                avatar = "";
            }
            String groupName = groupInfoStruct.getGroupName();
            if (groupName != null) {
                str = groupName;
            }
            arrayList2.add(new C1034400cup(string, avatar, str));
        }
        arrayList.addAll(arrayList2);
        View viewFindViewById = getDelegate().findViewById(R.id.ehu);
        if (!(viewFindViewById instanceof FrameLayout)) {
            viewFindViewById = null;
        }
        if (viewFindViewById != null) {
            int heightPx = getHeightPx();
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setPeekHeight(heightPx);
                bottomSheetBehaviorFrom.setState(3);
            }
            viewFindViewById.setBackgroundColor(0);
        }
        View viewFindViewById2 = findViewById(R.id.kyt);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2749));
        }
        View viewFindViewById3 = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 2750));
        }
        BatchOperationChooseView batchOperationChooseView = (BatchOperationChooseView) findViewById(R.id.bqr);
        batchOperationChooseView.setOnMoreClickListener(new SelfFansGroupBatchSendDialog$onCreate$5$1(this));
        batchOperationChooseView.setOnSelectStateChangedListener(new SelfFansGroupBatchSendDialog$onCreate$5$2(this));
        batchOperationChooseView.LIZIZ(this.maxShow, this.selectableFansGroupList, false);
        BatchOperationEditView batchOperationEditView = (BatchOperationEditView) findViewById(R.id.bqs);
        batchOperationEditView.setTextWatcher(this);
        batchOperationEditView.setHint("有什么想和小伙伴说的...");
        checkBtnState();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ei9), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.SelfFansGroupBatchSendDialog.onCreate.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass7.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass7 anonymousClass7, View view) {
                String string2;
                int i;
                boolean z;
                String simpleName = null;
                if (TextUtils.isEmpty(SelfFansGroupBatchSendDialog.this.inputContent)) {
                    UIUtils.displayToast(SelfFansGroupBatchSendDialog.this.getContext(), R.string.__res_0x7f1144df);
                } else {
                    String str2 = SelfFansGroupBatchSendDialog.this.inputContent;
                    int length = 0;
                    if (str2 != null) {
                        int length2 = str2.length() - 1;
                        int i2 = 0;
                        boolean z2 = false;
                        while (i2 <= length2) {
                            if (!z2) {
                                i = i2;
                            } else {
                                i = length2;
                            }
                            if (Intrinsics.compare((int) str2.charAt(i), 32) <= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z2) {
                                if (!z) {
                                    z2 = true;
                                } else {
                                    i2++;
                                }
                            } else if (!z) {
                                break;
                            } else {
                                length2--;
                            }
                        }
                        string2 = str2.subSequence(i2, length2 + 1).toString();
                    } else {
                        string2 = null;
                    }
                    if (TextUtils.isEmpty(string2)) {
                        UIUtils.displayToast(SelfFansGroupBatchSendDialog.this.getContext(), R.string.__res_0x7f1144e0);
                    } else {
                        String str3 = SelfFansGroupBatchSendDialog.this.inputContent;
                        if (str3 != null) {
                            length = str3.length();
                        }
                        if (length > Constants.LIZIZ) {
                            UIUtils.displayToast(SelfFansGroupBatchSendDialog.this.getContext(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11442a));
                        } else {
                            SelfFansGroupBatchSendDialog selfFansGroupBatchSendDialog = SelfFansGroupBatchSendDialog.this;
                            selfFansGroupBatchSendDialog.checkSendPolicy(new ALambdaS835S0100000_4(selfFansGroupBatchSendDialog, 339));
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass7.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.bat3.sen4.SelfFansGroupBatchSendDialog$onCreate$7", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_batchoperation_send_SelfFansGroupBatchSendDialog$onCreate$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Triple<? extends List<? extends IMConversation>, Integer, String> triple = this.stateForRecover;
        if (triple != null) {
            recover(triple);
        }
    }

    private final void gotoSelectActivity(List<? extends IMContact> list, List<? extends IMContact> list2) {
        Function3<? super List<? extends IMContact>, ? super List<? extends IMContact>, ? super AbsChoosableBottomSheetDialog, Unit> function3 = this.gotoSelectActivityListener;
        if (function3 != null) {
            function3.invoke(list, list2, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfFansGroupBatchSendDialog(FragmentActivity activity, List<GroupInfoStruct> fansGroupList) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fansGroupList, "fansGroupList");
        this.activity = activity;
        this.fansGroupList = fansGroupList;
        this.selectableFansGroupList = new ArrayList<>();
        this.maxShow = 15;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.AbsChoosableBottomSheetDialog
    public void updateSelectedGroup(List<SelfPublicGroupSelectData> selected, int i) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        ((BatchOperationChooseView) findViewById(R.id.bqr)).LIZJ(selected);
    }
}
