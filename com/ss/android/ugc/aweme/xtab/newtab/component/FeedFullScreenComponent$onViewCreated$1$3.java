package com.ss.android.ugc.aweme.xtab.newtab.component;

import X.C0APH;
import X.C932530aGW;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xtab.newtab.commonui.LiveMultiTabViewPager;
import com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveSubMultiTabPagerAdapter;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.xtab.newtab.component.FeedFullScreenComponent$onViewCreated$1$3", f = "FeedFullScreenComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class FeedFullScreenComponent$onViewCreated$1$3 extends SuspendLambda implements Function2<C0APH, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LiveMultiTabViewPager $this_run;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ FeedFullScreenComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedFullScreenComponent$onViewCreated$1$3(FeedFullScreenComponent feedFullScreenComponent, LiveMultiTabViewPager liveMultiTabViewPager, Continuation<? super FeedFullScreenComponent$onViewCreated$1$3> continuation) {
        super(2, continuation);
        this.this$0 = feedFullScreenComponent;
        this.$this_run = liveMultiTabViewPager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FeedFullScreenComponent$onViewCreated$1$3 feedFullScreenComponent$onViewCreated$1$3 = new FeedFullScreenComponent$onViewCreated$1$3(this.this$0, this.$this_run, continuation);
        feedFullScreenComponent$onViewCreated$1$3.L$0 = obj;
        return feedFullScreenComponent$onViewCreated$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0APH c0aph, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c0aph, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        boolean z;
        Integer numBoxInt;
        Integer numBoxInt2;
        Integer numBoxInt3;
        C0APH c0aph;
        MutableLiveData<Integer> mutableLiveData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0APH c0aph2 = (C0APH) this.L$0;
            FeedFullScreenComponent feedFullScreenComponent = this.this$0;
            LiveSubMultiTabPagerAdapter liveSubMultiTabPagerAdapter = feedFullScreenComponent.f;
            if (liveSubMultiTabPagerAdapter != null) {
                LiveMultiTabViewPager liveMultiTabViewPager = this.$this_run;
                if (c0aph2 != null) {
                    int i = c0aph2.LIZ;
                    LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = feedFullScreenComponent.LIZLLL();
                    if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.l) != null) {
                        mutableLiveData.setValue(Boxing.boxInt(i));
                    }
                }
                int i2 = feedFullScreenComponent.g;
                if (i2 >= 0 && i2 < ((ArrayList) liveSubMultiTabPagerAdapter.e).size()) {
                    z = true;
                } else {
                    z = false;
                }
                String str = null;
                if (z && (c0aph = (C0APH) ((ArrayList) liveSubMultiTabPagerAdapter.e).get(i2)) != null) {
                    numBoxInt = Boxing.boxInt(c0aph.LIZ);
                } else {
                    numBoxInt = null;
                }
                if (c0aph2 != null) {
                    numBoxInt2 = Boxing.boxInt(c0aph2.LIZ);
                } else {
                    numBoxInt2 = null;
                }
                if (!Intrinsics.areEqual(numBoxInt, numBoxInt2)) {
                    Iterator it = ((ArrayList) liveSubMultiTabPagerAdapter.e).iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C0APH c0aph3 = (C0APH) next;
                            if (c0aph2 != null && c0aph3.LIZ == c0aph2.LIZ && Intrinsics.areEqual(c0aph3.LIZJ, c0aph2.LIZJ)) {
                                break;
                            }
                            i3 = i4;
                        } else {
                            i3 = 0;
                            break;
                        }
                    }
                    String str2 = feedFullScreenComponent.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("observeStateProperty curTabItem setCurrentItem ");
                    sb.append(i3);
                    sb.append(", ");
                    if (c0aph2 != null) {
                        numBoxInt3 = Boxing.boxInt(c0aph2.LIZ);
                    } else {
                        numBoxInt3 = null;
                    }
                    sb.append(numBoxInt3);
                    sb.append(",  ");
                    if (c0aph2 != null) {
                        str = c0aph2.LIZJ;
                    }
                    sb.append(str);
                    C932530aGW.LJ(str2, StringBuilderCache.release(sb));
                    liveMultiTabViewPager.LJJJ(i3, false);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
