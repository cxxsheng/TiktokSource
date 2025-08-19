package com.ss.android.ugc.aweme.c2feed.component;

import X.C851603Eh;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2feed.component.FeedPreviewObserveComponent;
import com.ss.android.ugc.aweme.c2feed.helper.C2PreviewWindowLayoutHelper;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture;
import com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewLayoutStyleExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewWindowLayoutConfig;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2feed.component.FeedPreviewObserveComponent$observePreviewState$1", f = "FeedPreviewObserveComponent.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class FeedPreviewObserveComponent$observePreviewState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ View $view;
    public int label;
    public final /* synthetic */ FeedPreviewObserveComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPreviewObserveComponent$observePreviewState$1(FeedPreviewObserveComponent feedPreviewObserveComponent, View view, Continuation<? super FeedPreviewObserveComponent$observePreviewState$1> continuation) {
        super(2, continuation);
        this.this$0 = feedPreviewObserveComponent;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPreviewObserveComponent$observePreviewState$1(this.this$0, this.$view, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow<PreviewState> mutableStateFlow;
        C2PreviewViewModel c2PreviewViewModelLJLJI;
        MutableLiveData<Float> mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            if (C2PreviewWindowLayoutConfig.LIZLLL() && (c2PreviewViewModelLJLJI = this.this$0.LJLJI()) != null && (mutableLiveData = c2PreviewViewModelLJLJI.f8792m) != null) {
                Fragment fragment = this.this$0.getFragment();
                Intrinsics.checkNotNull(fragment);
                mutableLiveData.observe(fragment, new C851603Eh(new ALambdaS913S0100000_29(this.this$0, 109)));
            }
            C2PreviewViewModel c2PreviewViewModelLJLJI2 = this.this$0.LJLJI();
            if (c2PreviewViewModelLJLJI2 != null && (mutableStateFlow = c2PreviewViewModelLJLJI2.e) != null) {
                final FeedPreviewObserveComponent feedPreviewObserveComponent = this.this$0;
                final View view = this.$view;
                FlowCollector<? super PreviewState> flowCollector = new FlowCollector() { // from class: X.1BFb
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        ViewGroup viewGroup;
                        ViewGroup viewGroup2;
                        String aid;
                        String authorUid;
                        String str;
                        MutableLiveData<PreviewModeGesture> mutableLiveData2;
                        FeedItemFragmentVM feedVM;
                        QLiveData<String> qLiveData;
                        PreviewState previewState = (PreviewState) obj2;
                        Aweme currentItem = feedPreviewObserveComponent.a.feedDataContext().getCurrentItem();
                        if (Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_DOUBLE_PREVIEW.INSTANCE)) {
                            feedPreviewObserveComponent.LJJZ(previewState, view);
                            int i2 = C18MK.LIZ[C2PreviewLayoutStyleExp.LIZ().ordinal()];
                            if (i2 != 1) {
                                if (i2 == 2 && C2PreviewWindowLayoutConfig.LIZLLL()) {
                                    FeedPreviewObserveComponent feedPreviewObserveComponent2 = feedPreviewObserveComponent;
                                    View view2 = view;
                                    feedPreviewObserveComponent2.LJLJJLL().setVisibility(0);
                                    feedPreviewObserveComponent2.LJLIL(view2, feedPreviewObserveComponent2.LJLJJLL());
                                }
                            } else {
                                feedPreviewObserveComponent.LJL(previewState, view);
                            }
                            FeedPreviewObserveComponent feedPreviewObserveComponent3 = feedPreviewObserveComponent;
                            View view3 = view;
                            feedPreviewObserveComponent3.getClass();
                            FeedPreviewObserveComponent.LJLJL(view3, true);
                            FeedPreviewObserveComponent feedPreviewObserveComponent4 = feedPreviewObserveComponent;
                            feedPreviewObserveComponent4.getClass();
                            System.currentTimeMillis();
                            IFeedViewHolder currentViewHolderP = feedPreviewObserveComponent4.a.getCurrentViewHolderP();
                            if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.s5) != null) {
                                qLiveData.setValue("c2_preview");
                            }
                            System.currentTimeMillis();
                        } else if (Intrinsics.areEqual(previewState, PreviewState.NORMAL_TO_SINGLE_PREVIEW.INSTANCE)) {
                            feedPreviewObserveComponent.LJJZ(previewState, view);
                            int i3 = C18MK.LIZ[C2PreviewLayoutStyleExp.LIZ().ordinal()];
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    if (i3 != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    FeedPreviewObserveComponent feedPreviewObserveComponent5 = feedPreviewObserveComponent;
                                    View view4 = view;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) feedPreviewObserveComponent5.f8787m.getValue(), R.id._4_5_res_0x7f0acad6);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(4.166667f);
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(4.166667f);
                                    }
                                    ObjectAnimator objectAnimator = feedPreviewObserveComponent5.s;
                                    if (objectAnimator != null) {
                                        objectAnimator.cancel();
                                    }
                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(feedPreviewObserveComponent5.f8787m.getValue(), (Property<Object, Float>) View.ALPHA, 0.0f, 1.0f);
                                    C2PreviewWindowLayoutHelper.LIZ.getClass();
                                    objectAnimatorOfFloat.setDuration(C2PreviewWindowLayoutHelper.LJIIJ());
                                    objectAnimatorOfFloat.start();
                                    feedPreviewObserveComponent5.s = objectAnimatorOfFloat;
                                    feedPreviewObserveComponent5.LJLIL(view4, (View) feedPreviewObserveComponent5.f8787m.getValue());
                                }
                            } else {
                                feedPreviewObserveComponent.LJL(previewState, view);
                            }
                        } else {
                            PreviewModeGesture value = null;
                            if (Intrinsics.areEqual(previewState, PreviewState.SINGLE_PREVIEW.INSTANCE)) {
                                if (currentItem != null) {
                                    aid = currentItem.getAid();
                                    authorUid = currentItem.getAuthorUid();
                                } else {
                                    aid = null;
                                    authorUid = null;
                                }
                                C2PreviewViewModel c2PreviewViewModelLJLJI3 = feedPreviewObserveComponent.LJLJI();
                                if (c2PreviewViewModelLJLJI3 != null && (mutableLiveData2 = c2PreviewViewModelLJLJI3.n) != null) {
                                    value = mutableLiveData2.getValue();
                                }
                                if (Intrinsics.areEqual(value, PreviewModeGesture.CLICK_HOME_TAB.INSTANCE)) {
                                    str = "click_view_button_icon";
                                } else if (Intrinsics.areEqual(value, PreviewModeGesture.PHYSICS_BACK.INSTANCE)) {
                                    str = "click_back_key";
                                } else {
                                    str = "";
                                }
                                C1BFN.LIZ("homepage_hot", aid, authorUid, str);
                            } else if (Intrinsics.areEqual(previewState, PreviewState.SINGLE_PREVIEW_TO_NORMAL.INSTANCE)) {
                                int i4 = C18MK.LIZ[C2PreviewLayoutStyleExp.LIZ().ordinal()];
                                if (i4 != 1) {
                                    if (i4 != 2) {
                                        if (i4 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        View view5 = view;
                                        if (view5 != null && view5.isLaidOut()) {
                                            FeedPreviewObserveComponent feedPreviewObserveComponent6 = feedPreviewObserveComponent;
                                            ObjectAnimator objectAnimator2 = feedPreviewObserveComponent6.s;
                                            if (objectAnimator2 != null) {
                                                objectAnimator2.cancel();
                                            }
                                            if ((view5 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view5) != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, (View) feedPreviewObserveComponent6.f8787m.getValue());
                                            }
                                        }
                                    }
                                } else {
                                    View view6 = view;
                                    if (view6 != null && view6.isLaidOut()) {
                                        feedPreviewObserveComponent.LJLL(view6);
                                    }
                                }
                            } else if (Intrinsics.areEqual(previewState, PreviewState.DOUBLE_PREVIEW_TO_NORMAL.INSTANCE)) {
                                int i5 = C18MK.LIZ[C2PreviewLayoutStyleExp.LIZ().ordinal()];
                                if (i5 != 1) {
                                    if (i5 == 2) {
                                        feedPreviewObserveComponent.LJLJJLL().setVisibility(4);
                                    }
                                } else {
                                    View view7 = view;
                                    if (view7 != null && view7.isLaidOut()) {
                                        feedPreviewObserveComponent.LJLL(view7);
                                    }
                                }
                            } else if (Intrinsics.areEqual(previewState, PreviewState.NORMAL.INSTANCE)) {
                                FeedPreviewObserveComponent feedPreviewObserveComponent7 = feedPreviewObserveComponent;
                                View view8 = view;
                                feedPreviewObserveComponent7.getClass();
                                FeedPreviewObserveComponent.LJLJL(view8, false);
                                final View view9 = view;
                                if (view9 != null && view9.isLaidOut()) {
                                    final FeedPreviewObserveComponent feedPreviewObserveComponent8 = feedPreviewObserveComponent;
                                    ViewPropertyAnimator listener = ((View) feedPreviewObserveComponent8.p.getValue()).animate().alpha(0.0f).setDuration(300L).setListener(new AnimatorListenerAdapter() { // from class: X.03ap
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation) {
                                            ViewGroup viewGroup3;
                                            Intrinsics.checkNotNullParameter(animation, "animation");
                                            super.onAnimationEnd(animation);
                                            View view10 = view9;
                                            if ((view10 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) view10) != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, (View) feedPreviewObserveComponent8.p.getValue());
                                            }
                                        }
                                    });
                                    listener.start();
                                    feedPreviewObserveComponent8.q = listener;
                                }
                                if (C2PreviewWindowLayoutConfig.LIZLLL()) {
                                    View view10 = view;
                                    if ((view10 instanceof ViewGroup) && (viewGroup = (ViewGroup) view10) != null) {
                                        FeedPreviewObserveComponent feedPreviewObserveComponent9 = feedPreviewObserveComponent;
                                        if (viewGroup.indexOfChild(feedPreviewObserveComponent9.LJLJJLL()) != -1) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, feedPreviewObserveComponent9.LJLJJLL());
                                        }
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
