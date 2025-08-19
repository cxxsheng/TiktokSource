package com.ss.android.ugc.aweme.favorites.auto_group;

import X.C09H3;
import X.C1020003s3;
import X.C10GR;
import X.C10HK;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1308304xS;
import X.C19270310Kk;
import X.InterfaceC1477705jg;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.api.AwemeFeedApi;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.ss.android.ugc.aweme.favorites.auto_group.CollectFolderAutoGroupActivity;
import com.ss.android.ugc.aweme.favorites.folder.FavoritesExternalKt;
import com.ss.android.ugc.aweme.favorites.folder.fanslike.FavoriteFansLikeKevaHelper;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesMaintainAction;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesVideoListAdapter;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class CollectFolderAutoGroupActivity extends AmeSSActivity {
    public static final /* synthetic */ int g = 0;
    public FavoritesVideoListAdapter b;
    public boolean f;
    public Map<Integer, View> a = new LinkedHashMap();
    public final ViewModelLazy c = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C10HK.class), new ALambdaS855S0100000_24((FragmentActivity) this, 457), AFLambdaS322S0000000_24.get$arr$(361));
    public final C10GR d = new InterfaceC1477705jg() { // from class: X.10GR
        @Override // X.InterfaceC1477705jg
        public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
        }

        @Override // X.InterfaceC1477705jg
        public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
        }

        @Override // X.InterfaceC1477705jg
        public final void onClick(View view, Aweme aweme, String str) {
            CollectFolderAutoGroupActivity collectFolderAutoGroupActivity = this.a;
            collectFolderAutoGroupActivity.getClass();
            if (!NoDoubleClickUtils.isDoubleClick(view) && !collectFolderAutoGroupActivity.f && aweme != null) {
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DmtToast.makeNeutralToast(collectFolderAutoGroupActivity, R.string.network_unavailable).show();
                    return;
                }
                C562600LvD.LIZ = (AbstractC1023460cdB) collectFolderAutoGroupActivity.e.getValue();
                FavoritesFolderInfo favoritesFolderInfo = C19252910Ds.LIZ().LJIIIIZZ;
                collectFolderAutoGroupActivity.f = true;
                FavoritesExternalKt.LJ(view, collectFolderAutoGroupActivity, new ALambdaS511S0200000_38(aweme, favoritesFolderInfo, 32));
                VideoPreLoadHelper.LIZ(aweme);
            }
        }
    };
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 191));

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        X3();
    }

    public final C10HK Y3() {
        return (C10HK) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        FavoritesVideoListAdapter favoritesVideoListAdapter = this.b;
        if (favoritesVideoListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter = null;
        }
        favoritesVideoListAdapter.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        this.f = false;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fav1.auto_group.CollectFolderAutoGroupActivity", "com_ss_android_ugc_aweme_favorites_auto_group_CollectFolderAutoGroupActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fav1.auto_group.CollectFolderAutoGroupActivity", "com_ss_android_ugc_aweme_favorites_auto_group_CollectFolderAutoGroupActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        if (C1020003s3.LIZ(Y3().h, "fanstong_homepage")) {
            FavoriteFansLikeKevaHelper.LIZIZ();
            return;
        }
        String value = Y3().g.getValue();
        if (value == null) {
            value = "";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilder.appendParam("folder_name", value);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_folder_create_cancel", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.auto_group.AutoGroupMobHelper", "com.ss.android.ugc.aweme.favorites.auto_group.AutoGroupMobHelper", "mobCreateCancel", "(Ljava/lang/String;)V", "0");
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = CollectFolderAutoGroupActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3263);
        if (TiktokSkinHelper.isNightMode()) {
            ((ImageView) _$_findCachedViewById(R.id.mxd)).setColorFilter(-1);
            _$_findCachedViewById(R.id.mxd).setAlpha(0.9f);
        }
        FavoritesVideoListAdapter favoritesVideoListAdapter = new FavoritesVideoListAdapter(this.d, Y3());
        favoritesVideoListAdapter.F = true;
        favoritesVideoListAdapter.LLLLLIL("因作者删除等原因，部分视频失效");
        favoritesVideoListAdapter.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823");
        this.b = favoritesVideoListAdapter;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.wpm);
        FavoritesVideoListAdapter favoritesVideoListAdapter2 = this.b;
        if (favoritesVideoListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            favoritesVideoListAdapter2 = null;
        }
        recyclerView.setAdapter(favoritesVideoListAdapter2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.tv_cancel), new ACListenerS40S0100000_2(this, 2010));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.mxd), new ACListenerS40S0100000_2(this, 2011));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.be9), new View.OnClickListener() { // from class: X.10HJ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C10HJ.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C10HJ c10hj, View view) {
                String simpleName;
                c10hj.getClass();
                if (!NoDoubleClickUtils.isDoubleClick(view) && c10hj.a.Y3().KV().size() > 0 && NetworkUtils.isNetworkAvailable(c10hj.a) && !c10hj.a.Y3().n) {
                    String value = c10hj.a.Y3().g.getValue();
                    if (value == null) {
                        value = "";
                    }
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_from", "personal_homepage");
                    eventMapBuilder.appendParam("folder_name", value);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_folder_create_confirm", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.auto_group.AutoGroupMobHelper", "com.ss.android.ugc.aweme.favorites.auto_group.AutoGroupMobHelper", "mobCreateConfirm", "(Ljava/lang/String;)V", "0");
                    C10HK c10hkY3 = c10hj.a.Y3();
                    boolean zIsChecked = ((CompoundButton) c10hj.a._$_findCachedViewById(R.id.gkj)).isChecked();
                    c10hkY3.n = true;
                    Collection collectionValues = ((LinkedHashMap) c10hkY3.o).values();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        String aid = ((Aweme) it.next()).getAid();
                        if (aid != null) {
                            arrayList.add(aid);
                        }
                    }
                    String value2 = c10hkY3.g.getValue();
                    if (value2 != null) {
                        boolean z = !zIsChecked;
                        List disableIds = (List) c10hkY3.j.getValue();
                        if (disableIds == null) {
                            disableIds = CollectionsKt__CollectionsKt.emptyList();
                        }
                        Intrinsics.checkNotNullParameter(disableIds, "disableIds");
                        Disposable disposableSubscribe = C09H3.LIZIZ(FavoritesFolderApi.LJFF(FavoritesMaintainAction.CREATE, value2, null, null, arrayList, Boolean.valueOf(z), disableIds, null, 140)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(c10hkY3, 293), 42), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(c10hkY3, 294), 42));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        c10hkY3.Yk1(disposableSubscribe);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c10hj.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.auto_group.CollectFolderAutoGroupActivity$initView$4", "com_ss_android_ugc_aweme_favorites_auto_group_CollectFolderAutoGroupActivity$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Y3().f.observe(this, new C1308304xS(new ALambdaS922S0100000_38(this, 289)));
        Y3().g.observe(this, new C1308304xS(new ALambdaS922S0100000_38(this, 290)));
        Y3().k.observe(this, new C1308304xS(new ALambdaS897S0100000_13(this, 149)));
        Y3().f3890m.observe(this, new C1308304xS(new ALambdaS922S0100000_38(this, 291)));
        Y3().j.observe(this, new C1308304xS(new ALambdaS922S0100000_38(this, 292)));
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(DmtStatusView.Builder.createDefaultBuilder(this));
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showLoading();
        ((RecyclerView) _$_findCachedViewById(R.id.wpm)).addItemDecoration(C19270310Kk.LIZIZ.LJJIJL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        String stringExtra = getIntent().getStringExtra("tag_name");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (!C1020003s3.LIZ(stringExtra, "创作灵感")) {
            ((DuxSwitch) _$_findCachedViewById(R.id.gkj)).setChecked(true);
        }
        Y3().g.setValue(stringExtra);
        C10HK c10hkY3 = Y3();
        c10hkY3.getClass();
        AwemeFeedApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(AwemeFeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Disposable disposableSubscribe = C09H3.LIZIZ(((AwemeFeedApi) objCreate).getAwemeCollection(0L, 20, 0L, stringExtra)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(c10hkY3, 295), 42), new AConsumerS125S0100000_38(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.favorites.auto_group.CollectionFolderAutoGroupViewModel$getRecommendVideos$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CollectionFolderAutoGroupViewModel#getRecommendVideos err=");
                sb.append(th.getMessage());
                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 42));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        c10hkY3.Yk1(disposableSubscribe);
        C10HK c10hkY32 = Y3();
        String stringExtra2 = getIntent().getStringExtra("enter_from");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        c10hkY32.getClass();
        c10hkY32.h = str;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CollectFolderAutoGroupActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
