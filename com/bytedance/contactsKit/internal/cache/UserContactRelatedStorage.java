package com.bytedance.contactsKit.internal.cache;

import X.C19440410ut;
import X.C194855115e;
import X.C194857115g;
import X.InterfaceC19441010uz;
import com.bytedance.contactsKit.internal.util.CommonUtilsKt;
import com.bytedance.contactsKit.service.param.ContactsInitParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class UserContactRelatedStorage {
    public Map<String, C19440410ut> LIZ = new LinkedHashMap();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS869S0100000_38(this, 9));
    public final Object LIZJ = new Object();
    public final String LIZLLL;

    public final void LIZIZ() {
        synchronized (this.LIZJ) {
            this.LIZ.clear();
        }
    }

    public final boolean LIZ() {
        Object objValueOf = null;
        if (!CommonUtilsKt.LIZIZ()) {
            C194855115e.LIZIZ("loadIntoMemory: current in main thread!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                objValueOf = contactsInitParamsLIZ.LIZJ;
            }
            if (!Intrinsics.areEqual(objValueOf, Boolean.TRUE)) {
                return false;
            }
            throw new RuntimeException("loadIntoMemory: current in main thread!");
        }
        List<C19440410ut> all = ((InterfaceC19441010uz) this.LIZIZ.getValue()).getAll();
        LIZJ(all);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadIntoMemory: count:");
        if (all != null) {
            objValueOf = Integer.valueOf(all.size());
        }
        sb.append(objValueOf);
        C194855115e.LIZ(StringBuilderCache.release(sb));
        return true;
    }

    public UserContactRelatedStorage(String str) {
        this.LIZLLL = str;
    }

    public final void LIZJ(List<C19440410ut> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            for (C19440410ut c19440410ut : list) {
                String str = c19440410ut.LIZ;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    linkedHashMap.put(str, c19440410ut);
                }
            }
        }
        synchronized (this.LIZJ) {
            this.LIZ.clear();
            this.LIZ = linkedHashMap;
        }
    }

    public final void LIZLLL(List<C19440410ut> list) {
        Boolean bool;
        if (!CommonUtilsKt.LIZIZ()) {
            C194855115e.LIZIZ("replaceSave: current in main thread!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                bool = contactsInitParamsLIZ.LIZJ;
            } else {
                bool = null;
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return;
            } else {
                throw new RuntimeException("replaceSave: current in main thread!");
            }
        }
        LIZJ(list);
        InterfaceC19441010uz interfaceC19441010uz = (InterfaceC19441010uz) this.LIZIZ.getValue();
        interfaceC19441010uz.deleteAll();
        if (!list.isEmpty()) {
            interfaceC19441010uz.LIZ(list);
        }
    }
}
