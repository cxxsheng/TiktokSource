package com.ss.android.ugc.aweme.search.detail;

import X.AbstractC1023460cdB;
import X.C0YD0;
import X.C0YDE;
import X.C0YEG;
import X.C0YEH;
import X.C0YOB;
import X.C0YZ9;
import X.C0YZD;
import X.C873180Y7d;
import X.C876030YIc;
import X.C881140Yaj;
import X.C895830YyQ;
import X.C895960Yyd;
import X.InterfaceC2188361Adz;
import X.InterfaceC2195991AqI;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGoodsInnerVideoExperiment;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchSimpleVideoView;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchJumpDetailTools {
    public static final SearchJumpDetailTools LIZ = new SearchJumpDetailTools();

    public static Integer LJ(C0YD0 c0yd0) {
        if (c0yd0 == null) {
            return null;
        }
        Integer num = c0yd0.LJII;
        if (num != null) {
            C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(num.intValue());
            if (c0yd0LIZIZ == null) {
                if (c0yd0 == null) {
                    return null;
                }
            } else {
                return Integer.valueOf(c0yd0LIZIZ.LJIIL);
            }
        }
        return Integer.valueOf(c0yd0.LJIIL);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0368 A[PHI: r1
      0x0368: PHI (r1v6 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r1v5 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r1v11 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r1v11 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:172:0x02e3, B:174:0x02ea, B:175:0x02ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0375 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0YDG LIZJ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData r18) {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.detail.SearchJumpDetailTools.LIZJ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData):X.0YDG");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(X.C0YDG r18) {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.detail.SearchJumpDetailTools.LJII(X.0YDG):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:322:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData r19) {
        /*
            Method dump skipped, instructions count: 1289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.detail.SearchJumpDetailTools.LJI(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(50:0|2|(49:4|(0)(1:8)|9|(2:13|(1:15)(1:36))|16|(3:18|(3:20|(4:23|(1:227)(3:222|27|(1:229)(3:224|31|230))|225|21)|220)|37)(1:38)|39|(1:41)(1:76)|42|(1:(1:48)(1:75))|49|(1:51)(1:74)|52|(1:54)(1:73)|55|(3:57|(8:60|(1:62)|63|(1:67)|68|(1:234)(2:71|232)|72|58)|231)|77|(1:81)|82|(1:106)(1:86)|87|(3:89|(1:95)|96)|97|(1:105)(1:100)|101|(1:103)|104|218|107|(1:109)|110|(1:114)|115|(2:119|(1:121))(1:217)|122|(1:(1:143)(1:216))(5:126|(1:139)|140|(2:142|143)|216)|144|(1:(4:209|(1:213)|(1:151)|152))(2:148|(2:(0)|152))|153|(1:158)|159|(1:161)(1:207)|162|(1:206)(1:166)|167|(1:175)|176|(12:180|(1:182)|183|(1:205)(1:187)|188|(1:192)|(1:194)|195|(1:197)|198|(1:202)|203)|204)(1:32)|33|(2:9|(3:11|13|(0)(0))(0))(0)|16|(0)(0)|39|(0)(0)|42|(1:(0)(0))(0)|49|(0)(0)|52|(0)(0)|55|(0)|77|(2:79|81)(0)|82|(2:84|106)(0)|87|(0)|97|(1:105)(0)|101|(0)|104|218|107|(0)|110|(2:112|114)|115|(0)(0)|122|(2:124|(0)(0))(0)|144|(2:146|(0))(0)|153|(2:156|158)|159|(0)(0)|162|(2:164|206)(0)|167|(4:169|171|173|175)|176|(5:178|180|(0)|183|(10:185|205|188|(2:190|192)|(0)|195|(0)|198|(2:200|202)|203)(0))|204) */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01d8, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01d9, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r12, "c.s.a.u.aw.sea.de.sea320", "bup", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("logExtra: ");
        r1.append(r12);
        X.C1181120gjT.LIZJ("SearchJumpDetailTools", com.bytedance.memoryx.StringBuilderCache.release(r1), null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b8 A[Catch: Exception -> 0x01d8, TryCatch #0 {Exception -> 0x01d8, blocks: (B:107:0x01ad, B:109:0x01b8, B:110:0x01bb, B:112:0x01c3, B:114:0x01c9, B:115:0x01cc), top: B:218:0x01ad }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084 A[PHI: r9 r10
      0x0084: PHI (r9v2 X.0YD0) = (r9v1 X.0YD0), (r9v7 X.0YD0) binds: [B:34:0x0081, B:14:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r10v1 java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>) = 
      (r10v0 java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>)
      (r10v5 java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>)
     binds: [B:34:0x0081, B:14:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0YDE LIZ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData r15, android.view.View r16) {
        /*
            Method dump skipped, instructions count: 889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.detail.SearchJumpDetailTools.LIZ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData, android.view.View):X.0YDE");
    }

    public static void LJFF(List list, Map map, boolean z) throws JSONException {
        String str;
        FeedEventCardClientData feedEventCardClientData;
        List<Aweme> awemeList;
        Object obj;
        int i = 0;
        if (list != null) {
            int i2 = 0;
            for (Object obj2 : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((Aweme) obj2).getAwemeType() == 156 && !z) {
                    return;
                } else {
                    i2 = i3;
                }
            }
        }
        if (list != null) {
            for (Object obj3 : list) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj3;
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                if (feedEventCardInfo != null && (str = feedEventCardInfo.feData) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("rank", i);
                        jSONObject2.put("aweme_id", aweme.getAid());
                        jSONObject2.put("enter_from", "general_search");
                        jSONObject2.put("sub_enter_from", "general_search_inner");
                        JSONObject jSONObjectPut = null;
                        if (map != null && (obj = map.get("search_params")) != null) {
                            jSONObjectPut = jSONObject2.put("search_params", obj);
                        }
                        jSONObject.put("logExtraDict", jSONObjectPut);
                        FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
                        if (feedEventCardInfo2 != null) {
                            feedEventCardInfo2.feData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                        String strOptString = jSONObject.optString("cache_key");
                        FeedEventCardInfo feedEventCardInfo3 = aweme.feedEventCardInfo;
                        if (feedEventCardInfo3 != null && (feedEventCardClientData = feedEventCardInfo3.clientData) != null && (awemeList = feedEventCardClientData.getAwemeList()) != null) {
                            HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
                            Intrinsics.checkNotNull(strOptString);
                            hunterDataManager.relateAwemesForKey(awemeList, strOptString);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sea378", "rel7huawe", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                i = i4;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    public static C0YEH LIZLLL(String str, JSONObject jSONObject, C0YD0 c0yd0) {
        DynamicPatch dynamicPatch;
        ?? ids;
        String strLJJJJIZL;
        DynamicPatch dynamicPatch2;
        FragmentActivity fragmentActivity;
        C0YOB c0yob;
        DynamicPatch dynamicPatch3;
        List<Aweme> awemeList;
        DynamicPatch dynamicPatch4;
        DynamicPatch dynamicPatch5;
        if (str != null) {
            int iIntValue = 0;
            List<Aweme> awemeList2 = null;
            awemeList = null;
            List<Aweme> awemeList3 = null;
            awemeList = null;
            List<Aweme> awemeList4 = null;
            AbstractC1023460cdB<?, ?> abstractC1023460cdB = null;
            awemeList = null;
            List<Aweme> awemeList5 = null;
            awemeList2 = null;
            switch (str.hashCode()) {
                case -956734768:
                    if (str.equals("general_horizontal_live")) {
                        if (c0yd0 != null && (dynamicPatch = c0yd0.LIZ) != null) {
                            awemeList2 = dynamicPatch.getAwemeList();
                        }
                        return new C895830YyQ(awemeList2, jSONObject);
                    }
                    break;
                case -602412325:
                    if (str.equals("commerce")) {
                        if (((Boolean) SearchGoodsInnerVideoExperiment.LIZ.getValue()).booleanValue()) {
                            if (c0yd0 != null && (dynamicPatch3 = c0yd0.LIZ) != null && (awemeList = dynamicPatch3.getAwemeList()) != null) {
                                ids = new ArrayList();
                                Iterator it = awemeList.iterator();
                                while (it.hasNext()) {
                                    String groupId = ((Aweme) it.next()).getGroupId();
                                    if (groupId != null) {
                                        ids.add(groupId);
                                    }
                                }
                            } else {
                                ids = CollectionsKt__CollectionsKt.emptyList();
                            }
                            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                            if ((currentActivity instanceof SearchResultActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (c0yob = ((C873180Y7d) ViewModelProviders.of(fragmentActivity).get(C873180Y7d.class)).a) != null) {
                                strLJJJJIZL = c0yob.LJJJJIZL();
                            } else {
                                strLJJJJIZL = null;
                            }
                            if (c0yd0 != null && (dynamicPatch2 = c0yd0.LIZ) != null) {
                                awemeList5 = dynamicPatch2.getAwemeList();
                            }
                            Intrinsics.checkNotNullParameter(ids, "ids");
                            StringBuilder sb = new StringBuilder();
                            int size = ids.size();
                            Iterator it2 = ids.iterator();
                            while (it2.hasNext()) {
                                int i = iIntValue + 1;
                                sb.append((String) it2.next());
                                if (iIntValue != size - 1) {
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                iIntValue = i;
                            }
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            return new C895960Yyd(string, strLJJJJIZL, jSONObject, awemeList5);
                        }
                        return new C0YEG(jSONObject);
                    }
                    break;
                case -80148248:
                    if (str.equals("general")) {
                        Integer numLJ = LJ(c0yd0);
                        if (c0yd0 != null) {
                            abstractC1023460cdB = c0yd0.LJIIJ;
                        }
                        if (numLJ != null) {
                            iIntValue = numLJ.intValue();
                        }
                        return new C0YZ9(jSONObject, abstractC1023460cdB, iIntValue);
                    }
                    break;
                case 116079:
                    if (str.equals("url")) {
                        if (c0yd0 != null && (dynamicPatch4 = c0yd0.LIZ) != null) {
                            awemeList4 = dynamicPatch4.getAwemeList();
                        }
                        return new C881140Yaj(awemeList4, jSONObject);
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        return new C0YEG(jSONObject);
                    }
                    break;
                case 1216225589:
                    if (str.equals("user_profile")) {
                        if (c0yd0 != null && (dynamicPatch5 = c0yd0.LIZ) != null) {
                            awemeList3 = dynamicPatch5.getAwemeList();
                        }
                        return new C0YZD(awemeList3, jSONObject);
                    }
                    break;
            }
        }
        return new C0YEG(jSONObject);
    }

    public static void LJIIIIZZ(Context context, String str, InterfaceC2195991AqI dspExtCallable, InterfaceC2188361Adz dspListLoader, DspParam dspParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dspExtCallable, "dspExtCallable");
        Intrinsics.checkNotNullParameter(dspListLoader, "dspListLoader");
        Intrinsics.checkNotNullParameter(dspParam, "dspParam");
        IDspHelper.DefaultImpls.openDspPlayPage$default(DspHelper.LJIIJ(), context, str, dspExtCallable, dspListLoader, dspParam, false, 32, null);
    }

    public static C0YDE LIZIZ(SearchJumpDetailTools searchJumpDetailTools, C0YOB c0yob, int i, SearchSimpleVideoView searchSimpleVideoView, String str, List list) {
        List<SearchMixFeed> items;
        Object orNull;
        Object orNull2;
        searchJumpDetailTools.getClass();
        ArrayList arrayList = new ArrayList();
        if (c0yob != null) {
            items = c0yob.getItems();
        } else {
            items = null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            if (items != null && (orNull2 = CollectionsKt___CollectionsKt.getOrNull(items, i2)) != null) {
                arrayList2.clear();
                arrayList2.add(orNull2);
                List<Aweme> listLJJZZI = C0YOB.LJJZZI(arrayList2);
                if (listLJJZZI != null) {
                    Iterator it = ((ArrayList) listLJJZZI).iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                    }
                }
            }
        }
        int size = arrayList.size();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        } else if (items != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(items, i)) != null) {
            arrayList2.clear();
            arrayList2.add(orNull);
            List<Aweme> listLJJZZI2 = C0YOB.LJJZZI(arrayList2);
            if (listLJJZZI2 != null) {
                Iterator it3 = ((ArrayList) listLJJZZI2).iterator();
                while (it3.hasNext()) {
                    arrayList.add(it3.next());
                }
            }
        }
        C0YDE c0yde = new C0YDE();
        c0yde.LIZ = searchSimpleVideoView;
        c0yde.LJFF = str;
        c0yde.LIZLLL = arrayList;
        c0yde.LJ = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(size, arrayList.size() - 1), 0);
        c0yde.LJII = new ArrayList();
        return c0yde;
    }
}
