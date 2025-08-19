package kotlin.jvm.internal;

import X.C151N;
import X.C151T;
import X.C151U;
import X.C151V;
import X.C204946151h;
import android.text.TextUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDogRainDialogUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ALambdaS79S2100000_41 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS79S2100000_41 aLambdaS79S2100000_41) {
        return ((IMSdkContext) aLambdaS79S2100000_41.l2).LJIIIZ().LJIILLIIL().get(aLambdaS79S2100000_41.s1, aLambdaS79S2100000_41.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS79S2100000_41 aLambdaS79S2100000_41) {
        String str = aLambdaS79S2100000_41.s1;
        if (str != null && str.hashCode() == -892246040 && str.equals("teen_mode")) {
            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
            if (!luckyDogApiConfigManager.isTeenMode() && !luckyDogApiConfigManager.isBasicMode()) {
                C151U c151u = C151N.LIZ;
                if (C204946151h.LIZJ()) {
                    ((C151U) aLambdaS79S2100000_41.l2).LJJIII("data");
                } else {
                    ((C151U) aLambdaS79S2100000_41.l2).LJIIL();
                }
            } else {
                ((C151U) aLambdaS79S2100000_41.l2).LIZJ = new JSONObject();
                ((C151U) aLambdaS79S2100000_41.l2).LJIIIZ.set(false);
                LuckyDogLogger.i(((C151U) aLambdaS79S2100000_41.l2).LJIJJLI, "is teen mode or basic mode, return");
                return null;
            }
        }
        ((C151U) aLambdaS79S2100000_41.l2).LJJIFFI(aLambdaS79S2100000_41.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS79S2100000_41 aLambdaS79S2100000_41) {
        String str = aLambdaS79S2100000_41.s1;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -892246040) {
                if (iHashCode != 36377184) {
                    if (iHashCode == 103149417 && str.equals("login")) {
                        ((C151V) aLambdaS79S2100000_41.l2).LJIIL();
                    }
                } else if (str.equals("time_jump")) {
                    C151V c151v = (C151V) aLambdaS79S2100000_41.l2;
                    if (c151v.LJII) {
                        c151v.LJIIIZ.set(false);
                        return null;
                    }
                }
            } else if (str.equals("teen_mode")) {
                LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                if (!luckyDogApiConfigManager.isTeenMode() && !luckyDogApiConfigManager.isBasicMode()) {
                    C151U c151u = C151N.LIZ;
                    ((C151V) aLambdaS79S2100000_41.l2).LJIIL();
                } else {
                    ((C151V) aLambdaS79S2100000_41.l2).LIZJ = new JSONObject();
                    ((C151V) aLambdaS79S2100000_41.l2).LJIIIZ.set(false);
                    LuckyDogRainDialogUtils.INSTANCE.clearData();
                    LuckyDogLogger.i(((C151V) aLambdaS79S2100000_41.l2).LJIJJLI, "is teen mode or basic mode, return");
                    return null;
                }
            }
        }
        ((C151V) aLambdaS79S2100000_41.l2).LJJIFFI(aLambdaS79S2100000_41.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS79S2100000_41 aLambdaS79S2100000_41) {
        String str = aLambdaS79S2100000_41.s1;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -892246040) {
                if (iHashCode == 103149417 && str.equals("login")) {
                    ((C151T) aLambdaS79S2100000_41.l2).LJIIL();
                }
            } else if (str.equals("teen_mode")) {
                LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                if (!luckyDogApiConfigManager.isTeenMode() && !luckyDogApiConfigManager.isBasicMode()) {
                    C151U c151u = C151N.LIZ;
                    ((C151T) aLambdaS79S2100000_41.l2).LJIIL();
                } else {
                    ((C151T) aLambdaS79S2100000_41.l2).LIZJ = new JSONObject();
                    ((C151T) aLambdaS79S2100000_41.l2).LJIIIZ.set(false);
                    LuckyDogRainDialogUtils.INSTANCE.clearData();
                    LuckyDogLogger.i(((C151T) aLambdaS79S2100000_41.l2).LJIJI, "is teen mode or basic mode, return");
                    return null;
                }
            }
        }
        C151T c151t = (C151T) aLambdaS79S2100000_41.l2;
        String str2 = aLambdaS79S2100000_41.s1;
        c151t.getClass();
        boolean pref = SharePrefHelper.getInstance().getPref("enable_dynamic_setting_request_fix", Boolean.FALSE);
        LuckyDogApiConfigManager luckyDogApiConfigManager2 = LuckyDogApiConfigManager.INSTANCE;
        boolean zIsLogin = luckyDogApiConfigManager2.isLogin();
        String str3 = c151t.LJIJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status change hasLogin:");
        sb.append(c151t.LJIJJLI);
        sb.append("isLogin: ");
        sb.append(zIsLogin);
        sb.append("enableFix:");
        sb.append(pref);
        LuckyDogLogger.i(str3, StringBuilderCache.release(sb));
        int appId = luckyDogApiConfigManager2.getAppId();
        if (TextUtils.equals(str2, "login") && luckyDogApiConfigManager2.isLogin() == c151t.LJIJJLI.get() && ((appId == 13 || appId == 35) && pref)) {
            c151t.LJIIIZ.set(false);
            LuckyDogLogger.i(((C151T) aLambdaS79S2100000_41.l2).LJIJI, "login status not change" + aLambdaS79S2100000_41.s1);
        } else {
            ((C151T) aLambdaS79S2100000_41.l2).LJJIFFI(aLambdaS79S2100000_41.s0);
        }
        ((C151T) aLambdaS79S2100000_41.l2).LJIJJLI.set(luckyDogApiConfigManager2.isLogin());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S2100000_41(String str, C151V c151v, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = c151v;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S2100000_41(String str, C151U c151u, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = c151u;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S2100000_41(IMSdkContext iMSdkContext, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l2 = iMSdkContext;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS79S2100000_41(String str, C151T c151t, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = c151t;
        this.s1 = str2;
    }
}
