package com.ss.android.ugc.aweme.playlet.history;

import X.C1398200mNb;
import X.C1444660naX;
import X.C1697520uAN;
import X.C197301121g;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.exp.PlayletInnerFpsOptExperiment;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.exp.InsertPlayletHistoryOptimizeExp;
import com.ss.android.ugc.aweme.playlet.history.PlayletProgressHistoryManager;
import com.ss.android.ugc.aweme.playlet.history.exp.PlayletEnableUseHistoryExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS84S1000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes28.dex */
public final class PlayletProgressHistoryManager {
    public static SharedPrefHelper LIZIZ;
    public static SharedPreferences.Editor LIZLLL;
    public static final PlayletProgressHistoryManager LIZ = new PlayletProgressHistoryManager();
    public static final ConcurrentHashMap<String, Long> LIZJ = new ConcurrentHashMap<>();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS297S0000000_1.get$arr$(771));

    public static void LIZ(Context context) {
        if (LIZIZ == null) {
            LIZIZ = SharedPrefHelper.LIZJ(context, "PlayletProgressHistory");
        }
    }

    public static Map LIZJ(Context context) {
        String string;
        Map linkedHashMap;
        SharedPreferences sharedPreferences;
        LIZ(context);
        SharedPrefHelper sharedPrefHelper = LIZIZ;
        if (sharedPrefHelper != null && (sharedPreferences = sharedPrefHelper.LIZ) != null) {
            string = sharedPreferences.getString("PlayletProgressHistory", "{}");
        } else {
            string = null;
        }
        try {
            linkedHashMap = (Map) C1444660naX.LIZIZ.fromJson(string, new TypeToken<Map<String, List<C1697520uAN>>>() { // from class: X.0uAO
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.hi.pla30", "gwathis", "java/lang/Exception", ProfileManager.VERSION);
            linkedHashMap = new LinkedHashMap();
        }
        if (linkedHashMap == null) {
            return new LinkedHashMap();
        }
        return linkedHashMap;
    }

    public static List LIZIZ(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str) && PlayletEnableUseHistoryExp.LIZ()) {
            LIZ(context);
            return (List) LIZJ(context).get(str);
        }
        return null;
    }

    public static void LJFF(long j, String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (AccountProxyService.get().userService().getCurUserId() == null || !PlayletEnableUseHistoryExp.LIZ()) {
            return;
        }
        LIZJ.put(aid, Long.valueOf(j));
    }

    public final void LJ(final Context context, final Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        if (curUserId != null && !TextUtils.isEmpty(curUserId) && PlayletEnableUseHistoryExp.LIZ() && aweme != null && context != null) {
            try {
                if (aweme.isSeriesAweme()) {
                    try {
                        if (PlayletInnerFpsOptExperiment.LIZIZ().LJFF()) {
                            Lazy lazy = LJ;
                            if (((Handler) lazy.getValue()) != null) {
                                Handler handler = (Handler) lazy.getValue();
                                if (handler != null) {
                                    handler.post(new Runnable() { // from class: X.0uAM
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            long jIntValue;
                                            String str;
                                            PlayletProgressHistoryManager playletProgressHistoryManager = PlayletProgressHistoryManager.LIZ;
                                            Context context2 = context;
                                            String aid = aweme.getAid();
                                            if (aid == null) {
                                                aid = "";
                                            }
                                            String seriesId = aweme.getSeriesId();
                                            Intrinsics.checkNotNullExpressionValue(seriesId, "getSeriesId(...)");
                                            Integer num = aweme.duration;
                                            if (num != null) {
                                                jIntValue = num.intValue();
                                            } else {
                                                jIntValue = 0;
                                            }
                                            Aweme aweme2 = aweme;
                                            SeriesStructV2 seriesStructV2 = aweme2.seriesInfo;
                                            if (seriesStructV2 != null) {
                                                str = seriesStructV2.desc;
                                            } else {
                                                str = null;
                                            }
                                            PlayletProgressHistoryManager.LIZLLL(jIntValue, context2, Long.valueOf(aweme2.getSeriesCurrentEpisode()), aid, seriesId, str);
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                        }
                        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS558S0200000_33(context, aweme, 88));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.hi.pla30", "inswat5his", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.hi.pla30", "inswat5his", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZLLL(long j, Context context, Long l, String str, String str2, String str3) {
        long jLongValue;
        Map mapLIZJ;
        int iLIZ;
        List list;
        String str4;
        SharedPreferences.Editor editorPutString;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorPutString2;
        SharedPreferences sharedPreferences2;
        SharedPreferences sharedPreferences3;
        String string;
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        if (curUserId == null) {
            return;
        }
        ConcurrentHashMap<String, Long> concurrentHashMap = LIZJ;
        if (!concurrentHashMap.containsKey(str)) {
            return;
        }
        Long l2 = concurrentHashMap.get(str);
        if (l2 != null) {
            jLongValue = l2.longValue();
            if (jLongValue > 99) {
                jLongValue = 0;
            }
        } else {
            jLongValue = 0;
        }
        concurrentHashMap.remove(str);
        LIZ(context);
        String str5 = "";
        if (((Boolean) InsertPlayletHistoryOptimizeExp.LIZ.getValue()).booleanValue()) {
            LIZ(context);
            SharedPrefHelper sharedPrefHelper = LIZIZ;
            if (sharedPrefHelper != null && (sharedPreferences3 = sharedPrefHelper.LIZ) != null && (string = sharedPreferences3.getString("PlayletProgressHistory", "{}")) != null) {
                str5 = string;
            }
            try {
                mapLIZJ = (Map) C1444660naX.LIZIZ.fromJson(str5, new TypeToken<Map<String, List<C1697520uAN>>>() { // from class: X.0uAP
                }.getType());
                if (mapLIZJ == null) {
                    mapLIZJ = new LinkedHashMap();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.hi.pla30", "convertHistoryStr2History", "java/lang/Exception", ProfileManager.VERSION);
                mapLIZJ = new LinkedHashMap();
            }
        } else {
            mapLIZJ = LIZJ(context);
        }
        List list2 = (List) mapLIZJ.get(str2);
        SharedPreferences.Editor editorEdit = null;
        if (!CollectionUtils.isEmpty(list2) && list2 != null) {
            C1697520uAN c1697520uAN = null;
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1697520uAN c1697520uAN2 = (C1697520uAN) obj;
                if (TextUtils.equals(c1697520uAN2.LIZ, str)) {
                    c1697520uAN = new C1697520uAN(c1697520uAN2.LIZJ, c1697520uAN2.LIZLLL, c1697520uAN2.LJI, c1697520uAN2.LIZ, c1697520uAN2.LIZIZ, c1697520uAN2.LJ, c1697520uAN2.LJFF);
                }
                i = i2;
            }
            if (c1697520uAN != null) {
                c1697520uAN.LIZJ = jLongValue;
                C197301121g.LIZIZ(list2, new ALambdaS84S1000000_33(str, 2));
                list2.add(0, c1697520uAN);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insertHistory 更新选集");
                sb.append(c1697520uAN.LJI);
                sb.append(" 进度");
                sb.append(c1697520uAN.LIZJ);
                sb.append(" aid:");
                sb.append(str);
                StringBuilderCache.release(sb);
            } else {
                list2.add(0, new C1697520uAN(jLongValue, j, l, str, str2, str3, curUserId));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("insertHistory 新增选集");
                sb2.append(l);
                sb2.append(" 进度");
                sb2.append(jLongValue);
                sb2.append(" aid:");
                sb2.append(str);
                StringBuilderCache.release(sb2);
            }
            mapLIZJ.put(str2, list2);
        } else {
            mapLIZJ.put(str2, CollectionsKt__CollectionsKt.mutableListOf(new C1697520uAN(jLongValue, j, l, str, str2, str3, curUserId)));
            int size = mapLIZJ.size();
            if (size > C1398200mNb.LIZ().LIZ() && (iLIZ = size - C1398200mNb.LIZ().LIZ()) > 0) {
                Set setKeySet = mapLIZJ.keySet();
                if (setKeySet != null) {
                    list = CollectionsKt___CollectionsKt.toList(setKeySet);
                } else {
                    list = null;
                }
                int i3 = 0;
                do {
                    if (list != null) {
                        str4 = (String) CollectionsKt___CollectionsKt.first(list);
                    } else {
                        str4 = null;
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        TypeIntrinsics.asMutableMap(mapLIZJ).remove(str4);
                    }
                    i3++;
                } while (i3 < iLIZ);
            }
        }
        if (((Boolean) InsertPlayletHistoryOptimizeExp.LIZ.getValue()).booleanValue()) {
            if (LIZLLL == null) {
                SharedPrefHelper sharedPrefHelper2 = LIZIZ;
                if (sharedPrefHelper2 != null && (sharedPreferences2 = sharedPrefHelper2.LIZ) != null) {
                    editorEdit = sharedPreferences2.edit();
                }
                LIZLLL = editorEdit;
            }
            SharedPreferences.Editor editor = LIZLLL;
            if (editor != null && (editorPutString2 = editor.putString("PlayletProgressHistory", str5)) != null) {
                editorPutString2.commit();
                return;
            }
            return;
        }
        Gson gson = C1444660naX.LIZIZ;
        String json = GsonProtectorUtils.toJson(gson, mapLIZJ);
        if (LIZLLL == null) {
            SharedPrefHelper sharedPrefHelper3 = LIZIZ;
            if (sharedPrefHelper3 != null && (sharedPreferences = sharedPrefHelper3.LIZ) != null) {
                editorEdit = sharedPreferences.edit();
            }
            LIZLLL = editorEdit;
        }
        SharedPreferences.Editor editor2 = LIZLLL;
        if (editor2 != null && (editorPutString = editor2.putString("PlayletProgressHistory", json)) != null) {
            editorPutString.commit();
        }
        GsonProtectorUtils.toJson(gson, mapLIZJ);
    }
}
