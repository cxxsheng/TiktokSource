package com.ss.android.ugc.aweme.shortvideo.ui.singlecreation;

import X.AbstractC2274071Dsw;
import X.C0RE4;
import X.C0RZW;
import X.C0RZZ;
import X.C1339120kqJ;
import X.C2274291DtI;
import X.C2319361Fjn;
import X.C697600RHv;
import X.InterfaceC690560Qw7;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.property.ToolEffectHorizonSlideAutoOpen;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordLogicCallbackComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SCRecordRootScene extends AbstractC2274071Dsw {
    public final SCreationPageTag h;
    public final int i;
    public VideoRecordScene j;
    public final Lazy k;
    public final Lazy l;

    @Override // X.AbstractC2274071Dsw
    public final PublishPageAnimation.AnimPair LLJJJIL() {
        return null;
    }

    @Override // X.AbstractC2274071Dsw
    public final PublishPageAnimation.AnimPair LLJJL() {
        return null;
    }

    @Override // X.AbstractC2274071Dsw
    public final SCreationPageTag LLJJJ() {
        return this.h;
    }

    public final ActivityCallbackRegisterLogicComponent LLLIIIIL() {
        return (ActivityCallbackRegisterLogicComponent) this.k.getValue();
    }

    public final RecordLogicCallbackComponent LLLIIL() {
        return (RecordLogicCallbackComponent) this.l.getValue();
    }

    @Override // X.AbstractC2274071Dsw
    public final void finish() {
        LLLIIIIL().finish(null);
        super.finish();
    }

    @Override // X.AbstractC2274071Dsw, X.InterfaceC2274151Dt4
    public final void LJJIII() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vo4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    @Override // X.AbstractC2274071Dsw
    public final void LLLII() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.vo4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean onBackPressed() {
        VideoRecordNewActivity videoRecordNewActivity;
        Activity activity = getActivity();
        if ((activity instanceof VideoRecordNewActivity) && (videoRecordNewActivity = (VideoRecordNewActivity) activity) != null) {
            return LLLIIIIL().onBackPressed(videoRecordNewActivity);
        }
        return false;
    }

    @Override // X.AbstractC2274071Dsw
    public final void onEnterAnimationComplete() {
        VideoRecordNewActivity videoRecordNewActivity;
        Activity activity = getActivity();
        if ((activity instanceof VideoRecordNewActivity) && (videoRecordNewActivity = (VideoRecordNewActivity) activity) != null) {
            LLLIIIIL().onEnterAnimationComplete(videoRecordNewActivity);
        }
    }

    public SCRecordRootScene() {
        LLL(AFLambdaS408S0000000_49.get$arr$(50));
        this.h = SCreationPageTag.RECORD;
        this.i = View.generateViewId();
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(164));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(166));
    }

    @Override // X.AbstractC2274071Dsw
    public final int LLJLIL() {
        Creation creationLIZLLL;
        Activity activity = getActivity();
        if (activity == null) {
            return 1;
        }
        int intExtra = activity.getIntent().getIntExtra("translation_type", 0);
        if (intExtra == 0 && (creationLIZLLL = C0RE4.LIZLLL(activity.getIntent())) != null && creationLIZLLL.getFeatureConfig() != null) {
            return 7;
        }
        return intExtra;
    }

    @Override // X.AbstractC2274071Dsw, com.bytedance.scene.Scene
    public final void onResume() {
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(321));
        perfStepMonitor.path("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(322));
        perfStepMonitor.path("creative_tools_pref_path_music_record_first_frame", AFLambdaS371S0000000_16.get$arr$(323));
        super.onResume();
    }

    @Override // X.AbstractC2274071Dsw, com.bytedance.scene.Scene
    public final void onStart() {
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(324));
        perfStepMonitor.path("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(325));
        perfStepMonitor.path("creative_tools_pref_path_music_record_first_frame", AFLambdaS371S0000000_16.get$arr$(326));
        super.onStart();
    }

    @Override // X.AbstractC2274071Dsw, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        VideoRecordScene videoRecordScene = this.j;
        if (videoRecordScene == null) {
            return;
        }
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        InterfaceC690560Qw7 interfaceC690560Qw7 = videoRecordScene.e;
        if (interfaceC690560Qw7 != null) {
            ToolsLogUtil.w(C1339120kqJ.LIZIZ, "VideoRecordNewActivity on Destroy cameraApiComponent is not null");
            interfaceC690560Qw7.l0().release();
            interfaceC690560Qw7.Of1().onDestroy();
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(activityRequireActivity);
            return;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoRecordNewActivity on Destroy cameraApiComponent is ");
        sb.append(videoRecordScene.e);
        ToolsLogUtil.w(c1339120kqJ, StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC2274071Dsw
    public final int LLJJIJIL() {
        String string;
        Serializable serializable;
        int i;
        Bundle arguments;
        Serializable serializable2;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("backurl");
        } else {
            string = null;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            serializable = arguments3.getSerializable("micro_app_info");
        } else {
            serializable = null;
        }
        if (serializable != null) {
            Bundle arguments4 = getArguments();
            if (arguments4 != null) {
                serializable2 = arguments4.getSerializable("micro_app_info");
            } else {
                serializable2 = null;
            }
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel");
            MicroAppModel microAppModel = (MicroAppModel) serializable2;
            if (microAppModel.isCanMoveMiniAppToFront()) {
                ((C2319361Fjn) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMiniAppService()).LIZ(microAppModel.getAppId(), microAppModel.getSchema());
            }
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            i = arguments5.getInt("translation_type", 0);
        } else {
            i = 0;
        }
        if (!TextUtils.isEmpty(string) && (((arguments = getArguments()) == null || arguments.getSerializable("micro_app_info") == null) && !TextUtils.isEmpty(string) && !TextUtils.equals("__BACKURL__", string))) {
            try {
                Uri uri = Uri.parse(string);
                Intent intent = new Intent();
                intent.setData(uri);
                intent.setAction("android.intent.action.VIEW");
                intent.addCategory("android.intent.category.BROWSABLE");
                intent.setComponent(null);
                intent.setSelector(null);
                Activity activity = getActivity();
                if (activity != null) {
                    activity.startActivityIfNeeded(intent, -1);
                }
                Activity activity2 = getActivity();
                if (activity2 != null) {
                    activity2.moveTaskToBack(true);
                    return i;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.singlecreation.SCRecordRootScene", "bactthiapp", "java/lang/Exception", ProfileManager.VERSION);
                return i;
            }
        }
        return i;
    }

    @Override // X.AbstractC2274071Dsw
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        LLLIIIIL().onConfigurationChanged(newConfig, null);
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        VideoRecordNewActivity videoRecordNewActivity;
        Intrinsics.checkNotNullParameter(ev, "ev");
        Activity activity = getActivity();
        if ((activity instanceof VideoRecordNewActivity) && (videoRecordNewActivity = (VideoRecordNewActivity) activity) != null) {
            return LLLIIIIL().dispatchTouchEvent(ev, videoRecordNewActivity);
        }
        return false;
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean onTouchEvent(MotionEvent ev) {
        VideoRecordNewActivity videoRecordNewActivity;
        Intrinsics.checkNotNullParameter(ev, "ev");
        Activity activity = getActivity();
        if ((activity instanceof VideoRecordNewActivity) && (videoRecordNewActivity = (VideoRecordNewActivity) activity) != null) {
            return LLLIIIIL().onTouchEvent(ev, videoRecordNewActivity);
        }
        return false;
    }

    @Override // X.AbstractC2274071Dsw
    public final void onTrimMemory(int i) {
        VideoRecordNewActivity videoRecordNewActivity;
        Activity activity = getActivity();
        if ((activity instanceof VideoRecordNewActivity) && (videoRecordNewActivity = (VideoRecordNewActivity) activity) != null) {
            LLLIIIIL().onTrimMemory(i, videoRecordNewActivity);
        }
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean LLJZIJLIL(Bundle bundle) {
        if (bundle == null) {
            return true;
        }
        if (this.j == null) {
            return false;
        }
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponentLLLIIIIL = LLLIIIIL();
        Intent intentPutExtras = new Intent().putExtras(bundle);
        Intrinsics.checkNotNullExpressionValue(intentPutExtras, "putExtras(...)");
        activityCallbackRegisterLogicComponentLLLIIIIL.onNewIntent(intentPutExtras, null);
        return true;
    }

    @Override // X.AbstractC2274071Dsw, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        VideoRecordNewActivity videoRecordNewActivity;
        Bundle bundle2;
        super.onActivityCreated(bundle);
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        if (C0RZZ.LIZ[C0RZW.LIZIZ(activityRequireActivity, bundle).ordinal()] == 1) {
            Lazy lazy = SCreationConfig.LIZ;
            if (!SCreationConfig.LJIIIIZZ()) {
                C2274291DtI.LIZIZ(this, false, AFLambdaS408S0000000_49.get$arr$(51), 3);
                AlsDSLKt.LIZIZ(this, new ALambdaS933S0100000_49(this, 242));
            }
            Activity activityRequireActivity2 = requireActivity();
            Scene scene = null;
            if ((activityRequireActivity2 instanceof VideoRecordNewActivity) && (videoRecordNewActivity = (VideoRecordNewActivity) activityRequireActivity2) != null) {
                Bundle arguments = getArguments();
                ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponentLLLIIIIL = LLLIIIIL();
                RecordLogicCallbackComponent recordLogicCallbackComponentLLLIIL = LLLIIL();
                Intent intent = new Intent();
                if (arguments == null) {
                    bundle2 = new Bundle();
                } else {
                    bundle2 = arguments;
                }
                Intent intentPutExtras = intent.putExtras(bundle2);
                Intrinsics.checkNotNullExpressionValue(intentPutExtras, "putExtras(...)");
                VideoRecordScene videoRecordScene = new VideoRecordScene(activityCallbackRegisterLogicComponentLLLIIIIL, recordLogicCallbackComponentLLLIIL, intentPutExtras, videoRecordNewActivity);
                if (((ToolEffectHorizonSlideAutoOpen.Config) ToolEffectHorizonSlideAutoOpen.LIZIZ.getValue()).getEnable() && arguments != null) {
                    videoRecordScene.setArguments(arguments);
                }
                this.j = videoRecordScene;
                C697600RHv.LIZ = true;
                if (!isAdded(videoRecordScene)) {
                    int i = this.i;
                    Scene scene2 = this.j;
                    if (scene2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoRecordScene");
                    } else {
                        scene = scene2;
                    }
                    add(i, scene, "SCRecordRootScene");
                    return;
                }
                return;
            }
            finish();
            return;
        }
        finish();
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        VideoRecordNewActivity videoRecordNewActivity;
        Activity activity = getActivity();
        if ((activity instanceof VideoRecordNewActivity) && (videoRecordNewActivity = (VideoRecordNewActivity) activity) != null) {
            return LLLIIIIL().onKeyDown(i, keyEvent, videoRecordNewActivity);
        }
        return false;
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        VideoRecordNewActivity videoRecordNewActivity;
        Activity activity = getActivity();
        if ((activity instanceof VideoRecordNewActivity) && (videoRecordNewActivity = (VideoRecordNewActivity) activity) != null) {
            return LLLIIIIL().onKeyLongPress(i, keyEvent, videoRecordNewActivity);
        }
        return false;
    }

    @Override // X.AbstractC2274071Dsw
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        VideoRecordNewActivity videoRecordNewActivity;
        Activity activity = getActivity();
        if ((activity instanceof VideoRecordNewActivity) && (videoRecordNewActivity = (VideoRecordNewActivity) activity) != null) {
            return LLLIIIIL().onKeyUp(i, keyEvent, videoRecordNewActivity);
        }
        return false;
    }

    @Override // X.AbstractC2274071Dsw
    public final void onActivityResult(int i, int i2, Intent intent) {
        LLLIIIIL().onActivityResult(i, i2, intent, null, null);
    }

    @Override // X.AbstractC2274071Dsw, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        FrameLayout frameLayout = new FrameLayout(container.getContext());
        frameLayout.setId(this.i);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.shortvideo.ui.singlecreation.SCRecordRootScene.onCreateView()");
        return frameLayout;
    }

    @Override // X.AbstractC2274071Dsw
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        VideoRecordNewActivity videoRecordNewActivity;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        Activity activity = getActivity();
        if ((activity instanceof VideoRecordNewActivity) && (videoRecordNewActivity = (VideoRecordNewActivity) activity) != null) {
            LLLIIIIL().onRequestPermissionsResult(i, permissions, grantResults, videoRecordNewActivity);
        }
    }
}
