package com.bytedance.android.shopping.api.ligo.strategy.eventprocess.rule;

import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionDsl;
import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionSchedulerDsl;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class EventProcessRuleDsl {

    @SerializedName("version")
    public int LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName("biz_name")
    public String LIZJ;

    @SerializedName("rule_name")
    public String LIZLLL;

    @SerializedName("rule_v1")
    public RuleV1 LJ;

    @SerializedName("rule_v2")
    public RuleV2 LJFF;

    @SerializedName("rule_v3")
    public RuleV3 LJI;

    @SerializedName("desc")
    public String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EventProcessRuleDsl)) {
            return false;
        }
        EventProcessRuleDsl eventProcessRuleDsl = (EventProcessRuleDsl) obj;
        return this.LIZ == eventProcessRuleDsl.LIZ && this.LIZIZ == eventProcessRuleDsl.LIZIZ && Intrinsics.areEqual(this.LIZJ, eventProcessRuleDsl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, eventProcessRuleDsl.LIZLLL) && Intrinsics.areEqual(this.LJ, eventProcessRuleDsl.LJ) && Intrinsics.areEqual(this.LJFF, eventProcessRuleDsl.LJFF) && Intrinsics.areEqual(this.LJI, eventProcessRuleDsl.LJI) && Intrinsics.areEqual(this.LJII, eventProcessRuleDsl.LJII);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RuleV1 ruleV1 = this.LJ;
        int iHashCode3 = (iHashCode2 + (ruleV1 == null ? 0 : ruleV1.hashCode())) * 31;
        RuleV2 ruleV2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (ruleV2 == null ? 0 : ruleV2.hashCode())) * 31;
        RuleV3 ruleV3 = this.LJI;
        int iHashCode5 = (iHashCode4 + (ruleV3 == null ? 0 : ruleV3.hashCode())) * 31;
        String str3 = this.LJII;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventProcessRuleDsl(version=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", bizName=");
        sb.append(this.LIZJ);
        sb.append(", ruleName=");
        sb.append(this.LIZLLL);
        sb.append(", ruleV1=");
        sb.append(this.LJ);
        sb.append(", ruleV2=");
        sb.append(this.LJFF);
        sb.append(", ruleV3=");
        sb.append(this.LJI);
        sb.append(", desc=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class RuleV1 {

        @SerializedName("trigger_event")
        public String LIZ;

        @SerializedName("trigger_action")
        public String LIZIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RuleV1)) {
                return false;
            }
            RuleV1 ruleV1 = (RuleV1) obj;
            return Intrinsics.areEqual(this.LIZ, ruleV1.LIZ) && Intrinsics.areEqual(this.LIZIZ, ruleV1.LIZIZ);
        }

        public final int hashCode() {
            String str = this.LIZ;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.LIZIZ;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RuleV1(triggerEvent=");
            sb.append(this.LIZ);
            sb.append(", triggerAction=");
            sb.append(this.LIZIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getTriggerAction() {
            return this.LIZIZ;
        }

        public final String getTriggerEvent() {
            return this.LIZ;
        }

        public RuleV1() {
            this(null, null);
        }

        public RuleV1(String str, String str2) {
            this.LIZ = str;
            this.LIZIZ = str2;
        }
    }

    public static final class RuleV2 {

        @SerializedName("trigger_event")
        public EventDefineDsl LIZ;

        @SerializedName("trigger_action")
        public LigoDecisionDsl LIZIZ;

        @SerializedName("scheduler")
        public LigoDecisionSchedulerDsl LIZJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RuleV2)) {
                return false;
            }
            RuleV2 ruleV2 = (RuleV2) obj;
            return Intrinsics.areEqual(this.LIZ, ruleV2.LIZ) && Intrinsics.areEqual(this.LIZIZ, ruleV2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, ruleV2.LIZJ);
        }

        public final int hashCode() {
            EventDefineDsl eventDefineDsl = this.LIZ;
            int iHashCode = (eventDefineDsl == null ? 0 : eventDefineDsl.hashCode()) * 31;
            LigoDecisionDsl ligoDecisionDsl = this.LIZIZ;
            int iHashCode2 = (iHashCode + (ligoDecisionDsl == null ? 0 : ligoDecisionDsl.hashCode())) * 31;
            LigoDecisionSchedulerDsl ligoDecisionSchedulerDsl = this.LIZJ;
            return iHashCode2 + (ligoDecisionSchedulerDsl != null ? ligoDecisionSchedulerDsl.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RuleV2(triggerEvent=");
            sb.append(this.LIZ);
            sb.append(", triggerAction=");
            sb.append(this.LIZIZ);
            sb.append(", scheduler=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final LigoDecisionSchedulerDsl getScheduler() {
            return this.LIZJ;
        }

        public final LigoDecisionDsl getTriggerAction() {
            return this.LIZIZ;
        }

        public final EventDefineDsl getTriggerEvent() {
            return this.LIZ;
        }

        public RuleV2() {
            this(null, null, null);
        }

        public RuleV2(EventDefineDsl eventDefineDsl, LigoDecisionDsl ligoDecisionDsl, LigoDecisionSchedulerDsl ligoDecisionSchedulerDsl) {
            this.LIZ = eventDefineDsl;
            this.LIZIZ = ligoDecisionDsl;
            this.LIZJ = ligoDecisionSchedulerDsl;
        }
    }

    public static final class RuleV3 {

        @SerializedName("event_define")
        public List<EventDefineDsl> LIZ;

        @SerializedName("within")
        public EventProcessRangeDsl LIZIZ;

        @SerializedName("decision")
        public LigoDecisionDsl LIZJ;

        @SerializedName("scheduler")
        public LigoDecisionSchedulerDsl LIZLLL;

        @SerializedName("decision_params_pattern")
        public List<DecisionParamsPatternDsl> LJ;

        @SerializedName("event_pattern_list")
        public List<EventPatternDsl> LJFF;

        @SerializedName("instant_match")
        public boolean LJI;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RuleV3)) {
                return false;
            }
            RuleV3 ruleV3 = (RuleV3) obj;
            return Intrinsics.areEqual(this.LIZ, ruleV3.LIZ) && Intrinsics.areEqual(this.LIZIZ, ruleV3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, ruleV3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, ruleV3.LIZLLL) && Intrinsics.areEqual(this.LJ, ruleV3.LJ) && Intrinsics.areEqual(this.LJFF, ruleV3.LJFF) && this.LJI == ruleV3.LJI;
        }

        public final int hashCode() {
            List<EventDefineDsl> list = this.LIZ;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            EventProcessRangeDsl eventProcessRangeDsl = this.LIZIZ;
            int iHashCode2 = (iHashCode + (eventProcessRangeDsl == null ? 0 : eventProcessRangeDsl.hashCode())) * 31;
            LigoDecisionDsl ligoDecisionDsl = this.LIZJ;
            int iHashCode3 = (iHashCode2 + (ligoDecisionDsl == null ? 0 : ligoDecisionDsl.hashCode())) * 31;
            LigoDecisionSchedulerDsl ligoDecisionSchedulerDsl = this.LIZLLL;
            int iHashCode4 = (iHashCode3 + (ligoDecisionSchedulerDsl == null ? 0 : ligoDecisionSchedulerDsl.hashCode())) * 31;
            List<DecisionParamsPatternDsl> list2 = this.LJ;
            int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<EventPatternDsl> list3 = this.LJFF;
            return ((iHashCode5 + (list3 != null ? list3.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RuleV3(eventDefine=");
            sb.append(this.LIZ);
            sb.append(", within=");
            sb.append(this.LIZIZ);
            sb.append(", decision=");
            sb.append(this.LIZJ);
            sb.append(", scheduler=");
            sb.append(this.LIZLLL);
            sb.append(", decisionParamsPattern=");
            sb.append(this.LJ);
            sb.append(", eventPatternList=");
            sb.append(this.LJFF);
            sb.append(", instantMatch=");
            sb.append(this.LJI);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final LigoDecisionDsl getDecision() {
            return this.LIZJ;
        }

        public final List<DecisionParamsPatternDsl> getDecisionParamsPattern() {
            return this.LJ;
        }

        public final List<EventDefineDsl> getEventDefine() {
            return this.LIZ;
        }

        public final List<EventPatternDsl> getEventPatternList() {
            return this.LJFF;
        }

        public final boolean getInstantMatch() {
            return this.LJI;
        }

        public final LigoDecisionSchedulerDsl getScheduler() {
            return this.LIZLLL;
        }

        public final EventProcessRangeDsl getWithin() {
            return this.LIZIZ;
        }

        public RuleV3() {
            this(null, null, null, null, null, null, true);
        }

        public RuleV3(List<EventDefineDsl> list, EventProcessRangeDsl eventProcessRangeDsl, LigoDecisionDsl ligoDecisionDsl, LigoDecisionSchedulerDsl ligoDecisionSchedulerDsl, List<DecisionParamsPatternDsl> list2, List<EventPatternDsl> list3, boolean z) {
            this.LIZ = list;
            this.LIZIZ = eventProcessRangeDsl;
            this.LIZJ = ligoDecisionDsl;
            this.LIZLLL = ligoDecisionSchedulerDsl;
            this.LJ = list2;
            this.LJFF = list3;
            this.LJI = z;
        }
    }

    public final String getBizName() {
        return this.LIZJ;
    }

    public final String getRuleName() {
        return this.LIZLLL;
    }

    public final RuleV1 getRuleV1() {
        return this.LJ;
    }

    public final RuleV2 getRuleV2() {
        return this.LJFF;
    }

    public final RuleV3 getRuleV3() {
        return this.LJI;
    }

    public final int getType() {
        return this.LIZIZ;
    }

    public final int getVersion() {
        return this.LIZ;
    }

    public EventProcessRuleDsl() {
        this(0, 0, null, null, null, null, null, null);
    }

    public EventProcessRuleDsl(int i, int i2, String str, String str2, RuleV1 ruleV1, RuleV2 ruleV2, RuleV3 ruleV3, String str3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = ruleV1;
        this.LJFF = ruleV2;
        this.LJI = ruleV3;
        this.LJII = str3;
    }
}
