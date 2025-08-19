package com.ss.android.ugc.aweme.im.streak.fake.common;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.common.CommonFakeStore", f = "CommonFakeStore.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_TILT}, m = FetchV3Method.METHOD_GET, n = {"this", "cid"}, s = {"L$0", "L$1"})
/* loaded from: classes38.dex */
public final class CommonFakeStore$get$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CommonFakeStore<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonFakeStore$get$1(CommonFakeStore<T> commonFakeStore, Continuation<? super CommonFakeStore$get$1> continuation) {
        super(continuation);
        this.this$0 = commonFakeStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
