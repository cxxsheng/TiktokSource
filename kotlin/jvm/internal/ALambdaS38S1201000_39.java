package kotlin.jvm.internal;

import X.AnonymousClass1258;
import X.C124V;
import X.C124W;
import X.C125J;
import X.C127B;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C197407125i;
import X.C19756012Bf;
import X.C19758012Bz;
import X.InterfaceC197421125w;
import android.content.Context;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.CloudGameLaunchCommon;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFeedbackHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.model.LiveCloudGameState;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGBootConfigProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLynxDialogProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.InitFailType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class ALambdaS38S1201000_39 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S1201000_39 aLambdaS38S1201000_39) throws JSONException {
        ((CGMapJumpEditorTool) aLambdaS38S1201000_39.l2).LJIL(aLambdaS38S1201000_39.i3 - 1, (Context) aLambdaS38S1201000_39.l1, aLambdaS38S1201000_39.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S1201000_39 aLambdaS38S1201000_39) {
        boolean z;
        boolean z2;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        C124W c124wLIZJ;
        InterfaceC197421125w interfaceC197421125w;
        IXPlayApiForLive iXPlayApiForLiveLJFF2;
        int i;
        C19758012Bz c19758012BzLJJJJLI;
        CGBootConfigProvider cGBootConfigProvider;
        CGLynxDialogProvider cGLynxDialogProvider;
        C19758012Bz c19758012BzLJJJJLI2;
        C19756012Bf c19756012BfLIZ;
        C124V c124vLIZ;
        CloudGameInternalDataProvider cloudGameInternalDataProvider;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInitFail ");
        sb.append(aLambdaS38S1201000_39.i3);
        sb.append(' ');
        sb.append(aLambdaS38S1201000_39.s0);
        C197347123a.LIZLLL("PlayEvent", StringBuilderCache.release(sb));
        ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).LJIILIIL();
        InterfaceC197421125w interfaceC197421125w2 = ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a.LIZ;
        C197407125i c197407125iLIZ = null;
        if (interfaceC197421125w2 != null && (cloudGameInternalDataProvider = (CloudGameInternalDataProvider) interfaceC197421125w2.LJIJ(CloudGameInternalDataProvider.class)) != null) {
            CloudGameInternalDataProvider.LJIJJLI(cloudGameInternalDataProvider, null, null, ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a, 3);
        }
        InterfaceC197421125w interfaceC197421125w3 = ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a.LIZ;
        if (interfaceC197421125w3 != null && (c124vLIZ = C127B.LIZ(interfaceC197421125w3)) != null) {
            c124vLIZ.LIZJ(LiveCloudGameState.INIT_FAIL);
        }
        InterfaceC197421125w interfaceC197421125w4 = ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a.LIZ;
        if (interfaceC197421125w4 != null && !interfaceC197421125w4.LJJLIIIJL()) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        int i2 = aLambdaS38S1201000_39.i3;
        if (i2 != 2099 && i2 != -8888 && i2 != 2027) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && i2 != -99) {
            InterfaceC197421125w interfaceC197421125w5 = ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a.LIZ;
            if (interfaceC197421125w5 != null && (c19756012BfLIZ = interfaceC197421125w5.LIZ()) != null) {
                c19756012BfLIZ.E1();
            }
            if (!z3) {
                CloudGamePlayEventHelper cloudGamePlayEventHelper = (CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2;
                int i3 = aLambdaS38S1201000_39.i3;
                String str = aLambdaS38S1201000_39.s0;
                InitFailType initFailType = (InitFailType) aLambdaS38S1201000_39.l1;
                cloudGamePlayEventHelper.getClass();
                ALambdaS183S0101000_39 aLambdaS183S0101000_39 = new ALambdaS183S0101000_39(cloudGamePlayEventHelper, i3, 8);
                ALambdaS40S1101000_39 aLambdaS40S1101000_39 = new ALambdaS40S1101000_39(cloudGamePlayEventHelper, i3, str, 3);
                InterfaceC197421125w interfaceC197421125w6 = cloudGamePlayEventHelper.a.LIZ;
                if (interfaceC197421125w6 != null && (c19758012BzLJJJJLI2 = interfaceC197421125w6.LJJJJLI()) != null) {
                    cGLynxDialogProvider = (CGLynxDialogProvider) c19758012BzLJJJJLI2.LIZIZ(Reflection.getOrCreateKotlinClass(CGLynxDialogProvider.class));
                } else {
                    cGLynxDialogProvider = null;
                }
                CloudGameLaunchCommon.LJFF(true, initFailType, i3, cGLynxDialogProvider, aLambdaS183S0101000_39, aLambdaS40S1101000_39, null);
            }
        }
        CloudGameFeedbackHelper cloudGameFeedbackHelper = ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a.LJIJI;
        int i4 = aLambdaS38S1201000_39.i3;
        cloudGameFeedbackHelper.o = true;
        cloudGameFeedbackHelper.p = i4;
        String str2 = aLambdaS38S1201000_39.s0;
        Boolean boolValueOf = Boolean.valueOf(z3);
        InterfaceC197421125w interfaceC197421125w7 = ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a.LIZ;
        if (interfaceC197421125w7 != null) {
            iXPlayApiForLiveLJFF = interfaceC197421125w7.LJFF();
        } else {
            iXPlayApiForLiveLJFF = null;
        }
        AnonymousClass1258 anonymousClass1258 = ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a;
        CloudGameStartParam cloudGameStartParam = anonymousClass1258.LJJJJ;
        InterfaceC197421125w interfaceC197421125w8 = anonymousClass1258.LIZ;
        if (interfaceC197421125w8 != null) {
            c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w8);
        } else {
            c124wLIZJ = null;
        }
        InterfaceC197421125w interfaceC197421125w9 = ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a.LIZ;
        if (interfaceC197421125w9 != null) {
            c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w9);
        }
        CloudGameLaunchCommon.LJI(cloudGameStartParam, i4, str2);
        CloudGameLaunchCommon.LIZJ(iXPlayApiForLiveLJFF, c124wLIZJ, c197407125iLIZ);
        if (c197407125iLIZ != null) {
            c197407125iLIZ.LJJII(i4, boolValueOf, String.valueOf(str2));
        }
        ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).h.onNext(Boolean.FALSE);
        ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a.LIZIZ(Integer.valueOf(aLambdaS38S1201000_39.i3), aLambdaS38S1201000_39.s0, false);
        InterfaceC197421125w interfaceC197421125w10 = ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a.LIZ;
        if (interfaceC197421125w10 != null && (c19758012BzLJJJJLI = interfaceC197421125w10.LJJJJLI()) != null && (cGBootConfigProvider = (CGBootConfigProvider) c19758012BzLJJJJLI.LIZIZ(Reflection.getOrCreateKotlinClass(CGBootConfigProvider.class))) != null) {
            ThreadUtils.LIZ().post(new C125J(cGBootConfigProvider));
        }
        if (!z3 && (interfaceC197421125w = ((CloudGamePlayEventHelper) aLambdaS38S1201000_39.l2).a.LIZ) != null && (iXPlayApiForLiveLJFF2 = interfaceC197421125w.LJFF()) != null && (i = aLambdaS38S1201000_39.i3) != 2099 && i != -99) {
            iXPlayApiForLiveLJFF2.stop(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S1201000_39(int i, String str, CloudGamePlayEventHelper cloudGamePlayEventHelper, InitFailType initFailType, int i2) {
        super(0);
        this.$t = i2;
        this.i3 = i;
        this.s0 = str;
        this.l2 = cloudGamePlayEventHelper;
        this.l1 = initFailType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S1201000_39(CGMapJumpEditorTool cGMapJumpEditorTool, Context context, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = cGMapJumpEditorTool;
        this.l1 = context;
        this.s0 = str;
        this.i3 = i;
    }
}
