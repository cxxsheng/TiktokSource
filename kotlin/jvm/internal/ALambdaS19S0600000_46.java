package kotlin.jvm.internal;

import X.C1BYW;
import X.C2196381Aqv;
import X.C2196401Aqx;
import X.C2209401BSl;
import X.C2210921BYh;
import X.InterfaceC1223740hqD;
import X.InterfaceC2210901BYf;
import X.InterfaceC983050ba0;
import android.os.Bundle;
import com.ss.android.ugc.aweme.apibean.CommentBarAnchor;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.social.MusicSocialExportServiceImpl;
import com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.tetris.page.manager.RouteManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS19S0600000_46 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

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

    public static final Object invoke$1(ALambdaS19S0600000_46 aLambdaS19S0600000_46) {
        return new C1BYW((MFPinTopComponent) aLambdaS19S0600000_46.l5, (InterfaceC2210901BYf) aLambdaS19S0600000_46.l4, (InterfaceC1223740hqD) aLambdaS19S0600000_46.l2, (C2210921BYh) aLambdaS19S0600000_46.l1, (Map) aLambdaS19S0600000_46.l0, (InterfaceC983050ba0) aLambdaS19S0600000_46.l3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S0600000_46 aLambdaS19S0600000_46) {
        Function0 function0 = (Function0) aLambdaS19S0600000_46.l1;
        if (function0 != null) {
            function0.invoke();
        }
        ((RouteManager) aLambdaS19S0600000_46.l5).LIZ.LIZ((C2209401BSl) aLambdaS19S0600000_46.l3, (C2209401BSl) aLambdaS19S0600000_46.l2, (C2209401BSl) aLambdaS19S0600000_46.l4, (Bundle) aLambdaS19S0600000_46.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S0600000_46 aLambdaS19S0600000_46) {
        String lunaSongId;
        String serverValue;
        Integer hitStrategy;
        MusicSocialExportServiceImpl musicSocialExportServiceImpl = (MusicSocialExportServiceImpl) aLambdaS19S0600000_46.l5;
        CommentBarAnchor commentBarAnchor = (CommentBarAnchor) aLambdaS19S0600000_46.l0;
        Long hitStrategyV2 = null;
        if (commentBarAnchor != null) {
            lunaSongId = commentBarAnchor.getLunaSongId();
        } else {
            lunaSongId = null;
        }
        CommentBarAnchor commentBarAnchor2 = (CommentBarAnchor) aLambdaS19S0600000_46.l0;
        if (commentBarAnchor2 == null || (serverValue = commentBarAnchor2.getMediaType()) == null) {
            serverValue = NetMediaType.TRACK.getServerValue();
        }
        GuideUseLunaScene guideUseLunaScene = (GuideUseLunaScene) aLambdaS19S0600000_46.l1;
        CommentBarAnchor commentBarAnchor3 = (CommentBarAnchor) aLambdaS19S0600000_46.l0;
        if (commentBarAnchor3 != null) {
            hitStrategy = commentBarAnchor3.getHitStrategy();
        } else {
            hitStrategy = null;
        }
        CommentBarAnchor commentBarAnchor4 = (CommentBarAnchor) aLambdaS19S0600000_46.l0;
        if (commentBarAnchor4 != null) {
            hitStrategyV2 = commentBarAnchor4.getHitStrategyV2();
        }
        C2196381Aqv c2196381Aqv = (C2196381Aqv) aLambdaS19S0600000_46.l3;
        C2196401Aqx c2196401Aqx = (C2196401Aqx) aLambdaS19S0600000_46.l4;
        HashMap map = (HashMap) aLambdaS19S0600000_46.l2;
        musicSocialExportServiceImpl.getClass();
        MusicSocialExportServiceImpl.LIZJ(lunaSongId, serverValue, guideUseLunaScene, hitStrategy, hitStrategyV2, c2196381Aqv, c2196401Aqx, map, false, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S0600000_46(MFPinTopComponent mFPinTopComponent, MFPinTopComponent mFPinTopComponent2, InterfaceC2210901BYf interfaceC2210901BYf, InterfaceC1223740hqD interfaceC1223740hqD, C2210921BYh c2210921BYh, Map<String, Object> map, InterfaceC983050ba0 interfaceC983050ba0) {
        super(0);
        this.$t = interfaceC983050ba0;
        this.l5 = mFPinTopComponent;
        this.l4 = mFPinTopComponent2;
        this.l2 = interfaceC2210901BYf;
        this.l1 = interfaceC1223740hqD;
        this.l0 = c2210921BYh;
        this.l3 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S0600000_46(MusicSocialExportServiceImpl musicSocialExportServiceImpl, MusicSocialExportServiceImpl musicSocialExportServiceImpl2, CommentBarAnchor commentBarAnchor, GuideUseLunaScene guideUseLunaScene, C2196381Aqv c2196381Aqv, C2196401Aqx c2196401Aqx, HashMap<String, String> map) {
        super(0);
        this.$t = map;
        this.l5 = musicSocialExportServiceImpl;
        this.l0 = musicSocialExportServiceImpl2;
        this.l1 = commentBarAnchor;
        this.l3 = guideUseLunaScene;
        this.l4 = c2196381Aqv;
        this.l2 = c2196401Aqx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS19S0600000_46(Function0 function0, Function0<Unit> function02, RouteManager routeManager, C2209401BSl c2209401BSl, C2209401BSl c2209401BSl2, C2209401BSl c2209401BSl3, Bundle bundle) {
        super(0);
        this.$t = bundle;
        this.l1 = function0;
        this.l5 = function02;
        this.l3 = routeManager;
        this.l2 = c2209401BSl;
        this.l4 = c2209401BSl2;
        this.l0 = c2209401BSl3;
    }
}
