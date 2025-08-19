package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2527709oe;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchData;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MatchData extends FlexModelBase<IMatchData> implements IMatchData, InterfaceC2508409lX, C07WH {
    public static final C2527709oe Companion = new Object() { // from class: X.09oe
    };
    public static final InterfaceC21248117ym<MatchData> META;
    public static final InterfaceC21252217zR meta_against;
    public static final InterfaceC21252217zR meta_match_group;
    public static final InterfaceC21252217zR meta_match_id;
    public static final InterfaceC21252217zR meta_match_id_str;
    public static final InterfaceC21252217zR meta_match_round;
    public static final InterfaceC21252217zR meta_match_status;
    public static final InterfaceC21252217zR meta_match_title;
    public static final InterfaceC21252217zR meta_started_time_unix;

    @SerializedName("against")
    public Against against;
    public NullableCachedModelProperty<Against> againstDelegate;
    public long currentPreviewVersion;

    @SerializedName("match_group")
    public String matchGroup;

    @SerializedName("match_id")
    public long matchId;

    @SerializedName("match_id_str")
    public final String matchIdStr;

    @SerializedName("match_round")
    public String matchRound;

    @SerializedName("match_status")
    public int matchStatus;

    @SerializedName("match_title")
    public String matchTitle;

    @SerializedName("started_time_unix")
    public Long startedTimeUnix;

    public final Against getAgainst() {
        return this.againstDelegate.getValue();
    }

    public final String getMatchGroup() {
        return (String) getDataNode().get(meta_match_group, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchData
    public long getMatchId() {
        return ((Long) getDataNode().get(meta_match_id, 0L)).longValue();
    }

    public final String getMatchIdStr() {
        return (String) getDataNode().get(meta_match_id_str, null);
    }

    public final String getMatchRound() {
        return (String) getDataNode().get(meta_match_round, "");
    }

    public final int getMatchStatus() {
        return ((Integer) getDataNode().get(meta_match_status, 0)).intValue();
    }

    public final String getMatchTitle() {
        return (String) getDataNode().get(meta_match_title, null);
    }

    public final Long getStartedTimeUnix() {
        return (Long) getDataNode().get(meta_started_time_unix, null);
    }

    public final void setAgainst(Against against) {
        this.againstDelegate.setValue(against);
    }

    public final void setMatchGroup(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_match_group, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.matchroom.IMatchData
    public void setMatchId(long j) {
        getDataNode().set(meta_match_id, Long.valueOf(j));
    }

    public final void setMatchRound(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_match_round, str);
    }

    public final void setMatchStatus(int i) {
        getDataNode().set(meta_match_status, Integer.valueOf(i));
    }

    public final void setMatchTitle(String str) {
        getDataNode().set(meta_match_title, str);
    }

    public final void setStartedTimeUnix(Long l) {
        getDataNode().set(meta_started_time_unix, l);
    }

    public final long getCurrentPreviewVersion() {
        return this.currentPreviewVersion;
    }

    public MatchData() {
        super(IMatchData.class);
        this.currentPreviewVersion = Long.MIN_VALUE;
        this.againstDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_against, null);
    }

    public final boolean isMatchBeforeStart() {
        if (getMatchStatus() != 1 && getMatchStatus() != 2) {
            return true;
        }
        return false;
    }

    public final String getPreviewStartTimeStr() {
        if (getStartedTimeUnix() != null) {
            Long startedTimeUnix = getStartedTimeUnix();
            Intrinsics.checkNotNull(startedTimeUnix);
            if (startedTimeUnix.longValue() > 0) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar();
                Long startedTimeUnix2 = getStartedTimeUnix();
                Intrinsics.checkNotNull(startedTimeUnix2);
                gregorianCalendar.setTime(new Date(startedTimeUnix2.longValue() * 1000));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(toZeroString(gregorianCalendar.get(11)));
                sb.append(':');
                sb.append(toZeroString(gregorianCalendar.get(12)));
                sb.append(" 开赛");
                return StringBuilderCache.release(sb);
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09oe] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("match_id", 1, c0a2z, null);
        meta_match_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("match_id_str", 19, c260390A2g, null);
        meta_match_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("match_title", 2, c260390A2g, null);
        meta_match_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("against", 3, new C21247617yh("webcast.data.Against"), AFLambdaS301S0000000_5.get$arr$(2580));
        meta_against = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("match_status", 18, C260330A2a.LIZJ, null);
        meta_match_status = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("started_time_unix", 20, c0a2z, null);
        meta_started_time_unix = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("match_group", 10, c260390A2g, null);
        meta_match_group = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("match_round", 11, c260390A2g, null);
        meta_match_round = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ToutiaoMatchData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(MatchData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setCurrentPreviewVersion(long j) {
        this.currentPreviewVersion = j;
    }

    private final String toZeroString(int i) {
        if (i <= 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.currentPreviewVersion = Long.MIN_VALUE;
        this.againstDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_against, null);
        getDataNode().initWith(reader, META);
    }
}
