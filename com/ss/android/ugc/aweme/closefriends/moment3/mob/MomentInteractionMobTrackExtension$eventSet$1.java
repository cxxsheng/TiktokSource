package com.ss.android.ugc.aweme.closefriends.moment3.mob;

import X.C03B7;
import X.InterfaceC1400690mRc;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class MomentInteractionMobTrackExtension$eventSet$1 extends FunctionReferenceImpl implements Function2<C03B7, InterfaceC1400690mRc, Unit> {
    public MomentInteractionMobTrackExtension$eventSet$1(Object obj) {
        super(2, obj, MomentInteractionMobTrackExtension.class, "onLikeEvent", "onLikeEvent(Lcom/bytedance/ies/ugc/aweme/track/chain/TrackParams;Lcom/ss/android/ugc/aweme/closefriends/moment3/feed/model/aweme/MomentAweme;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C03B7 c03b7, InterfaceC1400690mRc interfaceC1400690mRc) {
        invoke2(c03b7, interfaceC1400690mRc);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C03B7 p0, InterfaceC1400690mRc p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((MomentInteractionMobTrackExtension) this.receiver).onLikeEvent(p0, p1);
    }
}
