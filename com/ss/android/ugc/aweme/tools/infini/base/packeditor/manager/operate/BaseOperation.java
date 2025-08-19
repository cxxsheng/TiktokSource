package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate;

import X.C0SR9;
import X.C725320SQl;
import X.C725390SQs;
import X.C725450SQy;
import X.InterfaceC714670Rtu;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.databinding.DataBindingOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class BaseOperation {
    public final C0SR9 LIZ = new C0SR9("", OperationType.UNKNOWN);
    public final String LIZIZ;
    public InterfaceC714670Rtu LIZJ;

    public void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
    }

    public void LIZIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
    }

    public abstract void LIZJ(NLEModel nLEModel);

    public boolean LJII() {
        return this instanceof DataBindingOperation;
    }

    public C0SR9 LIZLLL() {
        return this.LIZ;
    }

    public final InterfaceC714670Rtu LJ() {
        InterfaceC714670Rtu interfaceC714670Rtu = this.LIZJ;
        if (interfaceC714670Rtu != null) {
            return interfaceC714670Rtu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("managerProxy");
        return null;
    }

    public BaseOperation() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.LIZIZ = simpleName;
    }

    public final void LJFF(String debug) {
        Intrinsics.checkNotNullParameter(debug, "debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Operation inner | ");
        sb.append(this.LIZIZ);
        sb.append(" | ");
        sb.append(debug);
        C725390SQs.LIZ(C725450SQy.LIZIZ, StringBuilderCache.release(sb));
    }

    public final void LJI(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Operation inner | ");
        sb.append(this.LIZIZ);
        sb.append(" | ");
        sb.append(error);
        C725390SQs.LIZIZ(StringBuilderCache.release(sb));
    }
}
