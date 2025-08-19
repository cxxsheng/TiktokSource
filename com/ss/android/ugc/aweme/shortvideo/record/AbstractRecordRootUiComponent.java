package com.ss.android.ugc.aweme.shortvideo.record;

import X.AbstractC2274651Dts;
import X.AbstractC684070Qle;
import X.C0K33;
import X.C1G59;
import X.C530450KkS;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC688720Qt9;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public abstract class AbstractRecordRootUiComponent<T extends InterfaceC383470Ety> extends LogicComponent<T> implements InterfaceC680210QfQ {
    public abstract String getTag();

    public abstract AbstractC684070Qle s0();

    public abstract AbstractC2274651Dts t0();

    public abstract Scene u0();

    public abstract InterfaceC688720Qt9 x0();

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        MutableLiveData mutableLiveDataTl;
        super.onCreate();
        InterfaceC688720Qt9 interfaceC688720Qt9X0 = x0();
        if (interfaceC688720Qt9X0 != null && (mutableLiveDataTl = interfaceC688720Qt9X0.Tl()) != null) {
            mutableLiveDataTl.observe(this, new C0K33(new ALambdaS900S0100000_16(this, 519)));
        }
        if (x0() == null && SearchVisionScanNewPageEnable.INSTANCE.getEnable()) {
            show();
        }
    }

    public final void show() {
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraRoot ");
        sb.append(getTag());
        sb.append(" show");
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        if (!t0().isAdded(u0())) {
            t0().add(R.id.vo3, u0(), getTag());
        } else {
            t0().show(u0());
        }
    }

    public AbstractRecordRootUiComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
    }
}
