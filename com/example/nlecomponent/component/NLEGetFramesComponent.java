package com.example.nlecomponent.component;

import X.InterfaceC762690TpA;
import android.content.Context;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLE_GET_FRAME_FLAGS;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NLEGetFramesComponent implements InterfaceC762690TpA {
    public final Context LIZ;
    public final INLEMediaSession LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final NLE_GET_FRAME_FLAGS LJ;
    public final boolean LJFF;
    public final String LJI;
    public final Function1<? super HashMap<String, Object>, ? extends HashMap<String, Object>> LJII;
    public final Function1<? super HashMap<String, Object>, ? extends HashMap<String, Object>> LJIIIIZZ;
    public final Lazy LJIIIZ;
    public ArrayList<Long> LJIIJ;
    public InterfaceC762690TpA LJIIJJI;

    @Override // X.InterfaceC762690TpA
    public final InterfaceC762690TpA LIZ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC762690TpA
    public final void LIZJ(InterfaceC762690TpA interfaceC762690TpA) {
        this.LJIIJJI = interfaceC762690TpA;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.util.ArrayList] */
    @Override // X.InterfaceC762690TpA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.HashMap<java.lang.String, java.lang.Object> r19, kotlin.coroutines.Continuation<? super java.util.HashMap<java.lang.String, java.lang.Object>> r20) {
        /*
            r18 = this;
            r4 = r20
            boolean r0 = r4 instanceof com.example.nlecomponent.component.NLEGetFramesComponent$execute$1
            r5 = r18
            if (r0 == 0) goto La7
            r3 = r4
            com.example.nlecomponent.component.NLEGetFramesComponent$execute$1 r3 = (com.example.nlecomponent.component.NLEGetFramesComponent$execute$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La7
            int r2 = r2 - r1
            r3.label = r2
        L16:
            java.lang.Object r4 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 1
            if (r0 == 0) goto L2d
            if (r0 != r1) goto Lae
            java.lang.Object r10 = r3.L$0
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref.ObjectRef) r10
            kotlin.ResultKt.throwOnFailure(r4)
        L2a:
            T r0 = r10.element
            return r0
        L2d:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r9 = r19
            r0.<init>(r9)
            r10.element = r0
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "time_stamp"
            java.lang.Object r4 = r9.get(r0)
            boolean r0 = r4 instanceof java.util.ArrayList
            if (r0 == 0) goto L63
            java.util.ArrayList r4 = (java.util.ArrayList) r4
        L4f:
            r5.LJIIJ = r4
            if (r4 == 0) goto L5c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r0 = r4.size()
            if (r0 > 0) goto L65
        L5c:
            java.lang.String r0 = r5.LJI
            if (r0 != 0) goto L65
            T r0 = r10.element
            return r0
        L63:
            r4 = 0
            goto L4f
        L65:
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7.element = r0
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.element = r0
            kotlin.jvm.internal.Ref$ObjectRef r8 = new kotlin.jvm.internal.Ref$ObjectRef
            r8.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r8.element = r0
            kotlinx.coroutines.GlobalScope r12 = kotlinx.coroutines.GlobalScope.INSTANCE
            r11 = 0
            com.example.nlecomponent.component.NLEGetFramesComponent$execute$job$1 r4 = new com.example.nlecomponent.component.NLEGetFramesComponent$execute$job$1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r16 = 3
            r13 = r11
            r14 = r11
            r15 = r4
            r17 = r11
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r12, r13, r14, r15, r16, r17)
            r3.L$0 = r10
            r3.label = r1
            java.lang.Object r0 = r0.join(r3)
            if (r0 != r2) goto L2a
            return r2
        La7:
            com.example.nlecomponent.component.NLEGetFramesComponent$execute$1 r3 = new com.example.nlecomponent.component.NLEGetFramesComponent$execute$1
            r3.<init>(r5, r4)
            goto L16
        Lae:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.nlecomponent.component.NLEGetFramesComponent.LIZIZ(java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public NLEGetFramesComponent(Context context, INLEMediaSession nleSession, int i, int i2, NLE_GET_FRAME_FLAGS flag, boolean z, Function1 function1, int i3) {
        i = (i3 & 4) != 0 ? FrameSizeOption.DEFAULT.getValue() : i;
        i2 = (i3 & 8) != 0 ? FrameSizeOption.DEFAULT.getValue() : i2;
        flag = (i3 & 16) != 0 ? NLE_GET_FRAME_FLAGS.NLE_GET_FRAMES_MODE_NORMAL : flag;
        z = (i3 & 32) != 0 ? false : z;
        function1 = (i3 & 256) != 0 ? null : function1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        Intrinsics.checkNotNullParameter(flag, "flag");
        this.LIZ = context;
        this.LIZIZ = nleSession;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = flag;
        this.LJFF = z;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = function1;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 1));
        new HashMap();
    }
}
