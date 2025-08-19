package com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel;

import X.C09I5;
import X.C09JC;
import X.C09JE;
import X.C09JF;
import X.C23548094l;
import X.InterfaceC2383809Fp;
import android.app.Application;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.api.PadCinemaHistoryApi;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.bean.card.DataTypeMapToCardData;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes45.dex */
public final class CinemaMainDataViewModel extends ChannelDataViewModel {
    public static final /* synthetic */ int y = 0;
    public final PadCinemaHistoryApi s;

    /* renamed from: t, reason: collision with root package name */
    public C09JE f11493t;
    public final MutableStateFlow<C09JC> u;
    public final MutableLiveData<C09JF> v;
    public final StateFlow<List<InterfaceC2383809Fp>> w;
    public volatile long x;

    public final void gl1() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new CinemaMainDataViewModel$loadHighLightData$1(this, null), 2, null);
    }

    public static void hl1(CinemaMainDataViewModel cinemaMainDataViewModel) {
        cinemaMainDataViewModel.getClass();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(cinemaMainDataViewModel), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new CinemaMainDataViewModel$loadHistoryData$1(true, cinemaMainDataViewModel, SystemClock.elapsedRealtime(), null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel
    public final void bl1(String str, Function2<? super Boolean, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new CinemaMainDataViewModel$loadMore$1(this, callback, null), 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaMainDataViewModel(Application application, String pageKey, boolean z) {
        StateFlow<C09I5<List<InterfaceC2383809Fp>>> stateFlowLi;
        Flow flowLJI;
        Flow flowLJFF;
        Flow flowFlowOn;
        super(pageKey, null, application, z);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        C09JE c09jeLJIL = LVTServiceImpl.LJJI().LJIL();
        this.f11493t = c09jeLJIL;
        if (c09jeLJIL != null && (stateFlowLi = c09jeLJIL.Li()) != null && (flowLJI = ResultKt.LJI(stateFlowLi, new ALambdaS888S0100000_4(this, 618))) != null && (flowLJFF = ResultKt.LJFF(flowLJI, new ALambdaS888S0100000_4(this, 619))) != null && (flowFlowOn = FlowKt.flowOn(flowLJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault())) != null) {
            FlowKt.launchIn(flowFlowOn, ViewModelKt.getViewModelScope(this));
        }
        gl1();
        Lazy lazy = DataTypeMapToCardData.LIZ;
        this.s = (PadCinemaHistoryApi) DataTypeMapToCardData.LIZ(PadCinemaHistoryApi.class);
        final MutableStateFlow<C09JC> MutableStateFlow = StateFlowKt.MutableStateFlow(C09JC.LIZLLL);
        this.u = MutableStateFlow;
        this.v = new MutableLiveData<>();
        this.w = FlowKt.stateIn(new Flow<List<? extends InterfaceC2383809Fp>>() { // from class: com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$special$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super List<? extends InterfaceC2383809Fp>> flowCollector, Continuation continuation) {
                Object objCollect = MutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$special$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$special$$inlined$map$1$2", f = "CinemaMainDataViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L37
                        r4 = r7
                        com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$special$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L37
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L3d
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                        X.09JC r6 = (X.C09JC) r6
                        java.util.List<X.09Fp> r0 = r6.LIZJ
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L37:
                        com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$special$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$special$$inlined$map$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L3d:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, ViewModelKt.getViewModelScope(this), SharingStarted.Companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList());
    }

    public final void il1(int i, String str, String str2, String str3) {
        long j = this.x;
        C23548094l.LIZ(SystemClock.elapsedRealtime() - j, null, i, str, this.a, str2, str3);
    }
}
