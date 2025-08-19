package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0T54;
import X.C0TA2;
import X.C0TA9;
import X.C0TAC;
import X.C0TAH;
import X.C0TAI;
import X.C0TAY;
import X.C0TB8;
import X.C0TD6;
import X.C0TDB;
import X.C0TDI;
import X.C0TEN;
import X.C0TID;
import X.C0TIN;
import X.C0TSO;
import X.C1DCZ;
import X.C1FTD;
import X.C2268221DjV;
import X.C382230Ery;
import X.C420420GTt;
import X.C431460GpB;
import X.C535410KsS;
import X.C694510R5y;
import X.C718210Rzc;
import X.C745350T5m;
import X.C745360T5n;
import X.C745370T5o;
import X.C747000TBv;
import X.C748930TJg;
import X.C748950TJi;
import X.C761510TnG;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import Y.ACListenerS46S0100000_9;
import Y.AObjectS288S0100000_18;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.setting.performance.PublishPrivacyParamsOpt;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.PaymentReeditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PermissionSettingItem extends BasePublishSettingItem<C0TAH> implements C0TAH {
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public C0TIN LJIJ;
    public final MutableLiveData<Boolean> LJIJI;
    public final MutableLiveData<Pair<PermissionWrapper, C1FTD>> LJIJJ;
    public final C0TA9 LJIJJLI;
    public final PermissionSettingItem LJIL;
    public final C745350T5m LJJ;
    public final C0TAI LJJI;

    @Override // X.C0TAH
    public final MutableLiveData LJIIJJI() {
        return this.LJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIJJLI;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TAI LJIJI() {
        return this.LJJI;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJJ;
    }

    public final com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem LJJIII() {
        return (com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem) this.LJIIZILJ.getValue();
    }

    @Override // X.C0TAH
    public final void LJIILIIL(Pair<PermissionWrapper, ? extends C1FTD> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.LJIJJ.setValue(pair);
    }

    @Override // X.C0TAH
    public final void setEnable(boolean z) {
        this.LJIJI.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0T5m] */
    public PermissionSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 267));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 274));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 266));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 272));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 270));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 273));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 271));
        this.LJIJI = new MutableLiveData<>(Boolean.TRUE);
        this.LJIJJ = new MutableLiveData<>();
        this.LJIJJLI = new C0TA9(PublishSettingName.PERMISSION, new C0TB8() { // from class: X.0TBK
            {
                SettingGroup settingGroup = SettingGroup.DEFAULT;
            }
        });
        this.LJIL = this;
        this.LJJ = new SettingUseDataMonitor() { // from class: X.0T5m
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                return !C0TDB.LJI(this.LIZLLL.LIZ.getEditPermissionModel(), new C745370T5o(this.LIZLLL.LIZ.getCreationId()));
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                return TuplesKt.to(Boolean.valueOf(!C0TDB.LJI(this.LIZLLL.LIZ.getEditPermissionModel(), new C745370T5o(this.LIZLLL.LIZ.getCreationId()))), String.valueOf(C748930TJg.LJ(new C745360T5n(AwemePermissionDependScene.PERMISSION_SET_ITEM, this.LIZLLL.LIZ.getCreationId()), this.LIZLLL.LIZ.getEditPermissionModel())));
            }
        };
        this.LJJI = new C0TAI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [X.0TAf] */
    /* JADX WARN: Type inference failed for: r3v10, types: [X.0TBw] */
    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        boolean zIsLogin;
        Bundle bundleLIZ;
        Object next;
        C0TAC c0tac;
        Boolean boolValueOf;
        String str;
        boolean z;
        boolean z2;
        List list;
        List list2;
        List list3;
        PermissionWrapper permissionWrapper;
        int iLIZ;
        int iLIZ2;
        ReeditData reeditData;
        PaymentReeditData paymentReeditData;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            LJJIFFI();
            LoginManager loginManager = (LoginManager) this.LJIIJJI.getValue();
            if (loginManager != null) {
                loginManager.LIZJ(new C0TD6() { // from class: X.0TAe
                    @Override // X.C0TD6
                    public final void onLogin() {
                        this.LIZ.LJJII();
                    }
                });
            }
        }
        C761510TnG c761510TnG = (C761510TnG) this.LJIILLIIL.getValue();
        if (c761510TnG != null) {
            c761510TnG.LIZIZ(new ALambdaS849S0100000_18(this, 268));
        }
        C761510TnG c761510TnG2 = (C761510TnG) this.LJIILLIIL.getValue();
        if (c761510TnG2 != null) {
            bundleLIZ = c761510TnG2.LIZ();
        } else {
            bundleLIZ = null;
        }
        C747000TBv c747000TBv = this.LIZJ;
        synchronized (c747000TBv) {
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(C0TAC.class);
                if (!(obj instanceof C0TAC)) {
                    obj = null;
                }
                C0TAC c0tac2 = (C0TAC) obj;
                if (c0tac2 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof C0TAC) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof C0TAC)) {
                        next = null;
                    }
                    c0tac2 = (C0TAC) next;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (c0tac2 == null) {
                        c0tac = C747000TBv.LIZLLL;
                    } else {
                        c0tac = c0tac2;
                    }
                    ((HashMap) map).put(C0TAC.class, c0tac);
                    if (c0tac2 != null) {
                    }
                }
                C694510R5y c694510R5yLIZJ = c0tac2.LIZJ();
                if (c694510R5yLIZJ != null) {
                    c694510R5yLIZJ.observe(pageLifecycleOwner, new AObjectS288S0100000_18(this, 26));
                }
            }
        }
        this.LJIJI.observe(pageLifecycleOwner, new C431460GpB(new ALambdaS902S0100000_18(this, 354)));
        LJJIII().LIZ(new ACListenerS46S0100000_9(this, 30));
        FragmentActivity activity = this.LIZIZ.getActivity();
        com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem permissionSettingItemLJJIII = LJJIII();
        boolean zIsFromDraft = this.LIZ.getFromData().isFromDraft();
        String shootEnterFrom = this.LIZ.getMobData().getEditReportModel().getShootEnterFrom();
        BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(this.LIZ);
        ?? r16 = new C0TAY() { // from class: X.0TAf
            @Override // X.C0TAY
            public final void LIZ() {
            }

            @Override // X.C0TAY
            public final void LIZIZ() {
            }
        };
        ReeditData reeditData2 = this.LIZ.getReeditData();
        if (reeditData2 != null && (paymentReeditData = reeditData2.e) != null) {
            boolValueOf = Boolean.valueOf(paymentReeditData.isPaidVideo());
        } else {
            boolValueOf = null;
        }
        if (C0TEN.LJIILL(this.LIZ) && (reeditData = this.LIZ.getReeditData()) != null) {
            str = reeditData.a;
        } else {
            str = null;
        }
        PermissionSettingItem$onCreate$7 permissionSettingItem$onCreate$7 = new PermissionSettingItem$onCreate$7(this);
        ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(this, 269);
        if (!C0T54.LIZIZ(this.LIZ) && !C0T54.LIZJ(this.LIZ)) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        boolean zLJIIZILJ = C0TEN.LJIIZILJ(this.LIZ);
        Lazy lazy = PublishPrivacyParamsOpt.LIZ;
        if (!PublishPrivacyParamsOpt.LIZ(this.LIZ.getMobData().getEditReportModel().getShootWay()) ? !(!this.LIZ.getFromData().isFromDraft() || !C0TDB.LJII(this.LIZ.getQuickStoryModel(), new C745360T5n(AwemePermissionDependScene.PERMISSION_PANEL_SOCIAL_FROM_DRAFT, this.LIZ.getCreationId()))) : !(!this.LIZ.getFromData().isFromDraft() || !C0TDB.LJI(this.LIZ.getEditPermissionModel(), new C745360T5n(AwemePermissionDependScene.PERMISSION_PANEL_SOCIAL_FROM_DRAFT, this.LIZ.getCreationId())))) {
            z2 = true;
        } else {
            z2 = false;
        }
        C0TIN c0tin = new C0TIN(activity, permissionSettingItemLJJIII, zIsFromDraft ? 1 : 0, shootEnterFrom, baseShortVideoContextLIZ, r16, boolValueOf, str, permissionSettingItem$onCreate$7, aLambdaS849S0100000_18, boolValueOf2, zLJIIZILJ, z2, !C0TEN.LIZLLL(this.LIZ));
        this.LJIJ = c0tin;
        if (bundleLIZ != null) {
            try {
                int i = bundleLIZ.getInt("permission");
                Serializable serializable = bundleLIZ.getSerializable("excludeUserList");
                if (serializable instanceof List) {
                    list = (List) serializable;
                } else {
                    list = null;
                }
                c0tin.LIZIZ(i, bundleLIZ.getInt("allowRecommend"), list, null);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.set6.ite.PermissionSettingItem", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        C0TIN c0tin2 = this.LJIJ;
        if (c0tin2 != null) {
            c0tin2.LJIILJJIL = new C0TID() { // from class: X.0TAU
                /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
                /* JADX WARN: Removed duplicated region for block: B:52:0x00ea  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x0101  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
                /* JADX WARN: Removed duplicated region for block: B:68:0x010c  */
                @Override // X.C0TID
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(X.C747690TEm r16) {
                    /*
                        Method dump skipped, instructions count: 564
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0TAU.LIZ(X.0TEm):void");
                }
            };
        }
        if (bundleLIZ == null) {
            if (C0TEN.LJIIZILJ(this.LIZ)) {
                MutableLiveData<Pair<PermissionWrapper, C1FTD>> mutableLiveData = this.LJIJJ;
                C745360T5n c745360T5n = new C745360T5n(AwemePermissionDependScene.PERMISSION_SET_ITEM, this.LIZ.getCreationId());
                Lazy lazy2 = PublishPrivacyParamsOpt.LIZ;
                if (PublishPrivacyParamsOpt.LIZ(this.LIZ.getMobData().getEditReportModel().getShootWay())) {
                    if (C748950TJi.LIZIZ.LJIJJ(Integer.valueOf(C748930TJg.LJ(c745360T5n, this.LIZ.getEditPermissionModel())))) {
                        iLIZ2 = C748930TJg.LJ(c745360T5n, this.LIZ.getEditPermissionModel());
                    } else {
                        iLIZ2 = C0TSO.LIZ(false);
                    }
                    permissionWrapper = new PermissionWrapper(iLIZ2, null, 0, null, false, 0, C748930TJg.LIZ(c745360T5n, this.LIZ.getEditPermissionModel()));
                } else {
                    Integer numLJFF = C748930TJg.LJFF(c745360T5n, this.LIZ.getQuickStoryModel());
                    if (numLJFF != null) {
                        iLIZ = numLJFF.intValue();
                    } else {
                        iLIZ = C0TSO.LIZ(false);
                    }
                    permissionWrapper = new PermissionWrapper(iLIZ, null, 0, null, false, 0, C748930TJg.LIZJ(c745360T5n, this.LIZ.getQuickStoryModel()));
                }
                mutableLiveData.setValue(new Pair<>(permissionWrapper, new C1FTD(AwemePermissionModifierTag.PUBLISH_PAGE_INIT, this.LIZ.getCreationId(), C535410KsS.LIZIZ())));
            } else {
                this.LJIJJ.setValue(new Pair<>(this.LIZ.getEditPermissionModel().toPermissionWrapper(new C745370T5o(this.LIZ.getCreationId())), new C1FTD(AwemePermissionModifierTag.PUBLISH_PAGE_INIT, this.LIZ.getCreationId(), null)));
            }
        } else {
            MutableLiveData<Pair<PermissionWrapper, C1FTD>> mutableLiveData2 = this.LJIJJ;
            int i2 = bundleLIZ.getInt("permission");
            Serializable serializable2 = bundleLIZ.getSerializable("excludeUserList");
            if (serializable2 instanceof List) {
                list2 = (List) serializable2;
            } else {
                list2 = null;
            }
            Serializable serializable3 = bundleLIZ.getSerializable("dontShareUidList");
            if (serializable3 instanceof List) {
                list3 = (List) serializable3;
            } else {
                list3 = null;
            }
            mutableLiveData2.setValue(new Pair<>(new PermissionWrapper(i2, list2, 0, null, false, 0, list3), new C1FTD(AwemePermissionModifierTag.PUBLISH_PAGE_INIT, this.LIZ.getCreationId(), null)));
        }
        this.LJIJJ.observe(pageLifecycleOwner, new C431460GpB(new ALambdaS902S0100000_18(this, 353)));
        if (C0TEN.LJIIZILJ(this.LIZ)) {
            CloseFriendsDataService.INSTANCE.LIZJ(C382230Ery.LIZ(new ALambdaS922S0100000_38(pageLifecycleOwner, 878)), new ALambdaS902S0100000_18(this, 351));
            C1DCZ.LIZIZ.LIZLLL().LJ("initSocialCameraObservers").LIZ(pageLifecycleOwner, new ALambdaS902S0100000_18(this, 352));
        }
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) {
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        return LJJIII();
    }
}
