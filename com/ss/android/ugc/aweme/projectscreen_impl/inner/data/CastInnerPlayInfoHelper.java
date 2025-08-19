package com.ss.android.ugc.aweme.projectscreen_impl.inner.data;

import X.C20123913hq;
import X.C2264761Ddv;
import X.C2264801Ddz;
import X.C2264821De1;
import X.C2264881De7;
import X.C2264901De9;
import X.C2264931DeC;
import X.InterfaceC2265001DeJ;
import Y.AConsumerS135S0100000_48;
import android.text.TextUtils;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.projectscreen_api.util.CastExtensionKt;
import com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.net.CastApi;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS20S0401000_48;
import kotlin.jvm.internal.ALambdaS92S0201000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastInnerPlayInfoHelper {
    public static final List<PlayInfo> LIZ = new ArrayList();
    public static String LIZIZ;
    public static int LIZJ;

    public static void LIZJ(int i) {
        List<Aweme> list;
        LIZJ = 0;
        if (Intrinsics.areEqual(C2264801Ddz.LJIIIZ.getValue(), Boolean.TRUE)) {
            list = CastInnerDataHelper.LIZLLL;
        } else {
            list = CastInnerDataHelper.LIZJ;
        }
        synchronized (list) {
            LIZLLL(i, 0, list);
        }
    }

    public static void LIZ(int i) {
        List<Aweme> list;
        if (Intrinsics.areEqual(C2264801Ddz.LJIIIZ.getValue(), Boolean.TRUE)) {
            list = CastInnerDataHelper.LIZLLL;
        } else {
            list = CastInnerDataHelper.LIZJ;
        }
        synchronized (list) {
            Iterator<Aweme> it = list.iterator();
            int i2 = 0;
            while (true) {
                if (it.hasNext()) {
                    Aweme next = it.next();
                    if (LIZIZ != null && Intrinsics.areEqual(C2264821De1.LIZLLL(next), LIZIZ)) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 <= list.size() - 1) {
                LIZLLL(i, 2, list.subList(i2 + 1, list.size()));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.CharSequence, java.lang.String] */
    public static void LIZIZ(Aweme aweme, int i, InterfaceC2265001DeJ callBack) {
        String jSONString;
        String aid;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (aweme == null) {
            callBack.onFailed(-300003, "aweme数据为空");
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LIZLLL = C2264821De1.LIZLLL(aweme);
        objectRef.element = LIZLLL;
        if (!TextUtils.isEmpty(LIZLLL) && objectRef.element != 0) {
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                callBack.onFailed(-300005, "groupId为空");
                return;
            }
            List<PlayInfo> list = LIZ;
            Object obj = null;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((PlayInfo) next).getVideoId(), objectRef.element)) {
                        obj = next;
                        break;
                    }
                }
                PlayInfo playInfo = (PlayInfo) obj;
                if (playInfo != null) {
                    callBack.LIZ(playInfo);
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
            if (!linkedHashMap2.isEmpty()) {
                jSONString = FormatExtensionKtKt.toJSONString(linkedHashMap2);
            } else {
                jSONString = "";
            }
            apiLIZ.getVideoInfoList(jSONString2, jSONString3, jSONString).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS20S0401000_48(objectRef, (Ref.ObjectRef<String>) aweme, (Aweme) i, (int) callBack, (InterfaceC2265001DeJ) linkedHashMap, (Map<String, Aweme>) 2), 88), new AConsumerS135S0100000_48((Function1) new ALambdaS92S0201000_48(aweme, i, callBack, 9), 88));
            return;
        }
        callBack.onFailed(-300004, "vid为空");
    }

    public static void LIZLLL(final int i, final int i2, List list) {
        String jSONString;
        int i3;
        C2264901De9 value;
        VideoUrlModel playAddr;
        String originUri;
        String aid;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (list != null) {
                Iterator it = list.iterator();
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
                        Video video = aweme.getVideo();
                        if (video != null && (playAddr = video.getPlayAddr()) != null && (originUri = playAddr.getOriginUri()) != null && (aid = aweme.getAid()) != null) {
                            arrayList.add(originUri);
                            arrayList2.add(aid);
                            linkedHashMap2.put(originUri, aweme);
                        }
                    }
                    LIZIZ = C2264821De1.LIZLLL(aweme);
                    arrayList.size();
                }
            }
            String jSONString2 = FormatExtensionKtKt.toJSONString(arrayList);
            String jSONString3 = FormatExtensionKtKt.toJSONString(arrayList2);
            List<? extends JSONObject> listLIZIZ = CastDataHelper.LIZIZ(arrayList2);
            if (!((ArrayList) listLIZIZ).isEmpty()) {
                CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
                C2264931DeC<C2264901De9> c2264931DeC = C2264881De7.LJII;
                if (c2264931DeC != null && (value = c2264931DeC.getValue()) != null) {
                    i3 = value.LJI;
                } else {
                    i3 = 109;
                }
                castSourceUIManager.fetchVideoListDeviceOnly(i3, listLIZIZ);
            }
            CastApi.Api apiLIZ = CastApi.LIZ();
            if (true ^ linkedHashMap.isEmpty()) {
                jSONString = FormatExtensionKtKt.toJSONString(linkedHashMap);
            } else {
                jSONString = "";
            }
            apiLIZ.getVideoInfoList(jSONString2, jSONString3, jSONString).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerPlayInfoHelper$requestCastVideoList$disposable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) throws JSONException {
                    List<String> listLIZIZ2;
                    List<ResolutionInfo> resolutionInfoList;
                    String str2 = str;
                    Intrinsics.checkNotNull(str2);
                    Map<String, Aweme> map = linkedHashMap2;
                    int i4 = i;
                    int i5 = i2;
                    JSONArray jSONArrayOptJSONArray = new JSONObject(str2).optJSONArray("cast_screen_info");
                    if (jSONArrayOptJSONArray != null && (listLIZIZ2 = CastExtensionKt.LIZIZ(jSONArrayOptJSONArray)) != null && !listLIZIZ2.isEmpty()) {
                        CastInnerPlayInfoHelper.LIZJ = 2;
                        ArrayList arrayList3 = new ArrayList();
                        if (listLIZIZ2 != null) {
                            Iterator<String> it2 = listLIZIZ2.iterator();
                            while (it2.hasNext()) {
                                PlayInfo playInfoLJ = CastDataHelper.LJ(i4, it2.next(), map);
                                if (!TextUtils.isEmpty(playInfoLJ.getVideoId()) && (resolutionInfoList = playInfoLJ.getResolutionInfoList()) != null && !resolutionInfoList.isEmpty()) {
                                    arrayList3.add(playInfoLJ);
                                }
                            }
                        }
                        ((ArrayList) CastInnerPlayInfoHelper.LIZ).addAll(arrayList3);
                        ICastSourceImpl castSourceImpl = CastSourceUIManager.INSTANCE.getCastSourceImpl();
                        if (castSourceImpl != null) {
                            castSourceImpl.updatePlayList(arrayList3, i5);
                        }
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("error_code", -300011);
                        jSONObject.put("error_msg", "投屏信息list为空");
                        jSONObject.put("video_info", str2);
                        C2264761Ddv.LIZLLL(jSONObject);
                    }
                    return Unit.INSTANCE;
                }
            }, 88), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 88));
        }
    }
}
