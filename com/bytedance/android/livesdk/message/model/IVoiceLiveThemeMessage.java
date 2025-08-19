package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IVoiceLiveThemeMessage extends FlexModel<IVoiceLiveThemeMessage> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getBgType();

    int getReviewPassed();

    String getToastText();

    IVoiceLiveTheme getVoiceLiveTheme();

    boolean isReviewPassed();

    void setBgType(int i);

    /* renamed from: com.bytedance.android.livesdk.message.model.IVoiceLiveThemeMessage$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$isReviewPassed(IVoiceLiveThemeMessage iVoiceLiveThemeMessage) {
            if (iVoiceLiveThemeMessage.getReviewPassed() != 0) {
                return true;
            }
            return false;
        }
    }
}
