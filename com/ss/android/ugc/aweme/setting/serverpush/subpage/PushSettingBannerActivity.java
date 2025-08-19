package com.ss.android.ugc.aweme.setting.serverpush.subpage;

import X.C0W4I;
import X.C0W5K;
import X.C0W5M;
import X.C0W6B;
import X.C0W6I;
import X.C1029160cmN;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C821480W4h;
import Y.ACListenerS12S0400000_19;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0500000_19;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes13.dex */
public final class PushSettingBannerActivity extends AmeSSActivity {
    public static final /* synthetic */ int A = 0;
    public View a;
    public ViewGroup b;
    public View c;
    public final Map<String, Boolean> d = new LinkedHashMap();
    public Map<PushSettingHelper.ReceiveType, LinearLayout> e = new LinkedHashMap();
    public C0W6I f;
    public C0W5K g;
    public CommonItemView h;
    public LinearLayout i;
    public LinearLayout j;
    public LinearLayout k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public CommonItemView f12276m;
    public CommonItemView n;
    public CommonItemView o;
    public CommonItemView p;
    public CommonItemView q;
    public CommonItemView r;
    public CommonItemView s;

    /* renamed from: t, reason: collision with root package name */
    public CommonItemView f12277t;
    public CommonItemView u;
    public CommonItemView v;
    public CommonItemView w;
    public CommonItemView x;
    public CommonItemView y;
    public CommonItemView z;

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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ser6.sub1.PushSettingBannerActivity", "com_ss_android_ugc_aweme_setting_serverpush_subpage_PushSettingBannerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ser6.sub1.PushSettingBannerActivity", "com_ss_android_ugc_aweme_setting_serverpush_subpage_PushSettingBannerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
        View viewFindViewById = findViewById(R.id.container);
        if (viewFindViewById != null) {
            viewFindViewById.setFitsSystemWindows(false);
        }
    }

    public final void initView() {
        int iLLLFFI;
        int iLLLF;
        int iLLLFF;
        int iLLLIIL;
        int iLLLFZ;
        int iLLLIILIL;
        int iLLLILZ;
        int iLLLI;
        int iLLLL;
        int iLLLJL;
        int i;
        int i2;
        final Map<PushSettingHelper.ReceiveType, LinearLayout> map;
        boolean z;
        MutableLiveData<PushSettings> mutableLiveData = C821480W4h.LIZ;
        PushSettings value = mutableLiveData.getValue();
        Map<PushSettingHelper.ReceiveType, LinearLayout> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(PushSettingHelper.ReceiveType.ALL, this.i), TuplesKt.to(PushSettingHelper.ReceiveType.ONLY_FOLLOWEE, this.j), TuplesKt.to(PushSettingHelper.ReceiveType.ONLY_FRIEND, this.k), TuplesKt.to(PushSettingHelper.ReceiveType.NONE, this.l));
        this.e = mapMutableMapOf;
        PushSettingHelper pushSettingHelper = PushSettingHelper.LIZ;
        C0W5K c0w5k = this.g;
        C0W6I c0w6i = this.f;
        CommonItemView commonItemView = this.h;
        List sections = CollectionsKt___CollectionsKt.toList(mapMutableMapOf.values());
        pushSettingHelper.getClass();
        Intrinsics.checkNotNullParameter(sections, "sections");
        PushSettings value2 = mutableLiveData.getValue();
        if (commonItemView != null) {
            if (value2 != null && (value2.q() == 0 || value2.q() == 1)) {
                z = true;
            } else {
                z = false;
            }
            commonItemView.setChecked(z);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS12S0400000_19(commonItemView, c0w6i, c0w5k, sections, 3));
        }
        for (Map.Entry<PushSettingHelper.ReceiveType, LinearLayout> entry : this.e.entrySet()) {
            PushSettingHelper.ReceiveType receiveType = entry.getKey();
            LinearLayout value3 = entry.getValue();
            PushSettingHelper pushSettingHelper2 = PushSettingHelper.LIZ;
            C0W5K c0w5k2 = this.g;
            C0W6I c0w6i2 = this.f;
            Map<PushSettingHelper.ReceiveType, LinearLayout> map2 = this.e;
            pushSettingHelper2.getClass();
            Intrinsics.checkNotNullParameter(map2, "map");
            Intrinsics.checkNotNullParameter(receiveType, "receiveType");
            MutableLiveData<PushSettings> mutableLiveData2 = C821480W4h.LIZ;
            PushSettings value4 = mutableLiveData2.getValue();
            if (value4 != null && value4.LLLILZLLLI() == receiveType.getValue()) {
                PushSettingHelper.LJII(CollectionsKt___CollectionsKt.toList(map2.values()));
                PushSettingHelper.LJIIJ(value3, 1);
            }
            if (value3 != null) {
                map = map2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(value3, new ACListenerS4S0500000_19(map2, value3, c0w6i2, receiveType, c0w5k2, 2));
            } else {
                map = map2;
            }
            mutableLiveData2.observe(this, new C1029160cmN(new Function1<PushSettings, Unit>() { // from class: com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper$processItemForShortcutInner$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PushSettings pushSettings) {
                    int value5;
                    PushSettings pushSettings2 = pushSettings;
                    Map<String, PushSettingHelper.NameType> mapLIZIZ = PushSettingHelper.LIZIZ();
                    List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new PushSettingHelper.NameType[]{PushSettingHelper.NameType.INSIDE_MAIN, PushSettingHelper.NameType.INSIDE_IM, PushSettingHelper.NameType.INSIDE_MALL, PushSettingHelper.NameType.INSIDE_RECOMMEND});
                    Map<PushSettingHelper.ReceiveType, LinearLayout> map3 = map;
                    for (Object obj : listListOf) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, PushSettingHelper.NameType> entry2 : mapLIZIZ.entrySet()) {
                            if (entry2.getValue() == obj) {
                                linkedHashMap.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        Set setKeySet = linkedHashMap.keySet();
                        PushSettingHelper.LIZ.getClass();
                        if (!PushSettingHelper.LIZJ(setKeySet, pushSettings2)) {
                            PushSettingHelper.LJII(CollectionsKt___CollectionsKt.toList(map3.values()));
                            if (pushSettings2 != null) {
                                value5 = pushSettings2.LLLILZLLLI();
                            } else {
                                value5 = PushSettingHelper.ReceiveType.UNSELECTED.getValue();
                            }
                            PushSettingHelper.LJIIIZ(value5, map3);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }));
        }
        CommonItemView commonItemView2 = this.o;
        if (commonItemView2 != null) {
            if (value != null && value.LLIIII() == 1) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            commonItemView2.setVisibility(i2);
        }
        C0W4I[] c0w4iArr = new C0W4I[10];
        CommonItemView commonItemView3 = this.n;
        if (value != null) {
            iLLLFFI = value.LLLFFI();
        } else {
            iLLLFFI = 0;
        }
        c0w4iArr[0] = new C0W4I(iLLLFFI, commonItemView3, "inner_digg_push");
        CommonItemView commonItemView4 = this.o;
        if (value != null) {
            iLLLF = value.LLLF();
        } else {
            iLLLF = 0;
        }
        c0w4iArr[1] = new C0W4I(iLLLF, commonItemView4, "inner_collect_push");
        CommonItemView commonItemView5 = this.p;
        if (value != null) {
            iLLLFF = value.LLLFF();
        } else {
            iLLLFF = 0;
        }
        c0w4iArr[2] = new C0W4I(iLLLFF, commonItemView5, "inner_comment_push");
        CommonItemView commonItemView6 = this.q;
        if (value != null) {
            iLLLIIL = value.LLLIIL();
        } else {
            iLLLIIL = 0;
        }
        c0w4iArr[3] = new C0W4I(iLLLIIL, commonItemView6, "inner_mention_push");
        CommonItemView commonItemView7 = this.r;
        if (value != null) {
            iLLLFZ = value.LLLFZ();
        } else {
            iLLLFZ = 0;
        }
        c0w4iArr[4] = new C0W4I(iLLLFZ, commonItemView7, "inner_follow_push");
        CommonItemView commonItemView8 = this.s;
        if (value != null) {
            iLLLIILIL = value.LLLIILIL();
        } else {
            iLLLIILIL = 0;
        }
        c0w4iArr[5] = new C0W4I(iLLLIILIL, commonItemView8, "inner_other_recommend_video_push");
        CommonItemView commonItemView9 = this.f12277t;
        if (value != null) {
            iLLLILZ = value.LLLILZ();
        } else {
            iLLLILZ = 0;
        }
        c0w4iArr[6] = new C0W4I(iLLLILZ, commonItemView9, "inner_profile_visitor_push");
        CommonItemView commonItemView10 = this.u;
        if (value != null) {
            iLLLI = value.LLLI();
        } else {
            iLLLI = 0;
        }
        c0w4iArr[7] = new C0W4I(iLLLI, commonItemView10, "inner_friend_online_push");
        CommonItemView commonItemView11 = this.v;
        if (value != null) {
            iLLLL = value.LLLL();
        } else {
            iLLLL = 0;
        }
        c0w4iArr[8] = new C0W4I(iLLLL, commonItemView11, "inner_update_video_push");
        CommonItemView commonItemView12 = this.w;
        if (value != null) {
            iLLLJL = value.LLLJL();
        } else {
            iLLLJL = 0;
        }
        c0w4iArr[9] = new C0W4I(iLLLJL, commonItemView12, "inner_update_live_push");
        for (C0W4I c0w4i : CollectionsKt__CollectionsKt.listOf((Object[]) c0w4iArr)) {
            PushSettingHelper pushSettingHelper3 = PushSettingHelper.LIZ;
            C0W5K c0w5k3 = this.g;
            C0W6I c0w6i3 = this.f;
            CommonItemView commonItemView13 = c0w4i.LIZ;
            String str = c0w4i.LIZIZ;
            int i3 = c0w4i.LIZJ;
            pushSettingHelper3.getClass();
            PushSettingHelper.LJ(this, c0w5k3, c0w6i3, commonItemView13, str, i3);
        }
        PushSettingHelper pushSettingHelper4 = PushSettingHelper.LIZ;
        Map<String, Boolean> map3 = this.d;
        C0W5K c0w5k4 = this.g;
        C0W6I c0w6i4 = this.f;
        CommonItemView commonItemView14 = this.f12276m;
        if (value != null && value.q() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        pushSettingHelper4.getClass();
        PushSettingHelper.LJI(map3, c0w5k4, c0w6i4, commonItemView14, "when_to_push", i);
        CommonItemView commonItemView15 = this.x;
        ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(this, 561);
        if (commonItemView15 != null) {
            PushSettingHelper.LJIIIIZZ(new ACListenerS40S0100000_2(aLambdaS850S0100000_19, 3757), commonItemView15);
        }
        CommonItemView commonItemView16 = this.y;
        ALambdaS850S0100000_19 aLambdaS850S0100000_192 = new ALambdaS850S0100000_19(this, 562);
        if (commonItemView16 != null) {
            PushSettingHelper.LJIIIIZZ(new ACListenerS40S0100000_2(aLambdaS850S0100000_192, 3757), commonItemView16);
        }
        CommonItemView commonItemView17 = this.z;
        ALambdaS850S0100000_19 aLambdaS850S0100000_193 = new ALambdaS850S0100000_19(this, 563);
        if (commonItemView17 != null) {
            PushSettingHelper.LJIIIIZZ(new ACListenerS40S0100000_2(aLambdaS850S0100000_193, 3757), commonItemView17);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Map map;
        String name = PushSettingBannerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d32e5);
        View viewFindViewById = findViewById(R.id.status_bar);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = StatusBarUtil.getStatusBarHeight();
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        } else {
            viewFindViewById = null;
        }
        this.a = viewFindViewById;
        TextView textView = (TextView) findViewById(R.id.title);
        if (textView != null) {
            textView.setText(R.string.__res_0x7f117d1c);
        }
        this.b = (ViewGroup) findViewById(R.id.sr_);
        View viewFindViewById2 = findViewById(R.id.back_btn);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(viewFindViewById2, this, 1011));
        } else {
            viewFindViewById2 = null;
        }
        this.c = viewFindViewById2;
        this.h = (CommonItemView) findViewById(R.id.mcn);
        this.i = (LinearLayout) findViewById(R.id.l98);
        this.j = (LinearLayout) findViewById(R.id.l9_);
        this.k = (LinearLayout) findViewById(R.id.l_a_res_0x7f0a5288);
        this.l = (LinearLayout) findViewById(R.id.l_d_res_0x7f0a528b);
        this.f12276m = (CommonItemView) findViewById(R.id.mfa);
        this.n = (CommonItemView) findViewById(R.id.mcb);
        this.o = (CommonItemView) findViewById(R.id.mb__res_0x7f0a5388);
        this.p = (CommonItemView) findViewById(R.id.mca);
        this.q = (CommonItemView) findViewById(R.id.mct);
        this.r = (CommonItemView) findViewById(R.id.mce);
        this.s = (CommonItemView) findViewById(R.id.mc5);
        this.f12277t = (CommonItemView) findViewById(R.id.mdl);
        this.u = (CommonItemView) findViewById(R.id.mcv);
        this.v = (CommonItemView) findViewById(R.id.mdk);
        this.w = (CommonItemView) findViewById(R.id.mcp);
        this.x = (CommonItemView) findViewById(R.id.mdd);
        this.y = (CommonItemView) findViewById(R.id.mcx);
        this.z = (CommonItemView) findViewById(R.id.mc6);
        this.g = new C0W5K((Object) null);
        this.f = new C0W6I(true, true);
        C0W5K c0w5k = this.g;
        if (c0w5k != null) {
            c0w5k.LJJ(new C0W5M() { // from class: X.0W4j
                @Override // X.C0W5M
                public final void onFailed(Exception exc) {
                    DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154, (Drawable) null);
                }

                @Override // X.C0W5M
                public final void onSuccess(PushSettings pushSettings) {
                    C821480W4h.LIZ.setValue(pushSettings);
                    PushSettingHelper.LIZ.getClass();
                    PushSettingHelper.LJIIL(pushSettings);
                    this.a.initView();
                }
            });
        }
        C0W6I c0w6i = this.f;
        if (c0w6i != null) {
            c0w6i.LJJ(new C0W6B() { // from class: X.0W4i
                @Override // X.C0W6B
                public final void onChangeFailed() {
                    ((LinkedHashMap) this.a.d).clear();
                    DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154, (Drawable) null);
                }

                @Override // X.C0W6B
                public final void onChangeSuccess() {
                    for (String str : ((LinkedHashMap) this.a.d).keySet()) {
                        Boolean bool = (Boolean) ((LinkedHashMap) this.a.d).get(str);
                        if (bool != null) {
                            C0W50.LIZLLL(str, bool.booleanValue(), "message_setting");
                        }
                    }
                    ((LinkedHashMap) this.a.d).clear();
                }
            });
        }
        initView();
        Serializable serializableExtra = getIntent().getSerializableExtra("mob_value");
        if (!(serializableExtra instanceof Map) || (map = (Map) serializableExtra) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PushSettingBannerActivity$initMob$1(map, null), 2, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PushSettingBannerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
