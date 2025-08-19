package com.ss.android.ugc.aweme.cmtmanager;

import X.C0XE4;
import X.C1031200cpf;
import X.C1041280d5v;
import X.C1052180dNV;
import X.C1056410dUK;
import X.C1056420dUL;
import X.C1063530dfo;
import X.C1063660dg1;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C429401ez;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.cmtmanager.ab.CmtManagerSelectConfig;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.cmtmanager.quimodel.CmtManagerRootModel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.experiment.CommentLargeFontFitPhaseThreeExp;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes18.dex */
public final class CommentManagerActivity extends C0XE4 {
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(58));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 196));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 197));

    @Override // X.C0XE4
    public final int getDayBackgroundRes() {
        return R.color.BGPrimary;
    }

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d0497;
    }

    @Override // X.C0XE4
    public final int getNightBackgroundRes() {
        return R.color.BGPrimary;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return R.color.BGPrimary;
    }

    @Override // X.C0XE4
    public final void onCreateHook() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        Intent intent = new Intent();
        intent.putExtra("refresh_comment_type", ((CmtModel) this.c.getValue()).d);
        setResult(102, intent);
        super.finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cmt.CommentManagerActivity", "com_ss_android_ugc_aweme_cmtmanager_CommentManagerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cmt.CommentManagerActivity", "com_ss_android_ugc_aweme_cmtmanager_CommentManagerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        CommentListPanelConfig commentListPanelConfig;
        super.onDestroy();
        CmtManagerSelectConfig.LIZ();
        ((QUIManager) this.b.getValue()).unbind(CmtManagerRootModel.class);
        ImmersionBar.with(this).destroy();
        C1052180dNV.LIZ = null;
        C1052180dNV.LIZJ = null;
        VideoCommentPageParam videoCommentPageParam = C1052180dNV.LIZIZ;
        if (videoCommentPageParam != null && (commentListPanelConfig = videoCommentPageParam.getCommentListPanelConfig()) != null) {
            commentListPanelConfig.setCanItemLongClick(C1052180dNV.LJ);
        }
        C1052180dNV.LIZIZ = null;
        C1052180dNV.LJFF = null;
        C1063530dfo.LIZLLL("comment_manager");
        if (Intrinsics.areEqual(getIntent().getStringExtra("comment_manager"), "comment_summary")) {
            EventCenter.enqueueEvent(new Event("backToAiPage", System.currentTimeMillis(), null));
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C1063530dfo.LJ(this, new C1063660dg1("comment_manager", "jump_other_page"));
        if (Intrinsics.areEqual(getIntent().getStringExtra("comment_manager"), "comment_summary")) {
            C1031200cpf.LIZIZ = new C1056410dUK(System.currentTimeMillis(), new C1056420dUL(getIntent().getStringExtra("enter_from"), getIntent().getStringExtra("group_id"), getIntent().getStringExtra("author_id"), getIntent().getStringExtra("opinion_id"), getIntent().getStringExtra("opinion_text")), 2);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        C1056410dUK c1056410dUK;
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        C1056420dUL c1056420dUL;
        C1056420dUL c1056420dUL2;
        C1056420dUL c1056420dUL3;
        C1056420dUL c1056420dUL4;
        C1056420dUL c1056420dUL5;
        super.onPause();
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
        audioCommentPlayStateModel.LJIIJJI();
        audioCommentPlayStateModel.LJIIJ();
        audioCommentPlayStateModel.LJIIIZ("jump_other_page");
        commentServiceLLLL.LLJJIJIL(this, audioCommentPlayStateModel);
        if (Intrinsics.areEqual(getIntent().getStringExtra("comment_manager"), "comment_summary") && Long.valueOf(System.currentTimeMillis()) != null && (c1056410dUK = C1031200cpf.LIZIZ) != null) {
            c1056410dUK.LIZIZ = System.currentTimeMillis();
            C1056410dUK c1056410dUK2 = C1031200cpf.LIZIZ;
            Intrinsics.checkNotNull(c1056410dUK2);
            if (c1056410dUK2.LIZIZ - c1056410dUK2.LIZ >= 0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                C1056410dUK c1056410dUK3 = C1031200cpf.LIZIZ;
                if (c1056410dUK3 != null) {
                    j = c1056410dUK3.LIZIZ - c1056410dUK3.LIZ;
                } else {
                    j = -1;
                }
                eventMapBuilderNewBuilder.appendParam("duration", j);
                C1056410dUK c1056410dUK4 = C1031200cpf.LIZIZ;
                if (c1056410dUK4 != null && (c1056420dUL5 = c1056410dUK4.LIZJ) != null) {
                    str = c1056420dUL5.LIZ;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
                C1056410dUK c1056410dUK5 = C1031200cpf.LIZIZ;
                if (c1056410dUK5 != null && (c1056420dUL4 = c1056410dUK5.LIZJ) != null) {
                    str2 = c1056420dUL4.LIZIZ;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", str2);
                C1056410dUK c1056410dUK6 = C1031200cpf.LIZIZ;
                if (c1056410dUK6 != null && (c1056420dUL3 = c1056410dUK6.LIZJ) != null) {
                    str3 = c1056420dUL3.LIZJ;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", str3);
                C1056410dUK c1056410dUK7 = C1031200cpf.LIZIZ;
                if (c1056410dUK7 != null && (c1056420dUL2 = c1056410dUK7.LIZJ) != null) {
                    str4 = c1056420dUL2.LIZLLL;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("view_id", str4);
                C1056410dUK c1056410dUK8 = C1031200cpf.LIZIZ;
                if (c1056410dUK8 != null && (c1056420dUL = c1056410dUK8.LIZJ) != null) {
                    str5 = c1056420dUL.LJ;
                } else {
                    str5 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("view_text", str5);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ai_cmt_summary_page_view_page_stay_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentSummaryTipsStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentSummaryTipsStatistics", "finishRecord", "(Ljava/lang/Long;)V", ProfileManager.VERSION);
                C1031200cpf.LIZIZ = null;
            }
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String aid;
        String secAuthorUid;
        VideoCommentPageParam videoCommentPageParamM815clone;
        AppCompatTextView appCompatTextView;
        ViewGroup.LayoutParams layoutParams;
        String name = CommentManagerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        Keva keva = C429401ez.LIZ;
        if (keva != null) {
            keva.storeInt("cmt_manager_total_limited", 4);
            keva.storeString("cmt_manager_total_time_limited", String.valueOf(-1L));
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.status_bar);
        if (view_$_findCachedViewById != null && (layoutParams = view_$_findCachedViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.lf8), new ACListenerS40S0100000_2(this, 1596));
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_title);
        if (textView != null) {
            String str = "评论管理";
            String stringExtra = getIntent().getStringExtra("评论管理");
            if (stringExtra != null) {
                str = stringExtra;
            }
            textView.setText(str);
        }
        if (CommentLargeFontFitPhaseThreeExp.LIZ() && (appCompatTextView = (AppCompatTextView) _$_findCachedViewById(R.id.tv_title)) != null) {
            appCompatTextView.setTextSize(2, 17.0f);
        }
        CmtModel cmtModel = (CmtModel) this.c.getValue();
        Aweme aweme = C1052180dNV.LIZ;
        cmtModel.c = aweme;
        VideoCommentPageParam videoCommentPageParam = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        cmtModel.f = aid;
        Aweme aweme2 = C1052180dNV.LIZ;
        if (aweme2 != null) {
            secAuthorUid = aweme2.getSecAuthorUid();
        } else {
            secAuthorUid = null;
        }
        cmtModel.g = secAuthorUid;
        VideoCommentPageParam videoCommentPageParam2 = C1052180dNV.LIZIZ;
        if (videoCommentPageParam2 != null && (videoCommentPageParamM815clone = videoCommentPageParam2.m815clone()) != null) {
            String str2 = "comment_mgt_page";
            String stringExtra2 = getIntent().getStringExtra("comment_mgt_page");
            if (stringExtra2 == null) {
                stringExtra2 = "comment_mgt_page";
            }
            videoCommentPageParamM815clone.setEventType(stringExtra2);
            String stringExtra3 = getIntent().getStringExtra("comment_mgt_page");
            if (stringExtra3 != null) {
                str2 = stringExtra3;
            }
            videoCommentPageParamM815clone.setEnterFrom(str2);
            videoCommentPageParam = videoCommentPageParamM815clone;
        }
        cmtModel.h = videoCommentPageParam;
        cmtModel.Zk1().LIZ.g.LJIIIIZZ = cmtModel.h;
        String stringExtra4 = getIntent().getStringExtra("opinion_id");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        cmtModel.r = stringExtra4;
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(this);
        if (commentColorViewModelLIZIZ != null) {
            commentColorViewModelLIZIZ.cl1(C1041280d5v.LIZJ());
        }
        QUIManager qUIManager = (QUIManager) this.b.getValue();
        QUIModule qUIModule = (QUIModule) this.d.getValue();
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        qUIManager.init(qUIModule, baseContext);
        ((QUIManager) this.b.getValue()).bind(CmtManagerRootModel.class, (CmtModel) this.c.getValue());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CommentManagerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
