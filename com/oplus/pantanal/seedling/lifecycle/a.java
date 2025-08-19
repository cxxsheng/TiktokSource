package com.oplus.pantanal.seedling.lifecycle;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public enum a {
    ON_CARD_CREATE("create"),
    ON_SHOW("show"),
    ON_HIDE("hide"),
    ON_DESTROY("destroy"),
    ON_UPDATE_DATA("update_data"),
    ON_SUBSCRIBED("subscribed"),
    ON_UNSUBSCRIBED("unsubscribed"),
    ON_SIZE_CHANGED("size_change"),
    ON_HOST_CHANGED("host_change");

    public static final C0194a a = new C0194a();
    public final String l;

    /* renamed from: com.oplus.pantanal.seedling.lifecycle.a$a, reason: collision with other inner class name */
    public static final class C0194a {
        public static a LIZ(String desc) {
            Intrinsics.checkNotNullParameter(desc, "desc");
            a aVar = a.ON_CARD_CREATE;
            if (Intrinsics.areEqual(desc, aVar.b())) {
                return aVar;
            }
            a aVar2 = a.ON_SHOW;
            if (Intrinsics.areEqual(desc, aVar2.b())) {
                return aVar2;
            }
            a aVar3 = a.ON_HIDE;
            if (Intrinsics.areEqual(desc, aVar3.b())) {
                return aVar3;
            }
            a aVar4 = a.ON_DESTROY;
            if (Intrinsics.areEqual(desc, aVar4.b())) {
                return aVar4;
            }
            a aVar5 = a.ON_UPDATE_DATA;
            if (Intrinsics.areEqual(desc, aVar5.b())) {
                return aVar5;
            }
            a aVar6 = a.ON_SUBSCRIBED;
            if (Intrinsics.areEqual(desc, aVar6.b())) {
                return aVar6;
            }
            a aVar7 = a.ON_UNSUBSCRIBED;
            if (Intrinsics.areEqual(desc, aVar7.b())) {
                return aVar7;
            }
            a aVar8 = a.ON_SIZE_CHANGED;
            if (Intrinsics.areEqual(desc, aVar8.b())) {
                return aVar8;
            }
            a aVar9 = a.ON_HOST_CHANGED;
            if (Intrinsics.areEqual(desc, aVar9.b())) {
                return aVar9;
            }
            return null;
        }
    }

    a(String str) {
        this.l = str;
    }

    public final String b() {
        return this.l;
    }
}
