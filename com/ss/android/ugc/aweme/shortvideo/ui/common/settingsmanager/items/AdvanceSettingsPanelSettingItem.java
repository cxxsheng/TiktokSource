package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.AbstractC746830TBe;
import X.C0TA2;
import X.C0TA9;
import X.C0TAI;
import X.C0TB8;
import X.C0TBW;
import X.C0TBZ;
import X.C0TCT;
import X.C0TD6;
import X.C0TDI;
import X.C0TEY;
import X.C0TEZ;
import X.C2268221DjV;
import X.C420420GTt;
import X.C746840TBf;
import X.C746990TBu;
import X.C747570TEa;
import X.InterfaceC497690JWy;
import X.InterfaceC746870TBi;
import X.InterfaceC765020Tsv;
import Y.AComparatorS71S0000000_18;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.FuncNoticeType;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes11.dex */
public final class AdvanceSettingsPanelSettingItem extends BasePublishButtonSettingItem<C0TBW> implements C0TBW {
    public final Lazy LJIILJJIL;
    public final HashSet<AbstractC746830TBe> LJIILL;
    public AbstractC746830TBe LJIILLIIL;
    public boolean LJIIZILJ;
    public final C0TA9 LJIJ;
    public final AdvanceSettingsPanelSettingItem LJIJI;
    public final C746840TBf LJIJJ;
    public final C0TAI LJIJJLI;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TAI LJIJI() {
        return this.LJIJJLI;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIJJ;
    }

    public final C0TEZ LJJIJIIJI() {
        C747570TEa c747570TEaLIZ;
        AbstractC746830TBe abstractC746830TBe = this.LJIILLIIL;
        if (abstractC746830TBe == null || (c747570TEaLIZ = abstractC746830TBe.LIZ()) == null) {
            return null;
        }
        return new C0TEZ(c747570TEaLIZ, null, 6);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final C0TEY LJJIIJZLJL() {
        return new C0TEY(new C746990TBu(R.drawable.__res_0x7f085195), new C0TEZ(new C747570TEa(R.string.__res_0x7f110382), null, 6), LJJIJIIJI(), new C747570TEa(R.string.__res_0x7f110384));
    }

    @Override // X.C0TBW
    public final void LJIIIIZZ(C0TBZ noticeItem) {
        Intrinsics.checkNotNullParameter(noticeItem, "noticeItem");
        if (this.LJIIZILJ) {
            return;
        }
        this.LJIILL.add(noticeItem);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0TBf] */
    public AdvanceSettingsPanelSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 249));
        this.LJIILL = new HashSet<>();
        this.LJIJ = new C0TA9(PublishSettingName.ADVANCE_SETTINGS_PANEL, new C0TB8() { // from class: X.0TBM
            {
                SettingGroup settingGroup = SettingGroup.DEFAULT;
            }
        });
        this.LJIJI = this;
        this.LJIJJ = new SettingUseDataMonitor() { // from class: X.0TBf
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                return TuplesKt.to(Boolean.valueOf(this.LIZLLL.LJII.LIZ), null);
            }
        };
        this.LJIJJLI = new C0TAI();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final void LJJIIZI(DisplayPosition position, int i) {
        FuncNoticeType funcNoticeTypeLIZJ;
        Intrinsics.checkNotNullParameter(position, "position");
        AbstractC746830TBe abstractC746830TBe = this.LJIILLIIL;
        if (abstractC746830TBe != null) {
            funcNoticeTypeLIZJ = abstractC746830TBe.LIZJ();
        } else {
            funcNoticeTypeLIZJ = null;
        }
        AbstractC746830TBe abstractC746830TBe2 = this.LJIILLIIL;
        if (abstractC746830TBe2 != null) {
            abstractC746830TBe2.LJ();
        }
        this.LJIILLIIL = null;
        BasePublishButtonSettingItem.LJJIIJ(this, LJJIJIIJI(), null, false, 27);
        C0TCT c0tct = this.LJIJJLI.LIZ;
        Intrinsics.checkNotNull(c0tct);
        InterfaceC746870TBi interfaceC746870TBi = (InterfaceC746870TBi) c0tct.LIZJ(InterfaceC746870TBi.class);
        if (interfaceC746870TBi != null) {
            interfaceC746870TBi.ei0(funcNoticeTypeLIZJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem, com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) {
        boolean zIsLogin;
        Object next;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            LJJIFFI();
            LoginManager loginManager = (LoginManager) this.LJIILJJIL.getValue();
            if (loginManager != null) {
                loginManager.LIZJ(new C0TD6() { // from class: X.0TBg
                    @Override // X.C0TD6
                    public final void onLogin() {
                        this.LIZ.LJJII();
                    }
                });
            }
        }
        this.LJIIZILJ = true;
        Iterator it = SequencesKt___SequencesKt.sortedWith(CollectionsKt___CollectionsKt.asSequence(this.LJIILL), new AComparatorS71S0000000_18(5)).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                AbstractC746830TBe abstractC746830TBe = (AbstractC746830TBe) next;
                if (abstractC746830TBe.LJFF() && abstractC746830TBe.LIZLLL() && abstractC746830TBe.LIZIZ() == DisplayPosition.ADVANCE_SETTINGS_PANEL) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.LJIILLIIL = (AbstractC746830TBe) next;
        BasePublishButtonSettingItem.LJJIIJ(this, LJJIJIIJI(), null, false, 27);
        return super.LJJI(containerLifecycleOwner, position, i);
    }
}
