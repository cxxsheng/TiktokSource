package com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner;

import android.content.Context;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public /* synthetic */ class TransferOwnerPickerLauncher$onGetCellRender$1 extends FunctionReferenceImpl implements Function2<Context, IMContact, Unit> {
    public TransferOwnerPickerLauncher$onGetCellRender$1(Object obj) {
        super(2, obj, TransferOwnerPickerLauncher.class, "onCellClick", "onCellClick(Landroid/content/Context;Lcom/ss/android/ugc/aweme/im/service/model/IMContact;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Context context, IMContact iMContact) {
        invoke2(context, iMContact);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Context p0, IMContact p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        TransferOwnerPickerLauncher transferOwnerPickerLauncher = (TransferOwnerPickerLauncher) this.receiver;
        transferOwnerPickerLauncher.getClass();
        BuildersKt__Builders_commonKt.launch$default(transferOwnerPickerLauncher.c, null, null, new TransferOwnerPickerLauncher$checkShowTransferOwnerDialog$1(new ALambdaS231S0300000_8(transferOwnerPickerLauncher, p0, p1, 23), transferOwnerPickerLauncher, p1, null), 3, null);
    }
}
