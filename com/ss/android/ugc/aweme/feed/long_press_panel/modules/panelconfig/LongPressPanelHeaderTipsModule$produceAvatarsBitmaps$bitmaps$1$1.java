package com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig;

import X.C2227308hI;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.modules.panelconfig.LongPressPanelHeaderTipsModule$produceAvatarsBitmaps$bitmaps$1$1", f = "LongPressPanelHeaderTipsModule.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LongPressPanelHeaderTipsModule$produceAvatarsBitmaps$bitmaps$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ IMContact $contact;
    public int label;
    public final /* synthetic */ LongPressPanelHeaderTipsModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelHeaderTipsModule$produceAvatarsBitmaps$bitmaps$1$1(IMContact iMContact, LongPressPanelHeaderTipsModule longPressPanelHeaderTipsModule, Continuation<? super LongPressPanelHeaderTipsModule$produceAvatarsBitmaps$bitmaps$1$1> continuation) {
        super(2, continuation);
        this.$contact = iMContact;
        this.this$0 = longPressPanelHeaderTipsModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongPressPanelHeaderTipsModule$produceAvatarsBitmaps$bitmaps$1$1(this.$contact, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            LongPressPanelHeaderTipsModule longPressPanelHeaderTipsModule = this.this$0;
            IMContact iMContact = this.$contact;
            this.label = 1;
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(iMContact.getDisplayAvatar()));
            lightenImageRequestBuilderLoad.LIZLLL = longPressPanelHeaderTipsModule.LJIJ().LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LPPHeaderTips");
            sb.append(iMContact.getDisplayName());
            lightenImageRequestBuilderLoad.callerId(StringBuilderCache.release(sb));
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0Go4
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    Continuation<Bitmap> continuation = safeContinuation;
                    try {
                        Result.m1866constructorimpl(bitmap);
                        continuation.resumeWith(bitmap);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.mod1.pan1.LongPressPanelHeaderTipsModule$produceAvatarsBitmaps$loadAvatarBitmap$2$1", "ocom21", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    Continuation<Bitmap> continuation = safeContinuation;
                    try {
                        Result.m1866constructorimpl(null);
                        continuation.resumeWith(null);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.lon1.mod1.pan1.LongPressPanelHeaderTipsModule$produceAvatarsBitmaps$loadAvatarBitmap$2$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            });
            obj = safeContinuation.getOrThrow();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
