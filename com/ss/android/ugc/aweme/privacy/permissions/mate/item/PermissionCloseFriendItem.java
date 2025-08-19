package com.ss.android.ugc.aweme.privacy.permissions.mate.item;

import X.C194921117s;
import X.C2255911DBi;
import X.C2255951DBm;
import X.C2255961DBn;
import X.C2255971DBo;
import X.C2255991DBq;
import X.C2256001DBr;
import X.C2256041DBv;
import X.C382220Erx;
import X.C382230Ery;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.privacy.experminent.MatePermissionPanelSettings;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PermissionCloseFriendItem extends BaseMatePermissionItemRegistry {
    public PermissionCloseFriendItem() {
        super(new C2255911DBi("close_friend"));
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissions.mate.item.BaseMatePermissionItemRegistry
    public final Integer LJFF() {
        return Integer.valueOf(CloseFriendsDataService.INSTANCE.getMyCfCount());
    }

    @Override // X.InterfaceC2256051DBw
    public final C2256001DBr LIZJ() {
        C2255961DBn c2255961DBn = new C2255961DBn();
        c2255961DBn.LIZ = "密友";
        c2255961DBn.LIZ(C2256041DBv.LIZ);
        c2255961DBn.LJFF = new C2255971DBo(R.drawable.__res_0x7f082fa2, R.color.white, R.drawable.__res_0x7f084e54);
        LJI(c2255961DBn);
        return new C2256001DBr(c2255961DBn, MatePermissionPanelSettings.LIZ().LIZIZ());
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissions.mate.item.BaseMatePermissionItemRegistry
    public final void LIZLLL(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C382220Erx c382220ErxLIZ = C382230Ery.LIZ(new ALambdaS922S0100000_38(lifecycleOwner, 637));
        C194921117s c194921117s = C194921117s.LIZIZ;
        if (c194921117s.isExperimentOn()) {
            CloseFriendsDataService.INSTANCE.LIZJ(c382220ErxLIZ, new ALambdaS932S0100000_48(this, 366));
        }
        if (c194921117s.isExperimentOn()) {
            setSubtitleClickListener(new ALambdaS922S0100000_38(this, 636));
        }
    }

    public final void LJI(C2255961DBn c2255961DBn) {
        String strLIZJ;
        String strLIZJ2;
        String strLIZLLL;
        if (!C194921117s.LIZIZ.isExperimentOn()) {
            return;
        }
        C2255951DBm c2255951DBmLIZIZ = MatePermissionPanelSettings.LIZ().LIZIZ();
        c2255961DBn.LIZJ = true;
        int myCfCount = CloseFriendsDataService.INSTANCE.getMyCfCount();
        if (myCfCount == 0) {
            if (c2255951DBmLIZIZ == null || (strLIZLLL = c2255951DBmLIZIZ.LIZLLL()) == null) {
                strLIZLLL = "";
            }
            if (strLIZLLL.length() == 0) {
                strLIZLLL = "暂无密友，去添加";
            }
            c2255961DBn.LIZIZ = strLIZLLL;
            return;
        }
        String strRelease = null;
        if (c2255951DBmLIZIZ != null && (strLIZJ = c2255951DBmLIZIZ.LIZJ()) != null && strLIZJ.length() != 0) {
            if (c2255951DBmLIZIZ != null && (strLIZJ2 = c2255951DBmLIZIZ.LIZJ()) != null) {
                strRelease = C2255991DBq.LIZ(strLIZJ2, String.valueOf(myCfCount));
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(myCfCount);
            sb.append(" 人可见");
            strRelease = StringBuilderCache.release(sb);
        }
        c2255961DBn.LIZIZ = strRelease;
    }
}
