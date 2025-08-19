package com.ss.android.ugc.aweme.sticker.flash_mob;

import X.C01ZR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS37S2100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class FlashMobMobHelper {
    public static final FlashMobMobHelper LIZ = new FlashMobMobHelper();
    public static String LIZIZ = "";
    public static long LIZJ;

    public static boolean LIZ(InteractStickerStruct interactStickerStruct) {
        FlashMobInfoStruct flashMobInfoStruct;
        if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null && flashMobInfoStruct.isJoinMode()) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (str != null && str.length() != 0) {
            try {
                for (Map.Entry entry : ((HashMap) C01ZR.LJ(new JSONObject(str))).entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        eventMapBuilder.appendParam(str2, (String) value);
                    } else {
                        eventMapBuilder.appendParam(str2, value);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fla2.fla20", "maccon2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJ(VideoPublishEditModel publishEditModel, String enterMethod) {
        int i;
        int i2;
        FlashMobInfoStruct flashMobInfoStruct;
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        String contentSource = publishEditModel.getEditReportModel().getContentSource();
        String contentType = publishEditModel.getEditReportModel().getContentType();
        String creationId = publishEditModel.getEditContextModel().getCreationId();
        String shootWay = publishEditModel.getEditReportModel().getShootWay();
        InteractStickerStruct flashMobStruct = publishEditModel.getFlashMobStruct();
        if (flashMobStruct != null && LIZ(flashMobStruct)) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = i ^ 1;
        InteractStickerStruct flashMobStruct2 = publishEditModel.getFlashMobStruct();
        String str = null;
        if (flashMobStruct2 != null && flashMobStruct2.flashMobInfo != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        InteractStickerStruct flashMobStruct3 = publishEditModel.getFlashMobStruct();
        if (flashMobStruct3 != null && (flashMobInfoStruct = flashMobStruct3.flashMobInfo) != null) {
            str = flashMobInfoStruct.id;
        }
        ALambdaS141S1100000_16 aLambdaS141S1100000_16 = new ALambdaS141S1100000_16(enterMethod, publishEditModel, 42);
        getClass();
        LIZIZ("enter_flash_mob_edit_page", "video_edit_page", contentSource, contentType, creationId, shootWay, enterMethod, i3, i2, str, null, aLambdaS141S1100000_16);
    }

    public final void LJI(ShortVideoContext shortVideoContext, String enterMethod) {
        int i;
        int i2;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZJ < 1000) {
            return;
        }
        LIZJ = jCurrentTimeMillis;
        String contentSource = shortVideoContext.getEditReportModel().getContentSource();
        String contentType = shortVideoContext.getEditReportModel().getContentType();
        String str = shortVideoContext.F;
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        InteractStickerStruct interactStickerStructLJIIIZ = shortVideoContext.LJIIIZ();
        if (interactStickerStructLJIIIZ != null && (flashMobInfoStruct2 = interactStickerStructLJIIIZ.flashMobInfo) != null && flashMobInfoStruct2.isJoinMode) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = i ^ 1;
        InteractStickerStruct interactStickerStructLJIIIZ2 = shortVideoContext.LJIIIZ();
        String str2 = null;
        if (interactStickerStructLJIIIZ2 != null && interactStickerStructLJIIIZ2.flashMobInfo != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        InteractStickerStruct interactStickerStructLJIIIZ3 = shortVideoContext.LJIIIZ();
        if (interactStickerStructLJIIIZ3 != null && (flashMobInfoStruct = interactStickerStructLJIIIZ3.flashMobInfo) != null) {
            str2 = flashMobInfoStruct.id;
        }
        ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(shortVideoContext, 824);
        getClass();
        LIZIZ("enter_flash_mob_edit_page", "video_shoot_page", contentSource, contentType, str, shootWay, enterMethod, i3, i2, str2, null, aLambdaS900S0100000_16);
    }

    public static void LJFF(IEditDataDelegate editData, String enterMethod) {
        int i;
        String flashMobId;
        FlashMobExtraData flashMobExtraData;
        FlashMobMobHelper flashMobMobHelper = LIZ;
        Intrinsics.checkNotNullParameter(editData, "editData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        String contentSource = editData.getShortVideoContext().getEditReportModel().getContentSource();
        String contentType = editData.getShortVideoContext().getEditReportModel().getContentType();
        String creationId = editData.getShortVideoContext().getEditContextModel().getCreationId();
        String shootWay = editData.getShortVideoContext().getEditReportModel().getShootWay();
        int i2 = !LIZ(editData.getShortVideoContext().getEditReportModel().getFlashMobStruct()) ? 1 : 0;
        InteractStickerStruct flashMobStruct = editData.getShortVideoContext().getEditReportModel().getFlashMobStruct();
        if (flashMobStruct != null && flashMobStruct.flashMobInfo != null) {
            i = 1;
        } else {
            i = 0;
        }
        EditReportModel editReportModel = editData.getShortVideoContext().getEditReportModel();
        if (editReportModel != null && (flashMobExtraData = editReportModel.getFlashMobExtraData()) != null) {
            flashMobId = flashMobExtraData.getFlashMobId();
        } else {
            flashMobId = null;
        }
        ALambdaS37S2100000_16 aLambdaS37S2100000_16 = new ALambdaS37S2100000_16(enterMethod, (String) null, editData, 5);
        flashMobMobHelper.getClass();
        LIZIZ("enter_flash_mob_edit_page", "video_edit_page", contentSource, contentType, creationId, shootWay, enterMethod, i2, i, flashMobId, null, aLambdaS37S2100000_16);
    }

    public static void LIZIZ(String event, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final int i, final int i2, final String str7, final FlashMobInfoStruct flashMobInfoStruct, final Function1 function1) {
        Intrinsics.checkNotNullParameter(event, "event");
        CreativeMonitorExperiment.LJII(event, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper$mob$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", str);
                creativeMobEvent.appendParam("content_source", str2);
                creativeMobEvent.appendParam("content_type", str3);
                creativeMobEvent.appendParam("creation_id", str4);
                creativeMobEvent.appendParam("shoot_way", str5);
                creativeMobEvent.appendParam("enter_method", str6);
                creativeMobEvent.appendParam("is_initiator", i);
                creativeMobEvent.appendParam("has_flash_mob", i2);
                creativeMobEvent.appendParam("flash_mob_id", str7);
                FlashMobInfoStruct flashMobInfoStruct2 = flashMobInfoStruct;
                if (flashMobInfoStruct2 != null) {
                    String str8 = flashMobInfoStruct2.inspirationId;
                    if (str8 != null && str8.length() > 0) {
                        creativeMobEvent.appendParam("inspire_id", str8);
                    }
                    String str9 = flashMobInfoStruct2.inspirationChannel;
                    if (str9 != null && str9.length() > 0) {
                        creativeMobEvent.appendParam("inspire_channel", str9);
                    }
                    String str10 = flashMobInfoStruct2.inspirationType;
                    if (str10 != null && str10.length() > 0) {
                        creativeMobEvent.appendParam("inspire_type", str10);
                    }
                }
                Function1<EventMapBuilder, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(creativeMobEvent);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
