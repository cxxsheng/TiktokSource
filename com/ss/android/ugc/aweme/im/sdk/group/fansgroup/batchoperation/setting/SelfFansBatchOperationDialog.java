package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.setting;

import X.C1034400cup;
import X.C1831510xeU;
import X.C1835620xl7;
import X.C1835940xld;
import X.C1854550yFe;
import X.C853520XTn;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS718S0100000_36;
import android.content.Context;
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
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.abtest.IMGroupChatConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfPublicGroupSelectData;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.AbsChoosableBottomSheetDialog;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.BatchSetResultResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.GroupInfoStruct;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.SelfFansBatchOperationApi;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.widgets.BatchOperationChooseView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.widgets.BatchOperationEditView;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class SelfFansBatchOperationDialog extends AbsChoosableBottomSheetDialog implements TextWatcher {
    public static final C1835940xld Companion = new C1835940xld();
    public final FragmentActivity activity;
    public CommitAlertDialog alertDialog;
    public final List<GroupInfoStruct> fansGroupList;
    public Function3<? super List<? extends IMContact>, ? super List<? extends IMContact>, ? super AbsChoosableBottomSheetDialog, Unit> gotoSelectActivityListener;
    public String inputContent;
    public final int maxShow;
    public final ArrayList<C1034400cup> selectableFansGroupList;
    public Triple<? extends List<? extends IMConversation>, Integer, String> stateForRecover;
    public String title;
    public final BatchOperationType type;

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final void commitByType() {
        showCommitAlert();
    }

    public final BatchOperationType getBatchOperateType() {
        return this.type;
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

    public final BatchOperationType getType() {
        return this.type;
    }

    public final void onSelectStateChanged() {
        checkBtnState();
    }

    private final int getHeightPx() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return DimensUtilKt.dp2Px(context, 434.0f);
    }

    private final String getAlertRightBtnDesc() {
        if (C1835620xl7.LIZ[this.type.ordinal()] != 1 || !inputContentIsEmpty()) {
            return "设置";
        }
        return "清空";
    }

    private final String getAlertTitle() {
        int i = C1835620xl7.LIZ[this.type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return "群简介批量设置";
            }
            throw new NoWhenBranchMatchedException();
        }
        return "群公告批量设置";
    }

    private final boolean inputContentIsEmpty() {
        String str = this.inputContent;
        if (str != null && !TextUtils.isEmpty(StringsKt__StringsKt.trim((CharSequence) String.valueOf(str)).toString())) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        CommitAlertDialog commitAlertDialog;
        this.gotoSelectActivityListener = null;
        CommitAlertDialog commitAlertDialog2 = this.alertDialog;
        if (commitAlertDialog2 != null && commitAlertDialog2.isShowing() && (commitAlertDialog = this.alertDialog) != null) {
            commitAlertDialog.dismiss();
        }
        super.dismiss();
    }

    private final void checkBtnState() {
        TextView textView = (TextView) findViewById(R.id.ei9);
        ArrayList<C1034400cup> arrayList = this.selectableFansGroupList;
        boolean z = false;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<C1034400cup> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().LIZLLL) {
                    z = true;
                    break;
                }
            }
        }
        textView.setEnabled(z);
    }

    private final void doLogGroupManageBatchSetting() {
        int i = C1835620xl7.LIZ[this.type.ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            C1854550yFe.LJJJJI(-1, "", "", "my_fans_group_page", "");
        } else {
            new C1854550yFe();
            String str = this.inputContent;
            if (str != null && str.length() != 0) {
                z = false;
            }
            C1854550yFe.LJIIJ("", "my_fans_group_page", z);
        }
    }

    private final String getAlertDesc() {
        int i = C1835620xl7.LIZ[this.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "";
            }
            return "即将批量同步设置群简介到选中的公开群，是否设置";
        }
        if (inputContentIsEmpty()) {
            return "将清空所选公开群的群公告，是否清空";
        }
        return "将会提醒所选公开群的全部群成员查看新公告，是否设置";
    }

    private final void showCommitAlert() {
        String alertDesc = getAlertDesc();
        String alertRightBtnDesc = getAlertRightBtnDesc();
        String alertTitle = getAlertTitle();
        if (this.alertDialog == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CommitAlertDialog commitAlertDialog = new CommitAlertDialog(context, alertTitle, alertDesc, alertRightBtnDesc);
            commitAlertDialog.setOnConfirmClickListener(new SelfFansBatchOperationDialog$showCommitAlert$1$1(this));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(commitAlertDialog, new ADListenerS718S0100000_36(this, 10));
            this.alertDialog = commitAlertDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commitAlertDialog);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.AbsChoosableBottomSheetDialog
    public List<IMConversation> getSelectedGroup() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1034400cup> it = this.selectableFansGroupList.iterator();
        while (it.hasNext()) {
            C1034400cup next = it.next();
            Companion.getClass();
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
            Companion.getClass();
            IMConversation iMConversationLIZ = C1835940xld.LIZ(next);
            arrayList.add(iMConversationLIZ);
            if (next.LIZLLL) {
                arrayList2.add(iMConversationLIZ);
            }
        }
        gotoSelectActivity(arrayList, arrayList2);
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

    public final void doCommit() {
        String str = this.inputContent;
        BatchOperationType batchOperationType = this.type;
        if ((batchOperationType == BatchOperationType.Announcement || batchOperationType == BatchOperationType.GroupDesc) && inputContentIsEmpty()) {
            str = "";
        }
        doLogGroupManageBatchSetting();
        ArrayList<C1034400cup> arrayList = this.selectableFansGroupList;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1034400cup> it = arrayList.iterator();
        while (it.hasNext()) {
            C1034400cup next = it.next();
            if (next.LIZLLL) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(StringsKt__StringNumberConversionsKt.toLongOrNull(((C1034400cup) it2.next()).LIZ));
        }
        SelfFansBatchOperationApi.LIZ.getClass();
        SelfFansBatchOperationApi value = SelfFansBatchOperationApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Observable<BatchSetResultResponse> observableBatchSet = value.batchSet(GsonUtil.LJIIJJI(arrayList3), this.type.getValue(), str);
        final Context context = getContext();
        C1831510xeU.LIZJ(observableBatchSet, new ApiObserver<BatchSetResultResponse>(context) { // from class: X.0Vq5
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZIZ(ApiObserver.ErrorType errorType) {
                C1745020vOz.LJIIIIZZ(this.d.getContext(), "网络加载失败，请稍后重试", 0, 12);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(BatchSetResultResponse batchSetResultResponse) {
                boolean z;
                String str2;
                String str3;
                BatchSetResultResponse batchSetResultResponse2 = batchSetResultResponse;
                if (batchSetResultResponse2 != null && batchSetResultResponse2.status_code == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C1745020vOz.LJII(this.d.getContext(), R.string.__res_0x7f113b3a, 0, 12);
                    this.d.dismiss();
                    return;
                }
                Context context2 = this.d.getContext();
                if (batchSetResultResponse2 != null && (str3 = batchSetResultResponse2.status_msg) != null && str3.length() != 0) {
                    Intrinsics.checkNotNull(batchSetResultResponse2);
                    str2 = batchSetResultResponse2.status_msg;
                } else {
                    str2 = "设置失败，请稍后再试";
                }
                C1745020vOz.LJIIIIZZ(context2, str2, 0, 12);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                ApiException apiException;
                boolean z;
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                if (e instanceof ApiServerException) {
                    apiException = (ApiException) e;
                } else {
                    apiException = null;
                }
                if (apiException != null && apiException.getErrorCode() == 7841) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C1745020vOz.LJIIIIZZ(this.d.getContext(), ((ApiServerException) e).getErrorMsg(), 0, 12);
                } else {
                    C1745020vOz.LJIIIIZZ(this.d.getContext(), "网络加载失败，请稍后重试", 0, 12);
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                FragmentActivity fragmentActivity;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                super(fragmentActivity);
            }
        }, null);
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            C853520XTn.LJIILL(window);
        }
        setContentView(R.layout.__res_0x7f0d17a7);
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
        String str2 = null;
        if ((viewFindViewById instanceof FrameLayout) && viewFindViewById != null) {
            int heightPx = getHeightPx();
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            viewFindViewById.setBackgroundColor(0);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setPeekHeight(heightPx);
                bottomSheetBehaviorFrom.setState(3);
            }
        }
        View viewFindViewById2 = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2756));
        }
        BatchOperationChooseView batchOperationChooseView = (BatchOperationChooseView) findViewById(R.id.bqr);
        batchOperationChooseView.setOnMoreClickListener(new SelfFansBatchOperationDialog$onCreate$4$1(this));
        batchOperationChooseView.setOnSelectStateChangedListener(new SelfFansBatchOperationDialog$onCreate$4$2(this));
        batchOperationChooseView.LIZIZ(this.maxShow, this.selectableFansGroupList, true);
        checkBtnState();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.kyt), new ACListenerS40S0100000_2(this, 2757));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ei9), new ACListenerS40S0100000_2(this, 2758));
        ((BatchOperationEditView) findViewById(R.id.bqs)).setTextWatcher(this);
        int i = C1835620xl7.LIZ[this.type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.title = "公开群简介设置";
                ((BatchOperationEditView) findViewById(R.id.bqs)).setMaxInputLength(IMGroupChatConfigSetting.LIZ().getGroupDesCountLimit());
                ((BatchOperationEditView) findViewById(R.id.bqs)).setHint("填写群简介，让小伙伴更了解你的群聊");
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            this.title = "公开群公告设置";
            ((BatchOperationEditView) findViewById(R.id.bqs)).setMaxInputLength(IMGroupChatConfigSetting.LIZ().getGroupAnnouncementCountLimit());
            ((BatchOperationEditView) findViewById(R.id.bqs)).setHint("填写群公告，让更多小伙伴看到这条消息");
        }
        TextView textView = (TextView) findViewById(R.id._0mf_res_0x7f0aad5b);
        String str3 = this.title;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
        } else {
            str2 = str3;
        }
        textView.setText(str2);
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

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.AbsChoosableBottomSheetDialog
    public void updateSelectedGroup(List<SelfPublicGroupSelectData> selected, int i) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        ((BatchOperationChooseView) findViewById(R.id.bqr)).LIZJ(selected);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfFansBatchOperationDialog(FragmentActivity activity, List<GroupInfoStruct> fansGroupList, BatchOperationType type) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fansGroupList, "fansGroupList");
        Intrinsics.checkNotNullParameter(type, "type");
        this.activity = activity;
        this.fansGroupList = fansGroupList;
        this.type = type;
        this.maxShow = 15;
        this.selectableFansGroupList = new ArrayList<>();
    }
}
