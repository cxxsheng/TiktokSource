package com.bytedance.bdp.app.miniapp.render.renderer.webview;

import X.C0IVJ;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.ttm.player.MediaPlayer;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TTWebViewConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(158));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(151));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(157));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(146));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(150));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(149));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(148));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(156));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(153));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(155));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(BalanceExecutionNormalLow.ID));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(159));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(154));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(152));
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy((TTWebViewConfig$useMetaComponentsAB$2) new Function0<Boolean>() { // from class: com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewConfig$useMetaComponentsAB$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_meta_hot_reload_ab");
            boolean zOptBoolean = false;
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("enable", false);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LJII.getValue()).booleanValue();
    }

    public static C0IVJ LIZIZ() {
        return (C0IVJ) LJIILJJIL.getValue();
    }

    public static JSONObject LIZLLL() {
        return (JSONObject) LIZ.getValue();
    }

    public static int LIZJ(int i) {
        if (i != 1) {
            if (i != 2) {
                return LIZIZ().LIZJ;
            }
            return ((C0IVJ) LJIILIIL.getValue()).LIZJ;
        }
        return LIZIZ().LIZJ;
    }

    public static String LJ(Set components) {
        Object next;
        Intrinsics.checkNotNullParameter(components, "components");
        Iterator it = ((Set) LJIIIZ.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (components.contains(next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (String) next;
    }
}
