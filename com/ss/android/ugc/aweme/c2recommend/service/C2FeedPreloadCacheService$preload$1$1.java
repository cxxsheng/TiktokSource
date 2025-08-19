package com.ss.android.ugc.aweme.c2recommend.service;

import X.C14WT;
import X.C20741515zG;
import X.C2226908hE;
import X.C896303Vm;
import androidx.core.view.MotionEventCompat;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFeedListFpsOpt;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2DiskCacheHandler;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2NitaPreloadContextOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.service.C2FeedPreloadCacheService$preload$1$1", f = "C2FeedPreloadCacheService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class C2FeedPreloadCacheService$preload$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
    public final /* synthetic */ String $eventType;
    public final /* synthetic */ boolean $useCoverOpt;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C2FeedPreloadCacheService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2FeedPreloadCacheService$preload$1$1(String str, boolean z, C2FeedPreloadCacheService c2FeedPreloadCacheService, Continuation<? super C2FeedPreloadCacheService$preload$1$1> continuation) {
        super(2, continuation);
        this.$eventType = str;
        this.$useCoverOpt = z;
        this.this$0 = c2FeedPreloadCacheService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2FeedPreloadCacheService$preload$1$1 c2FeedPreloadCacheService$preload$1$1 = new C2FeedPreloadCacheService$preload$1$1(this.$eventType, this.$useCoverOpt, this.this$0, continuation);
        c2FeedPreloadCacheService$preload$1$1.L$0 = obj;
        return c2FeedPreloadCacheService$preload$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new AnonymousClass1(this.$eventType, this.$useCoverOpt, this.this$0, null), 3, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.service.C2FeedPreloadCacheService$preload$1$1$1", f = "C2FeedPreloadCacheService.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_10}, m = "invokeSuspend", n = {"c1AwemeList"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.c2recommend.service.C2FeedPreloadCacheService$preload$1$1$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $eventType;
        public final /* synthetic */ boolean $useCoverOpt;
        public Object L$0;
        public int label;
        public final /* synthetic */ C2FeedPreloadCacheService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, boolean z, C2FeedPreloadCacheService c2FeedPreloadCacheService, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$eventType = str;
            this.$useCoverOpt = z;
            this.this$0 = c2FeedPreloadCacheService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$eventType, this.$useCoverOpt, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<Aweme> listLIZJ;
            C2226908hE c2226908hE;
            UrlModel cover;
            List<String> urlList;
            String uri;
            UrlModel cover2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    listLIZJ = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                listLIZJ = C896303Vm.LIZJ(this.$eventType, true);
                C2FeedCommonCacheManager c2FeedCommonCacheManagerLJIIJ = C2VariableStore.LJIIJ(this.$eventType);
                this.L$0 = listLIZJ;
                this.label = 1;
                obj = c2FeedCommonCacheManagerLJIIJ.LIZJ(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List list = (List) obj;
            if (list != null && (!list.isEmpty())) {
                listLIZJ = list;
            } else if (!Intrinsics.areEqual(this.$eventType, "homepage_square")) {
                listLIZJ = null;
            }
            if (!this.$useCoverOpt) {
                C2FeedPreloadCacheService c2FeedPreloadCacheService = this.this$0;
                String str = this.$eventType;
                c2FeedPreloadCacheService.getClass();
                C2DiskCacheHandler c2DiskCacheHandler = new C2DiskCacheHandler();
                if (listLIZJ != null) {
                    for (Aweme aweme : listLIZJ) {
                        c2DiskCacheHandler.LIZ(aweme, "homepage_square", "cover");
                        Video video = aweme.getVideo();
                        if (video != null && (cover = video.getCover()) != null && (urlList = cover.getUrlList()) != null) {
                            Video video2 = aweme.getVideo();
                            if (video2 == null || (cover2 = video2.getCover()) == null || (uri = cover2.getUri()) == null) {
                                uri = "";
                            }
                            c2226908hE = new C2226908hE(uri, urlList);
                        } else {
                            c2226908hE = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
                        Lazy lazy = DataUtils.LIZ;
                        lightenImageRequestBuilderLoad.callerId(DataUtils.LIZJ(str));
                        lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.IMMEDIATE;
                        C14WT.LIZ(lightenImageRequestBuilderLoad);
                        lightenImageRequestBuilderLoad.loadBitmap();
                    }
                }
            }
            this.this$0.getClass();
            if (C2RecFeedListFpsOpt.LIZ().LIZ() && C2RecFeedListFpsOpt.LIZ().LIZJ()) {
                C20741515zG.LIZ(listLIZJ);
            }
            if (C2NitaPreloadContextOpt.LIZ()) {
                RomUtils.isHuaweiRom();
                RomUtils.isVivoRom();
                RomUtils.isOppoRom();
            }
            return Unit.INSTANCE;
        }
    }
}
