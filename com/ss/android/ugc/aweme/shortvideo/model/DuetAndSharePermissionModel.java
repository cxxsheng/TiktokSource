package com.ss.android.ugc.aweme.shortvideo.model;

import X.C0TD8;
import X.C0TFA;
import X.C0TFF;
import X.C0TIK;
import X.C2317371Fga;
import X.C746740TAv;
import X.C746760TAx;
import X.C747190TCo;
import X.C748050TFw;
import android.app.Dialog;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fastpublish.LightningMobKt;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishSettingType;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishSettingPanel;
import com.ss.android.ugc.aweme.shortvideo.ui.ShareToDailyPermissionDialog;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS39S2100000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DuetAndSharePermissionModel {
    public static final Companion Companion = new Companion();
    public final Context context;
    public boolean isFromEditPage;
    public final C746760TAx mDTInsulateUtil;
    public final FragmentManager mFragmentManager;
    public final BaseShortVideoContext shortVideoContext;

    public static final class Companion {
    }

    public final boolean LJFF() {
        return this.isFromEditPage;
    }

    public final void LJ() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null) {
            C0TFF c0tff = ShareToDailyPermissionDialog.Companion;
            List<C0TFA> listLIZIZ = C0TD8.LIZ.LIZIZ(LJII(this.shortVideoContext.getEditPermissionModel().getDuetType()));
            ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 150);
            int iLIZ = this.mDTInsulateUtil.LIZ();
            ALambdaS902S0100000_18 aLambdaS902S0100000_182 = new ALambdaS902S0100000_18(this, 151);
            ALambdaS902S0100000_18 aLambdaS902S0100000_183 = new ALambdaS902S0100000_18(this, 152);
            c0tff.getClass();
            C0TFF.LIZ(fragmentManager, "谁可以合拍该视频", listLIZIZ, aLambdaS902S0100000_18, iLIZ, aLambdaS902S0100000_182, aLambdaS902S0100000_183);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ() {
        /*
            r11 = this;
            android.content.Context r0 = r11.context
            java.lang.String r6 = ""
            if (r0 != 0) goto L7
            return r6
        L7:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            com.ss.android.ugc.aweme.profile.model.User r5 = r0.getCurUser()
            boolean r10 = r5.isSecret()
            r5.isGovMediaVip()
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r11.shortVideoContext
            r8 = 0
            boolean r0 = X.C0TDB.LJFF(r0, r8)
            r9 = 1
            r3 = 2
            if (r0 != 0) goto L36
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r2 = r11.shortVideoContext
            java.lang.Integer[] r1 = new java.lang.Integer[r9]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r7 = 0
            r1[r7] = r0
            boolean r0 = X.C0TDB.LJIIJ(r2, r1)
            if (r0 == 0) goto L37
        L36:
            r7 = 1
        L37:
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r11.shortVideoContext
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
            com.ss.ugc.aweme.creative.ChargeContentModel r0 = r0.getChargeInfo()
            boolean r4 = com.ss.ugc.aweme.extention.ChargeContentModelExtKt.isPaidToWatchEnabled(r0)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r2 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r2, r8, r9, r8)
            com.ss.android.ugc.aweme.services.social.ISocialBrandService r1 = r0.socialBrandService()
            r0 = 2131853763(0x7f1181c3, float:1.9341182E38)
            java.lang.String r3 = com.ss.android.ugc.aweme.services.social.ISocialBrandService.DefaultImpls.replaceBrand$default(r1, r0, r8, r3, r8)
            com.ss.android.ugc.aweme.services.IExternalService r0 = r2.getOrNull()
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.services.external.IABTestService r0 = r0.abTestService()
            java.lang.String r3 = r0.shareToDailyText()
        L64:
            if (r10 == 0) goto L7d
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            android.content.Context r1 = r11.context
            r0 = 2131848366(0x7f116cae, float:1.9330236E38)
            java.lang.String r0 = r1.getString(r0)
            r2.append(r0)
            r2.append(r3)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        L7d:
            java.lang.Boolean r0 = r5.allowShare
            if (r0 == 0) goto L9e
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 != 0) goto L9e
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            android.content.Context r1 = r11.context
            r0 = 2131834802(0x7f1137b2, float:1.9302725E38)
            java.lang.String r0 = r1.getString(r0)
            r2.append(r0)
            r2.append(r3)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        L9e:
            if (r7 == 0) goto Lb7
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            android.content.Context r1 = r11.context
            r0 = 2131848204(0x7f116c0c, float:1.9329907E38)
            java.lang.String r0 = r1.getString(r0)
            r2.append(r0)
            r2.append(r3)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        Lb7:
            if (r4 == 0) goto Lc7
            android.content.Context r1 = r11.context
            r0 = 2131846682(0x7f11661a, float:1.932682E38)
            java.lang.String r6 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
        Lc7:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.model.DuetAndSharePermissionModel.LIZIZ():java.lang.String");
    }

    public final C746740TAv LIZJ() {
        boolean zM;
        BaseShortVideoContext baseShortVideoContext = this.shortVideoContext;
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            zM = ((VideoPublishEditModel) baseShortVideoContext).isSocialExpressStory();
        } else if (baseShortVideoContext instanceof CreationData) {
            zM = CreationReviewerExtKt.m((CreationData) baseShortVideoContext);
        } else {
            zM = false;
        }
        String string = null;
        if (zM) {
            return null;
        }
        C747190TCo publishAdvanceSettingManagerProxy = PrivacyPermissionService.LIZIZ.getPublishAdvanceSettingManagerProxy();
        if (publishAdvanceSettingManagerProxy != null && publishAdvanceSettingManagerProxy.LJIILJJIL(this.shortVideoContext)) {
            if (this.shortVideoContext.getEditPermissionModel().getShareToDailyType() == null) {
                this.shortVideoContext.getEditPermissionModel().setShareToDailyType("0");
            }
        } else {
            this.shortVideoContext.getEditPermissionModel().setShareToDailyType(ProfileManager.VERSION);
        }
        IExternalService.Companion companion = IExternalService.Companion;
        String strReplaceBrand$default = ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(companion, null, 1, null).socialBrandService(), "分享到{social_brand}", (Map) null, 2, (Object) null);
        IExternalService orNull = companion.getOrNull();
        if (orNull != null) {
            strReplaceBrand$default = orNull.abTestService().shareToDailyText();
        }
        StringBuilder sb = StringBuilderCache.get();
        Context context = this.context;
        if (context != null) {
            string = context.getString(R.string.__res_0x7f116277);
        }
        sb.append(string);
        sb.append(strReplaceBrand$default);
        String strRelease = StringBuilderCache.release(sb);
        C746740TAv c746740TAv = new C746740TAv(PublishSettingType.SHARE_TO_DAILY, strRelease, strRelease, R.drawable.__res_0x7f082a48, false, AFLambdaS375S0000000_18.get$arr$(72));
        c746740TAv.LJII = this.shortVideoContext;
        c746740TAv.LJI = new ALambdaS849S0100000_18(this, 124);
        return c746740TAv;
    }

    public final void LJIIIIZZ(boolean z) {
        this.isFromEditPage = z;
    }

    public static String LIZLLL(String str) {
        if (Intrinsics.areEqual("3", str)) {
            return "friends";
        }
        if (Intrinsics.areEqual(ProfileManager.VERSION, str)) {
            return "private";
        }
        return "public";
    }

    public static int LJII(String str) throws NumberFormatException {
        int i = 0;
        if (str != null && str.length() > 0) {
            try {
                i = Integer.parseInt(str);
                return i;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mo.due11", "safpaint3", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        return i;
    }

    public final void LIZ(boolean z) {
        PublishSettingPanel publishSettingPanel;
        Dialog dialog;
        if (z && (publishSettingPanel = this.mDTInsulateUtil.LIZ) != null && (dialog = publishSettingPanel.getDialog()) != null && dialog.isShowing()) {
            publishSettingPanel.dismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C0TFA r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.context
            r4 = 1
            if (r0 == 0) goto L9b
            androidx.fragment.app.FragmentManager r0 = r6.mFragmentManager
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r1.isVisibleAndPermissionDecoupled()
            if (r0 == 0) goto L9b
            java.lang.String r2 = "1"
            if (r8 != r4) goto L66
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r6.shortVideoContext
            boolean r0 = r1.isNonPublicProduction(r0)
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r6.shortVideoContext
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r0.getEditPermissionModel()
            java.lang.String r0 = r0.getShareToDailyType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L9b
            int r0 = r7.LIZ
            if (r0 == r4) goto L9b
            boolean r0 = r1.hasShowPrivateShareGuide()
            if (r0 != 0) goto L9b
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r2 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            r2.setShowPrivateShareGuide(r4)
            android.content.Context r1 = r6.context
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.ss.android.ugc.aweme.privacy.AdvanceSettingType r0 = com.ss.android.ugc.aweme.privacy.AdvanceSettingType.DAILY
            X.0TFS r5 = r2.getPermissionAlertDialogParam(r1, r0)
        L47:
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r3 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            androidx.fragment.app.FragmentManager r2 = r6.mFragmentManager
            kotlin.jvm.internal.ALambdaS69S0201000_18 r1 = new kotlin.jvm.internal.ALambdaS69S0201000_18
            r0 = 4
            r1.<init>(r6, r7, r8, r0)
            r3.showPermissionAlertDialog(r2, r5, r1)
            if (r8 != r4) goto L63
            java.lang.String r2 = "allow_share_notify_show"
        L58:
            kotlin.jvm.internal.ALambdaS902S0100000_18 r1 = new kotlin.jvm.internal.ALambdaS902S0100000_18
            r0 = 154(0x9a, float:2.16E-43)
            r1.<init>(r6, r0)
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r2, r1)
            return
        L63:
            java.lang.String r2 = "allow_duet_notify_show"
            goto L58
        L66:
            if (r8 != 0) goto L9b
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r6.shortVideoContext
            boolean r0 = r1.isNonPublicProduction(r0)
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r6.shortVideoContext
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r0 = r0.getEditPermissionModel()
            java.lang.String r0 = r0.getDuetType()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L9b
            int r0 = r7.LIZ
            if (r0 == r4) goto L9b
            boolean r0 = r1.hasShowPrivateDuetGuide()
            if (r0 != 0) goto L9b
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r2 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            r2.setShowPrivateDuetGuide(r4)
            android.content.Context r1 = r6.context
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.ss.android.ugc.aweme.privacy.AdvanceSettingType r0 = com.ss.android.ugc.aweme.privacy.AdvanceSettingType.DUET
            X.0TFS r5 = r2.getPermissionAlertDialogParam(r1, r0)
            goto L47
        L9b:
            r6.LJIIIZ(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.model.DuetAndSharePermissionModel.LJI(X.0TFA, int):void");
    }

    public final void LJIIIZ(C0TFA c0tfa, int i) throws NumberFormatException {
        String duetType;
        String shareToDailyType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0tfa.LIZ);
        String str = "";
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        if (i == 1) {
            String shareToDailyType2 = this.shortVideoContext.getEditPermissionModel().getShareToDailyType();
            if (shareToDailyType2 != null) {
                str = shareToDailyType2;
            }
            LightningMobKt.LIZIZ("allow_share", new ALambdaS39S2100000_18(this, str, strRelease, 6));
            this.shortVideoContext.getEditPermissionModel().setShareToDailyType(strRelease);
        } else {
            String duetType2 = this.shortVideoContext.getEditPermissionModel().getDuetType();
            if (duetType2 != null) {
                str = duetType2;
            }
            if (i == 0) {
                LightningMobKt.LIZIZ("allow_duet", new ALambdaS39S2100000_18(this, str, strRelease, 5));
            } else {
                LightningMobKt.LIZIZ("allow_share", new ALambdaS39S2100000_18(this, str, strRelease, 6));
            }
            this.shortVideoContext.getEditPermissionModel().setDuetType(strRelease);
        }
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser != null && currentUser.isSecret() && PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) {
            EditPermissionModel editPermissionModel = this.shortVideoContext.getEditPermissionModel();
            if (editPermissionModel != null && (shareToDailyType = editPermissionModel.getShareToDailyType()) != null) {
                C748050TFw.LIZ.LIZLLL(shareToDailyType);
            }
            EditPermissionModel editPermissionModel2 = this.shortVideoContext.getEditPermissionModel();
            if (editPermissionModel2 != null && (duetType = editPermissionModel2.getDuetType()) != null) {
                C748050TFw.LIZ.LIZJ(duetType);
            }
        }
        this.mDTInsulateUtil.LJ();
    }

    public DuetAndSharePermissionModel(BaseShortVideoContext shortVideoContext, FragmentManager fragmentManager, Context context, C746760TAx mDTInsulateUtil) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(mDTInsulateUtil, "mDTInsulateUtil");
        this.shortVideoContext = shortVideoContext;
        this.mFragmentManager = fragmentManager;
        this.context = context;
        this.mDTInsulateUtil = mDTInsulateUtil;
    }
}
