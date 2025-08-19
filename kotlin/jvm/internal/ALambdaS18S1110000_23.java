package kotlin.jvm.internal;

import X.C1000120c1X;
import X.C979490bUG;
import X.C989980blB;
import X.C989990blC;
import X.C990000blD;
import X.C992570bpM;
import X.C992650bpU;
import X.InterfaceC992730bpc;
import X.InterfaceC995600buF;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondCardPresenter;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2DiamondPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ALambdaS18S1110000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS18S1110000_23 aLambdaS18S1110000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1000120c1X c1000120c1X = new C1000120c1X((Aweme) aLambdaS18S1110000_23.l1);
        c1000120c1X.LIZIZ = aLambdaS18S1110000_23.z2;
        C979490bUG.LIZ(c1000120c1X, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S1110000_23 aLambdaS18S1110000_23, Object obj) {
        C989990blC build = (C989990blC) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        GrouponDiamondCardPresenter grouponDiamondCardPresenter = (GrouponDiamondCardPresenter) aLambdaS18S1110000_23.l1;
        build.LIZ(grouponDiamondCardPresenter.s);
        build.LIZ(new C989980blB(grouponDiamondCardPresenter));
        final GrouponDiamondCardPresenter grouponDiamondCardPresenter2 = (GrouponDiamondCardPresenter) aLambdaS18S1110000_23.l1;
        final boolean z = aLambdaS18S1110000_23.z2;
        final String str = aLambdaS18S1110000_23.s0;
        build.LIZJ = new InterfaceC995600buF<AnnieXLynxView>() { // from class: X.0blE
            @Override // X.InterfaceC995600buF
            public final void LJFF(Map map) {
            }

            @Override // X.InterfaceC995600buF
            public final void onTimingSetup(Map<String, Object> map) {
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LIZIZ(AnnieXLynxView annieXLynxView) {
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LJII(AnnieXLynxView annieXLynxView) {
            }

            @Override // X.InterfaceC995600buF
            public final void LIZ(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // X.InterfaceC995600buF
            public final void LIZLLL(AnnieXLynxView annieXLynxView) {
                grouponDiamondCardPresenter2.LJJI();
            }

            @Override // X.InterfaceC995600buF
            public final void LJ(String resFrom) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                grouponDiamondCardPresenter2.LJJIFFI(resFrom, str, z);
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LIZJ(AnnieXLynxView annieXLynxView, String str2) {
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LJI(AnnieXLynxView annieXLynxView, String str2) {
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S1110000_23 aLambdaS18S1110000_23, Object obj) {
        C989990blC build = (C989990blC) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        GrouponDiamondCardPresenter grouponDiamondCardPresenter = (GrouponDiamondCardPresenter) aLambdaS18S1110000_23.l1;
        build.LIZ(grouponDiamondCardPresenter.s);
        build.LIZ(new C989980blB(grouponDiamondCardPresenter));
        final GrouponDiamondCardPresenter grouponDiamondCardPresenter2 = (GrouponDiamondCardPresenter) aLambdaS18S1110000_23.l1;
        final boolean z = aLambdaS18S1110000_23.z2;
        final String str = aLambdaS18S1110000_23.s0;
        build.LIZJ = new InterfaceC995600buF<IKitViewService>() { // from class: X.0blF
            @Override // X.InterfaceC995600buF
            public final void LJFF(Map map) {
            }

            @Override // X.InterfaceC995600buF
            public final void onTimingSetup(Map<String, Object> map) {
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LIZIZ(IKitViewService iKitViewService) {
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LJII(IKitViewService iKitViewService) {
            }

            @Override // X.InterfaceC995600buF
            public final void LIZ(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // X.InterfaceC995600buF
            public final void LIZLLL(IKitViewService iKitViewService) {
                grouponDiamondCardPresenter2.LJJI();
            }

            @Override // X.InterfaceC995600buF
            public final void LJ(String resFrom) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                grouponDiamondCardPresenter2.LJJIFFI(resFrom, str, z);
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LIZJ(IKitViewService iKitViewService, String str2) {
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LJI(IKitViewService iKitViewService, String str2) {
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS18S1110000_23 aLambdaS18S1110000_23, Object obj) {
        C989990blC build = (C989990blC) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        NearbyC2DiamondPresenter nearbyC2DiamondPresenter = (NearbyC2DiamondPresenter) aLambdaS18S1110000_23.l1;
        build.LIZ(nearbyC2DiamondPresenter.x);
        build.LIZ(new C990000blD(nearbyC2DiamondPresenter));
        final NearbyC2DiamondPresenter nearbyC2DiamondPresenter2 = (NearbyC2DiamondPresenter) aLambdaS18S1110000_23.l1;
        final boolean z = aLambdaS18S1110000_23.z2;
        final String str = aLambdaS18S1110000_23.s0;
        build.LIZJ = new InterfaceC995600buF<IKitViewService>() { // from class: X.0blH
            @Override // X.InterfaceC995600buF
            public final void LJFF(Map map) {
            }

            @Override // X.InterfaceC995600buF
            public final void onTimingSetup(Map<String, Object> map) {
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LIZIZ(IKitViewService iKitViewService) {
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LJII(IKitViewService iKitViewService) {
            }

            @Override // X.InterfaceC995600buF
            public final void LIZ(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // X.InterfaceC995600buF
            public final void LIZLLL(IKitViewService iKitViewService) {
                nearbyC2DiamondPresenter2.LJJIJ();
            }

            @Override // X.InterfaceC995600buF
            public final void LJ(String resFrom) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                nearbyC2DiamondPresenter2.LJJIJIIJI(resFrom, str, z);
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LIZJ(IKitViewService iKitViewService, String str2) {
            }

            @Override // X.InterfaceC995600buF
            public final /* bridge */ /* synthetic */ void LJI(IKitViewService iKitViewService, String str2) {
            }
        };
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S1110000_23 aLambdaS18S1110000_23, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C992650bpU c992650bpU = ((SharkContainerView) aLambdaS18S1110000_23.l1).d;
        if (c992650bpU != null) {
            c992650bpU.LIZJ = "unknown";
        }
        C992650bpU c992650bpU2 = ((SharkContainerView) aLambdaS18S1110000_23.l1).d;
        if (c992650bpU2 != null) {
            c992650bpU2.LJFF = SystemClock.elapsedRealtime();
        }
        C992570bpM c992570bpM = new C992570bpM(1, aLambdaS18S1110000_23.s0, !aLambdaS18S1110000_23.z2 ? 1 : 0);
        c992570bpM.LIZLLL = "unknown";
        c992570bpM.LJFF = -200;
        String strLIZ = SharkMobHelper.LIZ("", "parse", it);
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        c992570bpM.LJI = strLIZ;
        ((SharkContainerView) aLambdaS18S1110000_23.l1).getContainerMobDelegate().LIZ(c992570bpM, ((SharkContainerView) aLambdaS18S1110000_23.l1).d);
        InterfaceC992730bpc interfaceC992730bpc = ((SharkContainerView) aLambdaS18S1110000_23.l1).getConfig().LIZLLL;
        if (interfaceC992730bpc != null) {
            interfaceC992730bpc.LIZ(c992570bpM, ((SharkContainerView) aLambdaS18S1110000_23.l1).d);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1110000_23(String str, Aweme aweme, boolean z, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = aweme;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1110000_23(NearbyC2DiamondPresenter nearbyC2DiamondPresenter, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyC2DiamondPresenter;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1110000_23(SharkContainerView sharkContainerView, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = sharkContainerView;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S1110000_23(GrouponDiamondCardPresenter grouponDiamondCardPresenter, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = grouponDiamondCardPresenter;
        this.z2 = z;
        this.s0 = str;
    }
}
