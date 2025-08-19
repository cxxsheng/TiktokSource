package com.ss.android.ugc.aweme.template;

import X.C02ZB;
import X.C0QWA;
import X.C0QWB;
import X.C0QWC;
import X.C0QWD;
import X.C0QWF;
import X.C0QWG;
import X.C0QWI;
import X.C0QWJ;
import X.C0QWK;
import X.C0QWL;
import X.C0QWW;
import X.C0QWY;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes9.dex */
public final class TouchCallbackImpl extends C0QWW {
    public final C0QWI LJ;
    public final RecyclerView LJFF;
    public final LifecycleOwner LJI;
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.template.TouchCallbackImpl$onSelectedChanged$1", f = "GenericTemplateMaterialReorder.kt", i = {0, 1, 2}, l = {262, 270, 272}, m = "invokeSuspend", n = {"isDragInvalid", "isDragInvalid", "isDragInvalid"}, s = {"I$0", "I$0", "I$0"})
    /* renamed from: com.ss.android.ugc.aweme.template.TouchCallbackImpl$onSelectedChanged$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ int $checkRangeEnd;
        public final /* synthetic */ int $checkRangeStart;
        public final /* synthetic */ int $dragEndPosition;
        public final /* synthetic */ int $dragStartPosition;
        public int I$0;
        public int label;
        public final /* synthetic */ TouchCallbackImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, int i2, int i3, int i4, TouchCallbackImpl touchCallbackImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$dragStartPosition = i;
            this.$dragEndPosition = i2;
            this.$checkRangeStart = i3;
            this.$checkRangeEnd = i4;
            this.this$0 = touchCallbackImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$dragStartPosition, this.$dragEndPosition, this.$checkRangeStart, this.$checkRangeEnd, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0082 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instructions count: 275
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.template.TouchCallbackImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        Integer numValueOf;
        super.onSelectedChanged(viewHolder, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSelectedChanged ");
        if (viewHolder != null) {
            numValueOf = Integer.valueOf(viewHolder.getAdapterPosition());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(i);
        StringBuilderCache.release(sb);
        if (i != 0) {
            if (i == 2) {
                Intrinsics.checkNotNull(viewHolder);
                this.LJII = viewHolder.getAdapterPosition();
                return;
            }
            return;
        }
        int i2 = this.LJII;
        int i3 = this.LJIIIIZZ;
        Pair<Integer, Integer> pairLIZIZ = C02ZB.LIZIZ(i2, i3);
        int iIntValue = pairLIZIZ.getFirst().intValue();
        int iIntValue2 = pairLIZIZ.getSecond().intValue();
        if (i2 >= 0 && i3 >= 0 && i2 != i3) {
            this.LJIIJ = true;
            LifecycleOwnerKt.getLifecycleScope(this.LJI).launchWhenCreated(new AnonymousClass1(i2, i3, iIntValue, iIntValue2, this, null));
        } else {
            this.LJ.LIZJ(i2, i3, false);
        }
    }

    public TouchCallbackImpl(LifecycleOwner lifeCycleOwner, RecyclerView recyclerView, C0QWI handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        this.LJ = handler;
        this.LJFF = recyclerView;
        this.LJI = lifeCycleOwner;
        this.LJII = -1;
        this.LJIIIIZZ = -1;
    }

    public static void LIZ(Context context, C0QWA c0qwa, boolean z) {
        String string;
        String string2;
        boolean z2 = c0qwa instanceof C0QWC;
        if (z2) {
            string = "";
        } else if (z) {
            string = context.getString(R.string.__res_0x7f11268c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = context.getString(R.string.__res_0x7f11268b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        if (c0qwa instanceof C0QWF) {
            string2 = context.getString(R.string.__res_0x7f11268e);
        } else if (c0qwa instanceof C0QWG) {
            string2 = context.getString(R.string.__res_0x7f11268d);
        } else if (c0qwa instanceof C0QWB) {
            if (((C0QWB) c0qwa).LIZIZ == -6) {
                string2 = "片段仅支持有清晰人脸的照片";
            } else {
                string2 = "片段不支持所选图片素材";
            }
        } else if (c0qwa instanceof C0QWD) {
            string2 = "片段不支持动图";
        } else if (z2) {
            string2 = ContextCompat.getString(context, R.string.__res_0x7f11268a);
        } else {
            string2 = "片段不支持，请重新排序或更换素材";
        }
        Intrinsics.checkNotNull(string2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(string2);
        CreativeStyleToastFactory.LIZJ(context, StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(target, "target");
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = target.getAdapterPosition();
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter);
        int itemCount = adapter.getItemCount();
        if (adapterPosition < itemCount && adapterPosition2 < itemCount) {
            this.LJIIIIZZ = adapterPosition2;
            C0QWK c0qwkLJ = this.LJ.LJ(adapterPosition, adapterPosition2);
            if (Intrinsics.areEqual(c0qwkLJ, C0QWL.LIZ)) {
                int iMin = Math.min(adapterPosition, adapterPosition2);
                int iAbs = Math.abs(adapterPosition - adapterPosition2) + 1;
                adapter.notifyItemMoved(adapterPosition, adapterPosition2);
                adapter.notifyItemRangeChanged(iMin, iAbs, new C0QWY());
                return true;
            }
            if (Intrinsics.areEqual(c0qwkLJ, new C0QWK() { // from class: X.0QWM
            })) {
                adapter.notifyItemMoved(adapterPosition, adapterPosition2);
                adapter.notifyItemChanged(adapterPosition2, new C0QWY());
                if (adapterPosition > adapterPosition2) {
                    adapter.notifyItemMoved(adapterPosition2 + 1, adapterPosition);
                } else {
                    adapter.notifyItemMoved(adapterPosition2 - 1, adapterPosition);
                }
                adapter.notifyItemChanged(adapterPosition, new C0QWY());
                return true;
            }
            Intrinsics.areEqual(c0qwkLJ, C0QWJ.LIZ);
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        float f3 = f2;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        double height = (itemView.getHeight() * 0.25d) / 2;
        double top = (viewHolder.itemView.getTop() - height) + f3;
        double height2 = (viewHolder.itemView.getHeight() * 1.25f) + top;
        if (top < 0.0d) {
            f3 = -((float) (viewHolder.itemView.getTop() - height));
        } else if (height2 > recyclerView.getHeight()) {
            f3 = (float) (-height);
        }
        if (i == 2 && !z) {
            if (this.LJIIIZ) {
                this.LJIIIZ = false;
                viewHolder.itemView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(getAnimationDuration(recyclerView, 8, f, f3)).start();
                return;
            }
            return;
        }
        super.onChildDraw(c, recyclerView, viewHolder, f, f3, i, z);
        this.LJIIIZ = true;
    }
}
