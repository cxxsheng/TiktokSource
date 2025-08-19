package com.ss.android.ugc.aweme.discover.commodity.viewmodel;

import X.C1163990gHq;
import X.C1175870gb0;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.tab.SearchTabJumpCenter;
import com.ss.android.ugc.aweme.discover.model.tab.SearchTabViewModel;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.discover.commodity.viewmodel.SearchActionViewModel$switchTab$1", f = "SearchCommodityActionModel.kt", i = {0, 0}, l = {66}, m = "invokeSuspend", n = {"tabViewModel", "hasNewProductTab"}, s = {"L$0", "I$0"})
/* loaded from: classes20.dex */
public final class SearchActionViewModel$switchTab$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ SearchResultParam $forceRefreshParams;
    public final /* synthetic */ boolean $needForceRefresh;
    public final /* synthetic */ boolean $needPrepositionTabIndex;
    public final /* synthetic */ String $searchFrom;
    public final /* synthetic */ String $type;
    public int I$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ SearchActionViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchActionViewModel$switchTab$1(FragmentActivity fragmentActivity, String str, boolean z, SearchResultParam searchResultParam, SearchActionViewModel searchActionViewModel, String str2, boolean z2, Continuation<? super SearchActionViewModel$switchTab$1> continuation) {
        super(2, continuation);
        this.$activity = fragmentActivity;
        this.$type = str;
        this.$needForceRefresh = z;
        this.$forceRefreshParams = searchResultParam;
        this.this$0 = searchActionViewModel;
        this.$searchFrom = str2;
        this.$needPrepositionTabIndex = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchActionViewModel$switchTab$1(this.$activity, this.$type, this.$needForceRefresh, this.$forceRefreshParams, this.this$0, this.$searchFrom, this.$needPrepositionTabIndex, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<TabFeedModel> listM9;
        SearchTabViewModel searchTabViewModelLIZ;
        int iIntValue;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                int i2 = this.I$0;
                searchTabViewModelLIZ = (SearchTabViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (i2 != 0) {
                    searchTabViewModelLIZ.Yk1().setValue(new C1175870gb0(this.$type, this.$searchFrom, this.$needPrepositionTabIndex, null, 8));
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            FragmentActivity fragmentActivity = this.$activity;
            String str = null;
            if ((fragmentActivity instanceof SearchResultActivity) && fragmentActivity != null) {
                listM9 = C1163990gHq.LIZ(fragmentActivity).m9();
            } else {
                listM9 = null;
            }
            FragmentActivity fragmentActivity2 = this.$activity;
            if (!(fragmentActivity2 instanceof SearchResultActivity)) {
                fragmentActivity2 = null;
            }
            int i3 = 0;
            if (fragmentActivity2 != null) {
                TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(fragmentActivity2);
                SearchIntermediateViewModel.Companion.getClass();
                Integer value = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity2).tl1().getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                TabFeedModel tabFeedModelZk1 = tabFeedManagerLIZ.Zk1(iIntValue);
                if (tabFeedModelZk1 != null) {
                    str = tabFeedModelZk1.tabType;
                }
            }
            if (Intrinsics.areEqual(str, this.$type) && !this.$needForceRefresh) {
                return Unit.INSTANCE;
            }
            if (listM9 != null) {
                Iterator<TabFeedModel> it = listM9.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(it.next().tabType, this.$type)) {
                        i3 = 1;
                        break;
                    }
                }
            }
            SearchTabJumpCenter.INSTANCE.getClass();
            searchTabViewModelLIZ = SearchTabJumpCenter.LIZ();
            if (searchTabViewModelLIZ == null) {
                return Unit.INSTANCE;
            }
            if (i3 != 0) {
                SearchResultParam searchResultParam = this.$forceRefreshParams;
                if (searchResultParam != null) {
                    SearchActionViewModel searchActionViewModel = this.this$0;
                    String str2 = this.$type;
                    this.L$0 = searchTabViewModelLIZ;
                    this.I$0 = i3;
                    this.label = 1;
                    searchActionViewModel.a.setValue(new Pair<>(str2, searchResultParam));
                    if (Unit.INSTANCE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                searchTabViewModelLIZ.Yk1().setValue(new C1175870gb0(this.$type, this.$searchFrom, this.$needPrepositionTabIndex, null, 8));
            }
        }
        return Unit.INSTANCE;
    }
}
