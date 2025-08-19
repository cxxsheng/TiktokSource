package com.ss.android.ugc.tools.utils;

import X.C1776250wDM;
import X.C1G59;
import X.C714910RuI;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes10.dex */
public final class EnterOldEditPageMarker {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(430));
    public static final Stack<C714910RuI> LIZIZ = new Stack<>();

    public static String LIZ(Map map) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (Map.Entry entry : map.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(' ');
            sb2.append((String) entry.getKey());
            sb2.append(':');
            sb2.append((String) entry.getValue());
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(" }");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LJ(VideoPublishEditModel videoPublishEditModel) {
        if (videoPublishEditModel == null) {
            return;
        }
        try {
            Stack<C714910RuI> stack = LIZIZ;
            if (!stack.empty()) {
                C714910RuI c714910RuIPop = stack.pop();
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EnterOldEditPageMarker$mobEnterOldEditPage$1(videoPublishEditModel, c714910RuIPop, null), 2, null);
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[pop] enter old edit page! from:");
                sb.append(c714910RuIPop.LIZ);
                sb.append(" extra info:");
                sb.append(LIZ(c714910RuIPop.LIZJ));
                C1G59.LJII(c1776250wDM, "EnterOldEditPage", StringBuilderCache.release(sb));
                C1G59.LJIIIIZZ(c1776250wDM, "EnterOldEditPage", c714910RuIPop.LIZIZ);
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EnterOldEditPageMarker$mobEnterOldEditPage$1(videoPublishEditModel, null, null), 2, null);
                C1G59.LJII(C1776250wDM.LIZIZ, "EnterOldEditPage", "[pop] enter old edit page! from: unknown!");
            }
            if (!stack.empty()) {
                stack.clear();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.t.ut.EnterOldEditPageMarker", "pop", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ(String source, Throwable from) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(from, "from");
        Stack<C714910RuI> stack = LIZIZ;
        if (stack.empty()) {
            stack.push(new C714910RuI(source, new LinkedHashMap(), from));
        }
    }

    public static void LIZJ(String source, Throwable from) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(from, "from");
        if (((Set) LIZ.getValue()).contains(source)) {
            return;
        }
        LIZIZ.push(new C714910RuI(source, new LinkedHashMap(), from));
    }

    public static void LIZLLL(Function1 extra, String source, Throwable from) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (((Set) LIZ.getValue()).contains(source)) {
            return;
        }
        Stack<C714910RuI> stack = LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        extra.invoke(linkedHashMap);
        stack.push(new C714910RuI(source, linkedHashMap, from));
    }
}
