package com.bytedance.im.core.repair.db;

import X.InterfaceC20386414j5;
import android.util.LruCache;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.dependency.IIMSdkDBHelper;
import com.bytedance.im.core.exp.ImDbReconstructSettingSettings;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.repair.RepairManager;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes37.dex */
public final class DBRepairModel extends MultiInstanceBaseObject implements InterfaceC20386414j5 {
    public final String a;
    public final int b;
    public final int c;
    public boolean d;
    public long e;
    public boolean f;
    public String g;
    public boolean h;
    public int i;
    public LruCache<String, String> j;
    public Function1<? super Boolean, Unit> k;
    public Function1<? super Integer, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public LruCache<String, String> f7864m;
    public final ArrayList<String> n;
    public Pair<Long, Long> o;

    @Override // X.InterfaceC20386414j5
    public final void LJLIIL() {
        k3("", true, true);
    }

    public final void j3() {
        LruCache<String, String> lruCache = this.f7864m;
        if (lruCache != null) {
            lruCache.evictAll();
        }
        LruCache<String, String> lruCache2 = this.j;
        if (lruCache2 != null) {
            lruCache2.evictAll();
        }
    }

    @Override // X.InterfaceC20386414j5
    public final void onInitEnd() {
        getSPUtils().s4(true);
    }

    public final boolean g3() {
        if (System.currentTimeMillis() - getSPUtils().K3() > ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getAllowSpResetTime()) {
            return true;
        }
        return false;
    }

