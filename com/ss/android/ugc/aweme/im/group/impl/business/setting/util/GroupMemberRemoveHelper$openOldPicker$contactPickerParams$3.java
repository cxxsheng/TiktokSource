package com.ss.android.ugc.aweme.im.group.impl.business.setting.util;

import com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final /* synthetic */ class GroupMemberRemoveHelper$openOldPicker$contactPickerParams$3 extends FunctionReferenceImpl implements Function1<IMContact, Unit> {
    public GroupMemberRemoveHelper$openOldPicker$contactPickerParams$3(Object obj) {
        super(1, obj, GroupMemberRemoveViewModel.class, "removeSearchHeadItem", "removeSearchHeadItem(Lcom/ss/android/ugc/aweme/im/service/model/IMContact;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IMContact iMContact) {
        invoke2(iMContact);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IMContact p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        GroupMemberRemoveViewModel groupMemberRemoveViewModel = (GroupMemberRemoveViewModel) this.receiver;
        groupMemberRemoveViewModel.getClass();
        groupMemberRemoveViewModel.c.remove(p0.getSingleId());
        groupMemberRemoveViewModel.LIZ(CollectionsKt__CollectionsJVMKt.listOf(p0));
    }
}
