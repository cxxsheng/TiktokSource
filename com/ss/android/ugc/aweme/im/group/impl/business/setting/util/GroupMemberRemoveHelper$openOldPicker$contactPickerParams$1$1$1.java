package com.ss.android.ugc.aweme.im.group.impl.business.setting.util;

import com.ss.android.ugc.aweme.im.group.impl.business.setting.viewmodel.GroupMemberRemoveViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final /* synthetic */ class GroupMemberRemoveHelper$openOldPicker$contactPickerParams$1$1$1 extends FunctionReferenceImpl implements Function2<List<? extends IMContact>, Boolean, Unit> {
    public GroupMemberRemoveHelper$openOldPicker$contactPickerParams$1$1$1(Object obj) {
        super(2, obj, GroupMemberRemoveViewModel.class, "contactsSelectChanged", "contactsSelectChanged(Ljava/util/List;Z)V", 0);
    }

    public final void invoke(List<? extends IMContact> p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((GroupMemberRemoveViewModel) this.receiver).LIZ(p0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMContact> list, Boolean bool) {
        invoke(list, bool.booleanValue());
        return Unit.INSTANCE;
    }
}
