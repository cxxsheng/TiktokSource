package com.ss.android.ugc.aweme.commerce.sdk.tagdetail;

import X.AbstractActivityC336610D1k;
import X.C0O4A;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C20632215hd;
import X.C20632315he;
import X.C20632815hj;
import X.InterfaceC13356054l;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS9S0000000_42;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.shopping.api.IMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailActivity;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailState;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS1026S0100000_42;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@BtmPage("a1.b4131")
/* loaded from: classes38.dex */
public final class TagDetailActivity extends AbstractActivityC336610D1k {
    public Map<Integer, View> b = new LinkedHashMap();
    public final C20632815hj c;
    public final lifecycleAwareLazy d;
    public boolean e;
    public long f;
    public int g;

    static {
        BtmSDK.INSTANCE.registerPageClass(TagDetailActivity.class, "a1.b4131", true);
    }

    public final TagDetailVM X3() {
        return (TagDetailVM) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C20632215hd c20632215hdLIZ = TagDetailPerformanceMonitorKt.LIZ();
        c20632215hdLIZ.LIZIZ.clear();
        c20632215hdLIZ.LIZJ.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        this.f = System.currentTimeMillis();
    }

    public TagDetailActivity() {
        new TageDetailHeaderFragment();
        this.c = new C20632815hj(this);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(TagDetailVM.class);
        this.d = new lifecycleAwareLazy(this, new ALambdaS128S0400000_7(this, orCreateKotlinClass, AFLambdaS457S0000000_42.get$arr$(15), orCreateKotlinClass, 35));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C20632215hd c20632215hdLIZ = TagDetailPerformanceMonitorKt.LIZ();
        c20632215hdLIZ.getClass();
        if (C20632215hd.LIZIZ() && !c20632215hdLIZ.LJ.contains("ec_tag_detail")) {
            IMonitorService iMonitorService = c20632215hdLIZ.LJI;
            if (iMonitorService != null) {
                iMonitorService.startPerformanceMonitor("ec_tag_detail");
            }
            c20632215hdLIZ.LJ.add("ec_tag_detail");
        }
        C20632215hd c20632215hdLIZ2 = TagDetailPerformanceMonitorKt.LIZ();
        c20632215hdLIZ2.getClass();
        if (C20632215hd.LIZIZ() && !c20632215hdLIZ2.LJFF.contains("ec_tag_detail")) {
            IMonitorService iMonitorService2 = c20632215hdLIZ2.LJI;
            if (iMonitorService2 != null) {
                iMonitorService2.stopExceptionMonitor("ec_tag_detail");
            }
            c20632215hdLIZ2.LJ.add("ec_tag_detail");
        }
    }

