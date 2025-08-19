package com.ss.android.ugc.aweme.im.business.chat.feature.input;

import X.C1709030uSw;
import X.C1754270vdu;
import X.C568800MCl;
import X.InterfaceC1721960unn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS115S1200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class InputPanelParams implements InterfaceC1721960unn {
    public static final /* synthetic */ int LJIJJ = 0;
    public final SessionInfo LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final User LJII;
    public final boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final boolean LJIIL;
    public final Lazy LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public final HashMap<String, String> LJIJ;
    public final HashMap<String, String> LJIJI;

    public final String LIZJ() {
        if (this.LIZ instanceof GroupSessionInfo) {
            return "group";
        }
        return "private";
    }

    public final String LIZLLL() {
        SessionInfo sessionInfo = this.LIZ;
        if (!(sessionInfo instanceof GroupSessionInfo)) {
            return "";
        }
        return ((GroupSessionInfo) sessionInfo).getGroupType();
    }

    public final boolean LJFF() {
        return ((Boolean) this.LJIILIIL.getValue()).booleanValue();
    }

    public final String LJ() {
        SessionInfo sessionInfo = this.LIZ;
        if (!(sessionInfo instanceof GroupSessionInfo)) {
            return "";
        }
        if (((GroupSessionInfo) sessionInfo).getGroupOwnerId() == C568800MCl.LIZLLL()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public InputPanelParams(SessionInfo sessionInfo) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
        boolean z4 = false;
        if (sessionInfo.isAuthorSupporterChat() && (C1709030uSw.LIZ & 1) != 1) {
            z = false;
        } else {
            z = true;
        }
        this.LJ = z;
        if (C1754270vdu.LIZ().LIZ().enableSendVoice() && sessionInfo.isAuthorSupporterChat()) {
            int i = C1709030uSw.LIZ;
        }
        if (C1754270vdu.LIZ().LIZ().enableSendEmoji() && (!sessionInfo.isAuthorSupporterChat() || C1709030uSw.LIZLLL())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJFF = z2;
        if (!sessionInfo.isEnterpriseChat() && (!sessionInfo.isAuthorSupporterChat() || C1709030uSw.LIZLLL())) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LJI = z3;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        User curUser = platformAbility.getAccount().getCurUser();
        this.LJII = curUser;
        IMUser iMUserFromUser = IMUser.Companion.fromUser(curUser);
        if (!sessionInfo.isEnterpriseChat() && !iMUserFromUser.isEnterprise() && (!sessionInfo.isAuthorSupporterChat() || C1709030uSw.LIZLLL())) {
            z4 = true;
        }
        this.LJIIIIZZ = z4;
        this.LJIIL = platformAbility.getFeedLiveShare().canCreateFlsRoom();
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 264));
        if (platformAbility.getEnterprise().LIZ(curUser, "EIMBizTool") && !PrivateConfigManager.LJI(sessionInfo)) {
            sessionInfo.isGroupChat();
        }
        this.LJIJ = new HashMap<>();
        this.LJIJI = new HashMap<>();
    }

    public final void LIZ(String str, Function1<? super Boolean, Unit> callBack) {
        boolean z;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (this.LIZ.isSingleChat()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getXrtcAwemeService().LJJJJJ();
            platformAbility.getXrtcAwemeService().LJJIJIIJIL(this.LIZ, 4, new ALambdaS115S1200000_34(this, (InputPanelParams) str, (String) callBack, (Function1<? super Boolean, Unit>) 2));
        } else {
            if (!this.LIZ.isGroupChat()) {
                return;
            }
            if (this.LIZ.groupDisableVoipEntranceReason() == NoEntranceReason.ENABLE) {
                z = true;
            } else {
                z = false;
            }
            callBack.invoke(Boolean.valueOf(z));
        }
    }

    public final void LIZIZ(String str, Function1<? super Boolean, Unit> callBack) {
        boolean z;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (this.LIZ.isSingleChat()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getXrtcAwemeService().LJJJJJ();
            platformAbility.getXrtcAwemeService().LJJIJIIJIL(this.LIZ, 4, new ALambdaS115S1200000_34(this, (InputPanelParams) str, (String) callBack, (Function1<? super Boolean, Unit>) 3));
        } else {
            if (!this.LIZ.isGroupChat()) {
                return;
            }
            if (this.LIZ.groupDisableVoipEntranceReason() == NoEntranceReason.ENABLE) {
                z = true;
            } else {
                z = false;
            }
            callBack.invoke(Boolean.valueOf(z));
        }
    }
}
