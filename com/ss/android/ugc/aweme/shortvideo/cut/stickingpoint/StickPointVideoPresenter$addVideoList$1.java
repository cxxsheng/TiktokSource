package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import X.C0S1H;
import X.InterfaceC546680LPj;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.vesdk.clipparam.VEClipSourceParam;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$addVideoList$1", f = "StickPointVideoPresenter.kt", i = {0, 0}, l = {237}, m = "invokeSuspend", n = {"$this$launch", "ret"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class StickPointVideoPresenter$addVideoList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $allVideoSize;
    public final /* synthetic */ InterfaceC546680LPj $stickPointEditListener;
    public final /* synthetic */ List<VideoSegment> $videoSegments;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ StickPointVideoPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StickPointVideoPresenter$addVideoList$1(int i, List<? extends VideoSegment> list, StickPointVideoPresenter stickPointVideoPresenter, InterfaceC546680LPj interfaceC546680LPj, Continuation<? super StickPointVideoPresenter$addVideoList$1> continuation) {
        super(2, continuation);
        this.$allVideoSize = i;
        this.$videoSegments = list;
        this.this$0 = stickPointVideoPresenter;
        this.$stickPointEditListener = interfaceC546680LPj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StickPointVideoPresenter$addVideoList$1 stickPointVideoPresenter$addVideoList$1 = new StickPointVideoPresenter$addVideoList$1(this.$allVideoSize, this.$videoSegments, this.this$0, this.$stickPointEditListener, continuation);
        stickPointVideoPresenter$addVideoList$1.L$0 = obj;
        return stickPointVideoPresenter$addVideoList$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$addVideoList$1$1", f = "StickPointVideoPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$addVideoList$1$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.IntRef $ret;
        public final /* synthetic */ InterfaceC546680LPj $stickPointEditListener;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC546680LPj interfaceC546680LPj, Ref.IntRef intRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$stickPointEditListener = interfaceC546680LPj;
            this.$ret = intRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$stickPointEditListener, this.$ret, continuation);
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
                InterfaceC546680LPj interfaceC546680LPj = this.$stickPointEditListener;
                if (interfaceC546680LPj != null) {
                    interfaceC546680LPj.LIZ(this.$ret.element);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$addVideoList$1$2", f = "StickPointVideoPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$addVideoList$1$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC546680LPj $stickPointEditListener;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InterfaceC546680LPj interfaceC546680LPj, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$stickPointEditListener = interfaceC546680LPj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$stickPointEditListener, continuation);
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
                InterfaceC546680LPj interfaceC546680LPj = this.$stickPointEditListener;
                if (interfaceC546680LPj != null) {
                    interfaceC546680LPj.onFailed();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Ref.IntRef intRef;
        int iLJLIIL;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                intRef = (Ref.IntRef) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            int i2 = this.$allVideoSize;
            List<VideoSegment> list = this.$videoSegments;
            Intrinsics.checkNotNull(list);
            int size = i2 - list.size();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (VideoSegment videoSegment : this.$videoSegments) {
                VEClipSourceParam vEClipSourceParam = new VEClipSourceParam();
                vEClipSourceParam.clipFilePath = videoSegment.LJI(false);
                vEClipSourceParam.clipWidth = videoSegment.g;
                vEClipSourceParam.clipHeight = videoSegment.h;
                arrayList.add(vEClipSourceParam);
                VEClipTimelineParam vEClipTimelineParam = new VEClipTimelineParam();
                vEClipTimelineParam.speed = RecordingSpeed.NORMAL.value();
                vEClipTimelineParam.trimIn = 0;
                vEClipTimelineParam.trimOut = (int) videoSegment.c;
                arrayList2.add(vEClipTimelineParam);
            }
            intRef = new Ref.IntRef();
            C0S1H c0s1h = this.this$0.LIZ;
            int iLJIIJJI = -1;
            if (c0s1h != null) {
                iLJLIIL = c0s1h.LJLIIL(size, arrayList, arrayList2);
            } else {
                iLJLIIL = -1;
            }
            intRef.element = iLJLIIL;
            if (iLJLIIL >= 0) {
                C0S1H c0s1h2 = this.this$0.LIZ;
                if (c0s1h2 != null) {
                    iLJIIJJI = c0s1h2.LJIIJJI();
                }
                intRef.element = iLJIIJJI;
                if (iLJIIJJI >= 0) {
                    C0S1H c0s1h3 = this.this$0.LIZ;
                    Intrinsics.checkNotNull(c0s1h3);
                    intRef.element = c0s1h3.LIZLLL();
                }
            }
            if (intRef.element == 0) {
                StickPointVideoPresenter stickPointVideoPresenter = this.this$0;
                int size2 = this.$allVideoSize - this.$videoSegments.size();
                this.L$0 = coroutineScope;
                this.L$1 = intRef;
                this.label = 1;
                if (stickPointVideoPresenter.LJIILIIL(1, size2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(this.$stickPointEditListener, null), 2, null);
                return Unit.INSTANCE;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(this.$stickPointEditListener, intRef, null), 2, null);
        return Unit.INSTANCE;
    }
}
