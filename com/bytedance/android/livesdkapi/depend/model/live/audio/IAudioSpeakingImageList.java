package com.bytedance.android.livesdkapi.depend.model.live.audio;

import X.C0QAG;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes8.dex */
public interface IAudioSpeakingImageList extends FlexModel<IAudioSpeakingImageList> {
    public static final C0QAG Companion = new Object() { // from class: X.0QAG
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ISpeakingImage getAudioStageSpeakingImage();

    ISpeakingImage getFemaleImage();

    ISpeakingImage getMaleImage();

    ISpeakingImage getUnknownImage();
}
