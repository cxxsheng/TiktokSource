package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.PageBannerBgMaskPresenter$pageScrollObserver$1$onPageScrolled$1", f = "PageBannerBgMaskPresenter.kt", i = {1}, l = {199, CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {"job1"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class PageBannerBgMaskPresenter$pageScrollObserver$1$onPageScrolled$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $endIndex;
    public final /* synthetic */ List<EntItemStruct> $list;
    public final /* synthetic */ float $progress;
    public final /* synthetic */ int $startIndex;
    public Object L$0;
    public int label;
    public final /* synthetic */ PageBannerBgMaskPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageBannerBgMaskPresenter$pageScrollObserver$1$onPageScrolled$1(PageBannerBgMaskPresenter pageBannerBgMaskPresenter, List<EntItemStruct> list, int i, int i2, float f, Continuation<? super PageBannerBgMaskPresenter$pageScrollObserver$1$onPageScrolled$1> continuation) {
        super(2, continuation);
        this.this$0 = pageBannerBgMaskPresenter;
        this.$list = list;
        this.$startIndex = i;
        this.$endIndex = i2;
        this.$progress = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PageBannerBgMaskPresenter$pageScrollObserver$1$onPageScrolled$1(this.this$0, this.$list, this.$startIndex, this.$endIndex, this.$progress, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.PageBannerBgMaskPresenter$pageScrollObserver$1$onPageScrolled$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
