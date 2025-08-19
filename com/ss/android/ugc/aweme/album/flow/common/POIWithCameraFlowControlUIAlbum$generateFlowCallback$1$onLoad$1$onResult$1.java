package com.ss.android.ugc.aweme.album.flow.common;

import X.C0QQP;
import X.C756150Tec;
import X.C756160Ted;
import android.app.Activity;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordPhotoResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.RecordVideoResult;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.flow.common.POIWithCameraFlowControlUIAlbum$generateFlowCallback$1$onLoad$1$onResult$1", f = "POIWithCameraFlowControlUIAlbum.kt", i = {}, l = {317}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class POIWithCameraFlowControlUIAlbum$generateFlowCallback$1$onLoad$1$onResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<MyMediaModel> $mediaModels;
    public final /* synthetic */ IFlowResult $result;
    public int label;
    public final /* synthetic */ C0QQP this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public POIWithCameraFlowControlUIAlbum$generateFlowCallback$1$onLoad$1$onResult$1(C0QQP c0qqp, List<MyMediaModel> list, IFlowResult iFlowResult, Continuation<? super POIWithCameraFlowControlUIAlbum$generateFlowCallback$1$onLoad$1$onResult$1> continuation) {
        super(2, continuation);
        this.this$0 = c0qqp;
        this.$mediaModels = list;
        this.$result = iFlowResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new POIWithCameraFlowControlUIAlbum$generateFlowCallback$1$onLoad$1$onResult$1(this.this$0, this.$mediaModels, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.flow.common.POIWithCameraFlowControlUIAlbum$generateFlowCallback$1$onLoad$1$onResult$1$1", f = "POIWithCameraFlowControlUIAlbum.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.flow.common.POIWithCameraFlowControlUIAlbum$generateFlowCallback$1$onLoad$1$onResult$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MyMediaModel>, Object> {
        public final /* synthetic */ IFlowResult $result;
        public int label;
        public final /* synthetic */ C0QQP this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C0QQP c0qqp, IFlowResult iFlowResult, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c0qqp;
            this.$result = iFlowResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MyMediaModel> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C0QQP c0qqp = this.this$0;
                IFlowResult iFlowResult = this.$result;
                Activity activity = c0qqp.LJFF.get();
                if (activity == null) {
                    return null;
                }
                if (iFlowResult instanceof RecordPhotoResult) {
                    Uri uri = Uri.parse(((RecordPhotoResult) iFlowResult).getLocalPath());
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    C756160Ted c756160TedLIZJ = C756150Tec.LIZJ(activity, uri, false, null);
                    if (c756160TedLIZJ == null) {
                        return null;
                    }
                    return C0QQP.LIZIZ(c756160TedLIZJ);
                }
                if (!(iFlowResult instanceof RecordVideoResult)) {
                    return null;
                }
                Uri uri2 = Uri.parse(((RecordVideoResult) iFlowResult).getLocalPath());
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                C756160Ted c756160TedLIZJ2 = C756150Tec.LIZJ(activity, uri2, true, null);
                if (c756160TedLIZJ2 == null) {
                    return null;
                }
                return C0QQP.LIZIZ(c756160TedLIZJ2);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$result, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj != null) {
            Boxing.boxBoolean(this.$mediaModels.add(obj));
        }
        this.this$0.LJ.invoke(this.$mediaModels);
        return Unit.INSTANCE;
    }
}
