package com.bytedance.android.xr.ringtone.ui.viewmodel;

import X.AbstractC374660Efl;
import X.C533720Kpj;
import X.C533730Kpk;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.network.bean.AwemeSearchMusicList;
import com.ss.android.ugc.aweme.music.network.bean.SearchMusic;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class XrRingToneSearchPageViewModel extends AbstractC374660Efl {
    public static final /* synthetic */ int h = 0;
    public int c;
    public boolean d;
    public boolean e;
    public String f = "";
    public final MutableLiveData<List<SearchMusic>> g = new MutableLiveData<>();

    public final void loadMore() {
        if (!this.d) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().plus(new C533720Kpj(CoroutineExceptionHandler.Key, this, jCurrentTimeMillis)), null, new AnonymousClass2(jCurrentTimeMillis, null), 2, null);
    }

    public final void search(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.c = 0;
        this.d = false;
        this.e = false;
        this.f = keyword;
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().plus(new C533730Kpk(CoroutineExceptionHandler.Key, this, jCurrentTimeMillis)), null, new C2428222(jCurrentTimeMillis, keyword, null), 2, null);
    }

    @DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneSearchPageViewModel$loadMore$2", f = "XrRingToneSearchPageViewModel.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneSearchPageViewModel$loadMore$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $startTime;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$startTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XrRingToneSearchPageViewModel.this.new AnonymousClass2(this.$startTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ?? EmptyList;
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
                XrRingToneSearchPageViewModel$loadMore$2$response$1 xrRingToneSearchPageViewModel$loadMore$2$response$1 = new XrRingToneSearchPageViewModel$loadMore$2$response$1(XrRingToneSearchPageViewModel.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneSearchPageViewModel$loadMore$2$response$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AwemeSearchMusicList awemeSearchMusicList = (AwemeSearchMusicList) obj;
            XrRingToneSearchPageViewModel.this.e = true;
            List<SearchMusic> listLJJLIIIJLJLI = awemeSearchMusicList.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null) {
                EmptyList = new ArrayList();
                for (Object obj2 : listLJJLIIIJLJLI) {
                    if (((SearchMusic) obj2).getMusic() != null) {
                        EmptyList.add(obj2);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            XrRingToneSearchPageViewModel xrRingToneSearchPageViewModel = XrRingToneSearchPageViewModel.this;
            if (awemeSearchMusicList.getHasMore() <= 0) {
                z = false;
            }
            xrRingToneSearchPageViewModel.d = z;
            XrRingToneSearchPageViewModel.this.c = awemeSearchMusicList.getCursor();
            List<SearchMusic> value = XrRingToneSearchPageViewModel.this.g.getValue();
            if (value == null) {
                value = CollectionsKt__CollectionsKt.emptyList();
            }
            MutableLiveData<List<SearchMusic>> mutableLiveData = XrRingToneSearchPageViewModel.this.g;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(value);
            arrayList.addAll(EmptyList);
            mutableLiveData.setValue(arrayList);
            XrRingToneSearchPageViewModel xrRingToneSearchPageViewModel2 = XrRingToneSearchPageViewModel.this;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
            int size = EmptyList.size();
            xrRingToneSearchPageViewModel2.getClass();
            XrRingToneSearchPageViewModel.Yk1(size, jCurrentTimeMillis);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneSearchPageViewModel$search$2", f = "XrRingToneSearchPageViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneSearchPageViewModel$search$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2428222 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $keyword;
        public final /* synthetic */ long $startTime;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2428222(long j, String str, Continuation<? super C2428222> continuation) {
            super(2, continuation);
            this.$startTime = j;
            this.$keyword = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XrRingToneSearchPageViewModel.this.new C2428222(this.$startTime, this.$keyword, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.List] */
        /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ?? EmptyList;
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
                XrRingToneSearchPageViewModel$search$2$result$1 xrRingToneSearchPageViewModel$search$2$result$1 = new XrRingToneSearchPageViewModel$search$2$result$1(XrRingToneSearchPageViewModel.this, this.$keyword, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneSearchPageViewModel$search$2$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AwemeSearchMusicList awemeSearchMusicList = (AwemeSearchMusicList) obj;
            List<SearchMusic> listLJJLIIIJLJLI = awemeSearchMusicList.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI != null) {
                EmptyList = new ArrayList();
                for (Object obj2 : listLJJLIIIJLJLI) {
                    if (((SearchMusic) obj2).getMusic() != null) {
                        EmptyList.add(obj2);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            XrRingToneSearchPageViewModel xrRingToneSearchPageViewModel = XrRingToneSearchPageViewModel.this;
            if (awemeSearchMusicList.getHasMore() <= 0) {
                z = false;
            }
            xrRingToneSearchPageViewModel.d = z;
            XrRingToneSearchPageViewModel.this.c = awemeSearchMusicList.getCursor();
            XrRingToneSearchPageViewModel.this.g.setValue(EmptyList);
            XrRingToneSearchPageViewModel xrRingToneSearchPageViewModel2 = XrRingToneSearchPageViewModel.this;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
            int size = EmptyList.size();
            xrRingToneSearchPageViewModel2.getClass();
            XrRingToneSearchPageViewModel.Yk1(size, jCurrentTimeMillis);
            return Unit.INSTANCE;
        }
    }

    public static void Yk1(int i, long j) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "search");
        eventMapBuilderNewBuilder.appendParam("action", "fetch");
        eventMapBuilderNewBuilder.appendParam("cost_time", j);
        eventMapBuilderNewBuilder.appendParam("data_size", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("xr_ringtone_net_monitor_event", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneSearchPageViewModel", "com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneSearchPageViewModel", "logSearchEvent", "(JZI)V", "0");
    }
}
