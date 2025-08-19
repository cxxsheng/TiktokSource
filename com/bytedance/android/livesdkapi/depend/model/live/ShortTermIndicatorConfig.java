package com.bytedance.android.livesdkapi.depend.model.live;

import X.C265150AKo;
import X.C265190AKs;
import X.C265240AKx;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes51.dex */
public final class ShortTermIndicatorConfig {

    @SerializedName("elements")
    public Map<Integer, C265240AKx> LIZ;

    @IgnoreProtoFieldCheck
    @SerializedName("forbidden_types_map")
    public Map<Integer, C265150AKo> LIZIZ;

    @IgnoreProtoFieldCheck
    @SerializedName("temp_state_condition_map")
    public Map<Integer, C265190AKs> LIZJ;

    @IgnoreProtoFieldCheck
    @SerializedName("temp_state_strategy")
    public Map<Integer, TempStateStrategy> LIZLLL;

    @IgnoreProtoFieldCheck
    @SerializedName("strategy_feat_whitelist")
    public List<String> LJ;

    @IgnoreProtoFieldCheck
    @SerializedName("temp_state_global_condition")
    public TempStateGlobalCondition LJFF;

    public static class TempStateGlobalCondition {

        @SerializedName("allow_count")
        public int allowCount;

        @SerializedName("duration_gap")
        public int durationGap;

        @SerializedName("ignore_strategy_types")
        public List<Integer> ignoreStrategyTypes;
    }

    public static class TempStateStrategy {

        @IgnoreProtoFieldCheck
        @SerializedName("short_touch_type")
        public int LIZ;

        @IgnoreProtoFieldCheck
        @SerializedName("strategy_map")
        public Map<Integer, TempStateStrategyInfo> LIZIZ;

        public static class TempStateStrategyInfo {

            @SerializedName("type")
            public TempStateType LIZ;

            @SerializedName("duration")
            public long LIZIZ;

            @SerializedName("strategy_method")
            public String strategy;
        }
    }

    public static class TempStateType {

        @SerializedName("priority")
        public int LIZ;

        @SerializedName("strategy_type")
        public int strategyType;
    }

    /* loaded from: classes27.dex */
    public enum ElementType {
        Unknown(0),
        CNYALuckyBox(1),
        DTaskLuckyBox(2),
        OfficialInteractiveLuckyBox(3),
        RegularLuckyBox(4),
        GiftVote(6),
        Lottery(7),
        CommerceRaffleTicket(8),
        PopularCard(10),
        LiveTC(22),
        CommerceLottery(27);

        public final int typeId;

        public static ElementType getByTypeId(int i) {
            for (ElementType elementType : values()) {
                if (elementType.typeId == i) {
                    return elementType;
                }
            }
            return null;
        }

        ElementType(int i) {
            this.typeId = i;
        }
    }
}
