package com.ss.android.ugc.gamora.recorder.status;

import X.C0S1H;
import X.C715310Ruw;
import X.C718770S1g;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CompiledStickerUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(InfoStickerModel infoStickerModel, C0S1H mVEEditor) {
        Intrinsics.checkNotNullParameter(mVEEditor, "mVEEditor");
        ArrayList arrayList = new ArrayList();
        if (infoStickerModel != null && !Lists.isEmpty(infoStickerModel.stickers) && C718770S1g.LIZ(mVEEditor)) {
            C715310Ruw.LIZLLL("", mVEEditor, new ALambdaS240S0300000_17(infoStickerModel, (InfoStickerModel) mVEEditor, (C0S1H) arrayList, (List<String>) 261));
        }
        return arrayList;
    }
}
