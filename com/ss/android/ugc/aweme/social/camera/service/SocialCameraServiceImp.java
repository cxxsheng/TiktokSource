package com.ss.android.ugc.aweme.social.camera.service;

import X.C0LBU;
import X.C0T0G;
import X.InterfaceC421950GZq;
import X.InterfaceC543340LCn;
import X.InterfaceC686510Qpa;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraMob;
import com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.services.external.IIMService;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraDelayLoadComponentExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraIntoMainShootExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraNewUIForPublishPermissionExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraNotesModeExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraPreInitVESdkExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraPreOpenCameraExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraPreRegisterConfigExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraPrivatePublishExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraRecordTabTextSettings;
import com.ss.android.ugc.aweme.social.camera.exp.SocialCameraTextSupportUploadImageExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialTextCameraPerformanceOptExp;
import com.ss.android.ugc.aweme.social.camera.exp.SocialTextEditInputOptSetting;
import com.ss.android.ugc.aweme.social.camera.exp.SocialTextOnlySupportOneTextStickerSetting;
import com.ss.android.ugc.aweme.social.camera.exp.SocialTextUseBitmapForFirstFrameSetting;
import com.ss.android.ugc.aweme.social.camera.exp.SolidPathComponentDelayLoadExp;
import com.ss.android.ugc.aweme.social.camera.util.SocialTextCameraOpenUtil;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SocialCameraServiceImp implements ISocialCameraService {
    public static volatile SocialCameraServiceImp LIZ;

    public static SocialCameraServiceImp LJFF() {
        if (LIZ == null) {
            synchronized (SocialCameraServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new SocialCameraServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final C0T0G LIZ() {
        return new C0T0G() { // from class: X.0LCq
            @Override // X.C0T0G
            public final void LJJZ() {
                SocialTextCameraOpenUtil.LIZ();
            }

            @Override // X.C0T0G
            public final void LJLI() {
                SocialTextCameraOpenUtil.LIZLLL();
            }

            @Override // X.C0T0G
            public final void LJJZZIII() {
                if (C2252381Cz3.LIZIZ.LIZIZ().LJFF()) {
                    Task.delay(2000L).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.0JdT
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C543040LBj.LIZIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("tryInitComposeConfigBuilder, cost ");
                            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            StringBuilderCache.release(sb);
                            return 0;
                        }
                    }, ThreadPoolHelper.getIOExecutor());
                }
            }

            @Override // X.C0T0G
            public final void LJL() {
                if (C2252381Cz3.LIZIZ.LIZIZ().LJIIIZ()) {
                    Task.delay(2000L).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.0JdQ
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            IIMService iIMServiceImService;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            IExternalService orNull = IExternalService.Companion.getOrNull();
                            if (orNull != null && (iIMServiceImService = orNull.imService()) != null) {
                                iIMServiceImService.preloadAvEnv();
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("tryPreloadAvEnv, cost ");
                            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            StringBuilderCache.release(sb);
                            return 0;
                        }
                    }, ThreadPoolHelper.getIOExecutor());
                }
            }

            @Override // X.C0T0G
            public final List<String> LJJZZI() {
                if (((Boolean) SocialCameraPreOpenCameraExp.LIZ.getValue()).booleanValue()) {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_story_button", "new_story"});
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final InterfaceC686510Qpa LIZIZ() {
        return new InterfaceC686510Qpa() { // from class: X.1CXf
            @Override // X.InterfaceC686510Qpa
            public final String LIZ() {
                return (String) SocialCameraRecordTabTextSettings.LIZ.getValue();
            }

            @Override // X.InterfaceC686510Qpa
            public final C684930Qn2 LJ() {
                C684930Qn2 c684930Qn2 = SolidPathComponentDelayLoadExp.LIZ;
                return (C684930Qn2) SolidPathComponentDelayLoadExp.LIZIZ.getValue();
            }

            @Override // X.InterfaceC686510Qpa
            public final boolean LJIIJJI() {
                Lazy lazy = SocialCameraPrivatePublishExp.LIZ;
                return ((Boolean) SocialCameraPrivatePublishExp.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC686510Qpa
            public final boolean LJIIL() {
                Lazy lazy = SocialTextCameraPerformanceOptExp.LIZ;
                return ((Boolean) SocialTextCameraPerformanceOptExp.LIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC686510Qpa
            public final boolean LIZIZ() {
                if (((Boolean) SocialCameraDelayLoadComponentExp.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC686510Qpa
            public final boolean LIZJ() {
                Lazy lazy = SocialTextUseBitmapForFirstFrameSetting.LIZ;
                if (((Boolean) SocialTextUseBitmapForFirstFrameSetting.LIZ.getValue()).booleanValue() && C2252381Cz3.LIZIZ.LIZIZ().LJIIL()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC686510Qpa
            public final boolean LIZLLL() {
                Lazy lazy = SocialTextEditInputOptSetting.LIZ;
                if (((Boolean) SocialTextEditInputOptSetting.LIZ.getValue()).booleanValue() && C2252381Cz3.LIZIZ.LIZIZ().LJIIL()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC686510Qpa
            public final boolean LJFF() {
                Lazy lazy = SocialCameraPreRegisterConfigExp.LIZ;
                if (((Boolean) SocialCameraPreRegisterConfigExp.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC686510Qpa
            public final boolean LJI() {
                if (((Boolean) SocialCameraIntoMainShootExp.LIZ.getValue()).booleanValue()) {
                    FriendsDailyUtils.INSTANCE.getClass();
                    if (!FriendsDailyUtils.LIZ()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC686510Qpa
            public final boolean LJII() {
                Lazy lazy = SocialTextOnlySupportOneTextStickerSetting.LIZ;
                if (((Boolean) SocialTextOnlySupportOneTextStickerSetting.LIZ.getValue()).booleanValue() && C2252381Cz3.LIZIZ.LIZIZ().LJIIL()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC686510Qpa
            public final boolean LJIIIIZZ() {
                if (((Boolean) SocialCameraTextSupportUploadImageExp.LIZ.getValue()).booleanValue() && ((Boolean) SocialCameraNotesModeExp.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC686510Qpa
            public final boolean LJIIIZ() {
                Lazy lazy = SocialCameraPreInitVESdkExp.LIZ;
                if (((Boolean) SocialCameraPreInitVESdkExp.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC686510Qpa
            public final boolean LJIIJ() {
                Lazy lazy = SocialCameraNewUIForPublishPermissionExp.LIZ;
                if (((Boolean) SocialCameraNewUIForPublishPermissionExp.LIZ.getValue()).booleanValue() && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().isMateEnable() && AnonymousClass1164.LIZIZ.LJIILL()) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final InterfaceC421950GZq LIZJ() {
        return SocialCameraTextService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final InterfaceC543340LCn LIZLLL() {
        return SocialCameraRouterService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final ISocialCameraFollowShootService LJ() {
        return SocialCameraFollowShootService.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.ISocialCameraService
    public final C0LBU mobService() {
        return new C0LBU() { // from class: X.0U61
            @Override // X.C0LBU
            public final Map<String, String> LIZ() {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_social_camera", ProfileManager.VERSION));
            }

            @Override // X.C0LBU
            public final Map<TrackParamsCondition, List<String>> LIZIZ() {
                C770940U5x c770940U5x = new C770940U5x();
                List<String> list = C770940U5x.LIZ;
                return MapsKt__MapsKt.mapOf(TuplesKt.to(new TrackParamsCondition() { // from class: X.0U5w
                    public static final /* synthetic */ int LIZ = 0;

                    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition
                    public final boolean shouldAppendParams(TrackingContext trackingContext, Map<String, String> currentParams) {
                        Intrinsics.checkNotNullParameter(trackingContext, "trackingContext");
                        Intrinsics.checkNotNullParameter(currentParams, "currentParams");
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition
                    public final Map<String, String> getPresetEventTrackParams(TrackingContext trackingContext) {
                        Map<String, String> items;
                        String str;
                        PageCamera pageCamera;
                        FeatureCamera feature;
                        FeatureCameraMob mob;
                        Intrinsics.checkNotNullParameter(trackingContext, "trackingContext");
                        FeatureConfig featureConfig = trackingContext.getFeatureConfig();
                        if (featureConfig != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (mob = feature.getMob()) != null) {
                            items = mob.getItems();
                        } else {
                            items = null;
                        }
                        if (items == null || (str = items.get("is_social_camera")) == null) {
                            str = "0";
                        }
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_social_camera", str));
                    }
                }, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"click_shoot_page_pic_size", "click_adjust_focal_length", "click_text_keyboard_entrance", "click_text_font_entrance", "select_text_font", "click_text_style_entrance", "select_text_color", "select_text_style", "select_text_paragraph", "click_text_template_entrance", "click_text_template", "click_at_entrance", "add_video_at", "click_text_reading", "tone_click", "input_text", "text_complete", "enter_video_edit_page", "click_toolbar_icon", "send_message", "prop_show", "prop_click", "click_diy_prop_entrance", "click_diy_prop_confirm", "change_background_color", "click_beautify_tab", "select_filter", "click_prop_entrance", "prop_show", "prop_click", "prop_try", "publish", "publish_finish", "record_video", "enter_album_page", "enter_video_shoot_page", "enter_video_post_page", "publish", "publish_finish", "save_draft", "download", "av_extra_video_frame", "av_extra_audio_frame", "av_extra_text_frame", "av_extra_audio_frame_qps", "av_extra_video_frame_qps", "av_extra_text_frame_qps", "publish", "publish_finish", "publish_fail", "tool_camera_open", "tool_camera_open_success", "tool_camera_open_fail", "tool_camera_release", "tool_camera_release_success", "tool_camera_release_fail", "tool_camera_start_preview", "tool_camera_start_preview_success", "tool_camera_start_preview_fail", "tool_camera_stop_preview", "tool_camera_stop_preview_success", "tool_camera_stop_preview_fail", "tool_mic_init", "tool_mic_init_success", "tool_mic_init_fail", "tool_mic_open", "tool_mic_open_success", "tool_mic_open_fail", "tool_mic_release", "tool_mic_release_success", "tool_mic_release_fail", "tool_flash_open", "tool_flash_open_fail", "tool_flash_close", "click_continue_uploading_sheet", "tool_performance_record_first_frame", "tool_performance_video_record", "tool_performance_edit_first_frame", "draft_save", "draft_load"})), TuplesKt.to(new TrackParamsCondition() { // from class: X.0U5v
                    public static final /* synthetic */ int LIZ = 0;

                    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition
                    public final Map<String, String> getPresetEventTrackParams(TrackingContext trackingContext) {
                        Intrinsics.checkNotNullParameter(trackingContext, "trackingContext");
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_new_story", ProfileManager.VERSION));
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.track.TrackParamsCondition
                    public final boolean shouldAppendParams(TrackingContext trackingContext, Map<String, String> currentParams) {
                        Map<String, String> items;
                        PageCamera pageCamera;
                        FeatureCamera feature;
                        FeatureCameraMob mob;
                        Intrinsics.checkNotNullParameter(trackingContext, "trackingContext");
                        Intrinsics.checkNotNullParameter(currentParams, "currentParams");
                        FeatureConfig featureConfig = trackingContext.getFeatureConfig();
                        if (featureConfig != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (mob = feature.getMob()) != null) {
                            items = mob.getItems();
                        } else {
                            items = null;
                        }
                        if ((items != null && items.containsKey("is_social_camera")) || trackingContext.isNewStory()) {
                            return true;
                        }
                        return false;
                    }
                }, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"av_extra_video_frame", "av_extra_audio_frame", "av_extra_text_frame", "av_extra_audio_frame_qps", "av_extra_video_frame_qps", "av_extra_text_frame_qps", "publish", "publish_finish", "publish_fail", "click_continue_uploading_sheet", "tool_performance_record_first_frame", "tool_performance_video_record", "tool_performance_edit_first_frame", "draft_save", "draft_load"})), TuplesKt.to(c770940U5x, CollectionsKt__CollectionsJVMKt.listOf("change_record_mode")));
            }
        };
    }
}
