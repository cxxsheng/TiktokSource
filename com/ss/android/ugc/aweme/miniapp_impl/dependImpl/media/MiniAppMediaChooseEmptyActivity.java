package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.defaults.image.AlbumMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes5.dex */
public class MiniAppMediaChooseEmptyActivity extends FragmentActivity {
    public j a;
    public int b;
    public boolean c;

    public final void init() {
        overridePendingTransition(0, 0);
        Window window = getWindow();
        window.setGravity(8388659);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = 1;
        attributes.width = 1;
        window.setAttributes(attributes);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[AlbumMode.values().length];
            LIZ = iArr;
            try {
                iArr[AlbumMode.CHOICE_COMPRESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.dep1.med.MiniAppMediaChooseEmptyActivity$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[AlbumMode.CHOICE_ORIGIN.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.dep1.med.MiniAppMediaChooseEmptyActivity$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[AlbumMode.CHOICE_OPTIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.dep1.med.MiniAppMediaChooseEmptyActivity$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.dep1.med.MiniAppMediaChooseEmptyActivity", "com_ss_android_ugc_aweme_miniapp_impl_dependImpl_media_MiniAppMediaChooseEmptyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.dep1.med.MiniAppMediaChooseEmptyActivity", "com_ss_android_ugc_aweme_miniapp_impl_dependImpl_media_MiniAppMediaChooseEmptyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0128, code lost:
    
        if (androidx.core.content.ContextCompat.checkSelfPermission(r4.LIZ(), "android.permission.READ_EXTERNAL_STORAGE") != 0) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012e A[Catch: all -> 0x0164, TryCatch #0 {all -> 0x0164, blocks: (B:22:0x00bd, B:24:0x00c7, B:26:0x00d2, B:31:0x00e6, B:46:0x012e, B:47:0x0133, B:34:0x00f4, B:37:0x0102, B:39:0x0112, B:49:0x0157, B:42:0x011d), top: B:54:0x00bd }] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaChooseEmptyActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        LinkedList linkedList;
        Intent intent2 = intent;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        if (intent2 == null) {
            intent2 = new Intent();
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        if (this.b == 2) {
            j jVar = this.a;
            jVar.getClass();
            ArrayList arrayList2 = new ArrayList();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "miniapp_head_upload");
            eventMapBuilderNewBuilder.appendParam("type", "tools");
            ArrayList parcelableArrayListExtra = intent2.getParcelableArrayListExtra("key_choose_media_data");
            boolean z = !intent2.getBooleanExtra("key_album_image_compress", true);
            if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                linkedList = new LinkedList();
                Iterator it = parcelableArrayListExtra.iterator();
                while (it.hasNext()) {
                    MediaModel mediaModel = (MediaModel) it.next();
                    if (mediaModel != null && !TextUtils.isEmpty(mediaModel.getFileLocalUriPath())) {
                        linkedList.add(Uri.parse(mediaModel.getFileLocalUriPath()));
                    } else {
                        BdpLogger.d("MiniAppMediaPresenter", "mediaModel is null or uriPath is empty");
                    }
                }
            } else {
                BdpLogger.d("MiniAppMediaPresenter", "mediaModels are empty");
                eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, "mediaModels are empty");
                linkedList = null;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_album", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaPresenter", "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaPresenter", "getGalleryMediaList", "(Landroid/content/Intent;)Ljava/util/List;", "0");
            if (linkedList == null) {
                linkedList = new LinkedList();
            }
            Iterator it2 = linkedList.iterator();
            while (it2.hasNext()) {
                Uri uri = (Uri) it2.next();
                Bundle bundle = new Bundle();
                bundle.putString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, BdFileUtils.convertUriToPath(jVar.LIZIZ, uri));
                bundle.putBoolean("is_original", z);
                arrayList2.add(bundle);
            }
            arrayList.addAll(arrayList2);
        }
        intent2.putParcelableArrayListExtra("key_media_list", arrayList);
        super.onActivityResult(i, i2, intent2);
        setResult(11, intent2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult, mediaList size: ");
        sb.append(arrayList.size());
        sb.append(", data added = ");
        sb.append(intent2.getParcelableArrayListExtra("key_media_list"));
        sb.append(", mCurrentType = ");
        sb.append(this.b);
        BdpLogger.d("MiniAppMediaChooseEmptyActivity", StringBuilderCache.release(sb));
        ShareServiceImpl.LIZIZ().setIsCanShow(this.c);
        finish();
        SceneContextTracker.pop(zPush);
    }
}
