package com.ss.android.ugc.aweme.im.streak.pet.cache;

import X.C1723450uqC;
import X.C1747500vSz;
import X.C1747830vTW;
import X.C1748100vTx;
import X.C1748590vUk;
import X.C1748600vUl;
import X.C1748620vUn;
import X.C1748630vUo;
import X.C1748690vUu;
import X.C1750190vXK;
import X.C348401Gt;
import X.C552550Lf0;
import X.C896503Vo;
import X.C970240bFL;
import X.C970260bFN;
import X.C970830bGI;
import Y.ACallableS30S1200000_34;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS466S0100000_34;
import bolts.Task;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMPetElfPreFetchSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.experiment.IMPetAnrOpt;
import com.ss.android.ugc.aweme.im.streak.pet.net.PetElfAPi;
import com.ss.android.ugc.aweme.im.streak.pet.settings.IMStreakAchieveOpt;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetIgnoreCheckSettings;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS27S1400000_34;
import kotlin.jvm.internal.ALambdaS50S0100100_23;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;

/* loaded from: classes29.dex */
public final class FlameAchieveCache {
    public static final FlameAchieveCache LIZ = new FlameAchieveCache();
    public static final LRUCache<Long, C970830bGI> LIZIZ = new LRUCache<>(10);
    public static final LRUCache<Long, C970830bGI> LIZJ = new LRUCache<>(10);

    public static JsonObject LIZJ(long j) {
        Long lValueOf = Long.valueOf(j);
        IMKevaConfig.Companion.getClass();
        return (JsonObject) GsonUtil.LJII(JsonObject.class, C1750190vXK.LIZ().getPetELfFlameData(String.valueOf(lValueOf)));
    }

    public static C970240bFL LJ(C970260bFN dataContext) {
        Map<String, C970240bFL> mapLIZ;
        Map.Entry entryLIZJ;
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        long conversationShortId = dataContext.LIZ.getConversationShortId();
        IMKevaConfig.Companion.getClass();
        C896503Vo c896503Vo = (C896503Vo) GsonUtil.LJII(C896503Vo.class, C1750190vXK.LIZ().getPetELfFlameData(String.valueOf(conversationShortId)));
        if (c896503Vo != null && (mapLIZ = c896503Vo.LIZ()) != null && (entryLIZJ = IMExtKt.LIZJ(mapLIZ)) != null) {
            return (C970240bFL) entryLIZJ.getValue();
        }
        return null;
    }

