package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2486009hv;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class Against implements InterfaceC2508409lX {
    public static final C2486009hv Companion = new Object() { // from class: X.09hv
    };
    public static final InterfaceC21248117ym<Against> META;
    public static final InterfaceC21252217zR meta_basketball_stage;
    public static final InterfaceC21252217zR meta_current_goal_stage;
    public static final InterfaceC21252217zR meta_diff_sei2abs_second;
    public static final InterfaceC21252217zR meta_esport_stage;
    public static final InterfaceC21252217zR meta_final_goal_stage;
    public static final InterfaceC21252217zR meta_left_goal;
    public static final InterfaceC21252217zR meta_left_goal_stage_detail;
    public static final InterfaceC21252217zR meta_left_logo;
    public static final InterfaceC21252217zR meta_left_name;
    public static final InterfaceC21252217zR meta_left_score_detail;
    public static final InterfaceC21252217zR meta_left_team_id;
    public static final InterfaceC21252217zR meta_right_goal;
    public static final InterfaceC21252217zR meta_right_goal_stage_detail;
    public static final InterfaceC21252217zR meta_right_logo;
    public static final InterfaceC21252217zR meta_right_name;
    public static final InterfaceC21252217zR meta_right_score_detail;
    public static final InterfaceC21252217zR meta_right_team_id;
    public static final InterfaceC21252217zR meta_timestamp;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("basketball_stage")
    public BasketballStage _basketCurrentGoalStage;

    @SerializedName("current_goal_stage")
    public int _currentGoalStage;

    @SerializedName("diff_sei2abs_second")
    public long _diffSei2absSecond;

    @SerializedName("esport_stage")
    public ESportsStage _esportCurrentGoalStage;

    @SerializedName("final_goal_stage")
    public int _finalGoalStage;

    @SerializedName("left_goal")
    public String _leftGoal;

    @SerializedName("left_goal_stage_detail")
    public GoalStageDetail _leftGoalStageDetail;

    @SerializedName("left_logo")
    public IImageModel _leftLogo;

    @SerializedName("left_name")
    public String _leftName;

    @SerializedName("left_score_detail")
    public BasketBallGoalStageDetail _leftScoreDetail;

    @SerializedName("right_goal")
    public String _rightGoal;

    @SerializedName("right_goal_stage_detail")
    public GoalStageDetail _rightGoalStageDetail;

    @SerializedName("right_logo")
    public IImageModel _rightLogo;

    @SerializedName("right_name")
    public String _rightName;

    @SerializedName("right_score_detail")
    public BasketBallGoalStageDetail _rightScoreDetail;

    @SerializedName("timestamp")
    public long _timestamp;

    @SerializedName("version")
    public long _version;
    public transient FlexDataNode dataNode;

    @SerializedName("left_team_id")
    public long leftTeamId;

    @SerializedName("right_team_id")
    public long rightTeamId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Against(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final BasketballStage getBasketCurrentGoalStage() {
        return this._basketCurrentGoalStage;
    }

    public final int getCurrentGoalStage() {
        return this._currentGoalStage;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final long getDiffSei2absSecond() {
        return this._diffSei2absSecond;
    }

    public final ESportsStage getEsportCurrentGoalStage() {
        return this._esportCurrentGoalStage;
    }

    public final int getFinalGoalStage() {
        return this._finalGoalStage;
    }

    public final String getLeftGoal() {
        return this._leftGoal;
    }

    public final GoalStageDetail getLeftGoalStageDetail() {
        return this._leftGoalStageDetail;
    }

    public final IImageModel getLeftLogo() {
        return this._leftLogo;
    }

    public final String getLeftName() {
        return this._leftName;
    }

    public final BasketBallGoalStageDetail getLeftScoreDetail() {
        return this._leftScoreDetail;
    }

    public final String getRightGoal() {
        return this._rightGoal;
    }

    public final GoalStageDetail getRightGoalStageDetail() {
        return this._rightGoalStageDetail;
    }

    public final IImageModel getRightLogo() {
        return this._rightLogo;
    }

    public final String getRightName() {
        return this._rightName;
    }

    public final BasketBallGoalStageDetail getRightScoreDetail() {
        return this._rightScoreDetail;
    }

    public final long getTimestamp() {
        return this._timestamp;
    }

    public final long getVersion() {
        return this._version;
    }

    public final BasketballStage get_basketCurrentGoalStage() {
        return this._basketCurrentGoalStage;
    }

    public final int get_currentGoalStage() {
        return this._currentGoalStage;
    }

    public final long get_diffSei2absSecond() {
        return this._diffSei2absSecond;
    }

    public final ESportsStage get_esportCurrentGoalStage() {
        return this._esportCurrentGoalStage;
    }

    public final int get_finalGoalStage() {
        return this._finalGoalStage;
    }

    public final String get_leftGoal() {
        return this._leftGoal;
    }

    public final GoalStageDetail get_leftGoalStageDetail() {
        return this._leftGoalStageDetail;
    }

    public final IImageModel get_leftLogo() {
        return this._leftLogo;
    }

    public final String get_leftName() {
        return this._leftName;
    }

    public final BasketBallGoalStageDetail get_leftScoreDetail() {
        return this._leftScoreDetail;
    }

    public final String get_rightGoal() {
        return this._rightGoal;
    }

    public final GoalStageDetail get_rightGoalStageDetail() {
        return this._rightGoalStageDetail;
    }

    public final IImageModel get_rightLogo() {
        return this._rightLogo;
    }

    public final String get_rightName() {
        return this._rightName;
    }

    public final BasketBallGoalStageDetail get_rightScoreDetail() {
        return this._rightScoreDetail;
    }

    public final long get_timestamp() {
        return this._timestamp;
    }

    public final long get_version() {
        return this._version;
    }

    public final void setBasketCurrentGoalStage(BasketballStage basketballStage) {
        this._basketCurrentGoalStage = basketballStage;
    }

    public final void setCurrentGoalStage(int i) {
        this._currentGoalStage = i;
    }

    public final void setDiffSei2absSecond(long j) {
        this._diffSei2absSecond = j;
    }

    public final void setEsportCurrentGoalStage(ESportsStage eSportsStage) {
        this._esportCurrentGoalStage = eSportsStage;
    }

    public final void setFinalGoalStage(int i) {
        this._finalGoalStage = i;
    }

    public final void setLeftGoal(String str) {
        this._leftGoal = str;
    }

    public final void setLeftGoalStageDetail(GoalStageDetail goalStageDetail) {
        this._leftGoalStageDetail = goalStageDetail;
    }

    public final void setLeftLogo(IImageModel iImageModel) {
        this._leftLogo = iImageModel;
    }

    public final void setLeftName(String str) {
        this._leftName = str;
    }

    public final void setLeftScoreDetail(BasketBallGoalStageDetail basketBallGoalStageDetail) {
        this._leftScoreDetail = basketBallGoalStageDetail;
    }

    public final void setRightGoal(String str) {
        this._rightGoal = str;
    }

    public final void setRightGoalStageDetail(GoalStageDetail goalStageDetail) {
        this._rightGoalStageDetail = goalStageDetail;
    }

    public final void setRightLogo(IImageModel iImageModel) {
        this._rightLogo = iImageModel;
    }

    public final void setRightName(String str) {
        this._rightName = str;
    }

    public final void setRightScoreDetail(BasketBallGoalStageDetail basketBallGoalStageDetail) {
        this._rightScoreDetail = basketBallGoalStageDetail;
    }

    public final void setTimestamp(long j) {
        this._timestamp = j;
    }

    public final void setVersion(long j) {
        this._version = j;
    }

    public final void set_basketCurrentGoalStage(BasketballStage basketballStage) {
        this._basketCurrentGoalStage = basketballStage;
    }

    public final void set_currentGoalStage(int i) {
        this._currentGoalStage = i;
    }

    public final void set_diffSei2absSecond(long j) {
        this._diffSei2absSecond = j;
    }

    public final void set_esportCurrentGoalStage(ESportsStage eSportsStage) {
        this._esportCurrentGoalStage = eSportsStage;
    }

    public final void set_finalGoalStage(int i) {
        this._finalGoalStage = i;
    }

    public final void set_leftGoal(String str) {
        this._leftGoal = str;
    }

    public final void set_leftGoalStageDetail(GoalStageDetail goalStageDetail) {
        this._leftGoalStageDetail = goalStageDetail;
    }

    public final void set_leftLogo(IImageModel iImageModel) {
        this._leftLogo = iImageModel;
    }

    public final void set_leftName(String str) {
        this._leftName = str;
    }

    public final void set_leftScoreDetail(BasketBallGoalStageDetail basketBallGoalStageDetail) {
        this._leftScoreDetail = basketBallGoalStageDetail;
    }

    public final void set_rightGoal(String str) {
        this._rightGoal = str;
    }

    public final void set_rightGoalStageDetail(GoalStageDetail goalStageDetail) {
        this._rightGoalStageDetail = goalStageDetail;
    }

    public final void set_rightLogo(IImageModel iImageModel) {
        this._rightLogo = iImageModel;
    }

    public final void set_rightName(String str) {
        this._rightName = str;
    }

    public final void set_rightScoreDetail(BasketBallGoalStageDetail basketBallGoalStageDetail) {
        this._rightScoreDetail = basketBallGoalStageDetail;
    }

    public final void set_timestamp(long j) {
        this._timestamp = j;
    }

    public final void set_version(long j) {
        this._version = j;
    }

    public Against() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final long getTimestampMill() {
        return (getTimestamp() + getDiffSei2absSecond()) * 1000;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09hv] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("left_name", 1, c260390A2g, null);
        meta_left_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("left_logo", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2495));
        meta_left_logo = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("left_goal", 3, c260390A2g, null);
        meta_left_goal = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("right_name", 6, c260390A2g, null);
        meta_right_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("right_logo", 7, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2498));
        meta_right_logo = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("right_goal", 8, c260390A2g, null);
        meta_right_goal = c21247917yk6;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("timestamp", 11, c0a2z, null);
        meta_timestamp = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("diff_sei2abs_second", 15, c0a2z, null);
        meta_diff_sei2abs_second = c21247917yk8;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("final_goal_stage", 16, c260330A2a, null);
        meta_final_goal_stage = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("current_goal_stage", 17, c260330A2a, null);
        meta_current_goal_stage = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("version", 12, c0a2z, null);
        meta_version = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("left_team_id", 13, c0a2z, null);
        meta_left_team_id = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("right_team_id", 14, c0a2z, null);
        meta_right_team_id = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("left_goal_stage_detail", 5, new C21247617yh("webcast.data.GoalStageDetail"), AFLambdaS301S0000000_5.get$arr$(2494));
        meta_left_goal_stage_detail = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("right_goal_stage_detail", 10, new C21247617yh("webcast.data.GoalStageDetail"), AFLambdaS301S0000000_5.get$arr$(2497));
        meta_right_goal_stage_detail = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("basketball_stage", 24, new C21247617yh("webcast.data.BasketballStage"), AFLambdaS301S0000000_5.get$arr$(2492));
        meta_basketball_stage = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("esport_stage", 25, new C21247617yh("webcast.data.ESportsStage"), AFLambdaS301S0000000_5.get$arr$(2493));
        meta_esport_stage = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("left_score_detail", 22, new C21247617yh("webcast.data.BasketBallGoalStageDetail"), AFLambdaS301S0000000_5.get$arr$(2496));
        meta_left_score_detail = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("right_score_detail", 23, new C21247617yh("webcast.data.BasketBallGoalStageDetail"), AFLambdaS301S0000000_5.get$arr$(2499));
        meta_right_score_detail = c21247917yk19;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk8, c21247917yk5, c21247917yk4, c21247917yk9, c21247917yk10, c21247917yk15, c21247917yk11, c21247917yk13, c21247917yk16, c21247917yk17, c21247917yk, c21247917yk6, c21247917yk12, c21247917yk2, c21247917yk19, c21247917yk18, c21247917yk14, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Against.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Against");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 19);
        META = new C21247717yi(Against.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
