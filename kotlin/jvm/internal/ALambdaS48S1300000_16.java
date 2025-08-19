package kotlin.jvm.internal;

import X.C0RGI;
import X.C0RGM;
import X.C0RK6;
import X.C1098190eZi;
import X.C1877020ypt;
import X.C1DWT;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2382801I9j;
import X.C688270QsQ;
import X.C690180QvV;
import X.C693730R2y;
import X.C733480Sj9;
import X.InterfaceC688580Qsv;
import X.InterfaceC688630Qt0;
import X.InterfaceC699710RPy;
import X.InterfaceC730710Seg;
import X.InterfaceC734140SkD;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.MainRecordActivityDelegateComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.bottombar.InfiniCustomBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.mob.InfiniEditPageMobKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.recorder.choosemusic.StoryBaseRecordChooseMusicComponent;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusic;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.SimpleMusic;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class ALambdaS48S1300000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1300000_16(Bitmap bitmap, VisualSearchParams visualSearchParams, String str, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l2 = bitmap;
        this.l3 = visualSearchParams;
        this.s0 = str;
        this.l1 = activity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS48S1300000_16 aLambdaS48S1300000_16, Object obj) {
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((Bitmap) aLambdaS48S1300000_16.l2).isRecycled()) {
            ((VisualSearchParams) aLambdaS48S1300000_16.l3).setScanData(new ScanHistory("", 0L, aLambdaS48S1300000_16.s0, CollectionsKt__CollectionsKt.emptyList(), null));
        }
        execute.LLLLLJLJLL((Activity) aLambdaS48S1300000_16.l1, (VisualSearchParams) aLambdaS48S1300000_16.l3, (Bitmap) aLambdaS48S1300000_16.l2);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS48S1300000_16 aLambdaS48S1300000_16, Object obj) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(ISearchService.class);
        boolean z = false;
        if (iSearchService != null && iSearchService.LLII()) {
            z = true;
        }
        if (!z) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(aLambdaS48S1300000_16.s0);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                Integer num = (Integer) aLambdaS48S1300000_16.l2;
                if (num != null && num.intValue() > 0) {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(((Integer) aLambdaS48S1300000_16.l2).intValue());
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight(), matrix, false);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
                    }
                }
            }
            execute.LLLLLJLJLL((Activity) aLambdaS48S1300000_16.l1, (VisualSearchParams) aLambdaS48S1300000_16.l3, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
            return null;
        }
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
        ((VisualSearchParams) aLambdaS48S1300000_16.l3).setScanData(new ScanHistory("", 0L, aLambdaS48S1300000_16.s0, CollectionsKt__CollectionsKt.emptyList(), (Integer) aLambdaS48S1300000_16.l2));
        execute.LLLLLJLJLL((Activity) aLambdaS48S1300000_16.l1, (VisualSearchParams) aLambdaS48S1300000_16.l3, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS48S1300000_16 aLambdaS48S1300000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS48S1300000_16.l3).LIZJ((Effect) aLambdaS48S1300000_16.l1, (C1877020ypt) aLambdaS48S1300000_16.l2).builder());
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS48S1300000_16.l3).LIZLLL((Effect) aLambdaS48S1300000_16.l1, (C1877020ypt) aLambdaS48S1300000_16.l2, null, null, aLambdaS48S1300000_16.s0).builder());
        ((EditEffectPanelPerfMonitor) aLambdaS48S1300000_16.l3).LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS48S1300000_16 aLambdaS48S1300000_16, Object obj) {
        String musicName;
        Music musicInfo;
        ArrayList<Music> musicList;
        Music music;
        C0RGI c0rgi = (C0RGI) obj;
        C1DWT c1dwt = C1DWT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload success: whole load use ");
        sb.append(System.currentTimeMillis() - ((C0RGM) aLambdaS48S1300000_16.l3).LJ);
        sb.append(", music name: ");
        RecommendMusic recommendMusic = c0rgi.LIZ;
        String musicName2 = null;
        if (recommendMusic != null && (musicList = recommendMusic.getMusicList()) != null && (music = (Music) CollectionsKt___CollectionsKt.firstOrNull((List) musicList)) != null) {
            musicName = music.getMusicName();
        } else {
            musicName = null;
        }
        sb.append(musicName);
        sb.append(", and ");
        SimpleMusic simpleMusic = c0rgi.LIZIZ;
        if (simpleMusic != null && (musicInfo = simpleMusic.getMusicInfo()) != null) {
            musicName2 = musicInfo.getMusicName();
        }
        sb.append(musicName2);
        C1G59.LIZLLL(c1dwt, "RecommendMusicPreloadHelper", StringBuilderCache.release(sb));
        RenamedLruCache<String, C0RGI> renamedLruCache = ((C0RGM) aLambdaS48S1300000_16.l3).LIZIZ;
        String str = aLambdaS48S1300000_16.s0;
        Intrinsics.checkNotNull(c0rgi);
        renamedLruCache.put(str, c0rgi);
        ((ReplaySubject) aLambdaS48S1300000_16.l2).onNext(c0rgi);
        MusicModel musicModelLIZIZ = c0rgi.LIZIZ();
        if (musicModelLIZIZ != null) {
            ((Function1) aLambdaS48S1300000_16.l1).invoke(musicModelLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S1300000_16 aLambdaS48S1300000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS48S1300000_16.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", VideoEditPageMobHelper.LJII((VideoPublishEditModel) aLambdaS48S1300000_16.l2));
        creativeMobEvent.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ((VideoPublishEditModel) aLambdaS48S1300000_16.l2));
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS48S1300000_16.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("music_id", ((VideoPublishEditModel) aLambdaS48S1300000_16.l2).musicId);
        creativeMobEvent.appendParam("enter_from", VideoEditPageMobHelper.LJIIJ((VideoPublishEditModel) aLambdaS48S1300000_16.l2));
        creativeMobEvent.appendParam("click_method", "edit_rec_panel");
        creativeMobEvent.appendParam("is_multi_content", ((VideoPublishEditModel) aLambdaS48S1300000_16.l2).isImageEditMode() ? 1 : 0);
        Integer num = (Integer) aLambdaS48S1300000_16.l3;
        if (num != null) {
            num.intValue();
            creativeMobEvent.appendParam("music_rec_type", num.intValue());
        }
        Integer num2 = (Integer) aLambdaS48S1300000_16.l1;
        if (num2 != null) {
            num2.intValue();
            creativeMobEvent.appendParam("can_music_loop", num2.intValue());
        }
        String str = aLambdaS48S1300000_16.s0;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("music_edited_from", str);
        creativeMobEvent.appendParam("is_merge", VideoPublishEditModelExtKt.LJJLIIIJILLIZJL((VideoPublishEditModel) aLambdaS48S1300000_16.l2) ? 1 : 0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS48S1300000_16 aLambdaS48S1300000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", ((MainRecordActivityDelegateComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("content_source", "upload");
        eventMapBuilderNewBuilder.appendParam("creation_id", ((MainRecordActivityDelegateComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().F);
        eventMapBuilderNewBuilder.appendParam("music_id", aLambdaS48S1300000_16.s0);
        eventMapBuilderNewBuilder.appendParam("prop_id", (String) ((Ref.ObjectRef) aLambdaS48S1300000_16.l2).element);
        eventMapBuilderNewBuilder.appendParam("enter_from", C688270QsQ.LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", C688270QsQ.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("mv_id", (String) ((Ref.ObjectRef) aLambdaS48S1300000_16.l1).element);
        eventMapBuilderNewBuilder.appendParam("publish_cnt", ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishService().getPublishTaskSize());
        InterfaceC699710RPy interfaceC699710RPyLJLIIIL = C2268221DjV.LIZ().LJLIIIL();
        FragmentActivity activity = ((MainRecordActivityDelegateComponent) aLambdaS48S1300000_16.l3).getActivity();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        interfaceC699710RPyLJLIIIL.LJIIZILJ(activity, eventMapBuilderNewBuilder, ((MainRecordActivityDelegateComponent) aLambdaS48S1300000_16.l3).getShortVideoContext());
        if (((MainRecordActivityDelegateComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().L1 != null && ((MainRecordActivityDelegateComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().L1.getEffectId() != null) {
            eventMapBuilderNewBuilder.appendParam("prop_id", ((MainRecordActivityDelegateComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().L1.getEffectId());
        }
        creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
        creativeMobEvent.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS48S1300000_16 aLambdaS48S1300000_16, Object obj) {
        Object objCreateFailure;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(((EditEffectPanelPerfMonitor) aLambdaS48S1300000_16.l3).LIZJ((Effect) aLambdaS48S1300000_16.l1, (C1877020ypt) aLambdaS48S1300000_16.l2).builder());
        String str = aLambdaS48S1300000_16.s0;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                creativeMobEvent.appendParam("frame_rate", Double.valueOf(jSONObject.optDouble("frame_rate", -1.0d)));
                creativeMobEvent.appendParam("slightly_carton_rate", Double.valueOf(jSONObject.optDouble("slightly_carton_rate", -1.0d)));
                creativeMobEvent.appendParam("carton_rate", Double.valueOf(jSONObject.optDouble("carton_rate", -1.0d)));
                creativeMobEvent.appendParam("sydney_carton_rate", Double.valueOf(jSONObject.optDouble("sydney_carton_rate", -1.0d)));
                objCreateFailure = creativeMobEvent;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.eff.mob.EditEffectPanelPerfMonitor$mobGenericTemplateApplyStart$2$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GenericTemplate, template apply start, previewRateStat error, previewRateStat: ");
                sb.append(thM1869exceptionOrNullimpl);
                sb.append(' ');
                ToolsLogUtil.e(c1098190eZi, StringBuilderCache.release(sb));
            }
            Result.m1865boximpl(objCreateFailure);
        }
        ((EditEffectPanelPerfMonitor) aLambdaS48S1300000_16.l3).LIZ(creativeMobEvent);
        C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("GenericTemplate, tools_perf_edit_generic_template_apply: ");
        sb2.append(creativeMobEvent.builder());
        ToolsLogUtil.d(c1098190eZi2, StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS48S1300000_16 aLambdaS48S1300000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long longExtra = ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).LLJJJIL().getLongExtra("extra_start_record_time", 0L);
        C690180QvV c690180QvV = (C690180QvV) aLambdaS48S1300000_16.l2;
        long j = c690180QvV.LIZJ;
        long j2 = c690180QvV.LIZ;
        long j3 = c690180QvV.LIZIZ;
        long j4 = j2 - longExtra;
        C0RK6 c0rk6 = C0RK6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launchRecordDuration = ");
        sb.append(j4);
        C1G59.LIZJ(c0rk6, StringBuilderCache.release(sb));
        int intExtra = ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).LLJJJIL().getIntExtra("sdk_load_ve_so_status", -1);
        long longExtra2 = ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).LLJJJIL().getLongExtra("preload_ve_so_cost_time", -1L);
        int intExtra2 = ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).LLJJJIL().getIntExtra("preload_ve_so_task_status", -1);
        long longExtra3 = ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).LLJJJIL().getLongExtra("extra_decompress_time", -10086L);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("So decompress: VideoRecordNewActivity, decompress time:");
        sb2.append(longExtra3);
        C1G59.LIZJ(c0rk6, StringBuilderCache.release(sb2));
        long longExtra4 = ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).LLJJJIL().getLongExtra("effect_download_duration", -1L);
        long longExtra5 = ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).LLJJJIL().getLongExtra("music_download_duration", -1L);
        long longExtra6 = ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).LLJJJIL().getLongExtra("video_download_duration", -1L);
        creativeMobEvent.appendParam("sdk_load_ve_so_status", intExtra);
        creativeMobEvent.appendParam("preload_ve_so_task_status", intExtra2);
        creativeMobEvent.appendParam("preload_ve_so_cost_time", longExtra2);
        creativeMobEvent.appendParam("extra_decompress_time", longExtra3);
        creativeMobEvent.appendParam("first_frame_duration", j4);
        creativeMobEvent.appendParam("first_ui_frame_duration", j - longExtra);
        creativeMobEvent.appendParam("effect_first_frame_duration", j3 - j2);
        creativeMobEvent.appendParam("total_first_frame_duration", j3 - longExtra);
        creativeMobEvent.appendParam("shoot_way", ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).getShortVideoContext().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("content_type", ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).getShortVideoContext().getEditReportModel().getContentType());
        creativeMobEvent.appendParam("enter_from", ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).getShortVideoContext().getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("creation_id", ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).getShortVideoContext().F);
        Boolean bool = Boolean.FALSE;
        creativeMobEvent.appendParam("is_sandbox", bool);
        creativeMobEvent.appendParam("effect_download_duration", longExtra4);
        creativeMobEvent.appendParam("music_download_duration", longExtra5);
        creativeMobEvent.appendParam("video_download_duration", longExtra6);
        creativeMobEvent.appendParam("camera_type", ((ScanRecordRootScene) aLambdaS48S1300000_16.l3).LLJJJ().l0().getCameraController().LLLII());
        creativeMobEvent.appendParam("enter_extra", aLambdaS48S1300000_16.s0);
        C2317371Fga.LJIILJJIL.LIZ();
        creativeMobEvent.appendParam("output_video_width", C2382801I9j.LIZ);
        C2317371Fga.LJIILJJIL.LIZ();
        creativeMobEvent.appendParam("output_video_height", C2382801I9j.LIZIZ);
        creativeMobEvent.appendParam("is_duet", bool);
        Long l = (Long) aLambdaS48S1300000_16.l1;
        if (l != null) {
            l.longValue();
            creativeMobEvent.appendParam("stage_activity_first_draw", l.longValue() - longExtra);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS48S1300000_16 aLambdaS48S1300000_16, Object obj) {
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        Map<String, String> map;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", InfiniEditPageMobKt.LIZ(((InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3).getCreationData()));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3).getCreationData()));
        String cameraIds = ((InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3).getCreationData().getShootModel().getDraftShootModel().getCameraIds();
        String str6 = ProfileManager.VERSION;
        if (Intrinsics.areEqual(cameraIds, ProfileManager.VERSION)) {
            str = "front";
        } else if (Intrinsics.areEqual(cameraIds, "0")) {
            str = "back";
        } else {
            str = "other";
        }
        creativeMobEvent.appendParam("camera_direction", str);
        BeautifySegmentInfo beautySegmentInfo = ((InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3).getCreationData().getRecordBeautyModel().getBeautySegmentInfo();
        if (beautySegmentInfo != null && beautySegmentInfo.isBeautify()) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_beautify", i);
        String str7 = (String) ((Pair) aLambdaS48S1300000_16.l1).getFirst();
        String str8 = "";
        if (str7 == null) {
            str7 = "";
        }
        creativeMobEvent.appendParam("filter_id_list", str7);
        String str9 = (String) ((Pair) aLambdaS48S1300000_16.l1).getSecond();
        if (str9 != null) {
            str8 = str9;
        }
        creativeMobEvent.appendParam("filter_list", str8);
        creativeMobEvent.appendParam("prop_id", CreationReviewerExtKt.LJJIJIIJI(((InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3).getCreationData()));
        creativeMobEvent.appendParam("sticker_cnt", ((List) aLambdaS48S1300000_16.l2).size());
        creativeMobEvent.appendParam("info_sticker_list", VideoPublishEditModelExtKt.LJJIJLIJ((List) aLambdaS48S1300000_16.l2));
        creativeMobEvent.appendParam("sticker_type", VideoPublishEditModelExtKt.LJJJLL((List) aLambdaS48S1300000_16.l2));
        if (!TextUtils.isEmpty(((InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3).getCreationData().getEditorData().getAutoEnhanceInfo().getLensModelPath())) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = null;
        }
        creativeMobEvent.appendParamIfNotNull("is_enhance", str2);
        InfiniCustomBottomBarComponent infiniCustomBottomBarComponent = (InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3;
        InterfaceC734140SkD textStickerApi = ((InterfaceC730710Seg) infiniCustomBottomBarComponent.c.getValue(infiniCustomBottomBarComponent, InfiniCustomBottomBarComponent.j[1])).hf0().getTextStickerApi();
        if (textStickerApi != null && textStickerApi.Ke()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = null;
        }
        creativeMobEvent.appendParamIfNotNull("is_text_sticker", str3);
        Boolean hasUsedQuickSave = ((InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3).getCreationData().getEditReportModel().getHasUsedQuickSave();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(hasUsedQuickSave, bool)) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = null;
        }
        creativeMobEvent.appendParamIfNotNull("is_save", str4);
        if (Intrinsics.areEqual(((InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3).getCreationData().getEditReportModel().getHasUsedFlash(), bool)) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = null;
        }
        creativeMobEvent.appendParamIfNotNull("is_light", str5);
        if (!Intrinsics.areEqual(((InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3).getCreationData().getEditReportModel().getHasUsedCameraSwitch(), bool)) {
            str6 = null;
        }
        creativeMobEvent.appendParamIfNotNull("is_flip", str6);
        Map<String, Map<String, String>> composerMob = ((InfiniCustomBottomBarComponent) aLambdaS48S1300000_16.l3).getCreationData().getPassThroughData().getComposerMob();
        if (composerMob != null && (map = composerMob.get(aLambdaS48S1300000_16.s0)) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS48S1300000_16 aLambdaS48S1300000_16, Object obj) {
        InterfaceC688630Qt0 stickerRootApi = (InterfaceC688630Qt0) obj;
        Intrinsics.checkNotNullParameter(stickerRootApi, "stickerRootApi");
        if (((AVMusic) aLambdaS48S1300000_16.l2) != null) {
            ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().LJJJ();
            ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().b.j.xm(aLambdaS48S1300000_16.s0);
            ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().LJLLI(aLambdaS48S1300000_16.s0);
            ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().v1 = false;
            IMediaController mediaController = ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).l0().getMediaController();
            String str = aLambdaS48S1300000_16.s0;
            AVChooseMusicResult aVChooseMusicResult = (AVChooseMusicResult) aLambdaS48S1300000_16.l1;
            IMediaController.DefaultImpls.stopPrePlay$default(mediaController, null, 1, null);
            mediaController.LJJLIIIJLJLI(aVChooseMusicResult.getMusicStart(), 0L, str, aVChooseMusicResult.isLoopSwitchOn());
            if (str != null && str.length() != 0) {
                mediaController.LJJJJI(true);
            } else {
                mediaController.LJJJJI(false);
            }
            stickerRootApi.Q9(true);
            int i = ((AVMusic) aLambdaS48S1300000_16.l2).duration;
            if (i > 0) {
                ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().e = i;
                ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().f = ((AVMusic) aLambdaS48S1300000_16.l2).shootDuration;
            }
            UrlModel urlModel = ((AVMusic) aLambdaS48S1300000_16.l2).audioTrack;
            if (urlModel != null) {
                ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().c = urlModel;
            }
            ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().b.f12347t = ((AVChooseMusicResult) aLambdaS48S1300000_16.l1).getMusicStart();
            ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().s5 = ((AVChooseMusicResult) aLambdaS48S1300000_16.l1).isRecommendClip();
            ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().z5 = ((AVChooseMusicResult) aLambdaS48S1300000_16.l1).getMusicEditedFrom();
            ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().LJJLIL(((AVChooseMusicResult) aLambdaS48S1300000_16.l1).isLoopSwitchOn());
            ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().d = ((AVMusic) aLambdaS48S1300000_16.l2).getMid();
            ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).getShortVideoContext().n = ((AVMusic) aLambdaS48S1300000_16.l2).strongBeatUrl;
            stickerRootApi.Cv(C693730R2y.LIZ);
            InterfaceC688580Qsv interfaceC688580QsvDu0 = stickerRootApi.du0();
            if (interfaceC688580QsvDu0 != null) {
                interfaceC688580QsvDu0.LIZ((AVMusic) aLambdaS48S1300000_16.l2);
            }
            ((StoryBaseRecordChooseMusicComponent) aLambdaS48S1300000_16.l3).f13978J.LJFF(Boolean.valueOf(((AVChooseMusicResult) aLambdaS48S1300000_16.l1).isLoopSwitchOn()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1300000_16(EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, Effect effect, C1877020ypt c1877020ypt, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = editEffectPanelPerfMonitor;
        this.l1 = effect;
        this.l2 = c1877020ypt;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S1300000_16(InfiniCustomBottomBarComponent infiniCustomBottomBarComponent, InfiniCustomBottomBarComponent infiniCustomBottomBarComponent2, Pair<String, String> pair, List<? extends C733480Sj9> list, String str) {
        super(1);
        this.$t = str;
        this.l3 = infiniCustomBottomBarComponent;
        this.l1 = infiniCustomBottomBarComponent2;
        this.l2 = pair;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1300000_16(VideoPublishEditModel videoPublishEditModel, Integer num, Integer num2, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoPublishEditModel;
        this.l3 = num;
        this.l1 = num2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1300000_16(ScanRecordRootScene scanRecordRootScene, C690180QvV c690180QvV, String str, Long l, int i) {
        super(1);
        this.$t = i;
        this.l3 = scanRecordRootScene;
        this.l2 = c690180QvV;
        this.s0 = str;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S1300000_16(C0RGM c0rgm, C0RGM c0rgm2, String str, ReplaySubject<C0RGI> replaySubject, Function1<? super MusicModel, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = c0rgm;
        this.s0 = c0rgm2;
        this.l2 = str;
        this.l1 = replaySubject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS48S1300000_16(MainRecordActivityDelegateComponent mainRecordActivityDelegateComponent, MainRecordActivityDelegateComponent mainRecordActivityDelegateComponent2, String str, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l3 = mainRecordActivityDelegateComponent;
        this.s0 = mainRecordActivityDelegateComponent2;
        this.l2 = str;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1300000_16(AVMusic aVMusic, StoryBaseRecordChooseMusicComponent storyBaseRecordChooseMusicComponent, String str, AVChooseMusicResult aVChooseMusicResult, int i) {
        super(1);
        this.$t = i;
        this.l2 = aVMusic;
        this.l3 = storyBaseRecordChooseMusicComponent;
        this.s0 = str;
        this.l1 = aVChooseMusicResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S1300000_16(String str, Integer num, VisualSearchParams visualSearchParams, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = num;
        this.l3 = visualSearchParams;
        this.l1 = activity;
    }
}
