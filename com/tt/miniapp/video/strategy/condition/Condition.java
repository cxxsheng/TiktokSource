package com.tt.miniapp.video.strategy.condition;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.util.GsonUtil;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class Condition {
    public static final Companion Companion = new Companion();
    public final Constraint constraint;
    public final String key;

    private final Constraint component2() {
        return this.constraint;
    }

    private Object[] getObjects() {
        return new Object[]{this.key, this.constraint};
    }

    public final Condition copy(String key, Constraint constraint) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        return new Condition(key, constraint);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Condition) {
            return CheckNpe.checkEqual(((Condition) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Condition:%s,%s", getObjects());
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean match(List<String> param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.constraint.match(param);
    }

    public final boolean match(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return match(CollectionsKt__CollectionsJVMKt.listOf(param));
    }

    public Condition(String key, Constraint constraint) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        this.key = key;
        this.constraint = constraint;
    }

    public static final class Companion {
        public final Condition parse(String key, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (jSONObject == null) {
                return null;
            }
            try {
                return new Condition(key, (Constraint) GsonUtil.INSTANCE.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), Constraint.class));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.str.condition.Condition$Companion", "pa", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }
}
