package com.ss.android.ugc.aweme.im.group.impl.business.setting.util;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final /* synthetic */ class GroupMemberRemoveHelper$openOldPicker$contactPickerParams$1$1$2 extends FunctionReferenceImpl implements Function2<Context, Integer, Unit> {
    public GroupMemberRemoveHelper$openOldPicker$contactPickerParams$1$1$2(Object obj) {
        super(2, obj, GroupMemberRemoveHelper.class, "toastLimitTips", "toastLimitTips(Landroid/content/Context;I)V", 0);
    }

    public final void invoke(Context p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        GroupMemberRemoveHelper.LIZLLL(i, p0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Context context, Integer num) {
        invoke(context, num.intValue());
        return Unit.INSTANCE;
    }
}
