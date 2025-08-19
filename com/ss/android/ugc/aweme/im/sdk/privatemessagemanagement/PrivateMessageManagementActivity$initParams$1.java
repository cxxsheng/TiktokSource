package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement;

import X.C06SA;
import X.C1835830xlS;
import X.C1848800y6N;
import X.C1860190yOk;
import X.C1866710yZG;
import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.PrivateMessageManagementActivity;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.view.RecommendPrivateChatCardView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes31.dex */
public final /* synthetic */ class PrivateMessageManagementActivity$initParams$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public PrivateMessageManagementActivity$initParams$1(Object obj) {
        super(0, obj, PrivateMessageManagementActivity.class, "goPrivateChatManage", "goPrivateChatManage()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        final PrivateMessageManagementActivity privateMessageManagementActivity = (PrivateMessageManagementActivity) this.receiver;
        privateMessageManagementActivity.getClass();
        C1860190yOk.LIZ();
        C1835830xlS c1835830xlS = new C1835830xlS(new C06SA() { // from class: X.0xlR
            @Override // X.C06SA
            public final void x(int i, Object obj) {
                PrivateMessageManagementActivity privateMessageManagementActivity2 = privateMessageManagementActivity;
                privateMessageManagementActivity2.getClass();
                C1860190yOk.LIZ();
                privateMessageManagementActivity2.getSupportFragmentManager().popBackStack();
                C1836170xm0 c1836170xm0 = ((RecommendPrivateChatCardView) privateMessageManagementActivity2.g.getValue()).g;
                if (c1836170xm0 != null) {
                    c1836170xm0.notifyDataSetChanged();
                }
            }
        });
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_data_complete", c1835830xlS.h);
        bundle.putString("enter_from", "private_message_management_activity");
        bundle.putString("enter_method", "chat_manage");
        c1835830xlS.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = privateMessageManagementActivity.getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f0101b7, R.anim.__res_0x7f0101b8, R.anim.__res_0x7f0101b7, R.anim.__res_0x7f0101b8);
        fragmentTransactionBeginTransaction.add(R.id.hkp, c1835830xlS, "private_message_management");
        fragmentTransactionBeginTransaction.addToBackStack("private_message_management");
        fragmentTransactionBeginTransaction.commit();
        String str = C1848800y6N.LIZ;
        C1866710yZG.onEventV3("click_chat_manage_detail");
    }
}
