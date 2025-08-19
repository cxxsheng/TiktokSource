package com.ss.android.ugc.aweme.spi;

import X.AnonymousClass1463;
import X.C21692219oD;
import X.C821320W3r;
import X.C821330W3s;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.privacy.service.ISnapshotService;
import com.ss.android.ugc.aweme.privacy.snapshot.SnapshotAction;
import com.ss.android.ugc.aweme.snapshot.Snapshot;
import com.ss.android.ugc.aweme.snapshot.SnapshotFunctionSetting;
import com.ss.android.ugc.aweme.snapshot.SnapshotManager;
import com.ss.android.ugc.aweme.snapshot.SnapshotRuleStation;
import com.ss.android.ugc.aweme.snapshot.SnapshotStack;
import com.ss.android.ugc.aweme.utils.PrivacyMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class SnapshotServiceImp implements ISnapshotService {
    public static volatile SnapshotServiceImp LIZ;

    public static SnapshotServiceImp LIZIZ() {
        if (LIZ == null) {
            synchronized (SnapshotServiceImp.class) {
                if (LIZ == null) {
                    LIZ = new SnapshotServiceImp();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.ISnapshotService
    public final void LIZ(SnapshotAction action, String str) {
        List<Integer> list;
        String canonicalName;
        List<Integer> list2;
        Intrinsics.checkNotNullParameter(action, "action");
        if (str == null) {
            return;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof IMainActivity) || (currentActivity instanceof AnonymousClass1463)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(action.name());
            sb.append(" aid ");
            sb.append(str);
            ALog.e("snapshotTest", StringBuilderCache.release(sb));
            Lazy lazy = SnapshotManager.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("AWEME_ID", str);
            if (((Boolean) SnapshotFunctionSetting.LIZ.getValue()).booleanValue()) {
                SnapshotManager.LIZ.getValue();
                Lazy lazy2 = SnapshotManager.LIZIZ;
                SnapshotStack snapshotStack = (SnapshotStack) ((ConcurrentHashMap) lazy2.getValue()).get(action.getScene().getClass());
                if (snapshotStack == null) {
                    snapshotStack = new SnapshotStack();
                    ((ConcurrentHashMap) lazy2.getValue()).put(action.getScene().getClass(), snapshotStack);
                }
                Lazy lazy3 = SnapshotRuleStation.LIZ;
                C21692219oD c21692219oDLIZ = SnapshotRuleStation.LIZ(action);
                if (c21692219oDLIZ != null && (list2 = c21692219oDLIZ.LIZ) != null && list2.contains(Integer.valueOf(action.getLevel()))) {
                    ((ArrayList) snapshotStack.LIZ).clear();
                }
                ((ArrayList) snapshotStack.LIZ).add(new Snapshot(action, linkedHashMap));
                C21692219oD c21692219oDLIZ2 = SnapshotRuleStation.LIZ(action);
                if (c21692219oDLIZ2 != null && (list = c21692219oDLIZ2.LIZIZ) != null && list.contains(Integer.valueOf(action.getLevel()))) {
                    Object value = SnapshotManager.LIZJ.getValue();
                    C21692219oD c21692219oDLIZ3 = SnapshotRuleStation.LIZ(action);
                    value.getClass();
                    if (c21692219oDLIZ3 != null) {
                        String str2 = c21692219oDLIZ3.LIZJ;
                        if (str2 != null) {
                            Iterator it = ((ArrayList) snapshotStack.LIZ).iterator();
                            while (it.hasNext()) {
                                Snapshot snapshot = (Snapshot) it.next();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("");
                                sb2.append(snapshot.LIZ.getLevel());
                                sb2.append(',');
                                StringBuilderCache.release(sb2);
                            }
                            String strSubstring = "".substring(0, -1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            if (Pattern.matches(str2, strSubstring)) {
                                C821320W3r c821320W3r = new C821320W3r("consistency_event", 1, "path_consistency_failed");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("pathRule:");
                                sb3.append(str2);
                                sb3.append(' ');
                                sb3.append(snapshotStack.LIZ());
                                c821320W3r.LJFF = StringBuilderCache.release(sb3);
                                PrivacyMonitor.LIZ(new C821330W3s(c821320W3r));
                            }
                        }
                        List<Snapshot> list3 = snapshotStack.LIZ;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        Iterator it2 = ((ArrayList) list3).iterator();
                        while (it2.hasNext()) {
                            Iterator<T> it3 = ((Snapshot) it2.next()).LIZIZ.entrySet().iterator();
                            while (it3.hasNext()) {
                                Map.Entry entry = (Map.Entry) it3.next();
                                if (linkedHashMap2.containsKey(entry.getKey())) {
                                    if (!Intrinsics.areEqual(linkedHashMap2.get(entry.getKey()), entry.getValue())) {
                                        C821320W3r c821320W3r2 = new C821320W3r("consistency_event", 1, "data_consistency_failed");
                                        c821320W3r2.LJFF = snapshotStack.LIZ();
                                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                        Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                                        if (currentActivity2 != null) {
                                            canonicalName = currentActivity2.getClass().getCanonicalName();
                                        } else {
                                            canonicalName = null;
                                        }
                                        linkedHashMap3.put("category", String.valueOf(canonicalName));
                                        c821320W3r2.LJI = linkedHashMap3;
                                        PrivacyMonitor.LIZ(new C821330W3s(c821320W3r2));
                                        return;
                                    }
                                } else {
                                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
