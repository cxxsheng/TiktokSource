package com.ss.android.ugc.aweme.shortvideo.ui.singlecreation;

import X.AbstractC2274071Dsw;
import X.C0GR3;
import X.C0GR4;
import X.C0RE4;
import X.C0RRW;
import X.C0RZW;
import X.C1339120kqJ;
import X.C2273761DsR;
import X.C2274461DtZ;
import X.C3069010u;
import X.C3079011e;
import X.C697600RHv;
import X.C701330RWe;
import X.InterfaceC2274251DtE;
import X.InterfaceC690560Qw7;
import X.InterfaceC703110RbG;
import X.InterfaceC709770Rm0;
import Y.ACallableS435S0100000_49;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.adaptation.singlecreation.delegate.RecordPageOnCreateCheckStatus;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.property.ToolEffectHorizonSlideAutoOpen;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordLogicCallbackComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ugc.aweme.creative.ReportModel;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes46.dex */
public final class RecordPageAbilityDelegate implements InterfaceC2274251DtE {
    public final VideoRecordNewActivity a;
    public VideoRecordScene b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.InterfaceC2274251DtE
    public final NavigationScene LJJIJ() {
        return null;
    }

    @Override // X.InterfaceC2274251DtE
    public final AbstractC2274071Dsw LJJJJI() {
        return null;
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean LJJJJZI() {
        return false;
    }

    @Override // X.InterfaceC2274251DtE
    public final void LLIIJLIL() {
    }

    @Override // X.InterfaceC2274251DtE
    public final void LLLLL() {
    }

    @Override // X.InterfaceC2274251DtE
    public final void d0() {
    }

    @Override // X.InterfaceC2274251DtE
    public final void j2() {
    }

    @Override // X.InterfaceC2274251DtE
    public final void n0() {
    }

    @Override // X.InterfaceC2274251DtE
    public final void onPostResume() {
    }

    @Override // X.InterfaceC2274251DtE
    public final void onPostStart() {
    }

    @Override // X.InterfaceC2274251DtE
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
    }

    @Override // X.InterfaceC2274251DtE, X.InterfaceC720580S8f
    public final boolean isRecording() {
        return this.c;
    }

    @Override // X.C0RZJ
    public final void Mi() {
        getLogicDelegate().Mi();
    }

    @Override // X.InterfaceC2274251DtE
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final ActivityCallbackRegisterLogicComponent getActivityDelegate() {
        return (ActivityCallbackRegisterLogicComponent) this.d.getValue();
    }

    @Override // X.InterfaceC2274251DtE
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final RecordLogicCallbackComponent getLogicDelegate() {
        return (RecordLogicCallbackComponent) this.e.getValue();
    }

    @Override // X.InterfaceC2274251DtE
    public final void finish() {
        getActivityDelegate().finish(this.a);
    }

    @Override // X.InterfaceC2274251DtE
    public final void onBackPressed() {
        getActivityDelegate().onBackPressed(this.a);
    }

    @Override // X.InterfaceC2274251DtE
    public final void onEnterAnimationComplete() {
        getActivityDelegate().onEnterAnimationComplete(this.a);
    }

