package com.ss.android.ugc.aweme.familiar.story.consumers;

import X.AbstractC715900Rvt;
import X.C680170QfM;
import X.C715860Rvp;
import X.C715940Rvx;
import X.InterfaceC680210QfQ;
import X.InterfaceC715850Rvo;
import X.InterfaceC719000S2d;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class StoryBottomStrongGuideWorker extends AbstractC715900Rvt<C715860Rvp> implements InterfaceC680210QfQ {
    public static final C715940Rvx d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public Map<Integer, View> b;
    public final Lazy c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Rvx] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StoryBottomStrongGuideWorker.class, "fansInteractionStickerApi", "getFansInteractionStickerApi()Lcom/ss/android/ugc/gamora/editor/sticker/fansinteraction/FansInteractionStickerPanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
        d = new Object() { // from class: X.0Rvx
        };
    }

    public StoryBottomStrongGuideWorker(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680170QfM.LIZIZ(diContainer, InterfaceC719000S2d.class);
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(48));
    }

    @Override // X.AbstractC715900Rvt
    public final boolean LIZ(InterfaceC715850Rvo event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.getClass();
        this.b = null;
        event.getClass();
        C715940Rvx c715940Rvx = d;
        Intrinsics.throwUninitializedPropertyAccessException("activity");
        c715940Rvx.getClass();
        return true;
    }
}
