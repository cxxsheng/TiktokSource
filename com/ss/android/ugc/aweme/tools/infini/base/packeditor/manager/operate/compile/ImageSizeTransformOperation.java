package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.compile;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERenderImageResizeInfo;
import com.bytedance.ies.nle.editor_jni.NLERenderSetting;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ImageSizeTransformOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        NLERenderSetting nLERenderSettingLJJLI = model.LJJLI();
        NLERenderSetting nLERenderSettingLJJLI2 = model.LJJLI();
        NLERenderImageResizeInfo nLERenderImageResizeInfo = new NLERenderImageResizeInfo();
        nLERenderImageResizeInfo.setEnable(nLERenderSettingLJJLI.getEnable());
        nLERenderImageResizeInfo.LJI(nLERenderSettingLJJLI.LIZJ());
        nLERenderImageResizeInfo.LIZLLL(nLERenderSettingLJJLI.LIZIZ());
        nLERenderImageResizeInfo.LJFF(nLERenderSettingLJJLI.LJI().LIZJ());
        nLERenderImageResizeInfo.LJ(nLERenderSettingLJJLI.LJI().LIZIZ());
        nLERenderSettingLJJLI2.LJIILLIIL(nLERenderImageResizeInfo);
    }
}
