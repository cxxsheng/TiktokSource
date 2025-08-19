package com.ss.android.ugc.aweme.privacy.permissions.mate.item;

import X.AnonymousClass1164;
import X.C118W;
import X.C1DCZ;
import X.C2255911DBi;
import X.C2255951DBm;
import X.C2255961DBn;
import X.C2255971DBo;
import X.C2255991DBq;
import X.C2256001DBr;
import X.C2256041DBv;
import X.C3301019s;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.privacy.experminent.MatePermissionPanelSettings;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PermissionMateItem extends BaseMatePermissionItemRegistry {
    public PermissionMateItem() {
        super(new C2255911DBi("mate"));
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissions.mate.item.BaseMatePermissionItemRegistry
    public final Integer LJFF() {
        return (Integer) C1DCZ.LIZIZ.LIZLLL().LJ("permission_panel").value();
    }

    @Override // X.InterfaceC2256051DBw
    public final C2256001DBr LIZJ() {
        C2255951DBm c2255951DBmLIZJ;
        C2255961DBn c2255961DBn = new C2255961DBn();
        c2255961DBn.LIZ = "朋友";
        c2255961DBn.LIZ(C2256041DBv.LIZ);
        c2255961DBn.LJFF = new C2255971DBo(R.drawable.__res_0x7f082fc7, R.color.white, R.drawable.__res_0x7f084e55);
        LJI(c2255961DBn);
        if (this.LIZJ.LJII) {
            c2255951DBmLIZJ = MatePermissionPanelSettings.LIZ().LIZLLL();
        } else {
            c2255951DBmLIZJ = MatePermissionPanelSettings.LIZ().LIZJ();
        }
        return new C2256001DBr(c2255961DBn, c2255951DBmLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissions.mate.item.BaseMatePermissionItemRegistry
    public final void LIZLLL(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1DCZ.LIZIZ.LIZLLL().LJ("permission_panel").LIZ(lifecycleOwner, new ALambdaS932S0100000_48(this, 368));
        setSubtitleClickListener(new ALambdaS922S0100000_38(this, 638));
    }

    public final void LJI(C2255961DBn c2255961DBn) {
        C2255951DBm c2255951DBmLIZJ;
        boolean z;
        String strLIZJ;
        String strLIZJ2;
        String strLIZLLL;
        String strLJFF;
        String strLJ;
        if (this.LIZJ.LJII) {
            c2255951DBmLIZJ = MatePermissionPanelSettings.LIZ().LIZLLL();
        } else {
            c2255951DBmLIZJ = MatePermissionPanelSettings.LIZ().LIZJ();
        }
        c2255961DBn.LIZJ = true;
        Integer numLJFF = LJFF();
        if (this.LIZJ.LJIIIZ && C118W.LIZIZ.LJFF() && C3301019s.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        String strRelease = "";
        if (z) {
            if (AnonymousClass1164.LIZIZ.LJIILJJIL()) {
                if (c2255951DBmLIZJ != null && (strLJ = c2255951DBmLIZJ.LJ()) != null) {
                    strRelease = strLJ;
                }
                if (strRelease.length() == 0) {
                    strRelease = BrandService.INSTANCE.getString("设置谁可以看我的{social_brand}");
                }
            } else {
                if (c2255951DBmLIZJ != null && (strLJFF = c2255951DBmLIZJ.LJFF()) != null) {
                    strRelease = strLJFF;
                }
                if (strRelease.length() == 0) {
                    strRelease = "已设置为仅朋友可见";
                }
            }
        } else if (numLJFF != null && numLJFF.intValue() == 0) {
            if (c2255951DBmLIZJ != null && (strLIZLLL = c2255951DBmLIZJ.LIZLLL()) != null) {
                strRelease = strLIZLLL;
            }
            if (strRelease.length() == 0) {
                strRelease = "暂无朋友，去添加";
            }
        } else {
            strRelease = null;
            if (c2255951DBmLIZJ != null && (strLIZJ = c2255951DBmLIZJ.LIZJ()) != null && strLIZJ.length() != 0) {
                if (c2255951DBmLIZJ != null && (strLIZJ2 = c2255951DBmLIZJ.LIZJ()) != null) {
                    strRelease = C2255991DBq.LIZ(strLIZJ2, String.valueOf(numLJFF));
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(numLJFF);
                sb.append(" 人可见");
                strRelease = StringBuilderCache.release(sb);
            }
        }
        c2255961DBn.LIZIZ = strRelease;
    }
}
