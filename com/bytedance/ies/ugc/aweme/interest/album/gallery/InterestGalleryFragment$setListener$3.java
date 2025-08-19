package com.bytedance.ies.ugc.aweme.interest.album.gallery;

import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestStatusEnum;
import com.ss.android.ugc.aweme.R;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestGalleryFragment$setListener$3", f = "InterestGalleryFragment.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class InterestGalleryFragment$setListener$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ InterestGalleryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestGalleryFragment$setListener$3(InterestGalleryFragment interestGalleryFragment, Continuation<? super InterestGalleryFragment$setListener$3> continuation) {
        super(2, continuation);
        this.this$0 = interestGalleryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterestGalleryFragment$setListener$3(this.this$0, continuation);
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
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<InterestStatusEnum> mutableStateFlow = this.this$0.vV().e;
            final InterestGalleryFragment interestGalleryFragment = this.this$0;
            FlowCollector<? super InterestStatusEnum> flowCollector = new FlowCollector() { // from class: X.0Lzp
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    int i2;
                    InterestStatusEnum interestStatusEnum = (InterestStatusEnum) obj2;
                    if (interestStatusEnum != null && (i2 = C565490Lzs.LIZ[interestStatusEnum.ordinal()]) != -1) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 != 4) {
                                        if (i2 == 5) {
                                            Context contextRequireContext = interestGalleryFragment.requireContext();
                                            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                                            DuxVacantView duxVacantView = new DuxVacantView(contextRequireContext, null, null, 14);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantView, new ViewGroup.LayoutParams(-1, -1));
                                            Context context = duxVacantView.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                            duxVacantView.setStatusImage(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f083473));
                                            duxVacantView.disableAutoFitImageSize();
                                            duxVacantView.setTitle("活动已下线");
                                            duxVacantView.setDesc("感谢你的参与");
                                            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
                                            duxVacantView.getTitleView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f0601ae));
                                            duxVacantView.getDescView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f0601c0));
                                            duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
                                            ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
                                            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(interestGalleryFragment.requireContext());
                                            builderCreateDefaultBuilder.setEmptyView(duxVacantView);
                                            DmtStatusView statusView = interestGalleryFragment.getStatusView();
                                            if (statusView != null) {
                                                statusView.setBuilder(builderCreateDefaultBuilder);
                                            }
                                            DmtStatusView statusView2 = interestGalleryFragment.getStatusView();
                                            if (statusView2 != null) {
                                                statusView2.showEmpty();
                                            }
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        DmtStatusView statusView3 = interestGalleryFragment.getStatusView();
                                        if (statusView3 != null) {
                                            statusView3.showLoading();
                                        }
                                    }
                                } else {
                                    DmtStatusView statusView4 = interestGalleryFragment.getStatusView();
                                    if (statusView4 != null) {
                                        statusView4.showError();
                                    }
                                }
                            } else {
                                DmtStatusView statusView5 = interestGalleryFragment.getStatusView();
                                if (statusView5 != null) {
                                    statusView5.showEmpty();
                                }
                            }
                        } else {
                            DmtStatusView statusView6 = interestGalleryFragment.getStatusView();
                            if (statusView6 != null) {
                                statusView6.reset();
                            }
                        }
                    } else {
                        DmtStatusView statusView7 = interestGalleryFragment.getStatusView();
                        if (statusView7 != null) {
                            ViewExtensionsKt.makeGone(statusView7);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
