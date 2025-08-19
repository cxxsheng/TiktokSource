package com.bytedance.dux.banner;

import X.InterfaceC941710aVK;
import Y.AObjectS160S0100000_22;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes16.dex */
public abstract class BannerViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int g = 0;
    public boolean a;
    public boolean b;
    public InterfaceC941710aVK c;
    public int d;
    public CoroutineScope e;
    public final AObjectS160S0100000_22 f;

    public abstract void onBind(BannerData bannerData);

    public void onViewRecycled() {
    }

    public final InterfaceC941710aVK getBannerOperator() {
        return this.c;
    }

    public final int getCurrentPosition() {
        return this.d;
    }

    public final boolean isAttached() {
        return this.b;
    }

    public final boolean isSelected() {
        return this.a;
    }

    public final CoroutineScope getSelectScope() {
        CoroutineScope coroutineScope = this.e;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectScope");
        return null;
    }

    public void playDone() {
        InterfaceC941710aVK interfaceC941710aVK;
        if (this.a && (interfaceC941710aVK = this.c) != null) {
            interfaceC941710aVK.LIZ();
        }
    }

    public void onAttach() {
        LiveData<Integer> selectedPosition;
        InterfaceC941710aVK interfaceC941710aVK = this.c;
        if (interfaceC941710aVK != null && (selectedPosition = interfaceC941710aVK.getSelectedPosition()) != null) {
            selectedPosition.observeForever(this.f);
        }
        this.b = true;
    }

    public void onDetach() {
        LiveData<Integer> selectedPosition;
        InterfaceC941710aVK interfaceC941710aVK = this.c;
        if (interfaceC941710aVK != null && (selectedPosition = interfaceC941710aVK.getSelectedPosition()) != null) {
            selectedPosition.removeObserver(this.f);
        }
        this.b = false;
        onUnSelect();
    }

    public void onSelect() {
        setSelectScope(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))));
        this.a = true;
    }

    public void onUnSelect() {
        if (this.e != null) {
            CoroutineScopeKt.cancel$default(getSelectScope(), null, 1, null);
        }
        this.a = false;
    }

    public final void setAttached(boolean z) {
        this.b = z;
    }

    public final void setBannerOperator(InterfaceC941710aVK interfaceC941710aVK) {
        this.c = interfaceC941710aVK;
    }

    public final void setCurrentPosition(int i) {
        this.d = i;
    }

    public final void setSelected(boolean z) {
        this.a = z;
    }

    public final void setSelectScope(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<set-?>");
        this.e = coroutineScope;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = -1;
        this.f = new AObjectS160S0100000_22(this, 173);
    }

    public final void delayPlayDone(long j) {
        BuildersKt__Builders_commonKt.launch$default(getSelectScope(), null, null, new AnonymousClass1(j, this, null), 3, null);
    }

    @DebugMetadata(c = "com.bytedance.dux.banner.BannerViewHolder$delayPlayDone$1", f = "BannerViewHolder.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.dux.banner.BannerViewHolder$delayPlayDone$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $delayMs;
        public int label;
        public final /* synthetic */ BannerViewHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, BannerViewHolder bannerViewHolder, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$delayMs = j;
            this.this$0 = bannerViewHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$delayMs, this.this$0, continuation);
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
                long j = this.$delayMs;
                this.label = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.this$0.playDone();
            return Unit.INSTANCE;
        }
    }

    public final void h2(boolean z) {
        LiveData<Integer> selectedPosition;
        LiveData<Integer> selectedPosition2;
        InterfaceC941710aVK interfaceC941710aVK = this.c;
        if (interfaceC941710aVK != null && (selectedPosition2 = interfaceC941710aVK.getSelectedPosition()) != null) {
            Integer value = selectedPosition2.getValue();
            int i = this.d;
            if (value != null && value.intValue() == i && (z || !this.a)) {
                onSelect();
            }
        }
        InterfaceC941710aVK interfaceC941710aVK2 = this.c;
        if (interfaceC941710aVK2 != null && (selectedPosition = interfaceC941710aVK2.getSelectedPosition()) != null) {
            Integer value2 = selectedPosition.getValue();
            int i2 = this.d;
            if (value2 != null && value2.intValue() == i2) {
                return;
            }
        }
        if (!z && !this.a) {
            return;
        }
        onUnSelect();
    }

    public final void onBind(int i, BannerData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.d = i;
        onBind(data);
        h2(true);
    }
}
