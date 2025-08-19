package com.ss.android.ugc.aweme.handler;

import X.C1020290cY4;
import X.InterfaceC1020310cY6;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class TetrisHandlerLogger {
    public final String LIZ;
    public boolean LIZIZ;
    public volatile Map<String, C1020290cY4> LIZJ;
    public final List<String> LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;

    public TetrisHandlerLogger(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = true;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new ArrayList();
        this.LJ = true;
        this.LJFF = true;
    }

    public static String LIZ(InterfaceC1020310cY6 interfaceC1020310cY6) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC1020310cY6.getClass().getName());
        sb.append('-');
        sb.append(interfaceC1020310cY6.hashCode());
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(InterfaceC1020310cY6<?, ?> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!this.LIZIZ) {
            return;
        }
        String strLIZ = LIZ(handler);
        ((ArrayList) this.LIZLLL).add(strLIZ);
        this.LIZJ.put(strLIZ, new C1020290cY4(0));
    }

    public final void LJ(boolean z) {
        String str;
        if (!this.LIZIZ) {
            return;
        }
        if (z) {
            if (this.LJ) {
                str = "recommend_feed_model_time_first";
            } else {
                return;
            }
        } else if (this.LJFF) {
            str = "recommend_feed_model_time";
        } else {
            return;
        }
        this.LIZLLL.isEmpty();
        Map<String, C1020290cY4> map = this.LIZJ;
        this.LIZJ = new LinkedHashMap();
        if (z) {
            this.LJ = false;
        } else {
            this.LJFF = false;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new TetrisHandlerLogger$print$1(str, this, map, null), 3, null);
    }

    public static String LIZIZ(String str) {
        try {
            String str2 = str;
            String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null));
            if (str3 != null) {
                str2 = str3;
            }
            return StringsKt__StringsJVMKt.replace$default((String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null)), "$", "_", false, 4, (Object) null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ha.tet2", "grea1na", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str;
        }
    }

    public final void LIZLLL(InterfaceC1020310cY6<?, ?> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!this.LIZIZ) {
            return;
        }
        String strLIZ = LIZ(handler);
        if (this.LIZJ.containsKey(strLIZ) && Intrinsics.areEqual(CollectionsKt___CollectionsKt.last((List) this.LIZLLL), strLIZ)) {
            Object obj = ((LinkedHashMap) this.LIZJ).get(strLIZ);
            Intrinsics.checkNotNull(obj);
            C1020290cY4 c1020290cY4 = (C1020290cY4) obj;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1020290cY4.LIZIZ = jCurrentTimeMillis;
            long j = jCurrentTimeMillis - c1020290cY4.LIZ;
            CollectionsKt__MutableCollectionsKt.removeLast(this.LIZLLL);
            Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) this.LIZLLL);
            if (objLastOrNull != null) {
                Object obj2 = ((LinkedHashMap) this.LIZJ).get(objLastOrNull);
                Intrinsics.checkNotNull(obj2);
                ((C1020290cY4) obj2).LIZJ += j;
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("should call onHandleBegin before onHandleEnd for key ");
        sb.append(strLIZ);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }
}
