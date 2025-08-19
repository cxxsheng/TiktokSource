package com.ss.android.ugc.aweme.album.utils;

import X.C099G;
import X.C0K3V;
import X.C0QO7;
import X.C0QQO;
import X.C0T61;
import X.C0TRM;
import X.C0U81;
import X.C1108450eqG;
import X.C1289670jYY;
import X.C1339690krE;
import X.C20844016ah;
import X.C2268221DjV;
import X.C2318591FiY;
import X.C418110GKw;
import X.C432840GrP;
import X.C528980Ki5;
import X.C677990Qbq;
import X.C701330RWe;
import X.C701690RXo;
import X.C720260S6z;
import Y.ACallableS399S0100000_12;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.AvAlbumTab;
import com.ss.android.ugc.aweme.album.model.MediaSelectPage;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.note.NoteStage;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ScanParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$1;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModelKt;
import com.ss.android.ugc.aweme.shortvideo.model.CommentUtils;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.utils.MobMvTypeUnifiedSwitch;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.flashmob.FlashMobStickerUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.effect.EditorEffect;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0510000_16;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS15S1100100_16;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.ALambdaS28S0500000_16;
import kotlin.jvm.internal.ALambdaS3S0002000_13;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS75S0010000_16;
import kotlin.jvm.internal.ALambdaS7S0100200_16;
import kotlin.jvm.internal.ALambdaS7S0120000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class AvAlbumMobUtilsKt {
    public static final String[] LIZ = {"recommend_related_picture_album", "recommend_related_picture_sub_tag", "recommend_related_picture_middle_page"};

    public static final void LJIL(AvAlbumModel avAlbumModel) {
        if (avAlbumModel == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("click_hint_album_setting", new ALambdaS900S0100000_16(avAlbumModel, 187));
    }

    public static final void LJJIIJ(AvAlbumModel avAlbumModel) {
        if (avAlbumModel == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("show_hint_album_setting", new ALambdaS900S0100000_16(avAlbumModel, 188));
    }

    public static final void LJIIIIZZ(AvAlbumModel albumModel) {
        Intrinsics.checkNotNullParameter(albumModel, "albumModel");
        CreativeMonitorExperiment.LJII("album_page_camera_show", new ALambdaS900S0100000_16(albumModel, 180));
    }

    public static final void LJJIJIIJI(int i) {
        if (i != -6) {
            if (i != -5) {
                if (i != -2) {
                    if (i == -1) {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 0;
            }
        } else {
            i = 2;
        }
        CreativeMonitorExperiment.LJII("tool_performance_asset_unavailable", new ALambdaS3S0002000_13(0, i, 1));
    }

    public static final void LJJIJIL(AvAlbumModel avAlbumModel) {
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        if (avAlbumModel == null) {
            return;
        }
        ShortVideoContext shortVideoContext = avAlbumModel.b;
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("enter_album_page_finish", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS900S0100000_16(avAlbumModel, 215));
    }

    public static final String LJJIZ(AvAlbumModel avAlbumModel) {
        String template_id;
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        CKGenericTemplateModel cKGenericTemplateModel = avAlbumModel.a5;
        if (cKGenericTemplateModel == null || (template_id = cKGenericTemplateModel.getTemplate_id()) == null) {
            String str = avAlbumModel.z;
            if (str == null) {
                return "";
            }
            return str;
        }
        return template_id;
    }

    public static final String LJJJ(AvAlbumModel avAlbumModel) {
        PixelPlasticContextModel contextModel;
        PixelPlasticEnterFrom mvSource;
        String name;
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        PixelPlasticModel pixelPlasticModel = avAlbumModel.Z4;
        if (pixelPlasticModel == null || (contextModel = pixelPlasticModel.getContextModel()) == null || (mvSource = contextModel.getMvSource()) == null || (name = mvSource.getName()) == null) {
            return avAlbumModel.m4;
        }
        return name;
    }

    public static final void LJJIIZ(Bundle bundle) {
        Integer numValueOf;
        if (bundle != null && (numValueOf = Integer.valueOf(bundle.getInt("key_choose_scene", -1))) != null) {
            if (numValueOf.intValue() != 2 && numValueOf.intValue() != 5) {
                return;
            }
            final long j = bundle.getLong("mv_click_start_time");
            if (j <= 0) {
                return;
            }
            final String string = bundle.getString("mv_enter_method");
            CreativeMonitorExperiment.LJII("mv_enter_album_time", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobTemplateEnterAlbumData$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("duration", System.currentTimeMillis() - j);
                    creativeMobEvent.appendParam("enter_method", string);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final Pair<String, String> LJFF(AvAlbumModel avAlbumModel) {
        boolean z;
        String strJoinToString$default;
        Creation creation;
        BizData bizData;
        Map<String, String> coreTrackParams;
        String str;
        Creation creation2;
        EditorComposer infiniEditor;
        EditorEffect effect;
        List<String> templateIds;
        Creation creation3;
        EditorComposer infiniEditor2;
        EditorEffect effect2;
        List<String> templateIds2;
        ShortVideoContext shortVideoContext = avAlbumModel.b;
        if (shortVideoContext != null && (creation3 = shortVideoContext.U6) != null && (infiniEditor2 = creation3.getInfiniEditor()) != null && (effect2 = infiniEditor2.getEffect()) != null && (templateIds2 = effect2.getTemplateIds()) != null && !templateIds2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (!z) {
            ShortVideoContext shortVideoContext2 = avAlbumModel.b;
            if (shortVideoContext2 == null || (creation2 = shortVideoContext2.U6) == null || (infiniEditor = creation2.getInfiniEditor()) == null || (effect = infiniEditor.getEffect()) == null || (templateIds = effect.getTemplateIds()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(templateIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
                strJoinToString$default = "";
            }
            ShortVideoContext shortVideoContext3 = avAlbumModel.b;
            if (shortVideoContext3 != null && (creation = shortVideoContext3.U6) != null && (bizData = creation.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null && (str = coreTrackParams.get("from_soft_mv_source")) != null) {
                str2 = str;
            }
            return new Pair<>(strJoinToString$default, str2);
        }
        return new Pair<>("", "");
    }

    public static final String LJJJI(AvAlbumModel avAlbumModel) {
        long sub_type;
        Intrinsics.checkNotNullParameter(avAlbumModel, "<this>");
        CKGenericTemplateModel cKGenericTemplateModel = avAlbumModel.a5;
        if (cKGenericTemplateModel != null) {
            int type = (int) cKGenericTemplateModel.getType();
            boolean zLIZ = MobMvTypeUnifiedSwitch.LIZ();
            CKGenericTemplateModel cKGenericTemplateModel2 = avAlbumModel.a5;
            if (cKGenericTemplateModel2 != null) {
                sub_type = cKGenericTemplateModel2.getSub_type();
            } else {
                sub_type = 0;
            }
            return GenericTemplateExtKt.LJ(zLIZ, type, Long.valueOf(sub_type));
        }
        if (MobMvTypeUnifiedSwitch.LIZ()) {
            String strLJJIZ = LJJIZ(avAlbumModel);
            Integer numValueOf = null;
            if (StringExtKt.isNotNullOrEmpty(strLJJIZ) && strLJJIZ != null) {
                C1339690krE c1339690krE = C1339690krE.LIZ;
                int i = avAlbumModel.D;
                CKGenericTemplateModel cKGenericTemplateModel3 = avAlbumModel.a5;
                if (cKGenericTemplateModel3 != null) {
                    numValueOf = Integer.valueOf((int) cKGenericTemplateModel3.getSub_type());
                }
                c1339690krE.getClass();
                return C1339690krE.LIZLLL(i, false, numValueOf);
            }
            return "";
        }
        int i2 = avAlbumModel.D;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("other_");
                        sb.append(avAlbumModel.D);
                        return StringBuilderCache.release(sb);
                    }
                    return "smart_mv";
                }
                return "ai_upload";
            }
            return "jianying_mv";
        }
        return "mv";
    }

    public static final void LJII(AvAlbumModel avAlbumModel, boolean z) {
        if (avAlbumModel == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("note_entrance_show", new ALambdaS86S0110000_16(avAlbumModel, z, 3));
    }

    public static final void LJIIIZ(AvAlbumModel albumModel, boolean z) {
        Intrinsics.checkNotNullParameter(albumModel, "albumModel");
        CreativeMonitorExperiment.LJII("album_scroll", new ALambdaS86S0110000_16(albumModel, z, 4));
    }

    public static final void LJIIJJI(AvAlbumModel avAlbumModel, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (avAlbumModel == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$mobAlbumSearchBarShow$$inlined$runOnIOThread$1(null, avAlbumModel, scene), 2, null);
    }

    public static final void LJIJJLI(AvAlbumModel albumModel, MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(albumModel, "albumModel");
        CreativeMonitorExperiment.LJII("click_content_detail", new ALambdaS489S0200000_16(albumModel, media, 44));
    }

    public static final void LJJI(C528980Ki5 info, String str) {
        Intrinsics.checkNotNullParameter(info, "info");
        CreativeMonitorExperiment.LJII("tool_performance_import_select_image", new ALambdaS137S1100000_12(info, str, 4));
    }

    public static final void LJJII(AvAlbumModel avAlbumModel, MediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        CreativeMonitorExperiment.LJII("prop_customized_click", new ALambdaS482S0200000_9(avAlbumModel, mediaModel, 11));
    }

    public static final void LJJIII(String str, String albumLocation) {
        Intrinsics.checkNotNullParameter(albumLocation, "albumLocation");
        CreativeMonitorExperiment.LJII("select_photo_album", new ALambdaS23S2000000_16(str, albumLocation, 0));
    }

    public static final void LJJIIJZLJL(AvAlbumModel avAlbumModel, MyMediaModel media) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        CreativeMonitorExperiment.LJII("slide_content_detail", new ALambdaS489S0200000_16(avAlbumModel, media, 45));
    }

    public static final void LJJIJ(C0K3V info, String str) {
        Intrinsics.checkNotNullParameter(info, "info");
        CreativeMonitorExperiment.LJII("tool_performance_import_select_media", new ALambdaS137S1100000_12(info, str, 5));
    }

    public static final void LIZJ(EventMapBuilder builder, AvAlbumModel avAlbumModel) {
        String str;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        ShortVideoContext shortVideoContext = avAlbumModel.b;
        if (shortVideoContext == null) {
            return;
        }
        Intrinsics.checkNotNull(shortVideoContext);
        if (shortVideoContext.t6) {
            str = "multi_photo_tab";
        } else {
            str = avAlbumModel.o;
        }
        builder.appendParam("photo_source", str);
    }

    public static final void LJJIIZI(AvAlbumModel albumModel, String tabName) {
        Intrinsics.checkNotNullParameter(albumModel, "albumModel");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("click_upload_tab", new ALambdaS141S1100000_16(albumModel, tabName, 6));
        IPM ipm = IPM.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("change_tab_to_");
        sb.append(tabName);
        String strRelease = StringBuilderCache.release(sb);
        ipm.getClass();
        IPM.LIZIZ("tool_perf_record_open_album", strRelease);
    }

    public static final void LJJIJL(MediaModel mediaModel, boolean z) {
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        ArrayList arrayList = new ArrayList();
        arrayList.add(mediaModel);
        final ALambdaS75S0010000_16 aLambdaS75S0010000_16 = new ALambdaS75S0010000_16(z, 1);
        Task.call(new ACallableS399S0100000_12(arrayList, (List<? extends MediaModel>) 7), AlbumExecutors.LIZ()).continueWith(new Continuation() { // from class: X.02dx
            @Override // bolts.Continuation
            public final Object then(Task<String> task) {
                if (task != null && task.getResult() != null) {
                    aLambdaS75S0010000_16.invoke(task.getResult(), Boolean.TRUE);
                    return null;
                }
                aLambdaS75S0010000_16.invoke(null, Boolean.FALSE);
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, AvAlbumModel avAlbumModel) {
        Object obj;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (avAlbumModel == null) {
            return;
        }
        String str = avAlbumModel.T4;
        if (str != null && str.length() > 0) {
            eventMapBuilder.appendParam("prop_id", str);
        }
        String str2 = avAlbumModel.S4;
        if (str2 != null && str2.length() > 0) {
            eventMapBuilder.appendParam("aigc_type", str2);
        }
        CKGenericTemplateModel cKGenericTemplateModel = avAlbumModel.a5;
        if (cKGenericTemplateModel != null) {
            eventMapBuilder.appendParamIfNotEmpty("mv_id", LJJIZ(avAlbumModel));
            eventMapBuilder.appendParamIfNotEmpty("mv_type", LJJJI(avAlbumModel));
            eventMapBuilder.appendParamIfNotEmpty("mv_ability", ExtensionKt.LJIIIZ(cKGenericTemplateModel));
            Map<String, Object> business_data = cKGenericTemplateModel.getBusiness_data();
            if (business_data != null && (obj = business_data.get("provider")) != null) {
                eventMapBuilder.appendParam("mv_provider", NumberOperationKt.toInt(obj));
            }
        }
    }

    public static final EventMapBuilder LIZLLL(EventMapBuilder eventMapBuilder, List<MyMediaModel> list) {
        int i;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (list == null || list.isEmpty()) {
            return eventMapBuilder;
        }
        boolean z = list instanceof Collection;
        int i2 = 0;
        if (z && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((MyMediaModel) it.next()).p == MediaSelectPage.ALBUM_SEARCH_PAGE && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        eventMapBuilder.appendParam("search_cnt", i);
        eventMapBuilder.appendParam("none_search_cnt", list.size() - i);
        if (!z || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (((MediaModel) it2.next()).isLivePhotoType() && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        eventMapBuilder.appendParam("selected_live_num", i2);
        eventMapBuilder.appendParam("album_tab_name", C0QQO.LIZJ);
        return eventMapBuilder;
    }

    public static final void LJ(EventMapBuilder eventMapBuilder, AvAlbumModel avAlbumModel) {
        String mvDetailType;
        EditReportModel editReportModel;
        Integer numValueOf;
        PixelPlasticContextModel contextModel;
        PixelPlasticEnterFrom fromMvScene;
        String name;
        String name2;
        Object obj;
        PixelPlasticContextModel contextModel2;
        PixelPlasticEnterFrom fromMvSource;
        PixelPlasticContextModel contextModel3;
        eventMapBuilder.appendParam("mv_id", LJJIZ(avAlbumModel));
        eventMapBuilder.appendParam("mv_source", LJJJ(avAlbumModel));
        eventMapBuilder.appendParam("mv_type", LJJJI(avAlbumModel));
        PixelPlasticModel pixelPlasticModel = avAlbumModel.Z4;
        String str = "";
        if (pixelPlasticModel == null || (contextModel3 = pixelPlasticModel.getContextModel()) == null || (mvDetailType = contextModel3.getMvDetailType()) == null) {
            ShortVideoContext shortVideoContext = avAlbumModel.b;
            if (shortVideoContext == null || (editReportModel = shortVideoContext.getEditReportModel()) == null) {
                mvDetailType = "";
            } else {
                mvDetailType = editReportModel.getMvDetailType();
            }
        }
        eventMapBuilder.appendParam("mv_detail_type", mvDetailType);
        CKGenericTemplateModel cKGenericTemplateModel = avAlbumModel.a5;
        if (cKGenericTemplateModel != null) {
            String template_id = cKGenericTemplateModel.getTemplate_id();
            if (template_id == null) {
                template_id = "";
            }
            eventMapBuilder.appendParam("from_mv_id", template_id);
            eventMapBuilder.appendParam("is_default_mv", ProfileManager.VERSION);
            PixelPlasticModel pixelPlasticModel2 = avAlbumModel.Z4;
            if (pixelPlasticModel2 == null || (contextModel2 = pixelPlasticModel2.getContextModel()) == null || (fromMvSource = contextModel2.getFromMvSource()) == null || (name2 = fromMvSource.getName()) == null) {
                name2 = "";
            }
            eventMapBuilder.appendParam("from_mv_source", name2);
            Map<String, Object> business_data = cKGenericTemplateModel.getBusiness_data();
            if (business_data != null && (obj = business_data.get("provider")) != null) {
                eventMapBuilder.appendParam("mv_provider", NumberOperationKt.toInt(obj));
            }
            eventMapBuilder.appendParamIfNotEmpty("mv_ability", ExtensionKt.LJIIIZ(cKGenericTemplateModel));
        }
        eventMapBuilder.appendParam("is_soft_default_mv", "0");
        eventMapBuilder.appendParam("from_soft_mv_source", LJFF(avAlbumModel).getSecond());
        eventMapBuilder.appendParam("from_soft_mv_id", LJFF(avAlbumModel).getFirst());
        PixelPlasticModel pixelPlasticModel3 = avAlbumModel.Z4;
        if (pixelPlasticModel3 != null && (contextModel = pixelPlasticModel3.getContextModel()) != null && (fromMvScene = contextModel.getFromMvScene()) != null && (name = fromMvScene.getName()) != null) {
            str = name;
        }
        eventMapBuilder.appendParam("from_mv_scene", str);
        List<PixelRequireMaterial> list = avAlbumModel.b5;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        eventMapBuilder.appendParam("slot_size", numValueOf);
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, AvAlbumModel avAlbumModel) {
        String shootEnterFrom;
        String str;
        String str2;
        Creation creation;
        BizData bizData;
        Map<String, String> coreTrackParams;
        String str3;
        EditReportModel editReportModel;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (avAlbumModel == null) {
            return;
        }
        String str4 = avAlbumModel.i;
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        eventMapBuilder.appendParam("creation_id", str4);
        String str6 = avAlbumModel.c;
        if (str6 == null) {
            str6 = "";
        }
        eventMapBuilder.appendParam("shoot_way", str6);
        eventMapBuilder.appendParam("enter_method", avAlbumModel.j);
        eventMapBuilder.appendParam("enter_from", avAlbumModel.d);
        ShortVideoContext shortVideoContext = avAlbumModel.b;
        String str7 = null;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        eventMapBuilder.appendParam("shoot_enter_from", shootEnterFrom);
        eventMapBuilder.appendParam("from_group_id", avAlbumModel.f);
        ShortVideoContext shortVideoContext2 = avAlbumModel.b;
        if (shortVideoContext2 != null) {
            str7 = shortVideoContext2.m6;
        }
        MobUtilsKt.LJIIJJI(str7, eventMapBuilder);
        if (!avAlbumModel.v && !avAlbumModel.u && !avAlbumModel.r && !AlbumExtensionKt.LIZIZ(avAlbumModel)) {
            str = "single";
        } else {
            str = "multiple";
        }
        eventMapBuilder.appendParam("default_status", str);
        String str8 = avAlbumModel.b4;
        if (str8 != null) {
            str5 = str8;
        }
        eventMapBuilder.appendParam("material_source", str5);
        eventMapBuilder.appendParam("last_group_id", ((C20844016ah) C2268221DjV.LIZ().LJJJJIZL()).LIZIZ());
        ShortVideoContext shortVideoContext3 = avAlbumModel.b;
        if (shortVideoContext3 != null && shortVideoContext3.t6) {
            str2 = "multi_photo_tab";
        } else {
            str2 = avAlbumModel.o;
        }
        eventMapBuilder.appendParam("photo_source", str2);
        C432840GrP.LIZIZ(avAlbumModel.h, new ALambdaS888S0100000_4(eventMapBuilder, 134));
        ShortVideoContext shortVideoContext4 = avAlbumModel.b;
        if (shortVideoContext4 != null && (str3 = shortVideoContext4.b4) != null) {
            C432840GrP.LIZIZ(str3, new ALambdaS900S0100000_16(eventMapBuilder, 179));
        }
        if (Intrinsics.areEqual(avAlbumModel.c, "mv_card")) {
            eventMapBuilder.appendParam("mv_source", "feed_card");
            eventMapBuilder.appendParam("mv_entrance", "feed_card");
        } else if (Intrinsics.areEqual(avAlbumModel.c, "homepage_publish_guide")) {
            eventMapBuilder.appendParam("mv_source", "personal_banner");
            eventMapBuilder.appendParam("mv_entrance", "personal_banner");
        }
        if (avAlbumModel.a == 39) {
            eventMapBuilder.appendParam("is_from_edit_page", 1);
        }
        ShortVideoContext shortVideoContext5 = avAlbumModel.b;
        if (shortVideoContext5 != null && (creation = shortVideoContext5.U6) != null && (bizData = creation.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null) {
            String str9 = coreTrackParams.get("recommend_sucai_type");
            if (str9 != null) {
                eventMapBuilder.appendParam("recommend_sucai_type", str9);
            }
            String str10 = coreTrackParams.get("recommend_sucai_id");
            if (str10 != null) {
                eventMapBuilder.appendParam("recommend_sucai_id", str10);
            }
            String str11 = coreTrackParams.get("recommend_sucai_name");
            if (str11 != null) {
                eventMapBuilder.appendParam("recommend_sucai_name", str11);
            }
        }
    }

    public static final void LJJIJIIJIL(AvAlbumModel avAlbumModel, Map<String, String> extra) {
        String str;
        String shootEnterFrom;
        String str2;
        String commentEnterFrom;
        String commentEnterMethod;
        String enterDetailMethod;
        String str3;
        String str4;
        String effectId;
        String str5;
        InteractStickerStruct interactStickerStructLJIIIZ;
        InteractStickerStruct interactStickerStructCreateFlashMobStructByQuickConfig;
        String flashMobId;
        EditReportModel editReportModel;
        FlashMobExtraData flashMobExtraData;
        FlashMobInfoStruct flashMobInfoStruct;
        String flashMobTitle;
        EditReportModel editReportModel2;
        FlashMobExtraData flashMobExtraData2;
        FlashMobInfoStruct flashMobInfoStruct2;
        String str6;
        HashMap<String, String> params;
        String activityMobJson;
        CommentVideoModel commentVideoModel;
        boolean z;
        EditReportModel editReportModel3;
        CreativeRecommendMobModel creativeRecommendmobModel;
        EditReportModel editReportModel4;
        Map<String, Map<String, String>> presetTrackParamsForEvents;
        Map<String, String> map;
        DuetContext duetContext;
        Integer num;
        InteractStickerStruct interactStickerStructLJIIIZ2;
        FlashMobInfoStruct flashMobInfoStruct3;
        Creation creation;
        BizData bizData;
        Map<String, String> coreTrackParams;
        EditReportModel editReportModel5;
        HashMap<String, String> params2;
        FlashMobInfoStruct flashMobInfoStruct4;
        FlashMobInfoStruct flashMobInfoStruct5;
        Creation creation2;
        EditorComposer infiniEditor;
        GlobalStickersConfig globalStickers;
        List<QuickFlashStickerConfig> quickFlashSticker;
        QuickFlashStickerConfig quickFlashStickerConfig;
        ScanParam scanParamLJJ;
        Creation creation3;
        EditorComposer infiniEditor2;
        EditorEffect effect;
        EditReportModel editReportModel6;
        String shootEnterMethod;
        String str7;
        Creation creation4;
        BizData bizData2;
        Map<String, String> coreTrackParams2;
        Set<Map.Entry<String, String>> setEntrySet;
        EditReportModel editReportModel7;
        String originalPropId;
        String str8;
        String aigcSyncPropId;
        EditReportModel editReportModel8;
        String aigcType;
        EditReportModel editReportModel9;
        Map<String, String> passthoughMobParams;
        EditReportModel editReportModel10;
        EditReportModel editReportModel11;
        EditReportModel editReportModel12;
        EditReportModel editReportModel13;
        AVChallenge aVChallengeLJIJ;
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        Intrinsics.checkNotNullParameter(extra, "extra");
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(extra);
        String str9 = avAlbumModel.i;
        Object objValueOf = "";
        if (str9 == null) {
            str9 = "";
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", str9);
        String str10 = avAlbumModel.A;
        if (str10 == null) {
            str10 = "";
        }
        eventMapBuilderNewBuilder.appendParam("mv_loki_id", str10);
        String str11 = avAlbumModel.c;
        if (str11 == null) {
            str11 = "";
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", str11);
        ShortVideoContext shortVideoContext = avAlbumModel.b;
        if (shortVideoContext == null || (aVChallengeLJIJ = shortVideoContext.LJIJ()) == null || (str = aVChallengeLJIJ.cid) == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("tag_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", avAlbumModel.j);
        eventMapBuilderNewBuilder.appendParam("enter_from", avAlbumModel.d);
        ShortVideoContext shortVideoContext2 = avAlbumModel.b;
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ = null;
        if (shortVideoContext2 != null && (editReportModel13 = shortVideoContext2.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel13.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_enter_from", shootEnterFrom);
        eventMapBuilderNewBuilder.appendParam("from_group_id", avAlbumModel.f);
        ShortVideoContext shortVideoContext3 = avAlbumModel.b;
        if (shortVideoContext3 != null) {
            str2 = shortVideoContext3.m6;
        } else {
            str2 = null;
        }
        MobUtilsKt.LJIIJJI(str2, eventMapBuilderNewBuilder);
        ShortVideoContext shortVideoContext4 = avAlbumModel.b;
        if (shortVideoContext4 == null || (editReportModel12 = shortVideoContext4.getEditReportModel()) == null || (commentEnterFrom = editReportModel12.getCommentEnterFrom()) == null) {
            commentEnterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("comment_enter_from", commentEnterFrom);
        ShortVideoContext shortVideoContext5 = avAlbumModel.b;
        if (shortVideoContext5 == null || (editReportModel11 = shortVideoContext5.getEditReportModel()) == null || (commentEnterMethod = editReportModel11.getCommentEnterMethod()) == null) {
            commentEnterMethod = "";
        }
        eventMapBuilderNewBuilder.appendParam("comment_enter_method", commentEnterMethod);
        ShortVideoContext shortVideoContext6 = avAlbumModel.b;
        if (shortVideoContext6 != null && (editReportModel10 = shortVideoContext6.getEditReportModel()) != null) {
            enterDetailMethod = editReportModel10.getEnterDetailMethod();
        } else {
            enterDetailMethod = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_enter_detail_method", enterDetailMethod);
        ShortVideoContext shortVideoContext7 = avAlbumModel.b;
        if (shortVideoContext7 != null && (editReportModel9 = shortVideoContext7.getEditReportModel()) != null && (passthoughMobParams = editReportModel9.getPassthoughMobParams()) != null) {
            for (Map.Entry<String, String> entry : passthoughMobParams.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        if (!avAlbumModel.v && !avAlbumModel.u && !avAlbumModel.r && !AlbumExtensionKt.LIZIZ(avAlbumModel)) {
            str3 = "single";
        } else {
            str3 = "multiple";
        }
        eventMapBuilderNewBuilder.appendParam("default_status", str3);
        String str12 = avAlbumModel.b4;
        if (str12 == null) {
            str12 = "";
        }
        eventMapBuilderNewBuilder.appendParam("material_source", str12);
        eventMapBuilderNewBuilder.appendParam("poi_id", avAlbumModel.f8565J);
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", avAlbumModel.K);
        if (Intrinsics.areEqual(avAlbumModel.m4, "music_detail")) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_music_template", str4);
        ShortVideoContext shortVideoContext8 = avAlbumModel.b;
        if (shortVideoContext8 != null && (editReportModel8 = shortVideoContext8.getEditReportModel()) != null && (aigcType = editReportModel8.getAigcType()) != null) {
            C432840GrP.LIZIZ(aigcType, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 206));
        }
        ShortVideoContext shortVideoContext9 = avAlbumModel.b;
        if (shortVideoContext9 != null && shortVideoContext9.R4) {
            EditReportModel editReportModel14 = shortVideoContext9.getEditReportModel();
            if (editReportModel14 != null && (aigcSyncPropId = editReportModel14.getAigcSyncPropId()) != null) {
                C432840GrP.LIZIZ(aigcSyncPropId, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 207));
            }
            ShortVideoContext shortVideoContext10 = avAlbumModel.b;
            if (shortVideoContext10 != null && (str8 = shortVideoContext10.m5) != null) {
                C432840GrP.LIZIZ(str8, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 208));
            }
            ShortVideoContext shortVideoContext11 = avAlbumModel.b;
            if (shortVideoContext11 != null && (editReportModel7 = shortVideoContext11.getEditReportModel()) != null && (originalPropId = editReportModel7.getOriginalPropId()) != null) {
                C432840GrP.LIZIZ(originalPropId, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 209));
            }
        }
        ShortVideoContext shortVideoContext12 = avAlbumModel.b;
        if (shortVideoContext12 != null) {
            String str13 = shortVideoContext12.d5;
            if (str13 != null && str13.length() != 0) {
                eventMapBuilderNewBuilder.appendParam("plus_icon_type", shortVideoContext12.d5);
            }
            String str14 = shortVideoContext12.m5;
            if (str14 != null && str14.length() != 0) {
                eventMapBuilderNewBuilder.appendParam("from_prop_id", shortVideoContext12.m5);
            }
            eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
            EditReportModel editReportModel15 = shortVideoContext12.getEditReportModel();
            C432840GrP.LIZIZ(editReportModel15.getPropSelectedFrom(), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 210));
            C432840GrP.LIZIZ(editReportModel15.getPropReqId(), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 211));
            C432840GrP.LIZIZ(editReportModel15.getPropImprPosition(), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 212));
            C432840GrP.LIZIZ(editReportModel15.getPropId(), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 213));
            C432840GrP.LIZIZ(editReportModel15.getPropTabType(), new ALambdaS888S0100000_4(eventMapBuilderNewBuilder, 136));
            C432840GrP.LIZIZ(editReportModel15.getProvider(), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 214));
            eventMapBuilderNewBuilder.appendParam("is_default_prop", editReportModel15.isDefaultProp());
        }
        eventMapBuilderNewBuilder.appendParam("last_group_id", ((C20844016ah) C2268221DjV.LIZ().LJJJJIZL()).LIZIZ());
        ShortVideoContext shortVideoContext13 = avAlbumModel.b;
        if (shortVideoContext13 != null && (creation4 = shortVideoContext13.U6) != null && (bizData2 = creation4.getBizData()) != null && (coreTrackParams2 = bizData2.getCoreTrackParams()) != null && (setEntrySet = coreTrackParams2.entrySet()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setEntrySet) {
                if (!Intrinsics.areEqual(((Map.Entry) obj).getKey(), "enter_detail_method")) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                eventMapBuilderNewBuilder.appendParam((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LJ(eventMapBuilderNewBuilder, avAlbumModel);
        C432840GrP.LIZ(0, Integer.valueOf(avAlbumModel.n4), new ALambdaS888S0100000_4(eventMapBuilderNewBuilder, 137));
        C432840GrP.LIZIZ(avAlbumModel.o4, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 189));
        C432840GrP.LIZIZ(avAlbumModel.p4, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, BuildConfig.VERSION_CODE));
        Long lValueOf = Long.valueOf(avAlbumModel.q4);
        ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 191);
        if (lValueOf != null && lValueOf.longValue() > 0) {
            lValueOf.longValue();
            aLambdaS900S0100000_16.invoke(lValueOf);
        }
        C432840GrP.LIZ(0, Integer.valueOf(avAlbumModel.r4), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 192));
        C432840GrP.LIZIZ(avAlbumModel.s4, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 193));
        LIZJ(eventMapBuilderNewBuilder, avAlbumModel);
        C432840GrP.LIZIZ(avAlbumModel.I, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 194));
        MobUtilsKt.LJJJ(eventMapBuilderNewBuilder, avAlbumModel.b);
        C432840GrP.LIZIZ(avAlbumModel.C4, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 195));
        C432840GrP.LIZIZ(avAlbumModel.D4, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 196));
        C432840GrP.LIZIZ(avAlbumModel.E4, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 197));
        C432840GrP.LIZIZ(avAlbumModel.h, new ALambdaS888S0100000_4(eventMapBuilderNewBuilder, 135));
        ShortVideoContext shortVideoContext14 = avAlbumModel.b;
        if (shortVideoContext14 != null && (str7 = shortVideoContext14.b4) != null) {
            C432840GrP.LIZIZ(str7, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 198));
        }
        ShortVideoContext shortVideoContext15 = avAlbumModel.b;
        if (shortVideoContext15 != null && (editReportModel6 = shortVideoContext15.getEditReportModel()) != null && (shootEnterMethod = editReportModel6.getShootEnterMethod()) != null) {
            C432840GrP.LIZIZ(shootEnterMethod, new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 199));
        }
        AICreationModel aICreationModelLJI = avAlbumModel.R4;
        if (aICreationModelLJI == null) {
            ShortVideoContext shortVideoContext16 = avAlbumModel.b;
            if (shortVideoContext16 != null) {
                aICreationModelLJI = C701330RWe.LJI(shortVideoContext16);
            } else {
                aICreationModelLJI = null;
            }
        }
        if (aICreationModelLJI != null) {
            Effect effect2 = aICreationModelLJI.getEffect();
            if (effect2 != null) {
                C432840GrP.LIZIZ(effect2.getEffectId(), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, CameraPositionSearchWaitTime.DEFAULT));
                String effect_source_id = effect2.getEffect_source_id();
                if (effect_source_id != null && effect_source_id.length() != 0) {
                    eventMapBuilderNewBuilder.appendParam("original_prop_id", effect2.getEffect_source_id());
                } else {
                    eventMapBuilderNewBuilder.appendParam("original_prop_id", effect2.getEffectId());
                }
            }
            C432840GrP.LIZIZ(aICreationModelLJI.getFromPropId(), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 201));
            C432840GrP.LIZIZ(aICreationModelLJI.getAigcCreateWay(), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 202));
            eventMapBuilderNewBuilder.appendParam("is_aigc_album", 1);
            AIGCMobData aigcMobData = aICreationModelLJI.getAigcMobData();
            if (aigcMobData != null) {
                C432840GrP.LIZIZ(aigcMobData.getPlusIconType(), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 203));
                C432840GrP.LIZIZ(aigcMobData.getAigcPropFrom(), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 204));
            }
            C432840GrP.LIZIZ(aICreationModelLJI.getAiEntrance(), new ALambdaS900S0100000_16(eventMapBuilderNewBuilder, 205));
        } else {
            eventMapBuilderNewBuilder.appendParam("is_aigc_album", 0);
        }
        String str15 = avAlbumModel.S4;
        if (str15 != null && str15.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("aigc_type", str15);
        }
        String str16 = avAlbumModel.T4;
        if (str16 == null || str16.length() == 0) {
            str16 = null;
        }
        if (str16 != null) {
            eventMapBuilderNewBuilder.appendParam("prop_id", str16);
        }
        String str17 = avAlbumModel.U4;
        if (str17 != null && str17.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("agic_prop_from", str17);
        }
        ShortVideoContext shortVideoContext17 = avAlbumModel.b;
        if (shortVideoContext17 != null && (creation3 = shortVideoContext17.U6) != null && (infiniEditor2 = creation3.getInfiniEditor()) != null && (effect = infiniEditor2.getEffect()) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        if (!TextUtils.isEmpty(effectId)) {
            eventMapBuilderNewBuilder.appendParam("prop_id", effectId);
            eventMapBuilderNewBuilder.appendParam("from_prop_id", effectId);
        }
        if (Intrinsics.areEqual(avAlbumModel.c, "mv_card")) {
            eventMapBuilderNewBuilder.appendParam("mv_source", "feed_card");
            eventMapBuilderNewBuilder.appendParam("mv_entrance", "feed_card");
        } else if (Intrinsics.areEqual(avAlbumModel.c, "homepage_publish_guide")) {
            eventMapBuilderNewBuilder.appendParam("mv_source", "personal_banner");
            eventMapBuilderNewBuilder.appendParam("mv_entrance", "personal_banner");
        }
        if (avAlbumModel.a == 39) {
            eventMapBuilderNewBuilder.appendParam("is_from_edit_page", 1);
        }
        ShortVideoContext shortVideoContext18 = avAlbumModel.b;
        if (shortVideoContext18 == null || (scanParamLJJ = shortVideoContext18.LJJ()) == null || (str5 = scanParamLJJ.k) == null) {
            str5 = "";
        }
        eventMapBuilderNewBuilder.appendParam("tab_name", str5);
        ShortVideoContext shortVideoContext19 = avAlbumModel.b;
        if (shortVideoContext19 != null) {
            interactStickerStructLJIIIZ = shortVideoContext19.LJIIIZ();
        } else {
            interactStickerStructLJIIIZ = null;
        }
        ShortVideoContext shortVideoContext20 = avAlbumModel.b;
        if (shortVideoContext20 != null && (creation2 = shortVideoContext20.U6) != null && (infiniEditor = creation2.getInfiniEditor()) != null && (globalStickers = infiniEditor.getGlobalStickers()) != null && (quickFlashSticker = globalStickers.getQuickFlashSticker()) != null && (quickFlashStickerConfig = (QuickFlashStickerConfig) CollectionsKt___CollectionsKt.getOrNull(quickFlashSticker, 0)) != null) {
            interactStickerStructCreateFlashMobStructByQuickConfig = FlashMobStickerUtils.INSTANCE.createFlashMobStructByQuickConfig(quickFlashStickerConfig);
        } else {
            interactStickerStructCreateFlashMobStructByQuickConfig = null;
        }
        if ((interactStickerStructLJIIIZ == null || (flashMobInfoStruct5 = interactStickerStructLJIIIZ.flashMobInfo) == null || (flashMobId = flashMobInfoStruct5.id) == null) && (interactStickerStructCreateFlashMobStructByQuickConfig == null || (flashMobInfoStruct = interactStickerStructCreateFlashMobStructByQuickConfig.flashMobInfo) == null || (flashMobId = flashMobInfoStruct.id) == null)) {
            ShortVideoContext shortVideoContext21 = avAlbumModel.b;
            if (shortVideoContext21 != null && (editReportModel = shortVideoContext21.getEditReportModel()) != null && (flashMobExtraData = editReportModel.getFlashMobExtraData()) != null) {
                flashMobId = flashMobExtraData.getFlashMobId();
            } else {
                flashMobId = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_id", flashMobId);
        if ((interactStickerStructLJIIIZ == null || (flashMobInfoStruct4 = interactStickerStructLJIIIZ.flashMobInfo) == null || (flashMobTitle = flashMobInfoStruct4.text) == null) && (interactStickerStructCreateFlashMobStructByQuickConfig == null || (flashMobInfoStruct2 = interactStickerStructCreateFlashMobStructByQuickConfig.flashMobInfo) == null || (flashMobTitle = flashMobInfoStruct2.text) == null)) {
            ShortVideoContext shortVideoContext22 = avAlbumModel.b;
            if (shortVideoContext22 != null && (editReportModel2 = shortVideoContext22.getEditReportModel()) != null && (flashMobExtraData2 = editReportModel2.getFlashMobExtraData()) != null) {
                flashMobTitle = flashMobExtraData2.getFlashMobTitle();
            } else {
                flashMobTitle = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_title", flashMobTitle);
        if ((interactStickerStructLJIIIZ == null || (params2 = interactStickerStructLJIIIZ.getParams()) == null || (str6 = params2.get("flash_mob_title_from")) == null) && (interactStickerStructCreateFlashMobStructByQuickConfig == null || (params = interactStickerStructCreateFlashMobStructByQuickConfig.getParams()) == null || (str6 = params.get("flash_mob_title_from")) == null)) {
            str6 = "auto";
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_title_from", str6);
        ShortVideoContext shortVideoContext23 = avAlbumModel.b;
        if (shortVideoContext23 != null && (editReportModel5 = shortVideoContext23.getEditReportModel()) != null) {
            activityMobJson = editReportModel5.getActivityMobJson();
        } else {
            activityMobJson = null;
        }
        C0TRM.LJIILJJIL(activityMobJson, eventMapBuilderNewBuilder);
        ShortVideoContext shortVideoContext24 = avAlbumModel.b;
        if (shortVideoContext24 != null) {
            commentVideoModel = shortVideoContext24.s;
        } else {
            commentVideoModel = null;
        }
        CommentUtils.LIZ(commentVideoModel, eventMapBuilderNewBuilder);
        AICreationLoraMobParams aICreationLoraMobParams = avAlbumModel.V4;
        if (aICreationLoraMobParams != null) {
            eventMapBuilderNewBuilder.appendParam("original_prop_id", aICreationLoraMobParams.d);
            eventMapBuilderNewBuilder.appendParam("tab_name", aICreationLoraMobParams.a);
            eventMapBuilderNewBuilder.appendParam("ai_entrance", aICreationLoraMobParams.e);
            eventMapBuilderNewBuilder.appendParam("ai_role_enter_method", aICreationLoraMobParams.g);
            eventMapBuilderNewBuilder.appendParam("lora_ai_material_type", aICreationLoraMobParams.h);
        }
        ShortVideoContext shortVideoContext25 = avAlbumModel.b;
        if (shortVideoContext25 != null && (creation = shortVideoContext25.U6) != null && (bizData = creation.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null) {
            String str18 = coreTrackParams.get("inspire_id");
            if (str18 != null) {
                eventMapBuilderNewBuilder.appendParam("inspire_id", str18);
            }
            String str19 = coreTrackParams.get("inspire_channel");
            if (str19 != null) {
                eventMapBuilderNewBuilder.appendParam("inspire_channel", str19);
            }
            String str20 = coreTrackParams.get("inspire_type");
            if (str20 != null) {
                eventMapBuilderNewBuilder.appendParam("inspire_type", str20);
            }
            String str21 = coreTrackParams.get("recommend_sucai_type");
            if (str21 != null) {
                eventMapBuilderNewBuilder.appendParam("recommend_sucai_type", str21);
            }
            String str22 = coreTrackParams.get("recommend_sucai_id");
            if (str22 != null) {
                eventMapBuilderNewBuilder.appendParam("recommend_sucai_id", str22);
            }
            String str23 = coreTrackParams.get("recommend_sucai_name");
            if (str23 != null) {
                eventMapBuilderNewBuilder.appendParam("recommend_sucai_name", str23);
            }
            String str24 = coreTrackParams.get("shoot_enter_method");
            if (str24 != null) {
                eventMapBuilderNewBuilder.appendParam("shoot_enter_method", str24);
            }
            String str25 = coreTrackParams.get("mv_source");
            if (str25 != null) {
                eventMapBuilderNewBuilder.appendParam("mv_source", str25);
            }
            String str26 = coreTrackParams.get("lastpage_name");
            if (str26 != null) {
                eventMapBuilderNewBuilder.appendParam("lastpage_name", str26);
            }
            String str27 = coreTrackParams.get("mv_type");
            if (str27 != null) {
                eventMapBuilderNewBuilder.appendParam("mv_type", str27);
            }
            String str28 = coreTrackParams.get("mv_id");
            if (str28 != null) {
                eventMapBuilderNewBuilder.appendParam("mv_id", str28);
            }
            String str29 = coreTrackParams.get("shoot_enter_from");
            if (str29 != null) {
                eventMapBuilderNewBuilder.appendParam("shoot_enter_from", str29);
            }
        }
        if (SettingServiceImpl.LIZ().getAlbumScanPermissionEnable() && AlbumAuthorityDataCenter.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        eventMapBuilderNewBuilder.appendParam("authorize_status", Boolean.valueOf(z));
        ShortVideoContext shortVideoContext26 = avAlbumModel.b;
        if (shortVideoContext26 != null && (interactStickerStructLJIIIZ2 = shortVideoContext26.LJIIIZ()) != null && (flashMobInfoStruct3 = interactStickerStructLJIIIZ2.flashMobInfo) != null) {
            MobUtilsKt.LJIJJLI(eventMapBuilderNewBuilder, flashMobInfoStruct3);
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("plus_icon_type", avAlbumModel.K4);
        ShortVideoContext shortVideoContext27 = avAlbumModel.b;
        if (shortVideoContext27 != null && (duetContext = shortVideoContext27.b.s) != null && (num = duetContext.z) != null && num.intValue() != -1) {
            eventMapBuilderNewBuilder.appendParam("duet_from_type", num.intValue());
        }
        ShortVideoContext shortVideoContext28 = avAlbumModel.b;
        if (shortVideoContext28 != null && (editReportModel4 = shortVideoContext28.getEditReportModel()) != null && (presetTrackParamsForEvents = editReportModel4.getPresetTrackParamsForEvents()) != null && (map = presetTrackParamsForEvents.get("enter_album_page")) != null) {
            for (Map.Entry<String, String> entry3 : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry3.getKey(), entry3.getValue());
            }
        }
        ShortVideoContext shortVideoContext29 = avAlbumModel.b;
        if (shortVideoContext29 != null && (editReportModel3 = shortVideoContext29.getEditReportModel()) != null && (creativeRecommendmobModel = editReportModel3.getCreativeRecommendmobModel()) != null) {
            eventMapBuilderNewBuilder.appendParam(C2318591FiY.LIZLLL(creativeRecommendmobModel));
        }
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null) {
            objValueOf = Long.valueOf(aVMusic.id);
        }
        eventMapBuilderNewBuilder.appendParam("music_id", objValueOf);
        ShortVideoContext shortVideoContext30 = avAlbumModel.b;
        if (shortVideoContext30 != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext30);
        }
        CreativeMonitorExperiment.LJFF("enter_album_page", trackExtKt$asTrackingContext$1LIZIZ, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobWhenEnterAlbumPage$37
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
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C677990Qbq.LIZJ(mapBuilder);
    }

    public static final void LJI(AvAlbumModel avAlbumModel, boolean z, boolean z2) {
        if (avAlbumModel == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("click_note_entrance", new ALambdaS7S0120000_16(avAlbumModel, z, z2, 0));
        NoteMobUtils.LJJJJL(NoteStage.CLICK_NOTE, false, 0);
    }

    public static final void LJIIJ(AvAlbumModel avAlbumModel, String scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (avAlbumModel == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$mobAlbumSearchBarClick$$inlined$runOnIOThread$1(null, avAlbumModel, scene, z), 2, null);
    }

    public static final void LJIIL(AvAlbumModel avAlbumModel, String searchWord, String searchClickMethod) {
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        Intrinsics.checkNotNullParameter(searchClickMethod, "searchClickMethod");
        if (avAlbumModel == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$mobAlbumSearchBtnClick$$inlined$runOnIOThread$1(null, avAlbumModel, searchWord, searchClickMethod), 2, null);
    }

    public static final void LJIIZILJ(final AvAlbumModel avAlbumModel, final String tag, final int i) {
        AlbumSearchTagModel albumSearchTagModel;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (avAlbumModel != null) {
            albumSearchTagModel = avAlbumModel.g5;
        } else {
            albumSearchTagModel = null;
        }
        if (!AlbumSearchTagModelKt.LIZ(albumSearchTagModel)) {
            return;
        }
        CreativeMonitorExperiment.LJII("show_recommend_picture_search_tag", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobCategoryTagRecommendShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                AvAlbumMobUtilsKt.LIZ(creativeMobEvent, avAlbumModel);
                creativeMobEvent.appendParam("sub_tag_name", tag);
                creativeMobEvent.appendParam("rank", i + 1);
                AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, avAlbumModel);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJJIFFI(AvAlbumModel avAlbumModel, long j, long j2) {
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        CreativeMonitorExperiment.LJII("upload_page_duration", new ALambdaS7S0100200_16(avAlbumModel, j, j2, 0));
    }

    public static final void LJJIJLIJ(C099G c099g, long j, boolean z) {
        boolean z2;
        final long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (c099g == null) {
            CreativeMonitorExperiment.LJII("aweme_album_data_load_duration", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                    creativeMobEvent.appendParam("status", Boolean.FALSE);
                    return Unit.INSTANCE;
                }
            });
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$monitorLoadAlbumDataDuration$$inlined$runOnIOThread$1(null, jCurrentTimeMillis, c099g, true, z), 2, null);
        }
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load data duration = ");
        sb.append(jCurrentTimeMillis);
        sb.append(", isSuccess = ");
        if (c099g != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        ToolsLogUtil.d(c418110GKw, StringBuilderCache.release(sb));
    }

    public static final void LJIILIIL(AvAlbumModel avAlbumModel, String primaryCategoryName, String secondaryName, int i) {
        Intrinsics.checkNotNullParameter(primaryCategoryName, "primaryCategoryName");
        Intrinsics.checkNotNullParameter(secondaryName, "secondaryName");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$mobAlbumSearchRecItemClick$$inlined$runOnIOThread$1(null, avAlbumModel, primaryCategoryName, secondaryName, i), 2, null);
    }

    public static final void LJIILL(AvAlbumModel avAlbumModel, String primaryCategoryName, String secondaryName, int i) {
        Intrinsics.checkNotNullParameter(primaryCategoryName, "primaryCategoryName");
        Intrinsics.checkNotNullParameter(secondaryName, "secondaryName");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$mobAlbumSearchSecondaryCategoryShow$$inlined$runOnIOThread$1(null, avAlbumModel, primaryCategoryName, secondaryName, i), 2, null);
    }

    public static final void LJJ(boolean z, AvAlbumModel albumModel, long j, String exitMethod) {
        InteractStickerStruct interactStickerStructLJIIIZ;
        FlashMobInfoStruct flashMobInfoStruct;
        Intrinsics.checkNotNullParameter(albumModel, "albumModel");
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        if (z && !Intrinsics.areEqual(albumModel.c, "comment_page")) {
            return;
        }
        ShortVideoContext shortVideoContext = albumModel.b;
        if ((shortVideoContext != null && (interactStickerStructLJIIIZ = shortVideoContext.LJIIIZ()) != null && (flashMobInfoStruct = interactStickerStructLJIIIZ.flashMobInfo) != null && flashMobInfoStruct.isJoinMode) || Intrinsics.areEqual(albumModel.c, "single_song") || (CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.arrayListOf("direct_shoot_long_press", "direct_shoot", "comment_page"), albumModel.c) && CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.arrayListOf("long_press", "shoot_icon", "click_pic_add", "click_upload_entrance", "click_back"), albumModel.j))) {
            CreativeMonitorExperiment.LJII("close_album_page", new ALambdaS15S1100100_16(albumModel, exitMethod, j, 0));
        }
    }

    public static final void LJIILLIIL(final AvAlbumModel avAlbumModel, final String str, final int i, final String enterFrom, final String str2) {
        AlbumSearchTagModel albumSearchTagModel;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (avAlbumModel != null) {
            albumSearchTagModel = avAlbumModel.g5;
        } else {
            albumSearchTagModel = null;
        }
        if (!AlbumSearchTagModelKt.LIZ(albumSearchTagModel)) {
            return;
        }
        CreativeMonitorExperiment.LJII("click_recommend_picture_search_tag", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobCategoryTagRecommendClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                AvAlbumMobUtilsKt.LIZ(creativeMobEvent, avAlbumModel);
                String str3 = str;
                if (str3 == null) {
                    str3 = "";
                }
                creativeMobEvent.appendParam("sub_tag_name", str3);
                creativeMobEvent.appendParam("rank", i + 1);
                creativeMobEvent.appendParam("enter_from", enterFrom);
                creativeMobEvent.appendParamIfNotEmpty("tab_name", str2);
                AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, avAlbumModel);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJJIL(final int i, final String str, final int i2, final MyMediaModel mediaModel, final long j) {
        final String str2 = "select";
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        CreativeMonitorExperiment.LJII("aweme_video_import_duration", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$monitorVideoDuration$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", String.valueOf(i));
                creativeMobEvent.appendParam("scene_name", str2);
                creativeMobEvent.appendParam("errorCode", i2);
                creativeMobEvent.appendParam("type", str);
                creativeMobEvent.appendParam("width", mediaModel.getWidth());
                creativeMobEvent.appendParam("height", mediaModel.getHeight());
                creativeMobEvent.appendParam("duration", (int) j);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIILJJIL(AvAlbumModel avAlbumModel, int i, int i2, String str, String str2, C099G c099g) {
        if (avAlbumModel != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, AlbumExecutors.LIZIZ(), null, new AvAlbumMobUtilsKt$mobAlbumSearchResultShow$$inlined$runOnIOThread$1(null, avAlbumModel, i, i2, str, str2, c099g), 2, null);
        }
    }

    public static final void LJIJ(boolean z, LivePhotoMode fromStatus, LivePhotoMode toStatus, ShortVideoContext shortVideoContext, AvAlbumTab avAlbumTab, MyMediaModel myMediaModel) {
        Intrinsics.checkNotNullParameter(fromStatus, "fromStatus");
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        if (myMediaModel == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("change_live_type", new ALambdaS0S0510000_16(z, fromStatus, toStatus, shortVideoContext, avAlbumTab, myMediaModel, 2));
    }

    public static final void LJIJJ(AvAlbumModel avAlbumModel, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        if (avAlbumModel == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("click_album_page_add_more", new ALambdaS28S0500000_16(num, num2, num3, num4, num5, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    public static final void LJIJI(final ShortVideoContext shortVideoContext, final MyMediaModel myMediaModel, String contentType, final MvImageChooseAdapter.ClickFrom clickFrom, final boolean z, final Long l, final AvAlbumModel avAlbumModel, final int i, final AvAlbumTab avAlbumTab) {
        T tValueOf;
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        if (Intrinsics.areEqual(avAlbumModel.j, "reality")) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CKGenericTemplateModel cKGenericTemplateModel = avAlbumModel.a5;
        if (cKGenericTemplateModel != null) {
            tValueOf = Boolean.valueOf(C0U81.LIZLLL(new GenericTemplate(cKGenericTemplateModel)));
        } else {
            tValueOf = 0;
        }
        objectRef.element = tValueOf;
        if (Intrinsics.areEqual(avAlbumModel.j, "multi_photo_template")) {
            objectRef.element = Boolean.TRUE;
        }
        CreativeMonitorExperiment.LJII(MobUtilsKt.LJJJLL(shortVideoContext, "choose_upload_content"), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt$mobChoosePhotoUploadContentEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                String key;
                String str2;
                String shootWay;
                String str3;
                String activityMobJson;
                String effectId;
                String str4;
                String str5;
                String str6;
                String shootWay2;
                String shootWay3;
                CommentVideoModel commentVideoModel;
                BizDataSchemaCompat bizDataSchemaCompat;
                Map<String, Map<String, String>> composerMob;
                Map<String, String> map;
                Creation creation;
                EditReportModel editReportModel;
                String str7;
                AVChallenge aVChallengeLJIJ;
                EditReportModel editReportModel2;
                String str8;
                Object objCreateFailure;
                VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ;
                Creation creation2;
                EditorComposer infiniEditor;
                EditorEffect effect;
                EditReportModel editReportModel3;
                EditReportModel editReportModel4;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("content_source", "upload");
                boolean z2 = z;
                String str9 = UGCMonitor.TYPE_PHOTO;
                boolean z3 = false;
                if (z2) {
                    str = UGCMonitor.TYPE_VIDEO;
                } else {
                    MyMediaModel myMediaModel2 = myMediaModel;
                    if (myMediaModel2 != null && myMediaModel2.isLivePhotoType()) {
                        str = "live_photo";
                    } else {
                        str = UGCMonitor.TYPE_PHOTO;
                    }
                }
                creativeMobEvent.appendParam("content_type", str);
                AvAlbumTab avAlbumTab2 = avAlbumTab;
                BizData bizData = null;
                if (avAlbumTab2 != null) {
                    key = avAlbumTab2.getKey();
                } else {
                    key = null;
                }
                creativeMobEvent.appendParam("album_tab_name", key);
                MyMediaModel myMediaModel3 = myMediaModel;
                if (myMediaModel3 != null && myMediaModel3.isLivePhotoType()) {
                    creativeMobEvent.appendParam("live_content_type", "live");
                }
                creativeMobEvent.appendParam("upload_type", "multiple_content");
                ShortVideoContext shortVideoContext2 = shortVideoContext;
                String strLJJLIIIIJ = "";
                if (shortVideoContext2 == null || (str2 = shortVideoContext2.F) == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("creation_id", str2);
                creativeMobEvent.appendParam("has_multi_photo_template", Intrinsics.areEqual(objectRef.element, Boolean.TRUE) ? 1 : 0);
                ShortVideoContext shortVideoContext3 = shortVideoContext;
                if (shortVideoContext3 == null || (editReportModel4 = shortVideoContext3.getEditReportModel()) == null || (shootWay = editReportModel4.getShootWay()) == null) {
                    shootWay = "";
                }
                creativeMobEvent.appendParam("shoot_way", shootWay);
                ShortVideoContext shortVideoContext4 = shortVideoContext;
                if (shortVideoContext4 != null && shortVideoContext4.j == 1) {
                    z3 = true;
                }
                if (z3) {
                    creativeMobEvent.appendParam("enter_from", "video_post_page");
                } else {
                    if (clickFrom == MvImageChooseAdapter.ClickFrom.PREVIEW) {
                        str3 = "album_content_detail";
                    } else {
                        str3 = "album_panel";
                    }
                    creativeMobEvent.appendParam("enter_from", str3);
                }
                ShortVideoContext shortVideoContext5 = avAlbumModel.b;
                if (shortVideoContext5 != null && (editReportModel3 = shortVideoContext5.getEditReportModel()) != null) {
                    activityMobJson = editReportModel3.getActivityMobJson();
                } else {
                    activityMobJson = null;
                }
                C0TRM.LJIILJJIL(activityMobJson, creativeMobEvent);
                AvAlbumMobUtilsKt.LIZIZ(creativeMobEvent, avAlbumModel);
                ShortVideoContext shortVideoContext6 = avAlbumModel.b;
                if (shortVideoContext6 != null && (creation2 = shortVideoContext6.U6) != null && (infiniEditor = creation2.getInfiniEditor()) != null && (effect = infiniEditor.getEffect()) != null) {
                    effectId = effect.getEffectId();
                } else {
                    effectId = null;
                }
                if (!TextUtils.isEmpty(effectId)) {
                    creativeMobEvent.appendParam("prop_id", effectId);
                }
                if (C0QO7.LIZ()) {
                    str4 = "multiple";
                } else {
                    str4 = "single";
                }
                creativeMobEvent.appendParam("album_mode", str4);
                MyMediaModel myMediaModel4 = myMediaModel;
                if (myMediaModel4 != null && Long.valueOf(myMediaModel4.getDateToken()) != null && myMediaModel.getDateToken() != 0) {
                    creativeMobEvent.appendParam("time_from_now", TimeUnit.DAYS.convert(System.currentTimeMillis() - myMediaModel.getDateToken(), TimeUnit.MILLISECONDS));
                }
                MyMediaModel myMediaModel5 = myMediaModel;
                String str10 = ProfileManager.VERSION;
                if (myMediaModel5 != null) {
                    if (myMediaModel5.getWidth() > myMediaModel5.getHeight()) {
                        str8 = "horizontal";
                    } else if (myMediaModel5.getWidth() < myMediaModel5.getHeight()) {
                        str8 = "vertical";
                    } else {
                        str8 = "square";
                    }
                    creativeMobEvent.appendParam("material_ratio", str8);
                    creativeMobEvent.appendParam("material_width", myMediaModel5.getWidth());
                    creativeMobEvent.appendParam("material_height", myMediaModel5.getHeight());
                    try {
                        if (myMediaModel5.isVideoType()) {
                            if ((myMediaModel5.getCodec() == -1 || myMediaModel5.getFps() == -1) && (vEVideoFileInfoLIZIZ = C720260S6z.LIZIZ(myMediaModel5.getFileLocalUriPath())) != null) {
                                AlbumExtensionKt.LJJ(myMediaModel5, vEVideoFileInfoLIZIZ);
                            }
                            creativeMobEvent.appendParam("codec", myMediaModel5.getCodec());
                            creativeMobEvent.appendParam("fps", myMediaModel5.getFps());
                            System.currentTimeMillis();
                            int iIntValue = ((Number) C1108450eqG.LIZ(Math.min(myMediaModel5.getWidth(), myMediaModel5.getHeight()), Math.max(myMediaModel5.getWidth(), myMediaModel5.getHeight()), myMediaModel5.getFps(), myMediaModel5.getCodec()).getFirst()).intValue();
                            System.currentTimeMillis();
                            creativeMobEvent.appendParam("support_fast_import", iIntValue);
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ut.AvAlbumMobUtilsKt$mobChoosePhotoUploadContentEvent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                MvImageChooseAdapter.ClickFrom clickFrom2 = clickFrom;
                if (clickFrom2 != null) {
                    creativeMobEvent.appendParam("in_detail", clickFrom2.getValue());
                }
                Long l2 = l;
                if (l2 != null) {
                    creativeMobEvent.appendParam("duration_ms", l2.longValue());
                }
                if (!TextUtils.isEmpty(avAlbumModel.d)) {
                    creativeMobEvent.appendParam("source_from", avAlbumModel.d);
                }
                if (!avAlbumModel.k) {
                    str5 = "0";
                } else {
                    str5 = ProfileManager.VERSION;
                }
                creativeMobEvent.appendParam("is_sync_page", str5);
                if (!avAlbumModel.l) {
                    str6 = "0";
                } else {
                    str6 = ProfileManager.VERSION;
                }
                creativeMobEvent.appendParam("is_draft", str6);
                if (z) {
                    str9 = UGCMonitor.TYPE_VIDEO;
                }
                creativeMobEvent.appendParam("material_type", str9);
                ShortVideoContext shortVideoContext7 = shortVideoContext;
                if (shortVideoContext7 != null && (editReportModel2 = shortVideoContext7.getEditReportModel()) != null) {
                    shootWay2 = editReportModel2.getShootWay();
                } else {
                    shootWay2 = null;
                }
                if (TextUtils.equals(shootWay2, "mutli_photo_challenge")) {
                    ShortVideoContext shortVideoContext8 = shortVideoContext;
                    if (shortVideoContext8 == null || (aVChallengeLJIJ = shortVideoContext8.LJIJ()) == null || (str7 = aVChallengeLJIJ.cid) == null) {
                        str7 = "";
                    }
                    creativeMobEvent.appendParam("tag_id", str7);
                }
                MobUtilsKt.LJIILL(creativeMobEvent, shortVideoContext);
                if (avAlbumModel.a == 39) {
                    creativeMobEvent.appendParam("is_from_edit_page", 1);
                }
                String str11 = avAlbumModel.b4;
                if (str11 == null) {
                    str11 = "";
                }
                creativeMobEvent.appendParam("material_source", str11);
                String str12 = avAlbumModel.l4;
                if (str12 == null) {
                    str12 = "";
                }
                creativeMobEvent.appendParam("mv_entrance", str12);
                AvAlbumMobUtilsKt.LJ(creativeMobEvent, avAlbumModel);
                C432840GrP.LIZIZ(avAlbumModel.C4, new ALambdaS900S0100000_16(creativeMobEvent, 181));
                C432840GrP.LIZIZ(avAlbumModel.D4, new ALambdaS900S0100000_16(creativeMobEvent, 182));
                C432840GrP.LIZIZ(avAlbumModel.E4, new ALambdaS900S0100000_16(creativeMobEvent, 183));
                creativeMobEvent.appendParam("entrance_name", avAlbumModel.k4);
                AvAlbumMobUtilsKt.LIZJ(creativeMobEvent, avAlbumModel);
                if (!Intrinsics.areEqual(avAlbumModel.m4, "music_detail")) {
                    str10 = "0";
                }
                creativeMobEvent.appendParam("is_music_template", str10);
                ShortVideoContext shortVideoContext9 = shortVideoContext;
                if (shortVideoContext9 != null && (editReportModel = shortVideoContext9.getEditReportModel()) != null) {
                    shootWay3 = editReportModel.getShootWay();
                } else {
                    shootWay3 = null;
                }
                if (Intrinsics.areEqual(shootWay3, "mask_story")) {
                    creativeMobEvent.appendParam("shoot_enter_from", shortVideoContext.getEditReportModel().getShootEnterFrom());
                }
                ShortVideoContext shortVideoContext10 = shortVideoContext;
                if (shortVideoContext10 != null) {
                    strLJJLIIIIJ = MobUtilsKt.LJJLIIIIJ(shortVideoContext10);
                }
                creativeMobEvent.appendParam("tab_name", strLJJLIIIIJ);
                ShortVideoContext shortVideoContext11 = shortVideoContext;
                if (shortVideoContext11 != null) {
                    commentVideoModel = shortVideoContext11.s;
                } else {
                    commentVideoModel = null;
                }
                CommentUtils.LIZ(commentVideoModel, creativeMobEvent);
                creativeMobEvent.appendParam("is_note", i);
                MyMediaModel myMediaModel6 = myMediaModel;
                if (myMediaModel6 != null) {
                    creativeMobEvent.appendParam("content_show_way", myMediaModel6.r);
                    String str13 = myMediaModel6.s;
                    if (str13 != null) {
                        creativeMobEvent.appendParam("content_search_word", str13);
                    }
                    String str14 = myMediaModel6.u;
                    if (str14 != null) {
                        creativeMobEvent.appendParam("primary_category_name", str14);
                    }
                    String str15 = myMediaModel6.q;
                    if (str15 != null) {
                        creativeMobEvent.appendParam("c300_tag", str15);
                    }
                }
                creativeMobEvent.appendParam("album_current_tab", C0QQO.LIZJ);
                ShortVideoContext shortVideoContext12 = shortVideoContext;
                if (shortVideoContext12 != null && (creation = shortVideoContext12.U6) != null) {
                    bizData = creation.getBizData();
                }
                if ((bizData instanceof BizDataCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get("choose_upload_content")) != null) {
                    creativeMobEvent.appendParam(map);
                }
                MobUtilsKt.LJIL(creativeMobEvent, shortVideoContext);
                return Unit.INSTANCE;
            }
        });
    }
}
