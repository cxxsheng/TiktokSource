package com.ss.android.ugc.aweme.challenge.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2376871HuM;
import X.InterfaceC539680KzL;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ChallengeAvatarModifyActivity extends AmeSSActivity implements InterfaceC539680KzL {
    public static final HashMap<String, Boolean> g = new HashMap<>();
    public TextTitleBar b;
    public View c;
    public AvatarPresenter d;
    public Challenge e;
    public Map<Integer, View> a = new LinkedHashMap();
    public String f = "";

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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cha2.ui.ChallengeAvatarModifyActivity", "com_ss_android_ugc_aweme_challenge_ui_ChallengeAvatarModifyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cha2.ui.ChallengeAvatarModifyActivity", "com_ss_android_ugc_aweme_challenge_ui_ChallengeAvatarModifyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isViewValid()) {
            return;
        }
        AvatarPresenter avatarPresenter = this.d;
        if (avatarPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarPresenter");
            avatarPresenter = null;
        }
        avatarPresenter.dismissProgressDialog();
        DmtToast.makeNegativeToast(this, R.string.__res_0x7f11b555).show();
    }

    @Override // X.InterfaceC539680KzL
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
        Intrinsics.checkNotNullParameter(avatarUri, "avatarUri");
        if (!isViewValid()) {
            return;
        }
        AvatarPresenter avatarPresenter = this.d;
        View view = null;
        if (avatarPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarPresenter");
            avatarPresenter = null;
        }
        avatarPresenter.dismissProgressDialog();
        HashMap<String, Boolean> map = g;
        Challenge challenge = this.e;
        if (challenge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
            challenge = null;
        }
        String cid = challenge.getCid();
        if (cid == null) {
            cid = "";
        }
        map.put(cid, Boolean.TRUE);
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUploadBtn");
        } else {
            view = view2;
        }
        view.setAlpha(0.5f);
        DmtToast.makePositiveToast(this, R.string.__res_0x7f11389d).show();
    }

    @Override // X.InterfaceC539680KzL
    public final void onChooseAvatarSuccess(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!isViewValid()) {
            return;
        }
        C2376871HuM[] c2376871HuMArr = new C2376871HuM[2];
        Challenge challenge = this.e;
        AvatarPresenter avatarPresenter = null;
        if (challenge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
            challenge = null;
        }
        c2376871HuMArr[0] = new C2376871HuM("challenge_id", challenge.getCid());
        c2376871HuMArr[1] = new C2376871HuM("source", "4");
        List<C2376871HuM> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c2376871HuMArr);
        AvatarPresenter avatarPresenter2 = this.d;
        if (avatarPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarPresenter");
        } else {
            avatarPresenter = avatarPresenter2;
        }
        avatarPresenter.uploadAvatar(filePath, listMutableListOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e6  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r7) {
        /*
            r6 = this;
            java.lang.Class<com.ss.android.ugc.aweme.challenge.ui.ChallengeAvatarModifyActivity> r0 = com.ss.android.ugc.aweme.challenge.ui.ChallengeAvatarModifyActivity.class
            java.lang.String r2 = r0.getName()
            androidx.fragment.app.FixSpecialEffectControllerSetting r0 = androidx.fragment.app.FixSpecialEffectControllerSetting.INSTANCE
            java.util.List r1 = r0.getActivityList()
            if (r1 == 0) goto L21
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L21
            boolean r0 = r1.contains(r2)
            if (r0 == 0) goto L21
            androidx.fragment.app.FragmentManager r0 = r6.getSupportFragmentManager()
            androidx.fragment.app.IgnoreAttachWindowSpecialEffectController.setController(r0)
        L21:
            super.onCreate(r7)
            r0 = 2131569166(0x7f0d2a0e, float:1.876395E38)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(r6, r0)
            r0 = 2131398508(0x7f0a8f6c, float:1.8417815E38)
            android.view.View r0 = r6._$_findCachedViewById(r0)
            com.bytedance.ies.dmt.ui.titlebar.TextTitleBar r0 = (com.bytedance.ies.dmt.ui.titlebar.TextTitleBar) r0
            r6.b = r0
            r0 = 2131410853(0x7f0abfa5, float:1.8442854E38)
            android.view.View r0 = r6._$_findCachedViewById(r0)
            r6.c = r0
            android.content.Intent r1 = r6.getIntent()
            java.lang.String r0 = "challenge_info"
            java.io.Serializable r1 = r1.getSerializableExtra(r0)
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.Challenge"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.discover.model.Challenge r1 = (com.ss.android.ugc.aweme.discover.model.Challenge) r1
            r6.e = r1
            android.content.Intent r1 = r6.getIntent()
            java.lang.String r0 = "process_id"
            java.lang.String r0 = r1.getStringExtra(r0)
            r6.f = r0
            android.view.View r4 = r6.c
            java.lang.String r5 = "mUploadBtn"
            r2 = 0
            if (r4 != 0) goto L68
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r4 = r2
        L68:
            java.util.HashMap<java.lang.String, java.lang.Boolean> r1 = com.ss.android.ugc.aweme.challenge.ui.ChallengeAvatarModifyActivity.g
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r6.e
            java.lang.String r3 = "mChallenge"
            if (r0 != 0) goto L74
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r2
        L74:
            java.lang.String r0 = r0.getCid()
            java.lang.Object r1 = r1.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Le6
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r6.e
            if (r0 != 0) goto L8c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r2
        L8c:
            boolean r0 = r0.allowUploadCover()
            if (r0 == 0) goto Le6
            com.ss.android.ugc.aweme.discover.model.Challenge r0 = r6.e
            if (r0 != 0) goto L9a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r2
        L9a:
            java.lang.String r0 = r0.getChallengeProfileUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Le6
            r0 = 1065353216(0x3f800000, float:1.0)
        La6:
            r4.setAlpha(r0)
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r0 = new com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter
            r0.<init>()
            r6.d = r0
            r0.bindView(r6)
            com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter r0 = r6.d
            if (r0 != 0) goto Lbd
            java.lang.String r0 = "mAvatarPresenter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r2
        Lbd:
            r0.initHeadUploadHelper(r6, r2)
            com.bytedance.ies.dmt.ui.titlebar.TextTitleBar r1 = r6.b
            if (r1 != 0) goto Lca
            java.lang.String r0 = "mTitleBar"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r2
        Lca:
            X.0L1i r0 = new X.0L1i
            r0.<init>()
            r1.setOnTitleBarClickListener(r0)
            android.view.View r0 = r6.c
            if (r0 != 0) goto Le4
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
        Ld9:
            Y.ACListenerS49S0100000_12 r1 = new Y.ACListenerS49S0100000_12
            r0 = 14
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        Le4:
            r2 = r0
            goto Ld9
        Le6:
            r0 = 1056964608(0x3f000000, float:0.5)
            goto La6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.ui.ChallengeAvatarModifyActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ChallengeAvatarModifyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("ChallengeAvatarModifyActivity");
        }
        super.onActivityResult(i, i2, intent);
        AvatarPresenter avatarPresenter = this.d;
        if (avatarPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarPresenter");
            avatarPresenter = null;
        }
        avatarPresenter.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
