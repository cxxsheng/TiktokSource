package com.ss.android.ugc.aweme.familiar.utils;

import X.C1024100ceD;
import X.C1D50;
import X.C1D51;
import X.C1D52;
import X.C2254151D4o;
import X.C2254231D4w;
import X.C2254241D4x;
import X.C2254251D4y;
import X.C2254261D4z;
import X.InterfaceC1024860cfR;
import X.InterfaceC2254221D4v;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTPortraitExp;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes44.dex */
public final class FTPortraitBuildManager implements IAccountService.ILoginOrLogoutListener {
    public static final C2254151D4o a;
    public static final C2254261D4z b;
    public static final C1D51 c;
    public static final C1D50 d;
    public static final C2254231D4w e;
    public static final C2254241D4x f;
    public static final C2254251D4y g;
    public static final Lazy h;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "FTPortraitBuildManager";
    }

    public static List LJFF() {
        return (List) h.getValue();
    }

    public static int LJ() {
        if (f.LJIILJJIL()) {
            return 1;
        }
        if (g.LJIILJJIL()) {
            return 2;
        }
        if (e.LJIILJJIL()) {
            return 3;
        }
        return 0;
    }

    public static void LJII() {
        Iterator it = LJFF().iterator();
        while (it.hasNext()) {
            ((InterfaceC1024860cfR) it.next()).LIZLLL();
        }
    }

    public static int LIZ() {
        Integer intOrNull;
        int i = 0;
        for (String str : C1D52.LIZIZ(f.LIZIZ, C2254241D4x.LJIILL())) {
            if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 1) {
                break;
            }
            i++;
        }
        return i;
    }

    public static int LIZIZ() {
        Integer intOrNull;
        C2254151D4o c2254151D4o = a;
        c2254151D4o.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish_valid_vv_");
        sb.append(c2254151D4o.LJIILL());
        String strLJIILLIIL = c2254151D4o.LJIILLIIL(StringBuilderCache.release(sb));
        if (strLJIILLIIL != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLJIILLIIL)) != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public static int LIZJ() {
        Integer intOrNull;
        C2254151D4o c2254151D4o = a;
        c2254151D4o.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unread_completed_");
        sb.append(c2254151D4o.LJIILL());
        String strLJIILLIIL = c2254151D4o.LJIILLIIL(StringBuilderCache.release(sb));
        if (strLJIILLIIL != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLJIILLIIL)) != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public static int LIZLLL() {
        Integer intOrNull;
        int i = 0;
        for (String str : C1D52.LIZIZ(g.LIZIZ, C2254251D4y.LJIILL())) {
            if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 1) {
                break;
            }
            i++;
        }
        return i;
    }

    static {
        FTPortraitBuildManager fTPortraitBuildManager = new FTPortraitBuildManager();
        Keva keva = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ft_portrait_data_record", 1);
        Intrinsics.checkNotNullExpressionValue(keva, "keva");
        C2254151D4o c2254151D4o = new C2254151D4o(keva);
        a = c2254151D4o;
        b = new C2254261D4z(c2254151D4o);
        c = new C1D51(c2254151D4o);
        d = new C1D50(c2254151D4o);
        e = new C2254231D4w(c2254151D4o);
        f = new C2254241D4x(c2254151D4o, keva);
        g = new C2254251D4y(c2254151D4o, keva);
        h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS346S0000000_48.get$arr$(150));
        if (FTPortraitExp.LIZ()) {
            AccountService.LIZLLL().addLoginOrLogoutListener(fTPortraitBuildManager);
        }
    }

    public static boolean LJI() {
        List listLJFF = LJFF();
        boolean z = false;
        if (!(listLJFF instanceof Collection) || !listLJFF.isEmpty()) {
            Iterator it = listLJFF.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC1024860cfR interfaceC1024860cfR = (InterfaceC1024860cfR) it.next();
                if ((interfaceC1024860cfR instanceof InterfaceC2254221D4v) && ((InterfaceC2254221D4v) interfaceC1024860cfR).LJ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preload downgrade: ");
                    sb.append(interfaceC1024860cfR.getTag());
                    C1024100ceD.LIZ(StringBuilderCache.release(sb));
                    z = true;
                    break;
                }
            }
        }
        C1024100ceD.LIZ("isFTPreloadDowngrade = " + z);
        return z;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (z) {
            if (i == 1 || i == 2 || i == 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAccountChange type = ");
                sb.append(i);
                C1024100ceD.LIZ(StringBuilderCache.release(sb));
                Iterator it = LJFF().iterator();
                while (it.hasNext()) {
                    ((InterfaceC1024860cfR) it.next()).LIZ();
                }
            }
        }
    }
}
