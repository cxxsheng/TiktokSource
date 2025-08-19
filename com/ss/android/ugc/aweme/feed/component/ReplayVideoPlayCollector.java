package com.ss.android.ugc.aweme.feed.component;

import X.C0IPL;
import X.C0XNU;
import X.C0XNV;
import X.C0XNY;
import X.C662820PsT;
import com.bytedance.android.replay.business.viewinfo.model.CustomLogDetailInfo;
import com.bytedance.android.replay.business.viewinfo.model.CustomStateDetailInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.TTVideoEngineMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes14.dex */
public final class ReplayVideoPlayCollector extends C0XNU {
    public static int LJFF;
    public static final ReplayVideoPlayCollector LIZJ = new ReplayVideoPlayCollector();
    public static final String LIZLLL = "VideoPlay";
    public static final Map<String, Integer> LJ = new LinkedHashMap();
    public static final Object LJI = new Object();
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(237));

    @Override // X.C0XNU
    public final boolean LIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // X.C0XNU
    public final void LJ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C0XNU
    public final boolean LJII() {
        return false;
    }

    @Override // X.C0XNU
    public final void LJIIIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C0XNU
    public final boolean LJIIJJI(C0XNV param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // X.C0XNU
    public final boolean LJIIL(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // X.C0XNU
    public final String LJFF() {
        return LIZLLL;
    }

    @Override // X.C0XNU
    public final List<CustomLogDetailInfo> LJI() {
        Lazy lazy = LJII;
        List listLIZJ = ((C662820PsT) lazy.getValue()).LIZJ();
        ((C662820PsT) lazy.getValue()).LIZIZ();
        ArrayList arrayList = new ArrayList();
        if (!((ArrayList) listLIZJ).isEmpty()) {
            arrayList.add(new CustomLogDetailInfo("PlayAction", listLIZJ));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // X.C0XNU
    public final List<CustomStateDetailInfo> LJIIIIZZ() {
        ArrayList<C0IPL> aliveEngineInfo;
        String strJoinToString$default;
        boolean z;
        synchronized (LJI) {
            aliveEngineInfo = null;
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) LJ).entrySet(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (ReplayVideoPlayCollector$getMethodMapAsString$1$1) new Function1<Map.Entry<String, Integer>, CharSequence>() { // from class: com.ss.android.ugc.aweme.feed.component.ReplayVideoPlayCollector$getMethodMapAsString$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<String, Integer> entry) {
                    Map.Entry<String, Integer> it = entry;
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(it.getKey());
                    sb.append(':');
                    sb.append(it.getValue().intValue());
                    return StringBuilderCache.release(sb);
                }
            }, 30, null);
        }
        TTVideoEngineMonitor tTVideoEngineMonitor = TTVideoEngineMonitor.getInstance(null);
        if (tTVideoEngineMonitor != null) {
            aliveEngineInfo = tTVideoEngineMonitor.getAliveEngineInfo();
        }
        ArrayList arrayList = new ArrayList();
        if (strJoinToString$default.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList.add(new CustomStateDetailInfo("MethodMap", strJoinToString$default));
        }
        if (aliveEngineInfo != null && (!aliveEngineInfo.isEmpty())) {
            arrayList.add(new CustomStateDetailInfo("playInfo", CollectionsKt___CollectionsKt.joinToString$default(aliveEngineInfo, "#", null, null, 0, null, null, 62, null)));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static void LJIILIIL(String methodName, String... args) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(args, "args");
        synchronized (LJI) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) LJ;
            Object objValueOf = linkedHashMap.get(methodName);
            if (objValueOf == null) {
                int i = LJFF;
                LJFF = i + 1;
                if (i == Integer.MAX_VALUE) {
                    LJFF = 0;
                }
                objValueOf = Integer.valueOf(i);
                linkedHashMap.put(methodName, objValueOf);
            }
            iIntValue = ((Number) objValueOf).intValue();
        }
        C662820PsT c662820PsT = (C662820PsT) LJII.getValue();
        Object[] args2 = Arrays.copyOf(args, args.length);
        Intrinsics.checkNotNullParameter(args2, "args");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(ArraysKt___ArraysKt.joinToString$default(args2, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFLambdaS378S0000000_20.get$arr$(93), 30, (Object) null), Constants.ACCEPT_TIME_SEPARATOR_SP, "", false, 4, (Object) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jCurrentTimeMillis);
        sb.append(',');
        sb.append(iIntValue);
        sb.append(',');
        sb.append(strReplace$default);
        c662820PsT.LIZ(StringBuilderCache.release(sb));
    }
}
