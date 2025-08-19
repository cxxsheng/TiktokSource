package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMediaInfoForEnterRoom;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkmicStreamInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IPersonalKaraokeMediaInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IUpdateMediaInfoNotify;
import com.bytedance.android.live.liveinteract.plantform.model.KTVComponentMediaInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ILinkmicMediaParam extends FlexModel<ILinkmicMediaParam> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    KTVComponentMediaInfo getKtvComponentMediaInfo();

    ILinkMediaInfoForEnterRoom getLinkMediaInfoForEnterRoom();

    /* synthetic */ ILinkmicMediaInfoBridge getLinkmicMediaInfo();

    int getLinkmicMediaType();

    ILinkmicStreamInfo getLinkmicStreamInfo();

    IPersonalKaraokeMediaInfo getPersonalKaraokeMediaInfo();

    IUpdateMediaInfoNotify getUpdateMediaInfoNotify();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final int LIZIZ = 1;
        public static final int LIZJ = 5;
        public static final int LIZLLL = 6;

        public final int getTYPE_LINKMIC_STREAM_INFO() {
            return LIZJ;
        }
    }
}
