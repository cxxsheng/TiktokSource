package com.ss.android.ugc.aweme.story.shootvideo.edit;

import X.InterfaceC679930Qey;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.ImVideoPublishExperimentWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.camera.InputMediaInfo;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.ComponentLoadMode;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorFeatureDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowEditorDSL;
import com.ss.android.ugc.aweme.services.composer.flow.result.ImEditFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS0S2111000_12;
import kotlin.jvm.internal.ALambdaS0S3110000_12;
import kotlin.jvm.internal.ALambdaS17S0000100_12;
import kotlin.jvm.internal.ALambdaS1S1410000_12;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS2S1310000_12;
import kotlin.jvm.internal.ALambdaS2S2001000_12;
import kotlin.jvm.internal.ALambdaS41S0210000_12;
import kotlin.jvm.internal.ALambdaS42S1300000_9;
import kotlin.jvm.internal.ALambdaS45S0010000_38;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS6S1010000_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class IMEditUtils {
    public static final IMEditUtils LIZ = new IMEditUtils();

    public final void LIZIZ(FlowEditorDSL flowEditorDSL) {
        Intrinsics.checkNotNullParameter(flowEditorDSL, "<this>");
        flowEditorDSL.init(AFLambdaS365S0000000_12.get$arr$(831));
        flowEditorDSL.back(new ALambdaS63S1000000_12("EditorBackWithNoDialogFlowControl", 152));
        flowEditorDSL.next(new ALambdaS22S2000000_12("ImShootFlowControlUIEditor", "IMShootEditFlowControl", 27));
    }

    public static boolean LIZLLL(String str, boolean z) {
        if (Intrinsics.areEqual(str, "upload") && z) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ(Activity activity, IMStartEditPageParam startEditPageParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(startEditPageParam, "startEditPageParam");
        LJ(activity, CreationDslKt.creation(new ALambdaS41S0210000_12(startEditPageParam, (IMStartEditPageParam) false, (boolean) AFLambdaS365S0000000_12.get$arr$(843), (Function1<? super FlowEditorDSL, Unit>) 16)), "ImMessageEditFlowControl.CallbackTAG", LIZLLL("upload", false), AFLambdaS365S0000000_12.get$arr$(842));
    }

    @Deprecated(message = "use startImEditFromImMessageForSolid")
    public static void LJIIIIZZ(Activity activity, InfiniIMShareModel infiniIMShareModel) {
        List<InputMediaInfo> editMediaList;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniIMShareModel, "infiniIMShareModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startImEditFromImMessage start imageList ");
        IMStartEditPageParam startEditPageParam = infiniIMShareModel.getStartEditPageParam();
        if (startEditPageParam != null) {
            editMediaList = startEditPageParam.getEditMediaList();
        } else {
            editMediaList = null;
        }
        sb.append(editMediaList);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        LJ(activity, CreationDslKt.creation(new ALambdaS896S0100000_12(infiniIMShareModel, 949)), "ImMessageEditFlowControl.CallbackTAG", LIZLLL("upload", false), AFLambdaS365S0000000_12.get$arr$(838));
    }

    public static void LIZJ(ImEditOutData imEditOutData, long j) {
        String str;
        Intrinsics.checkNotNullParameter(imEditOutData, "imEditOutData");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("edit_page_stay_time", String.valueOf(System.currentTimeMillis() - j));
        pairArr[1] = TuplesKt.to("compile_cost", String.valueOf(imEditOutData.getCompileCost()));
        if (imEditOutData.isEdit()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("is_edit", str);
        String contentSource = imEditOutData.getContentSource();
        String str2 = "";
        if (contentSource == null) {
            contentSource = "";
        }
        pairArr[3] = TuplesKt.to("content_source", contentSource);
        String mediaType = imEditOutData.getMediaType();
        if (mediaType != null) {
            str2 = mediaType;
        }
        pairArr[4] = TuplesKt.to("media_type", str2);
        pairArr[5] = TuplesKt.to("is_media_from_gallery", String.valueOf(imEditOutData.isMediaFromGallery()));
        final Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        CreativeMonitorExperiment.LJII("im_infini_edit", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils$logImEdit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(mapMapOf);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(PageEditorDSL pageEditorDSL, final boolean z, final InfiniIMShareModel infiniIMShareModel) {
        final boolean forceUseIncreaseMode;
        IMStartEditPageParam startEditPageParam;
        Intrinsics.checkNotNullParameter(pageEditorDSL, "<this>");
        pageEditorDSL.setComponentLoadMode(ComponentLoadMode.INCREASE);
        if (infiniIMShareModel != null && (startEditPageParam = infiniIMShareModel.getStartEditPageParam()) != null) {
            forceUseIncreaseMode = startEditPageParam.getForceUseIncreaseMode();
        } else {
            forceUseIncreaseMode = false;
        }
        pageEditorDSL.setForceUseIncreaseMode(Boolean.valueOf(forceUseIncreaseMode));
        pageEditorDSL.feature(new Function1<PageEditorFeatureDSL, Unit>() { // from class: com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils$getEditFeatureConfig$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PageEditorFeatureDSL pageEditorFeatureDSL) {
                PageEditorFeatureDSL feature = pageEditorFeatureDSL;
                Intrinsics.checkNotNullParameter(feature, "$this$feature");
                feature.quickSave(AFLambdaS396S0000000_38.get$arr$(741));
                feature.music(new ALambdaS45S0010000_38(z, 9));
                feature.sticker(AFLambdaS396S0000000_38.get$arr$(751));
                feature.hdr(AFLambdaS396S0000000_38.get$arr$(752));
                feature.filter(AFLambdaS396S0000000_38.get$arr$(753));
                feature.effect(AFLambdaS396S0000000_38.get$arr$(754));
                feature.videoClip(new ALambdaS922S0100000_38(infiniIMShareModel, 929));
                if (((Boolean) ImVideoPublishExperimentWrapper.LIZJ.getValue()).booleanValue()) {
                    feature.playControl(AFLambdaS396S0000000_38.get$arr$(755));
                }
                feature.unifyTrimCrop(new ALambdaS922S0100000_38(infiniIMShareModel, 930));
                feature.brush(AFLambdaS396S0000000_38.get$arr$(735));
                feature.toolbar(AFLambdaS396S0000000_38.get$arr$(736));
                if (forceUseIncreaseMode) {
                    feature.titleBar(AFLambdaS396S0000000_38.get$arr$(737));
                    feature.advanceEditor(AFLambdaS396S0000000_38.get$arr$(738));
                    feature.aiCreation(AFLambdaS396S0000000_38.get$arr$(739));
                }
                if (((Boolean) IMEraseExp.LIZ.getValue()).booleanValue()) {
                    feature.eraseSourceInfo(AFLambdaS396S0000000_38.get$arr$(740));
                }
                feature.setLivePhotoInitVolume(Float.valueOf(1.0f));
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJII(Activity activity, IMStartEditPageParam startEditPageParam, String str) {
        InputMediaInfo inputMediaInfo;
        String mediaType;
        String mediaPath;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(startEditPageParam, "startEditPageParam");
        List<InputMediaInfo> editMediaList = startEditPageParam.getEditMediaList();
        String string = null;
        if (editMediaList != null) {
            inputMediaInfo = (InputMediaInfo) CollectionsKt___CollectionsKt.firstOrNull((List) editMediaList);
        } else {
            inputMediaInfo = null;
        }
        int enterMode = startEditPageParam.getEnterMode();
        String conversationId = startEditPageParam.getBaseData().getConversationId();
        if (inputMediaInfo != null) {
            mediaType = inputMediaInfo.getMediaType();
        } else {
            mediaType = null;
        }
        String str2 = UGCMonitor.TYPE_VIDEO;
        boolean zAreEqual = Intrinsics.areEqual(mediaType, UGCMonitor.TYPE_VIDEO);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startImEditFromImAlbum start localPath ");
        if (inputMediaInfo != null) {
            mediaPath = inputMediaInfo.getMediaPath();
        } else {
            mediaPath = null;
        }
        sb.append(mediaPath);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        startEditPageParam.setContentSource("upload");
        if (!zAreEqual) {
            str2 = UGCMonitor.TYPE_PHOTO;
        }
        startEditPageParam.setContentType(str2);
        startEditPageParam.setRequestCode(12346);
        if (enterMode == 1) {
            string = activity.getString(R.string.__res_0x7f1129d0);
        }
        startEditPageParam.setCustomBtnText(string);
        startEditPageParam.getBaseData().setShootWay("im_album");
        LJ(activity, CreationDslKt.creation(new ALambdaS41S0210000_12(startEditPageParam, (IMStartEditPageParam) false, (boolean) AFLambdaS365S0000000_12.get$arr$(837), (Function1<? super FlowEditorDSL, Unit>) 16)), "ImAlbumEditFlowControl.CallbackTAG", LIZLLL("upload", zAreEqual), new ALambdaS2S2001000_12(enterMode, conversationId, str, 4));
    }

    public static void LJFF(Activity activity, boolean z, List imageList, Map map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        Creation creation = CreationDslKt.creation(new ALambdaS2S1310000_12(imageList, (List<MediaModel>) activity, (Activity) map, (Map<String, String>) z, (boolean) "IMEmojiEditFlowControl", (String) 2));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS42S1300000_9(activity, (Activity) creation, (Creation) "IMEmojiEditFlowControl", (String) map, (Map<String, String>) 6));
    }

    public static void LJIIJ(Activity activity, String str, ShortVideoContext shortVideoContext, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startImShootEdit start localPath ");
        sb.append(str);
        CreativeMonitorExperiment.LIZLLL(null, 1, StringBuilderCache.release(sb));
        LJ(activity, CreationDslKt.creation(new ALambdaS0S3110000_12(z, shortVideoContext, "upload", str, (String) null, 4)), "ImShootFlowControlUIEditor.CallbackTAG", LIZLLL("upload", z), new ALambdaS17S0000100_12(System.currentTimeMillis(), 4));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, X.0Qey] */
    public static void LJ(Activity activity, Creation creation, String str, boolean z, Function1 function1) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (z) {
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = activity.getResources().getString(R.string.__res_0x7f116cb7);
            ?? LIZ2 = CreativeStyleProgressFactory.LIZ(activity, 1304, creativeStyleProgressBuilder);
            LIZ2.show();
            objectRef.element = LIZ2;
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS1S1410000_12(activity, (Activity) str, (String) creation, (Creation) z, (boolean) function1, (Function1<? super ImEditFlowResult, ? extends Object>) objectRef, (Ref.ObjectRef<InterfaceC679930Qey>) 3));
    }

    @Deprecated(message = "废弃，使用startImEditFromImAlbumForSolid")
    public static void LJI(final Activity activity, final String str, final ShortVideoContext shortVideoContext, final boolean z, final int i, String str2, String str3) {
        final String str4 = "upload";
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startImEditFromImAlbum start localPath ");
        sb.append(str);
        CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
        LJ(activity, CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils$startImEditFromImAlbum$creation$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Creation creation) {
                String string;
                Creation creation2 = creation;
                Intrinsics.checkNotNullParameter(creation2, "$this$creation");
                creation2.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS6S1010000_12(z, str, 9)));
                boolean z2 = z;
                ShortVideoContext shortVideoContext2 = shortVideoContext;
                String str5 = str4;
                if (i == 1) {
                    string = activity.getString(R.string.__res_0x7f1129d0);
                } else {
                    string = null;
                }
                creation2.setBizData(CreationDslKt.bizData(new ALambdaS0S2111000_12(12346, shortVideoContext2, str5, z2, string, 1)));
                creation2.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS82S0110000_12((InfiniIMShareModel) null, true, 27)));
                creation2.setFlowConfig(CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(836)));
                return Unit.INSTANCE;
            }
        }), "ImAlbumEditFlowControl.CallbackTAG", LIZLLL("upload", z), new ALambdaS2S2001000_12(i, str2, str3, 3));
    }
}
