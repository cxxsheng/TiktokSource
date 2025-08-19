package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2521309nc;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ChorusConcertSong implements InterfaceC2508409lX {
    public static final C2521309nc Companion = new C2521309nc();
    public static final InterfaceC21248117ym<ChorusConcertSong> META;
    public static final InterfaceC21252217zR meta_artist_name;
    public static final InterfaceC21252217zR meta_order_user;
    public static final InterfaceC21252217zR meta_song_name;

    @SerializedName("artist_name")
    public String _artistName;

    @SerializedName("order_user")
    public OrderSongUser _orderUser;

    @SerializedName("song_name")
    public String _songName;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChorusConcertSong(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getArtistName() {
        return this._artistName;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final OrderSongUser getOrderUser() {
        return this._orderUser;
    }

    public final String getSongName() {
        return this._songName;
    }

    public final String get_artistName() {
        return this._artistName;
    }

    public final OrderSongUser get_orderUser() {
        return this._orderUser;
    }

    public final String get_songName() {
        return this._songName;
    }

    public final void set_artistName(String str) {
        this._artistName = str;
    }

    public final void set_orderUser(OrderSongUser orderSongUser) {
        this._orderUser = orderSongUser;
    }

    public final void set_songName(String str) {
        this._songName = str;
    }

    public ChorusConcertSong() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("artist_name", 1, c260390A2g, null);
        meta_artist_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("song_name", 2, c260390A2g, null);
        meta_song_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("order_user", 3, new C21247617yh("webcast.data.OrderSongUser"), AFLambdaS301S0000000_5.get$arr$(1378));
        meta_order_user = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChorusConcertSong.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChorusConcertSong");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ChorusConcertSong.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
