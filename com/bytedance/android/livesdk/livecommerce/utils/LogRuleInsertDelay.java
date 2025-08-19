package com.bytedance.android.livesdk.livecommerce.utils;

import X.C187W;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* loaded from: classes39.dex */
public final class LogRuleInsertDelay extends LogRule {
    public static final C187W Companion = new Object() { // from class: X.187W
    };
    public static final Lazy<Regex> RULE_CART_INSERT_DELAY_REGEX$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(81));
    public int delaySeconds;

    @Override // com.bytedance.android.livesdk.livecommerce.utils.LogRule
    public String getIntrinsicOn() {
        return "cart_insert_delay";
    }

    public final int getDelaySeconds() {
        return this.delaySeconds;
    }

    @Override // com.bytedance.android.livesdk.livecommerce.utils.LogRule
    public LogRule parse() {
        Unit unit;
        try {
            Companion.getClass();
            Regex value = RULE_CART_INSERT_DELAY_REGEX$delegate.getValue();
            String on = getOn();
            if (on == null) {
                on = "";
            }
            MatchResult matchResultFind$default = Regex.find$default(value, on, 0, 2, null);
            if (matchResultFind$default != null) {
                this.delaySeconds = Integer.parseInt(matchResultFind$default.getDestructured().getMatch().getGroupValues().get(1));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.log41", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (this.delaySeconds <= 0) {
            return null;
        }
        return this;
    }

    public final void setDelaySeconds(int i) {
        this.delaySeconds = i;
    }
}
