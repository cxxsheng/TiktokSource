package com.ss.android.ugc.aweme.familiar.notice.service;

import X.C1023880cdr;
import X.C1024850cfQ;
import X.C1024870cfS;
import X.C205105157k;
import X.C2200651Axo;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import com.ss.android.ugc.aweme.familiar.notice.FTDShowResult;
import com.ss.android.ugc.aweme.familiar.notice.FamiliarAvatarType;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FamiliarDotServiceListener implements FTDListener {
    public static volatile FamiliarDotServiceListener LIZ;

    public static FamiliarDotServiceListener LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarDotServiceListener.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarDotServiceListener();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    @Deprecated(message = "后续迁移至朋友页生命周期")
    public final void o1() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void q1() {
        NoticeManager.LIZ("FamiliarDotServiceListener_onFamiliarDotHide", 53);
        FamiliarDotServiceImpl.a.LJIIJJI(null);
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void n1(C1024870cfS info) {
        String str;
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LIZ != FamiliarDotType.TRUE_DOT_UNREAD) {
            return;
        }
        C1024850cfQ c1024850cfQ = info.LIZLLL;
        if (c1024850cfQ != null) {
            str = c1024850cfQ.LIZIZ;
        } else {
            str = null;
        }
        if (info.LIZIZ.contains(FTDShowResult.AVATAR_SUCCESS) && str != null && str.length() != 0) {
            FamiliarDotServiceImpl.a.getClass();
            FamiliarDotServiceImpl.d.remove(str);
            FamiliarDotServiceImpl.d.add(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void p1(C1024870cfS c1024870cfS) {
        C1024850cfQ c1024850cfQ;
        String str;
        FamiliarDotType familiarDotType = null;
        if (c1024870cfS != null) {
            familiarDotType = c1024870cfS.LIZ;
        }
        if (familiarDotType == FamiliarDotType.TRUE_DOT_UNREAD && (c1024850cfQ = c1024870cfS.LIZLLL) != null && (str = c1024850cfQ.LIZIZ) != null && str.length() != 0) {
            FamiliarDotServiceImpl familiarDotServiceImpl = FamiliarDotServiceImpl.a;
            familiarDotServiceImpl.getClass();
            FamiliarDotServiceImpl.d.remove(str);
            familiarDotServiceImpl.getClass();
            FamiliarDotServiceImpl.d.add(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void m1(int i, String source) {
        C205105157k c205105157kLIZIZ;
        List<C2200651Axo> listLIZJ;
        Intrinsics.checkNotNullParameter(source, "source");
        if (C1023880cdr.LIZ() && i == 53 && (c205105157kLIZIZ = NoticeManager.LIZIZ(53)) != null && (listLIZJ = c205105157kLIZIZ.LIZJ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZJ) {
                if (((C2200651Axo) obj).LIZLLL() == FamiliarAvatarType.TYPE_UNREAD_AVATAR.getValue()) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                FamiliarDotServiceImpl familiarDotServiceImpl = FamiliarDotServiceImpl.a;
                ArrayList arrayList2 = new ArrayList();
                familiarDotServiceImpl.getClass();
                FamiliarDotServiceImpl.d = arrayList2;
            }
        }
    }
}
