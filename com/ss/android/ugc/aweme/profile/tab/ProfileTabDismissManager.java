package com.ss.android.ugc.aweme.profile.tab;

import X.C098S;
import X.C415210G9s;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.TabMergedGuidance;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class ProfileTabDismissManager {
    public static final ConcurrentHashMap<String, Set<Integer>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Long> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(833));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class RecordType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RecordType[] $VALUES;
        public static final RecordType BUBBLE;
        public static final RecordType ENTERED;
        public final String keySuffix;

        public static EnumEntries<RecordType> getEntries() {
            return $ENTRIES;
        }

        public final String getKeySuffix() {
            return this.keySuffix;
        }

        public static RecordType[] values() {
            return (RecordType[]) $VALUES.clone();
        }

        static {
            RecordType recordType = new RecordType("BUBBLE", 0, "bubble_guidance_ts");
            BUBBLE = recordType;
            RecordType recordType2 = new RecordType("ENTERED", 1, "entered_new_entrance");
            ENTERED = recordType2;
            RecordType[] recordTypeArr = {recordType, recordType2};
            $VALUES = recordTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(recordTypeArr);
        }

        public static RecordType valueOf(String str) {
            return (RecordType) Enum.valueOf(RecordType.class, str);
        }

        public RecordType(String str, int i, String str2) {
            this.keySuffix = str2;
        }
    }

    public static Keva LJFF() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static String LIZLLL(int i) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(curUserId);
        sb.append('_');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static Long LJ(int i) {
        String strLIZLLL = LIZLLL(i);
        if (strLIZLLL == null) {
            return null;
        }
        return LIZIZ.get(strLIZLLL);
    }

    public static String LJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile_tab_dismiss_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static boolean LJIIIIZZ(int i) {
        Boolean boolValueOf;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            return false;
        }
        Set<Integer> set = LIZ.get(curUserId);
        if (set != null) {
            boolValueOf = Boolean.valueOf(set.contains(Integer.valueOf(i)));
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    public static boolean LIZ(int i) {
        User curUser;
        ProfileTabInfoStruct profileTabInfoStruct;
        List<ProfileTabItem> profileTabList;
        Object next;
        TabMergedGuidance tabMergedGuidance;
        if (LJII(i) || (curUser = AccountProxyService.userService().getCurUser()) == null || (profileTabInfoStruct = curUser.getProfileTabInfoStruct()) == null || (profileTabList = profileTabInfoStruct.getProfileTabList()) == null) {
            return false;
        }
        Iterator<T> it = profileTabList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((ProfileTabItem) next).getId() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ProfileTabItem profileTabItem = (ProfileTabItem) next;
        if (profileTabItem == null || (tabMergedGuidance = profileTabItem.getTabMergedGuidance()) == null) {
            return false;
        }
        return Intrinsics.areEqual(tabMergedGuidance.getTabGuidance(), Boolean.TRUE);
    }

    public static void LIZJ(int i) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null || LJII(i)) {
            return;
        }
        ConcurrentHashMap<String, Set<Integer>> concurrentHashMap = LIZ;
        Set<Integer> linkedHashSet = concurrentHashMap.get(curUserId);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        linkedHashSet.add(Integer.valueOf(i));
        concurrentHashMap.put(curUserId, linkedHashSet);
        String[] stringArray = LJFF().getStringArray(LJI(curUserId), new String[0]);
        if (stringArray == null) {
            stringArray = new String[0];
        }
        Set mutableSet = ArraysKt___ArraysKt.toMutableSet(stringArray);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
        Iterator<T> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        mutableSet.addAll(arrayList);
        LJFF().storeStringArray(LJI(curUserId), (String[]) mutableSet.toArray(new String[0]));
    }

    public static boolean LJII(int i) {
        Boolean boolValueOf;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            return false;
        }
        String[] stringArray = LJFF().getStringArray(LJI(curUserId), new String[0]);
        Boolean boolValueOf2 = null;
        if (stringArray != null) {
            boolValueOf = Boolean.valueOf(ArraysKt___ArraysKt.contains(stringArray, String.valueOf(i)));
        } else {
            boolValueOf = null;
        }
        boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
        Set<Integer> set = LIZ.get(curUserId);
        if (set != null) {
            boolValueOf2 = Boolean.valueOf(set.contains(Integer.valueOf(i)));
        }
        boolean zLIZIZ2 = C098S.LIZIZ(boolValueOf2);
        if (!zLIZIZ || zLIZIZ2) {
            return false;
        }
        return true;
    }

    public static void LJIIJ(int i, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            String strLIZIZ = LIZIZ(i, RecordType.ENTERED, value);
            C415210G9s c415210G9s = new C415210G9s("tab_guidance_record");
            c415210G9s.LIZJ.put("tab_guidance_record", strLIZIZ);
            PandaNetworkKt.LIZ(c415210G9s, PandaNetApi.RecordEnterProfile, AFLambdaS362S0000000_9.get$arr$(192));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.pro65", "rrecent11", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static String LIZIZ(int i, RecordType recordType, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(i + '_' + recordType.getKeySuffix(), str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.pro65", "crecp", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static void LJIIIZ(Function1 function1, int i, long j) {
        try {
            String strLIZIZ = LIZIZ(i, RecordType.BUBBLE, String.valueOf(j));
            C415210G9s c415210G9s = new C415210G9s("tab_guidance_record");
            c415210G9s.LIZJ.put("tab_guidance_record", strLIZIZ);
            PandaNetworkKt.LIZ(c415210G9s, PandaNetApi.RecordEnterProfile, new ALambdaS893S0100000_9(function1, 284));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.pro65", "rrecbub", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
