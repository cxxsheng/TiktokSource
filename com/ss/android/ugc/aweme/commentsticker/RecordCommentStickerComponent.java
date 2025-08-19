package com.ss.android.ugc.aweme.commentsticker;

import X.AbstractC2274651Dts;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC683730Ql6;
import X.InterfaceC684500QmL;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import Y.AObjectS287S0100000_17;
import Y.AObjectS351S0200000_17;
import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class RecordCommentStickerComponent extends LogicComponent<InterfaceC683730Ql6> implements InterfaceC683730Ql6, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final RecordCommentStickerComponent c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final Lazy g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC683730Ql6
    public final void LJJJIL() {
        s0().LLJLIL();
    }

    @Override // X.InterfaceC683730Ql6
    public final void S9() {
        s0().S9();
    }

    public final RecordCommentStickerScene s0() {
        return (RecordCommentStickerScene) this.g.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordCommentStickerComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordCommentStickerComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordCommentStickerComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(R.id.von, s0(), "RecordCommentStickerScene");
        if (this.b.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC692890Qzs.class, new ALambdaS901S0100000_17(this, 30));
        }
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = h;
        ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[0])).rw().observe(this, new AObjectS287S0100000_17(this, 2));
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.e.getValue(this, kPropertyArr[1]);
        if (interfaceC689590QuY != null) {
            interfaceC689590QuY.R0().observe(this, new AObjectS351S0200000_17(this, interfaceC689590QuY, 0));
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.f.getValue(this, kPropertyArr[2]);
        if (interfaceC687510QrC != null) {
            interfaceC687510QrC.D11().observe(this, new AObjectS351S0200000_17(this, interfaceC687510QrC, 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // X.InterfaceC683730Ql6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r6) {
        /*
            r5 = this;
            java.lang.Class<X.0QjZ> r0 = X.InterfaceC682780QjZ.class
            X.0Ety r3 = r5.findReadyComponent(r5, r0)
            X.0QjZ r3 = (X.InterfaceC682780QjZ) r3
            java.lang.String r2 = "RecordCommentStickerScene"
            if (r6 != 0) goto L2d
            com.ss.android.ugc.aweme.commentsticker.RecordCommentStickerScene r0 = r5.s0()
            X.0SyA r0 = r0.j
            r1 = 0
            if (r0 != 0) goto L1b
            java.lang.String r0 = "mInteractView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L1b:
            android.view.View r1 = r0.getDrawView()
            boolean r0 = r1 instanceof X.InterfaceC742960SyR
            if (r0 == 0) goto L4a
            X.0SyR r1 = (X.InterfaceC742960SyR) r1
            if (r1 == 0) goto L4a
            boolean r0 = r1.LIZ()
            if (r0 == 0) goto L4a
        L2d:
            r4 = 1
            if (r3 == 0) goto L4a
            boolean r0 = r3.Ey0()
            if (r0 != 0) goto L4a
            X.0QfL r1 = r5.e
            kotlin.reflect.KProperty<java.lang.Object>[] r3 = com.ss.android.ugc.aweme.commentsticker.RecordCommentStickerComponent.h
            r0 = r3[r4]
            java.lang.Object r0 = r1.getValue(r5, r0)
            X.0QuY r0 = (X.InterfaceC689590QuY) r0
            if (r0 == 0) goto L50
            boolean r0 = r0.gy()
            if (r0 != r4) goto L50
        L4a:
            X.1Dts r0 = r5.a
            X.C1382280lxv.LIZIZ(r0, r2)
            return
        L50:
            X.0QfL r1 = r5.f
            r0 = 2
            r0 = r3[r0]
            java.lang.Object r0 = r1.getValue(r5, r0)
            X.0QrC r0 = (X.InterfaceC687510QrC) r0
            if (r0 == 0) goto L64
            boolean r0 = r0.pX0()
            if (r0 != r4) goto L64
            goto L4a
        L64:
            com.ss.android.ugc.aweme.commentsticker.RecordCommentStickerScene r0 = r5.s0()
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r0.getShortVideoContext()
            com.ss.android.ugc.aweme.comment.model.CommentVideoModel r0 = r0.s
            if (r0 == 0) goto L77
            boolean r0 = r0.getDeleted()
            if (r0 != r4) goto L77
            return
        L77:
            X.1Dts r0 = r5.a
            X.C1382280lxv.LJ(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commentsticker.RecordCommentStickerComponent.LIZ(boolean):void");
    }

    public RecordCommentStickerComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = this;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 17));
    }
}
