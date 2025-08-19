package kotlin.jvm.internal;

import X.C19672811rH;
import X.C19674411rX;
import X.C197347123a;
import X.C19758012Bz;
import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGDirectPlayCardProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLauncherProvider;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class ALambdaS64S0500000_39 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS64S0500000_39 aLambdaS64S0500000_39) {
        return RecyclerViewItemWidget.vh((RecyclerViewItemWidget) aLambdaS64S0500000_39.l4, (C19674411rX) aLambdaS64S0500000_39.l3, (C19672811rH) aLambdaS64S0500000_39.l0, (Function1) aLambdaS64S0500000_39.l1, (Function3) aLambdaS64S0500000_39.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS64S0500000_39 aLambdaS64S0500000_39) throws JSONException {
        CGLauncherProvider cGLauncherProvider;
        C19758012Bz c19758012Bz = ((CGDirectPlayCardProvider) aLambdaS64S0500000_39.l4).a;
        if (c19758012Bz != null && (cGLauncherProvider = (CGLauncherProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGLauncherProvider.class))) != null) {
            cGLauncherProvider.LJJJLIIL((Context) aLambdaS64S0500000_39.l0, (CloudGameStartParam) aLambdaS64S0500000_39.l2, (IGameCloudGameStatusListener) aLambdaS64S0500000_39.l1, (IXPlayApiForLive) aLambdaS64S0500000_39.l3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS64S0500000_39 aLambdaS64S0500000_39) throws JSONException {
        C197347123a.LIZLLL(((CGLauncherProvider) aLambdaS64S0500000_39.l4).b, "liveAudienceCheck next");
        ((CGLauncherProvider) aLambdaS64S0500000_39.l4).LJJJLL((Context) aLambdaS64S0500000_39.l0, (CloudGameStartParam) aLambdaS64S0500000_39.l2, Boolean.FALSE, (IGameCloudGameStatusListener) aLambdaS64S0500000_39.l1, (IXPlayApiForLive) aLambdaS64S0500000_39.l3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0500000_39(RecyclerViewItemWidget recyclerViewItemWidget, C19674411rX c19674411rX, C19672811rH c19672811rH, Function1 function1, Function3 function3, int i) {
        super(0);
        this.$t = i;
        this.l4 = recyclerViewItemWidget;
        this.l3 = c19674411rX;
        this.l0 = c19672811rH;
        this.l1 = function1;
        this.l2 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0500000_39(CGLauncherProvider cGLauncherProvider, Context context, CloudGameStartParam cloudGameStartParam, IGameCloudGameStatusListener iGameCloudGameStatusListener, IXPlayApiForLive iXPlayApiForLive, int i) {
        super(0);
        this.$t = i;
        this.l4 = cGLauncherProvider;
        this.l0 = context;
        this.l2 = cloudGameStartParam;
        this.l1 = iGameCloudGameStatusListener;
        this.l3 = iXPlayApiForLive;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0500000_39(CGDirectPlayCardProvider cGDirectPlayCardProvider, Context context, CloudGameStartParam cloudGameStartParam, IGameCloudGameStatusListener iGameCloudGameStatusListener, IXPlayApiForLive iXPlayApiForLive, int i) {
        super(0);
        this.$t = i;
        this.l4 = cGDirectPlayCardProvider;
        this.l0 = context;
        this.l2 = cloudGameStartParam;
        this.l1 = iGameCloudGameStatusListener;
        this.l3 = iXPlayApiForLive;
    }
}
