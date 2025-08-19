package com.ss.android.ugc.aweme.music.v2.viewmodel;

import X.AbstractC1336680kmN;
import X.C1281390jLC;
import X.C1336690kmO;
import X.C1336710kmQ;
import X.C1336720kmR;
import X.C1336800kmZ;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.FixedFeedDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionHelper;
import com.ss.android.ugc.aweme.lego.business.execution.PageExecutionType;
import com.ss.android.ugc.aweme.music.api.MusicInterestRequestUtil;
import com.ss.android.ugc.aweme.music.model.InterestEffectResponse;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicInterestData;
import com.ss.android.ugc.aweme.music.model.template.InsertCommonEntranceResponse;
import com.ss.android.ugc.aweme.music.model.template.LvTemplateAweme;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.pagedata.TrackParams;
import com.ss.android.ugc.aweme.music.utils.MusicDetailShootUtils;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.IAVMonitorService;
import com.ss.android.ugc.aweme.services.performance.IAVPerformance;
import com.ss.android.ugc.aweme.services.recording.ILandingRecordService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.utils.flashmob.FlashMobViewKeva;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FollowShootClipInfo;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS0S3700000_9;
import kotlin.jvm.internal.ALambdaS18S1100100_23;
import kotlin.jvm.internal.ALambdaS1S1600000_28;
import kotlin.jvm.internal.ALambdaS36S0500000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MusicInterestViewModel extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public final MutableStateFlow<Boolean> a = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public final MutableLiveData<MusicInterestData> b = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1336680kmN> c;
    public MusicDetailFragmentData d;
    public final Lazy e;
    public final CompositeDisposable f;
    public final Lazy g;

    public final String getCreationId() {
        return (String) this.e.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InteractStickerStruct bl1() {
        Aweme aweme;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        MusicDetailFragmentData musicDetailFragmentData = this.d;
        if (musicDetailFragmentData != null && (aweme = musicDetailFragmentData.getAweme()) != null) {
            List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
            T t2 = 0;
            t2 = 0;
            if (interactStickerStructs != null) {
                Iterator<T> it = interactStickerStructs.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((InteractStickerStruct) next).getType() == 27) {
                        t2 = next;
                        break;
                    }
                }
            }
            objectRef.element = t2;
        }
        return (InteractStickerStruct) objectRef.element;
    }

    public MusicInterestViewModel() {
        MutableLiveData<AbstractC1336680kmN> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(C1336710kmQ.LIZ);
        this.c = mutableLiveData;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(230));
        this.f = new CompositeDisposable();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(440));
    }

    public final void cl1() {
        String musicId;
        String string;
        IAVPerformance iAVPerformanceProvideAVPerformance;
        MusicDetailFragmentData musicDetailFragmentData = this.d;
        if (musicDetailFragmentData != null && (musicId = musicDetailFragmentData.getMusicId()) != null && (string = StringsKt__StringsKt.trim((CharSequence) musicId).toString()) != null && string.length() != 0) {
            if (!C1336800kmZ.LJI(musicDetailFragmentData)) {
                this.c.setValue(new C1336690kmO(null));
                return;
            }
            AbstractC1336680kmN value = this.c.getValue();
            C1336720kmR c1336720kmR = C1336720kmR.LIZ;
            if (Intrinsics.areEqual(value, c1336720kmR)) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            IAVMonitorService iAVMonitorService = (IAVMonitorService) this.g.getValue();
            if (iAVMonitorService != null && (iAVPerformanceProvideAVPerformance = iAVMonitorService.provideAVPerformance()) != null) {
                iAVPerformanceProvideAVPerformance.start("music_detail_interest", "request_start");
            }
            this.c.setValue(c1336720kmR);
            this.f.add(MusicInterestRequestUtil.LIZ(musicDetailFragmentData, string).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS18S1100100_23(this, string, jCurrentTimeMillis, 0), 73), new AConsumerS115S0100000_28((Function1) new ALambdaS18S1100100_23(this, string, jCurrentTimeMillis, 1), 73)));
            return;
        }
        this.c.setValue(new C1336690kmO(null));
    }

    public final void Yk1(Context context, MDMusic mDMusic, InsertCommonEntranceResponse commonData) {
        MusicModel musicModelConvertToMusicModel;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        MusicDetailFragmentData musicDetailFragmentData = this.d;
        if (musicDetailFragmentData != null && mDMusic != null && (musicModelConvertToMusicModel = mDMusic.convertToMusicModel()) != null) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(context);
            asyncServiceAsyncSpi.setSnapshot(new C1281390jLC("music_detail_page", "commonEntranceClick", "音乐详情页"));
            asyncServiceAsyncSpi.execute(new ALambdaS36S0500000_28(musicModelConvertToMusicModel, musicDetailFragmentData, context, commonData, this, 3));
        }
    }

    public final void Zk1(final Context context, final MDMusic mDMusic, final boolean z) {
        MusicInterestData value;
        InterestEffectResponse interestEffectResponseLIZIZ;
        NewFaceStickerBean newFaceStickerBeanLJJLIIIJLJLI;
        final String str;
        final MusicModel musicModelConvertToMusicModel;
        final List listListOf;
        final String str2 = "prop_try";
        Intrinsics.checkNotNullParameter(context, "context");
        final MusicDetailFragmentData musicDetailFragmentData = this.d;
        if (musicDetailFragmentData != null && (value = this.b.getValue()) != null && (interestEffectResponseLIZIZ = value.LIZIZ()) != null && (newFaceStickerBeanLJJLIIIJLJLI = interestEffectResponseLIZIZ.LJJLIIIJLJLI()) != null && (str = newFaceStickerBeanLJJLIIIJLJLI.effectId) != null && mDMusic != null && (musicModelConvertToMusicModel = mDMusic.convertToMusicModel()) != null) {
            InteractStickerStruct interactStickerStructBl1 = bl1();
            if (interactStickerStructBl1 != null) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(interactStickerStructBl1);
            } else {
                listListOf = null;
            }
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(context);
            asyncServiceAsyncSpi.setSnapshot(new C1281390jLC("music_detail_page", "effectClickUse", "音乐详情页"));
            asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.music.v2.viewmodel.MusicInterestViewModel$effectShootSame$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                    IExternalService execute = iExternalService;
                    Intrinsics.checkNotNullParameter(execute, "$this$execute");
                    final MusicModel musicModel = musicModelConvertToMusicModel;
                    final MusicDetailFragmentData musicDetailFragmentData2 = musicDetailFragmentData;
                    final Context context2 = context;
                    final boolean z2 = z;
                    final MusicInterestViewModel musicInterestViewModel = this;
                    final List<InteractStickerStruct> list = listListOf;
                    final String str3 = str;
                    final String str4 = str2;
                    final Music music = mDMusic;
                    execute.asyncService("MusicDetail", new SimpleServiceLoadCallback() { // from class: X.0knN
                        @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                        public final void onLoad(AsyncAVService service, long j) {
                            Map map;
                            ILandingRecordService iLandingRecordServiceLandingRecordService;
                            Intrinsics.checkNotNullParameter(service, "service");
                            if (!MusicDetailShootUtils.LIZ(musicModel, musicDetailFragmentData2, context2)) {
                                return;
                            }
                            if (z2) {
                                Context context3 = context2;
                                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                                final Activity activity = (Activity) context3;
                                final MusicModel musicModel2 = musicModel;
                                final String creationId = musicInterestViewModel.getCreationId();
                                final MusicDetailFragmentData pageData = musicDetailFragmentData2;
                                final List<InteractStickerStruct> list2 = list;
                                map = null;
                                final RecordPresetResource recordPresetResource = new RecordPresetResource(str3, null, null, musicModel, musicDetailFragmentData2.getAwemeId(), null, null, null, null, null, null, null);
                                final String enterMethod = str4;
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                Intrinsics.checkNotNullParameter(musicModel2, "musicModel");
                                Intrinsics.checkNotNullParameter(pageData, "pageData");
                                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                                IExternalService.Companion companion = IExternalService.Companion;
                                IExternalService orNull = companion.getOrNull();
                                if (orNull != null && (iLandingRecordServiceLandingRecordService = orNull.landingRecordService()) != null && true == iLandingRecordServiceLandingRecordService.needLegoExecutionDegrade()) {
                                    PageExecutionHelper.INSTANCE.toggle(PageExecutionType.RECORD_PAGE_ENTER);
                                    ToolsLogUtil.i(C1339120kqJ.LIZIZ, "PageExecution", "enter record page start degrade");
                                }
                                IExternalService.Companion.getOrDefault$default(companion, null, 1, null).asyncServiceWithActivity(activity, "reuse_music_insert", new SimpleServiceLoadCallback() { // from class: X.0knM
                                    public final /* synthetic */ ReuseMobParamModel LIZJ = null;

                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onLoad(AsyncAVService service2, long j2) {
                                        Bundle originBundle;
                                        String trendsPassThroughJson;
                                        Object objCreateFailure;
                                        String trackParams;
                                        Intrinsics.checkNotNullParameter(service2, "service");
                                        HashMap map2 = new HashMap();
                                        musicModel2.convertToMusic();
                                        map2.put("is_music_page_auto_play", Integer.valueOf(C1336800kmZ.LJIIIIZZ() ? 1 : 0));
                                        TrackParams trackingParams = pageData.getTrackingParams();
                                        if (trackingParams != null) {
                                            originBundle = trackingParams.getOriginBundle();
                                        } else {
                                            originBundle = null;
                                        }
                                        String strLIZ = C544300LGf.LIZ(C544300LGf.LIZLLL(originBundle), map2);
                                        ReuseMobParamModel reuseMobParamModel = this.LIZJ;
                                        if (reuseMobParamModel != null) {
                                            reuseMobParamModel.setStayTime(System.currentTimeMillis() - reuseMobParamModel.getStayTime());
                                        }
                                        Activity activity2 = activity;
                                        MusicModel musicModel3 = musicModel2;
                                        String str5 = creationId;
                                        MusicDetailFragmentData pageData2 = pageData;
                                        List<InteractStickerStruct> list3 = list2;
                                        RecordPresetResource recordPresetResource2 = recordPresetResource;
                                        String enterMethod2 = enterMethod;
                                        ReuseMobParamModel reuseMobParamModel2 = this.LIZJ;
                                        Intrinsics.checkNotNullParameter(activity2, "activity");
                                        Intrinsics.checkNotNullParameter(musicModel3, "musicModel");
                                        Intrinsics.checkNotNullParameter(pageData2, "pageData");
                                        Intrinsics.checkNotNullParameter(recordPresetResource2, "recordPresetResource");
                                        Intrinsics.checkNotNullParameter(enterMethod2, "enterMethod");
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        FollowShotDetailParam followShotDetailParamLIZ = C1336170klY.LIZ(pageData2);
                                        if (followShotDetailParamLIZ != null) {
                                            trendsPassThroughJson = followShotDetailParamLIZ.getTrendsPassThroughJson();
                                        } else {
                                            trendsPassThroughJson = null;
                                        }
                                        CommonUtilsKt.LIZ(linkedHashMap, trendsPassThroughJson);
                                        String toolTrackParams = pageData2.getToolTrackParams();
                                        if (toolTrackParams != null) {
                                            try {
                                                CommonUtilsKt.LJ(CollectionsKt__CollectionsJVMKt.listOf("trends_page_music_type"), new JSONObject(toolTrackParams), linkedHashMap, null);
                                                objCreateFailure = Unit.INSTANCE;
                                                Result.m1866constructorimpl(objCreateFailure);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.ut.mus22", "gotoAlbumWithComposer", "java/lang/Throwable", ProfileManager.VERSION);
                                                objCreateFailure = ResultKt.createFailure(th);
                                                Result.m1866constructorimpl(objCreateFailure);
                                            }
                                            Result.m1865boximpl(objCreateFailure);
                                        }
                                        TrackParams trackingParams2 = pageData2.getTrackingParams();
                                        if (trackingParams2 != null) {
                                            trackParams = trackingParams2.getTrackParams();
                                        } else {
                                            trackParams = null;
                                        }
                                        HashMap mapLJII = MusicDetailShootUtils.LJII(trackParams);
                                        mapLJII.put("is_half_screen", Integer.valueOf(C098S.LIZIZ(pageData2.isHalfScreen()) ? 1 : 0));
                                        Aweme aweme = pageData2.getAweme();
                                        linkedHashMap.put("trends_type", C1336800kmZ.LJFF(aweme));
                                        if (!Intrinsics.areEqual(pageData2.getEnterMethod(), "click_trends_page_music")) {
                                            C1022980ccP.LIZIZ("item_sucai_type", AwemeMaterialUtil.LIZIZ(aweme), linkedHashMap);
                                        }
                                        String previousPage = pageData2.getPreviousPage();
                                        if (previousPage != null && previousPage.length() > 0) {
                                            linkedHashMap.put("previous_page", previousPage);
                                        }
                                        String enterMethod3 = pageData2.getEnterMethod();
                                        if (enterMethod3 != null && enterMethod3.length() > 0) {
                                            linkedHashMap.put("shoot_enter_music_detail_method", enterMethod3);
                                        }
                                        linkedHashMap.put("shoot_enter_from", "single_song");
                                        linkedHashMap.put("shoot_enter_method", enterMethod2);
                                        service2.uiService().recordService().startNoteImageTemplate(activity2, recordPresetResource2.getEffect(), recordPresetResource2.getEffectId(), CreationDslKt.creation(new ALambdaS0S3700000_9(str5, enterMethod2, (String) pageData2, (MusicDetailFragmentData) linkedHashMap, (Map<String, String>) mapLJII, (HashMap<String, Object>) recordPresetResource2, (RecordPresetResource) strLIZ, (String) reuseMobParamModel2, (ReuseMobParamModel) aweme, (Aweme) list3, (List<? extends InteractStickerStruct>) 1)));
                                    }
                                });
                            } else {
                                Context context4 = context2;
                                Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type android.app.Activity");
                                map = null;
                                MusicDetailShootUtils.LIZLLL(service, (Activity) context4, musicModel, musicInterestViewModel.getCreationId(), musicDetailFragmentData2, list, new RecordPresetResource(str3, null, null, musicModel, musicDetailFragmentData2.getAwemeId(), null, null, null, null, null, null, null), str4, null, null, null);
                            }
                            MusicDetailShootUtils.LJI(musicInterestViewModel.getCreationId(), musicDetailFragmentData2, music, list, str4, map);
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void al1(Context context, MDMusic mDMusic, InteractStickerStruct flashMobData) {
        MusicModel musicModelConvertToMusicModel;
        List listListOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flashMobData, "flashMobData");
        MusicDetailFragmentData musicDetailFragmentData = this.d;
        if (musicDetailFragmentData != null && mDMusic != null && (musicModelConvertToMusicModel = mDMusic.convertToMusicModel()) != null) {
            InteractStickerStruct interactStickerStructBl1 = bl1();
            if (interactStickerStructBl1 == null || (listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InteractStickerStruct[]{flashMobData, interactStickerStructBl1})) == null) {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf(flashMobData);
            }
            FlashMobViewKeva.INSTANCE.clearReCreateStruct(getCreationId());
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(context);
            asyncServiceAsyncSpi.setSnapshot(new C1281390jLC("music_detail_page", "flashMobClickUse", "音乐详情页"));
            asyncServiceAsyncSpi.execute(new ALambdaS1S1600000_28(musicModelConvertToMusicModel, (MusicModel) musicDetailFragmentData, (MusicDetailFragmentData) context, (Context) this, (MusicInterestViewModel) listListOf, (List<? extends InteractStickerStruct>) "flash_challenge_try", (String) mDMusic, (Music) 2));
        }
    }

    public final void dl1(long j, String str, String str2) {
        IAVMobService iAVMobServiceProvideMobService;
        this.c.setValue(new C1336690kmO(null));
        IAVMonitorService iAVMonitorService = (IAVMonitorService) this.g.getValue();
        if (iAVMonitorService != null && (iAVMobServiceProvideMobService = iAVMonitorService.provideMobService()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("resource_type", "music_detail_interest_refresh");
            eventMapBuilderNewBuilder.appendParam("resource_id", str);
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
            eventMapBuilderNewBuilder.appendParam("error_msg", str2);
            eventMapBuilderNewBuilder.appendParam("status", 2);
            iAVMobServiceProvideMobService.onEventV3("tool_performance_resource_download", eventMapBuilderNewBuilder.builder());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [T, java.lang.Boolean] */
    public final void el1(Context context, MDMusic mDMusic, Aweme aweme, String enterMethod, HashMap map) {
        MusicModel musicModelConvertToMusicModel;
        String strLJIIIZ;
        Aweme aweme2;
        FollowShootClipInfo followShootClipInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        MusicDetailFragmentData musicDetailFragmentData = this.d;
        if (musicDetailFragmentData == null || mDMusic == null || (musicModelConvertToMusicModel = mDMusic.convertToMusicModel()) == null || !MusicDetailShootUtils.LIZ(musicModelConvertToMusicModel, musicDetailFragmentData, context)) {
            return;
        }
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        detailFeedParam.setEventType("single_song");
        detailFeedParam.setMusicFeedEnterFrom(enterMethod);
        detailFeedParam.setFromEntrance("music_detail_page");
        detailFeedParam.setAuthorId(aweme.getAuthorUid());
        boolean z = aweme instanceof LvTemplateAweme;
        String strLIZJ = "";
        if (!z) {
            strLJIIIZ = "";
        } else {
            strLJIIIZ = ((LvTemplateAweme) aweme).getTemplate().LJIIIZ();
        }
        detailFeedParam.setServerJumpLvSchema(strLJIIIZ);
        if (z) {
            strLIZJ = ((LvTemplateAweme) aweme).getTemplate().LIZJ();
        }
        detailFeedParam.setDownloadUrl(strLIZJ);
        if (map != null) {
            detailFeedParam.getExtra().putAll(map);
        }
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        detailFeedRouterBuildRoute.dataExtension(FixedFeedDataExtension.class, CollectionsKt__CollectionsJVMKt.listOf(aweme));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            detailFeedRouterBuildRoute.withUrl("aweme://detail/music_detail_template");
            detailFeedRouterBuildRoute.withParam("from_template_detail", true);
        }
        detailFeedRouterBuildRoute.withParam("author_id", aweme.getAuthorUid());
        detailFeedRouterBuildRoute.withParam("from_entrance", "music_detail_page");
        detailFeedRouterBuildRoute.withParam("diversion_enter_from", "single_song");
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().enableTemplateFollowupInheritMusic() && (aweme2 = musicDetailFragmentData.getAweme()) != null && (followShootClipInfo = aweme2.followShootClipInfo) != null) {
            Long lValueOf = Long.valueOf(followShootClipInfo.originClipId);
            if (lValueOf.longValue() != 0) {
                detailFeedRouterBuildRoute.withParam("original_clip_id", lValueOf.longValue());
            }
        }
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("994424578", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
        detailFeedRouterBuildRoute.open();
    }
}
