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
import X.C2317371Fga;
import X.C694510R5y;
import X.C718210Rzc;
import X.C745240T5b;
import X.C747000TBv;
import X.C747190TCo;
import X.C748050TFw;
import Y.AObjectS288S0100000_18;
import androidx.fragment.app.FragmentManager;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowShareSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS39S2100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AllowShareSettingItem extends BasePublishButtonSettingItem<Object> implements C0TA2 {
    public final boolean LJIILJJIL;
    public final C0TA9 LJIILL;
    public final AllowShareSettingItem LJIILLIIL;
    public final C745240T5b LJIIZILJ;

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

    /* JADX WARN: Removed duplicated region for block: B:16:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0TEY LJJIJIIJI() {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r11.LIZ
            boolean r10 = LJJIJIIJIL(r0)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r4 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r5 = 0
            r0 = 1
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r4, r5, r0, r5)
            com.ss.android.ugc.aweme.services.social.ISocialBrandService r2 = r0.socialBrandService()
            java.lang.String r1 = "分享到{social_brand}"
            r0 = 2
            java.lang.String r3 = com.ss.android.ugc.aweme.services.social.ISocialBrandService.DefaultImpls.replaceBrand$default(r2, r1, r5, r0, r5)
            com.ss.android.ugc.aweme.services.IExternalService r0 = r4.getOrNull()
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.services.external.IABTestService r0 = r0.abTestService()
            java.lang.String r3 = r0.shareToDailyText()
        L27:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi r0 = r11.LIZIZ
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            r0 = 2131845751(0x7f116277, float:1.9324932E38)
            java.lang.String r0 = r1.getString(r0)
            r2.append(r0)
            r2.append(r3)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.0TBu r6 = new X.0TBu
            r0 = 2131241544(0x7f082a48, float:1.8099454E38)
            r6.<init>(r0)
            X.0TEZ r7 = new X.0TEZ
            X.0TEb r0 = new X.0TEb
            r0.<init>(r4)
            r3 = 6
            r7.<init>(r0, r5, r3)
            if (r10 == 0) goto L8c
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            X.0TCo r2 = r0.getPublishAdvanceSettingManagerProxy()
            if (r2 == 0) goto L8c
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r11.LIZ
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r1 = X.C718210Rzc.LIZ(r0)
            com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi r0 = r11.LIZIZ
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            java.lang.String r1 = r2.LJIIIZ(r0, r1)
            if (r1 == 0) goto L8c
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1)
            if (r0 == 0) goto L8c
            X.0TEZ r8 = new X.0TEZ
            X.0TEb r0 = new X.0TEb
            r0.<init>(r1)
            r8.<init>(r0, r5, r3)
        L81:
            X.0TEb r9 = new X.0TEb
            r9.<init>(r4)
            X.0TEY r5 = new X.0TEY
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
        L8c:
            r8 = r5
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowShareSettingItem.LJJIJIIJI():X.0TEY");
    }

    public static boolean LJJIJIIJIL(PublishData publishData) {
        C747190TCo publishAdvanceSettingManagerProxy = PrivacyPermissionService.LIZIZ.getPublishAdvanceSettingManagerProxy();
        if (publishAdvanceSettingManagerProxy != null && publishAdvanceSettingManagerProxy.LJIILJJIL(C718210Rzc.LIZ(publishData))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0T5b] */
    public AllowShareSettingItem(C0TDI params) {
        boolean z;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LIZIZ.getPageType() != PageApi.PageType.PUBLISH_PAGE) {
            z = true;
        } else {
            z = false;
        }
        this.LJIILJJIL = z;
        this.LJIILL = new C0TA9(PublishSettingName.ALLOW_SHARE, new C0TB8() { // from class: X.0TBC
            {
                SettingGroup settingGroup = SettingGroup.AREA_2;
            }
        });
        this.LJIILLIIL = this;
        this.LJIIZILJ = new SettingUseDataMonitor() { // from class: X.0T5b
            /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Pair<java.lang.Boolean, java.lang.String> LIZ() {
                /*
                    r2 = this;
                    com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowShareSettingItem r0 = r2.LIZLLL
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r0.LIZ
                    boolean r0 = com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowShareSettingItem.LJJIJIIJIL(r0)
                    if (r0 == 0) goto L36
                    com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowShareSettingItem r0 = r2.LIZLLL
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r0.LIZ
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r0.getEditPermissionModel()
                    java.lang.String r1 = r0.getShareToDailyType()
                    java.lang.String r0 = "1"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    r1 = 1
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L36
                L21:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowShareSettingItem r0 = r2.LIZLLL
                    com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r0.LIZ
                    com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r0.getEditPermissionModel()
                    java.lang.String r0 = r0.getShareToDailyType()
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    return r0
                L36:
                    r1 = 0
                    goto L21
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C745240T5b.LIZ():kotlin.Pair");
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                if (AllowShareSettingItem.LJJIJIIJIL(this.LIZLLL.LIZ) && (!Intrinsics.areEqual(this.LIZLLL.LIZ.getEditPermissionModel().getShareToDailyType(), ProfileManager.VERSION))) {
                    return true;
                }
                return false;
            }
        };
    }

    public final void LJJIJIL(C0TFA c0tfa) {
        String shareToDailyType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0tfa.LIZ);
        String str = "";
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        String shareToDailyType2 = this.LIZ.getEditPermissionModel().getShareToDailyType();
        if (shareToDailyType2 != null) {
            str = shareToDailyType2;
        }
        LightningMobKt.LIZIZ("allow_share", new ALambdaS39S2100000_18(this, str, strRelease, 10));
        this.LIZ.getEditPermissionModel().setShareToDailyType(strRelease);
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser != null && currentUser.isSecret() && PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() && (shareToDailyType = this.LIZ.getEditPermissionModel().getShareToDailyType()) != null) {
            C748050TFw.LIZ.LIZLLL(shareToDailyType);
        }
        LJJIII(LJJIJIIJI());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        ?? next;
        C0TAC c0tac;
        C0TA2 c0ta2;
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        C747190TCo publishAdvanceSettingManagerProxy = PrivacyPermissionService.LIZIZ.getPublishAdvanceSettingManagerProxy();
        if (publishAdvanceSettingManagerProxy != null && publishAdvanceSettingManagerProxy.LJIILJJIL(C718210Rzc.LIZ(this.LIZ))) {
            if (this.LIZ.getEditPermissionModel().getShareToDailyType() == null) {
                this.LIZ.getEditPermissionModel().setShareToDailyType("0");
            }
        } else {
            this.LIZ.getEditPermissionModel().setShareToDailyType(ProfileManager.VERSION);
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
                    c694510R5yLIZJ.observe(pageLifecycleOwner, new AObjectS288S0100000_18(this, 25));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x004a  */
    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition r12) {
        /*
            r11 = this;
            java.lang.String r0 = "position"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            X.0TFw r0 = X.C748050TFw.LIZ
            X.C748050TFw.LJJ()
            android.app.Application r3 = X.C2317371Fga.LIZ
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            com.ss.android.ugc.aweme.profile.model.User r5 = r0.getCurUser()
            boolean r10 = r5.isSecret()
            X.0T5o r6 = new X.0T5o
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r11.LIZ
            java.lang.String r0 = r0.getCreationId()
            r6.<init>(r0)
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r11.LIZ
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r0.getEditPermissionModel()
            boolean r0 = X.C0TDB.LJI(r0, r6)
            r4 = 2
            r9 = 1
            if (r0 != 0) goto L4a
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r11.LIZ
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r2 = r0.getEditPermissionModel()
            java.lang.Integer[] r1 = new java.lang.Integer[r9]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r8 = 0
            r1[r8] = r0
            boolean r0 = X.C0TDB.LJIIIZ(r2, r1, r6)
            if (r0 == 0) goto L4b
        L4a:
            r8 = 1
        L4b:
            com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r0 = r11.LIZ
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
            com.ss.ugc.aweme.creative.ChargeContentModel r0 = r0.getChargeInfo()
            boolean r7 = com.ss.ugc.aweme.extention.ChargeContentModelExtKt.isPaidToWatchEnabled(r0)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r6 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            r2 = 0
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r6, r2, r9, r2)
            com.ss.android.ugc.aweme.services.social.ISocialBrandService r1 = r0.socialBrandService()
            r0 = 2131853763(0x7f1181c3, float:1.9341182E38)
            java.lang.String r4 = com.ss.android.ugc.aweme.services.social.ISocialBrandService.DefaultImpls.replaceBrand$default(r1, r0, r2, r4, r2)
            com.ss.android.ugc.aweme.services.IExternalService r0 = r6.getOrNull()
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.services.external.IABTestService r0 = r0.abTestService()
            java.lang.String r4 = r0.shareToDailyText()
        L79:
            if (r10 == 0) goto Lf2
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi r0 = r11.LIZIZ
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            r0 = 2131848366(0x7f116cae, float:1.9330236E38)
            java.lang.String r0 = r1.getString(r0)
            r2.append(r0)
            r2.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        L96:
            java.lang.Boolean r0 = r5.allowShare
            if (r0 == 0) goto Lbb
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 != 0) goto Lbb
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi r0 = r11.LIZIZ
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            r0 = 2131834802(0x7f1137b2, float:1.9302725E38)
            java.lang.String r0 = r1.getString(r0)
            r2.append(r0)
            r2.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        Lbb:
            if (r8 == 0) goto Ld8
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi r0 = r11.LIZIZ
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            r0 = 2131848204(0x7f116c0c, float:1.9329907E38)
            java.lang.String r0 = r1.getString(r0)
            r2.append(r0)
            r2.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        Ld8:
            if (r7 == 0) goto Lec
            com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi r0 = r11.LIZIZ
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            r0 = 2131846682(0x7f11661a, float:1.932682E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        Lec:
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory$ToastScene r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.ToastScene.PUBLISH
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZLLL(r3, r1, r0)
            return
        Lf2:
            java.lang.String r1 = ""
            goto L96
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AllowShareSettingItem.LJJIIZ(com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition):void");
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
        String shareToDailyType = this.LIZ.getEditPermissionModel().getShareToDailyType();
        int i2 = 0;
        if (shareToDailyType != null && shareToDailyType.length() != 0) {
            try {
                i2 = Integer.parseInt(shareToDailyType);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.all12", "safpaint3", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        List<C0TFA> listLIZIZ = c0td8.LIZIZ(i2);
        ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 343);
        AFLambdaS375S0000000_18 aFLambdaS375S0000000_18 = AFLambdaS375S0000000_18.get$arr$(143);
        AFLambdaS375S0000000_18 aFLambdaS375S0000000_182 = AFLambdaS375S0000000_18.get$arr$(144);
        c0tff.getClass();
        C0TFF.LIZ(supportFragmentManager, "谁可以转发该视频", listLIZIZ, aLambdaS902S0100000_18, -1, aFLambdaS375S0000000_18, aFLambdaS375S0000000_182);
    }
}
