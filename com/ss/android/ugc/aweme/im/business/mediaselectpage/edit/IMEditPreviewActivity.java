package com.ss.android.ugc.aweme.im.business.mediaselectpage.edit;

import X.AbstractActivityC553060Lfp;
import X.C0M7I;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C560540Lrt;
import X.InterfaceC560570Lrw;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.preview.model.MediaPreviewSettings;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMEditPreviewActivity extends AbstractActivityC553060Lfp {
    public static final /* synthetic */ int d = 0;
    public IMEditPreviewFragment b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 464));
    public final String c = "bundle_key_setting";

    public final IMMediaEditViewModel Y3() {
        return (IMMediaEditViewModel) this.a.getValue();
    }

    @Override // X.AbstractActivityC553060Lfp, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        ((LiveData) Y3().I.getValue()).setValue(Boolean.TRUE);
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

    @Override // X.AbstractActivityC553060Lfp, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.TextReverse);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // X.AbstractActivityC553060Lfp
    public final Fragment LJJIJIL() {
        this.b = new IMEditPreviewFragment();
        IMMediaEditViewModel iMMediaEditViewModelY3 = Y3();
        IMEditPreviewFragment iMEditPreviewFragment = this.b;
        if (iMEditPreviewFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragment");
            iMEditPreviewFragment = null;
        }
        Lifecycle lifecycle = iMEditPreviewFragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        iMMediaEditViewModelY3.getClass();
        final NextLiveData nextLiveData = (NextLiveData) iMMediaEditViewModelY3.D.getValue();
        lifecycle.addObserver(new ByteXGenericLifecycleObserver(nextLiveData) { // from class: X.09Di
            public final NextLiveData<Lifecycle.Event> a;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_CREATE) {
                    onCreate();
                    return;
                }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                    return;
                }
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                    return;
                }
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_START) {
                    onStart();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public final void onCreate() {
                this.a.setValue(Lifecycle.Event.ON_CREATE);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.setValue(Lifecycle.Event.ON_DESTROY);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.setValue(Lifecycle.Event.ON_PAUSE);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.setValue(Lifecycle.Event.ON_RESUME);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                this.a.setValue(Lifecycle.Event.ON_START);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                this.a.setValue(Lifecycle.Event.ON_STOP);
            }

            {
                Intrinsics.checkNotNullParameter(nextLiveData, "liveData");
                this.a = nextLiveData;
            }
        });
        IMEditPreviewFragment iMEditPreviewFragment2 = this.b;
        if (iMEditPreviewFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragment");
            return null;
        }
        return iMEditPreviewFragment2;
    }

    @Override // X.AbstractActivityC553060Lfp, X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.edi.ime7", "com_ss_android_ugc_aweme_im_business_mediaselectpage_edit_IMEditPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.mediaselectpage.edi.ime7", "com_ss_android_ugc_aweme_im_business_mediaselectpage_edit_IMEditPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC553060Lfp
    public final void X3() {
        Serializable serializableExtra;
        Intent intent = getIntent();
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("extra_preview_settings");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof MediaPreviewSettings) {
            IMMediaEditViewModel iMMediaEditViewModelY3 = Y3();
            MediaPreviewSettings mediaPreviewSettings = (MediaPreviewSettings) serializableExtra;
            iMMediaEditViewModelY3.getClass();
            Intrinsics.checkNotNullParameter(mediaPreviewSettings, "<set-?>");
            iMMediaEditViewModelY3.A = mediaPreviewSettings;
            Y3().h = mediaPreviewSettings.getSendRaw();
            Y3().f10535m = mediaPreviewSettings.getHasEdit();
        }
        InterfaceC560570Lrw interfaceC560570Lrw = C0M7I.LIZ;
        C0M7I.LIZ = null;
        if (interfaceC560570Lrw != null) {
            Y3().B = interfaceC560570Lrw;
        }
    }

    @Override // X.AbstractActivityC553060Lfp, X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = IMEditPreviewActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onRestoreInstanceState(bundle);
        Serializable serializable = bundle.getSerializable(this.c);
        if (serializable instanceof MediaPreviewSettings) {
            IMMediaEditViewModel iMMediaEditViewModelY3 = Y3();
            MediaPreviewSettings mediaPreviewSettings = (MediaPreviewSettings) serializable;
            iMMediaEditViewModelY3.getClass();
            Intrinsics.checkNotNullParameter(mediaPreviewSettings, "<set-?>");
            iMMediaEditViewModelY3.A = mediaPreviewSettings;
            Y3().h = mediaPreviewSettings.getSendRaw();
            Y3().f10535m = mediaPreviewSettings.getHasEdit();
            InterfaceC560570Lrw interfaceC560570Lrw = C0M7I.LIZ;
            C0M7I.LIZ = null;
            if (interfaceC560570Lrw != null) {
                Y3().B = interfaceC560570Lrw;
            }
        }
        IMLog.i("onRestoreInstanceState");
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Pair<List<MediaModel>, Boolean> pairLIZ;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        List<MediaModel> first = null;
        outState.putSerializable(this.c, new MediaPreviewSettings(3, Y3().A.getFromConversationId(), 1, Y3().h, true, null));
        InterfaceC560570Lrw interfaceC560570Lrw = Y3().B;
        HashMap<Long, Object> mapLIZLLL = null;
        if (interfaceC560570Lrw != null && (pairLIZ = interfaceC560570Lrw.LIZ()) != null) {
            first = pairLIZ.getFirst();
        }
        MediaModel value = Y3().El1().getValue();
        List<MediaModel> value2 = Y3().ul1().getValue();
        InterfaceC560570Lrw interfaceC560570Lrw2 = Y3().B;
        if (interfaceC560570Lrw2 != null) {
            mapLIZLLL = interfaceC560570Lrw2.LIZLLL();
        }
        C0M7I.LIZ = new C560540Lrt(first, value, value2, mapLIZLLL);
        IMLog.i("onSaveInstanceState");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), IMEditPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("IMEditPreviewActivity");
        }
        super.onActivityResult(i, i2, intent);
        IMEditPreviewFragment iMEditPreviewFragment = this.b;
        if (iMEditPreviewFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragment");
            iMEditPreviewFragment = null;
        }
        iMEditPreviewFragment.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}
