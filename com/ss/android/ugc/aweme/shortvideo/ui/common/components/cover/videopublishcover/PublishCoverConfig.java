package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover;

import X.InterfaceC680210QfQ;
import X.InterfaceC759770TkS;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishCoverConfig implements InterfaceC759770TkS, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final PublishPageParams b;
    public final Lazy c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC759770TkS
    public final boolean Eq() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public PublishCoverConfig(ObjectContainer diContainer, PublishPageParams pageParams) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        this.a = diContainer;
        this.b = pageParams;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 739));
    }
}
