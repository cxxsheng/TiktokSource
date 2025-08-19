package com.ss.android.ugc.aweme.social.utils;

import X.C0GBI;
import X.C0GFX;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager$updateCloudAlbumCount$1", f = "PrivateAwemeCountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PrivateAwemeCountManager$updateCloudAlbumCount$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GBI $callback;
    public final /* synthetic */ String $uid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivateAwemeCountManager$updateCloudAlbumCount$1(String str, C0GBI c0gbi, Continuation<? super PrivateAwemeCountManager$updateCloudAlbumCount$1> continuation) {
        super(2, continuation);
        this.$uid = str;
        this.$callback = c0gbi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrivateAwemeCountManager$updateCloudAlbumCount$1(this.$uid, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = PrivateAwemeCountManager.LIZ;
            if (((Keva) lazy.getValue()).contains(this.$uid)) {
                PrivateAwemeCountManager.LIZIZ.put(this.$uid, Boxing.boxInt(((Keva) lazy.getValue()).getInt(this.$uid, 0)));
                this.$callback.onFinished();
            } else {
                CloudAlbumManager cloudAlbumManager = CloudAlbumManager.LIZ;
                final String str = this.$uid;
                final C0GBI c0gbi = this.$callback;
                cloudAlbumManager.LIZLLL(new Function3<C0GFX, List<? extends C0GFX>, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.social.utils.PrivateAwemeCountManager$updateCloudAlbumCount$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(C0GFX c0gfx, List<? extends C0GFX> list, Boolean bool) {
                        int size;
                        List<? extends C0GFX> list2 = list;
                        bool.booleanValue();
                        Lazy lazy2 = PrivateAwemeCountManager.LIZ;
                        String str2 = str;
                        if (list2 != null) {
                            size = list2.size();
                        } else {
                            size = 0;
                        }
                        PrivateAwemeCountManager.LJFF(size, str2);
                        c0gbi.onFinished();
                        return Unit.INSTANCE;
                    }
                }, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
