package com.ss.android.ugc.aweme.school.detail.holders;

import X.C0X20;
import X.C858810Xfo;
import X.C858850Xfs;
import X.C871240Xzr;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* loaded from: classes14.dex */
public final class SchoolDetailFlowHolderManager {
    public final C858810Xfo LIZ;

    public final void LIZ() {
        C858810Xfo c858810Xfo = this.LIZ;
        final Pair pair = TuplesKt.to(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowHolderManager$register$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C858850Xfs) obj).LIZIZ);
            }
        }, 1);
        c858810Xfo.getTypePool().getRealPool().register(C858850Xfs.class, SchoolDetailFlowVideoCardHolder.class, new C0X20() { // from class: X.0M53
            @Override // X.C0X20
            public final boolean match(Object obj) {
                return Intrinsics.areEqual(((KProperty1) pair.getFirst()).get(obj), pair.getSecond());
            }
        });
        final Pair pair2 = TuplesKt.to(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowHolderManager$register$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C858850Xfs) obj).LIZIZ);
            }
        }, 2);
        c858810Xfo.getTypePool().getRealPool().register(C858850Xfs.class, SchoolDetailFlexHolder.class, new C0X20() { // from class: X.0M54
            @Override // X.C0X20
            public final boolean match(Object obj) {
                return Intrinsics.areEqual(((KProperty1) pair2.getFirst()).get(obj), pair2.getSecond());
            }
        });
        final Pair pair3 = TuplesKt.to(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowHolderManager$register$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C858850Xfs) obj).LIZIZ);
            }
        }, 3);
        c858810Xfo.getTypePool().getRealPool().register(C858850Xfs.class, C871240Xzr.class, new C0X20() { // from class: X.0M55
            @Override // X.C0X20
            public final boolean match(Object obj) {
                return Intrinsics.areEqual(((KProperty1) pair3.getFirst()).get(obj), pair3.getSecond());
            }
        });
    }

    public SchoolDetailFlowHolderManager(C858810Xfo adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = adapter;
    }
}
