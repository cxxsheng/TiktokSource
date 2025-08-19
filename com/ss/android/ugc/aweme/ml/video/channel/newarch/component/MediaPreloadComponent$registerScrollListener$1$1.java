package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1B63;
import X.C1B9D;
import X.C849400XDr;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.cover.CoverLoadPresenter;
import com.ss.android.ugc.aweme.ml.video.ui.MLCoverLoadWithColorImageView;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.YieldKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.MediaPreloadComponent$registerScrollListener$1$1", f = "MediaPreloadComponent.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class MediaPreloadComponent$registerScrollListener$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ MediaPreloadComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaPreloadComponent$registerScrollListener$1$1(MediaPreloadComponent mediaPreloadComponent, Continuation<? super MediaPreloadComponent$registerScrollListener$1$1> continuation) {
        super(1, continuation);
        this.this$0 = mediaPreloadComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MediaPreloadComponent$registerScrollListener$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<C2ItemViewHolder> listLJI;
        Iterator it;
        C1B9D c1b9d;
        Aweme aweme;
        C2FeedBaseViewHolder c2FeedBaseViewHolder;
        C2Card c2Card;
        List list;
        MLCoverLoadWithColorImageView mLCoverLoadWithColorImageView;
        SmartImageView realImageView;
        C849400XDr c849400XDr;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                it = (Iterator) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C1B63 c1b63 = this.this$0.LJIILIIL().getViewContext().LIZ;
            if (c1b63 != null && (listLJI = c1b63.LJI()) != null) {
                it = listLJI.iterator();
            }
            return Unit.INSTANCE;
        }
        while (it.hasNext()) {
            C2ItemViewHolder c2ItemViewHolder = (C2ItemViewHolder) it.next();
            C2Model mCurrentData = c2ItemViewHolder.getMCurrentData();
            String str = null;
            if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null && (aweme = c1b9d.b) != null && (c2ItemViewHolder instanceof C2FeedBaseViewHolder) && (c2FeedBaseViewHolder = (C2FeedBaseViewHolder) c2ItemViewHolder) != null && (c2Card = c2FeedBaseViewHolder.h) != null && (list = (List) c2Card.l.getValue()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof CoverLoadPresenter) {
                        arrayList.add(obj2);
                    }
                }
                CoverLoadPresenter coverLoadPresenter = (CoverLoadPresenter) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                if (coverLoadPresenter != null) {
                    View rootView = coverLoadPresenter.getRootView();
                    if ((rootView instanceof MLCoverLoadWithColorImageView) && (mLCoverLoadWithColorImageView = (MLCoverLoadWithColorImageView) rootView) != null && (realImageView = mLCoverLoadWithColorImageView.getRealImageView()) != null && realImageView.isAttachedToWindow()) {
                        if (realImageView.getDrawable() == null) {
                            coverLoadPresenter.onBindData(aweme);
                        } else {
                            Drawable drawable = realImageView.getDrawable();
                            if ((drawable instanceof C849400XDr) && (c849400XDr = (C849400XDr) drawable) != null) {
                                str = c849400XDr.LIZ;
                            }
                            String aid = aweme.getAid();
                            String str2 = "";
                            if (aid == null) {
                                aid = "";
                            }
                            if (Intrinsics.areEqual(str, aid)) {
                                String aid2 = aweme.getAid();
                                if (aid2 != null) {
                                    str2 = aid2;
                                }
                                coverLoadPresenter.c = str2;
                                coverLoadPresenter.onBindData(aweme);
                            } else {
                                continue;
                            }
                        }
                        this.L$0 = it;
                        this.label = 1;
                        if (YieldKt.yield(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
