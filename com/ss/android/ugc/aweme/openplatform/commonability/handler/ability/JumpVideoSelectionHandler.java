package com.ss.android.ugc.aweme.openplatform.commonability.handler.ability;

import X.C0LG1;
import X.C535900KtF;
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
public final class JumpVideoSelectionHandler implements InterfaceC544590LHi {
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
        if (TextUtils.isEmpty(this.LIZ.LIZIZ().LIZJ)) {
            C535900KtF.LJ(this.LIZIZ, "fromOpenId is empty");
            this.LIZ.LIZIZ().LIZ(20002, "fromOpenId is empty", null);
            return false;
        }
        return this.LIZ.LIZJ();
    }

    public JumpVideoSelectionHandler(InterfaceC544590LHi delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
        this.LIZIZ = "JumpVideoSelectionHandler";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[Catch: Exception -> 0x0165, TryCatch #1 {Exception -> 0x0165, blocks: (B:25:0x0069, B:26:0x006c, B:28:0x0070, B:30:0x0073, B:33:0x007e, B:36:0x0087, B:38:0x0095, B:40:0x00c2, B:42:0x00f7, B:44:0x00fd, B:46:0x0103, B:48:0x0109, B:51:0x0110, B:53:0x011f, B:55:0x0125, B:57:0x012b, B:59:0x0131, B:62:0x0138, B:65:0x0148), top: B:75:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073 A[Catch: Exception -> 0x0165, TryCatch #1 {Exception -> 0x0165, blocks: (B:25:0x0069, B:26:0x006c, B:28:0x0070, B:30:0x0073, B:33:0x007e, B:36:0x0087, B:38:0x0095, B:40:0x00c2, B:42:0x00f7, B:44:0x00fd, B:46:0x0103, B:48:0x0109, B:51:0x0110, B:53:0x011f, B:55:0x0125, B:57:0x012b, B:59:0x0131, B:62:0x0138, B:65:0x0148), top: B:75:0x0069 }] */
    @Override // X.InterfaceC544590LHi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.commonability.handler.ability.JumpVideoSelectionHandler.LJ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
