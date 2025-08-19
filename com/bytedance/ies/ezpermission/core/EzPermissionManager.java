package com.bytedance.ies.ezpermission.core;

import X.C1I24;
import X.C1I25;
import X.C1I26;
import X.C2380871I1y;
import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ezpermission.core.global.EzPermissionGlobalConfig;
import com.bytedance.ies.ezpermission.core.permissions.PermissionTransformer;
import com.bytedance.ies.ezpermission.core.result.ResultWrapper;
import com.bytedance.ies.ezpermission.core.task.CheckAuthCertTask;
import com.bytedance.ies.ezpermission.core.task.DealPermanentDeniedTask;
import com.bytedance.ies.ezpermission.core.task.ExplainReasonAfterTask;
import com.bytedance.ies.ezpermission.core.task.ExplainReasonBeforeTask;
import com.bytedance.ies.ezpermission.core.task.NormalPermissionRequestTask;
import com.bytedance.ies.ezpermission.core.task.SkipNormalPermissionTask;
import com.bytedance.ies.ezpermission.core.task.SpecialPermissionRequestTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes49.dex */
public final class EzPermissionManager implements CoroutineScope, C1I24 {
    public final CoroutineContext coroutineContext;
    public boolean isRetryFromExplainAfter;
    public C1I26 permissionState;
    public final C2380871I1y request;
    public final NormalPermissionRequestTask requestTask;
    public ResultWrapper resultWrapper;
    public boolean skip;
    public C1I25 task;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // X.C1I24
    public C2380871I1y getPermissionRequest() {
        return this.request;
    }

    @Override // X.C1I24
    public C1I26 getPermissionState() {
        return this.permissionState;
    }

    public final C2380871I1y getRequest() {
        return this.request;
    }

    @Override // X.C1I24
    public ResultWrapper getResultWrapper() {
        return this.resultWrapper;
    }

    @Override // X.C1I24
    public boolean getSkip() {
        return this.skip;
    }

    @Override // X.C1I24
    public boolean isRetryFromExplainAfter() {
        return this.isRetryFromExplainAfter;
    }

    public final void stop() {
        if (CoroutineScopeKt.isActive(this)) {
            CoroutineScopeKt.cancel$default(this, null, 1, null);
        }
    }

    @Override // X.C1I24
    public Activity getActivity() {
        Fragment fragment;
        C2380871I1y c2380871I1y = this.request;
        Activity activity = c2380871I1y.LIZ;
        if (activity != null || ((fragment = c2380871I1y.LIZIZ) != null && (activity = fragment.getActivity()) != null)) {
            return activity;
        }
        throw new RuntimeException("Can not find activity");
    }

    @Override // X.C1I24
    public Context getContext() {
        Fragment fragment;
        C2380871I1y c2380871I1y = this.request;
        Context context = c2380871I1y.LIZ;
        if (context != null || ((fragment = c2380871I1y.LIZIZ) != null && (context = fragment.getContext()) != null)) {
            return context;
        }
        throw new RuntimeException("Can not find context");
    }

