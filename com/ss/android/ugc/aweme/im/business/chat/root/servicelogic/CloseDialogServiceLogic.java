package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C0QX0;
import X.C675850QWe;
import X.InterfaceC1728110uxi;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.im.business.readedpage.bottom.DmLikeBottomDialog;
import com.ss.android.ugc.aweme.im.business.readedpage.bottom.HasReadLikeBottomDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CloseDialogServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        Fragment fragmentFindFragmentByTag;
        Fragment fragmentFindFragmentByTag2;
        super.onResume();
        if (getInjectionAware().get(Context.class, null) instanceof FragmentActivity) {
            C0QX0 c0qx0 = HasReadLikeBottomDialog.Companion;
            String conversationId = this.c.getConversationId();
            FragmentManager supportFragmentManager = ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)).getSupportFragmentManager();
            c0qx0.getClass();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            if (!Intrinsics.areEqual(conversationId, HasReadLikeBottomDialog.CONVERSATION_ID) && !Intrinsics.areEqual(HasReadLikeBottomDialog.CONVERSATION_ID, "")) {
                HasReadLikeBottomDialog.CONVERSATION_ID = "";
                if (supportFragmentManager != null && (fragmentFindFragmentByTag2 = supportFragmentManager.findFragmentByTag("hasread_bottom_dialog")) != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag2);
                    fragmentTransactionBeginTransaction.commit();
                }
            }
            C675850QWe c675850QWe = DmLikeBottomDialog.Companion;
            String conversationId2 = this.c.getConversationId();
            FragmentManager supportFragmentManager2 = ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)).getSupportFragmentManager();
            c675850QWe.getClass();
            Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
            if (!Intrinsics.areEqual(conversationId2, DmLikeBottomDialog.CONVERSATION_ID) && !Intrinsics.areEqual(DmLikeBottomDialog.CONVERSATION_ID, "")) {
                DmLikeBottomDialog.CONVERSATION_ID = "";
                if (supportFragmentManager2 != null && (fragmentFindFragmentByTag = supportFragmentManager2.findFragmentByTag("dm_like_bottom")) != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager2.beginTransaction();
                    fragmentTransactionBeginTransaction2.remove(fragmentFindFragmentByTag);
                    fragmentTransactionBeginTransaction2.commit();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloseDialogServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
