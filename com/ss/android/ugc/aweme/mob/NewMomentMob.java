package com.ss.android.ugc.aweme.mob;

import X.C0T61;
import X.C0T70;
import X.C0TRM;
import X.C1080060e6T;
import X.C1289670jYY;
import X.C2268221DjV;
import X.C503140JhV;
import X.C701330RWe;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.property.OpenNewBrush;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NewMomentMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(CreationData creationData) {
        String cameraDirection;
        Object zoomType;
        FilterBean filterBean;
        List<Effect> beautyMetadata;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_painted", Boolean.FALSE);
        NewMomentEnterEditParam momentModel = creationData.getMomentModel();
        Object objValueOf = null;
        if (momentModel != null) {
            cameraDirection = momentModel.getCameraDirection();
        } else {
            cameraDirection = null;
        }
        eventMapBuilderNewBuilder.appendParam("camera_direction", cameraDirection);
        NewMomentEnterEditParam momentModel2 = creationData.getMomentModel();
        if (momentModel2 != null) {
            zoomType = momentModel2.getZoomType();
        } else {
            zoomType = null;
        }
        eventMapBuilderNewBuilder.appendParam("zoom_type", zoomType);
        NewMomentEnterEditParam momentModel3 = creationData.getMomentModel();
        boolean z = true;
        if (momentModel3 != null && (beautyMetadata = momentModel3.getBeautyMetadata()) != null) {
            objValueOf = Boolean.valueOf(!beautyMetadata.isEmpty());
        }
        eventMapBuilderNewBuilder.appendParam("is_beautify", objValueOf);
        eventMapBuilderNewBuilder.appendParam("moment_type", UGCMonitor.TYPE_PHOTO);
        eventMapBuilderNewBuilder.appendParam("content_source", "shoot");
        eventMapBuilderNewBuilder.appendParam("is_direct_shoot", 1);
        eventMapBuilderNewBuilder.appendParam("is_redpocket", 0);
        NewMomentEnterEditParam momentModel4 = creationData.getMomentModel();
        if (momentModel4 != null) {
            if (momentModel4.getMomentRatio() != 1.0f) {
                z = false;
            }
            if (z) {
                eventMapBuilderNewBuilder.appendParam("pic_frame", "square");
            } else {
                eventMapBuilderNewBuilder.appendParam("pic_frame", "full");
            }
        }
        eventMapBuilderNewBuilder.appendParam("camera_tab", "moment");
        eventMapBuilderNewBuilder.appendParam("photo_exchange_type", "");
        eventMapBuilderNewBuilder.appendParam("from_photo_exchange_type", "");
        eventMapBuilderNewBuilder.appendParam("camera_tab_enter_method", "landing");
        eventMapBuilderNewBuilder.appendParam("is_moment_frame", C2268221DjV.LIZ().LJJIJ().newMomentSaveLocalWithFrame() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_moment_auto_save", C2268221DjV.LIZ().LJJIJ().newMomentSaveLocalWhenPublish() ? 1 : 0);
        NewMomentEnterEditParam momentModel5 = creationData.getMomentModel();
        if (momentModel5 != null && (filterBean = momentModel5.getFilterBean()) != null) {
            eventMapBuilderNewBuilder.appendParam("filter_id", filterBean.getId());
            eventMapBuilderNewBuilder.appendParam("filter_name", filterBean.getName());
        }
        CreativeMonitorExperiment.LJII("close_friends_moment_publish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.mob.NewMomentMob$mobPublish$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(CreationData model, String downloadMethod) {
        String str;
        boolean z;
        boolean z2;
        Object creationMode;
        Map<String, String> map;
        BizData bizData;
        Map<String, String> coreTrackParams;
        Set<Map.Entry<String, String>> setEntrySet;
        CreationModel creationModel;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(downloadMethod, "downloadMethod");
        final EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilder.appendParam("download_method", downloadMethod);
        eventMapBuilder.appendParam("download_type", "self");
        eventMapBuilder.appendParam("aweme_type", "close_friends_moment");
        eventMapBuilder.appendParam("is_watermarked_self", !C503140JhV.LIZ() ? 1 : 0);
        eventMapBuilder.appendParam("content_source", model.getEditReportModel().getContentSource());
        eventMapBuilder.appendParam("content_type", "multi_photo");
        eventMapBuilder.appendParam("creation_id", model.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("pic_cnt", 1);
        eventMapBuilder.appendParam("tab_name", CreationReviewerExtKt.LJLJJL(model));
        eventMapBuilder.appendParam("shoot_way", model.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("entrance", model.getEditReportModel().getShootEntrance());
        int i = 0;
        eventMapBuilder.appendParam("is_multi_content", 0);
        eventMapBuilder.appendParam("category_da", 19);
        int quickSaveType = model.getEditReportModel().getQuickSaveType();
        if (quickSaveType != 6 && quickSaveType != 8) {
            if (quickSaveType != 9) {
                str = ProfileManager.VERSION;
            } else {
                str = "4";
            }
        } else {
            str = "3";
        }
        eventMapBuilder.appendParam("edit_page_icon", str);
        eventMapBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
        String enterMethod = model.getEditReportModel().getEnterMethod();
        if (!Intrinsics.areEqual(model.getEditReportModel().getEnterMethod(), "re_edit_after_delete") && !Intrinsics.areEqual(model.getEditReportModel().getEnterMethod(), "click_anchor")) {
            z = false;
        } else {
            z = true;
        }
        C0T70.LIZIZ(eventMapBuilder, "enter_method", enterMethod, z);
        eventMapBuilder.appendParam("download_path", "local");
        String canvasBaseColorType = model.getEditReportModel().getCanvasBaseColorType();
        if (model.getEditReportModel().getCanvasBaseColorType() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        C0T70.LIZIZ(eventMapBuilder, "color_type", canvasBaseColorType, z2);
        String shootEnterFrom = model.getEditReportModel().getShootEnterFrom();
        String plusIconType = "";
        if (shootEnterFrom == null) {
            shootEnterFrom = "";
        }
        eventMapBuilder.appendParam("shoot_entrance", shootEnterFrom);
        if (OpenNewBrush.LIZ()) {
            eventMapBuilder.appendParam("is_painted", CreationReviewerExtKt.LJLLL(model) ? 1 : 0);
        } else {
            eventMapBuilder.appendParam("is_painted", model.getEditReportModel().isPainted());
        }
        eventMapBuilder.appendParam("is_moment_frame", C2268221DjV.LIZ().LJJIJ().newMomentSaveLocalWithFrame() ? 1 : 0);
        eventMapBuilder.appendParam("is_moment_auto_save", Intrinsics.areEqual(downloadMethod, "auto") ? 1 : 0);
        if (C701330RWe.LJJIIJ(model.getEditReportModel().getShootWay(), true)) {
            eventMapBuilder.appendParam("shoot_enter_from", model.getEditReportModel().getShootEnterFrom());
            eventMapBuilder.appendParam("shoot_enter_method", model.getEditReportModel().getShootEnterMethod());
        }
        eventMapBuilder.appendParam("login_status", CreativeLoginDSLKt.LJI());
        if (model.getEditReportModel().getQuickSaveType() == 1 || model.getEditReportModel().getQuickSaveType() == 8 || model.getEditReportModel().getQuickSaveType() == 6) {
            SaveLocalModel saveLocalModel = model.getSaveLocalModel();
            if (saveLocalModel != null && saveLocalModel.getNeedMockSuccess()) {
                i = 1;
            }
            eventMapBuilder.appendParam("is_mock_valid", i);
        }
        eventMapBuilder.appendParam("is_minimalism", CreationReviewerExtKt.j0(model) ? 1 : 0);
        if (StringUtilsKt.isNonNullOrEmpty(model.getPassThroughData().getPlusIconType())) {
            plusIconType = model.getPassThroughData().getPlusIconType();
        }
        eventMapBuilder.appendParam("plus_icon_type", plusIconType);
        C1080060e6T.LJ(model.getSocialData().getSchoolId(), new ALambdaS941S0100000_4(eventMapBuilder, 68));
        C0TRM.LJIILJJIL(model.getEditReportModel().getActivityMobJson(), eventMapBuilder);
        EditReportModel editReportModel = model.getEditReportModel();
        if (editReportModel == null || (creationModel = editReportModel.getCreationModel()) == null || (creationMode = creationModel.getCreationMode()) == null) {
            creationMode = "0";
        }
        eventMapBuilder.appendParam("creation_mode", creationMode);
        eventMapBuilder.appendParam("is_direct_shoot", 1);
        Creation creation = model.getCreation();
        if (creation != null && (bizData = creation.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null && (setEntrySet = coreTrackParams.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
        Map<String, Map<String, String>> presetTrackParamsForEvents = model.getEditReportModel().getPresetTrackParamsForEvents();
        if (presetTrackParamsForEvents != null && (map = presetTrackParamsForEvents.get("download")) != null) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                eventMapBuilder.appendParam(entry2.getKey(), entry2.getValue());
            }
        }
        CreativeMonitorExperiment.LJFF("download", C0T61.LIZJ(model), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.mob.NewMomentMob$mobDownload$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder2) {
                EventMapBuilder creativeMobEvent = eventMapBuilder2;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilder.builder());
                return Unit.INSTANCE;
            }
        });
    }
}
