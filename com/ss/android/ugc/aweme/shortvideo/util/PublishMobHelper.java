package com.ss.android.ugc.aweme.shortvideo.util;

import X.C0T54;
import X.C0T70;
import X.C0TEN;
import X.C0TIK;
import X.C2268221DjV;
import X.C711530Roq;
import X.C718210Rzc;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS15S1110000_17;
import kotlin.jvm.internal.ALambdaS19S1101000_17;
import kotlin.jvm.internal.ALambdaS1S2210000_17;
import kotlin.jvm.internal.ALambdaS28S0102000_9;
import kotlin.jvm.internal.ALambdaS2S1103000_17;
import kotlin.jvm.internal.ALambdaS63S0201000_9;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:370:0x0a5e  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0a90  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0a9c  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0aa9  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0aba  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0acb  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0b3f  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0b63 A[PHI: r1
      0x0b63: PHI (r1v93 java.lang.String) = (r1v92 java.lang.String), (r1v105 java.lang.String) binds: [B:418:0x0b4f, B:424:0x0b61] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0b6c  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0b8f  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0bb0  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0bc2  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0bf2  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0c0e  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0c4d  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0cee  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0d05  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0d29  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0d42  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0d45  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0d51  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0d58  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0d5b  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0dd1  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0e12 A[LOOP:5: B:538:0x0e0c->B:540:0x0e12, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0e5e  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0e8c  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0edb  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0f04 A[LOOP:7: B:577:0x0efe->B:579:0x0f04, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0f1a  */
    /* JADX WARN: Type inference failed for: r0v390, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(android.content.Context r30, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r31, int r32, int r33, java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 3910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper.LJIIJJI(android.content.Context, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, int, int, java.lang.String):void");
    }

    @JvmStatic
    public static final void LJJII() {
        CreativeMonitorExperiment.LJII("post_user_declaration_option", new ALambdaS69S1000000_18("video_post_page", 12));
    }

    public static void LIZIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("ai_select_cover_show", new ALambdaS135S1100000_9(model, "video_post_page", 41));
    }

    public static void LIZLLL(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        CreativeMonitorExperiment.LJII("click_privacy_setting", new ALambdaS142S1100000_17(publishData, "video_post_page", 22));
    }

    public static void LJ(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("cover_click", new ALambdaS142S1100000_17(model, "video_post_page", 23));
    }

    public static void LJFF(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        CreativeMonitorExperiment.LJII("click_edit_area", new ALambdaS901S0100000_17(publishData, 201));
    }

    public static void LJII(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        CreativeMonitorExperiment.LJII("click_cover_entrance", new ALambdaS15S1110000_17(publishData, "video_post_page", true, 7));
    }

    public static void LJIIZILJ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        CreativeMonitorExperiment.LJII("exit_open_long_title", new ALambdaS901S0100000_17(publishData, 202));
    }

    public static void LJIJ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        CreativeMonitorExperiment.LJII("click_open_long_title", new ALambdaS901S0100000_17(publishData, 203));
    }

    public static void LJJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("thumbnail_bar_edit_position", new ALambdaS63S0201000_9(creationData, creationData.getEditorData().getMediaCount(), MobUtilsKt.LJJJJZ(creationData), 9));
    }

    public static void LIZJ(VideoPublishEditModel model, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_privacy_setting", new ALambdaS135S1100000_9(model, str, 42));
    }

    public static void LJIIJ(PublishData publishData, int i) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        CreativeMonitorExperiment.LJII("click_preview_entrance", new ALambdaS19S1101000_17(publishData, "video_post_page", i, 2));
    }

    public static void LJIIL(VideoPublishEditModel model, String type) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(type, "type");
        CreativeMonitorExperiment.LJII("pre_add_title", new ALambdaS135S1100000_9(model, type, 43));
    }

    public static void LJIILIIL(PublishData publishData, String type) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(type, "type");
        CreativeMonitorExperiment.LJII("pre_add_title", new ALambdaS142S1100000_17(publishData, type, 24));
    }

    public static void LJIILJJIL(int i, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_save_title", new ALambdaS114S0101000_9(model, i, 13));
    }

    public static void LJIJI(VideoPublishEditModel mModel, String quitMethod) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(quitMethod, "quitMethod");
        CreativeMonitorExperiment.LJII("quit_photo_preview_page", new ALambdaS135S1100000_9(mModel, quitMethod, 44));
    }

    public static void LJIJJ(PublishData publishData, String method) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(method, "method");
        CreativeMonitorExperiment.LJII("post_page_photo_slide", new ALambdaS135S1100000_9(publishData, method, 45));
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, RedPacketInfo redPacketInfo) {
        String str;
        if (redPacketInfo != null) {
            if (redPacketInfo.isMicroGameSwitchOn()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            eventMapBuilder.appendParam("is_mg_redpacket", str);
            eventMapBuilder.appendParam("redpacket_id", redPacketInfo.getRedPacketId());
            eventMapBuilder.appendParam("redpacket_coupon_id", redPacketInfo.getCouponId());
            eventMapBuilder.appendParam("redpacket_number", redPacketInfo.getRedPacketNum());
        }
    }

    public static void LJIILL(VideoPublishEditModel model, int i, int i2) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("drag_multi_photo", new ALambdaS28S0102000_9(model, i, i2, 1));
    }

    public static void LJIILLIIL(CreationData creationData, int i, int i2) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("drag_multi_photo", new ALambdaS28S0102000_9(creationData, i, i2, 2));
    }

    public static void LJJIFFI(final CreationData creationData, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        final int iLJJJJZ = MobUtilsKt.LJJJJZ(creationData);
        final C711530Roq mediaCount = creationData.getEditorData().getMediaCount();
        CreativeMonitorExperiment.LJII("thumbnail_bar_edit_position", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper$mobThumbnailEditPosition$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_source", creationData.getEditReportModel().getContentSource());
                creativeMobEvent.appendParam("enter_from", "video_post_page");
                creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
                creativeMobEvent.appendParam("is_multi_content", mediaCount.LIZIZ() ? 1 : 0);
                creativeMobEvent.appendParam("original_pic_location", i);
                creativeMobEvent.appendParam("pre_loc", i);
                creativeMobEvent.appendParam("new_pic_location", i2);
                creativeMobEvent.appendParam("to_loc", i2);
                creativeMobEvent.appendParam("pre_multi_content", iLJJJJZ);
                if (CreationReviewerExtKt.LLLLZLLIL(creationData)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                creativeMobEvent.appendParam("is_note", str);
                int i3 = i;
                int i4 = i2;
                if (i3 < i4) {
                    str2 = "back";
                } else if (i3 > i4) {
                    str2 = "front";
                } else {
                    str2 = "none";
                }
                creativeMobEvent.appendParam("drag_type", str2);
                creativeMobEvent.appendParam("is_infini", 1);
                creativeMobEvent.appendParam("is_delete", 0);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIIIZ(VideoPublishEditModel model, int i, String str) {
        Intrinsics.checkNotNullParameter(model, "model");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(model);
        CreativeMonitorExperiment.LJII("click_preview_entrance", new ALambdaS2S1103000_17(model, str, pairLJJLIIIJ.getFirst().intValue(), pairLJJLIIIJ.getSecond().intValue(), i, 0));
    }

    public static void LJI(VideoPublishEditModel model, String str, String str2, boolean z, Map map) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII("click_cover_entrance", new ALambdaS1S2210000_17(model, (VideoPublishEditModel) str, str2, (String) z, (boolean) map, (Map<String, String>) 0));
    }

    public static void LJIL(final int i, final PublishData publishData, final int i2, final String exitMethod, final int i3) {
        final String str = "video_post_page";
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        CreativeMonitorExperiment.LJII("select_privacy_setting", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper$mobSelectPrivacySetting$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                BizDataSchemaCompat bizDataSchemaCompat;
                Map<String, Map<String, String>> composerMob;
                Map<String, String> map;
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                String visiblePermissionDesc = privacyPermissionService.getVisiblePermissionDesc(i, true, "public");
                creativeMobEvent.appendParam("creation_id", publishData.getCreationId());
                creativeMobEvent.appendParam("shoot_way", publishData.getMobData().getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_source", publishData.getMobData().getContentSource());
                creativeMobEvent.appendParam("content_type", publishData.getMobData().getContentType());
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("to_status", visiblePermissionDesc);
                creativeMobEvent.appendParam("enter_method", "publishing");
                C0T70.LIZ(1, creativeMobEvent, "is_infini", C718210Rzc.LIZIZ(publishData));
                int i4 = i3;
                if (i4 != -1) {
                    creativeMobEvent.appendParam("from_status", privacyPermissionService.getVisiblePermissionDesc(i4, true, "public"));
                }
                if (TextUtils.equals(exitMethod, "auto")) {
                    creativeMobEvent.appendParam("exit_method", exitMethod);
                }
                if (i2 != -1) {
                    C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
                    Intrinsics.checkNotNull(currentUser);
                    if (currentUser.LIZLLL()) {
                        str2 = "off";
                    } else {
                        str2 = "on";
                    }
                    creativeMobEvent.appendParam("button_to_status_all", str2);
                }
                String strLJFF = C0TEN.LJFF(publishData);
                if (strLJFF != null && strLJFF.length() > 0) {
                    creativeMobEvent.appendParam("group_id", strLJFF);
                }
                Creation composerData = publishData.getComposerData();
                BizData bizData = null;
                if (composerData != null) {
                    bizData = composerData.getBizData();
                }
                if ((bizData instanceof BizDataCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get("select_privacy_setting")) != null) {
                    creativeMobEvent.appendParam(map);
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    public static void LJJ(PublishData publishData, int i, boolean z, boolean z2, int i2) {
        String str;
        String str2;
        int i3 = 0;
        if ((i2 & 4) != 0) {
            i = 0;
        }
        ?? r10 = z;
        if ((i2 & 8) != 0) {
            r10 = 0;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Pair<Integer, Integer> pairLJIILJJIL = C0TEN.LJIILJJIL(publishData);
        int iIntValue = pairLJIILJJIL.getFirst().intValue();
        int iIntValue2 = pairLJIILJJIL.getSecond().intValue();
        final ?? NewBuilder = EventMapBuilder.newBuilder();
        NewBuilder.appendParam("creation_id", publishData.getCreationId());
        NewBuilder.appendParam("enter_from", "video_post_page");
        NewBuilder.appendParam("shoot_way", publishData.getMobData().getEditReportModel().getShootWay());
        NewBuilder.appendParam("shoot_entrance", publishData.getMobData().getEditReportModel().getStoryShootEntrance());
        NewBuilder.appendParam("content_source", publishData.getMobData().getEditReportModel().getContentSource());
        NewBuilder.appendParam("content_type", publishData.getMobData().getContentType());
        if (!C0T54.LIZIZ(publishData) && !C0T54.LIZJ(publishData)) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        NewBuilder.appendParam("is_note", str);
        if (iIntValue + iIntValue2 > 1) {
            i3 = 1;
        }
        NewBuilder.appendParam("is_multi_content", i3);
        NewBuilder.appendParam("route", ProfileManager.VERSION);
        NewBuilder.appendParam("click_pic_cnt", i);
        C0T70.LIZ(1, NewBuilder, "is_infini", C718210Rzc.LIZIZ(publishData));
        NewBuilder.appendParam("is_click_add", r10);
        if (r10 != 0) {
            str2 = "plus_icon";
        } else if (z2) {
            str2 = "long_press";
        } else {
            str2 = "other_pic";
        }
        NewBuilder.appendParam("click_area", str2);
        if (C0TEN.LJIILL(publishData)) {
            NewBuilder.appendParam("is_again_edit", ProfileManager.VERSION);
        } else {
            NewBuilder.appendParam("is_again_edit", "0");
        }
        CreativeMonitorExperiment.LJII("thumbnail_bar_edit_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper$mobThumbnailClick$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(NewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJIJJLI(final int i, final VideoPublishEditModel model, final String str, final int i2, final String exitMethod, final int i3) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        CreativeMonitorExperiment.LJII("select_privacy_setting", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper$mobSelectPrivacySetting$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                BizDataSchemaCompat bizDataSchemaCompat;
                Map<String, Map<String, String>> composerMob;
                Map<String, String> map;
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                String visiblePermissionDesc = privacyPermissionService.getVisiblePermissionDesc(i, true, "public");
                creativeMobEvent.appendParam("creation_id", model.getEditContextModel().getCreationId());
                creativeMobEvent.appendParam("shoot_way", model.getEditReportModel().getShootWay());
                creativeMobEvent.appendParam("content_source", model.getEditReportModel().getContentSource());
                creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(model));
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("to_status", visiblePermissionDesc);
                creativeMobEvent.appendParam("enter_method", "publishing");
                int i4 = i3;
                if (i4 != -1) {
                    creativeMobEvent.appendParam("from_status", privacyPermissionService.getVisiblePermissionDesc(i4, true, "public"));
                }
                if (TextUtils.equals(exitMethod, "auto")) {
                    creativeMobEvent.appendParam("exit_method", exitMethod);
                }
                if (i2 != -1) {
                    C0TIK currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser();
                    Intrinsics.checkNotNull(currentUser);
                    if (currentUser.LIZLLL()) {
                        str2 = "off";
                    } else {
                        str2 = "on";
                    }
                    creativeMobEvent.appendParam("button_to_status_all", str2);
                }
                String str3 = model.awemeId;
                if (str3 != null && str3.length() > 0) {
                    creativeMobEvent.appendParam("group_id", model.awemeId);
                }
                Creation creation = model.getCreation();
                BizData bizData = null;
                if (creation != null) {
                    bizData = creation.getBizData();
                }
                if ((bizData instanceof BizDataCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get("select_privacy_setting")) != null) {
                    creativeMobEvent.appendParam(map);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
