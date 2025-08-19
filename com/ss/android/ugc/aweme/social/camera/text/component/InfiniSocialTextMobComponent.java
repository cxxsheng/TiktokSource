package com.ss.android.ugc.aweme.social.camera.text.component;

import X.C0T0I;
import X.C0T8P;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC740550SuY;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.widget.AppCompatEditText;
import bytekn.foundation.logger.Log;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$2;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.social.camera.text.component.InfiniSocialTextMobComponent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniSocialTextMobComponent extends LogicComponent<C0T0I> implements C0T0I, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public ObjectContainer b;
    public final C680160QfL c;
    public final C0T8P d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniSocialTextMobComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSocialTextMobComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0T8P] */
    public InfiniSocialTextMobComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.d = new TextWatcher() { // from class: X.0T8P
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                TrackExtKt$asTrackingContext$2 trackExtKt$asTrackingContext$2LIZJ;
                AppCompatEditText appCompatEditTextKA0;
                String strValueOf = String.valueOf(charSequence);
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTextChanged call content = ");
                sb.append(strValueOf);
                sb.append(", start = ");
                sb.append(i);
                sb.append(", before = ");
                sb.append(i2);
                sb.append(", count = ");
                sb.append(i3);
                log.d("InfiniSocialTextMobComponent", StringBuilderCache.release(sb));
                if (i3 >= i2) {
                    InfiniSocialTextMobComponent infiniSocialTextMobComponent = this.a;
                    CreationData creationData = (CreationData) infiniSocialTextMobComponent.c.getValue(infiniSocialTextMobComponent, InfiniSocialTextMobComponent.e[0]);
                    if (creationData != null) {
                        trackExtKt$asTrackingContext$2LIZJ = C0T61.LIZJ(creationData);
                    } else {
                        trackExtKt$asTrackingContext$2LIZJ = null;
                    }
                    CreativeMonitorExperiment.LJFF("input_text", trackExtKt$asTrackingContext$2LIZJ, new ALambdaS902S0100000_18(infiniSocialTextMobComponent, 418));
                    ObjectContainer objectContainer = this.a.b;
                    if (objectContainer != null) {
                        Object objLJII = objectContainer.LJII(null, InterfaceC419010GOi.class);
                        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                        InterfaceC740550SuY interfaceC740550SuY = (InterfaceC740550SuY) ((InterfaceC419010GOi) objLJII).B41(InterfaceC740550SuY.class);
                        if (interfaceC740550SuY != null && (appCompatEditTextKA0 = interfaceC740550SuY.kA0()) != null) {
                            appCompatEditTextKA0.removeTextChangedListener(this);
                        }
                    }
                }
            }
        };
    }

    @Override // X.C0T0I
    public final void LLF(ObjectContainer childDiContainer) {
        Intrinsics.checkNotNullParameter(childDiContainer, "childDiContainer");
        this.b = childDiContainer;
        Object objLJII = childDiContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC740550SuY.class, new ALambdaS902S0100000_18(this, 419));
    }
}
