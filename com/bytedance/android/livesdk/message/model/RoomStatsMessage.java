package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ILiveMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface RoomStatsMessage extends FlexModel<RoomStatsMessage>, ILiveMessage {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getDisplayLong();

    String getDisplayMiddle();

    String getDisplayShort();

    long getDisplayType();

    long getDisplayValue();

    long getDisplayVersion();

    boolean getIncremental();

    long getTotal();

    boolean is_hidden();

    void setDisplayLong(String str);

    void setDisplayMiddle(String str);

    void setDisplayShort(String str);

    void setDisplayType(long j);

    void setDisplayValue(long j);

    void setDisplayVersion(long j);

    void setIncremental(boolean z);

    void setTotal(long j);

    void set_hidden(boolean z);

    /* loaded from: classes51.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247917yk LJIIIIZZ;
        public static final C21247917yk LJIIIZ;
        public static final C21247917yk LJIIJ;
        public static final C21247817yj LJIIJJI;

        public static C21247817yj LIZ() {
            return LJIIJJI;
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("display_short", 2, c260390A2g, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("display_middle", 3, c260390A2g, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("display_long", 4, c260390A2g, null);
            LIZLLL = c21247917yk3;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("display_value", 5, c0a2z, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("display_version", 6, c0a2z, null);
            LJFF = c21247917yk5;
            C260360A2d c260360A2d = C260360A2d.LIZJ;
            C21247917yk c21247917yk6 = new C21247917yk("incremental", 7, c260360A2d, null);
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("is_hidden", 8, c260360A2d, null);
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("display_type", 10, c0a2z, null);
            LJIIIIZZ = c21247917yk8;
            C21247917yk c21247917yk9 = new C21247917yk("total", 9, c0a2z, null);
            LJIIIZ = c21247917yk9;
            C21247917yk c21247917yk10 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2150));
            LJIIJ = c21247917yk10;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk8, c21247917yk, c21247917yk9, c21247917yk10, c21247917yk5, c21247917yk2, c21247917yk7, c21247917yk3, c21247917yk6};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomStatsMessageFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomStatsMessage");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 10);
            LJIIJJI = new C21247817yj(RoomStatsMessageFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
