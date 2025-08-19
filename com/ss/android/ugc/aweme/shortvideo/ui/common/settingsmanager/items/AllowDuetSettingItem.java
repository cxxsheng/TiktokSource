package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0TA2;
import X.C0TA9;
import X.C0TAC;
import X.C0TB8;
import X.C0TD8;
import X.C0TDI;
import X.C0TEY;
import X.C0TFA;
import X.C0TFF;
import X.C0TIK;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C694510R5y;
import X.C718210Rzc;
import X.C745230T5a;
import X.C747000TBv;
import X.C747190TCo;
import X.C748050TFw;
import Y.AObjectS288S0100000_18;
import androidx.fragment.app.FragmentManager;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fastpublish.LightningMobKt;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.ShareToDailyPermissionDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDuetSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS39S2100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AllowDuetSettingItem extends BasePublishButtonSettingItem<Object> implements C0TA2 {
    public final boolean LJIILJJIL;
    public final C0TA9 LJIILL;
    public final AllowDuetSettingItem LJIILLIIL;
    public final C745230T5a LJIIZILJ;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final C0TEY LJJIIJZLJL() {
        return LJJIJIIJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0TEY LJJIJIIJI() {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r13.LIZ
            boolean r12 = LJJIJIIJIL(r0)
            X.0TEY r7 = new X.0TEY
            X.0TBu r8 = new X.0TBu
            r0 = 2131241538(0x7f082a42, float:1.8099442E38)
            r8.<init>(r0)
            X.0TEZ r9 = new X.0TEZ
            X.0TEa r0 = new X.0TEa
            r5 = 2131845717(0x7f116255, float:1.9324863E38)
            r0.<init>(r5)
            r6 = 0
            r4 = 6
            r9.<init>(r0, r6, r4)
            X.0TEZ r10 = new X.0TEZ
            X.0TEb r3 = new X.0TEb
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            X.0TCo r2 = r0.getPublishAdvanceSettingManagerProxy()
            if (r2 == 0) goto L4c
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r13.LIZ
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r1 = X.C718210Rzc.LIZ(r0)
            com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi r0 = r13.LIZIZ
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            java.lang.String r0 = r2.LJIILIIL(r0, r1)
            if (r0 == 0) goto L4c
        L3d:
            r3.<init>(r0)
            r10.<init>(r3, r6, r4)
            X.0TEa r11 = new X.0TEa
            r11.<init>(r5)
            r7.<init>(r8, r9, r10, r11, r12)
            return r7
        L4c:
            java.lang.String r0 = ""
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDuetSettingItem.LJJIJIIJI():X.0TEY");
    }

    public static boolean LJJIJIIJIL(PublishData publishData) {
        C747190TCo publishAdvanceSettingManagerProxy = PrivacyPermissionService.LIZIZ.getPublishAdvanceSettingManagerProxy();
        if (publishAdvanceSettingManagerProxy != null && publishAdvanceSettingManagerProxy.LJ(C718210Rzc.LIZ(publishData))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0T5a] */
    public AllowDuetSettingItem(C0TDI params) {
        boolean z;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LIZIZ.getPageType() != PageApi.PageType.PUBLISH_PAGE) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILJJIL = z;
        this.LJIILL = new C0TA9(PublishSettingName.ALLOW_DUET, new C0TB8() { // from class: X.0TBB
            {
                SettingGroup settingGroup = SettingGroup.AREA_2;
            }
        });
        this.LJIILLIIL = this;
        this.LJIIZILJ = new SettingUseDataMonitor() { // from class: X.0T5a
            /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Pair<java.lang.Boolean, java.lang.String> LIZ() {
                /*
                    r2 = this;
                    com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDuetSettingItem r0 = r2.LIZLLL
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r0.LIZ
                    boolean r0 = com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDuetSettingItem.LJJIJIIJIL(r0)
                    if (r0 == 0) goto L36
                    com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDuetSettingItem r0 = r2.LIZLLL
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r0.LIZ
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r0.getEditPermissionModel()
                    java.lang.String r1 = r0.getDuetType()
                    java.lang.String r0 = "1"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    r1 = 1
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L36
                L21:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowDuetSettingItem r0 = r2.LIZLLL
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r0.LIZ
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r0.getEditPermissionModel()
                    java.lang.String r0 = r0.getDuetType()
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    return r0
                L36:
                    r1 = 0
                    goto L21
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C745230T5a.LIZ():kotlin.Pair");
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                if (AllowDuetSettingItem.LJJIJIIJIL(this.LIZLLL.LIZ) && (!Intrinsics.areEqual(this.LIZLLL.LIZ.getEditPermissionModel().getDuetType(), ProfileManager.VERSION))) {
                    return true;
                }
                return false;
            }
        };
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
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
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
                    c694510R5yLIZJ.observe(pageLifecycleOwner, new AObjectS288S0100000_18(this, 24));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final void LJJIIZ(DisplayPosition position) {
        int i;
        Intrinsics.checkNotNullParameter(position, "position");
        if (C2268221DjV.LIZ().getAccountService().isSecret()) {
            i = R.string.__res_0x7f116cad;
        } else if (C2268221DjV.LIZ().getAccountService().getCurUser().isGovMediaVip()) {
            i = R.string.__res_0x7f1137b1;
        } else if (ChargeContentModelExtKt.isPaidToWatchEnabled(this.LIZ.getPublishModel().getChargeInfo())) {
            i = R.string.__res_0x7f116619;
        } else {
            i = R.string.__res_0x7f116c0b;
        }
        CreativeStyleToastFactory.LJ(this.LIZIZ.getActivity(), i, CreativeStyleToastFactory.ToastScene.PUBLISH);
    }

    public final void LJJIJIL(C0TFA c0tfa) {
        String duetType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0tfa.LIZ);
        String str = "";
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        String duetType2 = this.LIZ.getEditPermissionModel().getDuetType();
        if (duetType2 != null) {
            str = duetType2;
        }
        LightningMobKt.LIZIZ("allow_duet", new ALambdaS39S2100000_18(this, str, strRelease, 9));
        this.LIZ.getEditPermissionModel().setDuetType(strRelease);
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser != null && currentUser.isSecret() && PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() && (duetType = this.LIZ.getEditPermissionModel().getDuetType()) != null) {
            C748050TFw.LIZ.LIZJ(duetType);
        }
        LJJIII(LJJIJIIJI());
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    public final void LJJIIZI(DisplayPosition position, int i) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(position, "position");
        C748050TFw c748050TFw = C748050TFw.LIZ;
        C748050TFw.LJJ();
        C0TFF c0tff = ShareToDailyPermissionDialog.Companion;
        FragmentManager supportFragmentManager = this.LIZIZ.getActivity().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        C0TD8 c0td8 = C0TD8.LIZ;
        String duetType = this.LIZ.getEditPermissionModel().getDuetType();
        int i2 = 0;
        if (duetType != null && duetType.length() != 0) {
            try {
                i2 = Integer.parseInt(duetType);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.all13", "safpaint3", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        List<C0TFA> listLIZIZ = c0td8.LIZIZ(i2);
        ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 340);
        AFLambdaS375S0000000_18 aFLambdaS375S0000000_18 = AFLambdaS375S0000000_18.get$arr$(141);
        AFLambdaS375S0000000_18 aFLambdaS375S0000000_182 = AFLambdaS375S0000000_18.get$arr$(142);
        c0tff.getClass();
        C0TFF.LIZ(supportFragmentManager, "谁可以合拍该视频", listLIZIZ, aLambdaS902S0100000_18, -1, aFLambdaS375S0000000_18, aFLambdaS375S0000000_182);
    }
}
