package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0T54;
import X.C0TA2;
import X.C0TA9;
import X.C0TAC;
import X.C0TB8;
import X.C0TDB;
import X.C0TDI;
import X.C0TEX;
import X.C0TEZ;
import X.C2268221DjV;
import X.C694510R5y;
import X.C718210Rzc;
import X.C745290T5g;
import X.C746990TBu;
import X.C747000TBv;
import X.C747190TCo;
import X.C747570TEa;
import X.C747580TEb;
import Y.AObjectS288S0100000_18;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fastpublish.LightningMobKt;
import com.ss.android.ugc.aweme.privacy.AdvanceSettingType;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDownloadSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AllowDownloadSettingItem extends BasePublishSwitchSettingItem<Object> implements C0TA2 {
    public final C0TA9 LJIIL;
    public final AllowDownloadSettingItem LJIILIIL;
    public final C745290T5g LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final C0TEX LJJIIJ() {
        return LJJIJIIJI();
    }

    public final C0TEX LJJIJIIJI() {
        boolean z;
        FragmentActivity activity;
        int i;
        boolean zLJJIJIL = LJJIJIL(this.LIZ);
        boolean zAllowDownload = PrivacyPermissionService.LIZIZ.allowDownload(this.LIZ.getEditPermissionModel().getDownloadType());
        C746990TBu c746990TBu = new C746990TBu(R.drawable.__res_0x7f082a41);
        C0TEZ c0tez = new C0TEZ(new C747570TEa(R.string.__res_0x7f1105b6), null, 6);
        if (zLJJIJIL && zAllowDownload) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.getActivity().getString(R.string.__res_0x7f1105b6));
        if (zLJJIJIL && zAllowDownload) {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f11871c;
        } else {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f118713;
        }
        sb.append(activity.getString(i));
        return new C0TEX(c746990TBu, c0tez, null, null, z, new C747580TEb(StringBuilderCache.release(sb)), zLJJIJIL, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0T5g] */
    public AllowDownloadSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIL = new C0TA9(PublishSettingName.ALLOW_DOWNLOAD, new C0TB8() { // from class: X.0TBA
            {
                SettingGroup settingGroup = SettingGroup.AREA_2;
            }
        });
        this.LJIILIIL = this;
        this.LJIILJJIL = new SettingUseDataMonitor() { // from class: X.0T5g
            /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Pair<java.lang.Boolean, java.lang.String> LIZ() {
                /*
                    r2 = this;
                    com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDownloadSettingItem r0 = r2.LIZLLL
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r0.LIZ
                    boolean r0 = com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDownloadSettingItem.LJJIJIL(r0)
                    if (r0 == 0) goto L29
                    com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDownloadSettingItem r0 = r2.LIZLLL
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r0.LIZ
                    com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r0.getEditPermissionModel()
                    java.lang.String r0 = r0.getDownloadType()
                    boolean r0 = r1.allowDownload(r0)
                    if (r0 == 0) goto L29
                    r0 = 1
                L1f:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                    r0 = 0
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    return r0
                L29:
                    r0 = 0
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C745290T5g.LIZ():kotlin.Pair");
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                if (AllowDownloadSettingItem.LJJIJIL(this.LIZLLL.LIZ)) {
                    if (PrivacyPermissionService.LIZIZ.allowDownload(this.LIZLLL.LIZ.getEditPermissionModel().getDownloadType())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    public static boolean LJJIJIL(PublishData publishData) {
        C747190TCo publishAdvanceSettingManagerProxy = PrivacyPermissionService.LIZIZ.getPublishAdvanceSettingManagerProxy();
        if (publishAdvanceSettingManagerProxy != null && publishAdvanceSettingManagerProxy.LIZJ(C718210Rzc.LIZ(publishData))) {
            return true;
        }
        return false;
    }

    public static boolean LJJIJL(BaseShortVideoContext baseShortVideoContext) {
        if (C2268221DjV.LIZ().getAccountService().isSecret() || C0TDB.LJFF(baseShortVideoContext, null) || C0TDB.LJIIJ(baseShortVideoContext, new Integer[]{2})) {
            return true;
        }
        return false;
    }

    public final void LJJIJIIJIL(boolean z) {
        C747190TCo publishAdvanceSettingManagerProxy;
        LightningMobKt.LIZIZ("allow_download", new ALambdaS88S0110000_18(this, z, 9));
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.getPublishAdvanceSettingManagerProxy() != null && (publishAdvanceSettingManagerProxy = privacyPermissionService.getPublishAdvanceSettingManagerProxy()) != null) {
            publishAdvanceSettingManagerProxy.LJI(C718210Rzc.LIZ(this.LIZ), z);
        }
        privacyPermissionService.logPrivacyPermission("高级设置，下载修改", C718210Rzc.LIZ(this.LIZ));
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final void LJJIIZI(DisplayPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        if (C2268221DjV.LIZ().getAccountService().isSecret()) {
            CreativeStyleToastFactory.LJ(this.LIZIZ.getActivity(), R.string.__res_0x7f116cac, CreativeStyleToastFactory.ToastScene.PUBLISH);
        } else if (ChargeContentModelExtKt.isPaidToWatchEnabled(this.LIZ.getPublishModel().getChargeInfo())) {
            CreativeStyleToastFactory.LJ(this.LIZIZ.getActivity(), R.string.__res_0x7f116618, CreativeStyleToastFactory.ToastScene.PUBLISH);
        } else {
            CreativeStyleToastFactory.LJ(this.LIZIZ.getActivity(), R.string.__res_0x7f1165d0, CreativeStyleToastFactory.ToastScene.PUBLISH);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        ?? next;
        C0TAC c0tac;
        C0TA2 c0ta2;
        String str;
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        if (C0T54.LIZLLL(this.LIZ)) {
            BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(this.LIZ);
            if (baseShortVideoContextLIZ.getEditPermissionModel().getDownloadType() == null) {
                EditPermissionModel editPermissionModel = baseShortVideoContextLIZ.getEditPermissionModel();
                if ((LJJIJL(baseShortVideoContextLIZ) && !PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) || LJJIJL(baseShortVideoContextLIZ)) {
                    str = "3";
                } else {
                    str = "0";
                }
                editPermissionModel.setDownloadType(str);
            }
        }
        C747000TBv c747000TBv = this.LIZJ;
        synchronized (c747000TBv) {
            C0TAC c0tac2 = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(C0TAC.class);
                if (!(obj instanceof C0TAC)) {
                    obj = null;
                }
                C0TAC c0tac3 = (C0TAC) obj;
                if (c0tac3 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof C0TAC) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof C0TAC) {
                        c0tac2 = next;
                    }
                    c0tac = c0tac2;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (c0tac == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = c0tac;
                    }
                    ((HashMap) map).put(C0TAC.class, c0ta2);
                    if (c0tac == null) {
                        return;
                    }
                } else {
                    c0tac = c0tac3;
                }
                C694510R5y c694510R5yLIZJ = c0tac.LIZJ();
                if (c694510R5yLIZJ != null) {
                    c694510R5yLIZJ.observe(pageLifecycleOwner, new AObjectS288S0100000_18(this, 22));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final boolean LJJIIZ(DisplayPosition position, boolean z) {
        Intrinsics.checkNotNullParameter(position, "position");
        FragmentManager supportFragmentManager = this.LIZIZ.getActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (z) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.isVisibleAndPermissionDecoupled() && privacyPermissionService.isNonPublicProduction(C718210Rzc.LIZ(this.LIZ)) && !privacyPermissionService.hasShowPrivateDownloadGuide()) {
                PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                privacyPermissionService2.setShowPrivateDownloadGuide(true);
                CreativeMonitorExperiment.LJII("allow_download_notify_show", new ALambdaS902S0100000_18(this, 335));
                privacyPermissionService2.showPermissionAlertDialog(supportFragmentManager, privacyPermissionService2.getPermissionAlertDialogParam(this.LIZIZ.getActivity(), AdvanceSettingType.DOWNLOAD), new ALambdaS902S0100000_18(this, 337));
                return false;
            }
        }
        LJJIJIIJIL(z);
        return true;
    }
}
