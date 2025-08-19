package com.example.nlecomponent.component;

import X.C762710TpC;
import X.InterfaceC21438318oM;
import X.InterfaceC762690TpA;
import android.content.Context;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class NLEZipUploadComponent implements InterfaceC762690TpA {
    public final Context LIZ;
    public final String LIZIZ;
    public final InterfaceC21438318oM LIZJ;
    public final Function1<? super HashMap<String, Object>, ? extends HashMap<String, Object>> LIZLLL;
    public final Function1<? super HashMap<String, Object>, ? extends HashMap<String, Object>> LJ;
    public InterfaceC762690TpA LJFF;

    @Override // X.InterfaceC762690TpA
    public final InterfaceC762690TpA LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC762690TpA
    public final void LIZJ(InterfaceC762690TpA interfaceC762690TpA) {
        this.LJFF = interfaceC762690TpA;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0148  */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.HashMap] */
    @Override // X.InterfaceC762690TpA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.HashMap<java.lang.String, java.lang.Object> r15, kotlin.coroutines.Continuation<? super java.util.HashMap<java.lang.String, java.lang.Object>> r16) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.nlecomponent.component.NLEZipUploadComponent.LIZIZ(java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public NLEZipUploadComponent(Context context, String creationId, C762710TpC uploadImageListener, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(uploadImageListener, "uploadImageListener");
        this.LIZ = context;
        this.LIZIZ = creationId;
        this.LIZJ = uploadImageListener;
        this.LIZLLL = null;
        this.LJ = function1;
    }
}