    public final void startRequest() {
        addTasks();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null).invokeOnCompletion(new ALambdaS935S0100000_51(this, 135));
    }

    private final void addTasks() {
        C1I25 c1i25 = new C1I25(this) { // from class: X.1I23
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "permissionContext");
            }

            @Override // X.C1I25
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                List<List<String>> list = this.LIZ.getPermissionRequest().LIZLLL;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List list2 = (List) it.next();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(PermissionTransformer.LIZ((String) it2.next()));
                    }
                    arrayList.add(arrayList2);
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    List list3 = (List) it3.next();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj : list3) {
                        if (!(obj instanceof AbstractC19860612gT)) {
                            arrayList4.add(obj);
                        }
                    }
                    arrayList3.add(arrayList4);
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    Object next = it4.next();
                    if (!((List) next).isEmpty()) {
                        arrayList5.add(next);
                    }
                }
                List listAsMutableList = TypeIntrinsics.asMutableList(arrayList5);
                List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : listFlatten) {
                    if (obj2 instanceof AbstractC19860612gT) {
                        arrayList6.add(obj2);
                    }
                }
                List listAsMutableList2 = TypeIntrinsics.asMutableList(arrayList6);
                this.LIZ.setPermissionState(new C1I26(listAsMutableList, listAsMutableList2, 9));
                C443480HKl c443480HKl = C443480HKl.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Permission pre deal finish\n    normal:");
                sb.append(listAsMutableList);
                sb.append("\n     special:");
                sb.append(listAsMutableList2);
                String strRelease = StringBuilderCache.release(sb);
                c443480HKl.getClass();
                C443480HKl.LIZLLL(strRelease);
                Object objLIZ = LIZ(continuation);
                if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZ;
                }
                return Unit.INSTANCE;
            }
        };
        this.task = c1i25;
        Intrinsics.checkNotNull(c1i25);
        CheckAuthCertTask checkAuthCertTask = new CheckAuthCertTask(this);
        c1i25.LIZIZ = checkAuthCertTask;
        SkipNormalPermissionTask skipNormalPermissionTask = new SkipNormalPermissionTask(this);
        checkAuthCertTask.LIZIZ = skipNormalPermissionTask;
        ExplainReasonBeforeTask explainReasonBeforeTask = new ExplainReasonBeforeTask(this);
        skipNormalPermissionTask.LIZIZ = explainReasonBeforeTask;
        NormalPermissionRequestTask task = this.requestTask;
        Intrinsics.checkNotNullParameter(task, "task");
        explainReasonBeforeTask.LIZIZ = task;
        ExplainReasonAfterTask explainReasonAfterTask = new ExplainReasonAfterTask(this);
        task.getClass();
        task.LIZIZ = explainReasonAfterTask;
        DealPermanentDeniedTask dealPermanentDeniedTask = new DealPermanentDeniedTask(this);
        explainReasonAfterTask.LIZIZ = dealPermanentDeniedTask;
        SpecialPermissionRequestTask specialPermissionRequestTask = new SpecialPermissionRequestTask(this);
        dealPermanentDeniedTask.LIZIZ = specialPermissionRequestTask;
        specialPermissionRequestTask.LIZIZ = new C1I25(this) { // from class: X.1I22
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "permissionContext");
            }

            @Override // X.C1I25
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                PermissionResultListener permissionResultListenerLJI;
                boolean z;
                PermissionResultListener permissionResultListener = this.LIZ.getPermissionRequest().LJIIJJI;
                EzPermissionGlobalConfig globalConfig = EzPermission.INSTANCE.getGlobalConfig();
                if (globalConfig != null) {
                    permissionResultListenerLJI = globalConfig.LJI();
                } else {
                    permissionResultListenerLJI = null;
                }
                C1I26 permissionState = this.LIZ.getPermissionState();
                if (permissionState.LIZIZ.isEmpty() && permissionState.LIZJ.isEmpty() && permissionState.LIZLLL.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                ArrayList arrayList = new ArrayList();
                List listFlatten = CollectionsKt__IterablesKt.flatten(permissionState.LIZIZ);
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFlatten, 10));
                Iterator it = listFlatten.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C1I27) it.next()).LIZIZ());
                }
                arrayList.addAll(arrayList2);
                List<AbstractC19860612gT> list = permissionState.LIZJ;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C19860812gV) it2.next()).LIZ);
                }
                arrayList.addAll(arrayList3);
                List<C1I27> list2 = permissionState.LIZLLL;
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((C1I27) it3.next()).LIZIZ());
                }
                arrayList.addAll(arrayList4);
                if (permissionResultListener != null) {
                    List<C1I27> list3 = permissionState.LIZ;
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    Iterator<T> it4 = list3.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(((C1I27) it4.next()).LIZIZ());
                    }
                    permissionResultListener.onResult(z, arrayList5, arrayList);
                }
                if (permissionResultListenerLJI != null) {
                    List<C1I27> list4 = permissionState.LIZ;
                    ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                    Iterator<T> it5 = list4.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(((C1I27) it5.next()).LIZIZ());
                    }
                    permissionResultListenerLJI.onResult(z, arrayList6, arrayList);
                }
                Object objLIZ = LIZ(continuation);
                if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZ;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @Override // X.C1I24
    public void setResultWrapper(ResultWrapper resultWrapper) {
        this.resultWrapper = resultWrapper;
    }

    public void setRetryFromExplainAfter(boolean z) {
        this.isRetryFromExplainAfter = z;
    }

    @Override // X.C1I24
    public void setSkip(boolean z) {
        this.skip = z;
    }

    @Override // X.C1I24
    public void setPermissionState(C1I26 c1i26) {
        Intrinsics.checkNotNullParameter(c1i26, "<set-?>");
        this.permissionState = c1i26;
    }

    @Override // X.C1I24
    public Object retryFromExplainAfter(Continuation<? super Unit> continuation) {
        setRetryFromExplainAfter(true);
        Object objLIZIZ = this.requestTask.LIZIZ(continuation);
        if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZIZ;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.bytedance.ies.ezpermission.core.EzPermissionManager$startRequest$1", f = "EzPermissionManager.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ezpermission.core.EzPermissionManager$startRequest$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EzPermissionManager.this.new AnonymousClass1(continuation);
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
                C1I25 c1i25 = EzPermissionManager.this.task;
                Intrinsics.checkNotNull(c1i25);
                this.label = 1;
                if (c1i25.LIZIZ(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public EzPermissionManager(C2380871I1y request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
        this.coroutineContext = Dispatchers.getMain().getImmediate().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null)).plus(new CoroutineExceptionHandler() { // from class: X.0XH6
            public final CoroutineExceptionHandler.Key a = CoroutineExceptionHandler.Key;

            @Override // kotlin.coroutines.CoroutineContext.Element
            public final CoroutineContext.Key getKey() {
                return this.a;
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
                return (E) CoroutineExceptionHandler.DefaultImpls.get(this, key);
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
                return CoroutineExceptionHandler.DefaultImpls.minusKey(this, key);
            }

            @Override // kotlin.coroutines.CoroutineContext
            public final CoroutineContext plus(CoroutineContext coroutineContext) {
                return CoroutineExceptionHandler.DefaultImpls.plus(this, coroutineContext);
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
                return (R) CoroutineExceptionHandler.DefaultImpls.fold(this, r, function2);
            }

            @Override // kotlinx.coroutines.CoroutineExceptionHandler
            public final void handleException(CoroutineContext context, Throwable exception) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(exception, "exception");
                C443480HKl c443480HKl = C443480HKl.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('$');
                sb.append(Log.getStackTraceString(exception));
                String strRelease = StringBuilderCache.release(sb);
                c443480HKl.getClass();
                C443480HKl.LIZLLL(strRelease);
                this.b.getRequest().getClass();
            }
        });
        this.permissionState = new C1I26(null, null, 15);
        this.requestTask = new NormalPermissionRequestTask(this);
    }
}
