package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2448909bw;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class VSLinkedRoomInfo implements InterfaceC2508409lX {
    public static final C2448909bw Companion = new C2448909bw();
    public static final InterfaceC21248117ym<VSLinkedRoomInfo> META;
    public static final InterfaceC21252217zR meta_is_main_room;
    public static final InterfaceC21252217zR meta_pattern;
    public static final InterfaceC21252217zR meta_project_name;
    public static final InterfaceC21252217zR meta_rooms;
    public static final InterfaceC21252217zR meta_tab_title;
    public static final InterfaceC21252217zR meta_title;

    @SerializedName("is_main_room")
    public Boolean _isMainRoom;

    @SerializedName("pattern")
    public int _pattern;

    @SerializedName("project_name")
    public String _projectName;

    @SerializedName("rooms")
    public List<VSLinkedRoomNode> _rooms;

    @SerializedName("tab_title")
    public String _tabTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String _title;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final int getPattern() {
        return this._pattern;
    }

    public final String getProjectName() {
        return this._projectName;
    }

    public final List<VSLinkedRoomNode> getRooms() {
        return this._rooms;
    }

    public final String getTabTitle() {
        return this._tabTitle;
    }

    public final String getTitle() {
        return this._title;
    }

    public final Boolean get_isMainRoom() {
        return this._isMainRoom;
    }

    public final int get_pattern() {
        return this._pattern;
    }

    public final String get_projectName() {
        return this._projectName;
    }

    public final List<VSLinkedRoomNode> get_rooms() {
        return this._rooms;
    }

    public final String get_tabTitle() {
        return this._tabTitle;
    }

    public final String get_title() {
        return this._title;
    }

    public final Boolean isMainRoom() {
        return this._isMainRoom;
    }

    public final void setMainRoom(Boolean bool) {
        this._isMainRoom = bool;
    }

    public final void setPattern(int i) {
        this._pattern = i;
    }

    public final void setProjectName(String str) {
        this._projectName = str;
    }

    public final void setRooms(List<VSLinkedRoomNode> list) {
        this._rooms = list;
    }

    public final void setTabTitle(String str) {
        this._tabTitle = str;
    }

    public final void setTitle(String str) {
        this._title = str;
    }

    public final void set_isMainRoom(Boolean bool) {
        this._isMainRoom = bool;
    }

    public final void set_pattern(int i) {
        this._pattern = i;
    }

    public final void set_projectName(String str) {
        this._projectName = str;
    }

    public final void set_rooms(List<VSLinkedRoomNode> list) {
        this._rooms = list;
    }

    public final void set_tabTitle(String str) {
        this._tabTitle = str;
    }

    public final void set_title(String str) {
        this._title = str;
    }

    public VSLinkedRoomInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._isMainRoom = Boolean.FALSE;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        String title = getTitle();
        int iHashCode5 = 0;
        if (title != null) {
            iHashCode = title.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String tabTitle = getTabTitle();
        if (tabTitle != null) {
            iHashCode2 = tabTitle.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        List<VSLinkedRoomNode> rooms = getRooms();
        if (rooms != null) {
            iHashCode3 = rooms.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int pattern = (((i2 + iHashCode3) * 31) + getPattern()) * 31;
        String projectName = getProjectName();
        if (projectName != null) {
            iHashCode4 = projectName.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i3 = (pattern + iHashCode4) * 31;
        Boolean boolIsMainRoom = isMainRoom();
        if (boolIsMainRoom != null) {
            iHashCode5 = boolIsMainRoom.hashCode();
        }
        return i3 + iHashCode5;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tab_title", 2, c260390A2g, null);
        meta_tab_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rooms", 3, new C1607280rop(new C21247617yh("webcast.data.VSLinkNode")), AFLambdaS301S0000000_5.get$arr$(2988));
        meta_rooms = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("pattern", 4, C260330A2a.LIZJ, null);
        meta_pattern = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("project_name", 5, c260390A2g, null);
        meta_project_name = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("is_main_room", 6, C260360A2d.LIZJ, null);
        meta_is_main_room = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk5, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSLinkedRoomInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VSLinkInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(VSLinkedRoomInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSLinkedRoomInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._isMainRoom = Boolean.FALSE;
        getDataNode().initWith(reader, META);
        if (this._rooms == null) {
            this._rooms = new ArrayList();
        }
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(VSLinkedRoomInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.episode.VSLinkedRoomInfo");
        VSLinkedRoomInfo vSLinkedRoomInfo = (VSLinkedRoomInfo) obj;
        if (Intrinsics.areEqual(getTitle(), vSLinkedRoomInfo.getTitle()) && Intrinsics.areEqual(getTabTitle(), vSLinkedRoomInfo.getTabTitle()) && Intrinsics.areEqual(getRooms(), vSLinkedRoomInfo.getRooms()) && getPattern() == vSLinkedRoomInfo.getPattern() && Intrinsics.areEqual(getProjectName(), vSLinkedRoomInfo.getProjectName()) && Intrinsics.areEqual(isMainRoom(), vSLinkedRoomInfo.isMainRoom())) {
            return true;
        }
        return false;
    }
}
