package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import X.C09GZ;
import X.C2388309Hi;
import X.C2388409Hj;
import X.C2397409Kv;
import X.InterfaceC2383809Fp;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.lvideo.EntEntityBlockType;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class TheaterPageListLoadPresenter extends QFragmentPresenter implements C09GZ, ByteXGenericLifecycleObserver {
    public boolean a;
    public Observer<BreakPointUpdate> b;
    public int c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final TransmitHandler h;
    public NestedScrollingRecyclerView i;
    public final Lazy j;

    @Override // X.C09GZ
    public final void Yq(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final TheaterDataVM LLJJL() {
        return (TheaterDataVM) this.f.getValue();
    }

    public final C2397409Kv LLJL() {
        return (C2397409Kv) this.j.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        NestedScrollingRecyclerView nestedScrollingRecyclerView = this.i;
        if (nestedScrollingRecyclerView != null) {
            TimonTransmit.android_view_View_post(nestedScrollingRecyclerView, new Runnable() { // from class: com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageListLoadPresenter.onResume.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TheaterPageListLoadPresenter theaterPageListLoadPresenter = TheaterPageListLoadPresenter.this;
                    if (!theaterPageListLoadPresenter.a) {
                        LifecycleOwnerKt.getLifecycleScope(theaterPageListLoadPresenter.getFragment()).launchWhenResumed(new C03011(TheaterPageListLoadPresenter.this, null));
                    }
                    TheaterPageListLoadPresenter.this.a = false;
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageListLoadPresenter$onResume$1$1", f = "TheaterPageListLoadPresenter.kt", i = {}, l = {ReportExperiment.MASK_REPORT}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageListLoadPresenter$onResume$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C03011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int label;
                    public final /* synthetic */ TheaterPageListLoadPresenter this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03011(TheaterPageListLoadPresenter theaterPageListLoadPresenter, Continuation<? super C03011> continuation) {
                        super(2, continuation);
                        this.this$0 = theaterPageListLoadPresenter;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C03011(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objHl1;
                        Object obj2;
                        List<T> list;
                        List<T> list2;
                        List<EntTheaterBlockStruct> blockList;
                        List<EntTheaterBlockStruct> blockList2;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                                objHl1 = ((Result) obj).m1875unboximpl();
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            TheaterDataVM theaterDataVMLLJJL = this.this$0.LLJJL();
                            this.label = 1;
                            objHl1 = theaterDataVMLLJJL.hl1(this);
                            if (objHl1 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (Result.m1873isSuccessimpl(objHl1)) {
                            InterfaceC2383809Fp interfaceC2383809Fp = null;
                            if (Result.m1872isFailureimpl(objHl1)) {
                                obj2 = null;
                            } else {
                                obj2 = objHl1;
                            }
                            EntTheaterResp entTheaterResp = (EntTheaterResp) obj2;
                            int i2 = -1;
                            if (entTheaterResp != null && (blockList2 = entTheaterResp.getBlockList()) != null) {
                                Iterator<T> it = blockList2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    EntTheaterBlockStruct entTheaterBlockStruct = (EntTheaterBlockStruct) next;
                                    Intrinsics.checkNotNullParameter(entTheaterBlockStruct, "<this>");
                                    if ((entTheaterBlockStruct instanceof EntTheaterBlockStruct) && C2388409Hj.LIZ(entTheaterBlockStruct) == EntEntityBlockType.GUIDE) {
                                        if (next != null) {
                                            TheaterPageListLoadPresenter theaterPageListLoadPresenter = this.this$0;
                                            Iterator<InterfaceC2383809Fp> it2 = theaterPageListLoadPresenter.LLJJL().f11160m.iterator();
                                            int i3 = 0;
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    break;
                                                }
                                                InterfaceC2383809Fp next2 = it2.next();
                                                Intrinsics.checkNotNullParameter(next2, "<this>");
                                                if ((next2 instanceof EntTheaterBlockStruct) && C2388409Hj.LIZ((EntTheaterBlockStruct) next2) == EntEntityBlockType.GUIDE) {
                                                    if (i3 > 0 && theaterPageListLoadPresenter.LLJL().mItems.size() > i3) {
                                                        theaterPageListLoadPresenter.LLJJL().f11160m.remove(i3);
                                                        theaterPageListLoadPresenter.LLJJL().f11160m.add(i3, next);
                                                        theaterPageListLoadPresenter.LLJL().notifyItemChanged(i3);
                                                    }
                                                } else {
                                                    i3++;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (Result.m1872isFailureimpl(objHl1)) {
                                objHl1 = null;
                            }
                            EntTheaterResp entTheaterResp2 = (EntTheaterResp) objHl1;
                            if (entTheaterResp2 != null && (blockList = entTheaterResp2.getBlockList()) != null) {
                                Iterator<T> it3 = blockList.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    if (C2388309Hi.LIZIZ((EntTheaterBlockStruct) next3)) {
                                        interfaceC2383809Fp = next3;
                                        break;
                                    }
                                }
                            }
                            Iterator<InterfaceC2383809Fp> it4 = this.this$0.LLJJL().f11160m.iterator();
                            int i4 = 0;
                            while (true) {
                                if (it4.hasNext()) {
                                    if (C2388309Hi.LIZIZ(it4.next())) {
                                        break;
                                    }
                                    i4++;
                                } else {
                                    i4 = -1;
                                    break;
                                }
                            }
                            if (interfaceC2383809Fp == null) {
                                if (i4 >= 0 && (list2 = this.this$0.LLJL().mItems) != 0 && list2.size() > i4) {
                                    this.this$0.LLJJL().f11160m.remove(i4);
                                    this.this$0.LLJL().notifyItemRemoved(i4);
                                }
                            } else if (i4 >= 0 && (list = this.this$0.LLJL().mItems) != 0 && list.size() > i4) {
                                this.this$0.LLJJL().f11160m.remove(i4);
                                this.this$0.LLJJL().f11160m.add(i4, interfaceC2383809Fp);
                                this.this$0.LLJL().notifyItemChanged(i4);
                            } else {
                                Iterator<InterfaceC2383809Fp> it5 = this.this$0.LLJJL().f11160m.iterator();
                                int i5 = 0;
                                while (true) {
                                    if (!it5.hasNext()) {
                                        break;
                                    }
                                    InterfaceC2383809Fp next4 = it5.next();
                                    if (next4 != null && C2388309Hi.LIZJ(next4)) {
                                        i2 = i5;
                                        break;
                                    }
                                    i5++;
                                }
                                int i6 = i2 + 1;
                                this.this$0.LLJJL().f11160m.add(i6, interfaceC2383809Fp);
                                this.this$0.LLJL().notifyItemInserted(i6);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        QmiHandler.removeCallbacksAndMessages2(this.h, null);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.b;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        getFragment().getLifecycle().removeObserver(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterPageListLoadPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = true;
        DuxWindowAdaptManager.INSTANCE.getClass();
        this.c = DuxWindowAdaptManager.LJI(null).LIZJ;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 559));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 558));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 552));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 551));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TheaterPageListLoadPresenter_<init>_uiHandler");
        this.h = transmitHandler;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS529S0200000_4(fragment, this, 83));
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x021e A[PHI: r6 r7
      0x021e: PHI (r6v1 int) = (r6v8 int), (r6v9 int) binds: [B:30:0x00bf, B:28:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x021e: PHI (r7v0 java.lang.String) = (r7v2 java.lang.String), (r7v3 java.lang.String) binds: [B:30:0x00bf, B:28:0x00bb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r12) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageListLoadPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
