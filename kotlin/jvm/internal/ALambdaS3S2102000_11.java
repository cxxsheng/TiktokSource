package kotlin.jvm.internal;

import X.C483300Iqb;
import com.byted.mgl.minigame.merge.interaction.runtime.TMIRuntime;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.JsErrorEventSender;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS3S2102000_11 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public int i4;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S2102000_11 aLambdaS3S2102000_11) {
        JsErrorEventSender.sendJSErrorEvent(((TMIRuntime) aLambdaS3S2102000_11.l2).mAppContext, aLambdaS3S2102000_11.s1, aLambdaS3S2102000_11.s0, aLambdaS3S2102000_11.i3, aLambdaS3S2102000_11.i4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S2102000_11 aLambdaS3S2102000_11) {
        JsErrorEventSender.sendJSErrorEvent(((TMGRuntime) aLambdaS3S2102000_11.l2).LJIIIZ, aLambdaS3S2102000_11.s1, aLambdaS3S2102000_11.s0, aLambdaS3S2102000_11.i3, aLambdaS3S2102000_11.i4, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S2102000_11 aLambdaS3S2102000_11) {
        String currentPagePath;
        MiniAppViewService miniAppViewService;
        AppbrandViewWindowRoot viewWindowRoot;
        BdpAppContext bdpAppContext = ((TMARuntime) aLambdaS3S2102000_11.l2).mAppContext;
        String str = aLambdaS3S2102000_11.s1;
        String str2 = aLambdaS3S2102000_11.s0;
        int i = aLambdaS3S2102000_11.i3;
        int i2 = aLambdaS3S2102000_11.i4;
        if (bdpAppContext == null || (miniAppViewService = (MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)) == null || (viewWindowRoot = miniAppViewService.getViewWindowRoot()) == null || (currentPagePath = viewWindowRoot.getCurrentPagePath()) == null) {
            currentPagePath = "";
        }
        JsErrorEventSender.sendJSErrorEvent(bdpAppContext, str, str2, i, i2, new JsErrorEventSender.ExtraParam(AppConfigParser.cutHtmlSuffix(currentPagePath), C483300Iqb.b.getLoadSoVersionCode()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2102000_11(TMIRuntime tMIRuntime, String str, String str2, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l2 = tMIRuntime;
        this.s1 = str;
        this.s0 = str2;
        this.i3 = i;
        this.i4 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2102000_11(TMARuntime tMARuntime, String str, String str2, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l2 = tMARuntime;
        this.s1 = str;
        this.s0 = str2;
        this.i3 = i;
        this.i4 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2102000_11(TMGRuntime tMGRuntime, String str, String str2, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l2 = tMGRuntime;
        this.s1 = str;
        this.s0 = str2;
        this.i3 = i;
        this.i4 = i2;
    }
}
