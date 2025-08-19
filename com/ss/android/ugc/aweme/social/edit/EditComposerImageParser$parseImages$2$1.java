package com.ss.android.ugc.aweme.social.edit;

import X.C11HA;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C400910Fh0;
import X.C421710GYs;
import X.C542850LAq;
import X.C701930RYm;
import X.C706770RhA;
import X.C708550Rk2;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerImageParser$parseImages$2$1", f = "EditComposerImageParser.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_12, 58}, m = "invokeSuspend", n = {"pathList"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class EditComposerImageParser$parseImages$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ CancellableContinuation<ArrayList<String>> $continuation;
    public final /* synthetic */ Ref.ObjectRef<ArrayList<String>> $copiedPaths;
    public final /* synthetic */ Intent $intent;
    public final /* synthetic */ boolean $isForPreview;
    public Object L$0;
    public int label;
    public final /* synthetic */ C421710GYs this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditComposerImageParser$parseImages$2$1(C421710GYs c421710GYs, Ref.ObjectRef<ArrayList<String>> objectRef, Intent intent, boolean z, Activity activity, CancellableContinuation<? super ArrayList<String>> cancellableContinuation, Continuation<? super EditComposerImageParser$parseImages$2$1> continuation) {
        super(2, continuation);
        this.this$0 = c421710GYs;
        this.$copiedPaths = objectRef;
        this.$intent = intent;
        this.$isForPreview = z;
        this.$activity = activity;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditComposerImageParser$parseImages$2$1(this.this$0, this.$copiedPaths, this.$intent, this.$isForPreview, this.$activity, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = (ArrayList) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            arrayList = new ArrayList();
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, arrayList, this.$copiedPaths, null);
            this.L$0 = arrayList;
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$intent, arrayList, this.this$0, this.$isForPreview, this.$activity, this.$continuation, this.$copiedPaths, null);
        this.L$0 = null;
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerImageParser$parseImages$2$1$1", f = "EditComposerImageParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.edit.EditComposerImageParser$parseImages$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ArrayList<String>>, Object> {
        public final /* synthetic */ Ref.ObjectRef<ArrayList<String>> $copiedPaths;
        public final /* synthetic */ ArrayList<Triple<String, String, String>> $pathList;
        public int label;
        public final /* synthetic */ C421710GYs this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C421710GYs c421710GYs, ArrayList<Triple<String, String, String>> arrayList, Ref.ObjectRef<ArrayList<String>> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c421710GYs;
            this.$pathList = arrayList;
            this.$copiedPaths = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$pathList, this.$copiedPaths, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ArrayList<String>> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Object, java.util.ArrayList, java.util.List] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int length;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<String> listLIZ = C400910Fh0.LIZ(this.this$0.LIZ);
                String str = this.this$0.LIZIZ;
                ArrayList<Triple<String, String, String>> arrayList = this.$pathList;
                DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(str);
                ?? arrayList2 = new ArrayList();
                File[] fileArrListFiles = draftPathServiceLJ.LIZLLL(DraftResourceType.MULTI_IMAGE).listFiles();
                if (fileArrListFiles != null) {
                    length = fileArrListFiles.length;
                } else {
                    length = 0;
                }
                Iterator it = ((ArrayList) listLIZ).iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str2 = (String) next;
                    String strLJIILIIL = FileAdapterUtils.LJIILIIL(str2, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i + length);
                    sb.append('.');
                    sb.append(strLJIILIIL);
                    File fileLIZJ = draftPathServiceLJ.LIZJ(str2, StringBuilderCache.release(sb), DraftResourceType.MULTI_IMAGE);
                    if (fileLIZJ != null) {
                        arrayList2.add(fileLIZJ.getAbsolutePath());
                        arrayList.add(new Triple<>(fileLIZJ.getAbsolutePath(), str2, ""));
                    }
                    i = i2;
                }
                this.$copiedPaths.element = arrayList2;
                C2268221DjV.LIZ().LJJLI().LJIIZILJ(this.this$0.LIZIZ, arrayList2);
                return arrayList2;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.edit.EditComposerImageParser$parseImages$2$1$2", f = "EditComposerImageParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.edit.EditComposerImageParser$parseImages$2$1$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ CancellableContinuation<ArrayList<String>> $continuation;
        public final /* synthetic */ Ref.ObjectRef<ArrayList<String>> $copiedPaths;
        public final /* synthetic */ Intent $intent;
        public final /* synthetic */ boolean $isForPreview;
        public final /* synthetic */ ArrayList<Triple<String, String, String>> $pathList;
        public int label;
        public final /* synthetic */ C421710GYs this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Intent intent, ArrayList<Triple<String, String, String>> arrayList, C421710GYs c421710GYs, boolean z, Activity activity, CancellableContinuation<? super ArrayList<String>> cancellableContinuation, Ref.ObjectRef<ArrayList<String>> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$intent = intent;
            this.$pathList = arrayList;
            this.this$0 = c421710GYs;
            this.$isForPreview = z;
            this.$activity = activity;
            this.$continuation = cancellableContinuation;
            this.$copiedPaths = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$intent, this.$pathList, this.this$0, this.$isForPreview, this.$activity, this.$continuation, this.$copiedPaths, continuation);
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
                this.$intent.putExtra("extra_image_path_pair", this.$pathList);
                C2317371Fga.LJII.LJJJJJL().LJFF(this.this$0.LIZIZ, new C11HA("", false, false, 0L, 0L, true, 60), null);
                MvCreateVideoData mvCreateVideoData = new MvCreateVideoData();
                mvCreateVideoData.isSlideshowMode = true;
                String strLIZ = C708550Rk2.LIZ("contact_video");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append(File.separator);
                sb.append(C542850LAq.LJII(".mp4"));
                mvCreateVideoData.contactVideoPath = StringBuilderCache.release(sb);
                mvCreateVideoData.srcSelectMediaList.addAll(C400910Fh0.LIZ(this.this$0.LIZ));
                if (!this.$isForPreview) {
                    this.$intent.putExtra("extra_video_canvas_width", C706770RhA.LJIIIZ(this.$activity));
                    this.$intent.putExtra("extra_video_canvas_height", C706770RhA.LJI(this.$activity));
                }
                EditPreviewInfo editPreviewInfoLIZ = new C701930RYm(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H).LIZ(mvCreateVideoData);
                Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
                this.$intent.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
                CancellableContinuation<ArrayList<String>> cancellableContinuation = this.$continuation;
                ArrayList<String> arrayList = this.$copiedPaths.element;
                Result.m1866constructorimpl(arrayList);
                cancellableContinuation.resumeWith(arrayList);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
