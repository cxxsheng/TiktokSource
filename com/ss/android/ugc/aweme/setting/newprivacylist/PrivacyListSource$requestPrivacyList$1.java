package com.ss.android.ugc.aweme.setting.newprivacylist;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListSource", f = "PrivacyListSource.kt", i = {0, 0, 0}, l = {MotionEventCompat.AXIS_GAS}, m = "requestPrivacyList", n = {"this", "param", "isRefresh"}, s = {"L$0", "L$1", "Z$0"})
/* loaded from: classes14.dex */
public final class PrivacyListSource$requestPrivacyList$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PrivacyListSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivacyListSource$requestPrivacyList$1(PrivacyListSource privacyListSource, Continuation<? super PrivacyListSource$requestPrivacyList$1> continuation) {
        super(continuation);
        this.this$0 = privacyListSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, false, this);
    }
}
