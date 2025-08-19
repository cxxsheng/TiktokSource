package com.ss.android.ugc.aweme.im.group.impl.business.album.ui;

import X.C0LT6;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.im.group.impl.business.album.vm.SharedAlbumDetailFragmentVM;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.ttm.player.MediaPlayer;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.album.ui.SharedAlbumDetailFragment$observeData$1", f = "SharedAlbumDetailFragment.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SharedAlbumDetailFragment$observeData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SharedAlbumDetailFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumDetailFragment$observeData$1(SharedAlbumDetailFragment sharedAlbumDetailFragment, Continuation<? super SharedAlbumDetailFragment$observeData$1> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumDetailFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedAlbumDetailFragment$observeData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow<C0LT6> mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            SharedAlbumDetailFragmentVM sharedAlbumDetailFragmentVMMV = this.this$0.MV();
            if (sharedAlbumDetailFragmentVMMV != null && (mutableStateFlow = sharedAlbumDetailFragmentVMMV.g) != null) {
                final SharedAlbumDetailFragment sharedAlbumDetailFragment = this.this$0;
                FlowCollector<? super C0LT6> flowCollector = new FlowCollector() { // from class: X.0LT7
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        C0LT6 c0lt6 = (C0LT6) obj2;
                        if (c0lt6 == null) {
                            return Unit.INSTANCE;
                        }
                        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = sharedAlbumDetailFragment.f10604m;
                        if (doubleBallSwipeRefreshLayout != null) {
                            doubleBallSwipeRefreshLayout.setRefreshing(false);
                        }
                        C550810LcC c550810LcCKV = sharedAlbumDetailFragment.KV();
                        DmtStatusView dmtStatusView = c550810LcCKV.LIZLLL;
                        if (dmtStatusView != null) {
                            dmtStatusView.reset();
                        }
                        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = c550810LcCKV.LIZJ;
                        if (doubleBallSwipeRefreshLayout2 != null) {
                            doubleBallSwipeRefreshLayout2.setEnabled(true);
                        }
                        if (c0lt6 instanceof C0LT5) {
                            C0LT5 c0lt5 = (C0LT5) c0lt6;
                            if (c0lt5.LIZJ) {
                                sharedAlbumDetailFragment.JV().LLLLZI(c0lt5.LIZ);
                            } else {
                                sharedAlbumDetailFragment.JV().setData(c0lt5.LIZ);
                                if (c0lt5.LIZ.isEmpty()) {
                                    C550810LcC c550810LcCKV2 = sharedAlbumDetailFragment.KV();
                                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout3 = c550810LcCKV2.LIZJ;
                                    if (doubleBallSwipeRefreshLayout3 != null) {
                                        doubleBallSwipeRefreshLayout3.setEnabled(false);
                                    }
                                    DmtStatusView dmtStatusView2 = c550810LcCKV2.LIZLLL;
                                    if (dmtStatusView2 != null) {
                                        dmtStatusView2.showEmpty();
                                    }
                                }
                            }
                            if (c0lt5.LIZLLL) {
                                sharedAlbumDetailFragment.JV().resetLoadMoreState();
                            } else {
                                sharedAlbumDetailFragment.JV().LLLLLLLLLL();
                            }
                        } else if (c0lt6 instanceof C0LT4) {
                            if (((C0LT4) c0lt6).LIZIZ) {
                                sharedAlbumDetailFragment.JV().LLLLLLZZ();
                            } else {
                                sharedAlbumDetailFragment.JV().clearData();
                                C550810LcC c550810LcCKV3 = sharedAlbumDetailFragment.KV();
                                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout4 = c550810LcCKV3.LIZJ;
                                if (doubleBallSwipeRefreshLayout4 != null) {
                                    doubleBallSwipeRefreshLayout4.setEnabled(false);
                                }
                                DmtStatusView dmtStatusView3 = c550810LcCKV3.LIZLLL;
                                if (dmtStatusView3 != null) {
                                    dmtStatusView3.showError();
                                }
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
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
