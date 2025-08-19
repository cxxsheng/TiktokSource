package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.PageBannerBgMaskPresenter$pageScrollObserver$1$onPageSelected$preLoadColor$1", f = "PageBannerBgMaskPresenter.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PageBannerBgMaskPresenter$pageScrollObserver$1$onPageSelected$preLoadColor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $index;
    public final /* synthetic */ List<EntItemStruct> $list;
    public int label;
    public final /* synthetic */ PageBannerBgMaskPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageBannerBgMaskPresenter$pageScrollObserver$1$onPageSelected$preLoadColor$1(PageBannerBgMaskPresenter pageBannerBgMaskPresenter, List<EntItemStruct> list, int i, Continuation<? super PageBannerBgMaskPresenter$pageScrollObserver$1$onPageSelected$preLoadColor$1> continuation) {
        super(2, continuation);
        this.this$0 = pageBannerBgMaskPresenter;
        this.$list = list;
        this.$index = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PageBannerBgMaskPresenter$pageScrollObserver$1$onPageSelected$preLoadColor$1(this.this$0, this.$list, this.$index, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EntItemBaseInfo baseInfo;
        UrlModel cover;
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
            TheaterPageVM theaterPageVM = (TheaterPageVM) this.this$0.c.getValue();
            EntItemStruct entItemStruct = (EntItemStruct) CollectionsKt___CollectionsKt.getOrNull(this.$list, this.$index);
            if (entItemStruct != null && (baseInfo = entItemStruct.getBaseInfo()) != null && (cover = baseInfo.getCover()) != null) {
                this.label = 1;
                if (theaterPageVM.Yk1(cover, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }
}
