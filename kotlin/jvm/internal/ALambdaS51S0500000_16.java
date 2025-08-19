package kotlin.jvm.internal;

import X.C0QQ5;
import X.C0RZF;
import X.C1879620yu5;
import X.C1879630yu6;
import X.C672880QKt;
import X.C703450Rbo;
import X.C704630Rdi;
import X.C705310Reo;
import X.C756900Tfp;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import bytekn.foundation.logger.Log;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.record.CameraLogicComponentConfigure;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.flow.ImMessageEditFlowControl;
import com.ss.android.ugc.aweme.tools.infini.im.ui.ImMessageEditAction;
import com.ss.ugc.aweme.pixelplastic.ChangeLiveModeResult;
import com.ss.ugc.aweme.pixelplastic.LivePhotoInfo;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class ALambdaS51S0500000_16 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS51S0500000_16 aLambdaS51S0500000_16) {
        return C704630Rdi.LIZ(new ALambdaS28S0500000_16((ShortVideoContext) aLambdaS51S0500000_16.l4, (ShortVideoContext) aLambdaS51S0500000_16.l3, (C705310Reo) aLambdaS51S0500000_16.l0, (CameraLogicComponentConfigure) aLambdaS51S0500000_16.l2, (Function0<? extends PreviewRatio>) aLambdaS51S0500000_16.l1, (ObjectContainer) 11));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS51S0500000_16 aLambdaS51S0500000_16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.INSTANCE.d("ch.kb", "onSendToMore");
        ((ImMessageEditAction) aLambdaS51S0500000_16.l2).LIZ();
        IImPublishShareService shootPublishShare = IMProxy.get().getShootPublishShare();
        Activity activity = (Activity) aLambdaS51S0500000_16.l0;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        shootPublishShare.showMultiChoosePanel((FragmentActivity) activity, new ALambdaS12S0300100_16((ImMessageEditFlowControl) aLambdaS51S0500000_16.l4, (Serializable) aLambdaS51S0500000_16.l3, jCurrentTimeMillis, (IFlowResultCallback) aLambdaS51S0500000_16.l1, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS51S0500000_16 aLambdaS51S0500000_16) {
        C1879620yu5 c1879620yu5;
        C1879620yu5 c1879620yu52;
        MediaItem mediaItemLJIILIIL;
        boolean zBooleanValue;
        String fileLocalUriPath;
        C1879620yu5 c1879620yu5LJI;
        C703450Rbo c703450Rbo;
        C1879620yu5 c1879620yu5LJI2;
        C703450Rbo c703450Rbo2;
        C1879630yu6 c1879630yu6 = (C1879630yu6) ((C0QQ5) aLambdaS51S0500000_16.l2).getResult();
        MediaCheckHelper mediaCheckHelper = null;
        if (c1879630yu6 != null && (c1879620yu5LJI2 = c1879630yu6.LJI()) != null && (c703450Rbo2 = c1879620yu5LJI2.LJII) != null) {
            c1879620yu5 = c703450Rbo2.LIZIZ;
        } else {
            c1879620yu5 = null;
        }
        C1879630yu6 c1879630yu62 = (C1879630yu6) ((C0QQ5) aLambdaS51S0500000_16.l2).getResult();
        if (c1879630yu62 != null && (c1879620yu5LJI = c1879630yu62.LJI()) != null && (c703450Rbo = c1879620yu5LJI.LJII) != null) {
            c1879620yu52 = c703450Rbo.LIZ;
        } else {
            c1879620yu52 = null;
        }
        if (c1879620yu5 != null) {
            MyMediaModel myMediaModel = (MyMediaModel) aLambdaS51S0500000_16.l1;
            PixelRequireMaterial pixelRequireMaterial = (PixelRequireMaterial) aLambdaS51S0500000_16.l3;
            MvChoosePhotoScene mvChoosePhotoScene = (MvChoosePhotoScene) aLambdaS51S0500000_16.l4;
            long j = c1879620yu5.LIZJ;
            Boolean boolIsLiveMode = pixelRequireMaterial.isLiveMode();
            if (boolIsLiveMode != null) {
                zBooleanValue = boolIsLiveMode.booleanValue();
            } else if (myMediaModel.y != LivePhotoMode.STATIC) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
            MediaCheckHelper mediaCheckHelper2 = mvChoosePhotoScene.mediaCheckHelper;
            if (mediaCheckHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCheckHelper");
            } else {
                mediaCheckHelper = mediaCheckHelper2;
            }
            long j2 = c1879620yu5.LIZJ;
            int duration = pixelRequireMaterial.getDuration();
            boolean zLIZ = C672880QKt.LIZ(pixelRequireMaterial);
            boolean z = mvChoosePhotoScene.getAvAlbumModel().c5;
            mediaCheckHelper.getClass();
            ChangeLiveModeResult changeLiveModeResultLIZ = MediaCheckHelper.LIZ(duration, j2, zLIZ, z, false);
            if (c1879620yu52 == null || (fileLocalUriPath = c1879620yu52.LIZ) == null) {
                fileLocalUriPath = myMediaModel.getFileLocalUriPath();
            }
            mediaItemLJIILIIL = ExtensionKt.LJIILIIL(myMediaModel, pixelRequireMaterial, new LivePhotoInfo(j, zBooleanValue, changeLiveModeResultLIZ, fileLocalUriPath, c1879620yu5.LIZ));
        } else {
            mediaItemLJIILIIL = ExtensionKt.LJIILIIL((MyMediaModel) aLambdaS51S0500000_16.l1, (PixelRequireMaterial) aLambdaS51S0500000_16.l3, null);
        }
        ((Intent) aLambdaS51S0500000_16.l0).putExtra("pixel_media_item", (Parcelable) mediaItemLJIILIIL);
        C0RZF c0rzfLIZ = C756900Tfp.LIZ();
        Activity activityRequireActivity = ((MvChoosePhotoScene) aLambdaS51S0500000_16.l4).requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        c0rzfLIZ.LJIIIIZZ(activityRequireActivity, (Intent) aLambdaS51S0500000_16.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS51S0500000_16 aLambdaS51S0500000_16) {
        C1879620yu5 c1879620yu5;
        C1879620yu5 c1879620yu52;
        MediaItem mediaItemLJIILIIL;
        boolean zBooleanValue;
        String fileLocalUriPath;
        C1879620yu5 c1879620yu5LJI;
        C703450Rbo c703450Rbo;
        C1879620yu5 c1879620yu5LJI2;
        C703450Rbo c703450Rbo2;
        C1879630yu6 c1879630yu6 = (C1879630yu6) ((C0QQ5) aLambdaS51S0500000_16.l2).getResult();
        MediaCheckHelper mediaCheckHelper = null;
        if (c1879630yu6 != null && (c1879620yu5LJI2 = c1879630yu6.LJI()) != null && (c703450Rbo2 = c1879620yu5LJI2.LJII) != null) {
            c1879620yu5 = c703450Rbo2.LIZIZ;
        } else {
            c1879620yu5 = null;
        }
        C1879630yu6 c1879630yu62 = (C1879630yu6) ((C0QQ5) aLambdaS51S0500000_16.l2).getResult();
        if (c1879630yu62 != null && (c1879620yu5LJI = c1879630yu62.LJI()) != null && (c703450Rbo = c1879620yu5LJI.LJII) != null) {
            c1879620yu52 = c703450Rbo.LIZ;
        } else {
            c1879620yu52 = null;
        }
        if (c1879620yu5 != null) {
            MyMediaModel myMediaModel = (MyMediaModel) aLambdaS51S0500000_16.l1;
            PixelRequireMaterial pixelRequireMaterial = (PixelRequireMaterial) aLambdaS51S0500000_16.l3;
            MvChoosePhotoScene mvChoosePhotoScene = (MvChoosePhotoScene) aLambdaS51S0500000_16.l4;
            long j = c1879620yu5.LIZJ;
            Boolean boolIsLiveMode = pixelRequireMaterial.isLiveMode();
            if (boolIsLiveMode != null) {
                zBooleanValue = boolIsLiveMode.booleanValue();
            } else if (myMediaModel.y != LivePhotoMode.STATIC) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
            MediaCheckHelper mediaCheckHelper2 = mvChoosePhotoScene.mediaCheckHelper;
            if (mediaCheckHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediaCheckHelper");
            } else {
                mediaCheckHelper = mediaCheckHelper2;
            }
            long j2 = c1879620yu5.LIZJ;
            int duration = pixelRequireMaterial.getDuration();
            boolean zLIZ = C672880QKt.LIZ(pixelRequireMaterial);
            boolean z = mvChoosePhotoScene.getAvAlbumModel().c5;
            mediaCheckHelper.getClass();
            ChangeLiveModeResult changeLiveModeResultLIZ = MediaCheckHelper.LIZ(duration, j2, zLIZ, z, false);
            if (c1879620yu52 == null || (fileLocalUriPath = c1879620yu52.LIZ) == null) {
                fileLocalUriPath = myMediaModel.getFileLocalUriPath();
            }
            mediaItemLJIILIIL = ExtensionKt.LJIILIIL(myMediaModel, pixelRequireMaterial, new LivePhotoInfo(j, zBooleanValue, changeLiveModeResultLIZ, fileLocalUriPath, c1879620yu5.LIZ));
        } else {
            mediaItemLJIILIIL = ExtensionKt.LJIILIIL((MyMediaModel) aLambdaS51S0500000_16.l1, (PixelRequireMaterial) aLambdaS51S0500000_16.l3, null);
        }
        ((Intent) aLambdaS51S0500000_16.l0).putExtra("pixel_media_item", (Parcelable) mediaItemLJIILIIL);
        C0RZF c0rzfLIZ = C756900Tfp.LIZ();
        Activity activityRequireActivity = ((MvChoosePhotoScene) aLambdaS51S0500000_16.l4).requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        c0rzfLIZ.LJIIIIZZ(activityRequireActivity, (Intent) aLambdaS51S0500000_16.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S0500000_16(C0QQ5 c0qq5, C0QQ5<C1879630yu6> c0qq52, MyMediaModel myMediaModel, PixelRequireMaterial pixelRequireMaterial, Intent intent, MvChoosePhotoScene mvChoosePhotoScene) {
        super(0);
        this.$t = mvChoosePhotoScene;
        this.l2 = c0qq5;
        this.l1 = c0qq52;
        this.l3 = myMediaModel;
        this.l0 = pixelRequireMaterial;
        this.l4 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S0500000_16(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, C705310Reo c705310Reo, CameraLogicComponentConfigure cameraLogicComponentConfigure, Function0<? extends PreviewRatio> function0, ObjectContainer objectContainer) {
        super(0);
        this.$t = objectContainer;
        this.l4 = shortVideoContext;
        this.l3 = shortVideoContext2;
        this.l0 = c705310Reo;
        this.l2 = cameraLogicComponentConfigure;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S0500000_16(ImMessageEditAction imMessageEditAction, Activity activity, ImMessageEditFlowControl imMessageEditFlowControl, Serializable serializable, IFlowResultCallback iFlowResultCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = imMessageEditAction;
        this.l0 = activity;
        this.l4 = imMessageEditFlowControl;
        this.l3 = serializable;
        this.l1 = iFlowResultCallback;
    }
}
