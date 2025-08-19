package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262600AAt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MoreSeason implements InterfaceC2508409lX {
    public static final C262600AAt Companion = new C262600AAt();
    public static final InterfaceC21248117ym<MoreSeason> META;
    public static final InterfaceC21252217zR meta_episodes;
    public static final InterfaceC21252217zR meta_more_season_title;
    public transient FlexDataNode dataNode;

    @SerializedName("episodes")
    public List<? extends AlbumItem> episodes;

    @SerializedName("more_season_title")
    public String moreSeasonTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MoreSeason(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.episodes == null) {
            this.episodes = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public MoreSeason() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("episodes", 1, new C1607280rop(new C21247617yh("webcast.data.AlbumItem")), AFLambdaS301S0000000_5.get$arr$(2947));
        meta_episodes = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("more_season_title", 2, C260390A2g.LIZJ, null);
        meta_more_season_title = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MoreSeason.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MoreSeason");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(MoreSeason.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
