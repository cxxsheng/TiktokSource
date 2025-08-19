package com.ss.android.ugc.aweme.common.circle.label;

import X.AbstractC617202Md;
import X.C12NX;
import X.C19786812Nb;
import X.C19929112rW;
import com.google.gson.annotations.SerializedName;
import com.ss.android.portrait.api.PortraitCenterService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class MessageChatActivenessLabel extends AbstractC617202Md<Integer> {

    @SerializedName("message_chat_activeness_in")
    public List<Integer> LIZ;

    @SerializedName("message_chat_activeness_not_in")
    public List<Integer> LIZIZ;

    public static MessageChatActivenessLabel LJIIIZ() {
        return new MessageChatActivenessLabel();
    }

    @Override // X.AbstractC617202Md
    public final List<Integer> LJFF() {
        return this.LIZ;
    }

    @Override // X.AbstractC617202Md
    public final List<Integer> LJIIIIZZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC617202Md
    public final Integer LJI() {
        return -1000;
    }

    @Override // X.AbstractC617202Md
    public final Integer LJ() {
        PortraitCenterService.LJIIJ.getClass();
        return Integer.valueOf(C19929112rW.LIZ().getPortraitAsInt("message_chat_activeness", -1000));
    }

    @Override // X.AbstractC617202Md
    public final Integer LJII(C19786812Nb labelInfo) {
        Intrinsics.checkNotNullParameter(labelInfo, "labelInfo");
        return labelInfo.LJ();
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICircleLabel
    public final boolean LIZJ(C19786812Nb info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LJ() != null || !C12NX.LIZ()) {
            return false;
        }
        PortraitCenterService.LJIIJ.getClass();
        int iIntValue = Integer.valueOf(C19929112rW.LIZ().getPortraitAsInt("message_chat_activeness", -1000)).intValue();
        if (iIntValue == -1000) {
            return false;
        }
        info.LJIIJJI(Integer.valueOf(iIntValue));
        return true;
    }
}
