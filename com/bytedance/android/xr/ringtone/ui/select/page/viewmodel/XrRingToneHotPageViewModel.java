package com.bytedance.android.xr.ringtone.ui.select.page.viewmodel;

import X.C533640Kpb;
import X.C533650Kpc;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.music.model.ChartDetail;
import com.ss.android.ugc.aweme.music.model.ChartMusicStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicChartListResponse;
import java.util.ArrayList;
import java.util.Iterator;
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
public final class XrRingToneHotPageViewModel extends XrRingToneBasePageViewModel {
    public final String l = "hot";

    /* renamed from: m, reason: collision with root package name */
    public String f7409m = "";

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final String getScene() {
        return this.l;
    }

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final void fetch() {
        super.fetch();
        this.f7409m = "";
        this.d = false;
        this.e = 0;
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().plus(new C533650Kpc(CoroutineExceptionHandler.Key, this)), null, new AnonymousClass2(null), 2, null);
    }

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final void loadMore() {
        if (!this.d) {
            return;
        }
        super.loadMore();
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().plus(new C533640Kpb(CoroutineExceptionHandler.Key, this)), null, new C2428202(null), 2, null);
    }

    @DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHotPageViewModel$fetch$2", f = "XrRingToneHotPageViewModel.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHotPageViewModel$fetch$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XrRingToneHotPageViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel, com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHotPageViewModel] */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            ?? EmptyList;
            Music musicLIZ;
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
                XrRingToneHotPageViewModel$fetch$2$response$1 xrRingToneHotPageViewModel$fetch$2$response$1 = new XrRingToneHotPageViewModel$fetch$2$response$1(XrRingToneHotPageViewModel.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneHotPageViewModel$fetch$2$response$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MusicChartListResponse musicChartListResponse = (MusicChartListResponse) obj;
            XrRingToneHotPageViewModel xrRingToneHotPageViewModel = XrRingToneHotPageViewModel.this;
            Integer hasMore = musicChartListResponse.getHasMore();
            if (hasMore != null && hasMore.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            xrRingToneHotPageViewModel.d = z;
            XrRingToneHotPageViewModel xrRingToneHotPageViewModel2 = XrRingToneHotPageViewModel.this;
            String version = musicChartListResponse.getVersion();
            if (version == null) {
                version = "";
            }
            xrRingToneHotPageViewModel2.f7409m = version;
            List<ChartDetail> listLJJLIIIJLJLI = musicChartListResponse.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null) {
                EmptyList = new ArrayList();
                Iterator it = listLJJLIIIJLJLI.iterator();
                while (it.hasNext()) {
                    ChartMusicStruct chartMusicStructLIZ = ((ChartDetail) it.next()).LIZ();
                    if (chartMusicStructLIZ != null && (musicLIZ = chartMusicStructLIZ.LIZ()) != null) {
                        EmptyList.add(musicLIZ);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ?? r1 = XrRingToneHotPageViewModel.this;
            r1.e += 50;
            r1.f = false;
            r1.Zk1(EmptyList, true);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHotPageViewModel$loadMore$2", f = "XrRingToneHotPageViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHotPageViewModel$loadMore$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2428202 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2428202(Continuation<? super C2428202> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XrRingToneHotPageViewModel.this.new C2428202(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ?? EmptyList;
            Music musicLIZ;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                XrRingToneHotPageViewModel$loadMore$2$response$1 xrRingToneHotPageViewModel$loadMore$2$response$1 = new XrRingToneHotPageViewModel$loadMore$2$response$1(XrRingToneHotPageViewModel.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneHotPageViewModel$loadMore$2$response$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MusicChartListResponse musicChartListResponse = (MusicChartListResponse) obj;
            XrRingToneHotPageViewModel xrRingToneHotPageViewModel = XrRingToneHotPageViewModel.this;
            xrRingToneHotPageViewModel.f = true;
            Integer hasMore = musicChartListResponse.getHasMore();
            if (hasMore == null || hasMore.intValue() != 1) {
                z = false;
            }
            xrRingToneHotPageViewModel.d = z;
            XrRingToneHotPageViewModel xrRingToneHotPageViewModel2 = XrRingToneHotPageViewModel.this;
            String version = musicChartListResponse.getVersion();
            if (version == null) {
                version = "";
            }
            xrRingToneHotPageViewModel2.f7409m = version;
            List<ChartDetail> listLJJLIIIJLJLI = musicChartListResponse.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null) {
                EmptyList = new ArrayList();
                Iterator it = listLJJLIIIJLJLI.iterator();
                while (it.hasNext()) {
                    ChartMusicStruct chartMusicStructLIZ = ((ChartDetail) it.next()).LIZ();
                    if (chartMusicStructLIZ != null && (musicLIZ = chartMusicStructLIZ.LIZ()) != null) {
                        EmptyList.add(musicLIZ);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (EmptyList.isEmpty()) {
                XrRingToneHotPageViewModel.this.d = false;
            }
            XrRingToneHotPageViewModel xrRingToneHotPageViewModel3 = XrRingToneHotPageViewModel.this;
            xrRingToneHotPageViewModel3.e += 50;
            List listEmptyList = (List) xrRingToneHotPageViewModel3.h.getValue();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            XrRingToneHotPageViewModel xrRingToneHotPageViewModel4 = XrRingToneHotPageViewModel.this;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listEmptyList);
            arrayList.addAll(EmptyList);
            xrRingToneHotPageViewModel4.Zk1(arrayList, false);
            return Unit.INSTANCE;
        }
    }
}
