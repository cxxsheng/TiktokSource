package com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils;

import X.C03RD;
import X.C03RG;
import X.C03RK;
import X.C03WY;
import X.C03WZ;
import X.C385001Uv;
import X.C8214032r;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.experiment.FeatureSequenceReportConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class InteractiveFeatureHelper implements C03RG, C03RD {
    public static int b;
    public static Aweme d;
    public static long f;
    public static long g;
    public static long h;
    public static final InteractiveFeatureHelper a = new InteractiveFeatureHelper();
    public static final boolean c = FeatureSequenceReportConfig.LIZ();
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(454));
    public static final InteractiveFeatureHelper$featureSequenceMap$1 i = new InteractiveFeatureHelper$featureSequenceMap$1(((Number) FeatureSequenceReportConfig.LIZJ.getValue()).intValue());
    public static final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(455));

    @Override // X.C03RD
    public final boolean LJIL() {
        return false;
    }

    public static String LJII(Object... options) {
        Intrinsics.checkNotNullParameter(options, "options");
        for (Object obj : options) {
            if (obj != null && StringUtilsKt.isNonNullOrEmpty(obj.toString())) {
                return obj.toString();
            }
        }
        return "";
    }

    @Override // X.C03RG
    public final void LIZ(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (d == null) {
            d = aweme;
        }
        if (c) {
            Aweme aweme2 = d;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(aid, aweme.getAid())) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                f = jCurrentTimeMillis;
                h = jCurrentTimeMillis;
            }
        }
    }

    @Override // X.C03RG
    public final void LIZIZ(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (c) {
            Aweme aweme2 = d;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(aid, aweme.getAid())) {
                g += System.currentTimeMillis() - f;
                f = System.currentTimeMillis();
            }
        }
    }

    @Override // X.C03RG
    public final void LIZLLL(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (c) {
            Aweme aweme2 = d;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(aid, aweme.getAid())) {
                f = System.currentTimeMillis();
            }
        }
    }

    public static int LJI(Aweme aweme) {
        int size;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getVideo() != null) {
            Video video = aweme.getVideo();
            Intrinsics.checkNotNull(video);
            if (video.getDuration() != 0) {
                Video video2 = aweme.getVideo();
                Intrinsics.checkNotNull(video2);
                return video2.getDuration();
            }
        }
        Integer num = aweme.duration;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            if (num.intValue() > 0) {
                Integer num2 = aweme.duration;
                Intrinsics.checkNotNull(num2);
                return num2.intValue();
            }
        }
        if (aweme.isLive()) {
            return -1;
        }
        if (aweme.isMultiImage()) {
            List<ImageUrlStruct> list = aweme.images;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            return size * 1000;
        }
        return -2;
    }

    public static JSONArray LJFF(Consumer consumer) throws JSONException {
        boolean z;
        Map linkedHashMap;
        String aid;
        String aid2;
        boolean z2;
        InteractiveFeatureHelper$featureSequenceMap$1 interactiveFeatureHelper$featureSequenceMap$1 = i;
        if (interactiveFeatureHelper$featureSequenceMap$1.isEmpty()) {
            return null;
        }
        boolean z3 = false;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "feed_client_extra_throw_exception", "com/ss/android/ugc/aweme/feed/experiment/FeedReqClientExtraException", "default") > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            linkedHashMap = new ConcurrentHashMap();
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        Collection<C03WY> collectionValues = interactiveFeatureHelper$featureSequenceMap$1.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C03WY c03wy : collectionValues) {
            String str = c03wy.LIZ;
            Aweme aweme = d;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            if (!TextUtils.equals(str, aid2)) {
                String str2 = c03wy.LIZ;
                Intrinsics.checkNotNull(c03wy);
                JSONObject jSONObject = new JSONObject();
                Set set = (Set) FeatureSequenceReportConfig.LIZLLL.getValue();
                if (!set.isEmpty()) {
                    for (Map.Entry entry : ((Map) j.getValue()).entrySet()) {
                        if (set.contains(entry.getKey())) {
                            Object objInvoke = ((Function1) entry.getValue()).invoke(c03wy);
                            if (objInvoke != null && (!(objInvoke instanceof String) || ((CharSequence) objInvoke).length() > 0)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                jSONObject.put((String) entry.getKey(), objInvoke);
                            }
                        }
                    }
                }
                linkedHashMap.put(str2, jSONObject);
                consumer.accept(c03wy);
            }
        }
        if (((Number) FeatureSequenceReportConfig.LIZIZ.getValue()).intValue() == 2) {
            InteractiveFeatureHelper$featureSequenceMap$1 interactiveFeatureHelper$featureSequenceMap$12 = i;
            Aweme aweme2 = d;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            Object obj = interactiveFeatureHelper$featureSequenceMap$12.get((Object) aid);
            interactiveFeatureHelper$featureSequenceMap$12.clear();
            Aweme aweme3 = d;
            if (aweme3 != null) {
                Intrinsics.checkNotNull(aweme3);
                String aid3 = aweme3.getAid();
                if (aid3 == null || aid3.length() == 0) {
                    z3 = true;
                }
                if (!z3 && obj != null) {
                    Aweme aweme4 = d;
                    Intrinsics.checkNotNull(aweme4);
                    String aid4 = aweme4.getAid();
                    Intrinsics.checkNotNull(aid4);
                    interactiveFeatureHelper$featureSequenceMap$12.put(aid4, obj);
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                arrayList.add(linkedHashMap2);
            }
            return new JSONArray((Collection) arrayList);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.sta1.ut.int67", "feaseqtstr", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.C03RG
    public final void LJ(Aweme aweme) {
        String aid;
        String strOptString;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (c && (aid = aweme.getAid()) != null && aid.length() != 0) {
            Aweme aweme2 = d;
            if (aweme2 != null) {
                InteractiveFeatureHelper$featureSequenceMap$1 interactiveFeatureHelper$featureSequenceMap$1 = i;
                Intrinsics.checkNotNull(aweme2);
                C03WY c03wy = (C03WY) interactiveFeatureHelper$featureSequenceMap$1.get((Object) aweme2.getAid());
                if (c03wy == null) {
                    c03wy = new C03WY("", 0L, 0L, 0L, 0, 0, "", MapsKt__MapsKt.emptyMap(), 0, "", "");
                    Aweme aweme3 = d;
                    Intrinsics.checkNotNull(aweme3);
                    String strValueOf = String.valueOf(aweme3.getAid());
                    Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                    c03wy.LIZ = strValueOf;
                    c03wy.LJIILLIIL(h);
                    Intrinsics.checkNotNull(d);
                    c03wy.LJIJI(LJI(r0));
                    Aweme aweme4 = d;
                    Intrinsics.checkNotNull(aweme4);
                    JSONObject extraInfoJson = aweme4.getExtraInfoJson();
                    String strLJII = "";
                    if (extraInfoJson == null || (strOptString = extraInfoJson.optString("score_infos")) == null) {
                        strOptString = "";
                    }
                    c03wy.LJIILL(strOptString);
                    Aweme aweme5 = d;
                    Intrinsics.checkNotNull(aweme5);
                    c03wy.LJIIZILJ(aweme5.getAwemeType());
                    c03wy.LJIIL(0);
                    Aweme aweme6 = d;
                    Intrinsics.checkNotNull(aweme6);
                    Aweme aweme7 = d;
                    Intrinsics.checkNotNull(aweme7);
                    c03wy.LJIIJ(LJII(aweme6.authorUserId, aweme7.getAuthorUid()));
                    Aweme aweme8 = d;
                    Intrinsics.checkNotNull(aweme8);
                    if (aweme8.getMusic() != null) {
                        Aweme aweme9 = d;
                        Intrinsics.checkNotNull(aweme9);
                        Music music = aweme9.getMusic();
                        Intrinsics.checkNotNull(music);
                        Aweme aweme10 = d;
                        Intrinsics.checkNotNull(aweme10);
                        Music music2 = aweme10.getMusic();
                        Intrinsics.checkNotNull(music2);
                        strLJII = LJII(music.getMid(), Long.valueOf(music2.getId()));
                    }
                    c03wy.LJIILIIL(strLJII);
                }
                Aweme aweme11 = d;
                if (aweme11 != null) {
                    Intrinsics.checkNotNull(aweme11);
                    if (StringUtilsKt.isNonNullOrEmpty(aweme11.getAid())) {
                        Aweme aweme12 = d;
                        Intrinsics.checkNotNull(aweme12);
                        String aid2 = aweme12.getAid();
                        Intrinsics.checkNotNull(aid2);
                        interactiveFeatureHelper$featureSequenceMap$1.put(aid2, c03wy);
                    }
                }
                if (f > 0) {
                    g += System.currentTimeMillis() - f;
                }
                c03wy.LJIILJJIL(c03wy.LIZLLL() + g);
                c03wy.LJIJ(c03wy.LJII() | b);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (((Set) FeatureSequenceReportConfig.LIZLLL.getValue()).contains("custom")) {
                    Iterator it = ((List) e.getValue()).iterator();
                    while (it.hasNext()) {
                        Map<Object, Object> mapLIZ = ((C03WZ) it.next()).LIZ(d);
                        if (mapLIZ != null) {
                            linkedHashMap.putAll(mapLIZ);
                        }
                    }
                }
                c03wy.LJIIJJI(linkedHashMap);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            f = jCurrentTimeMillis;
            h = jCurrentTimeMillis;
            g = 0L;
            b = 0;
            d = aweme;
        }
    }

    @Override // X.C03RG
    public final void LIZJ(Aweme aweme, FeedPlayProgressParam feedPlayProgressParam) {
        C8214032r.LIZ(aweme, feedPlayProgressParam);
    }

    @Override // X.C03RD
    public void onMiscEvent(String str, JSONObject jSONObject) {
        C03RK.onMiscEvent(this, str, jSONObject);
    }

    @Override // X.C03RD
    public final boolean LJJLIIIIJ(String event, JSONObject jSONObject) {
        String strOptString;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!c || jSONObject == null || (strOptString = jSONObject.optString("group_id")) == null || !StringExtKt.isNotNullOrEmpty(strOptString)) {
            return false;
        }
        return true;
    }

    public final void LJIIIIZZ(int i2, String str) {
        Aweme aweme = d;
        if (aweme != null) {
            Intrinsics.checkNotNull(aweme);
            if (!TextUtils.equals(aweme.getAid(), str)) {
                C03WY c03wy = (C03WY) i.get((Object) str);
                if (c03wy != null) {
                    c03wy.LJIJ(i2 | c03wy.LJII());
                    return;
                }
                return;
            }
        }
        b = i2 | b;
    }

    @Override // X.C03RD
    public final void onEventV3(String event, JSONObject jSONObject) {
        String strOptString;
        Intrinsics.checkNotNullParameter(event, "event");
        if (c && event.length() != 0 && jSONObject != null && (strOptString = jSONObject.optString("group_id")) != null && strOptString.length() != 0) {
            if (TextUtils.equals(event, "enter_personal_detail")) {
                Object objOpt = jSONObject.opt("enter_method");
                if (Intrinsics.areEqual("click_head", objOpt) || Intrinsics.areEqual("click_name", objOpt) || Intrinsics.areEqual("slide_left", objOpt) || Intrinsics.areEqual("video_at", objOpt)) {
                    LJIIIIZZ(32, strOptString);
                }
            }
            Integer num = (Integer) ((Map) FeatureSequenceReportConfig.LJ.getValue()).get(event);
            if (num != null) {
                a.LJIIIIZZ(num.intValue(), strOptString);
            }
        }
    }

    @Override // X.C03RD
    public void onEvent(String str, String str2, String str3, long j2, long j3, String str4) {
        C03RK.onEvent(this, str, str2, str3, j2, j3, str4);
    }
}
