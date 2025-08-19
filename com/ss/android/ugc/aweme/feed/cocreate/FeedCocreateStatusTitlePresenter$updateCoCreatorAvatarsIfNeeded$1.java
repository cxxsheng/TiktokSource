package com.ss.android.ugc.aweme.feed.cocreate;

import X.C21618419cJ;
import Y.ACListenerS40S0100000_2;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.ArrayList;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.cocreate.FeedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1", f = "FeedCocreateStatusTitlePresenter.kt", i = {}, l = {183, 185}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FeedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ DuxTextView $statusTitleView;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FeedCocreateStatusTitlePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1(Aweme aweme, FeedCocreateStatusTitlePresenter feedCocreateStatusTitlePresenter, DuxTextView duxTextView, Continuation<? super FeedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.this$0 = feedCocreateStatusTitlePresenter;
        this.$statusTitleView = duxTextView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1 feedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1 = new FeedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1(this.$aweme, this.this$0, this.$statusTitleView, continuation);
        feedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1.L$0 = obj;
        return feedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.cocreate.FeedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1$1", f = "FeedCocreateStatusTitlePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.cocreate.FeedCocreateStatusTitlePresenter$updateCoCreatorAvatarsIfNeeded$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ BitmapDrawable $drawable;
        public final /* synthetic */ DuxTextView $statusTitleView;
        public int label;
        public final /* synthetic */ FeedCocreateStatusTitlePresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FeedCocreateStatusTitlePresenter feedCocreateStatusTitlePresenter, BitmapDrawable bitmapDrawable, DuxTextView duxTextView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = feedCocreateStatusTitlePresenter;
            this.$drawable = bitmapDrawable;
            this.$statusTitleView = duxTextView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$drawable, this.$statusTitleView, continuation);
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
                ImageView imageView = (ImageView) this.this$0.getQuery().LJIIJ(R.id.d1u).LJJIJL();
                if (imageView == null) {
                    return Unit.INSTANCE;
                }
                View viewLJJIJL = this.this$0.getQuery().LJJIJL();
                if (viewLJJIJL == null) {
                    return Unit.INSTANCE;
                }
                imageView.setVisibility(0);
                imageView.setImageDrawable(this.$drawable);
                if (!imageView.hasOnClickListeners()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this.$statusTitleView, 2060));
                }
                FeedCocreateStatusTitlePresenter feedCocreateStatusTitlePresenter = this.this$0;
                if (feedCocreateStatusTitlePresenter.q == null) {
                    feedCocreateStatusTitlePresenter.q = ContextCompat.getDrawable(feedCocreateStatusTitlePresenter.getQContext().context(), R.drawable.__res_0x7f0812e8);
                }
                viewLJJIJL.setBackground(feedCocreateStatusTitlePresenter.q);
                this.$statusTitleView.setBackground(null);
                FeedCocreateStatusTitlePresenter feedCocreateStatusTitlePresenter2 = this.this$0;
                if (feedCocreateStatusTitlePresenter2.r == null) {
                    feedCocreateStatusTitlePresenter2.r = this.$statusTitleView.getCompoundDrawables();
                }
                this.$statusTitleView.setCompoundDrawablesRelative(null, null, null, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Aweme aweme = this.$aweme;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            ArrayList arrayList = new ArrayList();
            User author = aweme.getAuthor();
            if (author != null) {
                arrayList.add(C21618419cJ.LIZLLL(aweme, author));
            }
            arrayList.addAll(CoCreatorUtils.LIZJ(aweme));
            FeedCocreateStatusTitlePresenter feedCocreateStatusTitlePresenter = this.this$0;
            List<CoCreatorStruct> listTake = CollectionsKt___CollectionsKt.take(arrayList, 3);
            this.label = 1;
            obj = feedCocreateStatusTitlePresenter.LJJJJLI(coroutineScope, listTake, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.this$0.getQContext().context().getResources(), (Bitmap) obj);
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, bitmapDrawable, this.$statusTitleView, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
