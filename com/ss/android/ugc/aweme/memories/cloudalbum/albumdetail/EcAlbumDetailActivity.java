package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C2273661DsH;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C501180JeL;
import X.C528790Khm;
import X.InterfaceC709770Rm0;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.EcAssetPreviewViewModel;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumDetailConfig;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes11.dex */
public final class EcAlbumDetailActivity extends AbsActivityAdaptationActivity implements CoroutineScope {
    public static final /* synthetic */ int h = 0;
    public C528790Khm e;
    public final CompletableJob d = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
    public final EcAlbumDetailRootScene f = new EcAlbumDetailRootScene();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 30));

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(this.d);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Job.DefaultImpls.cancel$default((Job) this.d, (CancellationException) null, 1, (Object) null);
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.clo2.alb.EcAlbumDetailActivity", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_EcAlbumDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mem1.clo2.alb.EcAlbumDetailActivity", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_EcAlbumDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Scene sceneFindSceneByTag = this.f.findSceneByTag("EcAssetPreviewScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" [onBackPressed]: previewScene = ");
        sb.append(sceneFindSceneByTag);
        sb.append(" previewComponent = ");
        sb.append(this.g.getValue());
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        if (sceneFindSceneByTag != null && this.f.isShowing(sceneFindSceneByTag)) {
            EcAssetPreviewViewModel ecAssetPreviewViewModel = (EcAssetPreviewViewModel) this.g.getValue();
            if (ecAssetPreviewViewModel != null) {
                ecAssetPreviewViewModel.Yk1();
                return;
            }
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.adaptation.AbsActivityAdaptationActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = EcAlbumDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00cb);
        EcAlbumDetailConfig ecAlbumDetailConfig = (EcAlbumDetailConfig) getIntent().getParcelableExtra("album_config");
        if (ecAlbumDetailConfig != null) {
            this.e = new C528790Khm(ecAlbumDetailConfig.getEnterFrom(), ecAlbumDetailConfig.getAlbumId(), ecAlbumDetailConfig.getAlbumName(), System.currentTimeMillis());
        }
        C2274291DtI.LIZ(this, new ALambdaS902S0100000_18(this, 61));
        AlsDSLKt.LIZ(this, AFLambdaS375S0000000_18.get$arr$(23));
        if (AlsDSLKt.LIZJ(this).LJFF() != null) {
            C2273661DsH c2273661DsH = new C2273661DsH(this, EcAlbumDetailRootScene.class);
            c2273661DsH.LIZJ = R.id.agr;
            c2273661DsH.LJ = new InterfaceC709770Rm0() { // from class: X.0TtU
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    return this.LIZ.f;
                }
            };
            c2273661DsH.LIZLLL = false;
            c2273661DsH.LIZ();
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.transparent);
        immersionBarWith.fullScreen(true);
        C2317371Fga.LJJIII.getUiService().getClass();
        immersionBarWith.statusBarDarkFont(true ^ TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EcAlbumDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
