package com.ss.android.ugc.gamora.editor;

import X.C0TUH;
import com.ss.android.vesdk.VEEditor;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final /* synthetic */ class CompileProbe$tryInitData$tryInitStateMachine$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public final /* synthetic */ Ref.ObjectRef<Disposable> $startTask;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompileProbe$tryInitData$tryInitStateMachine$2(Ref.ObjectRef<Disposable> objectRef) {
        super(0, Intrinsics.Kotlin.class, "manualCancel", "tryInitData$manualCancel(Lkotlin/jvm/internal/Ref$ObjectRef;)V", 0);
        this.$startTask = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Ref.ObjectRef<Disposable> objectRef = this.$startTask;
        C0TUH.LIZIZ("ManualCancel", true);
        Disposable disposable = objectRef.element;
        if (disposable != null) {
            disposable.dispose();
        }
        VEEditor.cancelCompileProbe();
    }
}
