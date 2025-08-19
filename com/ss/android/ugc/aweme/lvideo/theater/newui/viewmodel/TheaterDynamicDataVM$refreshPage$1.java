package com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel;

import X.C09GC;
import X.C09HX;
import X.C09L5;
import X.C1G07;
import X.C2388209Hh;
import X.C939970aSW;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.LvTheaterSettingExp;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.CardType;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshPage$1", f = "TheaterDynamicDataVM.kt", i = {0, 0, 1, 1, 1, 2, 2}, l = {120, 142, 172, 194}, m = "invokeSuspend", n = {"recommendResp", "st", "recommendResp", "ret1", "st", "ret1", "st"}, s = {"L$0", "J$0", "L$0", "L$1", "J$0", "L$0", "J$0"})
/* loaded from: classes45.dex */
public final class TheaterDynamicDataVM$refreshPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $afterRefresh;
    public final /* synthetic */ Function0<Unit> $afterRequest;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ TheaterDynamicDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterDynamicDataVM$refreshPage$1(TheaterDynamicDataVM theaterDynamicDataVM, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super TheaterDynamicDataVM$refreshPage$1> continuation) {
        super(2, continuation);
        this.this$0 = theaterDynamicDataVM;
        this.$afterRefresh = function0;
        this.$afterRequest = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TheaterDynamicDataVM$refreshPage$1 theaterDynamicDataVM$refreshPage$1 = new TheaterDynamicDataVM$refreshPage$1(this.this$0, this.$afterRefresh, this.$afterRequest, continuation);
        theaterDynamicDataVM$refreshPage$1.L$0 = obj;
        return theaterDynamicDataVM$refreshPage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshPage$1$1", f = "TheaterDynamicDataVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshPage$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        public final /* synthetic */ Function0<Unit> $afterRefresh;
        public final /* synthetic */ Ref.ObjectRef<List<C09L5>> $blockList;
        public final /* synthetic */ Ref.ObjectRef<ArrayList<C09L5>> $cardDatas;
        public final /* synthetic */ Object $ret1;
        public int label;
        public final /* synthetic */ TheaterDynamicDataVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TheaterDynamicDataVM theaterDynamicDataVM, Ref.ObjectRef<ArrayList<C09L5>> objectRef, Ref.ObjectRef<List<C09L5>> objectRef2, Object obj, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = theaterDynamicDataVM;
            this.$cardDatas = objectRef;
            this.$blockList = objectRef2;
            this.$ret1 = obj;
            this.$afterRefresh = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$cardDatas, this.$blockList, this.$ret1, this.$afterRefresh, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.f11161m.clear();
                this.this$0.f11161m.addAll(this.$cardDatas.element);
                if (C09HX.LIZ(this.this$0.bl1())) {
                    ArrayList<C09L5> arrayList = this.this$0.f11161m;
                    C09L5 c09l5 = new C09L5();
                    CardType cardType = CardType.SPACE;
                    c09l5.LIZ = cardType.getVALUE();
                    c09l5.LIZIZ = cardType.getVALUE();
                    c09l5.LJIL = LvTheaterSettingExp.LIZJ();
                    arrayList.add(0, c09l5);
                }
                ArrayList<C09L5> arrayList2 = this.this$0.f11161m;
                List<C09L5> listEmptyList = this.$blockList.element;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList2.addAll(listEmptyList);
                if (Result.m1872isFailureimpl(this.$ret1)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("block api error: ");
                    sb.append(Result.m1869exceptionOrNullimpl(this.$ret1));
                    CrashlyticsWrapper.log(6, "BaseTheaterDataVM", StringBuilderCache.release(sb));
                } else if (!this.this$0.f11161m.isEmpty()) {
                    this.this$0.h.setValue(PageState.Success);
                    C939970aSW.LIZ(System.currentTimeMillis() - this.this$0.f, "refresh", CollectionsKt__CollectionsJVMKt.listOf("/aweme/v1/long/video/ent/theater"), new LinkedHashMap());
                    TheaterDynamicDataVM theaterDynamicDataVM = this.this$0;
                    theaterDynamicDataVM.e = 0L;
                    theaterDynamicDataVM.f = 0L;
                } else {
                    CrashlyticsWrapper.log(6, "BaseTheaterDataVM", "block api empty");
                }
                this.this$0.i.setValue(LoadState.Refreshing);
                this.$afterRefresh.invoke();
                EventBusWrapper.post(new C1G07("page_render_finish"));
                return Boxing.boxInt(0);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshPage$1$2", f = "TheaterDynamicDataVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshPage$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function0<Unit> $afterRequest;
        public final /* synthetic */ Ref.ObjectRef<List<C09L5>> $recommendItemList;
        public final /* synthetic */ Object $ret1;
        public final /* synthetic */ Object $ret2;
        public int label;
        public final /* synthetic */ TheaterDynamicDataVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TheaterDynamicDataVM theaterDynamicDataVM, Object obj, Ref.ObjectRef<List<C09L5>> objectRef, Object obj2, Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = theaterDynamicDataVM;
            this.$ret2 = obj;
            this.$recommendItemList = objectRef;
            this.$ret1 = obj2;
            this.$afterRequest = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$ret2, this.$recommendItemList, this.$ret1, this.$afterRequest, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            int i;
            Function0<Unit> function0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                TheaterDynamicDataVM theaterDynamicDataVM = this.this$0;
                Object obj2 = this.$ret2;
                C2388209Hh c2388209Hh = C2388209Hh.LIZ;
                JSONObject jSONObject = theaterDynamicDataVM.l;
                c2388209Hh.getClass();
                if (C2388209Hh.LIZJ(jSONObject)) {
                    z = true;
                } else {
                    z = false;
                }
                theaterDynamicDataVM.el1(true, obj2, z, null, this.$recommendItemList.element);
                if (Result.m1872isFailureimpl(this.$ret1) && Result.m1872isFailureimpl(this.$ret2)) {
                    this.this$0.h.setValue(PageState.Error);
                } else if (this.this$0.f11161m.isEmpty() && !C2388209Hh.LIZJ(this.this$0.l)) {
                    this.this$0.h.setValue(PageState.Empty);
                } else {
                    PageState value = this.this$0.h.getValue();
                    PageState pageState = PageState.Success;
                    if (value != pageState) {
                        this.this$0.h.setValue(pageState);
                    }
                }
                PageState value2 = this.this$0.h.getValue();
                if (value2 != null && (((i = C09GC.LIZ[value2.ordinal()]) == 1 || i == 2 || i == 3) && (function0 = this.$afterRequest) != null)) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:0|2|(1:(1:(1:(1:(3:8|9|10)(2:59|60))(9:47|48|(1:50)(1:58)|51|(1:53)(1:57)|54|(1:56)|9|10))(11:43|44|(1:46)|48|(0)(0)|51|(0)(0)|54|(0)|9|10))(1:14))(2:11|(1:13))|15|(1:17)(1:32)|18|(1:20)(1:31)|21|(1:23)|24|(1:26)|27|(1:29)|30|61|33|(1:35)(1:37)|36|40|(1:42)|44|(0)|48|(0)(0)|51|(0)(0)|54|(0)|9|10) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x018c, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x018d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, "c.s.a.u.aw.lv.th.mon25", "monitorEntV2DynamicApi", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r10));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0273 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0276  */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22, types: [T, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v8, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v14 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshPage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
