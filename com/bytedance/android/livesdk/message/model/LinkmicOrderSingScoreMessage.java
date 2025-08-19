package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2407909Ow;
import X.C2408009Ox;
import X.C2408109Oy;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ILinkmicOrderSingScoreContent;
import com.bytedance.android.live.base.model.message.ILinkmicOrderSingScoreMessage;
import com.bytedance.android.live.base.model.message.IOrderSingUserScore;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.MicrophoneType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicOrderSingScoreMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicOrderSingScoreMessage extends BaseLiveMessage implements ILinkmicOrderSingScoreMessage, FlexModel.Delegated<ILinkmicOrderSingScoreMessage> {
    public static final C2408109Oy Companion = new C2408109Oy();
    public static final InterfaceC21248117ym<LinkmicOrderSingScoreMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_order_sing_score_content;

    @SerializedName("order_sing_score_content")
    public LinkmicOrderSingScoreContent _orderSingScoreContent;
    public final transient FlexModelDelegate<ILinkmicOrderSingScoreMessage> delegate;

    @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingScoreMessage
    public LinkmicOrderSingScoreContent getOrderSingScoreContent() {
        return this._orderSingScoreContent;
    }

    public final LinkmicOrderSingScoreContent get_orderSingScoreContent() {
        return this._orderSingScoreContent;
    }

    public void setOrderSingScoreContent(LinkmicOrderSingScoreContent linkmicOrderSingScoreContent) {
        this._orderSingScoreContent = linkmicOrderSingScoreContent;
    }

    public final void set_orderSingScoreContent(LinkmicOrderSingScoreContent linkmicOrderSingScoreContent) {
        this._orderSingScoreContent = linkmicOrderSingScoreContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkmicOrderSingScoreMessage> getDelegate() {
        return this.delegate;
    }

    @ProtoMessage("webcast.im.LinkmicOrderSingScoreContent")
    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public static final class LinkmicOrderSingScoreContent extends FlexModelBase<ILinkmicOrderSingScoreContent> implements ILinkmicOrderSingScoreContent, InterfaceC2508409lX, C07WH {
        public static final C2408009Ox Companion = new C2408009Ox();
        public static final InterfaceC21248117ym<LinkmicOrderSingScoreContent> META;
        public static final InterfaceC21252217zR meta_user_score;

        @SerializedName("user_score")
        public OrderSingUserScore userScore;
        public NullableCachedModelProperty<OrderSingUserScore> userScoreDelegate;

        @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingScoreContent
        public OrderSingUserScore getUserScore() {
            return this.userScoreDelegate.getValue();
        }

        public void setUserScore(OrderSingUserScore orderSingUserScore) {
            this.userScoreDelegate.setValue(orderSingUserScore);
        }

        @ProtoMessage("webcast.im.OrderSingUserScore")
        @JsonAdapter(FlexModelTypeAdapterFactory.class)
        public static final class OrderSingUserScore extends FlexModelBase<IOrderSingUserScore> implements IOrderSingUserScore, InterfaceC2508409lX, C07WH {
            public static final C2407909Ow Companion = new C2407909Ow();
            public static final InterfaceC21248117ym<OrderSingUserScore> META;
            public static final InterfaceC21252217zR meta_current_round_mic_count;
            public static final InterfaceC21252217zR meta_current_score;
            public static final InterfaceC21252217zR meta_current_task_microphone_type;
            public static final InterfaceC21252217zR meta_golden_microphone_num;
            public static final InterfaceC21252217zR meta_need_score_to_next;
            public static final InterfaceC21252217zR meta_open_id;
            public static final InterfaceC21252217zR meta_order_sing_stage;
            public static final InterfaceC21252217zR meta_silver_microphone_num;
            public static final InterfaceC21252217zR meta_title_sponsor;
            public static final InterfaceC21252217zR meta_user_id;

            @SerializedName("open_id")
            public final String _openId;

            @SerializedName("user_id")
            public long _userId;

            @SerializedName("current_round_mic_count")
            public long currentRoundMicCount;

            @SerializedName("current_score")
            public int currentScore;

            @SerializedName("current_task_microphone_type")
            public int currentTaskMicrophoneType;

            @SerializedName("golden_microphone_num")
            public int goldenMicrophoneNum;

            @SerializedName("need_score_to_next")
            public int needScoreToNext;

            @SerializedName("order_sing_stage")
            public int orderSingStage;

            @SerializedName("silver_microphone_num")
            public int silverMicrophoneNum;

            @SerializedName("title_sponsor")
            public IBaseUser titleSponsor;
            public NullableCachedModelProperty<IBaseUser> titleSponsorDelegate;

            @Override // com.bytedance.android.live.base.model.message.IOrderSingUserScore
            public long getCurrentRoundMicCount() {
                return ((Long) getDataNode().get(meta_current_round_mic_count, 0L)).longValue();
            }

            @Override // com.bytedance.android.live.base.model.message.IOrderSingUserScore
            public int getCurrentScore() {
                Long l = (Long) getDataNode().get(meta_current_score, 0L);
                return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
            }

            @Override // com.bytedance.android.live.base.model.message.IOrderSingUserScore
            public int getGoldenMicrophoneNum() {
                Long l = (Long) getDataNode().get(meta_golden_microphone_num, 0L);
                return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
            }

            @Override // com.bytedance.android.live.base.model.message.IOrderSingUserScore
            public int getNeedScoreToNext() {
                Long l = (Long) getDataNode().get(meta_need_score_to_next, 0L);
                return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
            }

            @Override // com.bytedance.android.live.base.model.message.IOrderSingUserScore
            public int getOrderSingStage() {
                return ((Integer) getDataNode().get(meta_order_sing_stage, 0)).intValue();
            }

            @Override // com.bytedance.android.live.base.model.message.IOrderSingUserScore
            public int getSilverMicrophoneNum() {
                Long l = (Long) getDataNode().get(meta_silver_microphone_num, 0L);
                return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
            }

            @Override // com.bytedance.android.live.base.model.message.IOrderSingUserScore
            public IBaseUser getTitleSponsor() {
                return this.titleSponsorDelegate.getValue();
            }

            public final String get_openId() {
                return (String) getDataNode().get(meta_open_id, "");
            }

            public final long get_userId() {
                return ((Long) getDataNode().get(meta_user_id, 0L)).longValue();
            }

            public void setCurrentRoundMicCount(long j) {
                getDataNode().set(meta_current_round_mic_count, Long.valueOf(j));
            }

            public void setCurrentScore(int i) {
                getDataNode().set(meta_current_score, Long.valueOf(i));
            }

            public void setCurrentTaskMicrophoneType(int i) {
                getDataNode().set(meta_current_task_microphone_type, Integer.valueOf(i));
            }

            public void setGoldenMicrophoneNum(int i) {
                getDataNode().set(meta_golden_microphone_num, Long.valueOf(i));
            }

            public void setNeedScoreToNext(int i) {
                getDataNode().set(meta_need_score_to_next, Long.valueOf(i));
            }

            public void setOrderSingStage(int i) {
                getDataNode().set(meta_order_sing_stage, Integer.valueOf(i));
            }

            public void setSilverMicrophoneNum(int i) {
                getDataNode().set(meta_silver_microphone_num, Long.valueOf(i));
            }

            @Override // com.bytedance.android.live.base.model.message.IOrderSingUserScore
            public void setTitleSponsor(IBaseUser iBaseUser) {
                this.titleSponsorDelegate.setValue(iBaseUser);
            }

            public final void set_userId(long j) {
                getDataNode().set(meta_user_id, Long.valueOf(j));
            }

            public OrderSingUserScore() {
                super(IOrderSingUserScore.class);
                this.titleSponsorDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_title_sponsor, null);
            }

            @Override // com.bytedance.android.live.base.model.message.IOrderSingUserScore
            public int getCurrentTaskMicrophoneType() {
                return ((Integer) getDataNode().get(meta_current_task_microphone_type, Integer.valueOf(MicrophoneType.Unknown.ordinal()))).intValue();
            }

            @Override // com.bytedance.android.live.base.model.message.IOrderSingUserScore
            public String getUserIdString() {
                return UserIdCompat.Companion.userId(Long.valueOf(get_userId()), get_openId());
            }

            static {
                C0A2Z c0a2z = C0A2Z.LIZJ;
                C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
                meta_user_id = c21247917yk;
                C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
                meta_open_id = c21247917yk2;
                C21247917yk c21247917yk3 = new C21247917yk("silver_microphone_num", 2, c0a2z, null);
                meta_silver_microphone_num = c21247917yk3;
                C21247917yk c21247917yk4 = new C21247917yk("golden_microphone_num", 3, c0a2z, null);
                meta_golden_microphone_num = c21247917yk4;
                C260330A2a c260330A2a = C260330A2a.LIZJ;
                C21247917yk c21247917yk5 = new C21247917yk("current_task_microphone_type", 4, c260330A2a, null);
                meta_current_task_microphone_type = c21247917yk5;
                C21247917yk c21247917yk6 = new C21247917yk("current_score", 5, c0a2z, null);
                meta_current_score = c21247917yk6;
                C21247917yk c21247917yk7 = new C21247917yk("need_score_to_next", 6, c0a2z, null);
                meta_need_score_to_next = c21247917yk7;
                C21247917yk c21247917yk8 = new C21247917yk("order_sing_stage", 7, c260330A2a, null);
                meta_order_sing_stage = c21247917yk8;
                C21247917yk c21247917yk9 = new C21247917yk("current_round_mic_count", 8, c0a2z, null);
                meta_current_round_mic_count = c21247917yk9;
                C21247917yk c21247917yk10 = new C21247917yk("title_sponsor", 9, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1908));
                meta_title_sponsor = c21247917yk10;
                int i = 0;
                InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk8, c21247917yk, c21247917yk2, c21247917yk9, c21247917yk4, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk7};
                AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OrderSingUserScore.class));
                C21247617yh c21247617yh = new C21247617yh("webcast.im.OrderSingUserScore");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                do {
                    InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                    if (interfaceC21252217zR instanceof C21247917yk) {
                        arrayList2.add(interfaceC21252217zR);
                    }
                    i++;
                } while (i < 10);
                META = new C21247817yj(OrderSingUserScore.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public OrderSingUserScore(ProtoReader reader) {
                this();
                Intrinsics.checkNotNullParameter(reader, "reader");
                this.titleSponsorDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_title_sponsor, null);
                getDataNode().initWith(reader, META);
            }
        }

        public LinkmicOrderSingScoreContent() {
            super(ILinkmicOrderSingScoreContent.class);
            this.userScoreDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_user_score, null);
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("user_score", 1, new C21247617yh("webcast.im.OrderSingUserScore"), AFLambdaS301S0000000_5.get$arr$(1907));
            meta_user_score = c21247917yk;
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicOrderSingScoreContent.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicOrderSingScoreContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            META = new C21247817yj(LinkmicOrderSingScoreContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public LinkmicOrderSingScoreContent(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.userScoreDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_user_score, null);
            getDataNode().initWith(reader, META);
        }
    }

    public LinkmicOrderSingScoreMessage() {
        this.type = MessageType.LINK_MIC_ORDER_SING_SCORE_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicOrderSingScoreMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("order_sing_score_content", 2, new C21247617yh("webcast.im.LinkmicOrderSingScoreContent"), AFLambdaS301S0000000_5.get$arr$(1906));
        meta_order_sing_score_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1905));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicOrderSingScoreMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicOrderSingScoreMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkmicOrderSingScoreMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingScoreMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicOrderSingScoreMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.base.model.message.ILinkmicOrderSingScoreMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicOrderSingScoreMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicOrderSingScoreMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LINK_MIC_ORDER_SING_SCORE_MESSAGE;
        this.delegate = new FlexModelDelegate<>(ILinkmicOrderSingScoreMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
