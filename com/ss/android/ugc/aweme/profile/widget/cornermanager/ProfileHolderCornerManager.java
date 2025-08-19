package com.ss.android.ugc.aweme.profile.widget.cornermanager;

import X.InterfaceC21293718Eq;
import Y.AComparatorS820S0100000_44;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.PriorityQueue;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ProfileHolderCornerManager<ProtocolContext> {
    public final PriorityQueue<InterfaceC21293718Eq<ProtocolContext>> LIZ = new PriorityQueue<>(5, new AComparatorS820S0100000_44(new ALambdaS981S0100000_44(this, 32), 5));
    public final ArrayList<String> LIZIZ = new ArrayList<>();

    public final void LIZ(ProtocolContext protocolcontext) {
        InterfaceC21293718Eq<ProtocolContext> next;
        Iterator<InterfaceC21293718Eq<ProtocolContext>> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZ(protocolcontext)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Iterator<InterfaceC21293718Eq<ProtocolContext>> it2 = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            InterfaceC21293718Eq<ProtocolContext> next2 = it2.next();
            if (next == null || !Intrinsics.areEqual(next, next2)) {
                next2.hide();
            }
        }
    }
}
