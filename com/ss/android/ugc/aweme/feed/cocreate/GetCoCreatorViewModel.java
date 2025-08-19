package com.ss.android.ugc.aweme.feed.cocreate;

import X.C382310Es6;
import X.C382320Es7;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateApi;
import com.ss.android.ugc.aweme.feed.cocreate.panel.InviteState;
import com.ss.android.ugc.aweme.feed.cocreate.panel.data.GetCoCreatorListResponse;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes54.dex */
public final class GetCoCreatorViewModel extends ViewModel {
    public boolean b;
    public Job c;
    public int e;
    public final MutableSharedFlow<List<CoCreatorStruct>> i;
    public final SharedFlow<List<CoCreatorStruct>> j;
    public boolean a = true;
    public String d = "";
    public final C382310Es6 f = new FlowUseCase<C382320Es7, GetCoCreatorListResponse>() { // from class: X.0Es6
        {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        }

        @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
        public final Flow<C09I5<GetCoCreatorListResponse>> LIZ(C382320Es7 c382320Es7) {
            C382320Es7 parameters = c382320Es7;
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            CoCreateApi.LIZ.getClass();
            return ResultKt.LIZ(C379090Emu.LIZ().getCoCreatorList(parameters.LIZ, parameters.LIZIZ));
        }
    };
    public LoadMode g = LoadMode.OTHER;
    public List<CoCreatorStruct> h = CollectionsKt__CollectionsKt.emptyList();

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Es6] */
    public GetCoCreatorViewModel() {
        MutableSharedFlow<List<CoCreatorStruct>> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.i = mutableSharedFlowMutableSharedFlow$default;
        this.j = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    public final List<CoCreatorStruct> Zk1() {
        HashMap map = new HashMap();
        for (CoCreatorStruct coCreatorStruct : this.h) {
            String str = coCreatorStruct.uid;
            if (str == null) {
                str = "";
            }
            map.put(str, coCreatorStruct);
        }
        Collection collectionValues = map.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toList(collectionValues);
    }

    public final void al1() {
        if (this.a && !this.b) {
            if (this.g == LoadMode.OTHER) {
                this.c = FlowKt.launchIn(ResultKt.LJI(FlowKt.onCompletion(FlowKt.onStart(LIZIZ(new C382320Es7(this.d, this.e)), new GetCoCreatorViewModel$pagingCoCreator$1(this, null)), new GetCoCreatorViewModel$pagingCoCreator$2(this, null)), new ALambdaS892S0100000_8(this, 144)), ViewModelKt.getViewModelScope(this));
            } else {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new GetCoCreatorViewModel$loadAll$1(this, null), 3, null);
            }
        }
    }

    public final void bl1() {
        Object next;
        Iterator<T> it = this.h.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                CoCreatorStruct coCreatorStruct = (CoCreatorStruct) next;
                if (coCreatorStruct.inviteStatus == InviteState.Inviting.getValue() && Intrinsics.areEqual(coCreatorStruct.uid, AccountProxyService.get().userService().getCurUserId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        CoCreatorStruct coCreatorStruct2 = (CoCreatorStruct) next;
        if (coCreatorStruct2 != null) {
            int iIndexOf = this.h.indexOf(coCreatorStruct2);
            CoCreatorStruct.Builder builderNewBuilder = coCreatorStruct2.newBuilder();
            builderNewBuilder.invite_status = InviteState.Accepted.getValue();
            CoCreatorStruct coCreatorStructBuild = builderNewBuilder.build();
            List<CoCreatorStruct> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.h);
            Intrinsics.checkNotNull(coCreatorStructBuild);
            mutableList.set(iIndexOf, coCreatorStructBuild);
            this.h = mutableList;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new GetCoCreatorViewModel$updateInviteState$3(this, null), 3, null);
    }

    public final void Yk1(GetCoCreatorListResponse getCoCreatorListResponse) {
        int i;
        List<CoCreatorStruct> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.h);
        List<CoCreatorStruct> userInfoList = getCoCreatorListResponse.getUserInfoList();
        if (userInfoList == null) {
            userInfoList = CollectionsKt__CollectionsKt.emptyList();
        }
        mutableList.addAll(userInfoList);
        this.h = mutableList;
        CoCreatorStruct coCreatorStruct = (CoCreatorStruct) CollectionsKt___CollectionsKt.lastOrNull((List) mutableList);
        boolean zBooleanValue = false;
        if (coCreatorStruct != null) {
            i = coCreatorStruct.index;
        } else {
            i = 0;
        }
        this.e = i + 1;
        Boolean hasMore = getCoCreatorListResponse.getHasMore();
        if (hasMore != null) {
            zBooleanValue = hasMore.booleanValue();
        }
        this.a = zBooleanValue;
    }
}
