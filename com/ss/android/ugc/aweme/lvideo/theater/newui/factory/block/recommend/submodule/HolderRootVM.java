package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule;

import X.C09FG;
import X.C1684710tpi;
import X.C1693090u3E;
import X.C1695730u7U;
import X.C2382409Fb;
import X.C2382509Fc;
import X.C2382809Ff;
import X.C2383509Fm;
import X.C2384109Fs;
import X.C2384309Fu;
import android.graphics.Bitmap;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.LVideoMetaAppointmentInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.model.TopicCardAppointStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.TheaterApiV3;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob.RecommendV2Mob;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.RecommendFeedAwemeModelKt;
import com.ss.ugc.aweme.PreviewConfig;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes45.dex */
public final class HolderRootVM extends QViewModel {
    public final MutableLiveData<C2383509Fm> a;
    public final MutableLiveData b;
    public final MutableLiveData<Boolean> c;
    public final MutableStateFlow<C2384309Fu> d;
    public final StateFlow<C2384309Fu> e;
    public final StateFlow<Boolean> f;
    public final MutableStateFlow<C2384109Fs> g;
    public final StateFlow<C2384109Fs> h;
    public final StateFlow<Boolean> i;
    public final MutableLiveData<Long> j;
    public final MutableLiveData<Boolean> k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f11152m;
    public final String n;
    public final String o;
    public final MutableLiveData<Long> p;
    public final MutableLiveData<Long> q;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<Pair<C1684710tpi, Bitmap>> s;

    /* renamed from: t, reason: collision with root package name */
    public final QLiveData<Boolean> f11153t;
    public final C2382409Fb u;
    public boolean v;
    public final C2382509Fc w;

