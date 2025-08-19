package com.ss.android.ugc.aweme.brush;

import X.C0GU1;
import X.C1396120mKF;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.brush.data.BrushSize;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BrushEffectDownloadV2 {
    public final ObjectContainer LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final MutableLiveData<Map<String, C1396120mKF>> LIZLLL;
    public final MutableLiveData<List<Effect>> LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public boolean LJII;

    public final C0GU1 LIZJ() {
        return (C0GU1) this.LIZJ.getValue();
    }

    public final boolean LIZLLL(Effect effect) {
        if (effect == null) {
            return false;
        }
        return LIZJ().LJIJJ(effect);
    }

    public static List LIZIZ(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Intrinsics.checkNotNull(list);
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public BrushEffectDownloadV2(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = diContainer;
        this.LIZIZ = "cf-story-doodle";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 137));
        this.LIZLLL = new MutableLiveData<>();
        this.LJ = new MutableLiveData<>();
        this.LJFF = LazyKt__LazyJVMKt.lazy((BrushEffectDownloadV2$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.brush.BrushEffectDownloadV2$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BrushEffectDownloadV2$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public static Map LIZ(List list) {
        BrushSize brushSize;
        Object next;
        Object next2;
        Object next3;
        String extra;
        BrushSize brushSize2;
        String unzipPath;
        String extra2;
        BrushSize brushSize3;
        String unzipPath2;
        String extra3;
        String unzipPath3;
        if (list.isEmpty()) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (true) {
            brushSize = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Effect) next).getResource_id(), "7120275686341743135")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Effect effect = (Effect) next;
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (Intrinsics.areEqual(((Effect) next2).getResource_id(), "7120275867959300639")) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        Effect effect2 = (Effect) next2;
        Iterator it3 = list.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (Intrinsics.areEqual(((Effect) next3).getResource_id(), "7159459954917642760")) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        Effect effect3 = (Effect) next3;
        String str = "";
        linkedHashMap.put("PENCIL", new C1396120mKF("PENCIL", "", null, null));
        if (effect == null) {
            extra = null;
        } else {
            try {
                extra = effect.getExtra();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bru.bru1", "cov1efd", "java/lang/Exception", ProfileManager.VERSION);
                brushSize2 = null;
            }
        }
        brushSize2 = (BrushSize) GsonUtil.fromJson(extra, BrushSize.class);
        if (effect == null || (unzipPath = effect.getUnzipPath()) == null) {
            unzipPath = "";
        }
        linkedHashMap.put("HIGHLIGHT", new C1396120mKF("HIGHLIGHT", unzipPath, effect, brushSize2));
        if (effect2 == null) {
            extra2 = null;
        } else {
            try {
                extra2 = effect2.getExtra();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bru.bru1", "cov1efd", "java/lang/Exception", ProfileManager.VERSION);
                brushSize3 = null;
            }
        }
        brushSize3 = (BrushSize) GsonUtil.fromJson(extra2, BrushSize.class);
        if (effect2 == null || (unzipPath2 = effect2.getUnzipPath()) == null) {
            unzipPath2 = "";
        }
        linkedHashMap.put("ERASER", new C1396120mKF("ERASER", unzipPath2, effect2, brushSize3));
        if (effect3 == null) {
            extra3 = null;
        } else {
            try {
                extra3 = effect3.getExtra();
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bru.bru1", "cov1efd", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        brushSize = (BrushSize) GsonUtil.fromJson(extra3, BrushSize.class);
        if (effect3 != null && (unzipPath3 = effect3.getUnzipPath()) != null) {
            str = unzipPath3;
        }
        linkedHashMap.put("ARROW", new C1396120mKF("ARROW", str, effect3, brushSize));
        return linkedHashMap;
    }
}
