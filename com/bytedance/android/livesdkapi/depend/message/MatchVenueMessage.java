package com.bytedance.android.livesdkapi.depend.message;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2483409hV;
import X.C2483509hW;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.MatchVenueMessage")
/* loaded from: classes51.dex */
public final class MatchVenueMessage extends BaseLiveMessage implements InterfaceC2508409lX {
    public static final C2483409hV Companion = new C2483409hV();
    public static final InterfaceC21248117ym<MatchVenueMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_football_talking;
    public static final InterfaceC21252217zR meta_hot_live;
    public static final InterfaceC21252217zR meta_match_reservation;
    public static final InterfaceC21252217zR meta_popular_star;
    public static final InterfaceC21252217zR meta_team_reservation;
    public static final InterfaceC21252217zR meta_venue_info;
    public static final InterfaceC21252217zR meta_video_card;
    public transient FlexDataNode dataNode;

    @SerializedName("football_talking")
    public FootballTalkingModule footballTalking;

    @SerializedName("hot_live")
    public HotLiveModule hotLive;

    @SerializedName("match_reservation")
    public MatchReservationModule matchReservation;

    @SerializedName("popular_star")
    public PopularStarModule popularStar;

    @SerializedName("team_reservation")
    public MatchReservationModule teamReservation;

    @SerializedName("venue_info")
    public C2483509hW venueInfo;

    @SerializedName("video_card")
    public VideoCardModule videoCard;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public MatchVenueMessage() {
        this.type = MessageType.MATCH_VENUE_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("video_card", 1, new C21247617yh("webcast.im.VideoCardModule"), AFLambdaS301S0000000_5.get$arr$(2439));
        meta_video_card = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("match_reservation", 2, new C21247617yh("webcast.im.MatchReservationModule"), AFLambdaS301S0000000_5.get$arr$(2435));
        meta_match_reservation = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("football_talking", 3, new C21247617yh("webcast.im.FootballTalkingModule"), AFLambdaS301S0000000_5.get$arr$(2433));
        meta_football_talking = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("popular_star", 4, new C21247617yh("webcast.im.PopularStarModule"), AFLambdaS301S0000000_5.get$arr$(2436));
        meta_popular_star = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("hot_live", 5, new C21247617yh("webcast.im.HotLiveModule"), AFLambdaS301S0000000_5.get$arr$(2434));
        meta_hot_live = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("venue_info", 6, new C21247617yh("webcast.im.VenueInfo"), AFLambdaS301S0000000_5.get$arr$(2438));
        meta_venue_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("team_reservation", 7, new C21247617yh("webcast.im.MatchReservationModule"), AFLambdaS301S0000000_5.get$arr$(2437));
        meta_team_reservation = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 8, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2432));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk7, c21247917yk8, c21247917yk4, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MatchVenueMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MatchVenueMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(MatchVenueMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchVenueMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.MATCH_VENUE_MESSAGE;
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
