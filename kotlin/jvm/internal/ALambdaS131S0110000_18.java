package kotlin.jvm.internal;

import X.C0TD8;
import X.C0TDB;
import X.C0TDF;
import X.C0TFA;
import X.C0TFF;
import X.C1027220cjF;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C746760TAx;
import X.C748050TFw;
import X.C760580Tll;
import X.InterfaceC741680SwN;
import X.InterfaceC751640TTr;
import X.InterfaceC761440Tn9;
import X.InterfaceC771110U6o;
import android.app.Application;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIEditConflictExtra;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.InfiniAIEditConflictType;
import com.ss.android.ugc.aweme.shortvideo.model.DuetAndSharePermissionModel;
import com.ss.android.ugc.aweme.shortvideo.permission.PublishAdvancedSettingsPanelManager;
import com.ss.android.ugc.aweme.shortvideo.ui.DuetPermissionDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.ShareToDailyPermissionDialog;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.images.ImagesAdvanceSettingsManager;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniPackDelegateOld;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.BaseSlideLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS131S0110000_18 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS131S0110000_18 aLambdaS131S0110000_18) {
        boolean z;
        if (aLambdaS131S0110000_18.z1 && !AwemeDraftExtension.LJIILL((AwemeDraft) aLambdaS131S0110000_18.l0)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS131S0110000_18 aLambdaS131S0110000_18) {
        InterfaceC751640TTr interfaceC751640TTr = C2317371Fga.LJIJJLI;
        String strLIZIZ = ((AwemeDraft) aLambdaS131S0110000_18.l0).LIZIZ();
        interfaceC751640TTr.getClass();
        C1027220cjF.LIZIZ().businessGoodsDraftInfoRemoveUserSetting(strLIZIZ);
        if (aLambdaS131S0110000_18.z1) {
            DraftServiceOld.LIZ.getDataWatcher().notifyDraftDelete(CollectionsKt__CollectionsJVMKt.listOf((AwemeDraft) aLambdaS131S0110000_18.l0), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS131S0110000_18 aLambdaS131S0110000_18) {
        InterfaceC751640TTr interfaceC751640TTr = C2317371Fga.LJIJJLI;
        String strLIZIZ = ((AwemeDraft) aLambdaS131S0110000_18.l0).LIZIZ();
        interfaceC751640TTr.getClass();
        C1027220cjF.LIZIZ().businessGoodsDraftInfoRemoveUserSetting(strLIZIZ);
        if (aLambdaS131S0110000_18.z1) {
            DraftServiceOld.LIZ.getDataWatcher().notifyDraftDelete(CollectionsKt__CollectionsJVMKt.listOf((AwemeDraft) aLambdaS131S0110000_18.l0), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS131S0110000_18 aLambdaS131S0110000_18) {
        boolean z;
        if (!((AwemeDraft) aLambdaS131S0110000_18.l0).LLJJL() && ((((AwemeDraft) aLambdaS131S0110000_18.l0).LJIJJ() == null || aLambdaS131S0110000_18.z1) && !((AwemeDraft) aLambdaS131S0110000_18.l0).LJJLIIIJJIZ())) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS131S0110000_18 aLambdaS131S0110000_18) {
        if (!aLambdaS131S0110000_18.z1 || ((InfiniPackDelegateOld) aLambdaS131S0110000_18.l0).getEditor().LIZ.LJII().LIZJ().isEmpty()) {
            ((InfiniPackDelegateOld) aLambdaS131S0110000_18.l0).getEditor().LIZ.LJFF();
        }
        InfiniPackDelegateOld infiniPackDelegateOld = (InfiniPackDelegateOld) aLambdaS131S0110000_18.l0;
        infiniPackDelegateOld.LIZLLL.setNleString(infiniPackDelegateOld.getEditor().LIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS131S0110000_18 aLambdaS131S0110000_18) {
        if (!aLambdaS131S0110000_18.z1 || ((InfiniPack) aLambdaS131S0110000_18.l0).getEditor().LIZ.LJII().LIZJ().isEmpty()) {
            ((InfiniPack) aLambdaS131S0110000_18.l0).getEditor().LIZ.LJFF();
        }
        InfiniPack infiniPack = (InfiniPack) aLambdaS131S0110000_18.l0;
        infiniPack.LIZIZ.setNleString(infiniPack.getEditor().LIZ.LJIIZILJ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS131S0110000_18 aLambdaS131S0110000_18) {
        DuetAndSharePermissionModel duetAndSharePermissionModel;
        C748050TFw c748050TFw = C748050TFw.LIZ;
        C748050TFw.LJJ();
        if (aLambdaS131S0110000_18.z1 && (duetAndSharePermissionModel = ((PublishAdvancedSettingsPanelManager) aLambdaS131S0110000_18.l0).LJ) != null) {
            duetAndSharePermissionModel.LJ();
        } else {
            C0TDF c0tdf = DuetPermissionDialog.Companion;
            FragmentManager supportFragmentManager = ((PublishAdvancedSettingsPanelManager) aLambdaS131S0110000_18.l0).LIZ.getSupportFragmentManager();
            PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager = (PublishAdvancedSettingsPanelManager) aLambdaS131S0110000_18.l0;
            BaseShortVideoContext baseShortVideoContext = publishAdvancedSettingsPanelManager.LIZIZ;
            C746760TAx c746760TAx = publishAdvancedSettingsPanelManager.LIZLLL;
            Intrinsics.checkNotNull(c746760TAx);
            int iLIZ = c746760TAx.LIZ();
            ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18((PublishAdvancedSettingsPanelManager) aLambdaS131S0110000_18.l0, 161);
            ALambdaS902S0100000_18 aLambdaS902S0100000_182 = new ALambdaS902S0100000_18((PublishAdvancedSettingsPanelManager) aLambdaS131S0110000_18.l0, 162);
            c0tdf.getClass();
            C0TDF.LIZ(supportFragmentManager, baseShortVideoContext, iLIZ, aLambdaS902S0100000_18, aLambdaS902S0100000_182);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS131S0110000_18 aLambdaS131S0110000_18) throws NumberFormatException {
        String strRelease;
        int i = 0;
        if (!aLambdaS131S0110000_18.z1) {
            Application application = C2317371Fga.LIZ;
            ImagesAdvanceSettingsManager imagesAdvanceSettingsManager = (ImagesAdvanceSettingsManager) aLambdaS131S0110000_18.l0;
            BaseShortVideoContext baseShortVideoContext = imagesAdvanceSettingsManager.LIZJ;
            User curUser = C2268221DjV.LIZ().getAccountService().getCurUser();
            boolean zIsSecret = curUser.isSecret();
            if (C0TDB.LJFF(baseShortVideoContext, null) || C0TDB.LJIIJ(baseShortVideoContext, new Integer[]{2})) {
                i = 1;
            }
            IExternalService.Companion companion = IExternalService.Companion;
            String strReplaceBrand$default = ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(companion, null, 1, null).socialBrandService(), R.string.__res_0x7f1181c3, (Map) null, 2, (Object) null);
            IExternalService orNull = companion.getOrNull();
            if (orNull != null) {
                strReplaceBrand$default = orNull.abTestService().shareToDailyText();
            }
            if (zIsSecret) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(imagesAdvanceSettingsManager.LIZ(R.string.__res_0x7f116cae));
                sb.append(strReplaceBrand$default);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            Boolean bool = curUser.allowShare;
            if (bool != null) {
                Intrinsics.checkNotNull(bool);
                if (!bool.booleanValue()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(imagesAdvanceSettingsManager.LIZ(R.string.__res_0x7f1137b2));
                    sb2.append(strReplaceBrand$default);
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
            if (i != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(imagesAdvanceSettingsManager.LIZ(R.string.__res_0x7f116c0c));
                sb3.append(strReplaceBrand$default);
                strRelease = StringBuilderCache.release(sb3);
            }
            CreativeStyleToastFactory.LIZLLL(application, strRelease, CreativeStyleToastFactory.ToastScene.PUBLISH);
        } else {
            C0TFF c0tff = ShareToDailyPermissionDialog.Companion;
            ImagesAdvanceSettingsManager imagesAdvanceSettingsManager2 = (ImagesAdvanceSettingsManager) aLambdaS131S0110000_18.l0;
            FragmentManager fragmentManager = imagesAdvanceSettingsManager2.LIZIZ;
            C0TD8 c0td8 = C0TD8.LIZ;
            String shareToDailyType = imagesAdvanceSettingsManager2.LIZJ.getEditPermissionModel().getShareToDailyType();
            if (shareToDailyType != null) {
                i = Integer.parseInt(shareToDailyType);
            }
            List<C0TFA> listLIZIZ = c0td8.LIZIZ(i);
            ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18((ImagesAdvanceSettingsManager) aLambdaS131S0110000_18.l0, 398);
            AFLambdaS375S0000000_18 aFLambdaS375S0000000_18 = AFLambdaS375S0000000_18.get$arr$(158);
            ALambdaS902S0100000_18 aLambdaS902S0100000_182 = new ALambdaS902S0100000_18((ImagesAdvanceSettingsManager) aLambdaS131S0110000_18.l0, 399);
            c0tff.getClass();
            C0TFF.LIZ(fragmentManager, "谁可以转发该视频", listLIZIZ, aLambdaS902S0100000_18, -1, aFLambdaS375S0000000_18, aLambdaS902S0100000_182);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS131S0110000_18 aLambdaS131S0110000_18) {
        if (aLambdaS131S0110000_18.z1) {
            InterfaceC771110U6o interfaceC771110U6oW0 = ((InfiniSlideSlipBottomStickerComponent) aLambdaS131S0110000_18.l0).W0();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((InfiniSlideSlipBottomStickerComponent) aLambdaS131S0110000_18.l0).p2);
            sb.append(" applyEffect");
            interfaceC771110U6oW0.hI(StringBuilderCache.release(sb), false);
        } else {
            InterfaceC771110U6o interfaceC771110U6oW02 = ((InfiniSlideSlipBottomStickerComponent) aLambdaS131S0110000_18.l0).W0();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((InfiniSlideSlipBottomStickerComponent) aLambdaS131S0110000_18.l0).p2);
            sb2.append(" applyEffect");
            interfaceC771110U6oW02.hI(StringBuilderCache.release(sb2), true);
            if (C760580Tll.LJII(((InfiniSlideSlipBottomStickerComponent) aLambdaS131S0110000_18.l0).d1().r5()) || C760580Tll.LJ(((InfiniSlideSlipBottomStickerComponent) aLambdaS131S0110000_18.l0).d1().r5())) {
                ((InfiniSlideSlipBottomStickerComponent) aLambdaS131S0110000_18.l0).W0().J00();
            }
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniSlideSlipBottomStickerComponent) aLambdaS131S0110000_18.l0).d1().r5();
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) aLambdaS131S0110000_18.l0;
        InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) infiniSlideSlipBottomStickerComponent.P.getValue(infiniSlideSlipBottomStickerComponent, InfiniSlideSlipBottomStickerComponent.W4[27]);
        if (interfaceC761440Tn9 != null) {
            interfaceC761440Tn9.VU0(true ^ aLambdaS131S0110000_18.z1, interfaceC741680SwNR5, new InfiniAIEditConflictData(InfiniAIEditConflictType.TEMPLATE, new AIEditConflictExtra("特效")));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS131S0110000_18 aLambdaS131S0110000_18) {
        if (aLambdaS131S0110000_18.z1) {
            InterfaceC771110U6o interfaceC771110U6oN0 = ((InfiniSlideGenericTemplateComponent) aLambdaS131S0110000_18.l0).N0();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((InfiniSlideGenericTemplateComponent) aLambdaS131S0110000_18.l0).g2);
            sb.append(" applyEffect");
            interfaceC771110U6oN0.hI(StringBuilderCache.release(sb), false);
        } else {
            InterfaceC771110U6o interfaceC771110U6oN02 = ((InfiniSlideGenericTemplateComponent) aLambdaS131S0110000_18.l0).N0();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((InfiniSlideGenericTemplateComponent) aLambdaS131S0110000_18.l0).g2);
            sb2.append(" applyEffect");
            interfaceC771110U6oN02.hI(StringBuilderCache.release(sb2), true);
            if (C760580Tll.LJII(((InfiniSlideGenericTemplateComponent) aLambdaS131S0110000_18.l0).x0().r5()) || C760580Tll.LJ(((InfiniSlideGenericTemplateComponent) aLambdaS131S0110000_18.l0).x0().r5())) {
                ((InfiniSlideGenericTemplateComponent) aLambdaS131S0110000_18.l0).N0().J00();
            }
        }
        InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent = (InfiniSlideGenericTemplateComponent) aLambdaS131S0110000_18.l0;
        InterfaceC761440Tn9 interfaceC761440Tn9 = (InterfaceC761440Tn9) infiniSlideGenericTemplateComponent.d.getValue(infiniSlideGenericTemplateComponent, BaseSlideLogicComponent.f13307t[2]);
        if (interfaceC761440Tn9 != null) {
            interfaceC761440Tn9.VU0(!aLambdaS131S0110000_18.z1, ((InfiniSlideGenericTemplateComponent) aLambdaS131S0110000_18.l0).x0().r5(), new InfiniAIEditConflictData(InfiniAIEditConflictType.TEMPLATE, new AIEditConflictExtra("特效")));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0110000_18(boolean z, InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = infiniSlideSlipBottomStickerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0110000_18(boolean z, InfiniPack infiniPack, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = infiniPack;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0110000_18(boolean z, AwemeDraft awemeDraft, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0110000_18(boolean z, InfiniSlideGenericTemplateComponent infiniSlideGenericTemplateComponent, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = infiniSlideGenericTemplateComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0110000_18(boolean z, ImagesAdvanceSettingsManager imagesAdvanceSettingsManager, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = imagesAdvanceSettingsManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0110000_18(boolean z, PublishAdvancedSettingsPanelManager publishAdvancedSettingsPanelManager, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = publishAdvancedSettingsPanelManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0110000_18(boolean z, InfiniPackDelegateOld infiniPackDelegateOld, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = infiniPackDelegateOld;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS131S0110000_18(AwemeDraft awemeDraft, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeDraft;
        this.z1 = z;
    }
}
