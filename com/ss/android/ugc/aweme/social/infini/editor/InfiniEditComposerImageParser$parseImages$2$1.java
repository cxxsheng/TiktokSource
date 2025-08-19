package com.ss.android.ugc.aweme.social.infini.editor;

import X.C11HA;
import X.C2317371Fga;
import X.C542850LAq;
import X.C567970M9g;
import X.C701930RYm;
import X.C706770RhA;
import X.C708550Rk2;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.editor.InfiniEditComposerImageParser$parseImages$2$1", f = "InfiniEditComposerImageParser.kt", i = {}, l = {48, 99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniEditComposerImageParser$parseImages$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ CancellableContinuation<InfiniComposer> $continuation;
    public final /* synthetic */ Intent $intent;
    public final /* synthetic */ boolean $isForPreview;
    public final /* synthetic */ Ref.ObjectRef<ArrayList<String>> $pathList;
    public int label;
    public final /* synthetic */ InfiniEditComposerImageParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditComposerImageParser$parseImages$2$1(CancellableContinuation<? super InfiniComposer> cancellableContinuation, Ref.ObjectRef<ArrayList<String>> objectRef, InfiniEditComposerImageParser infiniEditComposerImageParser, Activity activity, Intent intent, boolean z, Continuation<? super InfiniEditComposerImageParser$parseImages$2$1> continuation) {
        super(2, continuation);
        this.$continuation = cancellableContinuation;
        this.$pathList = objectRef;
        this.this$0 = infiniEditComposerImageParser;
        this.$activity = activity;
        this.$intent = intent;
        this.$isForPreview = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEditComposerImageParser$parseImages$2$1(this.$continuation, this.$pathList, this.this$0, this.$activity, this.$intent, this.$isForPreview, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.editor.InfiniEditComposerImageParser$parseImages$2$1$2", f = "InfiniEditComposerImageParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.infini.editor.InfiniEditComposerImageParser$parseImages$2$1$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ CancellableContinuation<InfiniComposer> $continuation;
        public final /* synthetic */ InfiniComposer $infiniComposer;
        public final /* synthetic */ Intent $intent;
        public final /* synthetic */ boolean $isForPreview;
        public final /* synthetic */ Ref.ObjectRef<ArrayList<String>> $pathList;
        public int label;
        public final /* synthetic */ InfiniEditComposerImageParser this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Intent intent, Ref.ObjectRef<ArrayList<String>> objectRef, InfiniEditComposerImageParser infiniEditComposerImageParser, boolean z, Activity activity, CancellableContinuation<? super InfiniComposer> cancellableContinuation, InfiniComposer infiniComposer, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$intent = intent;
            this.$pathList = objectRef;
            this.this$0 = infiniEditComposerImageParser;
            this.$isForPreview = z;
            this.$activity = activity;
            this.$continuation = cancellableContinuation;
            this.$infiniComposer = infiniComposer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$intent, this.$pathList, this.this$0, this.$isForPreview, this.$activity, this.$continuation, this.$infiniComposer, continuation);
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
                this.$intent.putExtra("extra_image_path_pair", this.$pathList.element);
                C2317371Fga.LJII.LJJJJJL().LJFF(this.this$0.LIZIZ, new C11HA("", false, false, 0L, 0L, true, 60), null);
                MvCreateVideoData mvCreateVideoData = new MvCreateVideoData();
                mvCreateVideoData.isSlideshowMode = true;
                String strLIZ = C708550Rk2.LIZ("contact_video");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append(File.separator);
                sb.append(C542850LAq.LJII(".mp4"));
                mvCreateVideoData.contactVideoPath = StringBuilderCache.release(sb);
                mvCreateVideoData.srcSelectMediaList.addAll(this.this$0.LIZ.paths());
                if (!this.$isForPreview) {
                    this.$intent.putExtra("extra_video_canvas_width", C706770RhA.LJIIIZ(this.$activity));
                    this.$intent.putExtra("extra_video_canvas_height", C706770RhA.LJI(this.$activity));
                }
                EditPreviewInfo editPreviewInfoLIZ = new C701930RYm(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H).LIZ(mvCreateVideoData);
                Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
                this.$intent.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
                CancellableContinuation<InfiniComposer> cancellableContinuation = this.$continuation;
                InfiniComposer infiniComposer = this.$infiniComposer;
                Result.m1866constructorimpl(infiniComposer);
                cancellableContinuation.resumeWith(infiniComposer);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objWithContext);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        } else {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            InfiniEditComposerImageParser$parseImages$2$1$infiniComposer$1 infiniEditComposerImageParser$parseImages$2$1$infiniComposer$1 = new InfiniEditComposerImageParser$parseImages$2$1$infiniComposer$1(this.this$0, this.$activity, this.$intent, null);
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, infiniEditComposerImageParser$parseImages$2$1$infiniComposer$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        InfiniComposer infiniComposer = (InfiniComposer) objWithContext;
        if (infiniComposer == null) {
            CancellableContinuation<InfiniComposer> cancellableContinuation = this.$continuation;
            Result.m1866constructorimpl(null);
            cancellableContinuation.resumeWith(null);
            return Unit.INSTANCE;
        }
        Ref.ObjectRef<ArrayList<String>> objectRef = this.$pathList;
        List<PackComposer> packs = infiniComposer.getPacks();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packs, 10));
        Iterator<T> it = packs.iterator();
        while (it.hasNext()) {
            arrayList.add(((ClipComposer) CollectionsKt___CollectionsKt.first((List) ((PackComposer) it.next()).getClips())).getFileUrl());
        }
        objectRef.element = C567970M9g.LIZ(arrayList);
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$intent, this.$pathList, this.this$0, this.$isForPreview, this.$activity, this.$continuation, infiniComposer, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
