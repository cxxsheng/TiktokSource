package com.ss.android.ugc.aweme.serviceimpl;

import X.C0RID;
import X.C194921117s;
import X.C2255171D8m;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsManageParams;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.utils.FamiliarGlobalState;
import com.ss.android.ugc.aweme.widget.FamiliarBottomListDialog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarToolsToolsServiceImpl implements IFamiliarToolsServiceProxy {
    public static final Lazy<FamiliarToolsToolsServiceImpl> LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS336S0000000_38.get$arr$(656));
    public static volatile FamiliarToolsToolsServiceImpl LIZIZ;

    public static FamiliarToolsToolsServiceImpl LJIIJ() {
        if (LIZIZ == null) {
            synchronized (FamiliarToolsToolsServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarToolsToolsServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy
    public final void LJFF() {
        C2255171D8m c2255171D8m = C2255171D8m.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy
    public final void LJI() {
        FamiliarGlobalState familiarGlobalState = FamiliarGlobalState.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy
    public final boolean LIZ() {
        return CloseFriendsRelationService.LIZIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy
    public final boolean LJ() {
        return CloseFriendsRelationService.LIZIZ.t8();
    }

    @Override // com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy
    public final C0RID getSocialShootSceneUtils() {
        return FamiliarTabService.INSTANCE.getSocialShootSceneUtils();
    }

    public static IFamiliarToolsServiceProxy LJIIIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarToolsServiceProxy.class, false);
        if (serviceFromMap != null) {
            return (IFamiliarToolsServiceProxy) serviceFromMap;
        }
        return LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy
    public final int LIZJ() {
        int iLIZIZ = C194921117s.LIZIZ.LIZIZ();
        if (iLIZIZ > 0) {
            return iLIZIZ;
        }
        CloseFriendsRelationService closeFriendsRelationService = CloseFriendsRelationService.LIZIZ;
        if (closeFriendsRelationService.LIZJ() > 0) {
            return closeFriendsRelationService.LIZJ();
        }
        return CloseFriendsDataService.INSTANCE.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy
    public final FamiliarBottomListDialog LJIIIIZZ(FragmentActivity context, List data, Function1 onItemClickListener, Function0 onCancelClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(onCancelClickListener, "onCancelClickListener");
        return new FamiliarBottomListDialog(context, data, null, onItemClickListener, onCancelClickListener, false);
    }

    @Override // com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy
    public final DialogFragment LIZIZ(FragmentManager fragmentManager, String enterFrom, String str, Function0 function0, Function0 function02) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return C194921117s.LIZIZ.LJIIIIZZ(fragmentManager, enterFrom, str, function0, function02);
    }

    @Override // com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy
    public final DialogFragment LJII(FragmentManager fragmentManager, String enterFrom, String str, boolean z, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String str2 = "";
        if (z) {
            CloseFriendsRelationService closeFriendsRelationService = CloseFriendsRelationService.LIZIZ;
            if (str != null) {
                str2 = str;
            }
            return closeFriendsRelationService.showRebuildRelationDialog(fragmentManager, new CloseFriendsManageParams(str2, enterFrom, "", "", function0, null, null), function02);
        }
        CloseFriendsRelationService closeFriendsRelationService2 = CloseFriendsRelationService.LIZIZ;
        if (str != null) {
            str2 = str;
        }
        return closeFriendsRelationService2.showCloseFriendManageDialog(fragmentManager, new CloseFriendsManageParams(str2, enterFrom, "", "", function0, null, null), true, false, false, function02);
    }
}
