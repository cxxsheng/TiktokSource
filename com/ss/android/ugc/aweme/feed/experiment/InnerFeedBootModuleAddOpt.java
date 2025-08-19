package com.ss.android.ugc.aweme.feed.experiment;

import X.C780740UdB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("inner_feed_boot_module_add_opt")
/* loaded from: classes13.dex */
public final class InnerFeedBootModuleAddOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final ConfigInfo LIZ = new ConfigInfo();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(558));
    public static final HashMap<BaseFeedPageParams, HashSet<FeedRootModuleConfig>> LIZJ = new HashMap<>();
    public static final HashMap<BaseFeedPageParams, HashSet<FeedRootModuleConfig>> LIZLLL = new HashMap<>();
    public static final HashMap<BaseFeedPageParams, HashSet<FeedRootModuleConfig>> LJ = new HashMap<>();

    public static final class ConfigInfo extends HashMap<String, C780740UdB> {
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, C780740UdB>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<String, C780740UdB>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<String> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<C780740UdB> getValues() {
            return super.values();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<C780740UdB> values() {
            return getValues();
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        public /* bridge */ boolean containsValue(C780740UdB c780740UdB) {
            return super.containsValue((Object) c780740UdB);
        }

        public /* bridge */ C780740UdB get(String str) {
            return (C780740UdB) super.get((Object) str);
        }

        public /* bridge */ C780740UdB remove(String str) {
            return (C780740UdB) super.remove((Object) str);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            return containsKey((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj != null && !(obj instanceof C780740UdB)) {
                return false;
            }
            return containsValue((C780740UdB) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ C780740UdB get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return get((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return remove((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return get((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ C780740UdB remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return remove((String) obj);
        }

        public /* bridge */ C780740UdB getOrDefault(String str, C780740UdB c780740UdB) {
            return (C780740UdB) super.getOrDefault((Object) str, (String) c780740UdB);
        }

        public final /* bridge */ C780740UdB getOrDefault(Object obj, C780740UdB c780740UdB) {
            if (!(obj instanceof String)) {
                return c780740UdB;
            }
            return getOrDefault((String) obj, c780740UdB);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            if (!(obj instanceof String)) {
                return obj2;
            }
            return getOrDefault((String) obj, (C780740UdB) obj2);
        }

        public /* bridge */ boolean remove(String str, C780740UdB c780740UdB) {
            return super.remove((Object) str, (Object) c780740UdB);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (!(obj instanceof String)) {
                return false;
            }
            if (obj2 != null && !(obj2 instanceof C780740UdB)) {
                return false;
            }
            return remove((String) obj, (C780740UdB) obj2);
        }
    }

    public static Map LIZIZ() {
        return (Map) LIZIZ.getValue();
    }

    public static int LIZ(String str) {
        C780740UdB c780740UdB = (C780740UdB) LIZIZ().get(str);
        if (c780740UdB != null) {
            return c780740UdB.LIZ();
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZJ(String str) {
        Object objCreateFailure;
        Object obj = null;
        try {
            C780740UdB c780740UdB = (C780740UdB) LIZIZ().get(str);
            if (c780740UdB != null) {
                objCreateFailure = Boolean.valueOf(c780740UdB.LJ());
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.inn26", "isena", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
