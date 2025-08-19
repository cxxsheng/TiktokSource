package kotlin.jvm.internal;

import X.C12TY;
import X.C12TZ;
import X.C405550FoU;
import android.content.Context;
import com.bytedance.android.gamecp.business.props.PropUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl;
import com.bytedance.scx.utils.SCXMonitor;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes35.dex */
public class ALambdaS63S0210000_39 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS63S0210000_39 aLambdaS63S0210000_39, Object obj) {
        PropUtils propUtils = PropUtils.LIZ;
        Context context = (Context) aLambdaS63S0210000_39.l0;
        Map map = (Map) aLambdaS63S0210000_39.l1;
        boolean z = aLambdaS63S0210000_39.z2;
        propUtils.getClass();
        PropUtils.LIZJ(context, map, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS63S0210000_39 aLambdaS63S0210000_39, Object obj) {
        C12TY initResult = (C12TY) obj;
        Intrinsics.checkNotNullParameter(initResult, "initResult");
        C405550FoU.LIZ("init_unity", "init_unity", null);
        if (initResult.LIZ) {
            ((SCXRenderProcessIpcProviderImpl) aLambdaS63S0210000_39.l1).dispatchSuccess("engine_ready");
            if (aLambdaS63S0210000_39.z2) {
                ((SCXRenderProcessIpcProviderImpl) aLambdaS63S0210000_39.l1).dispatchSuccess("preload_success");
            }
            C405550FoU.LIZ("init_unity", "dispatchSuccess", null);
            ((SCXRenderProcessIpcProviderImpl) aLambdaS63S0210000_39.l1).LJIIIZ = true;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startUnity failed, initResult:");
            sb.append(initResult);
            SCXMonitor.LIZ("startUnity", StringBuilderCache.release(sb));
            if (initResult.LIZIZ == null) {
                SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl = (SCXRenderProcessIpcProviderImpl) aLambdaS63S0210000_39.l1;
                SCXError.Companion.getClass();
                sCXRenderProcessIpcProviderImpl.dispatchCreateUnityError(SCXError.ErrScInitUpError);
            } else {
                SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl2 = (SCXRenderProcessIpcProviderImpl) aLambdaS63S0210000_39.l1;
                C12TZ c12tz = initResult.LIZIZ;
                sCXRenderProcessIpcProviderImpl2.dispatchCreateUnityError(new SCXError(c12tz.LIZ, c12tz.LIZIZ, null, 0, true));
            }
        }
        C405550FoU.LIZ("init_unity", "keep_alive", null);
        C405550FoU.LIZJ("init_unity", null);
        ((Function1) aLambdaS63S0210000_39.l0).invoke(Boolean.valueOf(initResult.LIZ));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S0210000_39(Context context, Context context2, Map<String, Object> map, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = context;
        this.l1 = context2;
        this.z2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S0210000_39(SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl, SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl2, boolean z, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = sCXRenderProcessIpcProviderImpl;
        this.z2 = sCXRenderProcessIpcProviderImpl2;
        this.l0 = z;
    }
}
