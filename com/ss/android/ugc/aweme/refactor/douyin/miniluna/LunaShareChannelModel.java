package com.ss.android.ugc.aweme.refactor.douyin.miniluna;

import X.C1085200eEl;
import X.C1088200eJb;
import X.C1HEQ;
import X.InterfaceC1081140e8D;
import X.InterfaceC1088230eJe;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LunaShareChannelModel extends ShareChannelModel {
    public final InterfaceC1088230eJe u;
    public final InterfaceC1081140e8D v;
    public final int w;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.v;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return LunaShareItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.w;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        return new C1085200eEl(this.u.LJI());
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        C1HEQ c1heqLIZLLL;
        ShareChannelModel shareChannelModelLIZIZ = this.u.LIZIZ();
        if (shareChannelModelLIZIZ == null || (c1heqLIZLLL = shareChannelModelLIZIZ.LIZLLL()) == null) {
            return getIcon();
        }
        return c1heqLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJ() {
        C1HEQ c1heqLJIJ;
        ShareChannelModel shareChannelModelLIZIZ = this.u.LIZIZ();
        if (shareChannelModelLIZIZ == null || (c1heqLJIJ = shareChannelModelLIZIZ.LJIJ()) == null) {
            return getIcon();
        }
        return c1heqLJIJ;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJI() {
        C1HEQ c1heqLJIJI;
        ShareChannelModel shareChannelModelLIZIZ = this.u.LIZIZ();
        if (shareChannelModelLIZIZ == null || (c1heqLJIJI = shareChannelModelLIZIZ.LJIJI()) == null) {
            return getIcon();
        }
        return c1heqLJIJI;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        C1HEQ c1heqLJIJJ;
        ShareChannelModel shareChannelModelLIZIZ = this.u.LIZIZ();
        if (shareChannelModelLIZIZ == null || (c1heqLJIJJ = shareChannelModelLIZIZ.LJIJJ()) == null) {
            return LIZLLL();
        }
        return c1heqLJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJI() {
        C1HEQ c1heqLJJI;
        ShareChannelModel shareChannelModelLIZIZ = this.u.LIZIZ();
        if (shareChannelModelLIZIZ == null || (c1heqLJJI = shareChannelModelLIZIZ.LJJI()) == null) {
            return getIcon();
        }
        return c1heqLJJI;
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        boolean z;
        Object objCreateFailure;
        C1HEQ icon;
        ShareChannelModel shareChannelModelLIZIZ = this.u.LIZIZ();
        if (shareChannelModelLIZIZ == null || (icon = shareChannelModelLIZIZ.getIcon()) == null) {
            C1088200eJb c1088200eJbLJII = this.u.LJII();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("luna_share_");
            sb.append(LJIJJLI());
            String strRelease = StringBuilderCache.release(sb);
            boolean z2 = true;
            if (c1088200eJbLJII.LIZJ != null && c1088200eJbLJII.LIZLLL != null) {
                z = true;
            } else {
                z = false;
            }
            if (c1088200eJbLJII.LIZIZ != null) {
                z2 = false;
            }
            try {
                if (z2) {
                    if (!z) {
                        int i = c1088200eJbLJII.LIZ;
                        objCreateFailure = new C1HEQ(strRelease, i, i);
                    } else {
                        int i2 = c1088200eJbLJII.LIZ;
                        Integer num = c1088200eJbLJII.LIZJ;
                        Intrinsics.checkNotNull(num);
                        objCreateFailure = new C1HEQ(strRelease, i2, num.intValue(), c1088200eJbLJII.LIZLLL.intValue());
                    }
                } else if (!z) {
                    int i3 = c1088200eJbLJII.LIZ;
                    Integer num2 = c1088200eJbLJII.LIZIZ;
                    Intrinsics.checkNotNull(num2);
                    objCreateFailure = new C1HEQ(strRelease, i3, num2.intValue());
                } else {
                    int i4 = c1088200eJbLJII.LIZ;
                    objCreateFailure = new C1HEQ(strRelease, i4, i4);
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.re.dou.min4.lun12", "bushpanicmod", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C1HEQ c1heq = (C1HEQ) objCreateFailure;
            if (c1heq == null) {
                int i5 = c1088200eJbLJII.LIZ;
                return new C1HEQ(strRelease, i5, i5);
            }
            return c1heq;
        }
        return icon;
    }

    public LunaShareChannelModel(InterfaceC1088230eJe channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.u = channel;
        this.v = channel.LJFF();
        this.w = 3;
        this.o = channel.LIZ().getKey();
    }
}
