package kotlin.jvm.internal;

import X.C12X8;
import X.C2196101AqT;
import X.C2196381Aqv;
import X.C2196401Aqx;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.miniluna.route.MusicStreamDiversionDialogRouteAction;
import com.ss.android.ugc.aweme.music.fullsong.service.GuideUserLunaV2ExportServiceImpl;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes42.dex */
public class ALambdaS4S2700000_46 extends Lambda implements Function2 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S2700000_46 aLambdaS4S2700000_46, Object obj, Object obj2) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C2196101AqT c2196101AqT = (C2196101AqT) obj2;
        if (c2196101AqT == null || (str = c2196101AqT.LIZ) == null) {
            str = aLambdaS4S2700000_46.s0;
        }
        ((MusicStreamDiversionDialogRouteAction) aLambdaS4S2700000_46.l8).navigate2Luna(str, aLambdaS4S2700000_46.s1, (C12X8) aLambdaS4S2700000_46.l7, (Integer) aLambdaS4S2700000_46.l2, (Long) aLambdaS4S2700000_46.l3, (C2196381Aqv) aLambdaS4S2700000_46.l5, (C2196401Aqx) aLambdaS4S2700000_46.l6, (HashMap) aLambdaS4S2700000_46.l4, zBooleanValue, c2196101AqT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S2700000_46 aLambdaS4S2700000_46, Object obj, Object obj2) {
        GuideUserLunaV2ExportServiceImpl guideUserLunaV2ExportServiceImpl = (GuideUserLunaV2ExportServiceImpl) aLambdaS4S2700000_46.l8;
        String str = aLambdaS4S2700000_46.s0;
        String str2 = aLambdaS4S2700000_46.s1;
        GuideUseLunaScene guideUseLunaScene = (GuideUseLunaScene) aLambdaS4S2700000_46.l2;
        Integer num = (Integer) aLambdaS4S2700000_46.l4;
        Long l = (Long) aLambdaS4S2700000_46.l5;
        C2196381Aqv c2196381Aqv = (C2196381Aqv) aLambdaS4S2700000_46.l6;
        C2196401Aqx c2196401Aqx = (C2196401Aqx) aLambdaS4S2700000_46.l7;
        HashMap map = (HashMap) aLambdaS4S2700000_46.l3;
        guideUserLunaV2ExportServiceImpl.getClass();
        GuideUserLunaV2ExportServiceImpl.LIZLLL(str, str2, guideUseLunaScene, num, l, c2196381Aqv, c2196401Aqx, map, ((Boolean) obj).booleanValue(), (C2196101AqT) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS4S2700000_46 aLambdaS4S2700000_46, Object obj, Object obj2) {
        GuideUserLunaV2ExportServiceImpl guideUserLunaV2ExportServiceImpl = (GuideUserLunaV2ExportServiceImpl) aLambdaS4S2700000_46.l8;
        String str = aLambdaS4S2700000_46.s0;
        String str2 = aLambdaS4S2700000_46.s1;
        GuideUseLunaScene guideUseLunaScene = (GuideUseLunaScene) aLambdaS4S2700000_46.l2;
        Integer num = (Integer) aLambdaS4S2700000_46.l4;
        Long l = (Long) aLambdaS4S2700000_46.l5;
        C2196381Aqv c2196381Aqv = (C2196381Aqv) aLambdaS4S2700000_46.l6;
        C2196401Aqx c2196401Aqx = (C2196401Aqx) aLambdaS4S2700000_46.l7;
        HashMap map = (HashMap) aLambdaS4S2700000_46.l3;
        guideUserLunaV2ExportServiceImpl.getClass();
        GuideUserLunaV2ExportServiceImpl.LIZLLL(str, str2, guideUseLunaScene, num, l, c2196381Aqv, c2196401Aqx, map, ((Boolean) obj).booleanValue(), (C2196101AqT) obj2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S2700000_46(GuideUserLunaV2ExportServiceImpl guideUserLunaV2ExportServiceImpl, GuideUserLunaV2ExportServiceImpl guideUserLunaV2ExportServiceImpl2, String str, String str2, GuideUseLunaScene guideUseLunaScene, Integer num, Long l, C2196381Aqv c2196381Aqv, C2196401Aqx c2196401Aqx, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.l8 = guideUserLunaV2ExportServiceImpl;
        this.s0 = guideUserLunaV2ExportServiceImpl2;
        this.s1 = str;
        this.l2 = str2;
        this.l4 = guideUseLunaScene;
        this.l5 = num;
        this.l6 = l;
        this.l7 = c2196381Aqv;
        this.l3 = c2196401Aqx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S2700000_46(String str, String str2, MusicStreamDiversionDialogRouteAction musicStreamDiversionDialogRouteAction, String str3, C12X8 c12x8, Integer num, Long l, C2196381Aqv c2196381Aqv, C2196401Aqx c2196401Aqx, HashMap<String, String> map) {
        super(2);
        this.$t = map;
        this.s0 = str;
        this.l8 = str2;
        this.s1 = musicStreamDiversionDialogRouteAction;
        this.l7 = str3;
        this.l2 = c12x8;
        this.l3 = num;
        this.l5 = l;
        this.l6 = c2196381Aqv;
        this.l4 = c2196401Aqx;
    }
}
