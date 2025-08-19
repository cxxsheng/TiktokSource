package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260370A2e;
import X.C264520AId;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class UserChorusInfo implements InterfaceC2508409lX {
    public static final C264520AId Companion = new C264520AId();
    public static final InterfaceC21248117ym<UserChorusInfo> META;
    public static final InterfaceC21252217zR meta_average_midi_score;
    public static final InterfaceC21252217zR meta_is_lead;
    public static final InterfaceC21252217zR meta_need_approach;
    public static final InterfaceC21252217zR meta_need_push_rtc;
    public static final InterfaceC21252217zR meta_order;
    public static final InterfaceC21252217zR meta_single_segment_midi_score;
    public static final InterfaceC21252217zR meta_user_id;

    @SerializedName("average_midi_score")
    public double _averageScore;

    @SerializedName("is_lead")
    public boolean _isLead;

    @SerializedName("need_approach")
    public Boolean _isNeedApproach;

    @SerializedName("need_push_rtc")
    public Boolean _isNeedPushRtc;

    @SerializedName("single_segment_midi_score")
    public double _midiScore;

    @SerializedName("order")
    public long _order;

    @SerializedName("user_id")
    public long _userId;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final double getAverageScore() {
        return this._averageScore;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final double getMidiScore() {
        return this._midiScore;
    }

    public final long getOrder() {
        return this._order;
    }

    public final long getUserId() {
        return this._userId;
    }

    public final double get_averageScore() {
        return this._averageScore;
    }

    public final boolean get_isLead() {
        return this._isLead;
    }

    public final Boolean get_isNeedApproach() {
        return this._isNeedApproach;
    }

    public final Boolean get_isNeedPushRtc() {
        return this._isNeedPushRtc;
    }

    public final double get_midiScore() {
        return this._midiScore;
    }

    public final long get_order() {
        return this._order;
    }

    public final long get_userId() {
        return this._userId;
    }

    public final boolean isLead() {
        return this._isLead;
    }

    public final Boolean isNeedApproach() {
        return this._isNeedApproach;
    }

    public final Boolean isNeedPushRtc() {
        return this._isNeedPushRtc;
    }

    public final void setAverageScore(double d) {
        this._averageScore = d;
    }

    public final void setLead(boolean z) {
        this._isLead = z;
    }

    public final void setMidiScore(double d) {
        this._midiScore = d;
    }

    public final void setNeedApproach(Boolean bool) {
        this._isNeedApproach = bool;
    }

    public final void setNeedPushRtc(Boolean bool) {
        this._isNeedPushRtc = bool;
    }

    public final void setOrder(long j) {
        this._order = j;
    }

    public final void setUserId(long j) {
        this._userId = j;
    }

    public final void set_averageScore(double d) {
        this._averageScore = d;
    }

    public final void set_isLead(boolean z) {
        this._isLead = z;
    }

    public final void set_isNeedApproach(Boolean bool) {
        this._isNeedApproach = bool;
    }

    public final void set_isNeedPushRtc(Boolean bool) {
        this._isNeedPushRtc = bool;
    }

    public final void set_midiScore(double d) {
        this._midiScore = d;
    }

    public final void set_order(long j) {
        this._order = j;
    }

    public final void set_userId(long j) {
        this._userId = j;
    }

    public UserChorusInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._isNeedPushRtc = Boolean.FALSE;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("order", 2, c0a2z, null);
        meta_order = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("need_push_rtc", 3, c260360A2d, null);
        meta_need_push_rtc = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("need_approach", 4, c260360A2d, null);
        meta_need_approach = c21247917yk4;
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("single_segment_midi_score", 5, c260370A2e, null);
        meta_single_segment_midi_score = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("is_lead", 7, c260360A2d, null);
        meta_is_lead = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("average_midi_score", 6, c260370A2e, null);
        meta_average_midi_score = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk6, c21247917yk5, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UserChorusInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.UserChorusInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(UserChorusInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserChorusInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._isNeedPushRtc = Boolean.FALSE;
        getDataNode().initWith(reader, META);
    }
}
