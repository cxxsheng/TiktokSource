package com.bytedance.android.livesdkapi.depend.message;

import X.C0A7D;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.ItemContentInfo")
/* loaded from: classes51.dex */
public final class ItemContentInfo implements InterfaceC2508409lX {
    public static final C0A7D Companion = new C0A7D();
    public static final InterfaceC21248117ym<ItemContentInfo> META;
    public static final InterfaceC21252217zR meta_episode_rank;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_series_id;
    public static final InterfaceC21252217zR meta_video_type;
    public transient FlexDataNode dataNode;

    @SerializedName("episode_rank")
    public int episodeRank;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("series_id")
    public String seriesId;

    @SerializedName("video_type")
    public int videoType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ItemContentInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ItemContentInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("item_id", 1, c260390A2g, null);
        meta_item_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("series_id", 2, c260390A2g, null);
        meta_series_id = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("episode_rank", 3, c260330A2a, null);
        meta_episode_rank = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("video_type", 4, c260330A2a, null);
        meta_video_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ItemContentInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ItemContentInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ItemContentInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
