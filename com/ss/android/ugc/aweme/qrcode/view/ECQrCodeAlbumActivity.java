package com.ss.android.ugc.aweme.qrcode.view;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C681840Qi3;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.shopping.model.AlbumQrCodeScanResult;
import com.bytedance.android.shopping.model.AlbumQrCodeStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;

/* loaded from: classes5.dex */
public final class ECQrCodeAlbumActivity extends AppCompatActivity {
    public Map<Integer, View> a = new LinkedHashMap();
    public String b;
    public boolean c;

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (!this.c) {
            EventBusWrapper.post(new AlbumQrCodeScanResult(AlbumQrCodeStatus.ERROR, null, "do not report when activity destroy"));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.v.ecq", "com_ss_android_ugc_aweme_qrcode_view_ECQrCodeAlbumActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.qr.v.ecq", "com_ss_android_ugc_aweme_qrcode_view_ECQrCodeAlbumActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3(String str) {
        this.c = true;
        EventBusWrapper.post(new AlbumQrCodeScanResult(AlbumQrCodeStatus.ERROR, null, str));
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = ECQrCodeAlbumActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0147);
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.ah__res_0x7f0a07dc));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(R.id.ah__res_0x7f0a07dc);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(R.id.ah__res_0x7f0a07dc), viewFindViewById);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3614));
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3614));
        }
        AlbumSelectState albumSelectState = AlbumSelectState.ONLY_SINGLE_PHOTO;
        this.b = UUID.randomUUID().toString();
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 296));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "ec_qrcode_album");
            eventMapBuilderNewBuilder.appendParam("type", "tools");
            eventMapBuilderNewBuilder.appendParam("creation_id", this.b);
            eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
            eventMapBuilderNewBuilder.appendParam("choose_num", 1);
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(this);
            AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new ALambdaS482S0200000_9(this, creation, 54));
            asyncResultExecute.onSuccess(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder, 733));
            asyncResultExecute.onFailure(new ALambdaS485S0200000_12(eventMapBuilderNewBuilder, this, 259));
            return;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(15);
        c681840Qi3.LIZIZ = this.b;
        c681840Qi3.LIZLLL = "ec_qrcode_album";
        c681840Qi3.LIZJ = "album_upload";
        c681840Qi3.LJJIIJ(albumSelectState);
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
        c681840Qi3.LJFF(0, 1);
        c681840Qi3.LJIIL("最多选择1张图片");
        c681840Qi3.LJIJJ(0, 0, "图片太小");
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        bundleLIZLLL.putBoolean("key_photo_select_show_gif", false);
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "ec_qrcode_album");
        eventMapBuilderNewBuilder2.appendParam("type", "tools");
        eventMapBuilderNewBuilder2.appendParam("creation_id", this.b);
        eventMapBuilderNewBuilder2.appendParam("select_state", albumSelectState.name());
        eventMapBuilderNewBuilder2.appendParam("choose_num", 1);
        AsyncService<IExternalService> asyncServiceAsyncSpi2 = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi2.withDialog(this);
        AsyncResult<R> asyncResultExecute2 = asyncServiceAsyncSpi2.execute(new ALambdaS482S0200000_9(this, bundleLIZLLL, 55));
        asyncResultExecute2.onSuccess(new ALambdaS896S0100000_12(eventMapBuilderNewBuilder2, 734));
        asyncResultExecute2.onFailure(new ALambdaS485S0200000_12(eventMapBuilderNewBuilder2, this, 260));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECQrCodeAlbumActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0100  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r20, int r21, android.content.Intent r22) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.view.ECQrCodeAlbumActivity.onActivityResult(int, int, android.content.Intent):void");
    }
}
