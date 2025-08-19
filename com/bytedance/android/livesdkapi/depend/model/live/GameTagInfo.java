package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C261450A6i;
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
public final class GameTagInfo implements InterfaceC2508409lX {
    public static final C261450A6i Companion = new C261450A6i();
    public static final InterfaceC21248117ym<GameTagInfo> META;
    public static final InterfaceC21252217zR meta_game_tag_id;
    public static final InterfaceC21252217zR meta_game_tag_name;
    public static final InterfaceC21252217zR meta_is_game;

    @SerializedName("game_tag_id")
    public long _gameTagId;

    @SerializedName("game_tag_name")
    public String _gameTagName;

    @SerializedName("is_game")
    public int _isGame;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final long getGameTagId() {
        return this._gameTagId;
    }

    public final String getGameTagName() {
        return this._gameTagName;
    }

    public final long get_gameTagId() {
        return this._gameTagId;
    }

    public final String get_gameTagName() {
        return this._gameTagName;
    }

    public final int get_isGame() {
        return this._isGame;
    }

    public final int isGame() {
        return this._isGame;
    }

    public final void set_gameTagId(long j) {
        this._gameTagId = j;
    }

    public final void set_gameTagName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._gameTagName = value;
    }

    public final void set_isGame(int i) {
        this._isGame = i;
    }

    public GameTagInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._gameTagName = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("is_game", 1, C260330A2a.LIZJ, null);
        meta_is_game = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_tag_id", 2, C0A2Z.LIZJ, null);
        meta_game_tag_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("game_tag_name", 3, C260390A2g.LIZJ, null);
        meta_game_tag_name = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameTagInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameTagInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(GameTagInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameTagInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._gameTagName = "";
        getDataNode().initWith(reader, META);
    }
}
