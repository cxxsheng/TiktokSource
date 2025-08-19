package kotlin.jvm.internal;

import X.C0KO4;
import X.C0KO8;
import X.C0L82;
import X.C1343570kxU;
import X.C2239721Ced;
import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.pic.PictureMockViewModel;
import com.ss.android.ugc.aweme.miniapp.bdp.service.share.ShareToDailyHelper;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ability.IAVInfoService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.creation.publish.AnchorInteractionType;
import com.ss.ugc.aweme.music.MusicApplyType;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.ss.ugc.aweme.music.MusicType;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.StoryContentModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS2S1310000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS7S2300000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S2300000_12 aLambdaS7S2300000_12, Object obj) {
        String str = (String) obj;
        if (str != null) {
            PictureMockViewModel pictureMockViewModel = (PictureMockViewModel) aLambdaS7S2300000_12.l4;
            UrlModel urlModel = (UrlModel) aLambdaS7S2300000_12.l3;
            String str2 = aLambdaS7S2300000_12.s1;
            String str3 = aLambdaS7S2300000_12.s0;
            Function1 function1 = (Function1) aLambdaS7S2300000_12.l2;
            pictureMockViewModel.getClass();
            C2239721Ced c2239721CedAl1 = PictureMockViewModel.al1(urlModel, str, str2, "");
            c2239721CedAl1.LJIIIZ = str3;
            function1.invoke(c2239721CedAl1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S2300000_12 aLambdaS7S2300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final String str = aLambdaS7S2300000_12.s1;
        final String str2 = aLambdaS7S2300000_12.s0;
        final Aweme aweme = (Aweme) aLambdaS7S2300000_12.l3;
        final List list = (List) aLambdaS7S2300000_12.l4;
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS7S2300000_12.l2;
        execute.asyncService("InspireRecordService", new SimpleServiceLoadCallback() { // from class: X.0kgW
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                RecordConfig.Builder builder = new RecordConfig.Builder();
                Lazy lazy = FamiliarFeedUtil.LIZ;
                builder.creationId(FamiliarFeedUtil.LIZJ);
                builder.reshootConfig(new ReshootConfig(true, Boolean.TRUE, false));
                builder.shootWay(str);
                builder.clearDialogShowNeeded(Boolean.FALSE);
                builder.enterFrom(str2);
                builder.lastGroupId(aweme.getAid());
                ChallengeCenter challengeCenter = new ChallengeCenter(new ArrayList(), new HashMap());
                for (AVChallenge aVChallenge : list) {
                    String str3 = aVChallenge.cid;
                    if (str3 != null && str3.length() != 0) {
                        challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, aVChallenge);
                    }
                }
                builder.challengeCenter(challengeCenter);
                service.uiService().recordService().startRecord(fragmentActivity, builder.build());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S2300000_12 aLambdaS7S2300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Music music = (Music) aLambdaS7S2300000_12.l4;
        final String str = aLambdaS7S2300000_12.s1;
        final String str2 = aLambdaS7S2300000_12.s0;
        final Aweme aweme = (Aweme) aLambdaS7S2300000_12.l3;
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS7S2300000_12.l2;
        execute.asyncService("InspireRecordService", new SimpleServiceLoadCallback() { // from class: X.0kpK
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                RecordConfig.Builder builder = new RecordConfig.Builder();
                builder.creationId(FamiliarFeedUtil.LIZJ);
                builder.musicModel(music.convertToMusicModel());
                builder.reshootConfig(new ReshootConfig(true, Boolean.TRUE, false));
                builder.shootWay(str);
                builder.musicId(music.getMid());
                builder.clearDialogShowNeeded(Boolean.FALSE);
                builder.enterFrom(str2);
                builder.lastGroupId(aweme.getAid());
                String stickerIDs = aweme.getStickerIDs();
                if (stickerIDs != null) {
                    builder.stickers(C1338520kpL.LIZ(stickerIDs));
                    ArrayList arrayListLIZ = C1338520kpL.LIZ(stickerIDs);
                    if (arrayListLIZ.isEmpty()) {
                        builder.musicSticker((String) arrayListLIZ.get(0));
                    }
                }
                IRecordService iRecordServiceRecordService = service.uiService().recordService();
                FragmentActivity fragmentActivity2 = fragmentActivity;
                RecordConfig recordConfigBuild = builder.build();
                MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
                Intrinsics.checkNotNullExpressionValue(musicModelConvertToMusicModel, "convertToMusicModel(...)");
                iRecordServiceRecordService.startRecord((Activity) fragmentActivity2, recordConfigBuild, musicModelConvertToMusicModel, true);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S2300000_12 aLambdaS7S2300000_12, Object obj) {
        C0L82 it = (C0L82) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ShareToDailyHelper shareToDailyHelper = ShareToDailyHelper.LIZ;
        final Activity activity = (Activity) aLambdaS7S2300000_12.l2;
        final String str = aLambdaS7S2300000_12.s1;
        final String str2 = aLambdaS7S2300000_12.s0;
        final GlobalMicroAppParams.MicroShareInfo microShareInfo = (GlobalMicroAppParams.MicroShareInfo) aLambdaS7S2300000_12.l4;
        final boolean z = true;
        final String str3 = it.LIZ;
        final List<TextExtra> list = it.LIZIZ;
        shareToDailyHelper.getClass();
        BdpLogger.i("ShareToDailyHelper", "startSharePhotosToDaily");
        final String imageUrl = microShareInfo.getImageUrl();
        Hive.INSTANCE.loadServiceByUser(IExternalService.class, "ShareToDailyHelper#startSharePhotosToDaily", new Function2<IExternalService, String, Unit>() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.ShareToDailyHelper$startSharePhotosToDaily$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService, String str4) throws JSONException {
                List<TextExtra> arrayList;
                IExternalService loadServiceByUser = iExternalService;
                String it2 = str4;
                Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
                Intrinsics.checkNotNullParameter(it2, "it");
                IAVInfoService iAVInfoServiceInfoService = loadServiceByUser.abilityService().infoService();
                String str5 = imageUrl;
                Intrinsics.checkNotNull(str5);
                int[] iArrPhotoInfo = iAVInfoServiceInfoService.photoInfo(str5);
                ShareImageToStoryModel shareImageToStoryModel = new ShareImageToStoryModel(new ArrayList(), "", "", "", false, new LinkedHashMap(), null, new ArrayList(), null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, new ArrayList());
                String string = imageUrl;
                GlobalMicroAppParams.MicroShareInfo microShareInfo2 = microShareInfo;
                String str6 = str3;
                List<TextExtra> list2 = list;
                String str7 = str;
                String str8 = str2;
                shareImageToStoryModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(string));
                if (StringsKt__StringsKt.isBlank(string)) {
                    string = UUID.randomUUID().toString();
                }
                Intrinsics.checkNotNullExpressionValue(string, "ifBlank(...)");
                shareImageToStoryModel.setShareFromKey(string);
                shareImageToStoryModel.setWidth(Float.valueOf(iArrPhotoInfo[0]));
                shareImageToStoryModel.setHeight(Float.valueOf(iArrPhotoInfo[1]));
                shareImageToStoryModel.setLandingStrategy(new LandingStrategy(true, null, null));
                HashMap map = new HashMap();
                ShareToDailyHelper.LIZ.getClass();
                map.put("jumpTitle", "进入小程序");
                map.put("title_source_from", "microapp_force");
                String appId = microShareInfo2.getAppInfo().getAppId();
                String str9 = "";
                if (appId == null) {
                    appId = "";
                }
                map.put("open_platform_client_key", appId);
                map.put("share_from_open", "open_platform");
                map.put("jumpUrl", "jumpUrl");
                String appId2 = microShareInfo2.getAppInfo().getAppId();
                if (appId2 == null) {
                    appId2 = "";
                }
                map.put("micro_app_id", appId2);
                String startPage = microShareInfo2.getAppInfo().getStartPage();
                if (startPage == null) {
                    startPage = "";
                }
                map.put("micro_app_path", Uri.decode(startPage));
                map.put("url_type", "2");
                shareImageToStoryModel.setExtraInfo(map);
                shareImageToStoryModel.setContentSource("upload");
                com.ss.ugc.aweme.music.Music music = new com.ss.ugc.aweme.music.Music(MusicConfigStrategy.NoneMusic, null, null, null, null, null, MusicType.DEFAULT, null, null, null, null, null, null, null, MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT);
                music.setStrategy(MusicConfigStrategy.Hot);
                music.setShowMusicCapsule(Boolean.TRUE);
                shareImageToStoryModel.setMusic(music);
                StoryContentModel storyContentModel = new StoryContentModel(0, null, null, "", "", false);
                storyContentModel.setContentType(1);
                storyContentModel.setTitle(microShareInfo2.getTitle());
                storyContentModel.setSubtitle(null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("来自 ");
                String appName = microShareInfo2.getAppInfo().getAppName();
                Intrinsics.checkNotNullExpressionValue(appName, "getAppName(...)");
                if (appName.length() > 7) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    String strSubstring = appName.substring(0, 7);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb2.append(strSubstring);
                    sb2.append("...");
                    appName = StringBuilderCache.release(sb2);
                }
                sb.append(appName);
                sb.append("·小程序");
                storyContentModel.setSourceFrom(StringBuilderCache.release(sb));
                String appId3 = microShareInfo2.getAppInfo().getAppId();
                if (appId3 == null) {
                    appId3 = "";
                }
                storyContentModel.setAppId(appId3);
                storyContentModel.setTextMode(false);
                shareImageToStoryModel.setContentModel(storyContentModel);
                shareImageToStoryModel.setPublishTitle(str6);
                if (list2 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) == null) {
                    arrayList = new ArrayList<>();
                }
                shareImageToStoryModel.setTextExtra(arrayList);
                BizData bizData = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
                bizData.setShootWay("microapp_share_to_daily");
                bizData.setReactId(str7);
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("is_from_share", ProfileManager.VERSION);
                pairArr[1] = TuplesKt.to("share_to_story_type", "image");
                if (str8 == null) {
                    str8 = "";
                }
                pairArr[2] = TuplesKt.to("share_to_story_enter_from", str8);
                pairArr[3] = TuplesKt.to("share_to_story_enter_method", "share_to_story");
                bizData.setCoreTrackParams(MapsKt__MapsKt.mutableMapOf(pairArr));
                shareImageToStoryModel.setBizdata(bizData);
                GlobalMicroAppParams.MicroShareInfo microShareInfo3 = microShareInfo;
                String str10 = str2;
                shareImageToStoryModel.setShareFromType("22");
                shareImageToStoryModel.setShootEnterFrom("open_platform_share_daily");
                String appId4 = microShareInfo3.getAppInfo().getAppId();
                if (appId4 == null) {
                    appId4 = "open_platform_outside";
                }
                shareImageToStoryModel.setEnterFrom(appId4);
                shareImageToStoryModel.setUseGradientBackground(true);
                if (str10 != null) {
                    str9 = str10;
                }
                MicroAppModel microAppModel = new MicroAppModel();
                GlobalMicroAppParams.AppInfoEntity appInfo = microShareInfo3.getAppInfo();
                microAppModel.setSchema(microShareInfo3.getSchema());
                microAppModel.setAppId(appInfo.getAppId());
                microAppModel.setAppName(appInfo.getAppName());
                microAppModel.setAppTitle(microShareInfo3.getTitle());
                microAppModel.setAppUrl(appInfo.getStartPage());
                microAppModel.setDescription(microShareInfo3.getDesc());
                microAppModel.setEnterPosition(str9);
                microAppModel.setCanMoveMiniAppToFront(true);
                try {
                    JSONObject jSONObject = new JSONObject(microShareInfo3.getExtra());
                    jSONObject.put("mp_shoot_way", "open_sdk_client");
                    jSONObject.put("mp_bind_channel", "open_sdk_client");
                    microAppModel.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.sha.sha55", "trbuanc", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("ShareToDailyHelper", e);
                }
                Anchor anchor = new Anchor(-1, null, null, null, null, null, null, true, null, AnchorInteractionType.ANCHOR_INTERACTION_TYPE_DEFAULT, new LinkedHashMap(), new LinkedHashMap());
                anchor.setTitle(microShareInfo3.getTitle());
                anchor.setId(appInfo.getAppId());
                anchor.setType(4);
                anchor.setContent(GsonUtil.toJson(microAppModel));
                anchor.setSource(4);
                anchor.setIcon(appInfo.getIcon());
                anchor.setCommerceAnchor(false);
                shareImageToStoryModel.setAnchor(anchor);
                ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIJIIJIL(activity, shareImageToStoryModel, new VideoShareToDailyListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.ShareToDailyHelper$startSharePhotosToDaily$1.2
                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final boolean onAllReady() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onAnyFail() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onProgress(int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onStart() {
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onBeforeCompose(Object obj2) {
                        VideoShareToDailyListener.DefaultImpls.onBeforeCompose(this, obj2);
                    }
                }, false, null, new ALambdaS2S1310000_12(str, loadServiceByUser, z, activity, shareImageToStoryModel, 1));
                return Unit.INSTANCE;
            }
        });
        ((Activity) aLambdaS7S2300000_12.l2).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS7S2300000_12 aLambdaS7S2300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        String strSaveSystemAlbumFile$default = IStoryService.DefaultImpls.saveSystemAlbumFile$default(execute.storyService(), ((File) aLambdaS7S2300000_12.l3).getAbsolutePath(), aLambdaS7S2300000_12.s0, false, null, 8, null);
        ((C0KO8) aLambdaS7S2300000_12.l4).getClass();
        if (FileUtils.LIZJ(strSaveSystemAlbumFile$default)) {
            CompletionBlock.DefaultImpls.onSuccess$default((CompletionBlock) aLambdaS7S2300000_12.l2, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C0KO4.class)), null, 2, null);
        } else {
            FileUtils.LJIJI(aLambdaS7S2300000_12.s1);
            CompletionBlock.DefaultImpls.onFailure$default((CompletionBlock) aLambdaS7S2300000_12.l2, 0, "saveToAlbum error", null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS7S2300000_12 aLambdaS7S2300000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera(CreationDslKt.camera(new ALambdaS94S1200000_12((C1343570kxU) aLambdaS7S2300000_12.l4, (RecordPresetResource) aLambdaS7S2300000_12.l2, aLambdaS7S2300000_12.s0, 44)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS44S1300000_12((C1343570kxU) aLambdaS7S2300000_12.l4, (ReuseMobParamModel) aLambdaS7S2300000_12.l3, (RecordPresetResource) aLambdaS7S2300000_12.l2, aLambdaS7S2300000_12.s1, 26)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12((C1343570kxU) aLambdaS7S2300000_12.l4, 1046)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S2300000_12(Music music, String str, String str2, Aweme aweme, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l4 = music;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = aweme;
        this.l2 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S2300000_12(PictureMockViewModel pictureMockViewModel, PictureMockViewModel pictureMockViewModel2, UrlModel urlModel, String str, String str2, Function1<? super C2239721Ced, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l4 = pictureMockViewModel;
        this.l3 = pictureMockViewModel2;
        this.s1 = urlModel;
        this.s0 = str;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S2300000_12(Activity activity, String str, String str2, GlobalMicroAppParams.MicroShareInfo microShareInfo, OnMicroShareEventListener onMicroShareEventListener, int i) {
        super(1);
        this.$t = i;
        this.l2 = activity;
        this.s1 = str;
        this.s0 = str2;
        this.l4 = microShareInfo;
        this.l3 = onMicroShareEventListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S2300000_12(String str, String str2, String str3, Aweme aweme, List<? extends AVChallenge> list, FragmentActivity fragmentActivity) {
        super(1);
        this.$t = fragmentActivity;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = str3;
        this.l4 = aweme;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS7S2300000_12(File file, File file2, String str, C0KO8 c0ko8, CompletionBlock<C0KO4> completionBlock, String str2) {
        super(1);
        this.$t = str2;
        this.l3 = file;
        this.s0 = file2;
        this.l4 = str;
        this.l2 = c0ko8;
        this.s1 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S2300000_12(C1343570kxU c1343570kxU, RecordPresetResource recordPresetResource, String str, ReuseMobParamModel reuseMobParamModel, String str2, int i) {
        super(1);
        this.$t = i;
        this.l4 = c1343570kxU;
        this.l2 = recordPresetResource;
        this.s0 = str;
        this.l3 = reuseMobParamModel;
        this.s1 = str2;
    }
}
