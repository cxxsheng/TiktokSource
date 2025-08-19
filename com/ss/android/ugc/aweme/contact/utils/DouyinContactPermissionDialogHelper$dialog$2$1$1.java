package com.ss.android.ugc.aweme.contact.utils;

import X.C19350910gS;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.contact.experiment.ContactsDialogClickRefuseMaxTimes;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public /* synthetic */ class DouyinContactPermissionDialogHelper$dialog$2$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public DouyinContactPermissionDialogHelper$dialog$2$1$1(Object obj) {
        super(0, obj, DouyinContactPermissionDialogHelper.class, "onClickRefuse", "onClickRefuse()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.receiver.getClass();
        if (ContactsDialogClickRefuseMaxTimes.LIZ() > 0 && !TextUtils.isEmpty(C19350910gS.LIZ())) {
            C19350910gS.LIZLLL.storeInt(C19350910gS.LIZ(), C19350910gS.LIZJ() + 1);
        }
    }
}
