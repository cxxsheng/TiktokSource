package com.ss.android.ugc.aweme.socialnotice.quick.vm;

import X.C0LRA;
import X.C0MCT;
import X.C20277214Fr;
import X.C205133158m;
import X.C205160159n;
import X.C2241141Cgv;
import X.C2241431ChO;
import X.C303300zk;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS28S0001000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes44.dex */
public final class NoticeUnreadBubbleVM extends BaseNoticeVM<C0MCT> {
    public final boolean e = C205160159n.LIZIZ();
    public boolean f;
    public int g;
    public int h;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final C0LRA dl1() {
        return new C0MCT(0, false);
    }

    public final void fl1() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new NoticeUnreadBubbleVM$delayHideBubble$1(this, null), 3, null);
    }

    public final int gl1() {
        int iLJ = C2241431ChO.LJ(this.c);
        if (this.e) {
            if ((!C205133158m.LIZ() || C2241431ChO.LIZ(this.c) != 7) && C2241431ChO.LIZ(this.c) != 65) {
                return NoticeConstantsHelper.LJII();
            }
        } else {
            if (C2241431ChO.LIZ(this.c) == 3) {
                return NoticeConstantsHelper.LJFF();
            }
            if (C2241431ChO.LIZ(this.c) == 6) {
                Lazy lazy = NoticeConstantsHelper.LIZ;
                return 520;
            }
        }
        return iLJ;
    }

    public final void hl1() {
        if (!this.f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bubble fail: canShowBubImmediately:");
            sb.append(this.f);
            C20277214Fr.LIZ(StringBuilderCache.release(sb));
            return;
        }
        int[] iArr = {gl1()};
        Lazy lazy = NoticeManager.LIZ;
        int iLJI = NoticeManager.LJI(iArr);
        if (iLJI <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bubble fail: unreadCount:");
            sb2.append(iLJI);
            C20277214Fr.LIZ(StringBuilderCache.release(sb2));
            return;
        }
        if (this.h >= iLJI) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("bubble fail: lastUnreadMsgCount:");
            sb3.append(this.h);
            sb3.append(" unreadCount:");
            sb3.append(iLJI);
            C20277214Fr.LIZ(StringBuilderCache.release(sb3));
            return;
        }
        this.h = iLJI;
        if (C205160159n.LIZJ() && this.g >= C303300zk.LIZ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("bubble fail: high fans expand limit ");
            sb4.append(this.g);
            C20277214Fr.LIZ(StringBuilderCache.release(sb4));
            return;
        }
        setState(new ALambdaS28S0001000_13(iLJI, 7));
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM
    public final void el1(QContext qContext, C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new NoticeUnreadBubbleVM$start$1(this, null), 3, null);
    }
}