    /* JADX WARN: Multi-variable type inference failed */
    public final long al1() {
        Aweme aweme;
        PreviewConfig previewConfigLIZIZ;
        C2383509Fm c2383509Fm = (C2383509Fm) this.b.getValue();
        if (c2383509Fm != null && (aweme = c2383509Fm.b) != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme)) != null) {
            return previewConfigLIZIZ.endTime;
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RecommendV2Mob.VideoPreviewStatus bl1() {
        Aweme aweme;
        long jLongValue;
        C2383509Fm c2383509Fm = (C2383509Fm) this.b.getValue();
        if (c2383509Fm != null) {
            aweme = c2383509Fm.b;
        } else {
            aweme = null;
        }
        if (C1695730u7U.LJJIJIIJI(aweme)) {
            long jAl1 = al1();
            Long value = this.j.getValue();
            if (value != null) {
                jLongValue = value.longValue();
            } else {
                jLongValue = 0;
            }
            if (jAl1 - jLongValue <= 0) {
                return RecommendV2Mob.VideoPreviewStatus.PREVIEW_COMPLETE;
            }
            return RecommendV2Mob.VideoPreviewStatus.PREVIEW_PLAYING;
        }
        return RecommendV2Mob.VideoPreviewStatus.NOT_PREVIEW;
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.09Fb] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.09Fc] */
    public HolderRootVM() {
        MutableLiveData<C2383509Fm> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        Boolean bool = Boolean.FALSE;
        this.c = new MutableLiveData<>(bool);
        MutableStateFlow<C2384309Fu> MutableStateFlow = StateFlowKt.MutableStateFlow(new C2384309Fu(0));
        this.d = MutableStateFlow;
        final StateFlow<C2384309Fu> stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.e = stateFlowAsStateFlow;
        Flow<Boolean> flow = new Flow<Boolean>() { // from class: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowAsStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$1$2", f = "HolderRootVM.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$1$2$1, reason: invalid class name */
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

                /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L3b
                        r4 = r7
                        com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L3b
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L41
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                        X.09Fu r6 = (X.C2384309Fu) r6
                        boolean r0 = r6.LIZ
                        java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L3b:
                        com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L41:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.f = FlowKt.stateIn(flow, viewModelScope, companion.getEagerly(), bool);
        MutableStateFlow<C2384109Fs> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new C2384109Fs(0));
        this.g = MutableStateFlow2;
        final StateFlow<C2384109Fs> stateFlowAsStateFlow2 = FlowKt.asStateFlow(MutableStateFlow2);
        this.h = stateFlowAsStateFlow2;
        this.i = FlowKt.stateIn(new Flow<Boolean>() { // from class: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$2
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = stateFlowAsStateFlow2.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$2$2", f = "HolderRootVM.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$2$2$1, reason: invalid class name */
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

                /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L3b
                        r4 = r7
                        com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$2$2$1 r4 = (com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L3b
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L41
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                        X.09Fs r6 = (X.C2384109Fs) r6
                        boolean r0 = r6.LIZ
                        java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L3b:
                        com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$2$2$1 r4 = new com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$2$2$1
                        r4.<init>(r7)
                        goto L12
                    L41:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, ViewModelKt.getViewModelScope(this), companion.getEagerly(), bool);
        this.j = new MutableLiveData<>(0L);
        this.k = new MutableLiveData<>(bool);
        this.l = new MutableLiveData<>(bool);
        this.f11152m = new MutableLiveData<>(bool);
        this.n = "theater_feed";
        this.o = "";
        this.p = new MutableLiveData<>(0L);
        this.q = new MutableLiveData<>(0L);
        this.r = new MutableLiveData<>(bool);
        this.s = new MutableLiveData<>(null);
        this.f11153t = new QLiveData<>();
        this.u = new C09FG<C2383509Fm, BaseResponse>() { // from class: X.09Fb
            public final TheaterApiV3.Api LIZIZ;

            {
                TheaterApiV3.Api api = TheaterApiV3.LIZ();
                Intrinsics.checkNotNullParameter(api, "api");
                this.LIZIZ = api;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static int LIZJ(C2383509Fm c2383509Fm) {
                boolean zLIZJ;
                int i = C2382309Fa.LIZ[c2383509Fm.a.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        zLIZJ = 0;
                    } else {
                        zLIZJ = RecommendFeedAwemeModelKt.LIZLLL(c2383509Fm);
                    }
                } else {
                    zLIZJ = RecommendFeedAwemeModelKt.LIZJ(c2383509Fm);
                }
                return !zLIZJ;
            }

            @Override // X.C09FG
            public final Object LIZ(C2383509Fm c2383509Fm, Continuation<? super BaseResponse> continuation) {
                String strLJIIZILJ;
                C2383509Fm c2383509Fm2 = c2383509Fm;
                int i = C2382309Fa.LIZ[c2383509Fm2.a.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        return this.LIZIZ.collectSeries(RecommendFeedAwemeModelKt.LIZ(c2383509Fm2), LIZJ(c2383509Fm2), continuation);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("un support type ");
                    sb.append(c2383509Fm2.a);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
                TheaterApiV3.Api api = this.LIZIZ;
                Lazy lazy = RecommendFeedAwemeModelKt.LIZ;
                Aweme aweme = c2383509Fm2.b;
                if (aweme != null) {
                    strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme);
                } else {
                    strLJIIZILJ = null;
                }
                return api.collectLVideo(strLJIIZILJ, LIZJ(c2383509Fm2), continuation);
            }
        };
        this.w = new C09FG<C2383509Fm, BaseResponse>() { // from class: X.09Fc
            public final TheaterApiV3.Api LIZIZ;

            {
                TheaterApiV3.Api api = TheaterApiV3.LIZ();
                Intrinsics.checkNotNullParameter(api, "api");
                this.LIZIZ = api;
            }

            @Override // X.C09FG
            public final Object LIZ(C2383509Fm c2383509Fm, Continuation<? super BaseResponse> continuation) {
                LVideoMetaAppointmentInfo appointmentInfo;
                boolean zBooleanValue;
                long jLongValue;
                C2383509Fm c2383509Fm2 = c2383509Fm;
                if (C2382609Fd.LIZ[c2383509Fm2.a.ordinal()] == 1) {
                    TopicCardAppointStruct topicCardAppointStruct = c2383509Fm2.c;
                    if (topicCardAppointStruct != null && (appointmentInfo = topicCardAppointStruct.getAppointmentInfo()) != null) {
                        Boolean boolLJFF = appointmentInfo.LJFF();
                        if (boolLJFF != null) {
                            zBooleanValue = boolLJFF.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        String strLIZJ = appointmentInfo.LIZJ();
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        Long lLIZLLL = appointmentInfo.LIZLLL();
                        if (lLIZLLL != null) {
                            jLongValue = lLIZLLL.longValue();
                        } else {
                            jLongValue = 1;
                        }
                        if (zBooleanValue) {
                            return this.LIZIZ.clearAppointment(strLIZJ, jLongValue, continuation);
                        }
                        return this.LIZIZ.addAppointment(strLIZJ, jLongValue, continuation);
                    }
                    throw new RuntimeException("appointmentInfo is null");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("un support type ");
                sb.append(c2383509Fm2.a);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        };
    }

    public final void Yk1(C2383509Fm c2383509Fm) {
        if (c2383509Fm == null || this.v) {
            return;
        }
        this.v = true;
        C2382809Ff.LIZ(ViewModelKt.getViewModelScope(this), new HolderRootVM$collect$1(this, c2383509Fm, null));
    }

    public final void cl1(C2383509Fm c2383509Fm) {
        if (c2383509Fm == null) {
            return;
        }
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.a.setValue(c2383509Fm);
        } else {
            this.a.postValue(c2383509Fm);
        }
    }

    public final void Zk1(C2383509Fm c2383509Fm, String str, String str2, Function0<Unit> afterAdd) {
        Intrinsics.checkNotNullParameter(afterAdd, "afterAdd");
        if (c2383509Fm == null) {
            return;
        }
        C2382809Ff.LIZ(ViewModelKt.getViewModelScope(this), new HolderRootVM$doAppointFake$1(c2383509Fm, str, str2, this, afterAdd, null));
    }
}
