package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C1722450uoa;
import X.C1722460uob;
import X.C1732880v5P;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class OpenCameraRoute extends BaseActionbarRoute {
    public static final C1722450uoa Companion = new Object() { // from class: X.0uoa
    };

    private final void fillStickerParam(C1732880v5P c1732880v5P) {
        int iIntValue;
        Integer intOrNull;
        String param = getParam("sticker_id");
        String param2 = getParam("camera_facing");
        if (param2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(param2)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 1;
        }
        if (param != null) {
            c1732880v5P.LJIILL(Integer.valueOf(iIntValue), param, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return C1722460uob.LIZ(sessionInfo);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        InputPanelParams inputPanelParams;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        InjectionAware injectionAwareClosestInjectionAware = RipsDslKt.closestInjectionAware(context, RipsScene.ChatRoom);
        if ((injectionAwareClosestInjectionAware == null || (inputPanelParams = (InputPanelParams) injectionAwareClosestInjectionAware.get(InputPanelParams.class, null)) == null) && (inputPanelParams = (InputPanelParams) InjectionViewModelKt.LIZIZ(context, "input_param")) == null) {
            return Boolean.FALSE;
        }
        String param = getParam("entrance");
        if (param == null || param.length() == 0) {
            param = "action_bar";
        }
        inputPanelParams.LJIILLIIL = param;
        inputPanelParams.LJIILL = "im_shoot";
        C1732880v5P c1732880v5P = new C1732880v5P(inputPanelParams);
        c1732880v5P.LJ = "";
        fillStickerParam(c1732880v5P);
        c1732880v5P.LJII(context, null);
        return Boolean.FALSE;
    }
}