    @Override // X.InterfaceC2274251DtE
    public final void setStatusBarColor() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(this.a.getWindow(), 0, Integer.MIN_VALUE);
    }

    @Override // X.InterfaceC2274251DtE
    public final void LLLLZLL() {
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(324));
        perfStepMonitor.path("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(325));
        perfStepMonitor.path("creative_tools_pref_path_music_record_first_frame", AFLambdaS371S0000000_16.get$arr$(326));
    }

    @Override // X.InterfaceC2274251DtE
    public final void Y() {
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(321));
        perfStepMonitor.path("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(322));
        perfStepMonitor.path("creative_tools_pref_path_music_record_first_frame", AFLambdaS371S0000000_16.get$arr$(323));
    }

    @Override // X.InterfaceC2274251DtE
    public final int getBgColor() {
        ReportModel reportModel;
        String stringExtra = this.a.getIntent().getStringExtra("shoot_way");
        if (TextUtils.isEmpty(stringExtra)) {
            Serializable serializableExtra = this.a.getIntent().getSerializableExtra("EXTRA_EDIT_REPORT_MODEL");
            if ((serializableExtra instanceof EditReportModel) && (reportModel = (ReportModel) serializableExtra) != null) {
                stringExtra = reportModel.getShootWay();
            }
        }
        if (C701330RWe.LJJIIJ(stringExtra, false)) {
            return 0;
        }
        return ViewCompat.MEASURED_STATE_MASK;
    }

    @Override // X.InterfaceC2274251DtE
    public final void D3() {
        VideoRecordScene videoRecordScene = this.b;
        if (videoRecordScene == null) {
            return;
        }
        InterfaceC690560Qw7 interfaceC690560Qw7 = videoRecordScene.e;
        if (interfaceC690560Qw7 != null) {
            ToolsLogUtil.w(C1339120kqJ.LIZIZ, "VideoRecordNewActivity on Destroy cameraApiComponent is not null");
            interfaceC690560Qw7.l0().release();
            interfaceC690560Qw7.Of1().onDestroy();
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            VideoRecordNewActivity videoRecordNewActivity = this.a;
            largeTransaction.getClass();
            LargeTransaction.LIZ(videoRecordNewActivity);
            return;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoRecordNewActivity on Destroy cameraApiComponent is ");
        VideoRecordScene videoRecordScene2 = this.b;
        if (videoRecordScene2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoRecordScene");
            videoRecordScene2 = null;
        }
        sb.append(videoRecordScene2.e);
        ToolsLogUtil.w(c1339120kqJ, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2274251DtE, X.InterfaceC720580S8f
    public final void LJLLLL(boolean z) {
        this.c = z;
    }

    @Override // X.C0RZJ
    public final void Di(boolean z) {
        getLogicDelegate().Di(z);
    }

    @Override // X.C0GX3
    public final void LJJIJIIJIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getLogicDelegate().LJJIJIIJIL(listener);
    }

    @Override // X.C0GX3
    public final void LJJLIL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getLogicDelegate().LJJLIL(listener);
    }

    @Override // X.C0GX3
    public final void LJL(C0GR3 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getLogicDelegate().LJL(listener);
    }

    @Override // X.C0GX3
    public final void LLIIZ(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getLogicDelegate().LLIIZ(listener);
    }

    @Override // X.C0GX3
    public final void X(C0GR4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getLogicDelegate().X(listener);
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return getActivityDelegate().dispatchTouchEvent(ev, this.a);
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return getActivityDelegate().onTouchEvent(ev, this.a);
    }

    @Override // X.InterfaceC2274251DtE
    public final void onTrimMemory(int i) {
        getActivityDelegate().onTrimMemory(i, this.a);
    }

    @Override // X.InterfaceC2274251DtE
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        AVScreenAdaptPresenter.LJI();
        getActivityDelegate().onConfigurationChanged(newConfig, this.a);
    }

    public RecordPageAbilityDelegate(VideoRecordNewActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(162));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(163));
    }

    @Override // X.InterfaceC2274251DtE
    public final void onNewIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        Intent intent2 = new Intent();
        LargeTransaction largeTransaction = LargeTransaction.LIZ;
        VideoRecordNewActivity videoRecordNewActivity = this.a;
        largeTransaction.getClass();
        LargeTransaction.LIZLLL(videoRecordNewActivity, intent, intent2, null, true);
        if (!EnableLargeTransactionNotReplaceIntent.LIZ() || intent2.getExtras() == null) {
            intent2 = intent;
        }
        if (intent.hasExtra("target_intent")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("target_intent");
            if (parcelableExtra instanceof Intent) {
                intent2 = (Intent) parcelableExtra;
                intent2.setExtrasClassLoader(ShortVideoContext.class.getClassLoader());
            }
        }
        ToolsLogUtil.d(C1339120kqJ.LIZIZ, "VideoRecordNewActivity onNewIntent");
        getActivityDelegate().onNewIntent(intent2, this.a);
    }

    @Override // X.InterfaceC2274251DtE
    public final void onPostCreate(Bundle bundle) {
        Bundle extras;
        C697600RHv.LIZ = true;
        AlsDSLKt.LJIIIZ(this.a);
        Intent intent = this.a.getIntent();
        ActivityCallbackRegisterLogicComponent activityDelegate = getActivityDelegate();
        RecordLogicCallbackComponent logicDelegate = getLogicDelegate();
        Intrinsics.checkNotNull(intent);
        VideoRecordScene videoRecordScene = new VideoRecordScene(activityDelegate, logicDelegate, intent, this.a);
        if (((ToolEffectHorizonSlideAutoOpen.Config) ToolEffectHorizonSlideAutoOpen.LIZIZ.getValue()).getEnable() && (extras = intent.getExtras()) != null) {
            videoRecordScene.setArguments(extras);
        }
        this.b = videoRecordScene;
        C2273761DsR c2273761DsR = new C2273761DsR(this.a, VideoRecordScene.class);
        c2273761DsR.LJ = R.id.wx;
        c2273761DsR.LJI = new InterfaceC709770Rm0() { // from class: X.1DtF
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle2) {
                VideoRecordScene videoRecordScene2 = this.LIZ.b;
                if (videoRecordScene2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoRecordScene");
                    return null;
                }
                return videoRecordScene2;
            }
        };
        c2273761DsR.LJFF = false;
        c2273761DsR.LIZJ = false;
        c2273761DsR.LIZLLL = false;
        c2273761DsR.LJII = "RecordPageAbilityDelegate";
        InterfaceC703110RbG interfaceC703110RbGLIZ = c2273761DsR.LIZ();
        Intrinsics.checkNotNullExpressionValue(interfaceC703110RbGLIZ, "build(...)");
        NavigationScene navigationSceneLJJIJ = interfaceC703110RbGLIZ.LJJIJ();
        if (navigationSceneLJJIJ != null) {
            this.a.d4(navigationSceneLJJIJ);
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (C3069010u.LIZ()) {
            getActivityDelegate().onSaveInstanceState(outState, this.a);
        }
        if (ABManager.getInstance().getBooleanValue(true, "tools_record_activity_save_instance_fix", 31744, true)) {
            outState.remove("android:fragments");
            Bundle bundle = outState.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle != null) {
                bundle.remove("android:support:fragments");
            }
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            VideoRecordNewActivity videoRecordNewActivity = this.a;
            videoRecordNewActivity.getIntent();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(videoRecordNewActivity, outState);
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.String] */
    @Override // X.InterfaceC2274251DtE
    public final RecordPageOnCreateCheckStatus M1(Bundle bundle) {
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "single_creation", "RecordPageAbilityDelegate#onPreCreate");
        C0RZW.LIZJ();
        RecordPageOnCreateCheckStatus recordPageOnCreateCheckStatusLIZIZ = C0RZW.LIZIZ(this.a, bundle);
        if (C3079011e.LIZ()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Intent intent = this.a.getIntent();
            if (intent != null) {
                objectRef.element = intent.getStringExtra("source_btm_token");
            }
            C2274461DtZ.LIZIZ(this.a, new ALambdaS574S0200000_49(this, (RecordPageAbilityDelegate) objectRef, (Ref.ObjectRef<String>) 22));
            Task.callInBackground(new ACallableS435S0100000_49(this, 5));
        }
        if (recordPageOnCreateCheckStatusLIZIZ == RecordPageOnCreateCheckStatus.SUCCESS) {
            int intExtra = this.a.getIntent().getIntExtra("translation_type", 0);
            if (intExtra == 0) {
                Creation creationLIZLLL = C0RE4.LIZLLL(this.a.getIntent());
                if (creationLIZLLL != null && creationLIZLLL.getFeatureConfig() != null) {
                }
            } else if (intExtra != 3) {
                if (intExtra != 9) {
                    if (intExtra != 5) {
                        if (intExtra != 6) {
                            if (intExtra != 7) {
                                return recordPageOnCreateCheckStatusLIZIZ;
                            }
                        } else {
                            C0RRW.LIZIZ(6, this.a);
                            return recordPageOnCreateCheckStatusLIZIZ;
                        }
                    } else {
                        C0RRW.LIZIZ(5, this.a);
                        return recordPageOnCreateCheckStatusLIZIZ;
                    }
                } else {
                    C0RRW.LIZIZ(9, this.a);
                    return recordPageOnCreateCheckStatusLIZIZ;
                }
            } else {
                C0RRW.LIZIZ(3, this.a);
                return recordPageOnCreateCheckStatusLIZIZ;
            }
            C0RRW.LIZIZ(7, this.a);
        }
        return recordPageOnCreateCheckStatusLIZIZ;
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        return getActivityDelegate().onKeyDown(i, keyEvent, this.a);
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return getActivityDelegate().onKeyLongPress(i, keyEvent, this.a);
    }

    @Override // X.InterfaceC2274251DtE
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        return getActivityDelegate().onKeyUp(i, keyEvent, this.a);
    }

    @Override // X.C0RZJ
    public final void Ci(boolean z, boolean z2) {
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            getLogicDelegate().Ci(z, z2);
        } else if (SlideSlipBottomStickerExperiment.LIZ()) {
            getLogicDelegate().Ci(true, false);
        } else {
            getLogicDelegate().Ci(z, false);
        }
    }

    @Override // X.InterfaceC2274251DtE
    public final void onActivityResult(int i, int i2, Intent intent) {
        LargeTransaction.LIZ.LJ(this.a, intent, null);
        getActivityDelegate().onActivityResult(i, i2, intent, this.a, null);
    }

    @Override // X.InterfaceC2274251DtE
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        getActivityDelegate().onRequestPermissionsResult(i, permissions, grantResults, this.a);
    }
}
