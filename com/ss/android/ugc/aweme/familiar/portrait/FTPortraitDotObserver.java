package com.ss.android.ugc.aweme.familiar.portrait;

import X.C1024850cfQ;
import X.C1024870cfS;
import X.C2254151D4o;
import X.InterfaceC1024860cfR;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import com.ss.android.ugc.aweme.familiar.notice.FTDShowResult;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTPortraitExp;
import com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FTPortraitDotObserver implements FTDListener {
    public static volatile FTPortraitDotObserver LIZ;

    public static FTPortraitDotObserver LIZ() {
        if (LIZ == null) {
            synchronized (FTPortraitDotObserver.class) {
                if (LIZ == null) {
                    LIZ = new FTPortraitDotObserver();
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
    public final void p1(C1024870cfS c1024870cfS) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void q1() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void n1(C1024870cfS info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (!FTPortraitExp.LIZ()) {
            return;
        }
        if (info.LIZ()) {
            C2254151D4o c2254151D4o = FTPortraitBuildManager.a;
            int i = info.LIZJ;
            FamiliarDotType type = info.LIZ;
            Intrinsics.checkNotNullParameter(type, "type");
            Iterator it = FTPortraitBuildManager.LJFF().iterator();
            while (it.hasNext()) {
                ((InterfaceC1024860cfR) it.next()).LIZIZ(i, type);
            }
        }
        C1024850cfQ c1024850cfQ = info.LIZLLL;
        if (info.LIZIZ.contains(FTDShowResult.AVATAR_SUCCESS) && c1024850cfQ != null && c1024850cfQ.LIZIZ.length() > 0) {
            C2254151D4o c2254151D4o2 = FTPortraitBuildManager.a;
            Iterator it2 = FTPortraitBuildManager.LJFF().iterator();
            while (it2.hasNext()) {
                ((InterfaceC1024860cfR) it2.next()).LJFF(c1024850cfQ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void m1(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }
}
