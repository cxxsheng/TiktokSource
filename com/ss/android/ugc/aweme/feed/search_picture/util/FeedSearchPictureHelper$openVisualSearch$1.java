package com.ss.android.ugc.aweme.feed.search_picture.util;

import X.C227700nY;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ISearchService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS102S0400000_24;
import kotlin.jvm.internal.ALambdaS55S1300000_26;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureHelper$openVisualSearch$1", f = "FeedSearchPictureHelper.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class FeedSearchPictureHelper$openVisualSearch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ Bundle $bundle;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Integer $itemPlayTime;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSearchPictureHelper$openVisualSearch$1(FragmentActivity fragmentActivity, Bitmap bitmap, Context context, Bundle bundle, Integer num, Continuation<? super FeedSearchPictureHelper$openVisualSearch$1> continuation) {
        super(2, continuation);
        this.$activity = fragmentActivity;
        this.$bitmap = bitmap;
        this.$context = context;
        this.$bundle = bundle;
        this.$itemPlayTime = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedSearchPictureHelper$openVisualSearch$1(this.$activity, this.$bitmap, this.$context, this.$bundle, this.$itemPlayTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            if (C227700nY.LIZ) {
                AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                asyncServiceFrom.withDialog(this.$activity);
                asyncServiceFrom.execute(new ALambdaS102S0400000_24(this.$context, this.$bundle, this.$itemPlayTime, this.$bitmap, 4)).onFailure(AFLambdaS362S0000000_9.get$arr$(134));
                return Unit.INSTANCE;
            }
            FragmentActivity fragmentActivity = this.$activity;
            Bitmap bitmap = this.$bitmap;
            this.label = 1;
            objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new FeedSearchPictureHelper$saveBitmap$2(fragmentActivity, bitmap, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) objWithContext;
        if (str == null) {
            return Unit.INSTANCE;
        }
        Fresco.getImagePipeline().evictFromCache(Uri.parse(str));
        AsyncService asyncServiceFrom2 = AsyncService.Companion.from(ISearchService.class);
        asyncServiceFrom2.withDialog(this.$activity);
        asyncServiceFrom2.execute(new ALambdaS55S1300000_26(this.$activity, this.$bundle, str, this.$itemPlayTime, 2)).onFailure(AFLambdaS362S0000000_9.get$arr$(135));
        return Unit.INSTANCE;
    }
}
