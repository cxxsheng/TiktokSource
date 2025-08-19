package com.ixigua.create.publish.video.coverpick;

import X.C1770180w3Z;
import X.C548330LVs;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;
import com.ss.android.vesdk.VEUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.XGVideoCutFragment$findViews$1$1$call$1", f = "XGVideoCutFragment.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class XGVideoCutFragment$findViews$1$1$call$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Uri $imagePath;
    public final /* synthetic */ C548330LVs $ixgveManageService;
    public int label;
    public final /* synthetic */ C1770180w3Z this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XGVideoCutFragment$findViews$1$1$call$1(C548330LVs c548330LVs, C1770180w3Z c1770180w3Z, Uri uri, Continuation<? super XGVideoCutFragment$findViews$1$1$call$1> continuation) {
        super(2, continuation);
        this.$ixgveManageService = c548330LVs;
        this.this$0 = c1770180w3Z;
        this.$imagePath = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XGVideoCutFragment$findViews$1$1$call$1(this.$ixgveManageService, this.this$0, this.$imagePath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.XGVideoCutFragment$findViews$1$1$call$1$1", f = "XGVideoCutFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ixigua.create.publish.video.coverpick.XGVideoCutFragment$findViews$1$1$call$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Uri $imagePath;
        public final /* synthetic */ C548330LVs $ixgveManageService;
        public int label;
        public final /* synthetic */ C1770180w3Z this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1770180w3Z c1770180w3Z, C548330LVs c548330LVs, Uri uri, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c1770180w3Z;
            this.$ixgveManageService = c548330LVs;
            this.$imagePath = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$ixgveManageService, this.$imagePath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VideoAttachment videoAttachment = this.this$0.k;
                Intrinsics.checkNotNull(videoAttachment);
                C548330LVs c548330LVs = this.$ixgveManageService;
                String strInVideo = this.$imagePath.getPath();
                Intrinsics.checkNotNull(strInVideo);
                c548330LVs.getClass();
                Intrinsics.checkNotNullParameter(strInVideo, "strInVideo");
                VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(strInVideo);
                if (videoFileInfo != null) {
                    i = videoFileInfo.duration;
                } else {
                    i = 0;
                }
                videoAttachment.k = i;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            if (this.$ixgveManageService != null) {
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$ixgveManageService, this.$imagePath, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        this.this$0.initViews();
        return Unit.INSTANCE;
    }
}
