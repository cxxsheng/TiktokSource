package com.ss.android.ugc.aweme.cmtmanager.qpresenter;

import X.AbstractC1049180dIf;
import X.C1041280d5v;
import X.C1046160dDn;
import X.C1046170dDo;
import X.C1317804yz;
import X.C1317904z0;
import X.C508310Jpq;
import Y.ACListenerS37S0200000_24;
import Y.ACListenerS43S0100000_6;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.cmtmanager.qpresenter.CmtBottomActionPresenter;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtBottomActionPresenter extends AbstractC1049180dIf {
    public boolean i;
    public final C1046160dDn j = new JsEventSubscriber() { // from class: X.0dDn
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String strOptString;
            String string;
            String groupId;
            Integer numValueOf;
            Integer numValueOf2;
            String strBl1;
            String str;
            C1046170dDo c1046170dDo;
            C1043750d9u c1043750d9u;
            MutableLiveData<Boolean> mutableLiveData;
            VideoCommentPageParam videoCommentPageParam;
            XReadableMap xReadableMapOptMap;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            String str2 = null;
            if (params != null) {
                strOptString = XCollectionsKt.optString(params, "enter_from", "");
            } else {
                strOptString = null;
            }
            XReadableMap params2 = jsEvent.getParams();
            if (params2 != null && (xReadableMapOptMap = XCollectionsKt.optMap(params2, MiPushCommandMessage.KEY_REASON, null)) != null) {
                string = xReadableMapOptMap.getString("text");
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(strOptString, "batch_comment_report")) {
                CmtModel cmtModel = this.a.h;
                User curUser = AccountProxyService.userService().getCurUser();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (cmtModel != null && (videoCommentPageParam = cmtModel.h) != null) {
                    groupId = videoCommentPageParam.getGroupId();
                } else {
                    groupId = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", groupId);
                if (curUser != null) {
                    numValueOf = Integer.valueOf(curUser.getFollowerCount());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("fans_num", numValueOf);
                if (cmtModel != null) {
                    numValueOf2 = Integer.valueOf(cmtModel.cl1());
                } else {
                    numValueOf2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("multi_comment_cnt", numValueOf2);
                if (cmtModel != null) {
                    strBl1 = cmtModel.bl1();
                } else {
                    strBl1 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("multi_comment_id", strBl1);
                eventMapBuilderNewBuilder.appendParamIfNotNull("report_reason", string);
                eventMapBuilderNewBuilder.appendParamIfNotNull("filter_choice", C1047930dGe.LIZ(cmtModel));
                if (cmtModel != null) {
                    str = cmtModel.f8937m;
                } else {
                    str = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(str)) {
                    if (cmtModel != null) {
                        str2 = cmtModel.f8937m;
                    }
                    eventMapBuilderNewBuilder.appendParamIfNotNull("search_query", str2);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_cmt_report_submit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "sendCmtManagerMultiReportSubmit", "(Lcom/ss/android/ugc/aweme/cmtmanager/qmodel/CmtModel;Ljava/lang/String;)V", ProfileManager.VERSION);
                CmtBottomActionPresenter cmtBottomActionPresenter = this.a;
                CmtModel cmtModel2 = cmtBottomActionPresenter.h;
                if (cmtModel2 != null) {
                    cmtModel2.Yk1();
                }
                CmtModel cmtModel3 = cmtBottomActionPresenter.h;
                if (cmtModel3 != null && (c1046170dDo = cmtModel3.a) != null && (c1043750d9u = c1046170dDo.LIZ) != null && (mutableLiveData = c1043750d9u.x) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
            }
        }
    };

    @Override // X.AbstractC1049180dIf, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
        EventCenter.unregisterJsEventSubscriber("onSubmitReportSuccess", this.j);
    }

    public final void LJJIJIL(int i) {
        CommentColorMode commentColorModeYk1;
        TextView textView = (TextView) getQuery().LJIIJ(R.id.sz).LJJIJL();
        if (textView == null) {
            return;
        }
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(getQContext().activity());
        if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
            commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
        }
        if (i == 0) {
            textView.setEnabled(false);
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(textView);
            c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(8.0d));
            c1317904z0LIZ.LIZ(R.color.__res_0x7f06001f);
            c1317904z0LIZ.LIZJ();
            textView.setTextColor(CommentColorUtil.LIZ(getQContext().context(), R.color.__res_0x7f060097, commentColorModeYk1));
            textView.setText(getQContext().context().getString(R.string.__res_0x7f1109ef));
            return;
        }
        if (i <= 0) {
            return;
        }
        textView.setEnabled(true);
        C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(textView);
        c1317904z0LIZ2.LIZJ.setCornerRadius(UnitUtils.dp2px(8.0d));
        c1317904z0LIZ2.LIZ(R.color.__res_0x7f060156);
        c1317904z0LIZ2.LIZJ();
        textView.setTextColor(CommentColorUtil.LIZ(getQContext().context(), R.color.ConstTextInverse, commentColorModeYk1));
        textView.setText(getQContext().context().getString(R.string.__res_0x7f1109ee, Integer.valueOf(i)));
    }

    @Override // X.AbstractC1049180dIf
    public final void LJJIJ(LifecycleOwner lifecycleOwner, CmtModel modelSnapshot) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(modelSnapshot, "modelSnapshot");
        C1046170dDo c1046170dDo = modelSnapshot.a;
        if (c1046170dDo != null && (mutableLiveData3 = c1046170dDo.LIZIZ) != null) {
            mutableLiveData3.observe(lifecycleOwner, new C508310Jpq(new ALambdaS497S0200000_24(this, modelSnapshot, 18)));
        }
        C1046170dDo c1046170dDo2 = modelSnapshot.a;
        if (c1046170dDo2 != null && (mutableLiveData2 = c1046170dDo2.LJIIJJI) != null) {
            mutableLiveData2.observe(lifecycleOwner, new C508310Jpq(new ALambdaS908S0100000_24(this, 126)));
        }
        C1046170dDo c1046170dDo3 = modelSnapshot.a;
        if (c1046170dDo3 != null && (mutableLiveData = c1046170dDo3.LJI) != null) {
            mutableLiveData.observe(lifecycleOwner, new C508310Jpq(new ALambdaS908S0100000_24(this, NitaOptAB.OPEN_ALL)));
        }
    }

    @Override // X.AbstractC1049180dIf
    public final void LJJIJIIJIL(CmtModel model, View view) {
        CommentColorMode commentColorModeYk1;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "view");
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(getQContext().activity());
        if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
            commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
        }
        View viewLJJIJL = getQuery().LJIIJ(R.id.b35).LJJIJL();
        if (viewLJJIJL != null) {
            viewLJJIJL.setBackgroundColor(CommentColorUtil.LIZ(getQContext().context(), R.color.__res_0x7f0600f2, commentColorModeYk1));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(8.0d));
        c1317904z0LIZ.LIZJ.setColor(CommentColorUtil.LIZ(getQContext().context(), R.color.BGInput, commentColorModeYk1));
        c1317904z0LIZ.LIZJ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        c1317904z0LIZ2.LIZJ.setCornerRadius(UnitUtils.dp2px(8.0d));
        c1317904z0LIZ2.LIZ(R.color.__res_0x7f060156);
        c1317904z0LIZ2.LIZJ();
        View viewLJJIJL2 = getQuery().LJIIJ(R.id.b39).LJJIJL();
        if (viewLJJIJL2 != null) {
            viewLJJIJL2.setBackgroundColor(CommentColorUtil.LIZ(getQContext().context(), R.color.BGPrimary, commentColorModeYk1));
        }
        TextView textView = (TextView) getQuery().LJIIJ(R.id.c1u).LJJIJL();
        if (textView != null) {
            textView.setTextColor(CommentColorUtil.LIZ(getQContext().context(), R.color.TextPrimary, commentColorModeYk1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(model, 418));
        }
        TextView textView2 = (TextView) getQuery().LJIIJ(R.id.sz).LJJIJL();
        if (textView2 != null) {
            textView2.setTextColor(CommentColorUtil.LIZ(getQContext().context(), R.color.ConstTextInverse, commentColorModeYk1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS37S0200000_24(this, model, 17));
        }
        LJJIJIL(0);
        if (!this.i) {
            EventCenter.registerJsEventSubscriber("onSubmitReportSuccess", this.j);
            this.i = true;
        }
    }
}
