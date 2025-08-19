package com.ss.android.ugc.aweme.longervideo.landscape.cast.utils;

import X.InterfaceC20264314As;
import X.InterfaceC2265091DeS;
import Y.AConsumerS127S0100000_40;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.live.option.OptionResolutionStrategyInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.video.PlayTokenAuth;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.api.LVLandscapeCastApi;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.ml.video.api.LongVideoApi;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment;
import com.ss.android.ugc.aweme.projectscreen_api.init.CastSettingsManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS91S1000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class CastUtils {
    public static OptionResolutionStrategyInfo LIZIZ;
    public static final int LIZLLL;
    public static final HashMap<String, String> LJ;
    public static final HashMap<String, String> LJFF;
    public static final HashMap<String, Integer> LJI;
    public static int LJII;
    public static final LruCache<String, String> LIZ = new LruCache<>(20);
    public static final LruCache<String, VideoModel> LIZJ = new LruCache<>(20);

    static {
        new LruCache(20);
        LIZLLL = 300;
        LJ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("360p", "标清 360P"), TuplesKt.to("480p", "标清 480P"), TuplesKt.to("720p", "高清 720P"), TuplesKt.to("1080p", "高清 1080P"));
        MapsKt__MapsKt.hashMapOf(TuplesKt.to("360p", "360P"), TuplesKt.to("480p", "480P"), TuplesKt.to("720p", "720P"), TuplesKt.to("1080p", "1080P"));
        LJFF = MapsKt__MapsKt.hashMapOf(TuplesKt.to("360P", "360p"), TuplesKt.to("480P", "480p"), TuplesKt.to("720P", "720p"), TuplesKt.to("1080P", "1080p"));
        LJI = MapsKt__MapsKt.hashMapOf(TuplesKt.to("默认", 0), TuplesKt.to("240p", 1), TuplesKt.to("360p", 2), TuplesKt.to("480p", 3), TuplesKt.to("sd", 3), TuplesKt.to("540p", 4), TuplesKt.to("720p", 5), TuplesKt.to("hd", 5), TuplesKt.to("720p+", 6), TuplesKt.to("720p+ 50fps", 7), TuplesKt.to("720p+ 60fps", 8), TuplesKt.to("1080p", 9), TuplesKt.to("fhd", 9), TuplesKt.to("1080p+", 10), TuplesKt.to("1080p 50fps", 11), TuplesKt.to("1080p 60fps", 12), TuplesKt.to("1080p 120fps", 13), TuplesKt.to("hdr", 14), TuplesKt.to("2k", 15), TuplesKt.to("2k 50fps", 16), TuplesKt.to("2k 60fps", 17), TuplesKt.to("2k 120fps", 18), TuplesKt.to("4k", 19), TuplesKt.to("uhd", 20), TuplesKt.to("4k 50fps", 21), TuplesKt.to("4k 60fps", 22), TuplesKt.to("4k 120fps", 23));
    }

    public static String LJ(String str) {
        String str2;
        if (str == null || (str2 = LJ.get(str)) == null) {
            return "";
        }
        return str2;
    }

    public static boolean LJFF(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            return aweme.isCopyRightLongVideo();
        }
        return false;
    }

    public static void LIZ(final QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str;
        String str2;
        String aid;
        int iIntValue;
        int i;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct;
        LVideoBriefStruct lVideoBriefStruct3;
        AlbumInfoStruct albumInfoStruct2;
        List<Integer> list;
        Integer num;
        LVideoBriefStruct lVideoBriefStruct4;
        AlbumInfoStruct albumInfoStruct3;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (str = episodeInfoStructNew.episodeId) != null && LIZ.get(str) == null) {
            LongVideoApi longVideoApi = LongVideoApi.LIZ;
            LongVideoApi.Api apiLIZ = LongVideoApi.LIZ();
            Aweme aweme2 = landscapeFeedItem.getAweme();
            if (aweme2 == null || (lVideoBriefStruct4 = aweme2.lvideoBrief) == null || (albumInfoStruct3 = lVideoBriefStruct4.albumInfo) == null || (str2 = albumInfoStruct3.albumId) == null) {
                str2 = "";
            }
            Aweme aweme3 = landscapeFeedItem.getAweme();
            if (aweme3 == null || (aid = aweme3.getAid()) == null) {
                aid = "";
            }
            Aweme aweme4 = landscapeFeedItem.getAweme();
            if (aweme4 != null && (lVideoBriefStruct3 = aweme4.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct3.albumInfo) != null && (list = albumInfoStruct2.typeList) != null && (num = list.get(0)) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Aweme aweme5 = landscapeFeedItem.getAweme();
            if (aweme5 != null && (lVideoBriefStruct2 = aweme5.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct2.albumInfo) != null) {
                i = albumInfoStruct.label;
            } else {
                i = 0;
            }
            apiLIZ.fetchCastUiConfig(str2, str, aid, iIntValue, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS91S1000000_40(str, 3), 55), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(431), 55));
            LIZLLL(landscapeFeedItem.getAweme(), new InterfaceC2265091DeS() { // from class: X.14Au
                @Override // X.InterfaceC2265091DeS
                public final void LIZ(PlayInfo playInfo) {
                    int iIntValue2;
                    Intrinsics.checkNotNullParameter(playInfo, "playInfo");
                    List<ResolutionInfo> resolutionInfoList = playInfo.getResolutionInfoList();
                    if (resolutionInfoList != null) {
                        for (ResolutionInfo resolutionInfo : resolutionInfoList) {
                            if (!TextUtils.isEmpty(resolutionInfo.getShowResolution())) {
                                Integer videoHeight = resolutionInfo.getVideoHeight();
                                int iIntValue3 = 0;
                                if (videoHeight != null) {
                                    iIntValue2 = videoHeight.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                Integer videoWidth = resolutionInfo.getVideoWidth();
                                if (videoWidth != null) {
                                    iIntValue3 = videoWidth.intValue();
                                }
                                int i2 = iIntValue2 * iIntValue3;
                                if (CastUtils.LJII < i2) {
                                    CastUtils.LJII = i2;
                                }
                            }
                        }
                    }
                }

                @Override // X.InterfaceC2265091DeS
                public final void onError(String errorMsg) {
                    LandscapeFeedItem landscapeFeedItem2;
                    Video video;
                    String requestId;
                    int i2;
                    PlayTokenAuth drmTokenAuth;
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    LruCache<String, String> lruCache = CastUtils.LIZ;
                    QModel qModel2 = qModel;
                    String playAuthToken = null;
                    if ((qModel2 instanceof LandscapeFeedItem) && (landscapeFeedItem2 = (LandscapeFeedItem) qModel2) != null) {
                        Aweme aweme6 = landscapeFeedItem2.getAweme();
                        if (aweme6 != null) {
                            video = aweme6.getVideo();
                        } else {
                            video = null;
                        }
                        Aweme aweme7 = landscapeFeedItem2.getAweme();
                        if (aweme7 != null) {
                            requestId = aweme7.getRequestId();
                        } else {
                            requestId = null;
                        }
                        if (video != null && (drmTokenAuth = video.getDrmTokenAuth()) != null) {
                            playAuthToken = drmTokenAuth.getPlayAuthToken();
                        }
                        if (CastUtils.LJFF(landscapeFeedItem2)) {
                            i2 = 108;
                        } else {
                            i2 = 101;
                        }
                        CastUtils.LIZJ(video, requestId, playAuthToken, i2, new InterfaceC20264314As() { // from class: X.14At
                            @Override // X.InterfaceC20264314As
                            public final void onFailed(int i3, String msg) {
                                Intrinsics.checkNotNullParameter(msg, "msg");
                            }

                            @Override // X.InterfaceC20264314As
                            public final void LIZ(VideoModel model) {
                                int valueInt;
                                Intrinsics.checkNotNullParameter(model, "model");
                                List<VideoInfo> videoInfoList = model.getVideoInfoList();
                                if (videoInfoList != null) {
                                    for (VideoInfo videoInfo : videoInfoList) {
                                        LruCache<String, String> lruCache2 = CastUtils.LIZ;
                                        if (!TextUtils.isEmpty(CastUtils.LJ(videoInfo.getValueStr(7))) && CastUtils.LJII < (valueInt = videoInfo.getValueInt(1) * videoInfo.getValueInt(2))) {
                                            CastUtils.LJII = valueInt;
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    public static String LIZIZ(Aweme aweme) {
        String videoModelStrDirectly;
        String aid;
        String videoModelStrDirectly2;
        String strOptString;
        Video video;
        DashVideoInfo dashVideoInfo;
        Video video2;
        Video video3;
        DashVideoInfo dashVideoInfo2;
        String videoId;
        Video video4;
        String aid2 = null;
        if (aweme != null && (video4 = aweme.getVideo()) != null) {
            videoModelStrDirectly = video4.getVideoModelStrDirectly();
        } else {
            videoModelStrDirectly = null;
        }
        if (videoModelStrDirectly == null) {
            if (aweme != null && (video3 = aweme.getVideo()) != null && (dashVideoInfo2 = video3.getDashVideoInfo()) != null && (videoId = dashVideoInfo2.getVideoId()) != null) {
                return videoId;
            }
            if (aweme != null) {
                aid2 = aweme.getAid();
            }
            if (aid2 == null) {
                return "";
            }
            return aid2;
        }
        try {
            if (aweme != null && (video2 = aweme.getVideo()) != null) {
                videoModelStrDirectly2 = video2.getVideoModelStrDirectly();
            } else {
                videoModelStrDirectly2 = null;
            }
            Intrinsics.checkNotNull(videoModelStrDirectly2);
            strOptString = new JSONObject(videoModelStrDirectly2).optString("video_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.cas.ut.cas5", "glonviid", "java/lang/Exception", ProfileManager.VERSION);
            if (aweme != null && (aid = aweme.getAid()) != null) {
                return aid;
            }
        }
        if (strOptString == null) {
            if (aweme != null && (video = aweme.getVideo()) != null && (dashVideoInfo = video.getDashVideoInfo()) != null) {
                strOptString = dashVideoInfo.getVideoId();
            } else {
                strOptString = null;
            }
            if (strOptString == null) {
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                if (aid2 == null) {
                    return "";
                }
                return aid2;
            }
        }
        return strOptString;
    }

    public static void LJI(LandscapeActivityVM activityViewModel, boolean z) {
        String videoId;
        Intrinsics.checkNotNullParameter(activityViewModel, "activityViewModel");
        if (SVCastIconShowExperiment.LIZ() && !z) {
            return;
        }
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        ICastSourceUIDepend castingDepend = castSourceUIManager.getCastingDepend();
        if (castingDepend != null) {
            videoId = castingDepend.getVideoId();
        } else {
            videoId = null;
        }
        String value = activityViewModel.m4.getValue();
        if (TextUtils.isEmpty(value) && castSourceUIManager.isCasting() && !Intrinsics.areEqual(videoId, value)) {
            activityViewModel.m4.setValue(videoId);
        }
    }

    public static void LIZLLL(Aweme aweme, InterfaceC2265091DeS callBack) {
        String jSONString;
        String aid;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        arrayList.add(LIZIZ(aweme));
        if (aweme != null && (aid = aweme.getAid()) != null) {
            arrayList2.add(aid);
            linkedHashMap.put(LIZIZ(aweme), aid);
        }
        String jSONString2 = FormatExtensionKtKt.toJSONString(arrayList);
        String jSONString3 = FormatExtensionKtKt.toJSONString(arrayList2);
        LVLandscapeCastApi.Api api = (LVLandscapeCastApi.Api) LVLandscapeCastApi.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(api, "<get-feedApi>(...)");
        if (!linkedHashMap.isEmpty()) {
            jSONString = FormatExtensionKtKt.toJSONString(linkedHashMap);
        } else {
            jSONString = "";
        }
        api.getVideoInfoList(jSONString2, jSONString3, jSONString).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS520S0200000_48(aweme, callBack, 72), 55), new AConsumerS127S0100000_40((Function1) AFLambdaS383S0000000_25.get$arr$(432), 55));
    }

    public static void LIZJ(Video video, String str, final String str2, int i, final InterfaceC20264314As callBack) {
        String videoId;
        VideoModel videoModel;
        int iOptInt;
        JSONObject jsonInfo;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        final StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestId=");
        sb2.append(str);
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(",videoId=");
        if (video != null) {
            videoId = video.getVideoId();
        } else {
            videoId = null;
        }
        sb3.append(videoId);
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(",sceneId=");
        sb4.append(i);
        sb.append(StringBuilderCache.release(sb4));
        sb.append(",class=CastUtil");
        if (video == null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("视频为空:video is null, detail info = ");
            sb5.append((Object) sb);
            callBack.onFailed(-300006, StringBuilderCache.release(sb5));
            return;
        }
        if (str2 == null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("获取视频token为空:playAuthToken=null, detail info = ");
            sb6.append((Object) sb);
            callBack.onFailed(-300007, StringBuilderCache.release(sb6));
            return;
        }
        if (CastSettingsManager.LIZIZ().optBoolean("cast_long_video_url_cache", false) && (videoModel = LIZJ.get(str2)) != null) {
            try {
                jsonInfo = videoModel.getJsonInfo();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.cas.ut.cas5", "chcaexp1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (jsonInfo != null && (jSONArrayOptJSONArray = jsonInfo.optJSONArray("PlayInfoList")) != null && (jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, 0)) != null) {
                iOptInt = jSONObject.optInt("UrlExpire");
            } else {
                iOptInt = 0;
            }
            if (iOptInt - LIZLLL > System.currentTimeMillis() / 1000) {
                callBack.LIZ(videoModel);
                return;
            }
        }
        try {
            byte[] bArrDecode = Base64.decode(str2, 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            String str3 = "https://open.bytedanceapi.com?" + new JSONObject(new String(bArrDecode, Charsets.UTF_8)).optString("GetPlayInfoToken");
            if (str3 != null) {
                VideoInfoFetcher videoInfoFetcher = new VideoInfoFetcher(ApplicationHolder.getApplication(), null, "long_video");
                videoInfoFetcher.setListener(new VideoInfoFetcher.FetcherListener() { // from class: X.14Ar
                    @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
                    public final void onLog(String str4) {
                        StringBuilder sb7 = sb;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("onLog message = ");
                        sb8.append(str4);
                        sb7.append(StringBuilderCache.release(sb8));
                    }

                    @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
                    public final void onRetry(Error error) {
                        Integer numValueOf;
                        StringBuilder sb7 = sb;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("onRetry errorcode = $");
                        String str4 = null;
                        if (error != null) {
                            numValueOf = Integer.valueOf(error.code);
                        } else {
                            numValueOf = null;
                        }
                        sb8.append(numValueOf);
                        sb8.append(",msg=");
                        if (error != null) {
                            str4 = error.description;
                        }
                        sb8.append(str4);
                        sb8.append(',');
                        sb7.append(StringBuilderCache.release(sb8));
                    }

                    @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
                    public final void onStatusException(int i2, String str4) {
                        StringBuilder sb7 = sb;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("onStatusException,status=");
                        sb8.append(i2);
                        sb7.append(StringBuilderCache.release(sb8));
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append(",message=");
                        sb9.append(str4);
                        sb7.append(StringBuilderCache.release(sb9));
                    }

                    @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
                    public final void onCompletion(VideoModel videoModel2, Error error) {
                        Integer numValueOf;
                        if (videoModel2 != null) {
                            callBack.LIZ(videoModel2);
                            if (CastSettingsManager.LIZIZ().optBoolean("cast_long_video_url_cache", true)) {
                                CastUtils.LIZJ.put(str2, videoModel2);
                                return;
                            }
                            return;
                        }
                        InterfaceC20264314As interfaceC20264314As = callBack;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("返回的model为空:code=");
                        String str4 = null;
                        if (error != null) {
                            numValueOf = Integer.valueOf(error.code);
                        } else {
                            numValueOf = null;
                        }
                        sb7.append(numValueOf);
                        sb7.append(",msg=");
                        if (error != null) {
                            str4 = error.description;
                        }
                        sb7.append(str4);
                        sb7.append(", detail info = ");
                        sb7.append((Object) sb);
                        interfaceC20264314As.onFailed(-300009, StringBuilderCache.release(sb7));
                    }
                });
                videoInfoFetcher.fetchInfo(str3, null, 2);
                return;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lon.lan.cas.ut.cas5", "geapiur", "java/lang/Throwable", ProfileManager.VERSION);
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("api url为空:playAuthToken=");
        sb7.append(str2);
        sb7.append(", detail info = ");
        sb7.append((Object) sb);
        callBack.onFailed(-300014, StringBuilderCache.release(sb7));
    }
}
