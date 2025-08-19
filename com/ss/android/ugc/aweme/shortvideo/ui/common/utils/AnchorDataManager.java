package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C2268221DjV;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.dsp.settings.PublishModifyAnchorSettings;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpSilentAddAnchorMobFixSwitch;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AnchorDataManager {
    public static final AnchorDataManager LIZ = new AnchorDataManager();

    public final void LIZIZ(CreationData creationData) {
        CommerceModel commerceModel;
        if (creationData != null && (commerceModel = creationData.getCommerceModel()) != null) {
            Anchor anchor = commerceModel.getAnchor();
            if (anchor == null) {
                anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
            }
            anchor.setType(AnchorBusinessType.NO_TYPE.getTYPE());
            anchor.setId("");
            anchor.setIcon(null);
            anchor.setContent("");
            anchor.setSource(0);
            anchor.setTitle("");
            anchor.setTag("");
            if (PublishModifyAnchorSettings.INSTANCE.enable()) {
                anchor.setCanModifyAnchor(null);
            }
            anchor.setSilentAdd(null);
            anchor.setFrom(null);
            commerceModel.setAnchor(anchor);
            commerceModel.setSeedId("");
            commerceModel.setSeedName("");
            if (((Boolean) TmpSilentAddAnchorMobFixSwitch.LIZ.getValue()).booleanValue()) {
                commerceModel.setAddAnchor(false);
                commerceModel.setHasUserOperateAnchor(false);
                commerceModel.setAnchorType(null);
            }
            C2268221DjV.LIZ().LJIJ();
            CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS849S0100000_18(creationData, 285));
        }
    }

    public final boolean LIZJ(CreationData creationData, Function1<? super Anchor, Boolean> checker) {
        CommerceModel commerceModel;
        Anchor anchor;
        Intrinsics.checkNotNullParameter(checker, "checker");
        if (creationData != null && (commerceModel = creationData.getCommerceModel()) != null && (anchor = commerceModel.getAnchor()) != null) {
            return checker.invoke(anchor).booleanValue();
        }
        return false;
    }

    public final boolean LIZLLL(CreationData creationData, Anchor newAnchor) {
        Intrinsics.checkNotNullParameter(newAnchor, "newAnchor");
        if (creationData == null || !LIZ(creationData, newAnchor.getType())) {
            return false;
        }
        CommerceModel commerceModel = creationData.getCommerceModel();
        newAnchor.setSilentAdd(Boolean.TRUE);
        commerceModel.setAnchor(newAnchor);
        if (((Boolean) TmpSilentAddAnchorMobFixSwitch.LIZ.getValue()).booleanValue()) {
            creationData.getCommerceModel().setAddAnchor(true);
            creationData.getCommerceModel().setHasUserOperateAnchor(false);
            creationData.getCommerceModel().setAnchorType(String.valueOf(newAnchor.getType()));
        }
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZJ(new ALambdaS849S0100000_18(creationData, 286));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r7, int r8) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.AnchorDataManager.LIZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, int):boolean");
    }
}
