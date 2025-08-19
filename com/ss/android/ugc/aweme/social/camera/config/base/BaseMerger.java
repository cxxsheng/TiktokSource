package com.ss.android.ugc.aweme.social.camera.config.base;

import X.C01B5;
import X.C0LD1;
import X.C0LD2;
import X.C2252381Cz3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.composer.common.ReCreateConfig;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraPreOpenCameraExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraRecordTabTextSettings;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Mode;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS308S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class BaseMerger implements C0LD1 {
    public final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("is_new_story", ProfileManager.VERSION), TuplesKt.to("is_social_camera", ProfileManager.VERSION));

    @Override // X.C0LD1
    public EditorComposer LIZIZ(EditorComposer editorComposer) {
        Intrinsics.checkNotNullParameter(editorComposer, "<this>");
        return editorComposer;
    }

    @Override // X.C0LD1
    public AlbumComposer LJ(AlbumComposer albumComposer) {
        Intrinsics.checkNotNullParameter(albumComposer, "<this>");
        return albumComposer;
    }

    @Override // X.C0LD1
    public final PublishComposer LJFF(PublishComposer publishComposer) {
        Intrinsics.checkNotNullParameter(publishComposer, "<this>");
        return publishComposer;
    }

    @Override // X.C0LD1
    public final BizDataCompat LIZ(BizData bizData) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(bizData, "<this>");
        C0LD2.LIZ(bizData, BizDataCompat.class, new ALambdaS308S0000000_12(1));
        try {
            objCreateFailure = (BizDataCompat) bizData;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.ba.BaseMerger", "merp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("merge social camera but prams not compat: ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        if (!(bizData instanceof BizDataCompat)) {
            bizData = null;
        }
        BizDataCompat bizDataCompat = (BizDataCompat) bizData;
        if (bizDataCompat == null) {
            bizDataCompat = new BizDataCompat();
        }
        LIZJ(bizDataCompat);
        return bizDataCompat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0LD1
    public final CameraComposer LIZLLL(CameraComposer cameraComposer) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(cameraComposer, "<this>");
        Mode mode = cameraComposer.getMode();
        if (mode == null) {
            mode = new Mode(null, new LinkedHashMap(), null, new LinkedHashMap(), new ArrayList(), new ArrayList());
        } else {
            C0LD2.LIZ(mode, Mode.class, new Function0<Object>() { // from class: com.ss.android.ugc.aweme.social.camera.config.base.BaseMerger$mergeCamera$$inlined$tryAsOrDefault$1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new Mode(null, new LinkedHashMap(), null, new LinkedHashMap(), new ArrayList(), new ArrayList());
                }
            });
            try {
                Result.m1866constructorimpl(mode);
                objCreateFailure = mode;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.ba.BaseMerger", "mergeCamera", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("merge social camera but prams not compat: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            }
        }
        mode.getModeName().put(UGCMonitor.TYPE_PHOTO, SocialCameraRecordTabTextSettings.LIZ.getValue());
        cameraComposer.setMode(mode);
        return cameraComposer;
    }

    @Override // X.C0LD1
    public final BizDataCompat LIZJ(BizDataCompat bizDataCompat) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(bizDataCompat, "<this>");
        MainShootBizData mainShootBizData = bizDataCompat.getMainShootBizData();
        if (mainShootBizData == null) {
            mainShootBizData = new MainShootBizData();
        } else {
            C0LD2.LIZ(mainShootBizData, MainShootBizData.class, new ALambdaS308S0000000_12(2));
            try {
                Result.m1866constructorimpl(mainShootBizData);
                objCreateFailure = mainShootBizData;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.cam1.con1.ba.BaseMerger", "merp", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("merge social camera but prams not compat: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            }
        }
        mainShootBizData.setTranslationType(7);
        if (((Boolean) SocialCameraPreOpenCameraExp.LIZ.getValue()).booleanValue()) {
            mainShootBizData.setPreOpenCameraSkipShootWay(Boolean.TRUE);
        }
        bizDataCompat.setMainShootBizData(mainShootBizData);
        ReCreateConfig reCreateConfig = new ReCreateConfig();
        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
        c2252381Cz3.LIZLLL().LJIILL();
        reCreateConfig.setCameraConfigTag("social_camera_main_shoot_camera_name");
        c2252381Cz3.LIZLLL().LJIIJ();
        reCreateConfig.setEditConfigTag("social_camera_main_shoot_editor_name");
        c2252381Cz3.LIZLLL().LJIIL();
        reCreateConfig.setPublishConfigTag("social_camera_main_shoot_publish_name");
        c2252381Cz3.LIZLLL().LJIIIZ();
        reCreateConfig.setAlbumConfigTag("social_camera_main_shoot_album_name");
        c2252381Cz3.LIZLLL().LJIILJJIL();
        reCreateConfig.setBizDataConfigTag("social_camera_main_shoot_biz_data_name");
        c2252381Cz3.LIZLLL().LIZIZ();
        reCreateConfig.setDataConfigTag("social_camera_main_shoot_data_name");
        c2252381Cz3.LIZLLL().LJIIIIZZ();
        reCreateConfig.setFeatureConfigTag("social_camera_main_shoot_feature_name");
        c2252381Cz3.LIZLLL().LJIJ();
        reCreateConfig.setFlowConfigTag("social_camera_main_shoot_flow_name");
        bizDataCompat.setReCreateCreationConfig(reCreateConfig);
        C0LD2.LIZ(bizDataCompat, BizDataCompat.class, new ALambdaS308S0000000_12(0));
        try {
            Result.m1866constructorimpl(bizDataCompat);
            objCreateFailure2 = bizDataCompat;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.so.cam1.con1.ba.BaseMerger", "mergeBizCoreParams", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("merge social camera but prams not compat: ");
            sb2.append(thM1869exceptionOrNullimpl2.getMessage());
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
        }
        bizDataCompat.getCreateAwemeParams().put("social_camera_path", ProfileManager.VERSION);
        bizDataCompat.getCoreTrackParams().put("is_social_camera", ProfileManager.VERSION);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJI("select_privacy_setting", linkedHashMap);
        LJI("click_privacy_setting", linkedHashMap);
        LJI("av_extra_video_frame", linkedHashMap);
        LJI("av_extra_audio_frame", linkedHashMap);
        LJI("av_extra_text_frame", linkedHashMap);
        LJI("av_extra_audio_frame_qps", linkedHashMap);
        LJI("av_extra_video_frame_qps", linkedHashMap);
        LJI("av_extra_text_frame_qps", linkedHashMap);
        bizDataCompat.setComposerMob(linkedHashMap);
        if (C01B5.LIZ() == 1) {
            bizDataCompat.getPassThrough().put("is_daily_mode", ProfileManager.VERSION);
        }
        return bizDataCompat;
    }

    public final void LJI(String str, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZ);
        map.put(str, linkedHashMap);
    }
}
