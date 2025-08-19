package com.ss.android.ugc.aweme.socialnotice.view.activity;

import X.AbstractActivityC336610D1k;
import X.AbstractC817160Vup;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C16NA;
import X.C1B0H;
import X.C2249061Cth;
import X.InterfaceC1512505pI;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.ext.list.ListListener;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeInfo;
import com.ss.android.ugc.aweme.socialnotice.view.adapter.LikeUserListAdapter;
import com.ss.android.ugc.aweme.socialnotice.viewmodel.LikeUserListState;
import com.ss.android.ugc.aweme.socialnotice.viewmodel.LikeUserListViewModel;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes38.dex */
public final class LikeUserListActivity extends AbstractActivityC336610D1k implements View.OnClickListener {
    public NoticeInfo c;
    public int d;
    public LikeUserListAdapter k;
    public final lifecycleAwareLazy l;

    /* renamed from: m, reason: collision with root package name */
    public String f12723m;
    public final List<User> n;
    public Map<Integer, View> b = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 587));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 588));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 584));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 586));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 589));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 585));

    public final LikeUserListViewModel Y3() {
        return (LikeUserListViewModel) this.l.getValue();
    }

    public final DmtStatusView Z3() {
        return (DmtStatusView) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC336610D1k, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.v.act.LikeUserListActivity", "com_ss_android_ugc_aweme_socialnotice_view_activity_LikeUserListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.soc.v.act.LikeUserListActivity", "com_ss_android_ugc_aweme_socialnotice_view_activity_LikeUserListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public LikeUserListActivity() {
        ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42(this, 65);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(LikeUserListViewModel.class);
        this.l = new lifecycleAwareLazy(this, new ALambdaS163S0400000_46(this, orCreateKotlinClass, aLambdaS979S0100000_42, orCreateKotlinClass, 20));
        this.n = new ArrayList();
    }

    public final void onRefresh() {
        int i;
        boolean z;
        NoticeInfo noticeInfo;
        NoticeInfo noticeInfo2;
        NoticeInfo noticeInfo3;
        String commentContent;
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            DmtToast.makeNegativeToast(this, R.string.network_unavailable).show();
            Z3().showError();
            return;
        }
        TextView textView = (TextView) this.j.getValue();
        if (this.d == 0) {
            i = R.string.__res_0x7f11509e;
        } else {
            i = R.string.__res_0x7f11158d;
        }
        textView.setText(i);
        NoticeInfo noticeInfo4 = this.c;
        if (noticeInfo4 != null && noticeInfo4.getAwemeType() == 2) {
            z = true;
        } else {
            z = false;
        }
        UrlModel originCover = null;
        if (z) {
            RemoteImageView remoteImageView = (RemoteImageView) this.e.getValue();
            NoticeInfo noticeInfo5 = this.c;
            if (noticeInfo5 != null) {
                originCover = noticeInfo5.getLabelThumb();
            }
            FrescoHelper.LJIIJJI(originCover, remoteImageView);
        } else {
            RemoteImageView remoteImageView2 = (RemoteImageView) this.e.getValue();
            NoticeInfo noticeInfo6 = this.c;
            if (noticeInfo6 != null) {
                originCover = noticeInfo6.getOriginCover();
            }
            FrescoHelper.LJIIJJI(originCover, remoteImageView2);
        }
        NoticeInfo noticeInfo7 = this.c;
        if (((noticeInfo7 != null && noticeInfo7.getDiggType() == 3) || (((noticeInfo = this.c) != null && noticeInfo.getDiggType() == 10) || ((noticeInfo2 = this.c) != null && noticeInfo2.getDiggType() == 6))) && (noticeInfo3 = this.c) != null && (commentContent = noticeInfo3.getCommentContent()) != null) {
            TextView textView2 = (TextView) this.g.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(commentContent);
            textView2.setText(StringBuilderCache.release(sb));
            EmojiViewHelper.checkEmoji((TextView) this.g.getValue());
            ((View) this.g.getValue()).setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.e.getValue(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.g.getValue(), this);
        Y3().b.refresh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            X3(this, view);
        } else {
            OperateMonitor.onClick(view, LikeUserListActivity.class.getName());
            X3(this, view);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.b).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.b.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public void com_ss_android_ugc_aweme_socialnotice_view_activity_LikeUserListActivity__onClick$___twin___(View view) {
        NoticeInfo noticeInfo;
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            DmtToast.makeNegativeToast(this, R.string.network_unavailable).show();
            return;
        }
        if (view != null) {
            if ((view.getId() == R.id.osf || view.getId() == R.id.ose) && (noticeInfo = this.c) != null) {
                String str = "";
                if (noticeInfo.getDiggType() != 5 && noticeInfo.getDiggType() != 6) {
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://aweme/detail/");
                    String awemeId = noticeInfo.getAwemeId();
                    if (awemeId != null) {
                        str = awemeId;
                    }
                    sb.append(str);
                    C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                    c1b0h.LIZ(noticeInfo.getAwemeEnterpriseType(), "profile_enterprise_type");
                    c1b0h.LIZIZ("cid", noticeInfo.getCid());
                    c1b0h.LIZIZ("refer", "like_list");
                    c2249061Cth.LJI(this, c1b0h.LIZJ());
                    return;
                }
                String forwardId = noticeInfo.getForwardId();
                if (forwardId == null) {
                    return;
                }
                String cid = noticeInfo.getCid();
                if (cid != null) {
                    str = cid;
                }
                int enterpriseType = noticeInfo.getEnterpriseType();
                C2249061Cth.LIZLLL();
                C2249061Cth c2249061Cth2 = C2249061Cth.LJFF;
                Intrinsics.checkNotNull(this, "null cannot be cast to non-null type android.app.Activity");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aweme://aweme/detail/");
                sb2.append(forwardId);
                C1B0H c1b0h2 = new C1B0H(StringBuilderCache.release(sb2));
                c1b0h2.LIZ(enterpriseType, "profile_enterprise_type");
                c1b0h2.LIZIZ("cid", str);
                c1b0h2.LIZIZ("refer", "like_list");
                c1b0h2.LIZIZ("video_from", "from_launch_forward");
                c2249061Cth2.LJI(this, c1b0h2.LIZJ());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        NoticeInfo noticeInfo;
        int i;
        String name = LikeUserListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d04db);
        Serializable serializableExtra = getIntent().getSerializableExtra("noticeInfo");
        if (serializableExtra instanceof NoticeInfo) {
            noticeInfo = (NoticeInfo) serializableExtra;
        } else {
            noticeInfo = null;
        }
        this.c = noticeInfo;
        this.d = getIntent().getIntExtra("notice_type", 0);
        DmtStatusView dmtStatusViewZ3 = Z3();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 4019));
        dmtStatusViewZ3.setBuilder(builderCreateDefaultBuilder);
        AbstractC817160Vup abstractC817160Vup = (AbstractC817160Vup) this.i.getValue();
        if (this.d == 0) {
            i = R.string.__res_0x7f1150c7;
        } else {
            i = R.string.__res_0x7f1115cc;
        }
        abstractC817160Vup.setTitle(i);
        ((TextTitleBar) this.i.getValue()).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.16N9
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.a.finish();
            }
        });
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(this);
        wrapLinearLayoutManager.setOrientation(1);
        ((RecyclerView) this.h.getValue()).setLayoutManager(wrapLinearLayoutManager);
        RecyclerView recyclerView = (RecyclerView) this.h.getValue();
        if (recyclerView != null) {
            recyclerView.setPadding(0, (int) UIUtils.dip2Px(recyclerView.getContext(), 6.0f), 0, 0);
            recyclerView.setClipToPadding(false);
        }
        this.k = new LikeUserListAdapter(this, this);
        ((RecyclerView) this.h.getValue()).setAdapter(this.k);
        LikeUserListAdapter likeUserListAdapter = this.k;
        if (likeUserListAdapter != null) {
            likeUserListAdapter.o = new InterfaceC1512505pI() { // from class: X.16N8
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    this.a.Y3().b.loadMore();
                }
            };
        }
        ListMiddleware<LikeUserListState, User, C16NA> listMiddleware = Y3().b;
        final ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 493);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42(this, 60);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_422 = new ALambdaS979S0100000_42(this, 61);
        ListListener<User, IdentitySubscriber> listListener = new ListListener<User, IdentitySubscriber>(aLambdaS926S0100000_42, aLambdaS979S0100000_42, aLambdaS979S0100000_422) { // from class: X.16Kh
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends User>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends User>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS926S0100000_42;
                this.LIZIZ = aLambdaS979S0100000_42;
                this.LIZJ = aLambdaS979S0100000_422;
            }
        };
        final ALambdaS926S0100000_42 aLambdaS926S0100000_422 = new ALambdaS926S0100000_42(this, 495);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_423 = new ALambdaS979S0100000_42(this, 62);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_424 = new ALambdaS979S0100000_42(this, 63);
        listMiddleware.subscribe(this, null, false, getUniqueOnlyGlobal(), listListener, new ListListener<User, IdentitySubscriber>(aLambdaS926S0100000_422, aLambdaS979S0100000_423, aLambdaS979S0100000_424) { // from class: X.16Ki
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends User>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends User>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS926S0100000_422;
                this.LIZIZ = aLambdaS979S0100000_423;
                this.LIZJ = aLambdaS979S0100000_424;
            }
        }, new ALambdaS979S0100000_42(this, 64), null, null, null);
        onRefresh();
        if (this.d == 1) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "message");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_favourite_message_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.activity.LikeUserListActivity", "com.ss.android.ugc.aweme.socialnotice.view.activity.LikeUserListActivity", "com_ss_android_ugc_aweme_socialnotice_view_activity_LikeUserListActivity__onCreate$___twin___", "(Landroid/os/Bundle;)V", "0");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LikeUserListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void X3(LikeUserListActivity likeUserListActivity, View view) {
        String simpleName;
        likeUserListActivity.com_ss_android_ugc_aweme_socialnotice_view_activity_LikeUserListActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(likeUserListActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.act.LikeUserListActivity", "com_ss_android_ugc_aweme_socialnotice_view_activity_LikeUserListActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
