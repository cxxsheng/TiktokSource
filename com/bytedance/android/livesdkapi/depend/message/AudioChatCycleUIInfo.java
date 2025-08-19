package com.bytedance.android.livesdkapi.depend.message;

import X.C264690AIu;
import X.C264700AIv;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface AudioChatCycleUIInfo extends FlexModel<AudioChatCycleUIInfo> {
    public static final C264690AIu Companion = C264690AIu.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface Info extends FlexModel<Info> {
        public static final C264700AIv Companion = C264700AIv.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        float getHeaderRatio();

        long getTrack();

        void setHeaderRatio(float f);

        void setTrack(long j);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Map<Long, Info> getUiInfo();

    String getUpTimeMs();

    void setUiInfo(Map<Long, ? extends Info> map);

    void setUpTimeMs(String str);
}
