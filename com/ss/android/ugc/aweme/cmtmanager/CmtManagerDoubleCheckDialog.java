package com.ss.android.ugc.aweme.cmtmanager;

import X.C1046170dDo;
import X.C1046200dDr;
import X.C1047930dGe;
import X.C832230We2;
import X.C832260We5;
import X.C832270We6;
import android.content.Context;
import android.content.DialogInterface;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentLargeFontFitPhaseThreeExp;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.DoubleCheckDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS600S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CmtManagerDoubleCheckDialog extends DoubleCheckDialog {
    public static final C1046200dDr Companion = new Object() { // from class: X.0dDr
    };
    public final CmtModel model;

    public final CmtModel getModel() {
        return this.model;
    }

    public final DoubleCheckDialog getDialog() {
        boolean z;
        CmtModel cmtModel = this.model;
        if (cmtModel != null && cmtModel.dl1() == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C832270We6.LIZ(new ALambdaS908S0100000_24(this, 118)));
        if (z2) {
            arrayList.add(C832270We6.LIZ(new ALambdaS908S0100000_24(this, 119)));
        }
        arrayList.add(C832270We6.LIZ(new ALambdaS908S0100000_24(this, 120)));
        if (z2) {
            arrayList.add(C832270We6.LIZ(new ALambdaS908S0100000_24(this, BuildConfig.VERSION_CODE)));
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DoubleCheckDialog doubleCheckDialog = new DoubleCheckDialog(context);
        doubleCheckDialog.bindView(arrayList, new ALambdaS497S0200000_24(this, doubleCheckDialog, 17));
        return doubleCheckDialog;
    }

    public final void buildLargeFontModeConfig(C832260We5 c832260We5) {
        if (CommentLargeFontFitPhaseThreeExp.LIZ()) {
            c832260We5.LIZLLL = Float.valueOf(RangesKt___RangesKt.coerceAtMost(LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT), 1.3f) * 15.0f);
            float f = 16;
            c832260We5.LJ = new C832230We2(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 5);
        }
    }

    public final void handleAction(View view) {
        int iIntValue;
        String groupId;
        Integer numValueOf;
        Integer numValueOf2;
        String strAl1;
        Integer numValueOf3;
        String strEl1;
        String str;
        String str2;
        VideoCommentPageParam videoCommentPageParam;
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        int iIntValue2;
        String groupId2;
        Integer numValueOf4;
        Integer numValueOf5;
        String strAl12;
        String str3;
        String str4;
        VideoCommentPageParam videoCommentPageParam2;
        C1046170dDo c1046170dDo2;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value2;
        C1046170dDo c1046170dDo3;
        MutableLiveData<Integer> mutableLiveData3;
        Object tag = view.getTag();
        if (Intrinsics.areEqual(tag, "reply")) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0dDp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1046170dDo c1046170dDo4;
                    MutableLiveData<CommentMobParameters> mutableLiveData4;
                    CmtModel model = this.a.getModel();
                    if (model != null && (c1046170dDo4 = model.a) != null && (mutableLiveData4 = c1046170dDo4.LIZLLL) != null) {
                        mutableLiveData4.setValue(new CommentMobParameters(new C1053310dPK()));
                    }
                }
            }, 100L);
            return;
        }
        if (Intrinsics.areEqual(tag, "report")) {
            CmtModel cmtModel = this.model;
            if (cmtModel == null || (c1046170dDo3 = cmtModel.a) == null || (mutableLiveData3 = c1046170dDo3.LJI) == null) {
                return;
            }
            mutableLiveData3.setValue(Integer.valueOf(view.getId()));
            return;
        }
        if (Intrinsics.areEqual(tag, "delete")) {
            CmtModel cmtModel2 = this.model;
            if (cmtModel2 != null && (c1046170dDo2 = cmtModel2.a) != null && (mutableLiveData2 = c1046170dDo2.LJIIJJI) != null && (value2 = mutableLiveData2.getValue()) != null) {
                iIntValue2 = value2.intValue();
            } else {
                iIntValue2 = 0;
            }
            CmtModel cmtModel3 = this.model;
            User curUser = AccountProxyService.userService().getCurUser();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (cmtModel3 != null && (videoCommentPageParam2 = cmtModel3.h) != null) {
                groupId2 = videoCommentPageParam2.getGroupId();
            } else {
                groupId2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", groupId2);
            if (curUser != null) {
                numValueOf4 = Integer.valueOf(curUser.getFollowerCount());
            } else {
                numValueOf4 = null;
            }
            eventMapBuilderNewBuilder.appendParam("fans_num", numValueOf4);
            if (cmtModel3 != null) {
                numValueOf5 = Integer.valueOf(cmtModel3.n.size());
            } else {
                numValueOf5 = null;
            }
            eventMapBuilderNewBuilder.appendParam("multi_comment_cnt", numValueOf5);
            if (cmtModel3 != null) {
                strAl12 = cmtModel3.al1();
            } else {
                strAl12 = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("multi_comment_id", strAl12);
            eventMapBuilderNewBuilder.appendParamIfNotNull("filter_choice", C1047930dGe.LIZ(cmtModel3));
            if (cmtModel3 != null) {
                str3 = cmtModel3.f8937m;
            } else {
                str3 = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(str3)) {
                if (cmtModel3 != null) {
                    str4 = cmtModel3.f8937m;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("search_query", str4);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_cmt_delete", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "sendCmtManagerMultiDelete", "(Lcom/ss/android/ugc/aweme/cmtmanager/qmodel/CmtModel;)V", ProfileManager.VERSION);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.message(view.getContext().getString(R.string.__res_0x7f1109f2, Integer.valueOf(iIntValue2)));
            duxAlertDialogBuilder.title(view.getContext().getString(R.string.__res_0x7f1109f3));
            String string = view.getContext().getString(R.string.__res_0x7f1109e6);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            String string2 = view.getContext().getString(R.string.__res_0x7f1109e7);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            duxAlertDialogBuilder.positiveButton(string2, new ALambdaS600S0200000_24(this, view, 0));
            duxAlertDialogBuilder.show();
            return;
        }
        if (!Intrinsics.areEqual(tag, "delete_and_block")) {
            return;
        }
        CmtModel cmtModel4 = this.model;
        if (cmtModel4 != null && (c1046170dDo = cmtModel4.a) != null && (mutableLiveData = c1046170dDo.LJIIJJI) != null && (value = mutableLiveData.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        CmtModel cmtModel5 = this.model;
        User curUser2 = AccountProxyService.userService().getCurUser();
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (cmtModel5 != null && (videoCommentPageParam = cmtModel5.h) != null) {
            groupId = videoCommentPageParam.getGroupId();
        } else {
            groupId = null;
        }
        eventMapBuilderNewBuilder2.appendParam("group_id", groupId);
        if (curUser2 != null) {
            numValueOf = Integer.valueOf(curUser2.getFollowerCount());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder2.appendParam("fans_num", numValueOf);
        if (cmtModel5 != null) {
            numValueOf2 = Integer.valueOf(cmtModel5.n.size());
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderNewBuilder2.appendParam("multi_comment_cnt", numValueOf2);
        if (cmtModel5 != null) {
            strAl1 = cmtModel5.al1();
        } else {
            strAl1 = null;
        }
        eventMapBuilderNewBuilder2.appendParamIfNotNull("multi_comment_id", strAl1);
        if (cmtModel5 != null) {
            numValueOf3 = Integer.valueOf(cmtModel5.dl1());
        } else {
            numValueOf3 = null;
        }
        eventMapBuilderNewBuilder2.appendParam("multi_block_user_cnt", numValueOf3);
        if (cmtModel5 != null) {
            strEl1 = cmtModel5.el1();
        } else {
            strEl1 = null;
        }
        eventMapBuilderNewBuilder2.appendParamIfNotNull("multi_block_user_id", strEl1);
        eventMapBuilderNewBuilder2.appendParamIfNotNull("filter_choice", C1047930dGe.LIZ(cmtModel5));
        if (cmtModel5 != null) {
            str = cmtModel5.f8937m;
        } else {
            str = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            if (cmtModel5 != null) {
                str2 = cmtModel5.f8937m;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder2.appendParamIfNotNull("search_query", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("block_user_comment", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "sendCmtManagerMultiBlockClick", "(Lcom/ss/android/ugc/aweme/cmtmanager/qmodel/CmtModel;)V", ProfileManager.VERSION);
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(context2);
        duxAlertDialogBuilder2.message(view.getContext().getString(R.string.__res_0x7f1109f0, Integer.valueOf(iIntValue)));
        duxAlertDialogBuilder2.title(view.getContext().getString(R.string.__res_0x7f1109f1));
        String string3 = view.getContext().getString(R.string.__res_0x7f1109e6);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder2, string3, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        String string4 = view.getContext().getString(R.string.__res_0x7f1109e7);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        duxAlertDialogBuilder2.positiveButton(string4, new ALambdaS600S0200000_24(this, view, 1));
        duxAlertDialogBuilder2.show();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmtManagerDoubleCheckDialog(Context context, CmtModel cmtModel) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.model = cmtModel;
    }
}