    public final void LJI(C970260bFN dataContext) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        C970830bGI c970830bGILJFF = LJFF(this, dataContext.LIZ.getConversationShortId(), dataContext.LIZIZ);
        C1748590vUk c1748590vUk = new C1748590vUk();
        c1748590vUk.LJI = 2;
        LIZIZ(dataContext, c1748590vUk, c970830bGILJFF, "lynx ask to fetch", AFLambdaS392S0000000_34.get$arr$(265));
    }

    public static void LIZ(C970260bFN c970260bFN) throws NumberFormatException {
        Conversation conversation = c970260bFN.LIZ;
        LRUCache<Long, C970830bGI> lRUCache = LIZJ;
        C970830bGI c970830bGILIZIZ = lRUCache.LIZIZ(Long.valueOf(conversation.getConversationShortId()));
        if (c970830bGILIZIZ != null) {
            lRUCache.LIZLLL(Long.valueOf(conversation.getConversationShortId()));
            LIZIZ.LIZJ(Long.valueOf(conversation.getConversationShortId()), c970830bGILIZIZ);
            C1748590vUk c1748590vUk = new C1748590vUk();
            c1748590vUk.LJI = c970830bGILIZIZ.LIZ;
            AFLambdaS392S0000000_34 aFLambdaS392S0000000_34 = c970830bGILIZIZ.LIZLLL;
            if (aFLambdaS392S0000000_34 == null) {
                aFLambdaS392S0000000_34 = AFLambdaS392S0000000_34.get$arr$(264);
            }
            LIZIZ(c970260bFN, c1748590vUk, c970830bGILIZIZ, "pending release", aFLambdaS392S0000000_34);
        }
    }

    public static Calendar LJIIIZ(String str) throws NumberFormatException {
        List listEmptyList;
        List<String> listSplit = new Regex(Constants.COLON_SEPARATOR).split(str, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        int i = Integer.parseInt(strArr[0]);
        int i2 = Integer.parseInt(strArr[1]);
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        calendar.set(11, i);
        calendar.set(12, i2);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar;
    }

    public static void LIZLLL(long j, Function1 callback) {
        String conversationId;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(j));
        if (conversationLJI != null && (conversationId = conversationLJI.getConversationId()) != null && conversationId.length() != 0) {
            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
            boolean zLIZ = IMPetAnrOpt.LIZ();
            ALambdaS50S0100100_23 aLambdaS50S0100100_23 = new ALambdaS50S0100100_23(callback, (Function1<? super JsonObject, Unit>) j, 5);
            streakDataFinder.getClass();
            StreakDataFinder.LIZLLL(conversationId, aLambdaS50S0100100_23, zLIZ);
            return;
        }
        callback.invoke(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C970830bGI LJFF(com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache r15, long r16, X.C15NB r18) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache.LJFF(com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache, long, X.15NB):X.0bGI");
    }

    public static void LJII(C970260bFN c970260bFN, C1748590vUk c1748590vUk, String str, JsonObject jsonObject) {
        JsonElement jsonElement;
        c1748590vUk.LIZIZ = 1;
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FlameAchieveCache]flame fetch fail logId");
        if (jsonObject != null) {
            jsonElement = jsonObject.get("log_pb");
        } else {
            jsonElement = null;
        }
        sb.append(jsonElement);
        C1748600vUl.LJFF(c1748600vUl, C1748100vTx.LIZ(StringBuilderCache.release(sb), "dara_fetch", String.valueOf(c970260bFN.LIZ.getConversationShortId()), null, "FlameAchieveCache.kt", "fetchServerDataComplete", "拉取数据完成", 18), null, 6);
        c1748590vUk.LIZLLL = System.currentTimeMillis();
        Task.callInBackground(new ACallableS30S1200000_34(c1748590vUk, c970260bFN, str, 8));
    }

    public static void LIZIZ(C970260bFN dataContext, C1748590vUk clientMobBuilder, C970830bGI needUpdateInfo, String str, Function1 callback) throws NumberFormatException {
        boolean z;
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(needUpdateInfo, "needUpdateInfo");
        Intrinsics.checkNotNullParameter(clientMobBuilder, "clientMobBuilder");
        Intrinsics.checkNotNullParameter(callback, "callback");
        clientMobBuilder.LIZ = "achieve";
        clientMobBuilder.LIZJ = System.currentTimeMillis();
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FlameAchieveCache]flame newWaterLine");
        sb.append(needUpdateInfo.LIZIZ);
        sb.append(" source");
        sb.append(str);
        JSONArray jSONArray = null;
        C1748600vUl.LJFF(c1748600vUl, C1748100vTx.LIZ(StringBuilderCache.release(sb), "dara_fetch", String.valueOf(dataContext.LIZ.getConversationShortId()), null, "FlameAchieveCache.kt", "fetchServerDataStart", "开始拉取服务端数据", 18), null, 6);
        boolean zContains = CollectionsKt___CollectionsKt.contains(C552550Lf0.LIZ(), ConversationExtKt.LJIJ(dataContext.LIZ));
        C1748630vUo c1748630vUo = (C1748630vUo) IMStreakPetWidgetIgnoreCheckSettings.LIZIZ.getValue();
        String strLIZJ = c1748630vUo.LIZJ();
        String strLIZIZ = c1748630vUo.LIZIZ();
        Calendar calendar = Calendar.getInstance();
        Calendar calendarLJIIIZ = LJIIIZ(strLIZJ);
        Calendar calendarLJIIIZ2 = LJIIIZ(strLIZIZ);
        boolean z2 = false;
        if (calendar.after(calendarLJIIIZ) && calendar.before(calendarLJIIIZ2)) {
            z = true;
        } else {
            z = false;
        }
        String strLJIIL = GsonUtil.LJIIL(new C348401Gt(zContains, z));
        if (!((Boolean) IMStreakAchieveOpt.LIZ.getValue()).booleanValue() || C1747830vTW.LIZIZ(dataContext.LIZIZ) != null) {
            z2 = true;
        }
        if (C1748690vUu.LIZIZ(needUpdateInfo.LIZJ)) {
            jSONArray = new JSONArray();
            Set<String> set = needUpdateInfo.LIZJ;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
            }
        }
        PetElfAPi.LIZ.getClass();
        PetElfAPi.Companion.LIZIZ.getValue().getFlameAchieveInfo(dataContext.LIZ.getConversationShortId(), Boolean.valueOf(z2), strLJIIL, jSONArray, Boolean.valueOf(C1747500vSz.LJ(dataContext.LIZ))).subscribeOn(ImThreadManager.LIZLLL()).map(new AFunctionS466S0100000_34(new ALambdaS918S0100000_34(dataContext, 868), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS27S1400000_34(dataContext, (C970260bFN) clientMobBuilder, (C1748590vUk) needUpdateInfo, (C970830bGI) str, (String) callback, (Function1<? super Boolean, Unit>) 7), 63), new AConsumerS110S0100000_23((Function1) new ALambdaS27S1400000_34(dataContext, (C970260bFN) clientMobBuilder, (C1748590vUk) str, (String) callback, (Function1<? super Boolean, Unit>) needUpdateInfo, (C970830bGI) 8), 63));
    }

    public static void LJIIJ(C970260bFN dataContext, boolean z, boolean z2, Function1 function1, int i) {
        boolean z3;
        Set set;
        Set<String> set2;
        AFLambdaS392S0000000_34 callback = function1;
        FlameAchieveCache flameAchieveCache = LIZ;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            callback = AFLambdaS392S0000000_34.get$arr$(266);
        }
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Conversation conversation = dataContext.LIZ;
        Lazy lazy = IMPetElfPreFetchSetting.LIZIZ;
        if ((((C1748620vUn) lazy.getValue()).LIZ() && conversation.isGroupChat() && ConversationExtKt.LLJILLL(conversation)) || (((C1748620vUn) lazy.getValue()).LIZIZ() && conversation.isSingleChat())) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            C1748600vUl.LJFF(C1748600vUl.LIZ, "[FlameAchieveCache]不允许预加载成就数据", dataContext.LIZ.getConversationId(), 4);
            callback.invoke(Boolean.TRUE);
            return;
        }
        long conversationShortId = dataContext.LIZ.getConversationShortId();
        C970830bGI c970830bGILJFF = LJFF(flameAchieveCache, conversationShortId, dataContext.LIZIZ);
        if (c970830bGILJFF.LIZ == 0 && z2) {
            c970830bGILJFF = C970830bGI.LIZ(c970830bGILJFF, 9, null, 6);
        }
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FlameAchieveCache]尝试预加载成就数据 ");
        sb.append(c970830bGILJFF);
        C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), dataContext.LIZ.getConversationId(), 4);
        if (c970830bGILJFF.LIZ == 0) {
            callback.invoke(Boolean.TRUE);
            return;
        }
        LRUCache<Long, C970830bGI> lRUCache = LIZIZ;
        if (Intrinsics.areEqual(lRUCache.LIZIZ(Long.valueOf(conversationShortId)), c970830bGILJFF) && !z) {
            callback.invoke(Boolean.TRUE);
            return;
        }
        Conversation conversation2 = dataContext.LIZ;
        if (!conversation2.isSingleChat()) {
            LRUCache<Long, C970830bGI> lRUCache2 = LIZJ;
            C970830bGI c970830bGILIZIZ = lRUCache2.LIZIZ(Long.valueOf(conversation2.getConversationShortId()));
            if (c970830bGILIZIZ != null) {
                Long lValueOf = Long.valueOf(conversation2.getConversationShortId());
                Set<String> set3 = c970830bGILJFF.LIZJ;
                if (set3 != null && !set3.isEmpty() && (set2 = c970830bGILIZIZ.LIZJ) != null && !set2.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    linkedHashSet.addAll(c970830bGILIZIZ.LIZJ);
                    linkedHashSet.addAll(c970830bGILJFF.LIZJ);
                    set = CollectionsKt___CollectionsKt.toSet(linkedHashSet);
                } else {
                    set = null;
                }
                lRUCache2.LIZJ(lValueOf, C970830bGI.LIZ(c970830bGILJFF, 0, set, 3));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[FlameAchieveCache]REPLACE: origin request=");
                sb2.append(FormatExtensionKtKt.toJSONString(c970830bGILIZIZ));
                sb2.append(" >>> new request=");
                sb2.append(FormatExtensionKtKt.toJSONString(c970830bGILJFF));
                C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb2), conversation2.getConversationId(), 4);
            } else {
                C970830bGI c970830bGILIZIZ2 = lRUCache.LIZIZ(Long.valueOf(conversation2.getConversationShortId()));
                if (c970830bGILIZIZ2 != null && (c970830bGILIZIZ2.LIZ != c970830bGILJFF.LIZ || !Intrinsics.areEqual(c970830bGILJFF.LIZJ, c970830bGILIZIZ2.LIZJ))) {
                    lRUCache2.LIZJ(Long.valueOf(conversation2.getConversationShortId()), c970830bGILJFF);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[FlameAchieveCache]PENDING requesting=");
                    sb3.append(FormatExtensionKtKt.toJSONString(c970830bGILIZIZ2));
                    sb3.append(" >>> new request=");
                    sb3.append(FormatExtensionKtKt.toJSONString(c970830bGILJFF));
                    C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb3), conversation2.getConversationId(), 4);
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[FlameAchieveCache]请求pend ");
            sb4.append(c970830bGILJFF);
            C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb4), dataContext.LIZ.getConversationId(), 4);
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[FlameAchieveCache]开始预加载成就数据 ");
        sb5.append(c970830bGILJFF);
        C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb5), dataContext.LIZ.getConversationId(), 4);
        lRUCache.LIZJ(Long.valueOf(conversationShortId), c970830bGILJFF);
        C1748590vUk c1748590vUk = new C1748590vUk();
        c1748590vUk.LJI = c970830bGILJFF.LIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("reason: ");
        sb6.append(c970830bGILJFF.LIZ);
        sb6.append(", ");
        sb6.append(c970830bGILJFF.LIZIZ);
        LIZIZ(dataContext, c1748590vUk, c970830bGILJFF, StringBuilderCache.release(sb6), callback);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(1:57)(14:90|8|(6:11|(1:15)|16|(4:19|(1:102)(4:97|23|24|(13:99|26|(1:28)|29|(1:31)|32|(4:35|(1:110)(3:107|39|111)|108|33)|105|40|(4:43|(1:117)(6:114|47|(1:49)(1:50)|88|51|118)|115|41)|112|52|104)(3:98|53|103))|100|17)|95|9)|94|54|61|(1:63)(1:82)|64|(3:66|(1:68)(1:71)|69)(5:72|(1:76)|77|(1:79)(1:81)|80)|70|92|83|86|87)|60|61|(0)(0)|64|(0)(0)|70|92|83|86|87|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x033e, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x033f, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.s.a.u.aw.i.str4.pet.uti.StreakJsEventUtil", "sendAchieveUpdateBroadcast", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r4 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.STREAK_PET_SPACE;
        r3 = com.bytedance.memoryx.StringBuilderCache.get();
        r3.append("sendAchieveUpdateBroadcast: ");
        r3.append(r6.getMessage());
        com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r4, com.bytedance.memoryx.StringBuilderCache.release(r3));
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x032a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(X.C970260bFN r19, java.lang.String r20, X.C1748590vUk r21, X.C970830bGI r22, java.lang.String r23, com.google.gson.JsonObject r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 905
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.pet.cache.FlameAchieveCache.LJIIIIZZ(X.0bFN, java.lang.String, X.0vUk, X.0bGI, java.lang.String, com.google.gson.JsonObject):void");
    }
}
