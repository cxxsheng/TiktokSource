package com.ss.android.ugc.aweme.nativetext;

import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public final /* synthetic */ class BaseNativeTextInputUIComponent$getBaseActions$1 extends FunctionReferenceImpl implements Function0<TrackingContext> {
    public BaseNativeTextInputUIComponent$getBaseActions$1(Object obj) {
        super(0, obj, BaseNativeTextInputUIComponent.class, "getTrackingContext", "getTrackingContext()Lcom/ss/android/ugc/aweme/services/composer/track/TrackingContext;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final TrackingContext invoke() {
        return ((BaseNativeTextInputUIComponent) this.receiver).B0();
    }
}
