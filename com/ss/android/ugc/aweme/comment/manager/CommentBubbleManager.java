package com.ss.android.ugc.aweme.comment.manager;

import X.InterfaceC1065850djY;
import X.InterfaceC1065860djZ;
import Y.AComparatorS805S0100000_24;
import Y.AConsumerS111S0100000_24;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentBubbleManager {
    public static boolean LIZ;
    public static InterfaceC1065860djZ LIZIZ;
    public static final PriorityQueue<InterfaceC1065860djZ> LIZJ = new PriorityQueue<>(20, new AComparatorS805S0100000_24(AFLambdaS437S0000000_24.get$arr$(3), 0));
    public static final HashMap<InterfaceC1065860djZ, InterfaceC1065850djY> LIZLLL = new HashMap<>();
    public static Disposable LJ;

    @JvmStatic
    public static final void LIZIZ() {
        LIZJ.clear();
        LIZLLL.clear();
        LIZ = false;
        InterfaceC1065860djZ interfaceC1065860djZ = LIZIZ;
        if (interfaceC1065860djZ != null) {
            interfaceC1065860djZ.onDismiss();
        }
        LIZIZ = null;
        Disposable disposable = LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        LJ = null;
    }

    @JvmStatic
    public static final void LIZ(InterfaceC1065860djZ bubbleView) {
        Intrinsics.checkNotNullParameter(bubbleView, "bubbleView");
        InterfaceC1065850djY interfaceC1065850djY = LIZLLL.get(bubbleView);
        if (interfaceC1065850djY != null) {
            interfaceC1065850djY.LIZIZ();
        }
        if (Intrinsics.areEqual(LIZIZ, bubbleView)) {
            LIZIZ = null;
        }
    }

    @JvmStatic
    public static final void LIZJ(InterfaceC1065860djZ bubbleView) {
        Intrinsics.checkNotNullParameter(bubbleView, "bubbleView");
        PriorityQueue<InterfaceC1065860djZ> priorityQueue = LIZJ;
        if (priorityQueue.contains(bubbleView)) {
            priorityQueue.remove(bubbleView);
        } else {
            bubbleView.onDismiss();
        }
    }

    public static void LIZLLL(InterfaceC1065860djZ interfaceC1065860djZ) {
        if (interfaceC1065860djZ == null) {
            return;
        }
        Disposable disposable = LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        if (interfaceC1065860djZ.LIZ() != 0) {
            LJ = Observable.timer(interfaceC1065860djZ.LIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(interfaceC1065860djZ, 235), 13));
        }
        LIZIZ = interfaceC1065860djZ;
        interfaceC1065860djZ.onShow();
    }
}
