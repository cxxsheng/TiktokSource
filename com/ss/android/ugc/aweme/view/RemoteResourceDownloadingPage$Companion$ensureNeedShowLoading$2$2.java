package com.ss.android.ugc.aweme.view;

import X.C091X;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.ugc.aweme.EditorInstance;
import java.util.List;
import kotlin.ResultKt;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2", f = "RemoteResourceDownloadingPage.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ BizDataSchemaCompat $bizData;
    public final /* synthetic */ EditorInstance $editorInstance;
    public final /* synthetic */ C091X $listener;
    public final /* synthetic */ MutableSharedFlow<Integer> $shareFlow;
    public final /* synthetic */ String $uniqueKey;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2(MutableSharedFlow<Integer> mutableSharedFlow, C091X c091x, String str, EditorInstance editorInstance, BizDataSchemaCompat bizDataSchemaCompat, Activity activity, Continuation<? super RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2> continuation) {
        super(2, continuation);
        this.$shareFlow = mutableSharedFlow;
        this.$listener = c091x;
        this.$uniqueKey = str;
        this.$editorInstance = editorInstance;
        this.$bizData = bizDataSchemaCompat;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2 remoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2 = new RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2(this.$shareFlow, this.$listener, this.$uniqueKey, this.$editorInstance, this.$bizData, this.$activity, continuation);
        remoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2.L$0 = obj;
        return remoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objAwaitAll = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objAwaitAll);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwaitAll);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            RemoteResourceDownloadingPageKt.LIZ(this.$shareFlow, Boxing.boxInt(0));
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1(this.$uniqueKey, this.$editorInstance, this.$bizData, this.$listener, null), 2, null);
            BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$showLoadingPage$1(this.$activity, null), 2, null);
            Deferred[] deferredArr = {deferredAsync$default, BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$delayJob$1(null), 2, null)};
            this.label = 1;
            objAwaitAll = AwaitKt.awaitAll(deferredArr, this);
            if (objAwaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) objAwaitAll;
        CharSequence charSequence = (CharSequence) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (charSequence != null && charSequence.length() != 0) {
            C091X c091x = this.$listener;
            Object objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) list);
            Intrinsics.checkNotNull(objFirst);
            c091x.onSuccess((String) objFirst);
        } else {
            this.$listener.onError("");
        }
        return Unit.INSTANCE;
    }
}
