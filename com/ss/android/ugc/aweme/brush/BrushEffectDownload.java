package com.ss.android.ugc.aweme.brush;

import X.C0GDR;
import X.C1396120mKF;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.brush.BrushEffectDownload;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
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
public final class BrushEffectDownload {
    public final ObjectContainer LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final MutableLiveData<Map<String, C1396120mKF>> LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public boolean LJI;

    public final void LIZIZ() {
        this.LJFF = false;
        ((C0GDR) this.LIZJ.getValue()).LJIILL(this.LIZIZ, true, new IFetchEffectChannelListener() { // from class: X.0mKH
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                BrushEffectDownload brushEffectDownload = this.LIZ;
                if (brushEffectDownload.LJFF) {
                    return;
                }
                Handler handler = (Handler) brushEffectDownload.LJ.getValue();
                final BrushEffectDownload brushEffectDownload2 = this.LIZ;
                handler.postDelayed(new Runnable() { // from class: X.0mKK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        brushEffectDownload2.LIZIZ();
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                List<Effect> allCategoryEffects;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                if (effectChannelResponse2 != null && (allCategoryEffects = effectChannelResponse2.getAllCategoryEffects()) != null) {
                    this.LIZ.getClass();
                    this.LIZ.LIZLLL.setValue(BrushEffectDownload.LIZ(allCategoryEffects));
                }
            }
        });
    }

    public BrushEffectDownload(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = diContainer;
        this.LIZIZ = "cf-story-doodle";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 136));
        this.LIZLLL = new MutableLiveData<>();
        this.LJ = LazyKt__LazyJVMKt.lazy((BrushEffectDownload$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.brush.BrushEffectDownload$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BrushEffectDownload$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public static Map LIZ(List list) {
        Object next;
        String unzipPath;
        Object next2;
        String unzipPath2;
        Object next3;
        String unzipPath3;
        Object next4;
        String unzipPath4;
        if (list.isEmpty()) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (true) {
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
        String str = "";
        if (effect == null || (unzipPath = effect.getUnzipPath()) == null) {
            unzipPath = "";
        }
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
        if (effect2 == null || (unzipPath2 = effect2.getUnzipPath()) == null) {
            unzipPath2 = "";
        }
        Iterator it3 = list.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (Intrinsics.areEqual(((Effect) next3).getResource_id(), "7131997442521698829")) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        Effect effect3 = (Effect) next3;
        if (effect3 == null || (unzipPath3 = effect3.getUnzipPath()) == null) {
            unzipPath3 = "";
        }
        Iterator it4 = list.iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (Intrinsics.areEqual(((Effect) next4).getResource_id(), "7159459954917642760")) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        Effect effect4 = (Effect) next4;
        if (effect4 != null && (unzipPath4 = effect4.getUnzipPath()) != null) {
            str = unzipPath4;
        }
        linkedHashMap.put("PENCIL", new C1396120mKF("PENCIL", unzipPath3, null, null));
        linkedHashMap.put("HIGHLIGHT", new C1396120mKF("HIGHLIGHT", unzipPath, null, null));
        linkedHashMap.put("ERASER", new C1396120mKF("ERASER", unzipPath2, null, null));
        linkedHashMap.put("ARROW", new C1396120mKF("ARROW", str, null, null));
        return linkedHashMap;
    }
}
