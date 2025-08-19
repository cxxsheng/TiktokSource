package com.ss.android.ugc.aweme.external.ui;

import X.C0LLI;
import X.C0MDO;
import X.C0QQ5;
import X.C1879630yu6;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.services.external.ui.ChangeBanMusicConfig;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.SlidesConfig;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerDispatcher;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$changeBanMusicForSlides$1$1$3", f = "RecordServiceBaseImpl.kt", i = {}, l = {777, 786, 791}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RecordServiceBaseImpl$changeBanMusicForSlides$1$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IRecordService.UICallback $clientCallback;
    public final /* synthetic */ ChangeBanMusicConfig $config;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ SlidesConfig $it;
    public final /* synthetic */ Tarot $tarot;
    public int label;
    public final /* synthetic */ RecordServiceBaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordServiceBaseImpl$changeBanMusicForSlides$1$1$3(SlidesConfig slidesConfig, IRecordService.UICallback uICallback, RecordServiceBaseImpl recordServiceBaseImpl, Context context, ChangeBanMusicConfig changeBanMusicConfig, Tarot tarot, Continuation<? super RecordServiceBaseImpl$changeBanMusicForSlides$1$1$3> continuation) {
        super(2, continuation);
        this.$it = slidesConfig;
        this.$clientCallback = uICallback;
        this.this$0 = recordServiceBaseImpl;
        this.$context = context;
        this.$config = changeBanMusicConfig;
        this.$tarot = tarot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordServiceBaseImpl$changeBanMusicForSlides$1$1$3(this.$it, this.$clientCallback, this.this$0, this.$context, this.$config, this.$tarot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$changeBanMusicForSlides$1$1$3$2", f = "RecordServiceBaseImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$changeBanMusicForSlides$1$1$3$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IRecordService.UICallback $clientCallback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(IRecordService.UICallback uICallback, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$clientCallback = uICallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$clientCallback, continuation);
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
                IRecordService.UICallback uICallback = this.$clientCallback;
                if (uICallback == null) {
                    return null;
                }
                IRecordService.UICallback.DefaultImpls.postFail$default(uICallback, null, 1, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$changeBanMusicForSlides$1$1$3$1", f = "RecordServiceBaseImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.external.ui.RecordServiceBaseImpl$changeBanMusicForSlides$1$1$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0QQ5<C1879630yu6>>, Object> {
        public final /* synthetic */ SlidesConfig $it;
        public final /* synthetic */ Tarot $tarot;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Tarot tarot, SlidesConfig slidesConfig, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$tarot = tarot;
            this.$it = slidesConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$tarot, this.$it, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0QQ5<C1879630yu6>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Tarot tarot = this.$tarot;
                Uri uri = Uri.parse(String.valueOf(this.$it.getTargetVideoPath()));
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                return tarot.LIZ(2, uri);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        boolean z;
        boolean z2;
        Object objLJII = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.ui.RecordServiceBaseImpl$changeBanMusicForSlides$1$1$3", "invokeSuspend", "java/lang/RuntimeException", ProfileManager.VERSION);
            HandlerDispatcher handlerDispatcher = C0MDO.LIZ;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$clientCallback, null);
            this.label = 3;
            if (BuildersKt.withContext(handlerDispatcher, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(objLJII);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objLJII);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objLJII);
        } else {
            ResultKt.throwOnFailure(objLJII);
            String videoPath = this.$it.getVideoPath();
            boolean z3 = false;
            if (videoPath == null || videoPath.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                String targetVideoPath = this.$it.getTargetVideoPath();
                if (targetVideoPath == null || targetVideoPath.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    String targetAudioPath = this.$it.getTargetAudioPath();
                    if (targetAudioPath == null || targetAudioPath.length() == 0) {
                        z3 = true;
                    }
                    if (!z3) {
                        RecordServiceBaseImpl recordServiceBaseImpl = this.this$0;
                        Context context = this.$context;
                        C0LLI c0lli = new C0LLI(this.$config.getOutputDir(), String.valueOf(this.$it.getVideoPath()), 0, String.valueOf(this.$it.getTargetAudioPath()), true, String.valueOf(this.$it.getTargetVideoPath()), "changeBanMusic");
                        this.label = 1;
                        objLJII = recordServiceBaseImpl.LJII(context, c0lli, false, null, this);
                        if (objLJII == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
            IRecordService.UICallback uICallback = this.$clientCallback;
            if (uICallback != null) {
                IRecordService.UICallback.DefaultImpls.postFail$default(uICallback, null, 1, null);
            }
            return Unit.INSTANCE;
        }
        HandlerDispatcher handlerDispatcher2 = C0MDO.LIZ;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$tarot, this.$it, null);
        this.label = 2;
        if (BuildersKt.withContext(handlerDispatcher2, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
