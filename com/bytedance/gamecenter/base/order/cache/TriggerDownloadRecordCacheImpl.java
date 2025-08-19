package com.bytedance.gamecenter.base.order.cache;

import X.C0PKN;
import X.C19533711Ns;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes35.dex */
public final class TriggerDownloadRecordCacheImpl {
    public static final TriggerDownloadRecordCacheImpl LIZ = new TriggerDownloadRecordCacheImpl();
    public static final Lazy LIZIZ;
    public static final Set<String> LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(224));
        LIZIZ = lazy;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LIZJ = linkedHashSet;
        if (C19533711Ns.LJFF()) {
            String string = ((SharedPreferences) lazy.getValue()).getString("game_ids", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gameIdString:");
            sb.append(string);
            StringBuilderCache.release(sb);
            if (string != null && string.length() != 0) {
                try {
                    Set set = (Set) new Gson().fromJson(string, Set.class);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("gameSetFromSp:");
                    sb2.append(set);
                    StringBuilderCache.release(sb2);
                    if (set != null && !set.isEmpty()) {
                        linkedHashSet.addAll(set);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("合并后SP:");
                        sb3.append(linkedHashSet);
                        StringBuilderCache.release(sb3);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.ca.tri2", "pre", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public final synchronized boolean LIZ(String str) {
        if (str != null) {
            if (str.length() != 0) {
                if (!LIZJ.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final synchronized void LIZIZ(String str) {
        if (str != null) {
            if (str.length() != 0 && C19533711Ns.LJFF()) {
                try {
                    Set<String> set = LIZJ;
                    set.remove(str);
                    ((SharedPreferences) LIZIZ.getValue()).edit().putString("game_ids", C0PKN.LIZ(set)).apply();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clear:key:");
                    sb.append(str);
                    sb.append(" after:");
                    sb.append(set);
                    StringBuilderCache.release(sb);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.ca.tri2", "cle", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }
}
