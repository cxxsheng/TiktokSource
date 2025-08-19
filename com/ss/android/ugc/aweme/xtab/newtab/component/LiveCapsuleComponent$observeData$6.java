package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C291890BPk;
import X.C932580aGb;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.xtab.newtab.util.GuideType;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.FeedUpShowScene;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent$observeData$6", f = "LiveCapsuleComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class LiveCapsuleComponent$observeData$6 extends SuspendLambda implements Function2<C932580aGb, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LiveCapsuleComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCapsuleComponent$observeData$6(LiveCapsuleComponent liveCapsuleComponent, Continuation<? super LiveCapsuleComponent$observeData$6> continuation) {
        super(2, continuation);
        this.this$0 = liveCapsuleComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveCapsuleComponent$observeData$6 liveCapsuleComponent$observeData$6 = new LiveCapsuleComponent$observeData$6(this.this$0, continuation);
        liveCapsuleComponent$observeData$6.L$0 = obj;
        return liveCapsuleComponent$observeData$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C932580aGb c932580aGb, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c932580aGb, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<FeedItem> listLIZLLL;
        String strLJ;
        List<FeedItem> listLIZLLL2;
        ViewGroup viewGroup;
        MutableLiveData<FeedUpShowScene> mutableLiveData;
        FeedItem feedItem;
        C291890BPk c291890BPk;
        MutableLiveData<Boolean> mutableLiveData2;
        ViewGroup viewGroup2;
        MutableLiveData<FeedUpShowScene> mutableLiveData3;
        FeedItem feedItem2;
        C291890BPk c291890BPk2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C932580aGb c932580aGb = (C932580aGb) this.L$0;
            if (c932580aGb != null && (listLIZLLL = c932580aGb.LIZLLL()) != null && (!listLIZLLL.isEmpty()) && (strLJ = c932580aGb.LJ()) != null && strLJ.length() > 0) {
                if (!this.this$0.LJIJJLI()) {
                    return Unit.INSTANCE;
                }
                if (Intrinsics.areEqual(c932580aGb, this.this$0.z)) {
                    return Unit.INSTANCE;
                }
                LiveCapsuleComponent liveCapsuleComponent = this.this$0;
                liveCapsuleComponent.z = c932580aGb;
                liveCapsuleComponent.p.LIZLLL(liveCapsuleComponent.f13744J);
                LiveCapsuleComponent liveCapsuleComponent2 = this.this$0;
                liveCapsuleComponent2.getClass();
                if (c932580aGb != null && (listLIZLLL2 = c932580aGb.LIZLLL()) != null && (!listLIZLLL2.isEmpty()) && 1 != 0) {
                    LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = liveCapsuleComponent2.LIZLLL();
                    if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData2 = liveTabFeedCommonViewModelLIZLLL.h) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE)) {
                        FragmentActivity fragmentActivityLIZIZ = liveCapsuleComponent2.LIZIZ();
                        if (fragmentActivityLIZIZ != null) {
                            DuxTextView duxTextView = liveCapsuleComponent2.F;
                            if (duxTextView != null) {
                                duxTextView.setText(c932580aGb.LJ());
                            }
                            C291890BPk c291890BPk3 = liveCapsuleComponent2.A;
                            if (c291890BPk3 == null) {
                                liveCapsuleComponent2.A = new C291890BPk(fragmentActivityLIZIZ);
                            } else {
                                ViewParent parent = c291890BPk3.getParent();
                                if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, liveCapsuleComponent2.A);
                                }
                            }
                            UIUtils.setViewVisibility(liveCapsuleComponent2.G, 8);
                            FrameLayout frameLayout = liveCapsuleComponent2.H;
                            if (frameLayout != null) {
                                C291890BPk c291890BPk4 = liveCapsuleComponent2.A;
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                                layoutParams.gravity = 17;
                                frameLayout.addView(c291890BPk4, layoutParams);
                            }
                            C291890BPk c291890BPk5 = liveCapsuleComponent2.A;
                            if (c291890BPk5 != null) {
                                c291890BPk5.LIZIZ();
                            }
                            List<FeedItem> listLIZLLL3 = c932580aGb.LIZLLL();
                            if (listLIZLLL3 != null && (feedItem2 = listLIZLLL3.get(0)) != null && (c291890BPk2 = liveCapsuleComponent2.A) != null) {
                                c291890BPk2.LIZ(feedItem2);
                            }
                            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL2 = liveCapsuleComponent2.LIZLLL();
                            if (liveTabFeedCommonViewModelLIZLLL2 != null && (mutableLiveData3 = liveTabFeedCommonViewModelLIZLLL2.w) != null) {
                                mutableLiveData3.setValue(FeedUpShowScene.FULL_FEED_TOP_BAR);
                            }
                            liveCapsuleComponent2.LJIJI();
                            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
                            LiveChannelLogger.LJFF(GuideType.REVISIT_UNFOLD, c932580aGb.LJFF());
                        }
                    } else {
                        FragmentActivity fragmentActivityLIZIZ2 = liveCapsuleComponent2.LIZIZ();
                        if (fragmentActivityLIZIZ2 != null) {
                            DmtTextView dmtTextView = liveCapsuleComponent2.B;
                            if (dmtTextView != null) {
                                dmtTextView.setText(c932580aGb.LJ());
                            }
                            C291890BPk c291890BPk6 = liveCapsuleComponent2.A;
                            if (c291890BPk6 == null) {
                                liveCapsuleComponent2.A = new C291890BPk(fragmentActivityLIZIZ2);
                            } else {
                                ViewParent parent2 = c291890BPk6.getParent();
                                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, liveCapsuleComponent2.A);
                                }
                            }
                            LinearLayout linearLayout = liveCapsuleComponent2.j;
                            if (linearLayout != null) {
                                linearLayout.setPadding(liveCapsuleComponent2.L, 0, liveCapsuleComponent2.K, 0);
                            }
                            LinearLayout linearLayout2 = liveCapsuleComponent2.j;
                            if (linearLayout2 != null) {
                                linearLayout2.addView(liveCapsuleComponent2.A, 0);
                            }
                            List<FeedItem> listLIZLLL4 = c932580aGb.LIZLLL();
                            if (listLIZLLL4 != null && (feedItem = listLIZLLL4.get(0)) != null && (c291890BPk = liveCapsuleComponent2.A) != null) {
                                c291890BPk.LIZ(feedItem);
                            }
                            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL3 = liveCapsuleComponent2.LIZLLL();
                            if (liveTabFeedCommonViewModelLIZLLL3 != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL3.w) != null) {
                                mutableLiveData.setValue(FeedUpShowScene.CAPSULE);
                            }
                            liveCapsuleComponent2.LJIJI();
                            LiveChannelLogger liveChannelLogger2 = LiveChannelLogger.LIZ;
                            LiveChannelLogger.LJFF(GuideType.REVISIT_UNFOLD, c932580aGb.LJFF());
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
