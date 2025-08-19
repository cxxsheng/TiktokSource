package com.ss.android.ugc.aweme.social.infini;

import X.C11HA;
import X.C2199891Awa;
import X.C2317371Fga;
import X.C425250GfA;
import X.C542850LAq;
import X.C567970M9g;
import X.C701930RYm;
import X.C706770RhA;
import X.C708550Rk2;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$parseImages$2$1", f = "InfiniModelImagesParser.kt", i = {}, l = {IMOptSubThreadExperiment.ALL_OPEN, 65, 113}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniModelImagesParser$parseImages$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Continuation<InfiniComposer> $continuation;
    public final /* synthetic */ Intent $intent;
    public final /* synthetic */ boolean $isForPreview;
    public int label;
    public final /* synthetic */ InfiniModelImagesParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniModelImagesParser$parseImages$2$1(InfiniModelImagesParser infiniModelImagesParser, Continuation<? super InfiniComposer> continuation, Activity activity, Intent intent, boolean z, Continuation<? super InfiniModelImagesParser$parseImages$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = infiniModelImagesParser;
        this.$continuation = continuation;
        this.$activity = activity;
        this.$intent = intent;
        this.$isForPreview = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniModelImagesParser$parseImages$2$1(this.this$0, this.$continuation, this.$activity, this.$intent, this.$isForPreview, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            r8 = r16
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r15.label
            r5 = 3
            r7 = 2
            r1 = 1
            r14 = 0
            if (r0 == 0) goto L1a
            if (r0 == r1) goto L42
            if (r0 == r7) goto L5d
            if (r0 != r5) goto L8b
            kotlin.ResultKt.throwOnFailure(r8)
        L17:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
            com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser r3 = r15.this$0
            X.0L7O r0 = r3.LIZ
            X.0GfA r2 = r0.LJI
            if (r2 == 0) goto L45
            r15.label = r1
            r3.getClass()
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$downloadImagesIfNeed$2 r0 = new com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$downloadImagesIfNeed$2
            r0.<init>(r2, r3, r14)
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r15)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L3f
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L3f:
            if (r1 != r4) goto L45
            return r4
        L42:
            kotlin.ResultKt.throwOnFailure(r8)
        L45:
            kotlinx.coroutines.CoroutineDispatcher r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$parseImages$2$1$infiniComposer$1 r3 = new com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$parseImages$2$1$infiniComposer$1
            com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser r2 = r15.this$0
            android.app.Activity r1 = r15.$activity
            android.content.Intent r0 = r15.$intent
            r3.<init>(r2, r1, r0, r14)
            r15.label = r7
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r6, r3, r15)
            if (r8 != r4) goto L60
            return r4
        L5d:
            kotlin.ResultKt.throwOnFailure(r8)
        L60:
            com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r8 = (com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer) r8
            if (r8 != 0) goto L6f
            kotlin.coroutines.Continuation<com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer> r0 = r15.$continuation
            kotlin.Result.m1866constructorimpl(r14)
            r0.resumeWith(r14)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6f:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$parseImages$2$1$2 r7 = new com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$parseImages$2$1$2
            android.content.Intent r9 = r15.$intent
            com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser r10 = r15.this$0
            boolean r11 = r15.$isForPreview
            android.app.Activity r12 = r15.$activity
            kotlin.coroutines.Continuation<com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer> r13 = r15.$continuation
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            r15.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r7, r15)
            if (r0 != r4) goto L17
            return r4
        L8b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$parseImages$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$parseImages$2$1$2", f = "InfiniModelImagesParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$parseImages$2$1$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Continuation<InfiniComposer> $continuation;
        public final /* synthetic */ InfiniComposer $infiniComposer;
        public final /* synthetic */ Intent $intent;
        public final /* synthetic */ boolean $isForPreview;
        public int label;
        public final /* synthetic */ InfiniModelImagesParser this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(InfiniComposer infiniComposer, Intent intent, InfiniModelImagesParser infiniModelImagesParser, boolean z, Activity activity, Continuation<? super InfiniComposer> continuation, Continuation<? super AnonymousClass2> continuation2) {
            super(2, continuation2);
            this.$infiniComposer = infiniComposer;
            this.$intent = intent;
            this.this$0 = infiniModelImagesParser;
            this.$isForPreview = z;
            this.$activity = activity;
            this.$continuation = continuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$infiniComposer, this.$intent, this.this$0, this.$isForPreview, this.$activity, this.$continuation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean bool;
            Boolean bool2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<PackComposer> packs = this.$infiniComposer.getPacks();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packs, 10));
                Iterator<T> it = packs.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ClipComposer) CollectionsKt___CollectionsKt.first((List) ((PackComposer) it.next()).getClips())).getFileUrl());
                }
                this.$intent.putExtra("extra_image_path_pair", C567970M9g.LIZ(arrayList));
                C2199891Awa c2199891AwaLJJJJJL = C2317371Fga.LJII.LJJJJJL();
                String str = this.this$0.LIZ.LIZ;
                if (str == null) {
                    str = "";
                }
                c2199891AwaLJJJJJL.LJFF(str, new C11HA("", false, false, 0L, 0L, true, 60), null);
                MvCreateVideoData mvCreateVideoData = new MvCreateVideoData();
                mvCreateVideoData.isSlideshowMode = true;
                String strLIZ = C708550Rk2.LIZ("contact_video");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append(File.separator);
                sb.append(C542850LAq.LJII(".mp4"));
                mvCreateVideoData.contactVideoPath = StringBuilderCache.release(sb);
                ArrayList<String> arrayList2 = mvCreateVideoData.srcSelectMediaList;
                C425250GfA c425250GfA = this.this$0.LIZ.LJI;
                Intrinsics.checkNotNull(c425250GfA);
                arrayList2.addAll(c425250GfA.LIZIZ());
                if (!this.$isForPreview) {
                    this.$intent.putExtra("extra_video_canvas_width", C706770RhA.LJIIIZ(this.$activity));
                    this.$intent.putExtra("extra_video_canvas_height", C706770RhA.LJI(this.$activity));
                }
                EditPreviewInfo editPreviewInfoLIZ = new C701930RYm(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H).LIZ(mvCreateVideoData);
                Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
                this.$intent.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
                C425250GfA c425250GfA2 = this.this$0.LIZ.LJI;
                if (c425250GfA2 != null && (bool2 = c425250GfA2.LIZJ) != null) {
                    this.$intent.putExtra("open_edit_thumbnail", bool2.booleanValue());
                }
                C425250GfA c425250GfA3 = this.this$0.LIZ.LJI;
                if (c425250GfA3 != null && (bool = c425250GfA3.LIZLLL) != null) {
                    this.$intent.putExtra("disable_add_thumbnail", bool.booleanValue());
                }
                Continuation<InfiniComposer> continuation = this.$continuation;
                InfiniComposer infiniComposer = this.$infiniComposer;
                Result.m1866constructorimpl(infiniComposer);
                continuation.resumeWith(infiniComposer);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
