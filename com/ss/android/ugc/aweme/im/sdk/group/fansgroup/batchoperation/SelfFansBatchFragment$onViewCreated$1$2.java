package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation;

import X.C1835510xkw;
import X.C1835520xkx;
import X.C530250Kk8;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.BatchInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api.GroupInfoStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public /* synthetic */ class SelfFansBatchFragment$onViewCreated$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public SelfFansBatchFragment$onViewCreated$1$2(Object obj) {
        super(0, obj, SelfFansBatchFragment.class, "showBatchSendDialog", "showBatchSendDialog()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        List<GroupInfoStruct> listEmptyList;
        C1835520xkx c1835520xkx;
        MutableLiveData<BatchInfoResponse> mutableLiveData;
        BatchInfoResponse value;
        SelfFansBatchFragment selfFansBatchFragment = (SelfFansBatchFragment) this.receiver;
        selfFansBatchFragment.getClass();
        FragmentActivity activity = selfFansBatchFragment.getActivity();
        Intrinsics.checkNotNull(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        LiveDataComponent liveDataComponent = (LiveDataComponent) C530250Kk8.LIZIZ(activity, C1835510xkw.class).getValue();
        if (liveDataComponent == null || (c1835520xkx = (C1835520xkx) liveDataComponent.LJIJ()) == null || (mutableLiveData = c1835520xkx.LIZ) == null || (value = mutableLiveData.getValue()) == null || (listEmptyList = value.LJJLJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        selfFansBatchFragment.vV(listEmptyList, null);
    }
}
