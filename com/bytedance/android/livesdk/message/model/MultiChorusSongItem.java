package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class MultiChorusSongItem implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("is_joined")
    public boolean b;

    @SerializedName("user_ids")
    public List<Long> c;

    @SerializedName("user_open_ids")
    public List<String> d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiChorusSongItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final boolean getJoined() {
        return this.b;
    }

    public MultiChorusSongItem() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        if (getJoined()) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = i * 31;
        List<Long> list = this.c;
        int iHashCode2 = 0;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        int i3 = (i2 + iHashCode) * 31;
        List<String> list2 = this.d;
        if (list2 != null) {
            iHashCode2 = list2.hashCode();
        }
        return i3 + iHashCode2;
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("user_open_ids", 5000, new C1607280rop(C260390A2g.LIZJ), null), new C21247917yk("user_ids", 1, new C1607280rop(C0A2Z.LIZJ), null), new C21247917yk("is_joined", 2, C260360A2d.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MultiChorusSongItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiChorusSongItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(MultiChorusSongItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void LIZ(List<String> list) {
        ArrayList arrayList;
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.message.model.MultiChorusSongItem$userOpenIdStringList$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((MultiChorusSongItem) this.receiver).c;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((MultiChorusSongItem) this.receiver).c = (List) obj;
            }
        };
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.message.model.MultiChorusSongItem$userOpenIdStringList$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((MultiChorusSongItem) this.receiver).d;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((MultiChorusSongItem) this.receiver).d = (List) obj;
            }
        };
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(KtExtFunsKt.parseLong((String) it.next())));
            }
        } else {
            arrayList = null;
        }
        mutablePropertyReference0Impl.set(arrayList);
        mutablePropertyReference0Impl2.set(list);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(MultiChorusSongItem.class, obj.getClass())) {
            return false;
        }
        MultiChorusSongItem multiChorusSongItem = (MultiChorusSongItem) obj;
        if (getJoined() != multiChorusSongItem.getJoined() || !Intrinsics.areEqual(this.c, multiChorusSongItem.c) || !Intrinsics.areEqual(this.d, multiChorusSongItem.d)) {
            return false;
        }
        return true;
    }
}
