package kotlin.jvm.internal;

import X.C0U81;
import X.C0U9H;
import X.C1898770zOy;
import X.C693630R2o;
import X.C703410Rbk;
import X.C731310Sfe;
import X.C756140Teb;
import X.C756150Tec;
import X.C756160Ted;
import X.C767190TwQ;
import X.C771720U8x;
import X.C771820U9h;
import X.InterfaceC428940Gl7;
import X.InterfaceC741680SwN;
import X.InterfaceC760660Tlt;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageOriginInfo;
import com.ss.android.ugc.aweme.images.ImageQualityInfo;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.serviceimpl.restore.LegacyImagesDraftRestorer;
import com.ss.android.ugc.aweme.tools.infini.settings.EnableChangeUIPermanentSequence;
import com.ss.android.ugc.aweme.tools.infini.settings.EnableRefreshFrameWhenScaleEnd;
import com.ss.android.vesdk.VEUtils;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS13S0410000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S0410000_18 aLambdaS13S0410000_18, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZLLL(null, (ClipComposer) aLambdaS13S0410000_18.l1, (InterfaceC741680SwN) aLambdaS13S0410000_18.l2, (InfiniWindowsPreviewApi.PackFrom) aLambdaS13S0410000_18.l3, (RenderChangeFrom) aLambdaS13S0410000_18.l0, aLambdaS13S0410000_18.z4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S0410000_18 aLambdaS13S0410000_18, Object obj) {
        List<C0U9H> list;
        boolean z;
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C771720U8x c771720U8x = ((InfiniPixelTemplateComponent) aLambdaS13S0410000_18.l3).z;
        if (c771720U8x != null) {
            list = c771720U8x.LIZ;
        } else {
            list = null;
        }
        Intrinsics.checkNotNull(list);
        C693630R2o c693630R2o = new C693630R2o(list.get(((Ref.IntRef) aLambdaS13S0410000_18.l2).element));
        C693630R2o c693630R2o2 = new C693630R2o(Integer.valueOf(((Ref.IntRef) aLambdaS13S0410000_18.l1).element));
        if (!aLambdaS13S0410000_18.z4 && !C0U81.LIZLLL((GenericTemplate) aLambdaS13S0410000_18.l0)) {
            z = true;
        } else {
            z = false;
        }
        return C771820U9h.LIZ(setState, null, null, null, null, c693630R2o, null, null, c693630R2o2, null, null, new C693630R2o(Boolean.valueOf(z)), null, null, 28095);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0410000_18 aLambdaS13S0410000_18, Object obj) {
        C731310Sfe it = (C731310Sfe) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((InfiniWindowsPreviewComponent) aLambdaS13S0410000_18.l3).g1.LJI(new Pair<>((InterfaceC741680SwN) aLambdaS13S0410000_18.l2, it));
        InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = (InfiniWindowsPreviewComponent) aLambdaS13S0410000_18.l3;
        InterfaceC760660Tlt interfaceC760660Tlt = (InterfaceC760660Tlt) infiniWindowsPreviewComponent.e.getValue(infiniWindowsPreviewComponent, InfiniWindowsPreviewComponent.G3[1]);
        if (interfaceC760660Tlt != null) {
            interfaceC760660Tlt.rp("windowPreview", false);
        }
        if (!((Boolean) EnableChangeUIPermanentSequence.LIZ.getValue()).booleanValue() && !it.LIZIZ && aLambdaS13S0410000_18.z4) {
            ((InfiniWindowsPreviewComponent) aLambdaS13S0410000_18.l3).u1.LJI(TuplesKt.to(Boolean.FALSE, ((C767190TwQ) aLambdaS13S0410000_18.l1).LJ));
        }
        if (((Boolean) EnableRefreshFrameWhenScaleEnd.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(((InfiniWindowsPreviewComponent) aLambdaS13S0410000_18.l3).F0(), Boolean.FALSE)) {
            ((InfiniWindowsPreviewComponent) aLambdaS13S0410000_18.l3).LLIL();
        }
        Function0 function0 = (Function0) aLambdaS13S0410000_18.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS13S0410000_18 aLambdaS13S0410000_18, Object obj) {
        int iLIZ;
        int sourceWidth;
        int sourceHeight;
        long sourceFileSize;
        String sourceEncodeType;
        int sourceDegree;
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        if (aLambdaS13S0410000_18.z4) {
            clip.setFileUri(((ImageEditBean) aLambdaS13S0410000_18.l2).getOriginalImageInfo().getFilePath());
            clip.setFileUrl(((ImageEditBean) aLambdaS13S0410000_18.l2).getOriginalImageInfo().getFilePath());
        } else {
            clip.setFileUri(((ImageEditBean) aLambdaS13S0410000_18.l2).getOriginalImageInfo().getOriginFilePathBeforeCheck());
            clip.setFileUrl(((ImageEditBean) aLambdaS13S0410000_18.l2).getOriginalImageInfo().getOriginFilePathBeforeCheck());
        }
        if (!aLambdaS13S0410000_18.z4 && ((ImageEditBean) aLambdaS13S0410000_18.l2).getImageQualityInfo() != null) {
            ImageQualityInfo imageQualityInfo = ((ImageEditBean) aLambdaS13S0410000_18.l2).getImageQualityInfo();
            if (imageQualityInfo != null) {
                ImageOriginInfo imageOriginInfo = imageQualityInfo.getImageOriginInfo();
                int sourceDegree2 = 0;
                if (imageOriginInfo != null) {
                    sourceWidth = imageOriginInfo.getSourceWidth();
                } else {
                    sourceWidth = 0;
                }
                clip.setOriginWidth(sourceWidth);
                ImageOriginInfo imageOriginInfo2 = imageQualityInfo.getImageOriginInfo();
                if (imageOriginInfo2 != null) {
                    sourceHeight = imageOriginInfo2.getSourceHeight();
                } else {
                    sourceHeight = 0;
                }
                clip.setOriginHeight(sourceHeight);
                ImageOriginInfo imageOriginInfo3 = imageQualityInfo.getImageOriginInfo();
                if (imageOriginInfo3 != null) {
                    sourceFileSize = imageOriginInfo3.getSourceFileSize();
                } else {
                    sourceFileSize = 0;
                }
                clip.setOriginFileSize(sourceFileSize);
                ImageOriginInfo imageOriginInfo4 = imageQualityInfo.getImageOriginInfo();
                String sourceColorSpace = null;
                if (imageOriginInfo4 != null) {
                    sourceEncodeType = imageOriginInfo4.getSourceEncodeType();
                } else {
                    sourceEncodeType = null;
                }
                clip.setOriginMimeType(sourceEncodeType);
                ImageOriginInfo imageOriginInfo5 = imageQualityInfo.getImageOriginInfo();
                if (imageOriginInfo5 != null) {
                    sourceColorSpace = imageOriginInfo5.getSourceColorSpace();
                }
                clip.setOriginColorSpace(sourceColorSpace);
                ImageOriginInfo imageOriginInfo6 = imageQualityInfo.getImageOriginInfo();
                if (imageOriginInfo6 != null) {
                    sourceDegree = imageOriginInfo6.getSourceDegree();
                } else {
                    sourceDegree = 0;
                }
                clip.setOriginOrientation(sourceDegree);
                ImageOriginInfo imageOriginInfo7 = imageQualityInfo.getImageOriginInfo();
                if (imageOriginInfo7 != null) {
                    sourceDegree2 = imageOriginInfo7.getSourceDegree();
                }
                clip.setOriginRotation(sourceDegree2);
            }
        } else {
            C756160Ted c756160TedLIZ = C756140Teb.LIZ(new VEUtils.VEVideoFileInfo());
            String originFilePathBeforeCheck = ((ImageEditBean) aLambdaS13S0410000_18.l2).getOriginalImageInfo().getOriginFilePathBeforeCheck();
            Intrinsics.checkNotNullParameter(originFilePathBeforeCheck, "<set-?>");
            c756160TedLIZ.LJIILLIIL = originFilePathBeforeCheck;
            LegacyImagesDraftRestorer legacyImagesDraftRestorer = (LegacyImagesDraftRestorer) aLambdaS13S0410000_18.l3;
            Context context = (Context) aLambdaS13S0410000_18.l0;
            try {
                C756150Tec.LJII(c756160TedLIZ);
                c756160TedLIZ.LIZJ = C1898770zOy.LIZ(c756160TedLIZ.LJIILLIIL, true).length();
                Uri uri = Uri.parse(c756160TedLIZ.LJIILLIIL);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                legacyImagesDraftRestorer.getClass();
                LegacyImagesDraftRestorer.LJ(context, uri, c756160TedLIZ);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ser3.res3.LegacyImagesDraftRestorer$convertOldModelToInfiniComposer$infiniComposer$1$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            clip.setOriginWidth(((ImageEditBean) aLambdaS13S0410000_18.l2).getOriginalImageInfo().getWidth());
            clip.setOriginHeight(((ImageEditBean) aLambdaS13S0410000_18.l2).getOriginalImageInfo().getHeight());
            clip.setOriginFileSize(c756160TedLIZ.LIZJ);
            clip.setOriginMimeType(c756160TedLIZ.LJIILIIL);
            clip.setOriginColorSpace(c756160TedLIZ.LJIIZILJ);
            clip.setOriginOrientation(c756160TedLIZ.LJ);
            clip.setOriginRotation(c756160TedLIZ.LIZLLL);
        }
        clip.setType(InfiniResourceMode.IMAGE);
        if (((ImageAlbumData) aLambdaS13S0410000_18.l1).getImageAlbumItems().size() > 1) {
            iLIZ = (int) (C703410Rbk.LIZ() * 1000);
        } else {
            iLIZ = 5000;
        }
        clip.setDuration(iLIZ);
        clip.setEndTime(clip.getDuration());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0410000_18(InfiniPixelTemplateComponent infiniPixelTemplateComponent, Ref.IntRef intRef, Ref.IntRef intRef2, boolean z, GenericTemplate genericTemplate, int i) {
        super(1);
        this.$t = i;
        this.l3 = infiniPixelTemplateComponent;
        this.l2 = intRef;
        this.l1 = intRef2;
        this.z4 = z;
        this.l0 = genericTemplate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS13S0410000_18(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, InfiniWindowsPreviewComponent infiniWindowsPreviewComponent2, InterfaceC741680SwN interfaceC741680SwN, boolean z, C767190TwQ c767190TwQ, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l3 = infiniWindowsPreviewComponent;
        this.l2 = infiniWindowsPreviewComponent2;
        this.z4 = interfaceC741680SwN;
        this.l1 = z;
        this.l0 = c767190TwQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0410000_18(ClipComposer clipComposer, InterfaceC741680SwN interfaceC741680SwN, InfiniWindowsPreviewApi.PackFrom packFrom, RenderChangeFrom renderChangeFrom, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = clipComposer;
        this.l2 = interfaceC741680SwN;
        this.l3 = packFrom;
        this.l0 = renderChangeFrom;
        this.z4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0410000_18(boolean z, ImageEditBean imageEditBean, ImageAlbumData imageAlbumData, LegacyImagesDraftRestorer legacyImagesDraftRestorer, Context context, int i) {
        super(1);
        this.$t = i;
        this.z4 = z;
        this.l2 = imageEditBean;
        this.l1 = imageAlbumData;
        this.l3 = legacyImagesDraftRestorer;
        this.l0 = context;
    }
}
