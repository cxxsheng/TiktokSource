package com.ss.android.ugc.aweme.teen.creation.edit.preview;

import X.C706740Rh7;
import X.C717360RyF;
import X.InterfaceC716520Rwt;
import Y.AObjectS155S0100000_17;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent;
import com.ss.android.ugc.aweme.shortvideo.preview.PreviewComponentConfigure;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VEVideoEditorDefaultImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TeenEditPreviewComponent extends EditPreviewComponent<InterfaceC716520Rwt> {
    public final C706740Rh7 g2;
    public final Lazy p2;
    public final Lazy u2;
    public final Lazy v2;

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.x1.observe(this, new AObjectS155S0100000_17(this, 22));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewComponent
    public final VEVideoEditor x0() {
        if (this.g2.n == null) {
            return new VEVideoEditorDefaultImpl(this.e.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor());
        }
        return new C717360RyF(this.e.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenEditPreviewComponent(ObjectContainer diContainer, C706740Rh7 params, Function1<? super PreviewComponentConfigure, Unit> function1) {
        super(diContainer, params, function1, 8);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g2 = params;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.p2 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 335));
        this.u2 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS848S0100000_17(this, 336));
        this.v2 = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 334));
    }
}
