package com.ss.android.ugc.aweme.sticker.prop.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1326250kVY;
import X.C1332340kfN;
import X.C1332390kfS;
import X.C1338580kpR;
import X.C1342790kwE;
import X.C5603020g;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.Gson;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.sticker.prop.fragment.half.HalfStickerPropDetailFragment;
import com.ss.android.ugc.aweme.sticker.prop.model.UriTrackParams;
import com.ss.android.ugc.aweme.sticker.prop.presenter.LiteStickerPropDetailViewModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes22.dex */
public final class StickerPropDetailActicity extends AmeSSActivity {
    public static final /* synthetic */ int a = 0;

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C1338580kpR.LJ().step("prop_page", "onResume");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.pro10.act.sti37", "com_ss_android_ugc_aweme_sticker_prop_activity_StickerPropDetailActicity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.st.pro10.act.sti37", "com_ss_android_ugc_aweme_sticker_prop_activity_StickerPropDetailActicity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        UriTrackParams uriTrackParams;
        AVMusic aVMusic;
        String strValueOf;
        List<String> listSplit;
        String[] strArr;
        Fragment fragmentFindFragmentByTag;
        String enterFrom;
        String queryParameter;
        String name = StickerPropDetailActicity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        C1338580kpR.LJ().start("prop_page", "onCreate_start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onCreate(bundle);
        ArrayList arrayList = new ArrayList();
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("extra_log_pb");
        Intrinsics.checkNotNull(intent);
        String strLIZJ = C1326250kVY.LIZJ(intent);
        Uri uri = (Uri) intent.getParcelableExtra("extra_uri_data");
        String stringExtra2 = intent.getStringExtra("extra_music_from");
        try {
            Gson gson = GsonUtil.getGson();
            if (uri != null) {
                queryParameter = uri.getQueryParameter("track_params");
            } else {
                queryParameter = null;
            }
            uriTrackParams = (UriTrackParams) gson.fromJson(queryParameter, UriTrackParams.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.act.sti37", "gstif", "java/lang/Exception", ProfileManager.VERSION);
            uriTrackParams = null;
        }
        String stringExtra3 = intent.getStringExtra("extra_sticker_from");
        if (TextUtils.isEmpty(stringExtra3)) {
            if (uriTrackParams != null) {
                enterFrom = uriTrackParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            if (TextUtils.equals(enterFrom, "general_search")) {
                stringExtra3 = "general_search";
            }
        }
        String str = "";
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        Serializable serializableExtra = intent.getSerializableExtra("sticker_music");
        if (serializableExtra instanceof AVMusic) {
            aVMusic = (AVMusic) serializableExtra;
        } else {
            aVMusic = null;
        }
        Serializable serializableExtra2 = intent.getSerializableExtra("music_model");
        String stringExtra4 = intent.getStringExtra("previous_page");
        String stringExtra5 = intent.getStringExtra("style_info_extra");
        String stringExtra6 = intent.getStringExtra("extra_customized_prop");
        if (stringExtra6 != null) {
            str = stringExtra6;
        }
        boolean booleanExtra = intent.getBooleanExtra("extra_is_ai_creation_sticker", false);
        int intExtra = intent.getIntExtra("activity_video_type", -1);
        if (uri == null || (strValueOf = uri.getQueryParameter("enter_timestamp")) == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        long longExtra = intent.getLongExtra("enter_timestamp", Long.parseLong(strValueOf));
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("extra_stickers");
        if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
            stringArrayListExtra = new ArrayList<>();
            String stringExtra7 = getIntent().getStringExtra("id");
            if (StringUtilsKt.isNonNullOrEmpty(stringExtra7) && stringExtra7 != null && (listSplit = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(stringExtra7, 0)) != null && (strArr = (String[]) listSplit.toArray(new String[0])) != null) {
                for (String str2 : strArr) {
                    if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                        stringArrayListExtra.add(str2);
                    }
                }
            }
        }
        if (stringArrayListExtra.isEmpty()) {
            finish();
        } else {
            arrayList.addAll(stringArrayListExtra);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
            Bundle bundleLIZ = C1332390kfS.LIZ(intent2);
            if (bundleLIZ == null) {
                finish();
            } else {
                Bundle bundleLIZ2 = C1332340kfN.LIZ(stringArrayListExtra, strLIZJ, stringExtra2, stringExtra3, stringExtra, aVMusic, serializableExtra2, stringExtra4, bundleLIZ, str, Boolean.valueOf(booleanExtra), Integer.valueOf(intExtra), stringExtra5);
                bundleLIZ2.putBoolean("is_default_half_style", false);
                HalfStickerPropDetailFragment.Companion.getClass();
                HalfStickerPropDetailFragment halfStickerPropDetailFragmentLIZ = C1342790kwE.LIZ(bundleLIZ2, null);
                halfStickerPropDetailFragmentLIZ.setUserVisibleHint(true);
                if (supportFragmentManager.findFragmentByTag("sticker_prop_detail_fragment_tag") != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("sticker_prop_detail_fragment_tag")) != null) {
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                }
                fragmentTransactionBeginTransaction.add(halfStickerPropDetailFragmentLIZ, "sticker_prop_detail_fragment_tag");
                fragmentTransactionBeginTransaction.commit();
                String string = stringArrayListExtra.toString();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", stringExtra4);
                eventMapBuilderNewBuilder.appendParam("prop_id", string);
                eventMapBuilderNewBuilder.appendParam("group_id", strLIZJ);
                eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis - longExtra);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("event_enter_prop_detail_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "com.ss.android.ugc.aweme.sticker.prop.utils.StickerMobHelper", "mobEnterPropDetailDurationEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "0");
                LiteStickerPropDetailViewModel liteStickerPropDetailViewModelLIZ = C5603020g.LIZ(this);
                if (arrayList.size() > 0 && AccountProxyService.userService().isLogin()) {
                    liteStickerPropDetailViewModelLIZ.Yk1((String) arrayList.get(0));
                }
            }
        }
        setStatusBarColor();
        C1338580kpR.LJ().step("prop_page", "onCreate_end");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), StickerPropDetailActicity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("StickerPropDetailActicity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 10086 && i2 == -1) {
            setResult(-1, intent);
            finish();
            overridePendingTransition(0, 0);
        }
        SceneContextTracker.pop(zPush);
    }
}
