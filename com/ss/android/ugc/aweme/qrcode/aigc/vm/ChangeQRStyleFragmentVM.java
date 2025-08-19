package com.ss.android.ugc.aweme.qrcode.aigc.vm;

import X.C0LXM;
import X.C0LXN;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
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
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes6.dex */
public final class ChangeQRStyleFragmentVM extends ViewModel implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int j = 0;
    public QRStyleModel d;
    public LifecycleOwner h;
    public boolean i;
    public final MutableLiveData<C0LXN> a = new MutableLiveData<>();
    public final MutableLiveData<Pair<String, String>> b = new MutableLiveData<>();
    public final MutableLiveData<Integer> c = new MutableLiveData<>();
    public final MutableLiveData<ManageBtnState> e = new MutableLiveData<>();
    public final CoroutineScope f = CoroutineScopeKt.MainScope();
    public final CompositeDisposable g = new CompositeDisposable();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final boolean Zk1() {
        if (this.e.getValue() == ManageBtnState.MANAGE) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        CoroutineScopeKt.cancel$default(this.f, null, 1, null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.h;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        if (this.i && !Zk1()) {
            BuildersKt__Builders_commonKt.launch$default(this.f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ChangeQRStyleFragmentVM$refreshWhenBack$1(this, null), 2, null);
        }
        this.i = false;
    }

    public final void load() {
        this.c.setValue(1);
        this.e.setValue(ManageBtnState.HIDE);
        BuildersKt__Builders_commonKt.launch$default(this.f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final void el1() {
        ManageBtnState manageBtnState;
        if (Zk1()) {
            C0LXN value = this.a.getValue();
            if (value != null && al1(value)) {
                manageBtnState = ManageBtnState.NORMAL;
            } else {
                manageBtnState = ManageBtnState.HIDE;
            }
        } else {
            manageBtnState = ManageBtnState.MANAGE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toggleManageMode ");
        sb.append(this.e.getValue());
        sb.append(" -> ");
        sb.append(manageBtnState);
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
        this.e.setValue(manageBtnState);
    }

    public final void dl1(C0LXN c0lxn) {
        ManageBtnState manageBtnState;
        this.a.setValue(c0lxn);
        if (!Zk1()) {
            MutableLiveData<ManageBtnState> mutableLiveData = this.e;
            if (al1(c0lxn)) {
                manageBtnState = ManageBtnState.NORMAL;
            } else {
                manageBtnState = ManageBtnState.HIDE;
            }
            mutableLiveData.setValue(manageBtnState);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$load$1", f = "ChangeQRStyleFragmentVM.kt", i = {}, l = {115, 116}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$load$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChangeQRStyleFragmentVM.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$load$1$1", f = "ChangeQRStyleFragmentVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$load$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Object $resp;
            public int label;
            public final /* synthetic */ ChangeQRStyleFragmentVM this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03471(Object obj, ChangeQRStyleFragmentVM changeQRStyleFragmentVM, Continuation<? super C03471> continuation) {
                super(2, continuation);
                this.$resp = obj;
                this.this$0 = changeQRStyleFragmentVM;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03471(this.$resp, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object obj2 = this.$resp;
                    if (Result.m1872isFailureimpl(obj2)) {
                        obj2 = null;
                    }
                    C0LXM c0lxm = (C0LXM) obj2;
                    if (Result.m1873isSuccessimpl(this.$resp) && c0lxm != null) {
                        this.this$0.d = c0lxm.LIZ();
                        this.this$0.dl1(new C0LXN(c0lxm.LIZ));
                    }
                    MutableLiveData<Integer> mutableLiveData = this.this$0.c;
                    if (Result.m1873isSuccessimpl(this.$resp)) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                    mutableLiveData.setValue(Boxing.boxInt(i));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objBl1;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objBl1 = ((Result) obj).m1875unboximpl();
            } else {
                ResultKt.throwOnFailure(obj);
                ChangeQRStyleFragmentVM changeQRStyleFragmentVM = ChangeQRStyleFragmentVM.this;
                this.label = 1;
                objBl1 = changeQRStyleFragmentVM.bl1("enter", this);
                if (objBl1 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C03471 c03471 = new C03471(objBl1, ChangeQRStyleFragmentVM.this, null);
            this.label = 2;
            if (BuildersKt.withContext(main, c03471, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public static boolean al1(C0LXN c0lxn) {
        String id;
        Object next;
        QRStyleModel styleModel;
        QRStyleModel styleModel2;
        Intrinsics.checkNotNullParameter(c0lxn, "<this>");
        List<QRStyleItemBean> list = c0lxn.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((QRStyleItemBean) obj).isSupportDelete()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() <= 1) {
            if (arrayList.size() == 1) {
                QRStyleItemBean qRStyleItemBean = (QRStyleItemBean) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                String id2 = null;
                if (qRStyleItemBean != null && (styleModel2 = qRStyleItemBean.getStyleModel()) != null) {
                    id = styleModel2.getId();
                } else {
                    id = null;
                }
                Iterator<T> it = c0lxn.LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (!((QRStyleItemBean) next).isCreateCell()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                QRStyleItemBean qRStyleItemBean2 = (QRStyleItemBean) next;
                if (qRStyleItemBean2 != null && (styleModel = qRStyleItemBean2.getStyleModel()) != null) {
                    id2 = styleModel.getId();
                }
                if (Intrinsics.areEqual(id, id2)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean> cl1(com.ss.android.ugc.aweme.qrcode.data.GetQRStyleListResponse r14) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM.cl1(com.ss.android.ugc.aweme.qrcode.data.GetQRStyleListResponse):java.util.List");
    }

    public final void Yk1(QRStyleItemBean qRStyleItemBean, Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (qRStyleItemBean.isSupportDelete() && (context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            DuxActionSheet.Companion companion = DuxActionSheet.Companion;
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            String string = appContextManager.getApplicationContext().getString(R.string.__res_0x7f1172c9);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f1172c6);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            duxActionSheetBuilder.LIZ = null;
            duxActionSheetBuilder.LIZIZ = string;
            duxActionSheetBuilder.addHighlightAction(string2, new ALambdaS589S0200000_13(this, qRStyleItemBean, 14));
            duxActionSheetBuilder.build().show(fragmentActivity.getSupportFragmentManager(), (String) null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object bl1(java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Result<X.C0LXM>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$loadData$1
            if (r0 == 0) goto L3f
            r5 = r8
            com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$loadData$1 r5 = (com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$loadData$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3f
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 != r3) goto L45
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            kotlin.Result r1 = (kotlin.Result) r1
            java.lang.Object r0 = r1.m1875unboximpl()
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$loadData$2 r1 = new com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$loadData$2
            r0 = 0
            r1.<init>(r7, r6, r0)
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L22
            return r4
        L3f:
            com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$loadData$1 r5 = new com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$loadData$1
            r5.<init>(r6, r8)
            goto L12
        L45:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM.bl1(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
