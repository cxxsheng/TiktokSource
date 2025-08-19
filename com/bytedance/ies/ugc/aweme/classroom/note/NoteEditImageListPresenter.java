package com.bytedance.ies.ugc.aweme.classroom.note;

import X.AbstractC374180Eez;
import X.C0M03;
import X.C373420Edl;
import X.C847700X7d;
import X.InterfaceC844030Wx4;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditOperationState;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NoteEditOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note.NoteImageViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note.NoteImageViewItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class NoteEditImageListPresenter extends NoteEditBasePresenter {
    public RecyclerView r;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 173));

    /* renamed from: t, reason: collision with root package name */
    public final ViewModelLazy f7635t = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C0M03.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), 0);
    public View u;

    public final C0M03 y0() {
        return (C0M03) this.f7635t.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C373420Edl.LIZ--;
        LifecycleOwnerKt.getLifecycleScope(QPresenterKt.getActivity(this)).launchWhenCreated(new AnonymousClass1(null));
        super.onUnBind();
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter$onUnBind$1", f = "NoteEditImageListPresenter.kt", i = {}, l = {125, 126}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter$onUnBind$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NoteEditImageListPresenter.this.new AnonymousClass1(continuation);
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
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                List<NoteImageViewItem> data = NoteEditImageListPresenter.this.y0().getData().getData();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
                Iterator<T> it = data.iterator();
                while (it.hasNext()) {
                    arrayList.add(((NoteImageViewItem) it.next()).LIZ);
                }
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new NoteImageSaveHelper$clearTempFiles$2(arrayList, null), this);
                if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objWithContext = Unit.INSTANCE;
                }
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.label = 2;
            Object objWithContext2 = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new NoteImageSaveHelper$clearNoteTempDir$2(null), this);
            if (objWithContext2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext2 = Unit.INSTANCE;
            }
            if (objWithContext2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.note.NoteEditBasePresenter, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        super.s0(qModel);
        C373420Edl.LIZ++;
        this.r = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.jn__res_0x7f0a420a);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.sa__res_0x7f0a7922);
        RecyclerView recyclerView = this.r;
        if (recyclerView != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) this.s.getValue());
        }
        RecyclerView recyclerView2 = this.r;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rf
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    if (parent.getChildAdapterPosition(view) == 0) {
                        float f = 0;
                        outRect.set(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        float f2 = 2;
                        float f3 = 0;
                        outRect.set(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
            });
        }
        ((EzListAdapter) this.s.getValue()).observeViewModel(y0());
        ((EzMultiTypeAdapter) this.s.getValue()).getTypePool().getRealPool().register(NoteImageViewItem.class, NoteImageViewHolder.class, null);
        Object value = this.p.getValue();
        if (value != null) {
            ((C847700X7d) this.s.getValue()).LLLLLLLLL(InterfaceC844030Wx4.class, value);
        }
        NoteEditOperationViewModel noteEditOperationViewModelW0 = w0();
        AbstractC374180Eez.dl1(noteEditOperationViewModelW0, c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter$initComponent$3$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((NoteEditOperationState) obj).getCaptureVideoShot();
            }
        }, false, false, null, new NoteEditImageListPresenter$initComponent$3$2(this, null), 56);
        AbstractC374180Eez.dl1(noteEditOperationViewModelW0, c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditImageListPresenter$initComponent$3$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((NoteEditOperationState) obj).getClearNoteContent();
            }
        }, false, false, null, new NoteEditImageListPresenter$initComponent$3$4(this, null), 56);
    }
}
