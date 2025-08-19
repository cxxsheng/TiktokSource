package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import X.C09I5;
import X.C09I9;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.PageBannerBgMaskPresenter$onBind$1$2", f = "PageBannerBgMaskPresenter.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PageBannerBgMaskPresenter$onBind$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ PageBannerBgMaskPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageBannerBgMaskPresenter$onBind$1$2(PageBannerBgMaskPresenter pageBannerBgMaskPresenter, Continuation<? super PageBannerBgMaskPresenter$onBind$1$2> continuation) {
        super(2, continuation);
        this.this$0 = pageBannerBgMaskPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PageBannerBgMaskPresenter$onBind$1$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EntItemStruct entItemStruct;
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
            List<EntItemStruct> list = this.this$0.a;
            if (list != null && (entItemStruct = (EntItemStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null && (baseInfo = entItemStruct.getBaseInfo()) != null && (cover = baseInfo.getCover()) != null) {
                this.label = 1;
                obj = theaterPageVM.Yk1(cover, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        C09I5 c09i5 = (C09I5) obj;
        if (c09i5 instanceof C09I9) {
            int iIntValue = ((Number) ((C09I9) c09i5).LIZIZ).intValue();
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iIntValue, 16777215 & iIntValue});
            View view = this.this$0.h;
            if (view != null) {
                view.setBackgroundColor(iIntValue);
            }
            View view2 = this.this$0.h;
            if (view2 != null) {
                ViewExtensionsKt.LJIIIIZZ(view2);
            }
            View view3 = this.this$0.i;
            if (view3 != null) {
                view3.setBackground(gradientDrawable);
            }
            View view4 = this.this$0.i;
            if (view4 != null) {
                ViewExtensionsKt.LJIIIIZZ(view4);
            }
        }
        return Unit.INSTANCE;
    }
}
