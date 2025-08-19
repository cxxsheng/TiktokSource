package com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework;

import X.C1091280eOZ;
import X.C1227400hw7;
import android.app.Dialog;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPNewStyleHeightConfig;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPDynamicHeightModule$homepageLayoutChangeListener$1$onLayoutChange$1", f = "LPPDynamicHeightModule.kt", i = {}, l = {54, 55}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LPPDynamicHeightModule$homepageLayoutChangeListener$1$onLayoutChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ View $v;
    public int label;
    public final /* synthetic */ LPPDynamicHeightModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPPDynamicHeightModule$homepageLayoutChangeListener$1$onLayoutChange$1(LPPDynamicHeightModule lPPDynamicHeightModule, View view, Continuation<? super LPPDynamicHeightModule$homepageLayoutChangeListener$1$onLayoutChange$1> continuation) {
        super(2, continuation);
        this.this$0 = lPPDynamicHeightModule;
        this.$v = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LPPDynamicHeightModule$homepageLayoutChangeListener$1$onLayoutChange$1(this.this$0, this.$v, continuation);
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
            this.label = 1;
            if (DelayKt.delay(32L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$v, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPDynamicHeightModule$homepageLayoutChangeListener$1$onLayoutChange$1$1", f = "LPPDynamicHeightModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.long_press_panel.modules.framework.LPPDynamicHeightModule$homepageLayoutChangeListener$1$onLayoutChange$1$1, reason: invalid class name */
    /* loaded from: classes18.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $v;
        public int label;
        public final /* synthetic */ LPPDynamicHeightModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LPPDynamicHeightModule lPPDynamicHeightModule, View view, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lPPDynamicHeightModule;
            this.$v = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$v, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BottomSheetDialog bottomSheetDialog;
            BottomSheetBehavior<FrameLayout> behavior;
            BottomSheetDialog bottomSheetDialog2;
            BottomSheetBehavior<FrameLayout> behavior2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                LPPDynamicHeightModule lPPDynamicHeightModule = this.this$0;
                View view = this.$v;
                lPPDynamicHeightModule.getClass();
                int measuredHeight = view.getMeasuredHeight() + FeedDescExternalKt.LJFF(view.getContext().getResources().getDimension(R.dimen.__res_0x7f070079));
                if (LPPNewStyleHeightConfig.LIZ()) {
                    int i = lPPDynamicHeightModule.LJIL().P0;
                    int i2 = measuredHeight - i;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updatePanelFixedHeight, defaultExpandHeight: ");
                    sb.append(i);
                    sb.append(", heightDiff: ");
                    sb.append(i2);
                    C1091280eOZ.LIZJ(StringBuilderCache.release(sb));
                    if (i2 < 0) {
                        int i3 = i2 + i;
                        lPPDynamicHeightModule.LJJIL(i3);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onRootViewLayoutChanged, case 0, ");
                        sb2.append(i);
                        sb2.append(" -> ");
                        sb2.append(i3);
                        C1091280eOZ.LIZJ(StringBuilderCache.release(sb2));
                    }
                } else {
                    int i4 = lPPDynamicHeightModule.LJIL().P0;
                    int i5 = measuredHeight - i4;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updatePanelExpandedHeight, collapsedHeight: ");
                    sb3.append(lPPDynamicHeightModule.LJIL().L0);
                    sb3.append(", defaultExpandHeight: ");
                    sb3.append(i4);
                    sb3.append(", heightDiff: ");
                    sb3.append(i5);
                    C1091280eOZ.LIZJ(StringBuilderCache.release(sb3));
                    Dialog dialog = lPPDynamicHeightModule.LJIJ().LJFF;
                    if ((dialog instanceof DuxBasePanelDialog) && (bottomSheetDialog2 = (BottomSheetDialog) dialog) != null && (behavior2 = bottomSheetDialog2.getBehavior()) != null) {
                        Float fValueOf = Float.valueOf(-1.0f);
                        C1227400hw7 c1227400hw7 = behavior2.q;
                        if (c1227400hw7 != null) {
                            c1227400hw7.LJIILIIL = fValueOf.floatValue();
                        }
                        behavior2.f7509O = 0;
                        behavior2.P = true;
                    }
                    if (i5 < 0) {
                        int i6 = i5 + i4;
                        LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
                        FragmentActivity fragmentActivityLIZIZ = lPPDynamicHeightModule.LJIJ().LIZIZ();
                        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(LPPNewStyleHeightConfig.LIZIZ().LIZJ(), RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(LPPNewStyleHeightConfig.LIZIZ().LIZIZ(), 1.0f), LPPNewStyleHeightConfig.LIZIZ().LIZ())), RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(LPPNewStyleHeightConfig.LIZIZ().LIZ(), LPPNewStyleHeightConfig.LIZIZ().LIZIZ()), 0.1f));
                        longPressPanelUtils.getClass();
                        if (i6 < LongPressPanelUtils.LJIIIIZZ(fCoerceAtLeast, fragmentActivityLIZIZ)) {
                            lPPDynamicHeightModule.LJJIL(i6);
                            Dialog dialog2 = lPPDynamicHeightModule.LJIJ().LJFF;
                            if ((dialog2 instanceof DuxBasePanelDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog2) != null && (behavior = bottomSheetDialog.getBehavior()) != null) {
                                behavior.setState(3);
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onRootViewLayoutChanged, case 0, ");
                            sb4.append(i4);
                            sb4.append(" -> ");
                            sb4.append(i6);
                            C1091280eOZ.LIZJ(StringBuilderCache.release(sb4));
                        } else if (i6 <= lPPDynamicHeightModule.LJIL().L0) {
                            lPPDynamicHeightModule.LJJIL(lPPDynamicHeightModule.LJIL().L0);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onRootViewLayoutChanged, case 1, ");
                            sb5.append(i4);
                            sb5.append(" -> ");
                            sb5.append(lPPDynamicHeightModule.LJIL().L0);
                            C1091280eOZ.LIZJ(StringBuilderCache.release(sb5));
                        } else {
                            lPPDynamicHeightModule.LJJIL(i6);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("onRootViewLayoutChanged, case 2, ");
                            sb6.append(i4);
                            sb6.append(" -> ");
                            sb6.append(i6);
                            C1091280eOZ.LIZJ(StringBuilderCache.release(sb6));
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
