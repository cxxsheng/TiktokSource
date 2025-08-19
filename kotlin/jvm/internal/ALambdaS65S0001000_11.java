package kotlin.jvm.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppStartUpABHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.view.webcore.WebPageCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS65S0001000_11 extends Lambda implements Function0 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS65S0001000_11 aLambdaS65S0001000_11) {
        MiniAppStartUpABHelper.INSTANCE.getClass();
        KVUtil.getSharedPreferences((Context) MiniAppStartUpABHelper.LIZJ.getValue(), "oat_verify_sp").edit().putInt("count", aLambdaS65S0001000_11.i0).apply();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS65S0001000_11 aLambdaS65S0001000_11) {
        SharedPreferences sharedPreferences = KVUtil.getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "settings_config");
        if (sharedPreferences.getInt("need_update_setting", 0) != aLambdaS65S0001000_11.i0) {
            sharedPreferences.edit().putInt("need_update_setting", aLambdaS65S0001000_11.i0).apply();
            MiniAppSettingsHelper.updateSettings("meta_update_settings", true, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS65S0001000_11 aLambdaS65S0001000_11) {
        WebPageCache webPageCache = WebPageCache.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#enablePendingPreloadWebPage webId:");
        sb.append(aLambdaS65S0001000_11.i0);
        sb.append(" timeout 20s disablePendingPreloadWebPage");
        webPageCache.logInfo(StringBuilderCache.release(sb), null);
        WebPageCache.disablePendingPreloadWebPage(aLambdaS65S0001000_11.i0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0001000_11(int i, int i2) {
        super(0);
        this.$t = i2;
        this.i0 = i;
    }
}
