package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes48.dex */
public class ALambdaS45S1101000_51 extends Lambda implements Function2 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S1101000_51 aLambdaS45S1101000_51, Object obj, Object obj2) {
        IMergeMiniGameService service = (IMergeMiniGameService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        service.preloadMiniApp(aLambdaS45S1101000_51.s0, aLambdaS45S1101000_51.i2, (Map) aLambdaS45S1101000_51.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S1101000_51 aLambdaS45S1101000_51, Object obj, Object obj2) {
        IMiniAppNewService service = (IMiniAppNewService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        service.preloadMiniApp(aLambdaS45S1101000_51.s0, aLambdaS45S1101000_51.i2, (Map) aLambdaS45S1101000_51.l1);
        BdpLogger.i("MiniAppServiceWrapper", "Preload by async complete");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS45S1101000_51(String str, String str2, int i, Map<String, String> map) {
        super(2);
        this.$t = map;
        this.s0 = str;
        this.i2 = str2;
        this.l1 = i;
    }
}
