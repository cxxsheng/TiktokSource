package com.ss.android.ugc.tools.infosticker.view.internal.search;

import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;

/* loaded from: classes24.dex */
public final class InfoStickerSearchListViewModelKt {
    public static final Function1<InfoStickerEffect, Boolean> LIZ = AFLambdaS387S0000000_29.get$arr$(449);

    public static final String LIZ(Object obj) {
        InfoStickerListModel infoStickerListModel;
        String subtitle;
        if (!(obj instanceof InfoStickerListModel) || (infoStickerListModel = (InfoStickerListModel) obj) == null || (subtitle = infoStickerListModel.getSubtitle()) == null) {
            return "";
        }
        return subtitle;
    }
}
