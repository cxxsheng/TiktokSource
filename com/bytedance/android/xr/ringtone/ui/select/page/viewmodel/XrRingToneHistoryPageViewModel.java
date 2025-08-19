package com.bytedance.android.xr.ringtone.ui.select.page.viewmodel;

import X.C506180JmP;
import X.C533580KpV;
import X.C533590KpW;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.ringtone.XrRingToneManager;
import com.bytedance.android.xr.ringtone.net.data.response.XrRingToneHistoryResponse;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import com.ss.android.ugc.aweme.music.model.Music;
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
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class XrRingToneHistoryPageViewModel extends XrRingToneBasePageViewModel {
    public final String l = "history";

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final String getScene() {
        return this.l;
    }

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final void fetch() {
        super.fetch();
        this.d = false;
        this.e = 0;
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().plus(new C533590KpW(CoroutineExceptionHandler.Key, this)), null, new AnonymousClass2(null), 2, null);
    }

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final void loadMore() {
        if (!this.d) {
            return;
        }
        super.loadMore();
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().plus(new C533580KpV(CoroutineExceptionHandler.Key, this)), null, new C2428192(null), 2, null);
    }

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final void Yk1(XrRingToneMediatorViewModel mediratorViewModel) {
        Intrinsics.checkNotNullParameter(mediratorViewModel, "mediratorViewModel");
        super.Yk1(mediratorViewModel);
        MediatorLiveData<List<Music>> mediatorLiveData = this.g;
        XrRingToneManager.LIZ.getClass();
        mediatorLiveData.addSource(XrRingToneManager.LIZLLL, new C506180JmP(new ALambdaS896S0100000_12(this, 57)));
    }

    @DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHistoryPageViewModel$loadMore$2", f = "XrRingToneHistoryPageViewModel.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHistoryPageViewModel$loadMore$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2428192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2428192(Continuation<? super C2428192> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XrRingToneHistoryPageViewModel.this.new C2428192(continuation);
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
                XrRingToneHistoryPageViewModel$loadMore$2$response$1 xrRingToneHistoryPageViewModel$loadMore$2$response$1 = new XrRingToneHistoryPageViewModel$loadMore$2$response$1(XrRingToneHistoryPageViewModel.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneHistoryPageViewModel$loadMore$2$response$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            XrRingToneHistoryResponse xrRingToneHistoryResponse = (XrRingToneHistoryResponse) obj;
            XrRingToneHistoryPageViewModel xrRingToneHistoryPageViewModel = XrRingToneHistoryPageViewModel.this;
            xrRingToneHistoryPageViewModel.f = true;
            xrRingToneHistoryPageViewModel.d = xrRingToneHistoryResponse.getHasMore();
            List<Music> musicList = xrRingToneHistoryResponse.getMusicList();
            if (musicList == null) {
                musicList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (musicList.isEmpty()) {
                XrRingToneHistoryPageViewModel.this.d = false;
            }
            XrRingToneHistoryPageViewModel xrRingToneHistoryPageViewModel2 = XrRingToneHistoryPageViewModel.this;
            xrRingToneHistoryPageViewModel2.e += 50;
            List listEmptyList = (List) xrRingToneHistoryPageViewModel2.h.getValue();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            XrRingToneHistoryPageViewModel xrRingToneHistoryPageViewModel3 = XrRingToneHistoryPageViewModel.this;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listEmptyList);
            arrayList.addAll(musicList);
            xrRingToneHistoryPageViewModel3.Zk1(arrayList, false);
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHistoryPageViewModel$fetch$2", f = "XrRingToneHistoryPageViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneHistoryPageViewModel$fetch$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XrRingToneHistoryPageViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MediatorLiveData<Music> mediatorLiveData;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Music music = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                XrRingToneHistoryPageViewModel$fetch$2$response$1 xrRingToneHistoryPageViewModel$fetch$2$response$1 = new XrRingToneHistoryPageViewModel$fetch$2$response$1(XrRingToneHistoryPageViewModel.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneHistoryPageViewModel$fetch$2$response$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            XrRingToneHistoryResponse xrRingToneHistoryResponse = (XrRingToneHistoryResponse) obj;
            List<Music> musicList = xrRingToneHistoryResponse.getMusicList();
            if (musicList == null) {
                musicList = CollectionsKt__CollectionsKt.emptyList();
            }
            XrRingToneManager.LIZ.getClass();
            long jLIZIZ = XrRingToneManager.LIZIZ();
            if (jLIZIZ > 0) {
                Iterator<T> it = musicList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((Music) next).getId() == jLIZIZ) {
                        music = next;
                        break;
                    }
                }
                music = music;
            }
            XrRingToneHistoryPageViewModel.this.d = xrRingToneHistoryResponse.getHasMore();
            XrRingToneHistoryPageViewModel xrRingToneHistoryPageViewModel = XrRingToneHistoryPageViewModel.this;
            xrRingToneHistoryPageViewModel.e += 50;
            xrRingToneHistoryPageViewModel.f = false;
            xrRingToneHistoryPageViewModel.Zk1(musicList, true);
            if (music != null) {
                XrRingToneHistoryPageViewModel xrRingToneHistoryPageViewModel2 = XrRingToneHistoryPageViewModel.this;
                XrRingToneMediatorViewModel xrRingToneMediatorViewModel = xrRingToneHistoryPageViewModel2.b;
                if (xrRingToneMediatorViewModel != null) {
                    xrRingToneMediatorViewModel.cl1(music, true);
                }
                XrRingToneMediatorViewModel xrRingToneMediatorViewModel2 = xrRingToneHistoryPageViewModel2.b;
                if (xrRingToneMediatorViewModel2 != null && (mediatorLiveData = xrRingToneMediatorViewModel2.f) != null) {
                    mediatorLiveData.setValue(music);
                }
            }
            return Unit.INSTANCE;
        }
    }
}
