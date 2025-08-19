package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor;

import X.C1881850yxg;
import X.C1G59;
import X.InterfaceC680210QfQ;
import X.InterfaceC749380TKz;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class TitleEditorConfig implements InterfaceC749380TKz, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final PublishPageParams b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC749380TKz
    public final String KI() {
        return (String) this.h.getValue();
    }

    @Override // X.InterfaceC749380TKz
    public final boolean Ny0() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // X.InterfaceC749380TKz
    public final boolean Ul0() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    @Override // X.InterfaceC749380TKz
    public final boolean cP() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    @Override // X.InterfaceC749380TKz
    public final boolean gH0() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // X.InterfaceC749380TKz
    public final boolean zj() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    public final PagePublish LIZIZ() {
        FeatureConfig featureConfig = this.b.a.getFeatureConfig();
        if (featureConfig != null) {
            return featureConfig.getPagePublish();
        }
        return null;
    }

    public final void LJ(String str) {
        C1G59.LJIILIIL(C1881850yxg.LIZIZ, str);
    }

    public TitleEditorConfig(ObjectContainer diContainer, PublishPageParams pageParams) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        this.a = diContainer;
        this.b = pageParams;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 742));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 743));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 744));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 741));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 745));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 740));
    }
}
