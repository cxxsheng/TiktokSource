package kotlin.jvm.internal;

import X.C1113830eyw;
import X.C166100dc;
import X.C2239851Ceq;
import X.C2239871Ces;
import X.C2252151Cyg;
import X.C559490LqC;
import X.C815390Vry;
import X.InterfaceC2239861Cer;
import X.InterfaceC2265091DeS;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.ies.cutsame.resourcefetcher.EffectResourceFetcher;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.PlayState;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.IGetPlayInfoCallback;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.choosemusic.ChooseMusicServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.video.PlayTokenAuth;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.XiGuaLandscapeVideoCastSourceUIDependImpl;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicDResult;
import com.ss.android.ugc.aweme.projectscreen_api.util.CastUrlUtils;
import com.ss.android.ugc.aweme.services.coverchoose.CoverChooseConfig;
import com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseService;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.videoanalyzeentrance.eventmanager.chapter.coveredit.CoverEditJsManager;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import com.ss.android.ugc.flow.impl.feed.FeedFlowPresenter$showFragmentWithSg$1$1;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes44.dex */
public class ALambdaS357S0300000_48 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS357S0300000_48 aLambdaS357S0300000_48, Object obj, Object obj2) {
        ChooseMusicServiceImpl chooseMusicServiceImpl = (ChooseMusicServiceImpl) aLambdaS357S0300000_48.l2;
        Function1 function1 = (Function1) aLambdaS357S0300000_48.l1;
        Function0 function0 = (Function0) aLambdaS357S0300000_48.l0;
        chooseMusicServiceImpl.getClass();
        new C2252151Cyg(function1, function0).LIZ(((Number) obj).intValue(), (Intent) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS357S0300000_48 aLambdaS357S0300000_48, Object obj, Object obj2) {
        ICoverChooseService loadServiceByUser = (ICoverChooseService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        NoticeSessionUtilsKt.runOnMain(loadServiceByUser, new ALambdaS165S0400000_48(loadServiceByUser, (CoverEditJsManager) aLambdaS357S0300000_48.l2, (Aweme) aLambdaS357S0300000_48.l0, (CoverChooseConfig) aLambdaS357S0300000_48.l1, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS357S0300000_48 aLambdaS357S0300000_48, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String eMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(eMsg, "eMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEffect: end, error ");
        sb.append(iIntValue);
        sb.append(' ');
        sb.append(eMsg);
        sb.append(' ');
        sb.append((List) aLambdaS357S0300000_48.l1);
        C1113830eyw.LIZIZ("cut.EffectFetcher", StringBuilderCache.release(sb));
        C2239871Ces c2239871Ces = (C2239871Ces) aLambdaS357S0300000_48.l2;
        if (!c2239871Ces.b) {
            c2239871Ces.b = true;
            ((C2239851Ceq) ((InterfaceC2239861Cer) aLambdaS357S0300000_48.l0)).LIZ.notifyError(iIntValue, eMsg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS357S0300000_48 aLambdaS357S0300000_48, Object obj, Object obj2) {
        String ratio;
        String str;
        String groupId;
        long jValueOf;
        int duration;
        String str2;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        String desc;
        Video video;
        String str3 = (String) obj;
        String errorMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (str3 != null && !TextUtils.isEmpty(str3)) {
            Aweme aweme = ((XiGuaLandscapeVideoCastSourceUIDependImpl) aLambdaS357S0300000_48.l2).a.getAweme();
            boolean z = true;
            if (aweme == null || (video = aweme.getVideo()) == null || (ratio = video.getRatio()) == null || ratio.length() <= 0) {
                ratio = null;
            }
            PlayInfo.Companion companion = PlayInfo.LJIJJ;
            if (ratio == null) {
                str = "默认";
            } else {
                str = ratio;
            }
            String strLJ = CastUtils.LJ(ratio);
            if (strLJ.length() == 0) {
                strLJ = "默认";
            }
            PlayInfo playInfoLIZ = PlayInfo.Companion.LIZ(companion, str3, str, strLJ, 6);
            Aweme aweme2 = ((XiGuaLandscapeVideoCastSourceUIDependImpl) aLambdaS357S0300000_48.l2).a.getAweme();
            String str4 = "";
            if (aweme2 == null || (groupId = aweme2.getGroupId()) == null) {
                groupId = "";
            }
            playInfoLIZ.setVideoId(groupId);
            Aweme aweme3 = ((XiGuaLandscapeVideoCastSourceUIDependImpl) aLambdaS357S0300000_48.l2).a.getAweme();
            if (aweme3 != null && (desc = aweme3.getDesc()) != null) {
                str4 = desc;
            }
            playInfoLIZ.setTitle(str4);
            LandscapeActivityVM landscapeActivityVM = ((XiGuaLandscapeVideoCastSourceUIDependImpl) aLambdaS357S0300000_48.l2).d;
            if (landscapeActivityVM != null && (iSimPlayerLLIIJLIL = landscapeActivityVM.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                jValueOf = Long.valueOf(videoInfoProvider.getCurrentPosition());
            } else {
                jValueOf = 0L;
            }
            playInfoLIZ.setStartPosition(jValueOf);
            playInfoLIZ.setLogExtra(((XiGuaLandscapeVideoCastSourceUIDependImpl) aLambdaS357S0300000_48.l2).LIZ());
            Video video2 = (Video) aLambdaS357S0300000_48.l1;
            if (video2 != null) {
                duration = video2.getDuration();
            } else {
                duration = 0;
            }
            playInfoLIZ.setDuration(duration);
            if (ratio == null) {
                str2 = "默认";
            } else {
                str2 = ratio;
            }
            playInfoLIZ.setTargetResolution(str2);
            if (ratio == null) {
                ratio = "默认";
            }
            playInfoLIZ.setTargetResolutionText(ratio);
            if (CastSourceUIManager.INSTANCE.getPlayState() != PlayState.COMPLETE) {
                z = false;
            }
            playInfoLIZ.setAutoPlay(z);
            CastUrlUtils castUrlUtils = CastUrlUtils.LIZ;
            Video video3 = (Video) aLambdaS357S0300000_48.l1;
            castUrlUtils.getClass();
            int iLIZJ = (int) CastUrlUtils.LIZJ(video3);
            playInfoLIZ.setUrlExpire(iLIZJ);
            Iterator<T> it = playInfoLIZ.getResolutionInfoList().iterator();
            while (it.hasNext()) {
                ((ResolutionInfo) it.next()).setUrlExpire(iLIZJ);
            }
            ((IGetPlayInfoCallback) aLambdaS357S0300000_48.l0).setPlayInfo(playInfoLIZ);
        } else {
            final XiGuaLandscapeVideoCastSourceUIDependImpl xiGuaLandscapeVideoCastSourceUIDependImpl = (XiGuaLandscapeVideoCastSourceUIDependImpl) aLambdaS357S0300000_48.l2;
            final IGetPlayInfoCallback iGetPlayInfoCallback = (IGetPlayInfoCallback) aLambdaS357S0300000_48.l0;
            xiGuaLandscapeVideoCastSourceUIDependImpl.getClass();
            LruCache<String, String> lruCache = CastUtils.LIZ;
            CastUtils.LIZLLL(xiGuaLandscapeVideoCastSourceUIDependImpl.a.getAweme(), new InterfaceC2265091DeS() { // from class: X.1Dea
                @Override // X.InterfaceC2265091DeS
                public final void LIZ(PlayInfo playInfo) {
                    boolean z2;
                    Intrinsics.checkNotNullParameter(playInfo, "playInfo");
                    if (CastSourceUIManager.INSTANCE.getPlayState() == PlayState.COMPLETE) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    playInfo.setAutoPlay(z2);
                    iGetPlayInfoCallback.setPlayInfo(playInfo);
                }

                @Override // X.InterfaceC2265091DeS
                public final void onError(final String errorMsg2) {
                    final Video video4;
                    String requestId;
                    PlayTokenAuth drmTokenAuth;
                    Intrinsics.checkNotNullParameter(errorMsg2, "errorMsg");
                    final XiGuaLandscapeVideoCastSourceUIDependImpl xiGuaLandscapeVideoCastSourceUIDependImpl2 = xiGuaLandscapeVideoCastSourceUIDependImpl;
                    final IGetPlayInfoCallback iGetPlayInfoCallback2 = iGetPlayInfoCallback;
                    Aweme aweme4 = xiGuaLandscapeVideoCastSourceUIDependImpl2.a.getAweme();
                    String playAuthToken = null;
                    if (aweme4 != null) {
                        video4 = aweme4.getVideo();
                    } else {
                        video4 = null;
                    }
                    LruCache<String, String> lruCache2 = CastUtils.LIZ;
                    Aweme aweme5 = xiGuaLandscapeVideoCastSourceUIDependImpl2.a.getAweme();
                    if (aweme5 != null) {
                        requestId = aweme5.getRequestId();
                    } else {
                        requestId = null;
                    }
                    if (video4 != null && (drmTokenAuth = video4.getDrmTokenAuth()) != null) {
                        playAuthToken = drmTokenAuth.getPlayAuthToken();
                    }
                    CastUtils.LIZJ(video4, requestId, playAuthToken, 101, new InterfaceC20264314As() { // from class: X.1DeY
                        @Override // X.InterfaceC20264314As
                        public final void LIZ(VideoModel model) {
                            String ratio2;
                            String groupId2;
                            long jValueOf2;
                            int duration2;
                            String str5;
                            String str6;
                            String str7;
                            ISimPlayer iSimPlayerLLIIJLIL2;
                            ISimPlayer.IVideoInfoProvider videoInfoProvider2;
                            String desc2;
                            Video video5;
                            Intrinsics.checkNotNullParameter(model, "model");
                            Aweme aweme6 = xiGuaLandscapeVideoCastSourceUIDependImpl2.a.getAweme();
                            boolean z2 = true;
                            if (aweme6 == null || (video5 = aweme6.getVideo()) == null || (ratio2 = video5.getRatio()) == null || ratio2.length() <= 0) {
                                ratio2 = null;
                            }
                            PlayInfo playInfo = new PlayInfo();
                            Aweme aweme7 = xiGuaLandscapeVideoCastSourceUIDependImpl2.a.getAweme();
                            String str8 = "";
                            if (aweme7 == null || (groupId2 = aweme7.getGroupId()) == null) {
                                groupId2 = "";
                            }
                            playInfo.setVideoId(groupId2);
                            Aweme aweme8 = xiGuaLandscapeVideoCastSourceUIDependImpl2.a.getAweme();
                            if (aweme8 != null && (desc2 = aweme8.getDesc()) != null) {
                                str8 = desc2;
                            }
                            playInfo.setTitle(str8);
                            LandscapeActivityVM landscapeActivityVM2 = xiGuaLandscapeVideoCastSourceUIDependImpl2.d;
                            if (landscapeActivityVM2 != null && (iSimPlayerLLIIJLIL2 = landscapeActivityVM2.LLIIJLIL()) != null && (videoInfoProvider2 = iSimPlayerLLIIJLIL2.getVideoInfoProvider()) != null) {
                                jValueOf2 = Long.valueOf(videoInfoProvider2.getCurrentPosition());
                            } else {
                                jValueOf2 = 0L;
                            }
                            playInfo.setStartPosition(jValueOf2);
                            playInfo.setLogExtra(xiGuaLandscapeVideoCastSourceUIDependImpl2.LIZ());
                            Video video6 = video4;
                            if (video6 != null) {
                                duration2 = video6.getDuration();
                            } else {
                                duration2 = 0;
                            }
                            playInfo.setDuration(duration2);
                            if (ratio2 == null) {
                                str5 = "默认";
                            } else {
                                str5 = ratio2;
                            }
                            playInfo.setTargetResolution(str5);
                            if (ratio2 == null) {
                                str6 = "默认";
                            } else {
                                str6 = ratio2;
                            }
                            playInfo.setTargetResolutionText(str6);
                            List<VideoInfo> videoInfoList = model.getVideoInfoList();
                            if (videoInfoList != null) {
                                for (VideoInfo videoInfo : videoInfoList) {
                                    LruCache<String, String> lruCache3 = CastUtils.LIZ;
                                    String strLJ2 = CastUtils.LJ(videoInfo.getValueStr(7));
                                    if (!TextUtils.isEmpty(strLJ2)) {
                                        ResolutionInfo resolutionInfo = new ResolutionInfo();
                                        String valueStr = videoInfo.getValueStr(0);
                                        Intrinsics.checkNotNullExpressionValue(valueStr, "getValueStr(...)");
                                        resolutionInfo.setUrl(valueStr);
                                        String valueStr2 = videoInfo.getValueStr(7);
                                        Intrinsics.checkNotNullExpressionValue(valueStr2, "getValueStr(...)");
                                        resolutionInfo.setResolution(valueStr2);
                                        resolutionInfo.setResolutionText(videoInfo.getValueStr(7));
                                        resolutionInfo.setShowResolution(strLJ2);
                                        resolutionInfo.setPixelCount(Long.valueOf(videoInfo.getValueInt(1) * videoInfo.getValueInt(2)));
                                        playInfo.addResolutionInfo(resolutionInfo);
                                    }
                                }
                            }
                            if (ratio2 == null) {
                                str7 = "默认";
                            } else {
                                str7 = ratio2;
                            }
                            playInfo.setTargetResolution(str7);
                            if (ratio2 == null) {
                                ratio2 = "默认";
                            }
                            playInfo.setTargetResolutionText(ratio2);
                            if (CastSourceUIManager.INSTANCE.getPlayState() != PlayState.COMPLETE) {
                                z2 = false;
                            }
                            playInfo.setAutoPlay(z2);
                            CastUrlUtils castUrlUtils2 = CastUrlUtils.LIZ;
                            Video video7 = video4;
                            castUrlUtils2.getClass();
                            int iLIZJ2 = (int) CastUrlUtils.LIZJ(video7);
                            playInfo.setUrlExpire(iLIZJ2);
                            Iterator<T> it2 = playInfo.getResolutionInfoList().iterator();
                            while (it2.hasNext()) {
                                ((ResolutionInfo) it2.next()).setUrlExpire(iLIZJ2);
                            }
                            iGetPlayInfoCallback2.setPlayInfo(playInfo);
                        }

                        @Override // X.InterfaceC20264314As
                        public final void onFailed(int i, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            IGetPlayInfoCallback iGetPlayInfoCallback3 = iGetPlayInfoCallback2;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(msg);
                            sb.append(", error_msg = ");
                            sb.append(errorMsg2);
                            iGetPlayInfoCallback3.error(i, StringBuilderCache.release(sb));
                        }
                    });
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS357S0300000_48 aLambdaS357S0300000_48, Object obj, Object obj2) {
        Integer numValueOf;
        Video video;
        String aid;
        Bundle bundle = (Bundle) obj2;
        Intrinsics.checkNotNullParameter((IFlowPluginService) obj, "<unused var>");
        C815390Vry c815390Vry = (C815390Vry) aLambdaS357S0300000_48.l2;
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS357S0300000_48.l1;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putAll((Bundle) aLambdaS357S0300000_48.l0);
        c815390Vry.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String eventType = videoItemParams.getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("current_page", eventType);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("from_item_id", str);
        Aweme aweme2 = videoItemParams.getAweme();
        String aid2 = null;
        if (aweme2 != null && (video = aweme2.getVideo()) != null) {
            numValueOf = Integer.valueOf(video.getDuration());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("video_play_time", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flow_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.flow.impl.feed.FeedFlowPresenter", "com.ss.android.ugc.flow.impl.feed.FeedFlowPresenter", "showFragmentWithSg", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;Landroid/os/Bundle;)V", "0");
        AhaUtil.Companion.getClass();
        Hardware.LIZ.vibrate().getClass();
        C559490LqC.LIZIZ(25L);
        IFlowPluginService iFlowPluginService = (IFlowPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowPluginService.class));
        if (iFlowPluginService != null) {
            iFlowPluginService.flowIMSDKInit("showFragmentWithSg");
        }
        IFlowBizService iFlowBizService = IFlowBizService.Companion.get();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bundle bundle2 = new Bundle();
        bundle2.putString("agrPreviousPage", videoItemParams.getEventType());
        if (C166100dc.LIZ == 1) {
            bundle2.putBoolean("argIsHalfScreen", true);
        }
        bundle2.putString("previous_page", videoItemParams.getEventType());
        bundle2.putString("enter_method", "feed_button");
        bundle2.putString("enter_chat_method", "feed_button");
        bundle2.putBoolean("should_ban_big_avatar_ani_on_create", true);
        bundle2.putLong("enter_session", jCurrentTimeMillis);
        bundle2.putBoolean("should_show_key_board_when_enter", false);
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        bundle2.putString("item_id", aid2);
        bundle2.putString(Scene.SCENE_SERVICE, "feed_button");
        bundle2.putAll(bundle);
        IFlowPluginService iFlowPluginService2 = (IFlowPluginService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IFlowPluginService.class));
        if (iFlowPluginService2 == null || !iFlowPluginService2.hasAuth()) {
            iFlowBizService.LJI(c815390Vry.getQContext().context(), bundle2);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate(), null, new FeedFlowPresenter$showFragmentWithSg$1$1(videoItemParams, jCurrentTimeMillis, iFlowBizService, c815390Vry, bundle2, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS357S0300000_48(C815390Vry c815390Vry, VideoItemParams videoItemParams, Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l2 = c815390Vry;
        this.l1 = videoItemParams;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS357S0300000_48(XiGuaLandscapeVideoCastSourceUIDependImpl xiGuaLandscapeVideoCastSourceUIDependImpl, Video video, IGetPlayInfoCallback iGetPlayInfoCallback, int i) {
        super(2);
        this.$t = i;
        this.l2 = xiGuaLandscapeVideoCastSourceUIDependImpl;
        this.l1 = video;
        this.l0 = iGetPlayInfoCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS357S0300000_48(List list, List<EffectResourceFetcher.EffectItem> list2, C2239871Ces c2239871Ces, InterfaceC2239861Cer interfaceC2239861Cer) {
        super(2);
        this.$t = interfaceC2239861Cer;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = c2239871Ces;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS357S0300000_48(CoverEditJsManager coverEditJsManager, Aweme aweme, CoverChooseConfig coverChooseConfig, int i) {
        super(2);
        this.$t = i;
        this.l2 = coverEditJsManager;
        this.l0 = aweme;
        this.l1 = coverChooseConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS357S0300000_48(ChooseMusicServiceImpl chooseMusicServiceImpl, ChooseMusicServiceImpl chooseMusicServiceImpl2, Function1<? super ChooseMusicDResult, Unit> function1, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l2 = chooseMusicServiceImpl;
        this.l1 = chooseMusicServiceImpl2;
        this.l0 = function1;
    }
}
