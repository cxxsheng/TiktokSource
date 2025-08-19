package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next;

import X.C2268221DjV;
import X.C535750Kt0;
import X.InterfaceC730080Sdf;
import com.GlobalProxyLancet;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$compress2RGBAWithConcurrent$2", f = "PhotoMvGoNextImpl.kt", i = {}, l = {721, 735}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PhotoMvGoNextImpl$compress2RGBAWithConcurrent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Triple<Integer, Integer, Integer> $triple;
    public final /* synthetic */ MvCreateVideoData $videoData;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PhotoMvGoNextImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoMvGoNextImpl$compress2RGBAWithConcurrent$2(PhotoMvGoNextImpl photoMvGoNextImpl, MvCreateVideoData mvCreateVideoData, Triple<Integer, Integer, Integer> triple, Continuation<? super PhotoMvGoNextImpl$compress2RGBAWithConcurrent$2> continuation) {
        super(2, continuation);
        this.this$0 = photoMvGoNextImpl;
        this.$videoData = mvCreateVideoData;
        this.$triple = triple;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhotoMvGoNextImpl$compress2RGBAWithConcurrent$2 photoMvGoNextImpl$compress2RGBAWithConcurrent$2 = new PhotoMvGoNextImpl$compress2RGBAWithConcurrent$2(this.this$0, this.$videoData, this.$triple, continuation);
        photoMvGoNextImpl$compress2RGBAWithConcurrent$2.L$0 = obj;
        return photoMvGoNextImpl$compress2RGBAWithConcurrent$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$compress2RGBAWithConcurrent$2$3", f = "PhotoMvGoNextImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$compress2RGBAWithConcurrent$2$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MvSourceItemInfo>, Object> {
        public final /* synthetic */ String $argbFileDir;
        public final /* synthetic */ String $bmpFileDir;
        public final /* synthetic */ String $imageFilePath;
        public final /* synthetic */ int $index;
        public final /* synthetic */ Triple<Integer, Integer, Integer> $triple;
        public int label;
        public final /* synthetic */ PhotoMvGoNextImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(PhotoMvGoNextImpl photoMvGoNextImpl, String str, Triple<Integer, Integer, Integer> triple, String str2, String str3, int i, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = photoMvGoNextImpl;
            this.$imageFilePath = str;
            this.$triple = triple;
            this.$argbFileDir = str2;
            this.$bmpFileDir = str3;
            this.$index = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$imageFilePath, this.$triple, this.$argbFileDir, this.$bmpFileDir, this.$index, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MvSourceItemInfo> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PhotoMvGoNextImpl photoMvGoNextImpl = this.this$0;
                String str = this.$imageFilePath;
                Intrinsics.checkNotNull(str);
                Triple<Integer, Integer, Integer> triple = this.$triple;
                String str2 = this.$argbFileDir;
                String str3 = this.$bmpFileDir;
                int i = this.$index;
                photoMvGoNextImpl.getClass();
                return PhotoMvGoNextImpl.LIZ(str, triple, str2, str3, i);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$compress2RGBAWithConcurrent$2$2", f = "PhotoMvGoNextImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.PhotoMvGoNextImpl$compress2RGBAWithConcurrent$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $argbFileDir;
        public final /* synthetic */ String $bmpFileDir;
        public final /* synthetic */ Triple<Integer, Integer, Integer> $triple;
        public final /* synthetic */ MvCreateVideoData $videoData;
        public int label;
        public final /* synthetic */ PhotoMvGoNextImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MvCreateVideoData mvCreateVideoData, PhotoMvGoNextImpl photoMvGoNextImpl, Triple<Integer, Integer, Integer> triple, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$videoData = mvCreateVideoData;
            this.this$0 = photoMvGoNextImpl;
            this.$triple = triple;
            this.$argbFileDir = str;
            this.$bmpFileDir = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$videoData, this.this$0, this.$triple, this.$argbFileDir, this.$bmpFileDir, continuation);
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
                Iterator<String> it = this.$videoData.srcSelectMediaList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    String next = it.next();
                    PhotoMvGoNextImpl photoMvGoNextImpl = this.this$0;
                    Intrinsics.checkNotNull(next);
                    Triple<Integer, Integer, Integer> triple = this.$triple;
                    String str = this.$argbFileDir;
                    String str2 = this.$bmpFileDir;
                    photoMvGoNextImpl.getClass();
                    MvSourceItemInfo mvSourceItemInfoLIZ = PhotoMvGoNextImpl.LIZ(next, triple, str, str2, i);
                    if (mvSourceItemInfoLIZ != null) {
                        Boxing.boxBoolean(this.$videoData.sourceItemList.add(mvSourceItemInfoLIZ));
                    }
                    i = i2;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList<MvSourceItemInfo> arrayList;
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    arrayList = (ArrayList) this.L$0;
                    ResultKt.throwOnFailure(objAwaitAll);
                    Boxing.boxBoolean(arrayList.addAll(CollectionsKt___CollectionsKt.filterNotNull((Iterable) objAwaitAll)));
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objAwaitAll);
            }
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            InterfaceC730080Sdf interfaceC730080SdfLJJIJL = C2268221DjV.LIZ().LJJIJL();
            ShortVideoContext shortVideoContext = this.this$0.LJIIL;
            ShortVideoContext shortVideoContext2 = null;
            if (shortVideoContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                shortVideoContext = null;
            }
            String strLIZIZ = interfaceC730080SdfLJJIJL.LIZIZ(shortVideoContext.F, DraftResourceType.RGBA);
            InterfaceC730080Sdf interfaceC730080SdfLJJIJL2 = C2268221DjV.LIZ().LJJIJL();
            ShortVideoContext shortVideoContext3 = this.this$0.LJIIL;
            if (shortVideoContext3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
            } else {
                shortVideoContext2 = shortVideoContext3;
            }
            String strLIZIZ2 = interfaceC730080SdfLJJIJL2.LIZIZ(shortVideoContext2.F, DraftResourceType.MV_THEME);
            MvCreateVideoData mvCreateVideoData = this.$videoData;
            mvCreateVideoData.sourceItemList.clear();
            mvCreateVideoData.isUseRGBAMode = true;
            if (ToolUtils.isFlyme()) {
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$videoData, this.this$0, this.$triple, strLIZIZ, strLIZIZ2, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator<String> it = this.$videoData.srcSelectMediaList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass3(this.this$0, it.next(), this.$triple, strLIZIZ, strLIZIZ2, i2, null), 2, null));
                    i2++;
                }
                arrayList = this.$videoData.sourceItemList;
                this.L$0 = arrayList;
                this.label = 2;
                objAwaitAll = AwaitKt.awaitAll(arrayList2, this);
                if (objAwaitAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Boxing.boxBoolean(arrayList.addAll(CollectionsKt___CollectionsKt.filterNotNull((Iterable) objAwaitAll)));
            }
        }
        ArrayList<String> srcSelectMediaList = this.$videoData.srcSelectMediaList;
        Intrinsics.checkNotNullExpressionValue(srcSelectMediaList, "srcSelectMediaList");
        if (!srcSelectMediaList.isEmpty()) {
            C535750Kt0.LIZIZ(2, (System.currentTimeMillis() - this.this$0.LJIIIZ) / this.$videoData.srcSelectMediaList.size());
        }
        return Unit.INSTANCE;
    }
}
