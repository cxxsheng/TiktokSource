package kotlin.jvm.internal;

import X.C1461020o0v;
import X.C1462430o3C;
import X.C1462500o3J;
import X.C1463150o4M;
import X.C1463260o4X;
import X.C1463270o4Y;
import X.C1463380o4j;
import X.C1464280o6B;
import android.text.TextUtils;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes25.dex */
public class ALambdaS204S0101000_30 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public Object l0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S0101000_30(C1463270o4Y c1463270o4Y, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c1463270o4Y;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS204S0101000_30(C1463260o4X c1463260o4X, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = c1463260o4X;
        this.i1 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS204S0101000_30 aLambdaS204S0101000_30, Object obj, Object obj2) {
        NextLiveData<C1463150o4M> nextLiveData;
        C1463150o4M value;
        List<C1463380o4j> list;
        C1463380o4j c1463380o4j;
        C1462500o3J c1462500o3J;
        String strLIZIZ;
        C1462500o3J c1462500o3J2;
        String strLIZIZ2;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue <= 0) {
            iIntValue = 0;
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = ((C1463260o4X) aLambdaS204S0101000_30.l0).o;
        if (absOpenFeaturePanelViewModel != null && (nextLiveData = absOpenFeaturePanelViewModel.l) != null && (value = nextLiveData.getValue()) != null && (list = value.LIZJ) != null && (c1463380o4j = list.get(aLambdaS204S0101000_30.i1)) != null) {
            while (iIntValue >= 0 && iIntValue <= iIntValue2 && iIntValue < c1463380o4j.LIZIZ.size()) {
                String currentSwitchSceneSource = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource();
                String str = "";
                if (!TextUtils.equals(currentSwitchSceneSource, "link_interact_panel_tab") && !TextUtils.equals(currentSwitchSceneSource, "link_setting_panel") && !TextUtils.equals(currentSwitchSceneSource, "link_playmode_panel")) {
                    C1462500o3J c1462500o3J3 = c1463380o4j.LIZIZ.get(iIntValue);
                    if ((c1462500o3J3 instanceof C1462500o3J) && (c1462500o3J2 = c1462500o3J3) != null) {
                        C1464280o6B c1464280o6BLJ = c1462500o3J2.u.LJ();
                        if (c1464280o6BLJ != null && (strLIZIZ2 = c1464280o6BLJ.LIZIZ()) != null) {
                            str = strLIZIZ2;
                        }
                        InteractEntranceCell interactEntranceCell = c1462500o3J2.u;
                        String str2 = interactEntranceCell.b;
                        C1461020o0v c1461020o0v = InteractID.Companion;
                        int i = interactEntranceCell.a;
                        c1461020o0v.getClass();
                        InteractID interactIDLIZIZ = C1461020o0v.LIZIZ(i);
                        InteractEntranceCell interactEntranceCell2 = c1462500o3J2.u;
                        C1462430o3C.LIZJ(str, str2, interactIDLIZIZ, "tab", interactEntranceCell2.e, interactEntranceCell2.f5711t, interactEntranceCell2);
                    }
                } else {
                    C1462500o3J c1462500o3J4 = c1463380o4j.LIZIZ.get(iIntValue);
                    if ((c1462500o3J4 instanceof C1462500o3J) && (c1462500o3J = c1462500o3J4) != null) {
                        C1464280o6B c1464280o6BLJ2 = c1462500o3J.u.LJ();
                        if (c1464280o6BLJ2 != null && (strLIZIZ = c1464280o6BLJ2.LIZIZ()) != null) {
                            str = strLIZIZ;
                        }
                        InteractEntranceCell interactEntranceCell3 = c1462500o3J.u;
                        String str3 = interactEntranceCell3.b;
                        C1461020o0v c1461020o0v2 = InteractID.Companion;
                        int i2 = interactEntranceCell3.a;
                        c1461020o0v2.getClass();
                        InteractID interactIDLIZIZ2 = C1461020o0v.LIZIZ(i2);
                        Intrinsics.checkNotNull(currentSwitchSceneSource);
                        InteractEntranceCell interactEntranceCell4 = c1462500o3J.u;
                        C1462430o3C.LIZJ(str, str3, interactIDLIZIZ2, currentSwitchSceneSource, interactEntranceCell4.e, interactEntranceCell4.f5711t, interactEntranceCell4);
                    }
                }
                iIntValue++;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS204S0101000_30 aLambdaS204S0101000_30, Object obj, Object obj2) {
        NextLiveData<C1463150o4M> nextLiveData;
        C1463150o4M value;
        List<C1463380o4j> list;
        C1463380o4j c1463380o4j;
        C1462500o3J c1462500o3J;
        String strLIZIZ;
        C1462500o3J c1462500o3J2;
        String strLIZIZ2;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue <= 0) {
            iIntValue = 0;
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = ((C1463270o4Y) aLambdaS204S0101000_30.l0).D;
        if (absOpenFeaturePanelViewModel != null && (nextLiveData = absOpenFeaturePanelViewModel.l) != null && (value = nextLiveData.getValue()) != null && (list = value.LIZJ) != null && (c1463380o4j = list.get(aLambdaS204S0101000_30.i1)) != null) {
            while (iIntValue >= 0 && iIntValue <= iIntValue2 && iIntValue < c1463380o4j.LIZIZ.size()) {
                String currentSwitchSceneSource = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource();
                String str = "";
                if (!TextUtils.equals(currentSwitchSceneSource, "link_interact_panel_tab") && !TextUtils.equals(currentSwitchSceneSource, "link_setting_panel") && !TextUtils.equals(currentSwitchSceneSource, "link_playmode_panel")) {
                    C1462500o3J c1462500o3J3 = c1463380o4j.LIZIZ.get(iIntValue);
                    if ((c1462500o3J3 instanceof C1462500o3J) && (c1462500o3J2 = c1462500o3J3) != null) {
                        C1464280o6B c1464280o6BLJ = c1462500o3J2.u.LJ();
                        if (c1464280o6BLJ != null && (strLIZIZ2 = c1464280o6BLJ.LIZIZ()) != null) {
                            str = strLIZIZ2;
                        }
                        InteractEntranceCell interactEntranceCell = c1462500o3J2.u;
                        String str2 = interactEntranceCell.b;
                        C1461020o0v c1461020o0v = InteractID.Companion;
                        int i = interactEntranceCell.a;
                        c1461020o0v.getClass();
                        InteractID interactIDLIZIZ = C1461020o0v.LIZIZ(i);
                        InteractEntranceCell interactEntranceCell2 = c1462500o3J2.u;
                        C1462430o3C.LIZJ(str, str2, interactIDLIZIZ, "tab", interactEntranceCell2.e, interactEntranceCell2.f5711t, interactEntranceCell2);
                    }
                } else {
                    C1462500o3J c1462500o3J4 = c1463380o4j.LIZIZ.get(iIntValue);
                    if ((c1462500o3J4 instanceof C1462500o3J) && (c1462500o3J = c1462500o3J4) != null) {
                        C1464280o6B c1464280o6BLJ2 = c1462500o3J.u.LJ();
                        if (c1464280o6BLJ2 != null && (strLIZIZ = c1464280o6BLJ2.LIZIZ()) != null) {
                            str = strLIZIZ;
                        }
                        InteractEntranceCell interactEntranceCell3 = c1462500o3J.u;
                        String str3 = interactEntranceCell3.b;
                        C1461020o0v c1461020o0v2 = InteractID.Companion;
                        int i2 = interactEntranceCell3.a;
                        c1461020o0v2.getClass();
                        InteractID interactIDLIZIZ2 = C1461020o0v.LIZIZ(i2);
                        Intrinsics.checkNotNull(currentSwitchSceneSource);
                        InteractEntranceCell interactEntranceCell4 = c1462500o3J.u;
                        C1462430o3C.LIZJ(str, str3, interactIDLIZIZ2, currentSwitchSceneSource, interactEntranceCell4.e, interactEntranceCell4.f5711t, interactEntranceCell4);
                    }
                }
                iIntValue++;
            }
        }
        return Unit.INSTANCE;
    }
}
