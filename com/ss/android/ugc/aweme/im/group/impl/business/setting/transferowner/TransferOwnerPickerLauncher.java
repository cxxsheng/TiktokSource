package com.ss.android.ugc.aweme.im.group.impl.business.setting.transferowner;

import X.C0LUG;
import X.C0MQE;
import X.C0MQR;
import X.C0MQV;
import X.C0MQW;
import X.C0MQX;
import X.C0MR6;
import X.C0MR9;
import X.C1749600vWN;
import X.C1749610vWO;
import X.C1749800vWh;
import X.C1841170xu4;
import X.C1841250xuC;
import X.C1841790xv4;
import X.C1843580xxx;
import X.C1843620xy1;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C555560Ljr;
import X.C561100Lsn;
import X.C561120Lsp;
import X.C568800MCl;
import X.C572400MQh;
import X.C572480MQp;
import X.C817760Vvn;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonDataSource;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonRoleConverter;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonSearchEmptyViewFactoryKt;
import com.ss.android.ugc.aweme.im.group.impl.common.picker.GroupMemberCommonSorter;
import com.ss.android.ugc.aweme.im.picker.params.SearchType;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.ttm.player.MediaPlayer;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class TransferOwnerPickerLauncher extends C1841170xu4 {
    public final String d;

    @Override // X.C1841170xu4, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1841170xu4
    public final C0MR9 LJIIJJI() {
        return new C1749800vWh(this.d, new TransferOwnerPickerLauncher$onGetCellRender$1(this));
    }

    @Override // X.C1841170xu4
    public final C0MR6 LJIILJJIL() {
        C0MR6 c0mr6 = new C0MR6();
        c0mr6.LIZ = false;
        return c0mr6;
    }

    @Override // X.C1841170xu4
    public final C1841250xuC LJIJI() {
        C1841250xuC c1841250xuC = new C1841250xuC(null, null, null, null, 1023);
        c1841250xuC.LIZLLL = null;
        return c1841250xuC;
    }

    @Override // X.C1841170xu4
    public final C0MQR LJIILL() {
        C0MQX c0mqx = new C0MQX();
        String c = this.d;
        Intrinsics.checkNotNullParameter(c, "c");
        c0mqx.LIZ.getClass();
        C0MQW c0mqw = c0mqx.LIZ;
        c0mqw.LIZ = true;
        return new C0MQV(c0mqw);
    }

    @Override // X.C1841170xu4
    public final Map<String, String> LJIILLIIL() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page", "TransferOwnerPickerLauncher"));
    }

    @Override // X.C1841170xu4
    public final C1843580xxx LJIJ() {
        return new C1843580xxx(SearchType.WIDEN, null, C817760Vvn.LJFF(R.string.__res_0x7f11469e), true, null, null, null, false, 8086);
    }

    @Override // X.C1841170xu4
    public final C1843620xy1 LJIJJ() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11421c);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return new C1843620xy1(strLJFF, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
    }

    @Override // X.C1841170xu4
    public final C1841790xv4 LJIILIIL() {
        C1841790xv4 c1841790xv4 = new C1841790xv4();
        C572480MQp c572480MQp = new C572480MQp();
        c572480MQp.LIZIZ = AFLambdaS426S0000000_13.get$arr$(35);
        c1841790xv4.LIZ = c572480MQp;
        C572480MQp c572480MQp2 = new C572480MQp();
        c572480MQp2.LIZ = GroupMemberCommonSearchEmptyViewFactoryKt.LIZ;
        c1841790xv4.LIZIZ = c572480MQp2;
        return c1841790xv4;
    }

    @Override // X.C1841170xu4
    public final C0MQE LJIIZILJ() {
        C1749610vWO c1749610vWO = new C1749610vWO();
        String c = this.d;
        Intrinsics.checkNotNullParameter(c, "c");
        C1749600vWN c1749600vWN = c1749610vWO.LIZ;
        c1749600vWN.LIZ = c;
        c1749600vWN.LIZIZ = false;
        return new C0MQE(CollectionsKt__CollectionsJVMKt.listOf(new C572400MQh("", CollectionsKt__CollectionsJVMKt.listOf(new C0LUG(new GroupMemberCommonDataSource(c1749600vWN), new C555560Ljr(SetsKt__SetsJVMKt.setOf(Long.valueOf(C568800MCl.LIZLLL())), SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(GroupRole.ORDINARY.getValue()), Integer.valueOf(GroupRole.MANAGER.getValue())})), new GroupMemberCommonSorter(GroupMemberCommonSorter.SortType.ROLE), GroupMemberCommonRoleConverter.LIZIZ, 0, 0, 112)), null, null, 12)), null, 14);
    }

    public TransferOwnerPickerLauncher(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.d = conversationId;
    }

    public final void LJJ(boolean z, IMContact iMContact, String str) {
        String str2;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "group_management_page");
        c1849320y7D.LJJIFFI("to_user_id", iMContact.getUidS());
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1849320y7D.LJJIFFI("is_success", str2);
        c1849320y7D.LJJIFFI("failure_reason", str);
        C561120Lsp.LIZ(c1849320y7D, this.d);
        C561100Lsn.LIZ(c1849320y7D, "confirm_transfer_group_owner");
    }
}
