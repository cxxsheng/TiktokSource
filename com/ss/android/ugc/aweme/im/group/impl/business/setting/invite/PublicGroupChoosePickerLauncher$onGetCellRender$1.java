package com.ss.android.ugc.aweme.im.group.impl.business.setting.invite;

import X.InterfaceC1838030xp0;
import X.InterfaceC1838040xp1;
import android.app.Dialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public /* synthetic */ class PublicGroupChoosePickerLauncher$onGetCellRender$1 extends FunctionReferenceImpl implements Function1<IMConversation, Unit> {
    public PublicGroupChoosePickerLauncher$onGetCellRender$1(Object obj) {
        super(1, obj, PublicGroupChoosePickerLauncher.class, "onCellClick", "onCellClick(Lcom/ss/android/ugc/aweme/im/service/model/IMConversation;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IMConversation iMConversation) {
        invoke2(iMConversation);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IMConversation iMConversation) {
        String nickName;
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        Dialog dialog;
        PublicGroupChoosePickerLauncher publicGroupChoosePickerLauncher = (PublicGroupChoosePickerLauncher) this.receiver;
        publicGroupChoosePickerLauncher.getClass();
        IMModuleTag iMModuleTag = IMModuleTag.CONTACT_PICKER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublicGroup panel onCellClick choose ");
        if (iMConversation != null) {
            nickName = iMConversation.getNickName();
        } else {
            nickName = null;
        }
        sb.append(nickName);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Function1<IMConversation, Unit> function1 = publicGroupChoosePickerLauncher.d;
        if (function1 != null) {
            function1.invoke(iMConversation);
        }
        publicGroupChoosePickerLauncher.e = true;
        InterfaceC1838040xp1 interfaceC1838040xp1 = publicGroupChoosePickerLauncher.b;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (dialog = interfaceC1838030xp0LIZIZ.dialog()) != null) {
            dialog.dismiss();
        }
    }
}
