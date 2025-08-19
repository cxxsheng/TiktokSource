package com.ss.android.ugc.aweme.aicreation;

import X.C2252381Cz3;
import X.C739390Ssg;
import X.InterfaceC543340LCn;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationEnterRecordAction {
    public final Activity LIZ;
    public final AICreationModel LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final ShortVideoContext LJIIL;
    public final InteractStickerStruct LJIILIIL;

    public final void LIZ() {
        Creation creation;
        if (!AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            CreativeStyleToastFactory.LIZJ(this.LIZ, C739390Ssg.LIZJ(R.string.__res_0x7f112207));
            return;
        }
        final Creation creation2 = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 45));
        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
        InterfaceC543340LCn interfaceC543340LCnLIZLLL = c2252381Cz3.LIZLLL();
        ShortVideoContext shortVideoContext = this.LJIIL;
        if (shortVideoContext != null) {
            creation = shortVideoContext.U6;
        } else {
            creation = null;
        }
        if (interfaceC543340LCnLIZLLL.LJIIZILJ(creation)) {
            c2252381Cz3.LIZLLL().LJII(creation2, new SocialCameraConfig(SocialCameraCreationType.AI_SHOOT, SocialCameraFeatureType.AI_SHOOT, SocialCameraFlowType.AI_SHOOT), null);
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            orNull.asyncService("QuickRecordGuidePresenter", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.aicreation.AICreationEnterRecordAction$toRecord$1
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onDismiss() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onFailed() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onOK() {
                    IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    service.uiService().recordService().setAllowCameraReopen(true);
                    service.uiService().composerService().startCamera(this.LIZ.LIZ, new CameraComposer(null, null, null, null, null, null, null, null), CreationDslKt.infiniEditor(new ALambdaS893S0100000_9(this.LIZ, 41)), creation2.getPublish(), creation2.getBizData(), creation2.getDataConfig(), creation2.getFeatureConfig(), creation2.getFlowConfig(), (AlbumComposer) null, CreationDslKt.callback(new ALambdaS896S0100000_12(service, 99)));
                }
            });
        }
    }

    public AICreationEnterRecordAction(FragmentActivity context, AICreationModel mAICreationModel, String shootWay, String str, String str2, String str3, String str4, String str5, String str6, String str7, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAICreationModel, "mAICreationModel");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.LIZ = context;
        this.LIZIZ = mAICreationModel;
        this.LIZJ = "album_page";
        this.LIZLLL = shootWay;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = false;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = str6;
        this.LJIIJJI = str7;
        this.LJIIL = shortVideoContext;
        this.LJIILIIL = null;
    }
}
