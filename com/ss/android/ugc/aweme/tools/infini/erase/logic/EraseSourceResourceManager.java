package com.ss.android.ugc.aweme.tools.infini.erase.logic;

import X.C0TWZ;
import X.C2268221DjV;
import X.C540660L2f;
import X.C760580Tll;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEraseData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS194S1100000_18;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class EraseSourceResourceManager {
    public static final /* synthetic */ int LIZJ = 0;
    public final CreationData LIZ;
    public final InfiniWindowsPreviewApi LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData] */
    public final void LIZ(InterfaceC741680SwN curPack) {
        Intrinsics.checkNotNullParameter(curPack, "curPack");
        if (!C760580Tll.LJIILJJIL(curPack)) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? recoveryData = curPack.getData().getEraseData().getRecoveryData();
        if (recoveryData == 0) {
            return;
        }
        objectRef.element = recoveryData;
        this.LIZIZ.RC(InfiniWindowsPreviewApi.PackFrom.AI_ERASE, new ALambdaS491S0200000_18(curPack, (InterfaceC741680SwN) objectRef, (Ref.ObjectRef<AIImageRecoveryData>) 214));
        InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ = curPack.getEditor().LJIIJ().LJJLIIIIJ();
        interfaceC732090SguLJJLIIIIJ.LJJIIZ(((AIImageRecoveryData) objectRef.element).getTransformDecoration());
        ClipGenericTemplateDecoration genericTemplateDecoration = ((AIImageRecoveryData) objectRef.element).getGenericTemplateDecoration();
        if (genericTemplateDecoration != null) {
            interfaceC732090SguLJJLIIIIJ.LJJIIZ(genericTemplateDecoration);
        }
        ClipTrimDecoration trimDecoration = ((AIImageRecoveryData) objectRef.element).getTrimDecoration();
        if (trimDecoration != null) {
            interfaceC732090SguLJJLIIIIJ.LJJIIZ(trimDecoration);
        }
        curPack.getData().setEraseData(new InfiniEraseData(false, false, false, false, false, "", "", "", null));
    }

    public EraseSourceResourceManager(CreationData creationData, InfiniWindowsPreviewApi previewApi) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        this.LIZ = creationData;
        this.LIZIZ = previewApi;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [T, com.ss.android.ugc.aweme.services.composer.editor.ClipComposer] */
    public final void LIZIZ(String str, String str2, Function0 onFinish, boolean z) {
        InfiniClipOriginalData infiniClipOriginalData;
        Object next;
        ClipTransformDecoration clipTransformDecorationLJIL;
        ClipCropDecoration clipCropDecorationLJJJ;
        ClipGenericTemplateDecoration clipGenericTemplateDecorationLJIILIIL;
        ClipTrimDecoration clipTrimDecorationLJJIJ;
        String recommendMaterialId;
        int i;
        boolean z2;
        Object next2;
        String strLJJIJIIJI;
        String strLJJIJIIJI2;
        float scale;
        float fitScale;
        Object next3;
        LivePhotoDraftModel livePhotoModel;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        if (z && str != null && FileUtils.LIZJ(str)) {
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS194S1100000_18(this, str, 14));
            InterfaceC741680SwN interfaceC741680SwNR5 = this.LIZIZ.r5();
            if ((C0TWZ.LIZJ(this.LIZ.getLivePhotoModel()) && (livePhotoModel = this.LIZ.getLivePhotoModel()) != null && livePhotoModel.getMode() == 3) || C760580Tll.LJIIIIZZ(interfaceC741680SwNR5)) {
                Iterator<T> it = interfaceC741680SwNR5.getData().getOriginDataList().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next3 = it.next();
                        if (((InfiniClipOriginalData) next3).getType() == InfiniResourceMode.IMAGE) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                infiniClipOriginalData = (InfiniClipOriginalData) next3;
                if (infiniClipOriginalData == null) {
                    infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwNR5.getData().getOriginDataList());
                }
            } else {
                infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwNR5.getData().getOriginDataList());
            }
            Iterator<T> it2 = interfaceC741680SwNR5.getEditor().LJIIJ().LLJ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (((InterfaceC732090Sgu) next).getResourceInfo().getSecond().intValue() == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) next;
            if (interfaceC732090Sgu != null) {
                clipTransformDecorationLJIL = interfaceC732090Sgu.LJIL();
                clipCropDecorationLJJJ = interfaceC732090Sgu.LJJJ();
                clipGenericTemplateDecorationLJIILIIL = interfaceC732090Sgu.LJIILIIL();
                clipTrimDecorationLJJIJ = interfaceC732090Sgu.LJJIJ();
            } else {
                clipTransformDecorationLJIL = null;
                clipCropDecorationLJJJ = null;
                clipGenericTemplateDecorationLJIILIIL = null;
                clipTrimDecorationLJJIJ = null;
            }
            if (clipGenericTemplateDecorationLJIILIIL != null) {
                recommendMaterialId = clipGenericTemplateDecorationLJIILIIL.getRecommendMaterialId();
            } else {
                recommendMaterialId = null;
            }
            int[] iArrLIZLLL = C540660L2f.LIZLLL(str);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? clipComposer = new ClipComposer();
            clipComposer.setFileUrl(str);
            clipComposer.setFileUri(str);
            clipComposer.setOriginRotation(0);
            clipComposer.setDuration(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            if (CreationReviewerExtKt.LLZZLLIL(this.LIZ)) {
                i = 5000;
            } else {
                i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            }
            clipComposer.setEndTime(i);
            clipComposer.setType(InfiniResourceMode.IMAGE);
            clipComposer.setOriginWidth(iArrLIZLLL[0]);
            clipComposer.setOriginHeight(iArrLIZLLL[1]);
            if (!C0TWZ.LIZJ(this.LIZ.getLivePhotoModel()) && !C760580Tll.LJI(interfaceC741680SwNR5)) {
                z2 = false;
            } else {
                z2 = true;
            }
            clipComposer.setLivePhoto(z2);
            clipComposer.setFrom(infiniClipOriginalData.getFrom());
            objectRef.element = clipComposer;
            this.LIZIZ.RC(InfiniWindowsPreviewApi.PackFrom.AI_ERASE, new ALambdaS482S0200000_9(interfaceC741680SwNR5, (InterfaceC741680SwN) objectRef, (Ref.ObjectRef<ClipComposer>) 241));
            Iterator<T> it3 = interfaceC741680SwNR5.getEditor().LJIIJ().LLJ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next2 = it3.next();
                    if (((InterfaceC732090Sgu) next2).getResourceInfo().getSecond().intValue() == 1) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            InterfaceC732090Sgu interfaceC732090Sgu2 = (InterfaceC732090Sgu) next2;
            if (interfaceC732090Sgu2 != null) {
                strLJJIJIIJI = interfaceC732090Sgu2.LJJIJIIJI();
            } else {
                strLJJIJIIJI = null;
            }
            if (!TextUtils.isEmpty(strLJJIJIIJI)) {
                if (clipTransformDecorationLJIL != null) {
                    Intrinsics.checkNotNull(interfaceC732090Sgu2);
                    float transX = clipTransformDecorationLJIL.getTransX();
                    float transY = clipTransformDecorationLJIL.getTransY();
                    if (interfaceC741680SwNR5.getData().getAiCommonData().getCropScale() == 0.0f) {
                        scale = clipTransformDecorationLJIL.getScale();
                    } else {
                        scale = clipTransformDecorationLJIL.getScale() / interfaceC741680SwNR5.getData().getAiCommonData().getCropScale();
                    }
                    if (interfaceC741680SwNR5.getData().getAiCommonData().getCropScale() == 0.0f) {
                        fitScale = clipTransformDecorationLJIL.getScale();
                    } else {
                        fitScale = clipTransformDecorationLJIL.getFitScale() / interfaceC741680SwNR5.getData().getAiCommonData().getCropScale();
                    }
                    interfaceC732090Sgu2.LJIILJJIL(transX, transY, scale, fitScale, clipTransformDecorationLJIL.getRotation());
                }
                if (!TextUtils.isEmpty(recommendMaterialId)) {
                    InterfaceC732090Sgu interfaceC732090SguLJJLIIIIJ = this.LIZIZ.r5().getEditor().LJIIJ().LJJLIIIIJ();
                    Intrinsics.checkNotNull(recommendMaterialId);
                    interfaceC732090SguLJJLIIIIJ.LJIJI(recommendMaterialId, "eraseSourceManager");
                }
            }
            this.LIZIZ.uN0(interfaceC741680SwNR5, "ai_erase");
            this.LIZIZ.tt0(0L, "ai_erase", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, new ALambdaS543S0200000_18(interfaceC741680SwNR5, this, 61));
            interfaceC741680SwNR5.getData().getEraseData().setEraseFilePath(str);
            interfaceC741680SwNR5.getData().getEraseData().setOriginFilePath(str2);
            if (interfaceC732090Sgu2 == null || (strLJJIJIIJI2 = interfaceC732090Sgu2.LJJIJIIJI()) == null) {
                strLJJIJIIJI2 = "";
            }
            Intrinsics.checkNotNull(clipTransformDecorationLJIL);
            Intrinsics.checkNotNull(clipCropDecorationLJJJ);
            interfaceC741680SwNR5.getData().getEraseData().setRecoveryData(new AIImageRecoveryData(strLJJIJIIJI2, infiniClipOriginalData, clipTransformDecorationLJIL, clipCropDecorationLJJJ, clipGenericTemplateDecorationLJIILIIL, clipTrimDecorationLJJIJ));
            interfaceC741680SwNR5.getData().getEraseData().setCropOriginPath(null);
            onFinish.invoke();
            return;
        }
        onFinish.invoke();
    }
}
