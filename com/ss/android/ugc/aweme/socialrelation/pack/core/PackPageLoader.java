package com.ss.android.ugc.aweme.socialrelation.pack.core;

import X.C381000Epz;
import X.C381150EqE;
import X.C381170EqG;
import X.C381230EqM;
import X.C381240EqN;
import X.C381260EqP;
import X.C381290EqS;
import X.C381310EqU;
import X.C381330EqW;
import X.InterfaceC381160EqF;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialrelation.pack.mob.UserPackLoadDataMob;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PackPageLoader<V> {
    public static boolean LJIIIZ;
    public final C381290EqS<V> LIZ;
    public final C381000Epz LIZIZ;
    public final UserPackLoadDataMob LIZJ;
    public final StringBuilder LIZLLL;
    public final Function1<String, V> LJ;
    public Function1<? super String, Unit> LJFF;
    public C381230EqM LJI;
    public final Map<String, C381150EqE<?>> LJII;
    public final LinkedHashMap<String, C381330EqW<V>> LJIIIIZZ;

    public final Pair<Boolean, String> LIZ(List<C381310EqU<V>> list) {
        String message;
        String message2;
        Iterator<T> it = list.iterator();
        while (true) {
            String str = "";
            if (it.hasNext()) {
                C381310EqU c381310EqU = (C381310EqU) it.next();
                C381260EqP<?, V> c381260EqP = c381310EqU.LIZ;
                InterfaceC381160EqF<?> interfaceC381160EqF = c381260EqP.LIZ;
                C381150EqE<?> c381150EqE = c381310EqU.LIZIZ;
                if (!c381260EqP.LIZJ && c381150EqE.LIZIZ != null) {
                    UserPackLoadDataMob userPackLoadDataMob = this.LIZJ;
                    userPackLoadDataMob.LJII = 1;
                    String dataType = interfaceC381160EqF.getDataType();
                    Intrinsics.checkNotNullParameter(dataType, "<set-?>");
                    userPackLoadDataMob.LJIIIIZZ = dataType;
                    UserPackLoadDataMob userPackLoadDataMob2 = this.LIZJ;
                    Exception exc = c381150EqE.LIZIZ;
                    if (exc == null || (message = exc.getMessage()) == null) {
                        message = "";
                    }
                    userPackLoadDataMob2.getClass();
                    userPackLoadDataMob2.LJIIIZ = message;
                    Boolean bool = Boolean.FALSE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load ");
                    sb.append(interfaceC381160EqF.getDataType());
                    sb.append(" error, ");
                    Exception exc2 = c381150EqE.LIZIZ;
                    if (exc2 != null && (message2 = exc2.getMessage()) != null) {
                        str = message2;
                    }
                    sb.append(str);
                    return TuplesKt.to(bool, StringBuilderCache.release(sb));
                }
                if (c381260EqP.LIZLLL && c381150EqE.LIZ.isEmpty()) {
                    Boolean bool2 = Boolean.TRUE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("all item not found, load ");
                    sb2.append(interfaceC381160EqF.getDataType());
                    sb2.append(" empty");
                    return TuplesKt.to(bool2, StringBuilderCache.release(sb2));
                }
            } else {
                return TuplesKt.to(Boolean.TRUE, "");
            }
        }
    }

    public final C381150EqE<?> LIZJ(C381260EqP<?, V> c381260EqP, C381170EqG c381170EqG) {
        C381150EqE<?> c381150EqE = (C381150EqE) ((LinkedHashMap) this.LJII).get(c381260EqP.LIZ.getDataType());
        if (c381150EqE == null) {
            return LIZLLL(c381260EqP, c381170EqG, new ALambdaS892S0100000_8(this, (PackPageLoader<Object>) 362));
        }
        return c381150EqE;
    }

    public final C381150EqE<?> LIZLLL(C381260EqP<?, V> c381260EqP, C381170EqG c381170EqG, Function1<? super String, C381330EqW<V>> function1) {
        C381330EqW<V> c381330EqWInvoke;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        C381150EqE<?> c381150EqELIZ = c381260EqP.LIZ.LIZ(c381170EqG);
        C381240EqN c381240EqN = c381150EqELIZ.LIZJ;
        c381240EqN.LIZ = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
        Iterator<T> it = c381150EqELIZ.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object value = entry.getValue();
            if (value != null && (c381330EqWInvoke = function1.invoke(entry.getKey())) != null) {
                long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                c381260EqP.LIZIZ.LIZIZ(value, c381330EqWInvoke.LIZ);
                c381240EqN.LIZIZ = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos2;
                String source = c381260EqP.LIZ.getDataType();
                Intrinsics.checkNotNullParameter(source, "source");
                c381330EqWInvoke.LIZIZ.add(source);
            }
        }
        UserPackLoadDataMob userPackLoadDataMob = this.LIZJ;
        String dataSource = c381260EqP.LIZ.getDataType();
        userPackLoadDataMob.getClass();
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        userPackLoadDataMob.LJIILIIL.put(dataSource, c381240EqN);
        return c381150EqELIZ;
    }

    public final void LIZIZ(Throwable th, Map<String, Boolean> map, List<String> list) {
        String strRelease;
        String str;
        String str2 = "";
        if (th instanceof TimeoutException) {
            this.LIZJ.LJII = 2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TimeoutException:");
            sb.append(th.getMessage());
            strRelease = StringBuilderCache.release(sb);
        } else {
            this.LIZJ.LJII = 3;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(th.getClass().getSimpleName());
            sb2.append(": ");
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            sb2.append(message);
            strRelease = StringBuilderCache.release(sb2);
        }
        UserPackLoadDataMob userPackLoadDataMob = this.LIZJ;
        userPackLoadDataMob.getClass();
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        userPackLoadDataMob.LJIIIZ = strRelease;
        String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (str3 != null) {
            str2 = str3;
        }
        UserPackLoadDataMob userPackLoadDataMob2 = this.LIZJ;
        userPackLoadDataMob2.getClass();
        userPackLoadDataMob2.LJIIIIZZ = str2;
        StringBuilder sb3 = this.LIZLLL;
        sb3.append(", {loadByMultiAsync failed");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(",dataGroup:");
        sb4.append(str2);
        sb3.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(", ");
        sb5.append(strRelease);
        sb5.append(' ');
        sb3.append(StringBuilderCache.release(sb5));
        sb3.append(", loaderState,");
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                str = "finish";
            } else {
                str = "start";
            }
            StringBuilder sb6 = this.LIZLLL;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(", ");
            sb7.append((String) entry.getKey());
            sb7.append(':');
            sb7.append(str);
            sb6.append(StringBuilderCache.release(sb7));
        }
        this.LIZLLL.append("}");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PackPageLoader(C381290EqS<V> packConfig, C381000Epz inputParam, UserPackLoadDataMob packMob, StringBuilder resultLog, Function1<? super String, ? extends V> resultTypeFactory) {
        Intrinsics.checkNotNullParameter(packConfig, "packConfig");
        Intrinsics.checkNotNullParameter(inputParam, "inputParam");
        Intrinsics.checkNotNullParameter(packMob, "packMob");
        Intrinsics.checkNotNullParameter(resultLog, "resultLog");
        Intrinsics.checkNotNullParameter(resultTypeFactory, "resultTypeFactory");
        this.LIZ = packConfig;
        this.LIZIZ = inputParam;
        this.LIZJ = packMob;
        this.LIZLLL = resultLog;
        this.LJ = resultTypeFactory;
        this.LJFF = AFLambdaS360S0000000_8.get$arr$(293);
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap<>();
    }
}
