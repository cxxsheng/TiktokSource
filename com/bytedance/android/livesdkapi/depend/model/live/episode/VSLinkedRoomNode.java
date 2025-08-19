package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2575709wO;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class VSLinkedRoomNode implements InterfaceC2508409lX {
    public static final C2575709wO Companion = new C2575709wO();
    public static final InterfaceC21248117ym<VSLinkedRoomNode> META;
    public static final InterfaceC21252217zR meta_live_room_mode;
    public static final InterfaceC21252217zR meta_owner;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_room_id_str;
    public static final InterfaceC21252217zR meta_source;
    public static final InterfaceC21252217zR meta_title;

    @SerializedName("live_room_mode")
    public int _liveRoomMode;

    @SerializedName("owner")
    public IBaseUser _owner;

    @SerializedName("room_id")
    public long _roomId;

    @SerializedName("room_id_str")
    public String _roomIdStr;

    @SerializedName("source")
    public int _source;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String _title;
    public transient FlexDataNode dataNode;
    public Episode episodeExtra;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSLinkedRoomNode(ProtoReader reader) {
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

    public final int getLiveRoomMode() {
        return this._liveRoomMode;
    }

    public final IBaseUser getOwner() {
        return this._owner;
    }

    public final long getRoomId() {
        return this._roomId;
    }

    public final String getRoomIdStr() {
        return this._roomIdStr;
    }

    public final int getSource() {
        return this._source;
    }

    public final String getTitle() {
        return this._title;
    }

    public final int get_liveRoomMode() {
        return this._liveRoomMode;
    }

    public final IBaseUser get_owner() {
        return this._owner;
    }

    public final long get_roomId() {
        return this._roomId;
    }

    public final String get_roomIdStr() {
        return this._roomIdStr;
    }

    public final int get_source() {
        return this._source;
    }

    public final String get_title() {
        return this._title;
    }

    public final void setLiveRoomMode(int i) {
        this._liveRoomMode = i;
    }

    public final void setOwner(IBaseUser iBaseUser) {
        this._owner = iBaseUser;
    }

    public final void setRoomId(long j) {
        this._roomId = j;
    }

    public final void setRoomIdStr(String str) {
        this._roomIdStr = str;
    }

    public final void setSource(int i) {
        this._source = i;
    }

    public final void setTitle(String str) {
        this._title = str;
    }

    public final void set_liveRoomMode(int i) {
        this._liveRoomMode = i;
    }

    public final void set_owner(IBaseUser iBaseUser) {
        this._owner = iBaseUser;
    }

    public final void set_roomId(long j) {
        this._roomId = j;
    }

    public final void set_roomIdStr(String str) {
        this._roomIdStr = str;
    }

    public final void set_source(int i) {
        this._source = i;
    }

    public final void set_title(String str) {
        this._title = str;
    }

    public final Episode getEpisodeExtra() {
        return this.episodeExtra;
    }

    public final boolean isVS() {
        if (this.episodeExtra != null) {
            return true;
        }
        return false;
    }

    public VSLinkedRoomNode() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        long roomId = getRoomId();
        int i = ((int) (roomId ^ (roomId >>> 32))) * 31;
        String roomIdStr = getRoomIdStr();
        int iHashCode3 = 0;
        if (roomIdStr != null) {
            iHashCode = roomIdStr.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 31;
        String title = getTitle();
        if (title != null) {
            iHashCode2 = title.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int liveRoomMode = (((i2 + iHashCode2) * 31) + getLiveRoomMode()) * 31;
        IBaseUser owner = getOwner();
        if (owner != null) {
            iHashCode3 = owner.hashCode();
        }
        return ((liveRoomMode + iHashCode3) * 31) + getSource();
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
        meta_room_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("room_id_str", 2, c260390A2g, null);
        meta_room_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("live_room_mode", 4, c0a2z, null);
        meta_live_room_mode = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("owner", 5, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2989));
        meta_owner = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("source", 6, C260330A2a.LIZJ, null);
        meta_source = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSLinkedRoomNode.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VSLinkNode");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(VSLinkedRoomNode.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setEpisodeExtra(Episode episode) {
        this.episodeExtra = episode;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        String idString;
        String idString2;
        IBaseUser owner;
        IImageModel avatarMedium;
        if (this == obj) {
            return true;
        }
        IImageModel avatarMedium2 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(VSLinkedRoomNode.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomNode");
        VSLinkedRoomNode vSLinkedRoomNode = (VSLinkedRoomNode) obj;
        if (getRoomId() != vSLinkedRoomNode.getRoomId() || !Intrinsics.areEqual(getRoomIdStr(), vSLinkedRoomNode.getRoomIdStr()) || !Intrinsics.areEqual(getTitle(), vSLinkedRoomNode.getTitle()) || getLiveRoomMode() != vSLinkedRoomNode.getLiveRoomMode()) {
            return false;
        }
        IBaseUser owner2 = getOwner();
        if (owner2 != null) {
            idString = owner2.getIdString();
        } else {
            idString = null;
        }
        IBaseUser owner3 = vSLinkedRoomNode.getOwner();
        if (owner3 != null) {
            idString2 = owner3.getIdString();
        } else {
            idString2 = null;
        }
        if (Intrinsics.areEqual(idString, idString2) && (owner = getOwner()) != null && (avatarMedium = owner.getAvatarMedium()) != null) {
            IBaseUser owner4 = vSLinkedRoomNode.getOwner();
            if (owner4 != null) {
                avatarMedium2 = owner4.getAvatarMedium();
            }
            if (avatarMedium.equalsOnlyUri(avatarMedium2) && getSource() == vSLinkedRoomNode.getSource()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
