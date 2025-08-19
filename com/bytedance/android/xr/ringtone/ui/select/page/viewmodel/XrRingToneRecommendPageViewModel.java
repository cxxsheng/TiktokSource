package com.bytedance.android.xr.ringtone.ui.select.page.viewmodel;

import X.C533670Kpe;
import X.C533680Kpf;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.ringtone.net.data.response.XrRingToneRecommendResponse;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class XrRingToneRecommendPageViewModel extends XrRingToneBasePageViewModel {
    public final String l = "recommend";

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final String getScene() {
        return this.l;
    }

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final void fetch() {
        super.fetch();
        this.d = false;
        this.e = 0;
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().plus(new C533680Kpf(CoroutineExceptionHandler.Key, this)), null, new AnonymousClass2(null), 2, null);
    }

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final void loadMore() {
        if (!this.d) {
            return;
        }
        super.loadMore();
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().plus(new C533670Kpe(CoroutineExceptionHandler.Key, this)), null, new C2428212(null), 2, null);
    }

    @DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneRecommendPageViewModel$fetch$2", f = "XrRingToneRecommendPageViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GAS}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneRecommendPageViewModel$fetch$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XrRingToneRecommendPageViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                XrRingToneRecommendPageViewModel$fetch$2$response$1 xrRingToneRecommendPageViewModel$fetch$2$response$1 = new XrRingToneRecommendPageViewModel$fetch$2$response$1(XrRingToneRecommendPageViewModel.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneRecommendPageViewModel$fetch$2$response$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            XrRingToneRecommendResponse xrRingToneRecommendResponse = (XrRingToneRecommendResponse) obj;
            XrRingToneRecommendPageViewModel.this.d = xrRingToneRecommendResponse.getHasMore();
            List<Music> musicList = xrRingToneRecommendResponse.getMusicList();
            if (musicList == null) {
                musicList = CollectionsKt__CollectionsKt.emptyList();
            }
            XrRingToneRecommendPageViewModel.this.e = xrRingToneRecommendResponse.getCursor();
            XrRingToneRecommendPageViewModel xrRingToneRecommendPageViewModel = XrRingToneRecommendPageViewModel.this;
            xrRingToneRecommendPageViewModel.f = false;
            xrRingToneRecommendPageViewModel.Zk1(musicList, true);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneRecommendPageViewModel$loadMore$2", f = "XrRingToneRecommendPageViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneRecommendPageViewModel$loadMore$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2428212 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2428212(Continuation<? super C2428212> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XrRingToneRecommendPageViewModel.this.new C2428212(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                XrRingToneRecommendPageViewModel$loadMore$2$response$1 xrRingToneRecommendPageViewModel$loadMore$2$response$1 = new XrRingToneRecommendPageViewModel$loadMore$2$response$1(XrRingToneRecommendPageViewModel.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneRecommendPageViewModel$loadMore$2$response$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            XrRingToneRecommendResponse xrRingToneRecommendResponse = (XrRingToneRecommendResponse) obj;
            XrRingToneRecommendPageViewModel xrRingToneRecommendPageViewModel = XrRingToneRecommendPageViewModel.this;
            xrRingToneRecommendPageViewModel.f = true;
            xrRingToneRecommendPageViewModel.d = xrRingToneRecommendResponse.getHasMore();
            List<Music> musicList = xrRingToneRecommendResponse.getMusicList();
            if (musicList == null) {
                musicList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (musicList.isEmpty()) {
                XrRingToneRecommendPageViewModel.this.d = false;
            }
            XrRingToneRecommendPageViewModel.this.e = xrRingToneRecommendResponse.getCursor();
            List listEmptyList = (List) XrRingToneRecommendPageViewModel.this.h.getValue();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            XrRingToneRecommendPageViewModel xrRingToneRecommendPageViewModel2 = XrRingToneRecommendPageViewModel.this;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listEmptyList);
            arrayList.addAll(musicList);
            xrRingToneRecommendPageViewModel2.Zk1(arrayList, false);
            return Unit.INSTANCE;
        }
    }
}
