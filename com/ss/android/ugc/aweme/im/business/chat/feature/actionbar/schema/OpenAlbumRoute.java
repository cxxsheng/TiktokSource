package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1709030uSw;
import X.C1722430uoY;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.CanImSendPicSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class OpenAlbumRoute extends BaseActionbarRoute {
    private final void injectMobParams(Bundle bundle, InputPanelParams inputPanelParams) {
        if (Intrinsics.areEqual(ProfileManager.VERSION, bundle.getString("is_from_widget_guide"))) {
            inputPanelParams.LJIJ.put("is_from_widget_guide", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (sessionInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isSendImageEnabled = ");
            int i = C1709030uSw.LIZ;
            if ((i & 4) == 4) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append("isAuthorSupporterChat = ");
            sb.append(sessionInfo.isAuthorSupporterChat());
            IMLog.i("InputPanelParams", StringBuilderCache.release(sb));
            if (BoeUtils.inst().isEnableBoe() || ((Boolean) CanImSendPicSetting.LIZ.getValue()).booleanValue()) {
                if (!PrivateConfigManager.LIZIZ(sessionInfo) && (i & 4) != 4 && !sessionInfo.isGroupChat() && !sessionInfo.isThreadChat()) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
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
        injectMobParams(bundle, inputPanelParams);
        return Boolean.valueOf(new C1722430uoY(inputPanelParams).LJII(context, null));
    }
}
