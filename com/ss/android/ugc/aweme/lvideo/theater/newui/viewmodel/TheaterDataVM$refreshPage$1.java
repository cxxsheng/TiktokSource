package com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel;

import X.C09GB;
import X.C09HX;
import X.C1G07;
import X.C939970aSW;
import X.InterfaceC2383809Fp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterRecommendLayoutStyleExperiment;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntRecommendFeedResp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.utils.TheaterRecommendFilterUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshPage$1", f = "TheaterDataVM.kt", i = {0, 0, 1, 1, 1, 2, 2}, l = {126, 148, 177, 218}, m = "invokeSuspend", n = {"recommendResp", "st", "recommendResp", "ret1", "st", "ret1", "st"}, s = {"L$0", "J$0", "L$0", "L$1", "J$0", "L$0", "J$0"})
/* loaded from: classes45.dex */
public final class TheaterDataVM$refreshPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $afterRefresh;
    public final /* synthetic */ Function0<Unit> $afterRequest;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ TheaterDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterDataVM$refreshPage$1(TheaterDataVM theaterDataVM, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super TheaterDataVM$refreshPage$1> continuation) {
        super(2, continuation);
        this.this$0 = theaterDataVM;
        this.$afterRefresh = function0;
        this.$afterRequest = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterDataVM$refreshPage$1 theaterDataVM$refreshPage$1 = new TheaterDataVM$refreshPage$1(this.this$0, this.$afterRefresh, this.$afterRequest, continuation);
        theaterDataVM$refreshPage$1.L$0 = obj;
        return theaterDataVM$refreshPage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshPage$1$1", f = "TheaterDataVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshPage$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        public final /* synthetic */ Function0<Unit> $afterRefresh;
        public final /* synthetic */ Object $ret1;
        public int label;
        public final /* synthetic */ TheaterDataVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TheaterDataVM theaterDataVM, Object obj, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = theaterDataVM;
            this.$ret1 = obj;
            this.$afterRefresh = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$ret1, this.$afterRefresh, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<EntTheaterBlockStruct> listEmptyList;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.f11160m.clear();
                TheaterRecommendLayoutStyleExperiment.LIZ.getClass();
                if (TheaterRecommendLayoutStyleExperiment.LIZ().LIZJ()) {
                    TheaterRecommendFilterUtil theaterRecommendFilterUtil = (TheaterRecommendFilterUtil) this.this$0.n.getValue();
                    ((List) theaterRecommendFilterUtil.LIZIZ.getValue()).clear();
                    ((List) theaterRecommendFilterUtil.LIZJ.getValue()).clear();
                }
                if (C09HX.LIZ(this.this$0.bl1())) {
                    this.this$0.f11160m.add(new InterfaceC2383809Fp() { // from class: X.09HR
                    });
                }
                TheaterDataVM theaterDataVM = this.this$0;
                ArrayList<InterfaceC2383809Fp> arrayList = theaterDataVM.f11160m;
                EntTheaterResp entTheaterResp = theaterDataVM.k;
                if (entTheaterResp == null || (listEmptyList = entTheaterResp.getBlockList()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(listEmptyList);
                if (Result.m1872isFailureimpl(this.$ret1)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("block api error: ");
                    sb.append(Result.m1869exceptionOrNullimpl(this.$ret1));
                    CrashlyticsWrapper.log(6, "TheaterV3DataVM", StringBuilderCache.release(sb));
                } else if (!this.this$0.f11160m.isEmpty()) {
                    this.this$0.h.setValue(PageState.Success);
                    C939970aSW.LIZ(System.currentTimeMillis() - this.this$0.f, "refresh", CollectionsKt__CollectionsJVMKt.listOf("/aweme/v1/long/video/ent/theater"), new LinkedHashMap());
                    TheaterDataVM theaterDataVM2 = this.this$0;
                    theaterDataVM2.e = 0L;
                    theaterDataVM2.f = 0L;
                } else {
                    CrashlyticsWrapper.log(6, "TheaterV3DataVM", "block api empty");
                }
                this.this$0.i.setValue(LoadState.Refreshing);
                this.$afterRefresh.invoke();
                EventBusWrapper.post(new C1G07("page_render_finish"));
                return Boxing.boxInt(0);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshPage$1$3", f = "TheaterDataVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshPage$1$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $afterRequest;
        public final /* synthetic */ Object $ret1;
        public final /* synthetic */ Object $ret2;
        public int label;
        public final /* synthetic */ TheaterDataVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(TheaterDataVM theaterDataVM, Object obj, Object obj2, Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = theaterDataVM;
            this.$ret2 = obj;
            this.$ret1 = obj2;
            this.$afterRequest = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$ret2, this.$ret1, this.$afterRequest, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean zAreEqual;
            EntRecommendFeedResp entRecommendFeedResp;
            int i;
            Function0<Unit> function0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                TheaterDataVM theaterDataVM = this.this$0;
                Object obj2 = this.$ret2;
                EntRecommendFeedResp entRecommendFeedResp2 = theaterDataVM.l;
                if (entRecommendFeedResp2 != null) {
                    zAreEqual = Intrinsics.areEqual(entRecommendFeedResp2.getHasMore(), Boxing.boxBoolean(true));
                } else {
                    zAreEqual = false;
                }
                theaterDataVM.el1(true, obj2, zAreEqual, null);
                if (Result.m1872isFailureimpl(this.$ret1) && Result.m1872isFailureimpl(this.$ret2)) {
                    this.this$0.h.setValue(PageState.Error);
                } else if (this.this$0.f11160m.isEmpty() && ((entRecommendFeedResp = this.this$0.l) == null || !Intrinsics.areEqual(entRecommendFeedResp.getHasMore(), Boxing.boxBoolean(true)))) {
                    this.this$0.h.setValue(PageState.Empty);
                } else {
                    PageState value = this.this$0.h.getValue();
                    PageState pageState = PageState.Success;
                    if (value != pageState) {
                        this.this$0.h.setValue(pageState);
                    }
                }
                PageState value2 = this.this$0.h.getValue();
                if (value2 != null && (((i = C09GB.LIZ[value2.ordinal()]) == 1 || i == 2 || i == 3) && (function0 = this.$afterRequest) != null)) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:0|2|(1:(1:(1:(1:(3:8|9|10)(2:67|68))(9:56|57|(1:59)(1:66)|60|(1:62)|63|(1:65)|9|10))(11:52|53|(1:55)|57|(0)(0)|60|(0)|63|(0)|9|10))(1:14))(2:11|(1:13))|15|(1:17)|18|(1:20)|21|(1:23)|24|(1:30)|31|(1:33)|34|69|35|(1:37)(1:39)|38|(1:45)|46|49|(1:51)|53|(0)|57|(0)(0)|60|(0)|63|(0)|9|10) */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x019b, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x019c, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, "c.s.a.u.aw.lv.th.mon25", "monitorEntV2Api", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r8));
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0280 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0281  */
    /* JADX WARN: Type inference failed for: r4v17, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM$refreshPage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
