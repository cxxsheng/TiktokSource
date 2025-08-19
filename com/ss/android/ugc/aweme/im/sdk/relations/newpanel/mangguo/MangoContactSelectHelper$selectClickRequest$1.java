package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper", f = "MangoContactSelectHelper.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {560, 837}, m = "selectClickRequest", n = {"from", Scene.SCENE_SERVICE, MiPushMessage.KEY_EXTRA, "from", Scene.SCENE_SERVICE, MiPushMessage.KEY_EXTRA, "conversation", "disposable"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes31.dex */
public final class MangoContactSelectHelper$selectClickRequest$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MangoContactSelectHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MangoContactSelectHelper$selectClickRequest$1(MangoContactSelectHelper mangoContactSelectHelper, Continuation<? super MangoContactSelectHelper$selectClickRequest$1> continuation) {
        super(continuation);
        this.this$0 = mangoContactSelectHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJII(null, null, null, null, this);
    }
}
