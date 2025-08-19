package com.ss.android.ugc.aweme.interaction.clonex.compose;

import X.C10D2;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1310404xn;
import X.C1AU0;
import X.C1AU3;
import X.C1AU4;
import X.C1AVY;
import X.C2183651ARk;
import X.C2184271ATu;
import X.InterfaceC2181411AIu;
import X.InterfaceC2183591ARe;
import X.InterfaceC2183671ARm;
import X.InterfaceC2184321ATz;
import Y.ACListenerS25S0200000_12;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS182S0100000_46;
import Y.ATListenerS650S0100000_46;
import Y.AUListenerS224S0200000_29;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.TopRecommendUserModel;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAvatarSettings;
import com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXAvatarComposeActivity;
import com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXAvatarComposeLayout;
import com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel;
import com.ss.android.ugc.aweme.interaction.clonex.compose.LightInteractView;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes42.dex */
public final class CloneXAvatarComposeActivity extends AmeActivity {
    public LightInteractView a;
    public ViewGroup b;
    public TextView e;
    public TextView f;
    public CloneXAvatarComposeLayout g;
    public TextView h;
    public View i;
    public View j;
    public ComposeUserModel k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f10936m;
    public String n;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 835));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 834));
    public final C1AU4 o = new InterfaceC2184321ATz() { // from class: X.1AU4
        @Override // X.InterfaceC2184321ATz
        public final void LIZJ(ComposeUserModel composeUserModel) {
            Intrinsics.checkNotNullParameter(composeUserModel, "composeUserModel");
            C1AUM.LIZIZ.LJFF(this.LIZ, composeUserModel.LJ(), "friends_avatar_aggregate");
        }

        @Override // X.InterfaceC2184321ATz
        public final void LIZ(ComposeUserModel model) {
            String str;
            Intrinsics.checkNotNullParameter(model, "model");
            C1AUM c1aum = C1AUM.LIZIZ;
            CloneXAvatarComposeActivity cloneXAvatarComposeActivity = this.LIZ;
            User userLJ = model.LJ();
            String str2 = this.LIZ.n;
            if (str2 != null && str2.length() != 0) {
                str = this.LIZ.n;
                if (str == null) {
                    str = "";
                }
            } else {
                str = "message";
            }
            c1aum.LIZ(cloneXAvatarComposeActivity, str, "friends_avatar_aggregate_guide", null, userLJ, false);
        }

        @Override // X.InterfaceC2184321ATz
        public final void LIZIZ(ComposeUserModel composeUserModel) {
            Bundle bundle;
            String str;
            Intrinsics.checkNotNullParameter(composeUserModel, "composeUserModel");
            Intent intent = this.LIZ.getIntent();
            if (intent == null || (bundle = intent.getExtras()) == null) {
                bundle = new Bundle();
            }
            String str2 = this.LIZ.n;
            if (str2 != null && str2.length() != 0) {
                str = this.LIZ.n;
                if (str == null) {
                    str = "";
                }
            } else {
                str = "message";
            }
            bundle.putString("enter_from", str);
            bundle.putString("enter_method", "friends_avatar_aggregate");
            C1AUM c1aum = C1AUM.LIZIZ;
            CloneXAvatarComposeActivity cloneXAvatarComposeActivity = this.LIZ;
            User userLIZJ = C10W6.LIZJ();
            Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
            c1aum.LIZLLL(cloneXAvatarComposeActivity, userLIZJ, composeUserModel.LJ(), bundle);
        }
    };
    public final C1AU3 p = new InterfaceC2181411AIu() { // from class: X.1AU3
        @Override // X.InterfaceC2181411AIu
        public final void LIZJ(View view, ComposeUserModel composeUserModel) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(composeUserModel, "composeUserModel");
            C1AUM.LIZIZ.LJFF(this.LIZ, composeUserModel.LJ(), "friends_avatar_aggregate");
        }

        @Override // X.InterfaceC2181411AIu
        public final void LIZIZ(View view, ComposeUserModel composeUserModel) {
            Bundle bundle;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(composeUserModel, "composeUserModel");
            String str = "message";
            String str2 = "";
            if (C1AVY.b.LJIIIZ().LJ()) {
                Intent intent = this.LIZ.getIntent();
                if (intent == null || (bundle = intent.getExtras()) == null) {
                    bundle = new Bundle();
                }
                String str3 = this.LIZ.n;
                if (str3 != null && str3.length() != 0 && (str = this.LIZ.n) == null) {
                    str = "";
                }
                bundle.putString("enter_from", str);
                String str4 = this.LIZ.f10936m;
                if (str4 != null && str4.length() != 0) {
                    String str5 = this.LIZ.f10936m;
                    if (str5 != null) {
                        str2 = str5;
                    }
                } else {
                    str2 = "friends_avatar_aggregate_emotion";
                }
                bundle.putString("enter_method", str2);
                C1AUM.LIZIZ.LJII(this.LIZ, composeUserModel.LJ(), bundle);
                return;
            }
            C1AUM c1aum = C1AUM.LIZIZ;
            CloneXAvatarComposeActivity cloneXAvatarComposeActivity = this.LIZ;
            User userLJ = composeUserModel.LJ();
            String str6 = this.LIZ.n;
            if (str6 != null && str6.length() != 0 && (str = this.LIZ.n) == null) {
                str = "";
            }
            c1aum.LIZ(cloneXAvatarComposeActivity, str, "friends_avatar_aggregate_guide", null, userLJ, false);
        }

        @Override // X.InterfaceC2181411AIu
        public final void LIZLLL(View view, ComposeUserModel composeUserModel) {
            String stringExtra;
            Bundle extras;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(composeUserModel, "composeUserModel");
            C1AVR c1avrLJIIIZ = C1AVY.b.LJIIIZ();
            String str = "";
            String str2 = "message";
            if (c1avrLJIIIZ.LJ()) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ, "//avatar/duet");
                Intent intent = this.LIZ.getIntent();
                if (intent != null && (extras = intent.getExtras()) != null) {
                    smartRouteBuildRoute.withParam(extras);
                }
                String str3 = this.LIZ.n;
                if (str3 == null || str3.length() == 0) {
                    str = "message";
                } else {
                    String str4 = this.LIZ.n;
                    if (str4 != null) {
                        str = str4;
                    }
                }
                smartRouteBuildRoute.withParam("enter_from", str);
                smartRouteBuildRoute.withParam("enter_method", "friends_avatar_aggregate");
                smartRouteBuildRoute.withParam("uid", composeUserModel.LJ().getUid());
                smartRouteBuildRoute.open();
                return;
            }
            Intent intent2 = this.LIZ.getIntent();
            if (intent2 != null) {
                stringExtra = intent2.getStringExtra("close_page_after_done");
            } else {
                stringExtra = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(stringExtra, ProfileManager.VERSION);
            User user = c1avrLJIIIZ.LIZJ;
            if (user == null) {
                return;
            }
            CloneXAvatarComposeActivity cloneXAvatarComposeActivity = this.LIZ;
            C1AUM c1aum = C1AUM.LIZIZ;
            String str5 = cloneXAvatarComposeActivity.n;
            if (str5 != null && str5.length() != 0 && (str2 = cloneXAvatarComposeActivity.n) == null) {
                str2 = "";
            }
            c1aum.LIZ(cloneXAvatarComposeActivity, str2, "friends_avatar_aggregate", null, user, zAreEqual);
        }

        @Override // X.InterfaceC2181411AIu
        public final void LJ(View view, ComposeUserModel composeUserModel) {
            User user;
            String secUid;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(composeUserModel, "composeUserModel");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ, "//user/profile");
            smartRouteBuildRoute.withParam("uid", composeUserModel.LIZLLL());
            User user2 = composeUserModel.LIZ;
            if ((user2 == null || (secUid = user2.getSecUid()) == null) && ((user = composeUserModel.LIZLLL) == null || (secUid = user.getSecUid()) == null)) {
                secUid = "";
            }
            smartRouteBuildRoute.withParam("sec_user_id", secUid);
            smartRouteBuildRoute.withParam("extra_from_event_enter_from", "friends_avatar_aggregate");
            smartRouteBuildRoute.open();
            String destUid = composeUserModel.LIZLLL();
            Intrinsics.checkNotNullParameter(destUid, "destUid");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "message"), TuplesKt.to("enter_method", "friends_avatar_aggregate"), TuplesKt.to("relation_tag", "2"), TuplesKt.to("to_user_id", destUid)), "com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAppearanceUtils", "com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAppearanceUtils", "mobEnterPersonalDetails", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }

        @Override // X.InterfaceC2181411AIu
        public final void LIZ(View view, ComposeUserModel composeUserModel, boolean z) {
            Bundle bundle;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(composeUserModel, "composeUserModel");
            String str = "message";
            String str2 = "";
            if (C1AVY.b.LJIIIZ().LJ()) {
                Intent intent = this.LIZ.getIntent();
                if (intent == null || (bundle = intent.getExtras()) == null) {
                    bundle = new Bundle();
                }
                String str3 = this.LIZ.n;
                if (str3 != null && str3.length() != 0 && (str = this.LIZ.n) == null) {
                    str = "";
                }
                bundle.putString("enter_from", str);
                String str4 = this.LIZ.f10936m;
                if (str4 != null && str4.length() != 0) {
                    String str5 = this.LIZ.f10936m;
                    if (str5 != null) {
                        str2 = str5;
                    }
                } else {
                    str2 = "friends_avatar_aggregate_costume";
                }
                bundle.putString("enter_method", str2);
                if (z) {
                    C1AUM.LIZIZ.LJIIIZ(this.LIZ, composeUserModel.LJ(), this.LIZ.l, bundle);
                    return;
                } else {
                    C1AUM.LIZIZ.LJI(this.LIZ, composeUserModel.LJ(), bundle);
                    return;
                }
            }
            C1AUM c1aum = C1AUM.LIZIZ;
            CloneXAvatarComposeActivity cloneXAvatarComposeActivity = this.LIZ;
            User userLJ = composeUserModel.LJ();
            String str6 = this.LIZ.n;
            if (str6 != null && str6.length() != 0 && (str = this.LIZ.n) == null) {
                str = "";
            }
            c1aum.LIZ(cloneXAvatarComposeActivity, str, "friends_avatar_aggregate_guide", null, userLJ, false);
        }
    };

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.slide_out_right);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.int1.clo4.com28.CloneXAvatarComposeActivity", "com_ss_android_ugc_aweme_interaction_clonex_compose_CloneXAvatarComposeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.int1.clo4.com28.CloneXAvatarComposeActivity", "com_ss_android_ugc_aweme_interaction_clonex_compose_CloneXAvatarComposeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(ComposeUserModel composeUserModel) {
        if (composeUserModel.LIZJ) {
            if (C1AVY.b.LJIIIZ().LJ()) {
                LightInteractView lightInteractView = this.a;
                if (lightInteractView != null) {
                    lightInteractView.setVisibility(0);
                }
                TextView textView = this.h;
                if (textView != null) {
                    textView.setVisibility(8);
                    return;
                }
                return;
            }
            LightInteractView lightInteractView2 = this.a;
            if (lightInteractView2 != null) {
                lightInteractView2.setVisibility(4);
            }
            TextView textView2 = this.h;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(0);
            return;
        }
        LightInteractView lightInteractView3 = this.a;
        if (lightInteractView3 != null) {
            lightInteractView3.setVisibility(0);
        }
        TextView textView3 = this.h;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        List arrayList;
        C2183651ARk avatarComposeRecyclerView;
        C2183651ARk avatarComposeRecyclerView2;
        String name = CloneXAvatarComposeActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0fe3);
        this.n = getIntent().getStringExtra("enter_from");
        this.f10936m = getIntent().getStringExtra("enter_method");
        this.l = getIntent().getStringExtra("act_tab");
        String str = this.n;
        String str2 = "unknown";
        if (str == null) {
            str = "unknown";
        }
        String str3 = this.f10936m;
        if (str3 != null) {
            str2 = str3;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_avatar_aggregate_page", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", str), TuplesKt.to("enter_method", str2)), "com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAppearanceUtils", "com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAppearanceUtils", "enterCloneXAvatarAggregatePage", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentStatusBar();
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.titleBarMarginTop(R.id.vv7);
        immersionBarWith.init();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.anp), new ACListenerS40S0100000_2(this, 2985));
        this.e = (TextView) findViewById(R.id.title);
        this.f = (TextView) findViewById(R.id.uun);
        this.a = (LightInteractView) findViewById(R.id.orc);
        String str4 = this.l;
        if (str4 != null && str4.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (StringsKt__StringsJVMKt.equals$default(this.l, "emotion", false, 2, null)) {
                LightInteractView lightInteractView = this.a;
                if (lightInteractView != null) {
                    lightInteractView.q = true;
                    lightInteractView.p = false;
                }
            } else {
                LightInteractView lightInteractView2 = this.a;
                if (lightInteractView2 != null) {
                    lightInteractView2.q = false;
                    lightInteractView2.p = true;
                }
            }
        }
        LightInteractView lightInteractView3 = this.a;
        if (lightInteractView3 != null) {
            lightInteractView3.setOnBtnClickListener(this.p);
        }
        LightInteractView lightInteractView4 = this.a;
        if (lightInteractView4 != null) {
            lightInteractView4.setOnInteractListener(new InterfaceC2183591ARe() { // from class: X.1AUO
                public ComposeUserModel LIZ;
                public C1ARU LIZIZ;
                public long LIZJ;

                @Override // X.InterfaceC2183591ARe
                public final void LIZ(ComposeUserModel composeUserModel, C1ARU lightInteractModel) {
                    String str5;
                    String str6;
                    View currentCenterViewLock;
                    ValueAnimator valueAnimator;
                    Intrinsics.checkNotNullParameter(composeUserModel, "composeUserModel");
                    Intrinsics.checkNotNullParameter(lightInteractModel, "lightInteractModel");
                    boolean z2 = !Intrinsics.areEqual(this.LIZ, composeUserModel);
                    boolean z3 = !Intrinsics.areEqual(this.LIZIZ, lightInteractModel);
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (!z2 && !z3 && TimeUnit.MILLISECONDS.toSeconds(jElapsedRealtime - this.LIZJ) <= RangesKt___RangesKt.coerceAtLeast(1, CloneXVirtualAvatarSettings.LIZ().getLightInteractPeriod())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onInteract time is to shot or not changed =");
                        sb.append(z2);
                        sb.append(',');
                        sb.append(z3);
                        C1783520wP5.LIZ("CloneXAvatarComposeActivity", StringBuilderCache.release(sb));
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap.put("previous_page", "message");
                        linkedHashMap.put("chat_type", "private");
                        linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, "lite_interaction");
                        if (composeUserModel.LJI()) {
                            str5 = ProfileManager.VERSION;
                        } else {
                            str5 = "0";
                        }
                        linkedHashMap.put("is_avatar", str5);
                        linkedHashMap2.putAll(linkedHashMap);
                        ILightInteractionService interactionService = IMProxy.get().getInteractionService();
                        C1735060v8v c1735060v8v = new C1735060v8v();
                        c1735060v8v.LIZJ(lightInteractModel.LIZ());
                        c1735060v8v.LJIILIIL(composeUserModel.LIZLLL());
                        C1734970v8m c1734970v8m = new C1734970v8m((String) null, (String) null, 7);
                        CloneXAvatarComposeActivity cloneXAvatarComposeActivity = this.LIZLLL;
                        String str7 = cloneXAvatarComposeActivity.n;
                        if (str7 != null && str7.length() != 0) {
                            str6 = cloneXAvatarComposeActivity.n;
                        } else {
                            str6 = "friends_avatar_aggregate";
                        }
                        c1734970v8m.LIZIZ = str6;
                        c1734970v8m.LIZ = "avatar_lite_interaction";
                        c1734970v8m.LIZJ = linkedHashMap;
                        c1734970v8m.LIZLLL = linkedHashMap2;
                        c1735060v8v.LJI(c1734970v8m);
                        interactionService.LIZJ(c1735060v8v.LIZ());
                        this.LIZJ = jElapsedRealtime;
                        this.LIZ = composeUserModel;
                        this.LIZIZ = lightInteractModel;
                    }
                    CloneXAvatarComposeLayout cloneXAvatarComposeLayout = this.LIZLLL.g;
                    if (cloneXAvatarComposeLayout != null && (currentCenterViewLock = cloneXAvatarComposeLayout.getCurrentCenterViewLock()) != null) {
                        ValueAnimator valueAnimator2 = cloneXAvatarComposeLayout.h;
                        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = cloneXAvatarComposeLayout.h) != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.8f, 1.0f);
                        cloneXAvatarComposeLayout.h = valueAnimatorOfFloat;
                        if (valueAnimatorOfFloat != null) {
                            valueAnimatorOfFloat.setDuration(120L);
                        }
                        ValueAnimator valueAnimator3 = cloneXAvatarComposeLayout.h;
                        if (valueAnimator3 != null) {
                            valueAnimator3.addUpdateListener(new AUListenerS224S0200000_29(cloneXAvatarComposeLayout, currentCenterViewLock, 7));
                        }
                        ValueAnimator valueAnimator4 = cloneXAvatarComposeLayout.h;
                        if (valueAnimator4 != null) {
                            valueAnimator4.setStartDelay(555L);
                        }
                        ValueAnimator valueAnimator5 = cloneXAvatarComposeLayout.h;
                        if (valueAnimator5 != null) {
                            valueAnimator5.start();
                        }
                    }
                }
            });
        }
        this.b = (ViewGroup) findViewById(R.id.wg4);
        TextView textView = (TextView) findViewById(R.id.fd3);
        this.h = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS25S0200000_12(textView, this, 19));
        }
        this.i = findViewById(R.id.om4);
        this.j = findViewById(R.id.v9_);
        CloneXAvatarComposeLayout cloneXAvatarComposeLayout = (CloneXAvatarComposeLayout) findViewById(R.id.dwg);
        this.g = cloneXAvatarComposeLayout;
        if (cloneXAvatarComposeLayout != null && (avatarComposeRecyclerView2 = cloneXAvatarComposeLayout.getAvatarComposeRecyclerView()) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(avatarComposeRecyclerView2, new ATListenerS650S0100000_46(this, 11));
        }
        CloneXAvatarComposeLayout cloneXAvatarComposeLayout2 = this.g;
        if (cloneXAvatarComposeLayout2 != null && (avatarComposeRecyclerView = cloneXAvatarComposeLayout2.getAvatarComposeRecyclerView()) != null) {
            avatarComposeRecyclerView.setOnLayoutListener(new InterfaceC2183671ARm() { // from class: X.1ARh
                @Override // X.InterfaceC2183671ARm
                public final void LIZ(Point point) {
                    Intrinsics.checkNotNullParameter(point, "point");
                    LightInteractView lightInteractView5 = this.LIZ.a;
                    if (lightInteractView5 != null) {
                        lightInteractView5.setInteractPoint(point);
                    }
                }
            });
        }
        CloneXAvatarComposeLayout cloneXAvatarComposeLayout3 = this.g;
        if (cloneXAvatarComposeLayout3 != null) {
            cloneXAvatarComposeLayout3.setOnCenterChangeListener(new C1AU0() { // from class: X.1ATv
                @Override // X.C1AU0
                public final void LJI() {
                    LightInteractView lightInteractView5 = this.LIZ.a;
                    if (lightInteractView5 != null) {
                        lightInteractView5.LIZJ();
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x0135  */
                /* JADX WARN: Removed duplicated region for block: B:72:0x0181  */
                /* JADX WARN: Removed duplicated region for block: B:90:0x01c3  */
                @Override // X.C1AU0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(java.lang.Object r11) {
                    /*
                        Method dump skipped, instructions count: 454
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2184281ATv.LIZ(java.lang.Object):void");
                }
            });
        }
        CloneXAvatarComposeLayout cloneXAvatarComposeLayout4 = this.g;
        if (cloneXAvatarComposeLayout4 != null) {
            cloneXAvatarComposeLayout4.setOnAvatarClickListener(this.o);
        }
        ((LightInteractComponent) this.c.getValue()).b.observe(this, new C1310404xn(new ALambdaS930S0100000_46(this, 516)));
        ((C10D2) this.d.getValue()).b.observe(this, new C1310404xn(new ALambdaS930S0100000_46(this, 517)));
        C1AVY.b.LJFF().observe(this, new AObjectS182S0100000_46(this, 149));
        TopRecommendUserModel topRecommendUserModel = (TopRecommendUserModel) getIntent().getParcelableExtra("click_recommend");
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("top_recommend");
        C10D2 c10d2 = (C10D2) this.d.getValue();
        if (parcelableArrayListExtra == null || (arrayList = CollectionsKt___CollectionsKt.toList(parcelableArrayListExtra)) == null) {
            arrayList = CollectionsKt__CollectionsKt.emptyList();
        }
        c10d2.getClass();
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        ComposeUserModel composeUserModel = new ComposeUserModel(curUser);
        List<ComposeUserModel> list = c10d2.a;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new ComposeUserModel((TopRecommendUserModel) it.next()));
        }
        ((ArrayList) list).addAll(arrayList2);
        if (topRecommendUserModel == null || Intrinsics.areEqual(AccountProxyService.userService().getCurUser().getSecUid(), topRecommendUserModel.getSecUid())) {
            ((ArrayList) c10d2.a).remove(composeUserModel);
            C2184271ATu.LIZ(0, composeUserModel, c10d2.a);
            c10d2.c = 0;
        } else {
            ComposeUserModel composeUserModel2 = new ComposeUserModel(topRecommendUserModel);
            ((ArrayList) c10d2.a).remove(composeUserModel2);
            ((ArrayList) c10d2.a).remove(composeUserModel);
            C2184271ATu.LIZ(0, composeUserModel2, c10d2.a);
            C2184271ATu.LIZ(1, composeUserModel, c10d2.a);
            c10d2.c = 1;
        }
        c10d2.b.postValue(c10d2.a);
        ArrayList arrayList3 = new ArrayList();
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FriendsListComponent$fetchFriendsList$job$1(c10d2, arrayList3, null), 2, null).invokeOnCompletion(new ALambdaS896S0100000_12((List) arrayList3, (List<String>) 480));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CloneXAvatarComposeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
