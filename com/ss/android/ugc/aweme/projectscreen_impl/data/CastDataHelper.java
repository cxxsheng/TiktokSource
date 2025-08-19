package com.ss.android.ugc.aweme.projectscreen_impl.data;

import X.C094F;
import X.C20123913hq;
import X.C2264761Ddv;
import X.C2264881De7;
import X.C2264901De9;
import X.C2264931DeC;
import X.InterfaceC2265001DeJ;
import Y.ACallableS18S1000000_42;
import Y.AConsumerS135S0100000_48;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.PlayState;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.util.CastExtensionKt;
import com.ss.android.ugc.aweme.projectscreen_api.util.CastUrlUtils;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerPlayInfoHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.net.CastApi;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.vivo.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS144S0101000_48;
import kotlin.jvm.internal.ALambdaS20S0401000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS92S0201000_48;
import kotlin.jvm.internal.ALambdaS97S1000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastDataHelper {
    public static final ICastService LIZ;
    public static final C094F LIZIZ;
    public static List<PlayInfo> LIZJ;
    public static final LRUCache<String, PlayInfo> LIZLLL;
    public static final List<PlayInfo> LJ;
    public static String LJFF;
    public static int LJI;
    public static boolean LJII;
    public static final HashMap<String, String> LJIIIIZZ;
    public static final HashMap<String, Integer> LJIIIZ;

    public static void LIZ() {
        LIZJ.clear();
        ((ArrayList) LJ).clear();
        LJI = 0;
        LJII = false;
    }

    public static void LJIIIIZZ() {
        String originUri;
        C2264901De9 value;
        Aweme aweme;
        Video video;
        VideoUrlModel playAddr;
        C2264901De9 value2;
        Aweme aweme2;
        Aweme aweme3;
        C2264901De9 value3;
        C2264931DeC<String> c2264931DeC = C2264881De7.LJIIL;
        ArrayList arrayList = null;
        if (c2264931DeC == null || (originUri = c2264931DeC.getValue()) == null) {
            C2264931DeC<C2264901De9> c2264931DeC2 = C2264881De7.LJII;
            if (c2264931DeC2 != null && (value = c2264931DeC2.getValue()) != null && (aweme = value.LIZ) != null && (video = aweme.getVideo()) != null && (playAddr = video.getPlayAddr()) != null) {
                originUri = playAddr.getOriginUri();
            } else {
                originUri = null;
            }
        }
        C2264931DeC<C2264901De9> c2264931DeC3 = C2264881De7.LJII;
        if (c2264931DeC3 != null && (value2 = c2264931DeC3.getValue()) != null && (aweme2 = value2.LIZ) != null && aweme2.isCopyRightLongVideo()) {
            int i = C20123913hq.LIZ;
            if (c2264931DeC3 != null && (value3 = c2264931DeC3.getValue()) != null) {
                aweme3 = value3.LIZ;
            } else {
                aweme3 = null;
            }
            Intrinsics.checkNotNull(aweme3);
            originUri = C20123913hq.LIZ(aweme3);
        }
        if (originUri == null) {
            return;
        }
        List<PlayInfo> list = LIZJ;
        if (list != null) {
            int i2 = 0;
            int i3 = -1;
            for (PlayInfo playInfo : list) {
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(playInfo.getVideoId(), originUri)) {
                    i3 = i2;
                }
                i2 = i4;
            }
            if (i3 != -1) {
                List<PlayInfo> list2 = LIZJ;
                if (list2 != null) {
                    arrayList = new ArrayList();
                    int i5 = 0;
                    for (PlayInfo playInfo2 : list2) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (i5 <= i3) {
                            arrayList.add(playInfo2);
                        }
                        i5 = i6;
                    }
                }
                if (TypeIntrinsics.isMutableList(arrayList) && arrayList != null) {
                    arrayList.addAll(LJ);
                    LIZJ = arrayList;
                    return;
                }
                return;
            }
        }
        LIZJ = LJ;
    }

    static {
        ICastService.Companion companion = ICastService.LIZ;
        LIZ = companion.getInstance();
        LIZIZ = companion.getInstance().getViewModel();
        LIZJ = new ArrayList();
        LIZLLL = new LRUCache<>(50);
        LJ = new ArrayList();
        LJFF = "";
        LJIIIIZZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("360p", "标清 360P"), TuplesKt.to("480p", "标清 480P"), TuplesKt.to("540p", "标清 540P"), TuplesKt.to("720p", "高清 720P"), TuplesKt.to("1080p", "高清 1080P"), TuplesKt.to("2k", "超清 2K"), TuplesKt.to("4k", "超清 4K"), TuplesKt.to("uhd", "超清 4K"), TuplesKt.to("fhd", "高清 1080P"), TuplesKt.to("hd", "高清 720P"), TuplesKt.to("sd", "标清 480P"));
        LJIIIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("默认", 0), TuplesKt.to("240p", 1), TuplesKt.to("360p", 2), TuplesKt.to("480p", 3), TuplesKt.to("sd", 3), TuplesKt.to("540p", 4), TuplesKt.to("720p", 5), TuplesKt.to("hd", 5), TuplesKt.to("720p+", 6), TuplesKt.to("720p+ 50fps", 7), TuplesKt.to("720p+ 60fps", 8), TuplesKt.to("1080p", 9), TuplesKt.to("fhd", 9), TuplesKt.to("1080p+", 10), TuplesKt.to("1080p 50fps", 11), TuplesKt.to("1080p 60fps", 12), TuplesKt.to("1080p 120fps", 13), TuplesKt.to("hdr", 14), TuplesKt.to("2k", 15), TuplesKt.to("2k 50fps", 16), TuplesKt.to("2k 60fps", 17), TuplesKt.to("2k 120fps", 18), TuplesKt.to("4k", 19), TuplesKt.to("uhd", 20), TuplesKt.to("4k 50fps", 21), TuplesKt.to("4k 60fps", 22), TuplesKt.to("4k 120fps", 23));
    }

    public static List LIZIZ(List groupIdList) {
        Intrinsics.checkNotNullParameter(groupIdList, "groupIdList");
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = groupIdList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("item_id", str);
                jSONObject.put("item_type", 2);
                arrayList.add(jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro20.dat.cas4", "gfetxsonlli", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return arrayList;
    }

    public static void LJI(String str) {
        if (str != null && !LJFF.equals(str)) {
            Observable.fromCallable(new ACallableS18S1000000_42(str, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS97S1000000_48(str, 2), 86), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(505), 86));
        }
    }

    public static void LIZJ(Aweme aweme, InterfaceC2265001DeJ callBack) {
        String jSONString;
        String aid;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        arrayList.add(C20123913hq.LIZ(aweme));
        if (aweme != null && (aid = aweme.getAid()) != null) {
            arrayList2.add(aid);
            linkedHashMap.put(C20123913hq.LIZ(aweme), aid);
        }
        String jSONString2 = FormatExtensionKtKt.toJSONString(arrayList);
        String jSONString3 = FormatExtensionKtKt.toJSONString(arrayList2);
        CastApi.Api apiLIZ = CastApi.LIZ();
        if (!linkedHashMap.isEmpty()) {
            jSONString = FormatExtensionKtKt.toJSONString(linkedHashMap);
        } else {
            jSONString = "";
        }
        apiLIZ.getVideoInfoList(jSONString2, jSONString3, jSONString).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(aweme, callBack, 104), 86), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(BuildConfig.VERSION_CODE), 86));
    }

    public static void LJIIIZ(int i, List videoIDList) {
        String jSONString;
        int i2;
        C2264901De9 value;
        VideoUrlModel playAddr;
        String originUri;
        String aid;
        String strLIZ;
        VideoUrlModel playAddr2;
        Intrinsics.checkNotNullParameter(videoIDList, "videoIDList");
        if (videoIDList.isEmpty()) {
            return;
        }
        if ((!LIZJ.isEmpty()) && (!videoIDList.isEmpty())) {
            String videoId = ((PlayInfo) CollectionsKt___CollectionsKt.last((List) LIZJ)).getVideoId();
            Video video = ((Aweme) CollectionsKt___CollectionsKt.last(videoIDList)).getVideo();
            if (video == null || (playAddr2 = video.getPlayAddr()) == null || (strLIZ = playAddr2.getOriginUri()) == null) {
                int i3 = C20123913hq.LIZ;
                strLIZ = C20123913hq.LIZ((Aweme) CollectionsKt___CollectionsKt.last(videoIDList));
            }
            if (Intrinsics.areEqual(videoId, strLIZ)) {
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = videoIDList.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (aweme.isCopyRightLongVideo()) {
                String aid2 = aweme.getAid();
                if (aid2 != null) {
                    arrayList.add(C20123913hq.LIZ(aweme));
                    arrayList2.add(aid2);
                    linkedHashMap2.put(C20123913hq.LIZ(aweme), aweme);
                    linkedHashMap.put(C20123913hq.LIZ(aweme), aid2);
                }
            } else {
                Video video2 = aweme.getVideo();
                if (video2 != null && (playAddr = video2.getPlayAddr()) != null && (originUri = playAddr.getOriginUri()) != null && (aid = aweme.getAid()) != null) {
                    arrayList.add(originUri);
                    arrayList2.add(aid);
                    linkedHashMap2.put(originUri, aweme);
                }
            }
        }
        String jSONString2 = FormatExtensionKtKt.toJSONString(arrayList);
        String jSONString3 = FormatExtensionKtKt.toJSONString(arrayList2);
        List<? extends JSONObject> listLIZIZ = LIZIZ(arrayList2);
        if (!((ArrayList) listLIZIZ).isEmpty()) {
            CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
            C2264931DeC<C2264901De9> c2264931DeC = C2264881De7.LJII;
            if (c2264931DeC != null && (value = c2264931DeC.getValue()) != null) {
                i2 = value.LJI;
            } else {
                i2 = 109;
            }
            castSourceUIManager.fetchVideoListDeviceOnly(i2, listLIZIZ);
        }
        CastApi.Api apiLIZ = CastApi.LIZ();
        if (!linkedHashMap.isEmpty()) {
            jSONString = FormatExtensionKtKt.toJSONString(linkedHashMap);
        } else {
            jSONString = "";
        }
        apiLIZ.getVideoInfoList(jSONString2, jSONString3, jSONString).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS144S0101000_48(linkedHashMap2, (Map<String, Aweme>) i, 6), 86), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(506), 86));
    }

    public static void LJII(final Aweme aweme, final int i, final InterfaceC2265001DeJ callBack) {
        Video video;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            LIZJ(aweme, callBack);
            return;
        }
        CastUrlUtils castUrlUtils = CastUrlUtils.LIZ;
        String requestId = null;
        if (aweme != null) {
            video = aweme.getVideo();
            requestId = aweme.getRequestId();
        } else {
            video = null;
        }
        castUrlUtils.fetchCastUrlFromLocal(i, video, requestId, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper$setDefaultPlayInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                String ratio;
                String str3;
                String aid;
                int duration;
                String str4;
                Video video2;
                String desc;
                Video video3;
                String str5 = str;
                String errorMsg = str2;
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                if (str5 != null && !TextUtils.isEmpty(str5)) {
                    Aweme aweme2 = aweme;
                    boolean z = true;
                    Video video4 = null;
                    if (aweme2 == null || (video3 = aweme2.getVideo()) == null || (ratio = video3.getRatio()) == null || ratio.length() <= 0) {
                        ratio = null;
                    }
                    String str6 = CastDataHelper.LJIIIIZZ.get(ratio);
                    if (str6 == null) {
                        str6 = "默认";
                    }
                    PlayInfo.Companion companion = PlayInfo.LJIJJ;
                    if (ratio == null) {
                        str3 = "默认";
                    } else {
                        str3 = ratio;
                    }
                    PlayInfo playInfoLIZ = PlayInfo.Companion.LIZ(companion, str5, str3, str6, 6);
                    Aweme aweme3 = aweme;
                    String str7 = "";
                    if (aweme3 == null || (aid = aweme3.getAid()) == null) {
                        aid = "";
                    }
                    playInfoLIZ.setVideoId(aid);
                    Aweme aweme4 = aweme;
                    if (aweme4 != null && (desc = aweme4.getDesc()) != null) {
                        str7 = desc;
                    }
                    playInfoLIZ.setTitle(str7);
                    playInfoLIZ.setStartPosition(0L);
                    Aweme aweme5 = aweme;
                    if (aweme5 != null && (video2 = aweme5.getVideo()) != null) {
                        duration = video2.getDuration();
                    } else {
                        duration = 0;
                    }
                    playInfoLIZ.setDuration(duration);
                    if (ratio == null) {
                        str4 = "默认";
                    } else {
                        str4 = ratio;
                    }
                    playInfoLIZ.setTargetResolution(str4);
                    if (ratio == null) {
                        ratio = "默认";
                    }
                    playInfoLIZ.setTargetResolutionText(ratio);
                    if (CastSourceUIManager.INSTANCE.getPlayState() != PlayState.COMPLETE) {
                        z = false;
                    }
                    playInfoLIZ.setAutoPlay(z);
                    playInfoLIZ.setSceneId(i);
                    CastUrlUtils castUrlUtils2 = CastUrlUtils.LIZ;
                    Aweme aweme6 = aweme;
                    if (aweme6 != null) {
                        video4 = aweme6.getVideo();
                    }
                    castUrlUtils2.getClass();
                    int iLIZJ = (int) CastUrlUtils.LIZJ(video4);
                    playInfoLIZ.setUrlExpire(iLIZJ);
                    Iterator<T> it = playInfoLIZ.getResolutionInfoList().iterator();
                    while (it.hasNext()) {
                        ((ResolutionInfo) it.next()).setUrlExpire(iLIZJ);
                    }
                    callBack.LIZ(playInfoLIZ);
                } else {
                    InterfaceC2265001DeJ interfaceC2265001DeJ = callBack;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("视频URL为空, error_msg = ");
                    sb.append(errorMsg);
                    interfaceC2265001DeJ.onFailed(-300002, StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJFF(int i, String response, Map videoMap) {
        List<String> listLIZIZ;
        int i2;
        List<ResolutionInfo> resolutionInfoList;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(videoMap, "videoMap");
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(response).optJSONArray("cast_screen_info");
            if (jSONArrayOptJSONArray != null && (listLIZIZ = CastExtensionKt.LIZIZ(jSONArrayOptJSONArray)) != null && !listLIZIZ.isEmpty()) {
                if (LIZJ.isEmpty()) {
                    i2 = 0;
                } else {
                    i2 = 3;
                }
                LJI = i2;
                ((ArrayList) LJ).clear();
                if (listLIZIZ != null) {
                    Iterator<String> it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        PlayInfo playInfoLJ = LJ(i, it.next(), videoMap);
                        if (!TextUtils.isEmpty(playInfoLJ.getVideoId()) && (resolutionInfoList = playInfoLJ.getResolutionInfoList()) != null && !resolutionInfoList.isEmpty()) {
                            ((ArrayList) LJ).add(playInfoLJ);
                        }
                    }
                }
                LJIIIIZZ();
                int i3 = LJI;
                ICastSourceImpl castSourceImpl = CastSourceUIManager.INSTANCE.getCastSourceImpl();
                if (castSourceImpl != null) {
                    castSourceImpl.updatePlayList(LJ, i3);
                    return;
                }
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", -300011);
            jSONObject.put("error_msg", "投屏信息list为空");
            jSONObject.put("video_info", response);
            C2264761Ddv.LIZLLL(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro20.dat.cas4", "matcasplili", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public static void LIZLLL(Aweme aweme, int i, InterfaceC2265001DeJ callBack) {
        boolean z;
        ?? originUri;
        VideoUrlModel playAddr;
        String jSONString;
        String aid;
        C2264931DeC c2264931DeCLIZLLL;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (ICastInnerService.LIZ.getInstance().LIZ()) {
            CastInnerPlayInfoHelper.LIZIZ(aweme, i, callBack);
            return;
        }
        if (aweme == null) {
            callBack.onFailed(-300003, "aweme数据为空");
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (aweme.isCopyRightLongVideo()) {
            z = true;
        } else {
            z = false;
        }
        PlayInfo playInfo = null;
        if (z) {
            originUri = C20123913hq.LIZ(aweme);
        } else {
            Video video = aweme.getVideo();
            if (video != null && (playAddr = video.getPlayAddr()) != null) {
                originUri = playAddr.getOriginUri();
            } else {
                originUri = 0;
            }
        }
        objectRef.element = originUri;
        if (!TextUtils.isEmpty(originUri) && objectRef.element != 0) {
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                callBack.onFailed(-300005, "groupId为空");
                return;
            }
            C094F c094f = LIZIZ;
            if (c094f != null && (c2264931DeCLIZLLL = c094f.LIZLLL()) != null) {
                c2264931DeCLIZLLL.getValue();
            }
            PlayInfo playInfoLIZIZ = LIZLLL.LIZIZ(objectRef.element);
            if (playInfoLIZIZ != null) {
                callBack.LIZ(playInfoLIZIZ);
                return;
            }
            List<PlayInfo> list = LIZJ;
            if (list != null) {
                Iterator<PlayInfo> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    PlayInfo next = it.next();
                    if (Intrinsics.areEqual(next.getVideoId(), objectRef.element)) {
                        playInfo = next;
                        break;
                    }
                }
                PlayInfo playInfo2 = playInfo;
                if (playInfo2 != null) {
                    callBack.LIZ(playInfo2);
                    return;
                }
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            arrayList.add(objectRef.element);
            arrayList2.add(aid2);
            linkedHashMap.put(objectRef.element, aweme);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (aweme.isCopyRightLongVideo() && (aid = aweme.getAid()) != null) {
                linkedHashMap2.put(objectRef.element, aid);
            }
            String jSONString2 = FormatExtensionKtKt.toJSONString(arrayList);
            String jSONString3 = FormatExtensionKtKt.toJSONString(arrayList2);
            CastApi.Api apiLIZ = CastApi.LIZ();
            if (true ^ linkedHashMap2.isEmpty()) {
                jSONString = FormatExtensionKtKt.toJSONString(linkedHashMap2);
            } else {
                jSONString = "";
            }
            apiLIZ.getVideoInfoList(jSONString2, jSONString3, jSONString).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS20S0401000_48((Map) linkedHashMap, (Map<String, Aweme>) i, (int) callBack, (InterfaceC2265001DeJ) objectRef, (Ref.ObjectRef<String>) aweme, (Aweme) 1), 86), new AConsumerS135S0100000_48((Function1) new ALambdaS92S0201000_48(aweme, i, callBack, 8), 86));
            return;
        }
        callBack.onFailed(-300004, "vid为空");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ott.cast.entity.play.PlayInfo LJ(int r18, java.lang.String r19, java.util.Map r20) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper.LJ(int, java.lang.String, java.util.Map):com.bytedance.ott.cast.entity.play.PlayInfo");
    }
}
