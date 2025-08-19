package com.ss.android.ugc.aweme.playable.feed.service;

import X.C21419218lH;
import X.InterfaceC21538919Ay;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.canvas.KryptonVideoPlayerService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableVideoServiceImpl;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVidItemListener;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PlayableVideoServiceImpl implements IPlayableVideoService {
    public static volatile PlayableVideoServiceImpl LIZ;

    public static PlayableVideoServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (PlayableVideoServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PlayableVideoServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableVideoService
    public final Class<?> LIZ() {
        return KryptonVideoPlayerService.class;
    }

    public static IPlayableVideoService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayableVideoService.class, false);
        if (serviceFromMap != null) {
            return (IPlayableVideoService) serviceFromMap;
        }
        return LJFF();
    }

    public static void LJII(String str) {
        if (str == null) {
            str = "";
        }
        Logger.d("Lynx_PreloadVideo", str);
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableVideoService
    public final void LIZLLL(JSONObject jSONObject) {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("vid", "");
            String strOptString2 = jSONObject.optString("key", "");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("vid取消预加载 vid=");
                sb.append(strOptString);
                LJII(StringBuilderCache.release(sb));
                TTVideoEngine.cancelPreloadTaskByVideoId(strOptString);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("url取消预加载 key=");
            sb2.append(strOptString2);
            LJII(StringBuilderCache.release(sb2));
            TTVideoEngine.cancelPreloadTask(strOptString2);
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableVideoService
    public final void LIZIZ(Map<String, String> map, JSONObject jSONObject) {
        boolean z;
        String str;
        Resolution resolution;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("vid", "");
            String strOptString2 = jSONObject.optString("play_auth_token", "");
            int iOptInt = jSONObject.optInt("resolution", 4);
            int iOptInt2 = jSONObject.optInt("size", 300);
            String strOptString3 = jSONObject.optString("url", "");
            String strOptString4 = jSONObject.optString("key", "");
            boolean zOptBoolean = jSONObject.optBoolean("use_video_model");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Intrinsics.checkNotNull(strOptString2);
                if (strOptString2.length() > 0) {
                    if (zOptBoolean) {
                        if (iOptInt2 > 0) {
                            JSONObject jSONObject2 = null;
                            if (map != null && map.containsKey(strOptString)) {
                                str = map.get(strOptString);
                            } else {
                                str = null;
                            }
                            String str2 = str;
                            if (str2 != null && str2.length() != 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("VideoModel开始预加载 vid=");
                                sb.append(strOptString);
                                LJII(StringBuilderCache.release(sb));
                                if (iOptInt != 1) {
                                    if (iOptInt != 2) {
                                        if (iOptInt != 3) {
                                            if (iOptInt == 4 || iOptInt != 5) {
                                                resolution = Resolution.SuperHigh;
                                            } else {
                                                resolution = Resolution.ExtremelyHigh;
                                            }
                                        } else {
                                            resolution = Resolution.H_High;
                                        }
                                    } else {
                                        resolution = Resolution.High;
                                    }
                                } else {
                                    resolution = Resolution.Standard;
                                }
                                try {
                                    VideoModel videoModel = new VideoModel();
                                    LJII("开始解析json数据转为videoModel");
                                    String str3 = str;
                                    if (str3 != null) {
                                        jSONObject2 = new JSONObject(str3);
                                    }
                                    videoModel.initWithJson(jSONObject2);
                                    LJII("=== 结束解析json数据转为videoModel");
                                    PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(videoModel, resolution, iOptInt2 * 1024, false);
                                    preloaderVideoModelItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.14KL
                                        @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                                        public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                                            Integer numValueOf;
                                            String str4;
                                            String str5;
                                            if (preLoaderItemCallBackInfo == null) {
                                                return;
                                            }
                                            String str6 = null;
                                            if (preLoaderItemCallBackInfo.getKey() == 2) {
                                                DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = preLoaderItemCallBackInfo.preloadDataInfo;
                                                PlayableVideoServiceImpl playableVideoServiceImpl = this.LIZ;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("VideoModel预加载成功 vid=");
                                                if (dataLoaderTaskProgressInfo != null) {
                                                    str4 = dataLoaderTaskProgressInfo.mVideoId;
                                                } else {
                                                    str4 = null;
                                                }
                                                sb2.append(str4);
                                                sb2.append("\n_key=");
                                                if (dataLoaderTaskProgressInfo != null) {
                                                    str5 = dataLoaderTaskProgressInfo.mKey;
                                                } else {
                                                    str5 = null;
                                                }
                                                sb2.append(str5);
                                                String strRelease = StringBuilderCache.release(sb2);
                                                playableVideoServiceImpl.getClass();
                                                PlayableVideoServiceImpl.LJII(strRelease);
                                            }
                                            if (preLoaderItemCallBackInfo.getKey() == 3) {
                                                Error error = preLoaderItemCallBackInfo.preloadError;
                                                PlayableVideoServiceImpl playableVideoServiceImpl2 = this.LIZ;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("VideoModel预加载失败 code=");
                                                if (error != null) {
                                                    numValueOf = Integer.valueOf(error.code);
                                                } else {
                                                    numValueOf = null;
                                                }
                                                sb3.append(numValueOf);
                                                sb3.append(" msg=");
                                                if (error != null) {
                                                    str6 = error.description;
                                                }
                                                sb3.append(str6);
                                                String strRelease2 = StringBuilderCache.release(sb3);
                                                playableVideoServiceImpl2.getClass();
                                                PlayableVideoServiceImpl.LJII(strRelease2);
                                            }
                                        }
                                    });
                                    TTVideoEngine.addTask(preloaderVideoModelItem);
                                    return;
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.se.pla132", "previvimod", "org/json/JSONException", ProfileManager.VERSION);
                                    e.toString();
                                    return;
                                }
                            }
                            LJI(iOptInt2, iOptInt, strOptString, strOptString2);
                            return;
                        }
                        return;
                    }
                    LJI(iOptInt2, iOptInt, strOptString, strOptString2);
                    return;
                }
            }
            Intrinsics.checkNotNull(strOptString3);
            if (strOptString3.length() > 0) {
                Intrinsics.checkNotNull(strOptString4);
                if (strOptString4.length() > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("url开始预加载 key=");
                    sb2.append(strOptString4);
                    LJII(StringBuilderCache.release(sb2));
                    PreloaderURLItem preloaderURLItem = new PreloaderURLItem(strOptString4, (String) null, iOptInt2 * 1024, new String[]{strOptString3});
                    preloaderURLItem.setPriorityLevel(0);
                    preloaderURLItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.14KJ
                        @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                        public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                            String str4;
                            if (preLoaderItemCallBackInfo != null) {
                                Integer numValueOf = null;
                                if (preLoaderItemCallBackInfo.getKey() == 2) {
                                    DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = preLoaderItemCallBackInfo.preloadDataInfo;
                                    PlayableVideoServiceImpl playableVideoServiceImpl = this.LIZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("url预加载成功 key=");
                                    if (dataLoaderTaskProgressInfo != null) {
                                        str4 = dataLoaderTaskProgressInfo.mKey;
                                    } else {
                                        str4 = null;
                                    }
                                    sb3.append(str4);
                                    String strRelease = StringBuilderCache.release(sb3);
                                    playableVideoServiceImpl.getClass();
                                    PlayableVideoServiceImpl.LJII(strRelease);
                                }
                                if (preLoaderItemCallBackInfo.getKey() == 3) {
                                    PlayableVideoServiceImpl playableVideoServiceImpl2 = this.LIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("url预加载失败 code=");
                                    Error error = preLoaderItemCallBackInfo.preloadError;
                                    if (error != null) {
                                        numValueOf = Integer.valueOf(error.code);
                                    }
                                    sb4.append(numValueOf);
                                    String strRelease2 = StringBuilderCache.release(sb4);
                                    playableVideoServiceImpl2.getClass();
                                    PlayableVideoServiceImpl.LJII(strRelease2);
                                }
                            }
                        }
                    });
                    TTVideoEngine.addTask(preloaderURLItem);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.playable.feed.service.IPlayableVideoService
    public final C21419218lH LIZJ(Context context, Map map, InterfaceC21538919Ay interfaceC21538919Ay) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C21419218lH(context, map, interfaceC21538919Ay);
    }

    public final void LJI(int i, int i2, String str, String str2) {
        final String strUtf8;
        Resolution resolution;
        if (i <= 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vid开始预加载 vid=");
        sb.append(str);
        LJII(StringBuilderCache.release(sb));
        ByteString byteStringDecodeBase64 = ByteString.Companion.decodeBase64(str2);
        if (byteStringDecodeBase64 != null) {
            strUtf8 = byteStringDecodeBase64.utf8();
        } else {
            strUtf8 = null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4 || i2 != 5) {
                        resolution = Resolution.SuperHigh;
                    } else {
                        resolution = Resolution.ExtremelyHigh;
                    }
                } else {
                    resolution = Resolution.H_High;
                }
            } else {
                resolution = Resolution.High;
            }
        } else {
            resolution = Resolution.Standard;
        }
        PreloaderVidItem preloaderVidItem = new PreloaderVidItem(str, resolution, 1024 * i, false);
        preloaderVidItem.mDashEnable = false;
        preloaderVidItem.mHttpsEnable = false;
        preloaderVidItem.mBoeEnable = false;
        preloaderVidItem.mPriorityLevel = 0;
        preloaderVidItem.mApiVersion = 2;
        preloaderVidItem.mListener = new PreloaderVidItemListener() { // from class: X.0IPN
            @Override // com.ss.ttvideoengine.PreloaderVidItemListener
            public final String authString(String str3, int i3) {
                return "";
            }

            @Override // com.ss.ttvideoengine.PreloaderVidItemListener
            public final void onUsingUrlInfos(List<VideoInfo> list) {
            }

            @Override // com.ss.ttvideoengine.PreloaderVidItemListener
            public final String apiString(Map<String, String> map, String str3, int i3) {
                if (i3 == 2) {
                    String str4 = String.format("https://open.bytedanceapi.com/?%s", strUtf8);
                    Intrinsics.checkNotNullExpressionValue(str4, "toString(...)");
                    return str4;
                }
                return "";
            }
        };
        preloaderVidItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.14KK
            @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
            public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                Integer numValueOf;
                String str3;
                String str4;
                if (preLoaderItemCallBackInfo == null) {
                    return;
                }
                String str5 = null;
                if (preLoaderItemCallBackInfo.getKey() == 2) {
                    DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = preLoaderItemCallBackInfo.preloadDataInfo;
                    PlayableVideoServiceImpl playableVideoServiceImpl = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("vid预加载成功 vid=");
                    if (dataLoaderTaskProgressInfo != null) {
                        str3 = dataLoaderTaskProgressInfo.mVideoId;
                    } else {
                        str3 = null;
                    }
                    sb2.append(str3);
                    sb2.append("\n_key=");
                    if (dataLoaderTaskProgressInfo != null) {
                        str4 = dataLoaderTaskProgressInfo.mKey;
                    } else {
                        str4 = null;
                    }
                    sb2.append(str4);
                    String strRelease = StringBuilderCache.release(sb2);
                    playableVideoServiceImpl.getClass();
                    PlayableVideoServiceImpl.LJII(strRelease);
                }
                if (preLoaderItemCallBackInfo.getKey() == 3) {
                    Error error = preLoaderItemCallBackInfo.preloadError;
                    PlayableVideoServiceImpl playableVideoServiceImpl2 = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("vid预加载失败 code=");
                    if (error != null) {
                        numValueOf = Integer.valueOf(error.code);
                    } else {
                        numValueOf = null;
                    }
                    sb3.append(numValueOf);
                    sb3.append(" msg=");
                    if (error != null) {
                        str5 = error.description;
                    }
                    sb3.append(str5);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    playableVideoServiceImpl2.getClass();
                    PlayableVideoServiceImpl.LJII(strRelease2);
                }
            }
        });
        TTVideoEngine.addTask(preloaderVidItem);
    }
}
