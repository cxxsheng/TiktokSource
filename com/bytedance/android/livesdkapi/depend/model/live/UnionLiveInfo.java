package com.bytedance.android.livesdkapi.depend.model.live;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2469909fK;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.UnionLiveInfo")
/* loaded from: classes51.dex */
public final class UnionLiveInfo implements InterfaceC2508409lX {
    public static final C2469909fK Companion = new C2469909fK();
    public static final InterfaceC21248117ym<UnionLiveInfo> META;
    public static final InterfaceC21252217zR meta_avatar_description;
    public static final InterfaceC21252217zR meta_fixed_sort;
    public static final InterfaceC21252217zR meta_guest_anchors;
    public static final InterfaceC21252217zR meta_type;

    @SerializedName("avatar_description")
    public String avatarDescription;
    public transient FlexDataNode dataNode;

    @SerializedName("fixed_sort")
    public boolean fixSort;

    @SerializedName("guest_anchors")
    public List<GuestAnchor> guestAnchors;

    @SerializedName("type")
    public int type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UnionLiveInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.guestAnchors == null) {
            this.guestAnchors = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public UnionLiveInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final boolean isOgcUnion() {
        int i = this.type;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final Boolean hasRealGuestAnchor() {
        List<GuestAnchor> list = this.guestAnchors;
        if (list != null) {
            boolean z = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    GuestAnchor guestAnchor = (GuestAnchor) it.next();
                    if (guestAnchor != null && guestAnchor.isUnionStarted()) {
                        z = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
        return null;
    }

    public int hashCode() {
        int iHashCode;
        int i;
        List<GuestAnchor> list = this.guestAnchors;
        int iHashCode2 = 0;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = iHashCode * 31;
        String str = this.avatarDescription;
        if (str != null) {
            iHashCode2 = str.hashCode();
        }
        int i3 = (i2 + iHashCode2) * 31;
        if (this.fixSort) {
            i = 1231;
        } else {
            i = 1237;
        }
        return ((i3 + i) * 31) + this.type;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("guest_anchors", 1, new C1607280rop(new C21247617yh("webcast.data.UnionLiveInfo.GuestAnchor")), AFLambdaS301S0000000_5.get$arr$(2816));
        meta_guest_anchors = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avatar_description", 2, C260390A2g.LIZJ, null);
        meta_avatar_description = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("fixed_sort", 3, C260360A2d.LIZJ, null);
        meta_fixed_sort = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("type", 5, C260330A2a.LIZJ, null);
        meta_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UnionLiveInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.UnionLiveInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(UnionLiveInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final boolean isGuestAnchor(String id) {
        String idString;
        User user;
        Intrinsics.checkNotNullParameter(id, "id");
        List<GuestAnchor> list = this.guestAnchors;
        if (list != null) {
            for (Object obj : list) {
                GuestAnchor guestAnchor = (GuestAnchor) obj;
                if (guestAnchor != null && (user = guestAnchor.user) != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, id)) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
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
        if (!Intrinsics.areEqual(UnionLiveInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.UnionLiveInfo");
        UnionLiveInfo unionLiveInfo = (UnionLiveInfo) obj;
        if (Intrinsics.areEqual(this.guestAnchors, unionLiveInfo.guestAnchors) && Intrinsics.areEqual(this.avatarDescription, unionLiveInfo.avatarDescription) && this.fixSort == unionLiveInfo.fixSort && this.type == unionLiveInfo.type) {
            return true;
        }
        return false;
    }
}
