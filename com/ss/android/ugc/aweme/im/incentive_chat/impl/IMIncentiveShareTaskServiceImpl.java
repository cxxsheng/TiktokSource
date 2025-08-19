package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C1754620veT;
import X.C1855070yGU;
import X.C1855880yHn;
import X.C1855950yHu;
import com.ss.android.ugc.aweme.im.incentive_chat.api.p026private.settings.IMShareIncentiveTaskSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMIncentiveShareTaskService;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.model.IncentiveFeedShareTask;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import java.util.List;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMIncentiveShareTaskServiceImpl implements IIMIncentiveShareTaskService {
    public static volatile IMIncentiveShareTaskServiceImpl LIZJ;
    public C1855880yHn LIZ;
    public C1855880yHn LIZIZ;

    public static IMIncentiveShareTaskServiceImpl LIZLLL() {
        if (LIZJ == null) {
            synchronized (IMIncentiveShareTaskServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new IMIncentiveShareTaskServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    public final C1855880yHn LJFF() {
        C1855880yHn c1855880yHnLJ = this.LIZ;
        if (c1855880yHnLJ == null && (c1855880yHnLJ = this.LIZIZ) == null) {
            c1855880yHnLJ = C1855070yGU.LIZIZ.storage().LJ();
            if (c1855880yHnLJ == null) {
                c1855880yHnLJ = new C1855880yHn(-1, 0L, null);
            }
            this.LIZIZ = c1855880yHnLJ;
        }
        return c1855880yHnLJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b3  */
    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMIncentiveShareTaskService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1855810yHg LIZIZ() {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveShareTaskServiceImpl.LIZIZ():X.0yHg");
    }

    public static String LJ(IMContact iMContact) {
        if (iMContact instanceof IMUser) {
            String uid = ((IMUser) iMContact).getUid();
            if (uid == null) {
                return "";
            }
            return uid;
        }
        if (iMContact instanceof IMConversation) {
            return String.valueOf(C1754620veT.LJ(((IMConversation) iMContact).getConversationId()));
        }
        if (!(iMContact instanceof IMMember)) {
            return "";
        }
        return iMContact.getUidS();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMIncentiveShareTaskService
    public final void LIZ(List<? extends IMContact> contacts, IncentiveFeedShareTask task) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(task, "task");
        IMGrowthAsyncExtKt.LIZ(EmptyCoroutineContext.INSTANCE, new IMIncentiveShareTaskServiceImpl$shareFeedSuccess$1(contacts, task, this, null));
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.api.services.IIMIncentiveShareTaskService
    public final void LIZJ(C1855880yHn c1855880yHn, boolean z) {
        if (!((C1855950yHu) IMShareIncentiveTaskSettings.LIZIZ.getValue()).LIZ()) {
            return;
        }
        if (z) {
            this.LIZ = c1855880yHn;
            this.LIZIZ = c1855880yHn;
            C1855070yGU.LIZIZ.storage().LJI(c1855880yHn);
        } else {
            IMLog2.LIZJ(IMModuleTag.INCENTIVE_CHAT, "IMIncentiveShareTaskServiceImpl handleColdStart data is null");
            C1855880yHn c1855880yHnLJ = C1855070yGU.LIZIZ.storage().LJ();
            if (c1855880yHnLJ == null) {
                c1855880yHnLJ = new C1855880yHn(-1, 0L, null);
            }
            this.LIZ = c1855880yHnLJ;
        }
    }
}
