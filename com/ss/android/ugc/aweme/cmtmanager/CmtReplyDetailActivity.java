package com.ss.android.ugc.aweme.cmtmanager;

import X.C0XE4;
import X.C1041280d5v;
import X.C1052180dNV;
import X.C1063530dfo;
import X.C1063660dg1;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1272600j71;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.cmtmanager.quimodel.CmtManagerReplyModel;
import com.ss.android.ugc.aweme.cmtmanager.utils.CmtPageType;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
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
public final class CmtReplyDetailActivity extends C0XE4 {
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(57));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 194));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 195));

    @Override // X.C0XE4
    public final int getDayBackgroundRes() {
        return R.color.BGPrimary;
    }

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d049a;
    }

    @Override // X.C0XE4
    public final int getNightBackgroundRes() {
        return R.color.BGPrimary;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return R.color.BGPrimary;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        C1272600j71.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        ((QUIManager) this.b.getValue()).unbind(CmtManagerReplyModel.class);
        ImmersionBar.with(this).destroy();
        C1063530dfo.LIZLLL("comment_manager");
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C1063530dfo.LJ(this, new C1063660dg1("comment_manager", "jump_other_page"));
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
        audioCommentPlayStateModel.LJIIJJI();
        audioCommentPlayStateModel.LJIIJ();
        audioCommentPlayStateModel.LJIIIZ("jump_other_page");
        commentServiceLLLL.LLJJIJIL(this, audioCommentPlayStateModel);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cmt.CmtReplyDetailActivity", "com_ss_android_ugc_aweme_cmtmanager_CmtReplyDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cmt.CmtReplyDetailActivity", "com_ss_android_ugc_aweme_cmtmanager_CmtReplyDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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
    public final void onCreate(Bundle bundle) throws CloneNotSupportedException {
        String aid;
        String secAuthorUid;
        Comment commentM814clone;
        ViewGroup.LayoutParams layoutParams;
        String name = CmtReplyDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.status_bar);
        if (view_$_findCachedViewById != null && (layoutParams = view_$_findCachedViewById.getLayoutParams()) != null) {
            layoutParams.height = StatusBarUtils.getStatusBarHeight(this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.lf8), new ACListenerS40S0100000_2(this, 1595));
        CmtModel cmtModel = (CmtModel) this.c.getValue();
        Aweme aweme = C1052180dNV.LIZ;
        cmtModel.c = aweme;
        VideoCommentPageParam videoCommentPageParamM815clone = null;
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
        Comment comment = C1052180dNV.LIZJ;
        if (comment != null) {
            commentM814clone = comment.m814clone();
        } else {
            commentM814clone = null;
        }
        cmtModel.e = commentM814clone;
        CmtPageType cmtPageType = CmtPageType.ManagerReply;
        Intrinsics.checkNotNullParameter(cmtPageType, "<set-?>");
        cmtModel.i = cmtPageType;
        VideoCommentPageParam videoCommentPageParam = C1052180dNV.LIZIZ;
        if (videoCommentPageParam != null) {
            videoCommentPageParamM815clone = videoCommentPageParam.m815clone();
        }
        cmtModel.h = videoCommentPageParamM815clone;
        CommentListRecyclerViewModel commentListRecyclerViewModel = cmtModel.Zk1().LIZ;
        VideoCommentPageParam videoCommentPageParam2 = cmtModel.h;
        commentListRecyclerViewModel.g.LJIIIIZZ = videoCommentPageParam2;
        if (videoCommentPageParam2 != null) {
            videoCommentPageParam2.setEventType("comment_mgt_page");
        }
        VideoCommentPageParam videoCommentPageParam3 = cmtModel.h;
        if (videoCommentPageParam3 != null) {
            videoCommentPageParam3.setEnterFrom("comment_mgt_page");
        }
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(this);
        if (commentColorViewModelLIZIZ != null) {
            commentColorViewModelLIZIZ.cl1(C1041280d5v.LIZJ());
        }
        QUIManager qUIManager = (QUIManager) this.b.getValue();
        QUIModule qUIModule = (QUIModule) this.d.getValue();
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        qUIManager.init(qUIModule, baseContext);
        ((QUIManager) this.b.getValue()).bind(CmtManagerReplyModel.class, (CmtModel) this.c.getValue());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CmtReplyDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