    public final void p3() {
        HashMap map = new HashMap();
        Long freeSpaceMayEncrypted = getIMDBHelper().getFreeSpaceMayEncrypted();
        map.put("db_size", this.o.first);
        map.put("wal_size", this.o.second);
        map.put("free_space", freeSpaceMayEncrypted);
        q3("startReconstruct", "", map, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBRepairModel(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "[IMDBLog]|[IMMsgDb][RepairModel][IM_DB_Repair]";
        this.b = 50;
        this.c = -1;
        this.g = "";
        this.i = -1;
        this.n = CollectionsKt__CollectionsKt.arrayListOf("-wal", "-mbak", "-shm");
        this.o = new Pair<>(0L, 0L);
    }

    public final Pair<Long, Long> LJJJJZ(long j) {
        IIMSdkDBHelper iMDBHelper = getIMDBHelper();
        Long lValueOf = Long.valueOf(ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getMultipleSize());
        ArrayList<String> arrayList = this.n;
        if (j <= 0) {
            j = ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getReconstructMinFreeSpace();
        }
        Pair<Long, Long> pairLJJLIIIJLLLLLLLZ = iMDBHelper.LJJLIIIJLLLLLLLZ(lValueOf, Long.valueOf(j), arrayList);
        Intrinsics.checkNotNullExpressionValue(pairLJJLIIIJLLLLLLLZ, "getDBSizeAndFreeSpaceSize(...)");
        return pairLJJLIIIJLLLLLLLZ;
    }

    public final Integer l3(String str) {
        if (str != null) {
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\(code (\\d+), errno (\\d+)\\)").matcher(str);
                if (matcher.find()) {
                    String strGroup = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                    return Integer.valueOf(Integer.parseInt(strGroup));
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.rep6.db.dbr", "gercod", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public final boolean h3(Set<String> set) {
        int iIntValue;
        List<Integer> allowErrorCode = ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getAllowErrorCode();
        if (allowErrorCode == null) {
            return false;
        }
        Iterator<Integer> it = allowErrorCode.iterator();
        while (it.hasNext()) {
            int iIntValue2 = it.next().intValue();
            if (set != null) {
                Iterator<String> it2 = set.iterator();
                while (it2.hasNext()) {
                    Integer numL3 = l3(it2.next());
                    if (numL3 != null && (iIntValue = numL3.intValue()) == iIntValue2) {
                        String str = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkDBNeedRepair, errorCode = ");
                        sb.append(iIntValue);
                        sb.append(", needReconstruct");
                        logi(str, StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("errorCode = ");
                        sb2.append(iIntValue);
                        o3(StringBuilderCache.release(sb2), true);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("errorCode = ");
                        sb3.append(iIntValue);
                        this.g = StringBuilderCache.release(sb3);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean i3(Set<String> set) {
        List<String> allowErrorList = ImDbReconstructSettingSettings.LIZ(this.imSdkContext).getAllowErrorList();
        if (allowErrorList == null) {
            return false;
        }
        for (String str : allowErrorList) {
            if (set != null) {
                for (String str2 : set) {
                    if (str2 != null && StringsKt__StringsJVMKt.startsWith$default(str2, str, false, 2, null)) {
                        String str3 = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkDBNeedRepair, errorMsg = ");
                        sb.append(str2);
                        sb.append(", needReconstruct");
                        logi(str3, StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("errorMsg = ");
                        sb2.append(str2);
                        o3(StringBuilderCache.release(sb2), true);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("errorMsg = ");
                        sb3.append(str2);
                        this.g = StringBuilderCache.release(sb3);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void m3(String detail, boolean z) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
        Long freeSpaceMayEncrypted = getIMDBHelper().getFreeSpaceMayEncrypted();
        map.put("cost_time", Long.valueOf(jCurrentTimeMillis));
        map.put("db_size", this.o.first);
        map.put("wal_size", this.o.second);
        map.put("free_space", freeSpaceMayEncrypted);
        q3("finishReconstruct", detail, map, z);
    }

    public final void n3(String str, boolean z) {
        if (!getIMClient().getOptions().allowDBReconstructExp) {
            return;
        }
        SPUtils sPUtils = getSPUtils();
        if (sPUtils.a.getBoolean(sPUtils.f4("reconstruct"), false)) {
            SPUtils sPUtils2 = getSPUtils();
            sPUtils2.a.putBoolean(sPUtils2.f4("reconstruct"), false);
            if (str == null) {
                str = "";
            }
            q3("reconstruct", str, null, z);
        }
    }

    public final void o3(String str, boolean z) {
        HashMap map = new HashMap();
        Pair<Long, Long> dBAndWalFileSize = getIMDBHelper().getDBAndWalFileSize();
        Long freeSpaceMayEncrypted = getIMDBHelper().getFreeSpaceMayEncrypted();
        map.put("db_size", dBAndWalFileSize.first);
        map.put("wal_size", dBAndWalFileSize.second);
        map.put("free_space", freeSpaceMayEncrypted);
        q3("checkDBNeedRepair", str, map, z);
    }

    public final synchronized void k3(String reason, boolean z, boolean z2) {
        Function1<? super Boolean, Unit> function1;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.f) {
            j3();
            this.f = false;
            this.g = "";
            getSPUtils().s4(false);
            SPUtils sPUtils = getSPUtils();
            sPUtils.a.putBoolean(sPUtils.f4("repconstruct_timeout"), false);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finishReconstruct, use time: ");
            sb.append(jCurrentTimeMillis);
            logi(str, StringBuilderCache.release(sb));
            m3(reason, z);
            if (z) {
                getSPUtils().N4(new Pair<>(0L, Long.valueOf(System.currentTimeMillis())));
                getSPUtils().r4(new Pair<>(0L, Long.valueOf(System.currentTimeMillis())));
            }
        }
        if (z2 && (function1 = this.k) != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        this.k = null;
        RepairManager repairManager = getRepairManager();
        repairManager.j3(null);
        repairManager.a = false;
    }

    public final void q3(String action, String detail, Map map, boolean z) {
        String str;
        Map linkedHashMap = map;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        if (!linkedHashMap.containsKey("continue_reconstruct")) {
            linkedHashMap.put("continue_reconstruct", Boolean.valueOf(this.h));
        }
        IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        iMPerfMonitor.C3(action, str, linkedHashMap, detail, getIMDBHelper().isEncrypt());
    }
}
