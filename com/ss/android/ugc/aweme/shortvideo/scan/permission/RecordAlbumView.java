package com.ss.android.ugc.aweme.shortvideo.scan.permission;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C0XNL;
import X.C1473905j4;
import X.C681540QhZ;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.setting.AlbumImageRatio;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.permission.RecordAlbumView;
import com.ss.android.ugc.aweme.shortvideo.widget.UploadButton;
import com.ss.android.vesdk.VEListener;
import defpackage.ScanAlbumSearchBarExp;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordAlbumView extends FrameLayout {
    public View a;
    public UploadButton b;
    public boolean c;
    public long d;
    public C681540QhZ e;
    public LifecycleOwner f;
    public Activity g;
    public boolean h;
    public Bundle i;

    public final Bundle getBundle() {
        return this.i;
    }

    public final void LIZIZ() {
        this.d = System.currentTimeMillis();
        PerfStepMonitor.LIZ.pathStart("creative_tools_pref_path_album_first_frame", AFLambdaS371S0000000_16.get$arr$(243));
        AVPerformance.a.start("tool_performance_open_album_panel", "Permission#clickUploadBtn");
        C681540QhZ c681540QhZ = this.e;
        C681540QhZ c681540QhZ2 = null;
        if (c681540QhZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
            c681540QhZ = null;
        }
        IMediaController.DefaultImpls.stopPrePlay$default(c681540QhZ.LIZ().l0().getMediaController(), null, 1, null);
        C681540QhZ c681540QhZ3 = this.e;
        if (c681540QhZ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
            c681540QhZ3 = null;
        }
        c681540QhZ3.LIZ().DM0(new VEListener.VECallListener() { // from class: X.0Qi2
            @Override // com.ss.android.vesdk.VEListener.VECallListener
            public final void onDone(int i) {
                int i2;
                RecordAlbumView recordAlbumView = this.LIZ;
                if (recordAlbumView.g == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                }
                C681540QhZ c681540QhZ4 = recordAlbumView.e;
                C681540QhZ c681540QhZ5 = null;
                if (c681540QhZ4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                    c681540QhZ4 = null;
                }
                c681540QhZ4.LIZ().l0().getEffectController().pauseEffectAudio(true);
                C681540QhZ c681540QhZ6 = recordAlbumView.e;
                if (c681540QhZ6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                    c681540QhZ6 = null;
                }
                c681540QhZ6.LIZ().Kf1(C1496380ovx.LIZ("bpea-camera_tools_album_scene_release"), true, false);
                C0RXD.LIZ = null;
                IPerfStepMonitor.DefaultImpls.step$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_album_first_frame", "to_upload_activity", null, 4, null);
                AVPerformance.a.step("tool_performance_open_album_panel", "Permission#toUploadActivity");
                C681540QhZ c681540QhZ7 = recordAlbumView.e;
                if (c681540QhZ7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                    c681540QhZ7 = null;
                }
                if (Intrinsics.areEqual(c681540QhZ7.LIZIZ().LJJ().k, "qr_code")) {
                    i2 = 17;
                } else {
                    i2 = 27;
                }
                C681840Qi3 c681840Qi3 = new C681840Qi3(i2);
                c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_SINGLE_PHOTO);
                c681840Qi3.LJIILJJIL(AlbumImageRatio.INSTANCE.getRatioValue(), null);
                c681840Qi3.LJJIFFI("video_shoot_page");
                c681840Qi3.LIZLLL = ScanMobHelper.LIZIZ();
                c681840Qi3.LJFF = "reality";
                C681540QhZ c681540QhZ8 = recordAlbumView.e;
                if (c681540QhZ8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                    c681540QhZ8 = null;
                }
                c681840Qi3.LIZIZ = c681540QhZ8.LIZIZ().F;
                if (!((Boolean) ScanAlbumSearchBarExp.LIZ.getValue()).booleanValue()) {
                    c681840Qi3.LIZ.putBoolean("key_show_album_search_bar", false);
                }
                c681840Qi3.LJIJ("upload_entrance");
                String str = ShortVideoConfig.LJJIIZI;
                c681840Qi3.LJII(0L, -1L);
                Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
                recordAlbumView.i = bundleLIZLLL;
                if (bundleLIZLLL != null) {
                    C681540QhZ c681540QhZ9 = recordAlbumView.e;
                    if (c681540QhZ9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                        c681540QhZ9 = null;
                    }
                    bundleLIZLLL.putParcelable("key_short_video_context", c681540QhZ9.LIZIZ());
                }
                Bundle bundle = recordAlbumView.i;
                if (bundle != null) {
                    bundle.putBoolean("key_av_album_default_single", true);
                }
                Bundle bundle2 = recordAlbumView.i;
                if (bundle2 != null) {
                    bundle2.putInt("key_start_activity_request_code", 3);
                }
                Bundle bundle3 = recordAlbumView.i;
                if (bundle3 != null) {
                    bundle3.putLong("click_album_icon_time", recordAlbumView.d);
                }
                C681540QhZ c681540QhZ10 = recordAlbumView.e;
                if (c681540QhZ10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
                } else {
                    c681540QhZ5 = c681540QhZ10;
                }
                ((InterfaceC681950QiE) c681540QhZ5.d.getValue(c681540QhZ5, C681540QhZ.f[2])).Op(C0GY5.LIZIZ(C680520Qfv.LIZ(recordAlbumView)), recordAlbumView.i, true, false);
            }
        });
        C681540QhZ c681540QhZ4 = this.e;
        if (c681540QhZ4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
        } else {
            c681540QhZ2 = c681540QhZ4;
        }
        ScanMobHelper.LJI(c681540QhZ2.LIZIZ().LJJ().k);
    }

    public final void setBundle(Bundle bundle) {
        this.i = bundle;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sca.per.RecordAlbumView", "com_ss_android_ugc_aweme_shortvideo_scan_permission_RecordAlbumView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordAlbumView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = -1L;
    }

    public final void LIZ(Scene scene, ObjectContainer diContainer, LifecycleOwner lifecycleOwner, Context requireSceneContext, Activity activity) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(requireSceneContext, "requireSceneContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.e = new C681540QhZ(diContainer);
        this.f = lifecycleOwner;
        this.g = activity;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d20a6, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        UploadButton uploadButton = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cqd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        UploadButton uploadButton2 = (UploadButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = uploadButton2;
        if (uploadButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
            uploadButton2 = null;
        }
        C1473905j4.LIZIZ(uploadButton2);
        C681540QhZ c681540QhZ = this.e;
        if (c681540QhZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("injectHelper");
            c681540QhZ = null;
        }
        this.h = c681540QhZ.LIZIZ().LJJ().a;
        if (!this.c) {
            this.c = true;
            if (!RecordComponentsPerfExperiment.LIZ()) {
                AVPerformance.a.start("tool_performance_record_album_cover_loaded_time", "activityCreated");
            }
            UploadButton uploadButton3 = this.b;
            if (uploadButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
                uploadButton3 = null;
            }
            uploadButton3.n = this.h;
            UploadButton uploadButton4 = this.b;
            if (uploadButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
                uploadButton4 = null;
            }
            uploadButton4.LIZ(false);
            UploadButton uploadButton5 = this.b;
            if (uploadButton5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
                uploadButton5 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(uploadButton5, new AbstractViewOnClickListenerC693200R0x() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.permission.RecordAlbumView$initUploadClickEventIfNeeded$1
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view) {
                    CreativePermissionManager.LJJIIJ();
                    Activity activity2 = this.d.g;
                    if (activity2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activity");
                        activity2 = null;
                    }
                    CreativePermissionManager.LIZIZ(activity2, 39, new ALambdaS847S0100000_16(this.d, 587), new ALambdaS900S0100000_16(this.d, 555));
                }
            });
        }
        UploadButton uploadButton6 = this.b;
        if (uploadButton6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadButton");
        } else {
            uploadButton = uploadButton6;
        }
        uploadButton.setVisibility(0);
    }
}
