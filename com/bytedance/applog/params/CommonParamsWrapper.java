package com.bytedance.applog.params;

import X.C0H2N;
import X.C21661119jC;
import X.C21668519kO;
import X.InterfaceC1152100fyf;
import X.InterfaceC1152120fyh;
import X.InterfaceC21652319hm;
import com.bytedance.applog.log.NativeLogWrapper;
import com.bytedance.applog.params.CommonParamsWrapper;
import com.bytedance.applog.params.lifecycle.LifecycleValueObserver;
import com.bytedance.applog.priority.PriorityWrapper;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class CommonParamsWrapper implements InterfaceC1152100fyf, InterfaceC21652319hm {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final AtomicBoolean LIZJ;
    public final HashMap<String, InterfaceC1152120fyh> LIZLLL;
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, LifecycleValueObserver>> LJ;
    public final C21661119jC LJFF;

    private final native String nativeHandleEvent(String str, String str2, String str3);

    public final native void nativeBizClear(String str, String str2);

    public final native String nativeBizGet(String str, String str2, String str3);

    public final native int nativeBizRemove(String str, String str2, String str3);

    public final native void nativeBizSet(String str, String str2, String str3, String str4);

    public final native void nativeBizSetCacheCapability(String str, String str2, int i);

    public final native int nativeInit(String str);

    public final native int nativeSetRuleConfig(String str, String str2, String str3);

    @Override // X.InterfaceC21652319hm
    public final void LIZIZ() {
        LIZIZ(new Object[0]);
        NativeLogWrapper.LIZ();
    }

    public final synchronized void LIZJ() {
        C21668519kO.LJIJJ().LJIIL(this.LIZIZ, "start to destroy common params wrapper...", new Object[0]);
        if (!this.LJ.isEmpty()) {
            int size = this.LJ.size();
            Collection<ConcurrentHashMap<String, LifecycleValueObserver>> collectionValues = this.LJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "valueLifecycleObservers.values");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                Collection collectionValues2 = ((ConcurrentHashMap) it.next()).values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "it.values");
                Iterator it2 = collectionValues2.iterator();
                while (it2.hasNext()) {
                    ((LifecycleValueObserver) it2.next()).destroy();
                }
            }
            this.LJ.clear();
            C21668519kO.LJIJJ().LJIIL(this.LIZIZ, "{} lifecycle observers has been destroyed...", Integer.valueOf(size));
        }
        if (!this.LIZLLL.isEmpty()) {
            int size2 = this.LIZLLL.size();
            Iterator<Map.Entry<String, InterfaceC1152120fyh>> it3 = this.LIZLLL.entrySet().iterator();
            while (it3.hasNext()) {
                it3.next().getValue().clear();
            }
            this.LIZLLL.clear();
            C21668519kO.LJIJJ().LJIIL(this.LIZIZ, "{} biz params object has been cleared...", Integer.valueOf(size2));
        }
    }

    @Override // X.InterfaceC1152100fyf
    public final InterfaceC1152120fyh LIZ(String biz) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        HashMap<String, InterfaceC1152120fyh> map = this.LIZLLL;
        InterfaceC1152120fyh commonParamsWrapper$getBiz$1$1 = map.get(biz);
        if (commonParamsWrapper$getBiz$1$1 == null) {
            commonParamsWrapper$getBiz$1$1 = new CommonParamsWrapper$getBiz$1$1(this, biz);
            map.put(biz, commonParamsWrapper$getBiz$1$1);
        }
        return commonParamsWrapper$getBiz$1$1;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.19jC] */
    public CommonParamsWrapper(String applogHashCode) {
        Intrinsics.checkNotNullParameter(applogHashCode, "applogHashCode");
        this.LIZ = applogHashCode;
        this.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf("CommonParamsWrapper");
        this.LIZJ = new AtomicBoolean(true);
        this.LIZLLL = new HashMap<>();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new C0H2N<Boolean>() { // from class: X.19jC
            @Override // X.C0H2N
            public final Boolean LIZ(Object[] params) {
                Intrinsics.checkNotNullParameter(params, "params");
                PriorityWrapper.LJIILIIL.LIZIZ(new Object[0]);
                CommonParamsWrapper commonParamsWrapper = this.LIZIZ;
                commonParamsWrapper.nativeInit(commonParamsWrapper.LIZ);
                return Boolean.TRUE;
            }
        };
    }

    @Override // X.InterfaceC21652319hm
    public final String handleEvent(String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZJ.get()) {
            return "";
        }
        String str2 = this.LIZ;
        if (str == null) {
            str = "";
        }
        String strNativeHandleEvent = nativeHandleEvent(str2, event, str);
        if (strNativeHandleEvent.length() > 0) {
            C21668519kO.LJIJJ().LJIIL(this.LIZIZ, "event:{} had append some params!!", event);
        }
        return strNativeHandleEvent;
    }
}