    @Override // X.AbstractActivityC336610D1k, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.f;
        TagDetailVM tagDetailVMX3 = X3();
        int i = X3().e;
        tagDetailVMX3.getClass();
        final String strYk1 = TagDetailVM.Yk1(i);
        new C0O4A(jCurrentTimeMillis, strYk1) { // from class: X.15hD
            public final long LJ;
            public final String LJFF;

            @Override // X.C0O4A
            public final void LJ() {
                InterfaceC344160DUl.LIZ.getClass();
                C0DPF c0dpf = C344140DUj.LIZIZ;
                LIZJ("page_name", "ecom_tag", c0dpf);
                LIZJ("ecom_tag_type", this.LJFF, c0dpf);
                LIZJ("duration", String.valueOf(this.LJ), c0dpf);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("stay_page");
                Intrinsics.checkNotNullParameter(strYk1, "ecomTagType");
                this.LJ = jCurrentTimeMillis;
                this.LJFF = strYk1;
            }
        }.LJI();
        C20632215hd c20632215hdLIZ = TagDetailPerformanceMonitorKt.LIZ();
        c20632215hdLIZ.getClass();
        if (C20632215hd.LIZIZ() && c20632215hdLIZ.LJ.contains("ec_tag_detail")) {
            IMonitorService iMonitorService = c20632215hdLIZ.LJI;
            if (iMonitorService != null) {
                iMonitorService.stopPerformanceMonitor("ec_tag_detail");
            }
            c20632215hdLIZ.LJ.remove("ec_tag_detail");
        }
        C20632215hd c20632215hdLIZ2 = TagDetailPerformanceMonitorKt.LIZ();
        c20632215hdLIZ2.getClass();
        if (C20632215hd.LIZIZ() && c20632215hdLIZ2.LJFF.contains("ec_tag_detail")) {
            IMonitorService iMonitorService2 = c20632215hdLIZ2.LJI;
            if (iMonitorService2 != null) {
                iMonitorService2.stopExceptionMonitor("ec_tag_detail");
            }
            c20632215hdLIZ2.LJ.remove("ec_tag_detail");
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.tagdetail.TagDetailActivity", "com_ss_android_ugc_aweme_commerce_sdk_tagdetail_TagDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.tagdetail.TagDetailActivity", "com_ss_android_ugc_aweme_commerce_sdk_tagdetail_TagDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewFindViewById = this.b.get(Integer.valueOf(i));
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = TagDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        TagDetailPerformanceMonitorKt.LIZ().LIZ("duration");
        Intent intent = getIntent();
        if (intent != null) {
            X3().d = intent.getStringExtra("id");
            X3().e = intent.getIntExtra("type", 1);
            X3().f = intent.getStringExtra("keyword");
            X3().i = intent.getIntExtra("style", 0);
            X3().g = intent.getStringExtra("aweme_id");
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0781);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setAdapter(this.c);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) this, 3, 1, false);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.15hg
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                TagDetailActivity tagDetailActivity = this.LIZ;
                if (!tagDetailActivity.e) {
                    return 3;
                }
                if (tagDetailActivity.c.w && i == 0) {
                    return 3;
                }
                return 1;
            }
        });
        recyclerView.setLayoutManager(gridLayoutManager);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05UR
            public final boolean a = true;
            public final int b = 3;
            public final int c = 5;

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (this.a) {
                    if (childAdapterPosition == 0) {
                        return;
                    } else {
                        childAdapterPosition--;
                    }
                }
                int i = this.b;
                if (childAdapterPosition / i > 0) {
                    outRect.top = this.c;
                }
                int i2 = this.c;
                int i3 = ((i - 1) * i2) / i;
                int i4 = 0;
                if (childAdapterPosition % i == 0) {
                    i4 = i3;
                    i3 = 0;
                } else if (childAdapterPosition % i != i - 1) {
                    int i5 = i2 - i3;
                    i4 = i3 - i5;
                    i3 = i5;
                }
                outRect.left = i3;
                outRect.right = i4;
            }
        });
        this.c.o = new InterfaceC1512505pI() { // from class: X.15hh
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                this.a.X3().Zk1();
            }
        };
        RecyclerView.ItemAnimator itemAnimator = ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setChangeDuration(0L);
        }
        this.c.x = new InterfaceC13356054l() { // from class: X.15hi
            @Override // X.InterfaceC13356054l
            public final void LIZ(int i, View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                TagDetailActivity tagDetailActivity = this.LIZ;
                Aweme awemeLIZ = tagDetailActivity.X3().b.get(i).LIZ();
                if (awemeLIZ != null) {
                    C562600LvD.LIZ = new C20633515hq(tagDetailActivity.X3());
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(tagDetailActivity, "aweme://aweme/detail/");
                    smartRouteBuildRoute.withParam("id", awemeLIZ.getAid());
                    smartRouteBuildRoute.withParam("video_from", "from_tag_detail");
                    smartRouteBuildRoute.open();
                }
            }
        };
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).addOnScrollListener(new ASListenerS9S0000000_42(1));
        ISubscriber.DefaultImpls.selectSubscribe$default(this, X3(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailActivity$subscribeRefresh$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((TagDetailState) obj).getCursor());
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailActivity$subscribeRefresh$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((TagDetailState) obj).isHeaderReady());
            }
        }, null, new ALambdaS1026S0100000_42(this, 7), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, X3(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailActivity$subscribeRefresh$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((TagDetailState) obj).isVideoLoadingMore());
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailActivity$subscribeRefresh$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((TagDetailState) obj).isHeaderReady());
            }
        }, null, new ALambdaS1026S0100000_42(this, 8), 4, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, X3(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailActivity$subscribeRefresh$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((TagDetailState) obj).getHasMore());
            }
        }, null, new ALambdaS979S0100000_42(this, 36), 2, null);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, X3(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.tagdetail.TagDetailActivity$subscribeRefresh$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((TagDetailState) obj).getTagDetailHeadResponse();
            }
        }, null, new ALambdaS979S0100000_42(this, 35), 2, null);
        X3().Zk1();
        TagDetailPerformanceMonitorKt.LIZ().LIZ("api_duration_related_video");
        if (TiktokSkinHelper.isNightMode()) {
            ((ImageView) _$_findCachedViewById(R.id.back_btn)).setImageResource(R.drawable.__res_0x7f081277);
        } else {
            ((ImageView) _$_findCachedViewById(R.id.back_btn)).setImageResource(R.drawable.__res_0x7f081276);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, 1649));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.y5z), null);
        String str = X3().d;
        TagDetailVM tagDetailVMX3 = X3();
        int i = X3().e;
        tagDetailVMX3.getClass();
        String strYk1 = TagDetailVM.Yk1(i);
        String str2 = X3().f;
        C20632315he c20632315he = new C20632315he();
        c20632315he.LJ = str;
        c20632315he.LJFF = strYk1;
        c20632315he.LJI = str2;
        c20632315he.LJI();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TagDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
