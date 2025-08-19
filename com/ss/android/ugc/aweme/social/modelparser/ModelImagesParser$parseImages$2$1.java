package com.ss.android.ugc.aweme.social.modelparser;

import X.C0G9Q;
import X.C0HJ8;
import X.C0SDN;
import X.C0SDU;
import X.C11HA;
import X.C2199891Awa;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C425250GfA;
import X.C542850LAq;
import X.C701930RYm;
import X.C706770RhA;
import X.C708550Rk2;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$parseImages$2$1", f = "ModelImagesParser.kt", i = {1}, l = {49, 52, 70}, m = "invokeSuspend", n = {"pathList"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class ModelImagesParser$parseImages$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Continuation<ArrayList<String>> $continuation;
    public final /* synthetic */ Ref.ObjectRef<ArrayList<String>> $copiedPaths;
    public final /* synthetic */ Intent $intent;
    public final /* synthetic */ boolean $isForPreview;
    public Object L$0;
    public int label;
    public final /* synthetic */ C0G9Q this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ModelImagesParser$parseImages$2$1(C0G9Q c0g9q, Ref.ObjectRef<ArrayList<String>> objectRef, Intent intent, boolean z, Activity activity, Continuation<? super ArrayList<String>> continuation, Continuation<? super ModelImagesParser$parseImages$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = c0g9q;
        this.$copiedPaths = objectRef;
        this.$intent = intent;
        this.$isForPreview = z;
        this.$activity = activity;
        this.$continuation = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelImagesParser$parseImages$2$1(this.this$0, this.$copiedPaths, this.$intent, this.$isForPreview, this.$activity, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$parseImages$2$1$3", f = "ModelImagesParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$parseImages$2$1$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Continuation<ArrayList<String>> $continuation;
        public final /* synthetic */ Ref.ObjectRef<ArrayList<String>> $copiedPaths;
        public final /* synthetic */ Intent $intent;
        public final /* synthetic */ boolean $isForPreview;
        public final /* synthetic */ ArrayList<Triple<String, String, String>> $pathList;
        public int label;
        public final /* synthetic */ C0G9Q this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Intent intent, ArrayList<Triple<String, String, String>> arrayList, C0G9Q c0g9q, boolean z, Activity activity, Continuation<? super ArrayList<String>> continuation, Ref.ObjectRef<ArrayList<String>> objectRef, Continuation<? super AnonymousClass3> continuation2) {
            super(2, continuation2);
            this.$intent = intent;
            this.$pathList = arrayList;
            this.this$0 = c0g9q;
            this.$isForPreview = z;
            this.$activity = activity;
            this.$continuation = continuation;
            this.$copiedPaths = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$intent, this.$pathList, this.this$0, this.$isForPreview, this.$activity, this.$continuation, this.$copiedPaths, continuation);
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
                this.$intent.putExtra("extra_image_path_pair", this.$pathList);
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
                ArrayList<String> arrayList = mvCreateVideoData.srcSelectMediaList;
                C425250GfA c425250GfA = this.this$0.LIZ.LJI;
                Intrinsics.checkNotNull(c425250GfA);
                arrayList.addAll(c425250GfA.LIZIZ());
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
                Continuation<ArrayList<String>> continuation = this.$continuation;
                ArrayList<String> arrayList2 = this.$copiedPaths.element;
                Result.m1866constructorimpl(arrayList2);
                continuation.resumeWith(arrayList2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0086 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r3 = 3
            r6 = 2
            r1 = 1
            r13 = 0
            if (r0 == 0) goto L18
            if (r0 == r1) goto L40
            if (r0 == r6) goto L60
            if (r0 != r3) goto L87
            kotlin.ResultKt.throwOnFailure(r15)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r15)
            X.0G9Q r5 = r14.this$0
            X.0L7O r0 = r5.LIZ
            X.0GfA r4 = r0.LJI
            if (r4 == 0) goto L43
            r14.label = r1
            r5.getClass()
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$downloadImagesIfNeed$2 r0 = new com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$downloadImagesIfNeed$2
            r0.<init>(r4, r5, r13)
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r14)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 == r0) goto L3d
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L3d:
            if (r1 != r2) goto L43
            return r2
        L40:
            kotlin.ResultKt.throwOnFailure(r15)
        L43:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            kotlinx.coroutines.CoroutineDispatcher r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$parseImages$2$1$2 r4 = new com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$parseImages$2$1$2
            X.0G9Q r1 = r14.this$0
            kotlin.jvm.internal.Ref$ObjectRef<java.util.ArrayList<java.lang.String>> r0 = r14.$copiedPaths
            r4.<init>(r1, r7, r0, r13)
            r14.L$0 = r7
            r14.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r5, r4, r14)
            if (r0 != r2) goto L67
            return r2
        L60:
            java.lang.Object r7 = r14.L$0
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            kotlin.ResultKt.throwOnFailure(r15)
        L67:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$parseImages$2$1$3 r5 = new com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$parseImages$2$1$3
            android.content.Intent r6 = r14.$intent
            X.0G9Q r8 = r14.this$0
            boolean r9 = r14.$isForPreview
            android.app.Activity r10 = r14.$activity
            kotlin.coroutines.Continuation<java.util.ArrayList<java.lang.String>> r11 = r14.$continuation
            kotlin.jvm.internal.Ref$ObjectRef<java.util.ArrayList<java.lang.String>> r12 = r14.$copiedPaths
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            r14.L$0 = r13
            r14.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r5, r14)
            if (r0 != r2) goto L15
            return r2
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$parseImages$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$parseImages$2$1$2", f = "ModelImagesParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.modelparser.ModelImagesParser$parseImages$2$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArrayList<String>>, Object> {
        public final /* synthetic */ Ref.ObjectRef<ArrayList<String>> $copiedPaths;
        public final /* synthetic */ ArrayList<Triple<String, String, String>> $pathList;
        public int label;
        public final /* synthetic */ C0G9Q this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C0G9Q c0g9q, ArrayList<Triple<String, String, String>> arrayList, Ref.ObjectRef<ArrayList<String>> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = c0g9q;
            this.$pathList = arrayList;
            this.$copiedPaths = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$pathList, this.$copiedPaths, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArrayList<String>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r5v0, types: [T, java.lang.Object, java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<String> arrayList;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C425250GfA c425250GfA = this.this$0.LIZ.LJI;
                if (c425250GfA != null) {
                    arrayList = c425250GfA.LIZIZ();
                } else {
                    arrayList = new ArrayList<>();
                }
                String str = this.this$0.LIZ.LIZ;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                ArrayList<Triple<String, String, String>> arrayList2 = this.$pathList;
                DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(str);
                ?? arrayList3 = new ArrayList();
                draftPathServiceLJ.LIZLLL(DraftResourceType.MULTI_IMAGE).listFiles();
                int i = 0;
                for (String str3 : arrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str4 = str3;
                    String strLJIILIIL = FileAdapterUtils.LJIILIIL(str4, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C0HJ8.LIZIZ(str4));
                    sb.append('.');
                    sb.append(strLJIILIIL);
                    String strRelease = StringBuilderCache.release(sb);
                    if (C0SDU.LJFF(str4, str)) {
                        Triple tripleLJII = C0SDU.LJII(str4);
                        arrayList3.add(tripleLJII.getFirst());
                        arrayList2.add(new Triple<>(tripleLJII.getFirst(), str4, tripleLJII.getThird()));
                    } else {
                        File fileLIZJ = draftPathServiceLJ.LIZJ(str4, strRelease, DraftResourceType.MULTI_IMAGE);
                        if (fileLIZJ != null) {
                            arrayList3.add(fileLIZJ.getAbsolutePath());
                            arrayList2.add(new Triple<>(fileLIZJ.getAbsolutePath(), str4, ""));
                        }
                    }
                    i = i2;
                }
                this.$copiedPaths.element = arrayList3;
                C0G9Q c0g9q = this.this$0;
                ArrayList arrayList4 = new ArrayList();
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!C2268221DjV.LIZ().LJJLI().LJIILIIL((String) next)) {
                        arrayList4.add(next);
                    }
                }
                C0SDN c0sdnLJJLI = C2268221DjV.LIZ().LJJLI();
                String str5 = c0g9q.LIZ.LIZ;
                if (str5 != null) {
                    str2 = str5;
                }
                c0sdnLJJLI.LJFF(str2, arrayList4);
                return arrayList3;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
