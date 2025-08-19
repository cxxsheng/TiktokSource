package com.ss.android.ugc.aweme.homepage.edit;

import X.C1918630zv0;
import X.C1BOO;
import X.C1BTG;
import X.C2208461BOv;
import X.C450101iK;
import X.C450201iL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.experiment.EditPanelAdaptLargeFontExp;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;

/* loaded from: classes42.dex */
public final class HomepageTabEditServiceImpl implements IHomepageTabEditService {
    public static volatile HomepageTabEditServiceImpl LIZJ;
    public final String LIZ = "IHomepageTabEditService";
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static HomepageTabEditServiceImpl LJII() {
        if (LIZJ == null) {
            synchronized (HomepageTabEditServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new HomepageTabEditServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final void LIZ() {
        this.LIZIZ.set(true);
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final boolean LIZJ() {
        return this.LIZIZ.get();
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final boolean LIZIZ() {
        C1918630zv0 c1918630zv0LIZLLL;
        Long lLIZIZ;
        C1BOO c1boo = C2208461BOv.LIZIZ;
        if (c1boo != null && (c1918630zv0LIZLLL = c1boo.LIZLLL()) != null && (lLIZIZ = c1918630zv0LIZLLL.LIZIZ()) != null && lLIZIZ.longValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final void LJ() {
        Integer numLIZ;
        C450201iL c450201iLLIZ = C450101iK.LIZ();
        if (c450201iLLIZ != null && (numLIZ = c450201iLLIZ.LIZ()) != null && numLIZ.intValue() > 0) {
            this.LIZIZ.set(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final boolean LJI() {
        C1918630zv0 c1918630zv0LIZLLL;
        Long lLIZLLL;
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        C1BOO c1boo = C2208461BOv.LIZIZ;
        if (c1boo != null && (c1918630zv0LIZLLL = c1boo.LIZLLL()) != null && (lLIZLLL = c1918630zv0LIZLLL.LIZLLL()) != null && lLIZLLL.longValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final boolean LJFF() {
        long jLongValue;
        boolean z;
        C1918630zv0 c1918630zv0LIZLLL;
        Long lLJFF;
        C1BOO c1boo = C2208461BOv.LIZIZ;
        if (c1boo != null && (c1918630zv0LIZLLL = c1boo.LIZLLL()) != null && (lLJFF = c1918630zv0LIZLLL.LJFF()) != null) {
            jLongValue = lLJFF.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue == 1) {
            z = true;
        } else {
            z = false;
        }
        if (LJI() && z) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.edit.IHomepageTabEditService
    public final Pair<Integer, String> LIZLLL() {
        if (!AccountProxyService.userService().isLogin()) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this.LIZ);
            sb.append("]not login");
            c1btg.LJIIIIZZ("TabEdit", StringBuilderCache.release(sb));
            return TuplesKt.to(2, "not login.");
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ.isElderModeEnable()) {
            C1BTG c1btg2 = C1BTG.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(this.LIZ);
            sb2.append("]is elder mode");
            c1btg2.LJIIIIZZ("TabEdit", StringBuilderCache.release(sb2));
            return TuplesKt.to(4, "is in elder mode.");
        }
        if (iLargeFontModeServiceLIZ.isLargeFontMode() && !EditPanelAdaptLargeFontExp.LIZ()) {
            C1BTG c1btg3 = C1BTG.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('[');
            sb3.append(this.LIZ);
            sb3.append("]is large font mode");
            c1btg3.LJIIIIZZ("TabEdit", StringBuilderCache.release(sb3));
            return TuplesKt.to(5, "is in large font mode.");
        }
        C1BTG c1btg4 = C1BTG.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append('[');
        sb4.append(this.LIZ);
        sb4.append("] success");
        c1btg4.LIZLLL("TabEdit", StringBuilderCache.release(sb4));
        return TuplesKt.to(0, "success");
    }
}
