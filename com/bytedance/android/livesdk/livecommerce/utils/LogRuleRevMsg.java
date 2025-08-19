package com.bytedance.android.livesdk.livecommerce.utils;

import X.C187X;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class LogRuleRevMsg extends LogRule {
    public static final C187X Companion = new Object() { // from class: X.187X
    };
    public static final Lazy<Regex> RULE_REV_MSG_REGEX$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(82));
    public final HashSet<Integer> msgTypeSet = new HashSet<>();

    @Override // com.bytedance.android.livesdk.livecommerce.utils.LogRule
    public String getIntrinsicOn() {
        return "recv_msg";
    }

    @Override // com.bytedance.android.livesdk.livecommerce.utils.LogRule
    public LogRule parse() {
        Unit unit;
        try {
            Companion.getClass();
            Regex value = RULE_REV_MSG_REGEX$delegate.getValue();
            String on = getOn();
            if (on == null) {
                on = "";
            }
            MatchResult matchResultFind$default = Regex.find$default(value, on, 0, 2, null);
            if (matchResultFind$default != null) {
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) matchResultFind$default.getDestructured().getMatch().getGroupValues().get(1), new String[]{"/"}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    this.msgTypeSet.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.log49", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (this.msgTypeSet.size() <= 0) {
            return null;
        }
        return this;
    }

    public final boolean isHandleMsgType(int i) {
        return this.msgTypeSet.contains(Integer.valueOf(i));
    }
}
