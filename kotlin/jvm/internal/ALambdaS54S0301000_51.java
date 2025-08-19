package kotlin.jvm.internal;

import X.C0GHI;
import X.C1GS9;
import X.C1HPP;
import X.C2317371Fga;
import X.C2322041Fo7;
import X.C3289019g;
import X.InterfaceC2341271Ge2;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorPermissionChecker;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.AnchorChecker;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS54S0301000_51 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS54S0301000_51 aLambdaS54S0301000_51, Object obj) {
        List<LiveGoodsShelvesCard> card_list;
        InterfaceC2341271Ge2 interfaceC2341271Ge2;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = (LiveGoodsShelvesViewModel) aLambdaS54S0301000_51.l2;
        C1GS9 c1gs9 = (C1GS9) aLambdaS54S0301000_51.l1;
        int i = aLambdaS54S0301000_51.i3;
        liveGoodsShelvesViewModel.getClass();
        Gson gson = GsonProvider.CC.get().getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = (LiveGoodsShelvesResponse) C2322041Fo7.LIZIZ(gson, it, LiveGoodsShelvesResponse.class, "ShelvesViewModel#parseResponse");
        liveGoodsShelvesViewModel.sl1(it, liveGoodsShelvesResponse, c1gs9, i, i);
        if (liveGoodsShelvesResponse != null && liveGoodsShelvesResponse.getStatus_code() == 0 && (card_list = liveGoodsShelvesResponse.getCard_list()) != null && !card_list.isEmpty() && C3289019g.LIZ() == 1 && (interfaceC2341271Ge2 = (InterfaceC2341271Ge2) aLambdaS54S0301000_51.l0) != null) {
            interfaceC2341271Ge2.LIZLLL(it);
        }
        return liveGoodsShelvesResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS54S0301000_51 aLambdaS54S0301000_51, Object obj) {
        boolean z;
        C1HPP c1hpp = ((AnchorPermissionChecker) aLambdaS54S0301000_51.l2).LJFF;
        int i = aLambdaS54S0301000_51.i3;
        synchronized (c1hpp) {
            if (c1hpp.LIZ == i) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            ((AnchorPermissionChecker) aLambdaS54S0301000_51.l2).LJ = null;
            ToolsLogUtil.i(C0GHI.LIZIZ, "AnchorPermissionChecker", "check fail 因网络问题请求超时,请重试");
            ((AnchorPermissionChecker) aLambdaS54S0301000_51.l2).LIZJ(new AnchorChecker.CheckState.Fail((AnchorTransData) aLambdaS54S0301000_51.l1), (AnchorChecker.OnCheckStateListener) aLambdaS54S0301000_51.l0);
            CreativeStyleToastFactory.LIZLLL(C2317371Fga.LIZ, "因网络问题请求超时,请重试", CreativeStyleToastFactory.ToastScene.PUBLISH);
            AnchorPermissionChecker anchorPermissionChecker = (AnchorPermissionChecker) aLambdaS54S0301000_51.l2;
            AnchorTransData anchorTransData = (AnchorTransData) aLambdaS54S0301000_51.l1;
            anchorPermissionChecker.getClass();
            CreativeMonitorExperiment.LJII("anchor_permission_check_result", new ALambdaS143S1100000_18(anchorTransData, "因网络问题请求超时,请重试", 31));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0180  */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS54S0301000_51 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS54S0301000_51.invoke$1(kotlin.jvm.internal.ALambdaS54S0301000_51, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0301000_51(LiveGoodsShelvesViewModel liveGoodsShelvesViewModel, C1GS9 c1gs9, int i, InterfaceC2341271Ge2 interfaceC2341271Ge2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = liveGoodsShelvesViewModel;
        this.l1 = c1gs9;
        this.i3 = i;
        this.l0 = interfaceC2341271Ge2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0301000_51(AnchorPermissionChecker anchorPermissionChecker, int i, AnchorTransData anchorTransData, AnchorChecker.OnCheckStateListener onCheckStateListener, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = anchorPermissionChecker;
        this.i3 = i;
        this.l1 = anchorTransData;
        this.l0 = onCheckStateListener;
    }
}
