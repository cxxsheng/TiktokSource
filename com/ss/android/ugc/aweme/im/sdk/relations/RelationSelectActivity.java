package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1840520xt1;
import X.C1842280xvr;
import X.C1847060y3Z;
import X.C1848080y5D;
import X.C1855070yGU;
import X.C1866710yZG;
import X.C397240Fb5;
import X.InterfaceC1828280xZH;
import X.InterfaceC1840010xsC;
import X.InterfaceC398260Fcj;
import Y.AObjectS102S1100000_36;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.creama.FriendRadioSelectFragment;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.group.FansGroupInviteFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberAddFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberFansFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveSelectBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.huolongguo.HuolongguoChatSearchShareFragment;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class RelationSelectActivity extends BaseImSlideActivity implements InterfaceC1828280xZH, InterfaceC398260Fcj {
    public static Callback<RelationPanelData> h;
    public static Callback<C1842280xvr> i;
    public static InterfaceC1840010xsC j;
    public static IImShareCallback k;
    public static ITipParams l;

    /* renamed from: m, reason: collision with root package name */
    public static SharePackage f10796m;
    public Fragment d;
    public boolean e;
    public EnterRelationParams f;
    public final C1847060y3Z g = new C1847060y3Z();

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "relation_member_select";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivitySlideStyle() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f10796m = null;
        k = null;
        l = null;
        h = null;
        i = null;
    }

    @Override // X.InterfaceC1828280xZH
    public final ViewGroup getDecorView() {
        ViewGroup decorView;
        Fragment fragment = this.d;
        if (!(fragment instanceof BaseSelectFragment) || (decorView = ((BaseSelectFragment) fragment).getDecorView()) == null) {
            return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        }
        return decorView;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!PlatformAbility.LIZIZ.getApplication().isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.rel46", "com_ss_android_ugc_aweme_im_sdk_relations_RelationSelectActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.rel.rel46", "com_ss_android_ugc_aweme_im_sdk_relations_RelationSelectActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        Fragment fragment = this.d;
        if (!(fragment instanceof GroupCreateFragment) && !(fragment instanceof RelationMemberSelectFragment)) {
            if (fragment instanceof GroupMemberAddFragment) {
                overridePendingTransition(R.anim.__res_0x7f0101b7, R.anim.__res_0x7f0101b8);
                return;
            }
            if (!(fragment instanceof GroupCreateBottomSheetFragment) && !(fragment instanceof SearchShareFragment) && !PlatformAbility.LIZIZ.getXrtcAwemeService().LJJIJLIJ(this.d)) {
                Fragment fragment2 = this.d;
                if (!(fragment2 instanceof FriendRadioSelectFragment) && !(fragment2 instanceof CreateGroupAndShareSelectV1Fragment) && !(fragment2 instanceof HuolongguoCreateGroupMemberFragment) && !(fragment2 instanceof ActiveSelectBottomSheetFragment)) {
                    if (!(fragment2 instanceof CreateGroupAndShareSelectFragment)) {
                        return;
                    }
                    if (this.f.f10894Y == 1) {
                        getWindow().setEnterTransition(null);
                        overridePendingTransition(0, R.anim.__res_0x7f0101b8);
                        return;
                    } else {
                        overridePendingTransition(0, 0);
                        return;
                    }
                }
            }
            overridePendingTransition(0, 0);
            return;
        }
        if (!this.e) {
            overridePendingTransition(R.anim.__res_0x7f01019e, R.anim.__res_0x7f0101a3);
        } else {
            if (!(fragment instanceof GroupCreateFragment)) {
                return;
            }
            overridePendingTransition(R.anim.__res_0x7f0101b7, R.anim.__res_0x7f0101b8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Fragment fragment = this.d;
        if ((fragment instanceof GroupCreateFragment) && !((BaseSelectFragment) fragment).handleBackPressed()) {
            super.onBackPressed();
            return;
        }
        Fragment fragment2 = this.d;
        if ((fragment2 instanceof GroupCreateBottomSheetFragment) && !((BaseSelectFragment) fragment2).handleBackPressed()) {
            super.onBackPressed();
            return;
        }
        Fragment fragment3 = this.d;
        if ((fragment3 instanceof CreateGroupAndShareSelectV1Fragment) && !((BaseSelectFragment) fragment3).handleBackPressed()) {
            super.onBackPressed();
            return;
        }
        Fragment fragment4 = this.d;
        if ((fragment4 instanceof HuolongguoCreateGroupMemberFragment) && !((BaseSelectFragment) fragment4).handleBackPressed()) {
            super.onBackPressed();
            return;
        }
        Fragment fragment5 = this.d;
        if ((fragment5 instanceof ActiveSelectBottomSheetFragment) && !((BaseSelectFragment) fragment5).handleBackPressed()) {
            super.onBackPressed();
            return;
        }
        Fragment fragment6 = this.d;
        if ((fragment6 instanceof RelationMemberSelectFragment) && !((BaseSelectFragment) fragment6).handleBackPressed()) {
            super.onBackPressed();
            return;
        }
        Fragment fragment7 = this.d;
        if ((fragment7 instanceof GroupMemberAddFragment) && !((BaseSelectFragment) fragment7).handleBackPressed()) {
            super.onBackPressed();
            return;
        }
        Fragment fragment8 = this.d;
        if ((fragment8 instanceof GroupMemberFansFragment) && !((BaseSelectFragment) fragment8).handleBackPressed()) {
            super.onBackPressed();
            return;
        }
        Fragment fragment9 = this.d;
        if (fragment9 instanceof C397240Fb5) {
            ((C397240Fb5) fragment9).hW();
        }
        Fragment fragment10 = this.d;
        if (fragment10 instanceof FansGroupInviteFragment) {
            ((BaseSelectFragment) fragment10).handleBackPressed();
        }
        Fragment fragment11 = this.d;
        if ((fragment11 instanceof SearchShareFragment) && !((SearchShareFragment) fragment11).handleBackPressed()) {
            super.onBackPressed();
        } else {
            if (!(this.d instanceof FriendRadioSelectFragment)) {
                return;
            }
            super.onBackPressed();
        }
    }

    @Override // X.InterfaceC398260Fcj
    public final int getDp(int i2) {
        return this.g.getDp(i2);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return this.g.LIZ(new AObjectS102S1100000_36(this, str, 1));
    }

    public static void Y3(EnterRelationParams enterRelationParams) {
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(enterRelationParams.d);
        map.put("member_list_type", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(enterRelationParams.F);
        map.put("enter_from", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("");
        sb3.append(enterRelationParams.E);
        map.put("enter_method", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("");
        sb4.append(enterRelationParams.r);
        map.put("should_filter_self", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("");
        sb5.append(enterRelationParams.R);
        map.put("is_live_half_screen", StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("");
        sb6.append(enterRelationParams.f10894Y);
        map.put("use_bottom_sheet", StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("");
        sb7.append(enterRelationParams.Z);
        map.put("activity_single_top", StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("");
        sb8.append(enterRelationParams.V0);
        map.put("force_light", StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("");
        sb9.append(enterRelationParams.b2);
        map.put("style", StringBuilderCache.release(sb9));
        C1866710yZG.LJFF("relation_select_activity", map);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0210  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    public static void Z3(Context context, EnterRelationParams enterRelationParams) {
        String str;
        String str2;
        SearchShareFragment searchShareFragment;
        HashMap<String, String> mapLJIIIIZZ;
        Y3(enterRelationParams);
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(enterRelationParams.F)) {
            map.put("enter_from", enterRelationParams.F);
        }
        if (!TextUtils.isEmpty(enterRelationParams.E)) {
            map.put("enter_method", enterRelationParams.E);
        }
        ContactSelectPanelMonitor.LJ(map, ContactSelectPanelMonitor.PANEL.RelationSelectActivity);
        HashMap<String, String> map2 = C1840520xt1.LIZLLL;
        map2.clear();
        C1840520xt1.LIZ = System.currentTimeMillis();
        map2.put("is_new_panel", "0");
        String str3 = map2.get("enter_from");
        if ((str3 == null || str3.length() == 0) && (str = enterRelationParams.F) != null && str.length() != 0) {
            String str4 = enterRelationParams.F;
            Intrinsics.checkNotNull(str4);
            map2.put("enter_from", str4);
        }
        String str5 = map2.get("enter_method");
        if ((str5 == null || str5.length() == 0) && (str2 = enterRelationParams.E) != null && str2.length() != 0) {
            String str6 = enterRelationParams.E;
            Intrinsics.checkNotNull(str6);
            map2.put("enter_method", str6);
        }
        Intent intent = new Intent(context, (Class<?>) RelationSelectActivity.class);
        if (enterRelationParams.d == 24) {
            enterRelationParams.f10894Y = 1;
        }
        Callback<RelationPanelData> callback = enterRelationParams.U;
        if (callback != null) {
            h = callback;
        }
        Callback<C1842280xvr> callback2 = enterRelationParams.V;
        if (callback2 != null) {
            i = callback2;
        }
        IImShareCallback iImShareCallback = enterRelationParams.c;
        if (iImShareCallback != null) {
            k = iImShareCallback;
        }
        l = enterRelationParams.W;
        InterfaceC1840010xsC interfaceC1840010xsC = enterRelationParams.H1;
        if (interfaceC1840010xsC != null) {
            j = interfaceC1840010xsC;
        }
        intent.putExtra("key_enter_relation_select_params", enterRelationParams);
        int i2 = enterRelationParams.d;
        if ((i2 == 24 || i2 == 50 || i2 == 47) && enterRelationParams.f10891J && (context instanceof FragmentActivity)) {
            if (i2 == 47) {
                searchShareFragment = C1855070yGU.LIZIZ.LJFF().LJIILLIIL();
            } else if (i2 == 50) {
                searchShareFragment = new HuolongguoChatSearchShareFragment();
            } else {
                searchShareFragment = new SearchShareFragment();
            }
            searchShareFragment.setArguments(intent.getExtras());
            searchShareFragment.setCallBack(h);
            searchShareFragment.setShareCallback(k);
            searchShareFragment.setTipsParams(l);
            searchShareFragment.setClickCallback(null);
            searchShareFragment.show(((FragmentActivity) context).getSupportFragmentManager(), "SearchShareFragment");
            return;
        }
        enterRelationParams.f10891J = false;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1848080y5D c1848080y5DExtractLiveFromSharePackage = platformAbility.getShare().extractLiveFromSharePackage(enterRelationParams.b);
        SharePackage sharePackage = enterRelationParams.b;
        if (c1848080y5DExtractLiveFromSharePackage != null || (sharePackage != null && TextUtils.equals(sharePackage.getItemType(), "bullet"))) {
            f10796m = enterRelationParams.b;
        }
        SharePackage sharePackage2 = enterRelationParams.b;
        f10796m = sharePackage2;
        try {
            Serializable serializable = sharePackage2.getExtras().getSerializable(MiPushMessage.KEY_EXTRA);
            if (serializable != null && (serializable instanceof HashMap)) {
                mapLJIIIIZZ = (HashMap) serializable;
                mapLJIIIIZZ.putAll(platformAbility.getLegacy().LJIIIIZZ(context));
            } else {
                mapLJIIIIZZ = platformAbility.getLegacy().LJIIIIZZ(context);
            }
            enterRelationParams.b.getExtras().putSerializable(MiPushMessage.KEY_EXTRA, mapLJIIIIZZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.rel46", "stac", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (enterRelationParams.D != 0 && (context instanceof Activity)) {
            if (enterRelationParams.Z) {
                intent.addFlags(536870912);
                intent.addFlags(67108864);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intent, enterRelationParams.D);
            return;
        }
        if (enterRelationParams.d == 38 && enterRelationParams.H0.getBoolean("flower")) {
            intent.addFlags(268435456);
        } else if (enterRelationParams.Z) {
            intent.addFlags(536870912);
            intent.addFlags(67108864);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i2, i3, intent);
        Fragment fragment = this.d;
        if (fragment != null) {
            fragment.onActivityResult(i2, i3, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
