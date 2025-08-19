package com.ss.android.ugc.aweme.bizlogic.discover.loginrec;

import X.C0G0D;
import X.C0G80;
import X.C0M4R;
import X.C0W6N;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C148800ap;
import X.C2244551CmQ;
import X.C2397761Imx;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS208S0200000_1;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizlogic.discover.loginrec.AfterLoginRecommendUserHolder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AfterLoginRecommendUserActivity extends AmeSSActivity implements C0W6N {
    public TextTitleBar b;
    public RecyclerView c;
    public DmtTextView d;
    public C0M4R e;
    public String g;
    public C2244551CmQ<C0G80<BaseResponse>, C0W6N> h;
    public Pair<String, Integer> i;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 75));

    @Override // X.C0W6N
    public final void fj1() {
        this.i = null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C2244551CmQ<C0G80<BaseResponse>, C0W6N> c2244551CmQ = this.h;
        if (c2244551CmQ != null) {
            c2244551CmQ.unBindView();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.g != null) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_method", this.g);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_new_ac_rec_follow_list", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.bizlogic.discover.loginrec.AfterLoginRecommendUserActivity", "com.ss.android.ugc.aweme.bizlogic.discover.loginrec.AfterLoginRecommendUserActivity", "com_ss_android_ugc_aweme_bizlogic_discover_loginrec_AfterLoginRecommendUserActivity__onResume$___twin___", "()V", "0");
            this.g = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.biz1.d.loginrec.AfterLoginRecommendUserActivity", "com_ss_android_ugc_aweme_bizlogic_discover_loginrec_AfterLoginRecommendUserActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.biz1.d.loginrec.AfterLoginRecommendUserActivity", "com_ss_android_ugc_aweme_bizlogic_discover_loginrec_AfterLoginRecommendUserActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0W6N
    public final void kB0() {
        Pair<String, Integer> pair = this.i;
        if (pair == null) {
            return;
        }
        if (Intrinsics.areEqual(pair.first, "key_recommend_me_to_familiar")) {
            User curUser = AccountProxyService.userService().getCurUser();
            Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
            curUser.setHideSearch(true);
            AccountProxyService.userService().updateCurUser(curUser, "AfterLoginRecommendUserActivity_onShieldSuccess");
            _$_findCachedViewById(R.id.ark).setVisibility(0);
            RecyclerView recyclerView = this.c;
            if (recyclerView != null) {
                ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(UnitUtils.dp2px(16.0d), UnitUtils.dp2px(56.0d));
                valueAnimatorOfInt.setDuration(120L);
                valueAnimatorOfInt.setInterpolator(PathInterpolatorCompat.create(0.3f, 0.0f, 0.9f, 0.6f));
                valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1((RelativeLayout.LayoutParams) layoutParams, recyclerView, 14));
                valueAnimatorOfInt.start();
            }
        }
        this.i = null;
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

    /* JADX WARN: Type inference failed for: r0v22, types: [X.0M4R] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        Boolean boolValueOf;
        C2244551CmQ<C0G80<BaseResponse>, C0W6N> c2244551CmQ;
        String name = AfterLoginRecommendUserActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00c8);
        if (((Boolean) this.f.getValue()).booleanValue()) {
            str = "altaccount_create";
        } else {
            str = "create_new_account";
        }
        this.g = str;
        if (((Boolean) this.f.getValue()).booleanValue() && C148800ap.LIZ) {
            this.i = new Pair<>("key_recommend_me_to_familiar", 1);
            C2244551CmQ<C0G80<BaseResponse>, C0W6N> c2244551CmQProvideShieldPresenter = C2397761Imx.LIZIZ.provideShieldPresenter();
            this.h = c2244551CmQProvideShieldPresenter;
            if (c2244551CmQProvideShieldPresenter != null) {
                c2244551CmQProvideShieldPresenter.LJJ(this);
            }
            C2244551CmQ<C0G80<BaseResponse>, C0W6N> c2244551CmQ2 = this.h;
            if (c2244551CmQ2 != null) {
                boolValueOf = Boolean.valueOf(c2244551CmQ2.isLoading());
            } else {
                boolValueOf = null;
            }
            if (!C0G0D.LIZLLL(boolValueOf) && (c2244551CmQ = this.h) != null) {
                c2244551CmQ.sendRequest(1);
            }
        }
        this.b = (TextTitleBar) findViewById(R.id.vlk);
        this.d = (DmtTextView) findViewById(R.id.de_);
        this.c = (RecyclerView) findViewById(R.id.recycler_view);
        this.e = new BaseAdapter<User>() { // from class: X.0M4R
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = AfterLoginRecommendUserHolder.g;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e76, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new AfterLoginRecommendUserHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                List<String> urlList;
                String str2;
                String nickname;
                UrlModel avatarThumb;
                if (i >= 0 && i < this.mItems.size() && (viewHolder instanceof AfterLoginRecommendUserHolder)) {
                    User user = (User) this.mItems.get(i);
                    AfterLoginRecommendUserHolder afterLoginRecommendUserHolder = (AfterLoginRecommendUserHolder) viewHolder;
                    ((C19442610vF) afterLoginRecommendUserHolder.f.getValue()).LJ(user);
                    String uid = null;
                    if (user != null && (avatarThumb = user.getAvatarThumb()) != null) {
                        urlList = avatarThumb.getUrlList();
                    } else {
                        urlList = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
                    lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f080a52);
                    lightenImageRequestBuilderLoad.LJIJI = R.drawable.ic_img_signin_defaultavatar;
                    lightenImageRequestBuilderLoad.into(afterLoginRecommendUserHolder.c);
                    lightenImageRequestBuilderLoad.display();
                    DmtTextView dmtTextView = afterLoginRecommendUserHolder.d;
                    if (dmtTextView != null) {
                        if (user != null) {
                            nickname = user.getNickname();
                        } else {
                            nickname = null;
                        }
                        dmtTextView.setText(nickname);
                    }
                    if (user != null) {
                        uid = user.getUid();
                    }
                    if (!CollectionsKt___CollectionsKt.contains(afterLoginRecommendUserHolder.b, uid) && uid != null) {
                        afterLoginRecommendUserHolder.b.add(uid);
                        EventMapBuilder eventMapBuilder = new EventMapBuilder();
                        if (afterLoginRecommendUserHolder.a) {
                            str2 = "altaccount_create_rec";
                        } else {
                            str2 = "new_ac_rec_follow_list";
                        }
                        eventMapBuilder.appendParam("enter_from", str2);
                        eventMapBuilder.appendParam("to_user_id", uid);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_ac_rec_follow_card_impression", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.bizlogic.discover.loginrec.AfterLoginRecommendUserHolder", "com.ss.android.ugc.aweme.bizlogic.discover.loginrec.AfterLoginRecommendUserHolder", "mobImpressionEvent", "(Ljava/lang/String;)V", "0");
                    }
                }
            }
        };
        TextTitleBar textTitleBar = this.b;
        if (textTitleBar != null) {
            textTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0LyY
                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (NoDoubleClickUtils.isDoubleClick(view)) {
                        return;
                    }
                    this.a.g = "privacy_setting";
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_method", "click_button");
                    eventMapBuilder.appendParam("previous_page", "new_ac_rec_follow_list");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_privacy_setting", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.bizlogic.discover.loginrec.AfterLoginRecommendUserActivity", "com.ss.android.ugc.aweme.bizlogic.discover.loginrec.AfterLoginRecommendUserActivity$initView$1", "onEndBtnClick", "(Landroid/view/View;)V", "0");
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view.getContext(), "//privacy/setting");
                    smartRouteBuildRoute.withParam("previous_page", "new_ac_rec_follow_list");
                    smartRouteBuildRoute.open();
                }
            });
        }
        DmtTextView dmtTextView = this.d;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 1483));
        }
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(this, 1);
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(wrapLinearLayoutManager);
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.e);
        }
        C0M4R c0m4r = this.e;
        if (c0m4r != null) {
            c0m4r.setData(AfterLoginRecommendUserDataManager.LIZLLL);
        }
        C0M4R c0m4r2 = this.e;
        if (c0m4r2 != null) {
            c0m4r2.LLLLLLLLLL();
        }
        C0M4R c0m4r3 = this.e;
        if (c0m4r3 != null) {
            c0m4r3.setShowFooter(true);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.h5t);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 1484));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AfterLoginRecommendUserActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
