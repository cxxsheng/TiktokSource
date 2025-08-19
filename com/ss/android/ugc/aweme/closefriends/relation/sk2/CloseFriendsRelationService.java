package com.ss.android.ugc.aweme.closefriends.relation.sk2;

import X.C382480EsN;
import X.InterfaceC19368610jJ;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsStatusResponse;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloseFriendsRelationService implements ICloseFriendsRelationService {
    public static final CloseFriendsRelationService LIZIZ = new CloseFriendsRelationService();
    public final /* synthetic */ ICloseFriendsRelationService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final int LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final C382480EsN LJFF(String str) {
        return this.LIZ.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final void LJII(int i, String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ.LJII(i, uid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public long getOnboardingTimeStamp() {
        return this.LIZ.getOnboardingTimeStamp();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public boolean getTwoWayCloseFriendEnable() {
        return this.LIZ.getTwoWayCloseFriendEnable();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final BaseComponent<ViewModel> m8() {
        return this.LIZ.m8();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final boolean n8() {
        return this.LIZ.n8();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public boolean needShowPublishObdBlockDialogV2() {
        return this.LIZ.needShowPublishObdBlockDialogV2();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final String o8(String str) {
        return this.LIZ.o8(str);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final void p8(Long l) {
        this.LIZ.p8(l);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final String q8(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.LIZ.q8(uid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final void r8(Function1 function1) {
        this.LIZ.r8(function1);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final void s8(String uid, int i, int i2, String enterFrom, String previousPage, Function1<? super CloseFriendsStatusResponse, Unit> function1, Function1<? super Throwable, Unit> function12, Map<String, String> extraMob) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        this.LIZ.s8(uid, i, i2, enterFrom, previousPage, function1, function12, extraMob);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public DialogFragment showCloseFriendManageDialog(FragmentManager fragmentManager, CloseFriendsManageParams closeFriendsManageParams, boolean z, boolean z2, boolean z3, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        return this.LIZ.showCloseFriendManageDialog(fragmentManager, closeFriendsManageParams, z, z2, z3, function0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public DialogFragment showCloseFriendRelationDialogWithPublication(FragmentManager fragmentManager, CloseFriendsManageParams closeFriendsManageParams, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        return this.LIZ.showCloseFriendRelationDialogWithPublication(fragmentManager, closeFriendsManageParams, function0, function02);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public DialogFragment showRebuildRelationDialog(FragmentManager fragmentManager, CloseFriendsManageParams closeFriendsManageParams, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        return this.LIZ.showRebuildRelationDialog(fragmentManager, closeFriendsManageParams, function0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final boolean t8() {
        return this.LIZ.t8();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final InterfaceC19368610jJ u8(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.LIZ.u8(uid);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.sk2.ICloseFriendsRelationService
    public final List<C382480EsN> v8() {
        return this.LIZ.v8();
    }

    public CloseFriendsRelationService() {
        ICloseFriendsRelationService iCloseFriendsRelationServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICloseFriendsRelationService.class, false);
        if (serviceFromMap != null) {
            iCloseFriendsRelationServiceLIZIZ = (ICloseFriendsRelationService) serviceFromMap;
        } else {
            iCloseFriendsRelationServiceLIZIZ = com.ss.android.ugc.aweme.closefriends.CloseFriendsRelationService.LIZIZ();
        }
        this.LIZ = iCloseFriendsRelationServiceLIZIZ;
    }
}
