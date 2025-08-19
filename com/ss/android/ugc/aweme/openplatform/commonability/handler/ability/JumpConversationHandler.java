package com.ss.android.ugc.aweme.openplatform.commonability.handler.ability;

import X.C0LG1;
import X.C544600LHj;
import X.C544620LHl;
import X.InterfaceC544550LHe;
import X.InterfaceC544590LHi;
import android.content.Context;
import android.text.TextUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class JumpConversationHandler implements InterfaceC544590LHi {
    public final InterfaceC544590LHi LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC544590LHi
    public final C0LG1 LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC544590LHi
    public final C544620LHl LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC544590LHi
    public final Object LIZLLL(String str, List list, InterfaceC544550LHe interfaceC544550LHe, ContinuationImpl continuationImpl) {
        return this.LIZ.LIZLLL(str, list, interfaceC544550LHe, continuationImpl);
    }

    @Override // X.InterfaceC544590LHi
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.InterfaceC544590LHi
    public final Context getContext() {
        return this.LIZ.getContext();
    }

    @Override // X.InterfaceC544590LHi
    public final C544600LHj getRequest() {
        return this.LIZ.getRequest();
    }

    @Override // X.InterfaceC544590LHi
    public final String getScope() {
        return this.LIZ.getScope();
    }

    @Override // X.InterfaceC544590LHi
    public final Object requestCheckPermission(C0LG1 c0lg1, Continuation<? super Unit> continuation) {
        return this.LIZ.requestCheckPermission(c0lg1, continuation);
    }

    @Override // X.InterfaceC544590LHi
    public final boolean LIZJ() {
        if (TextUtils.isEmpty(this.LIZ.LIZIZ().LIZIZ)) {
            this.LIZ.LIZIZ().LIZ(20002, "targetOpenId is empty", null);
            return false;
        }
        return this.LIZ.LIZJ();
    }

    public JumpConversationHandler(InterfaceC544590LHi delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
        this.LIZIZ = "JumpConversationHandler";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[Catch: Exception -> 0x00c5, TryCatch #1 {Exception -> 0x00c5, blocks: (B:25:0x0069, B:26:0x006c, B:28:0x0070, B:30:0x0073, B:33:0x007e, B:36:0x0087), top: B:46:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073 A[Catch: Exception -> 0x00c5, TryCatch #1 {Exception -> 0x00c5, blocks: (B:25:0x0069, B:26:0x006c, B:28:0x0070, B:30:0x0073, B:33:0x007e, B:36:0x0087), top: B:46:0x0069 }] */
    @Override // X.InterfaceC544590LHi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.commonability.handler.ability.JumpConversationHandler.LJ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
