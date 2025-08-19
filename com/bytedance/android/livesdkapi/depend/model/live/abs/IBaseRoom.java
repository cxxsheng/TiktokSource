package com.bytedance.android.livesdkapi.depend.model.live.abs;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* loaded from: classes51.dex */
public interface IBaseRoom extends IRoom {

    /* renamed from: com.bytedance.android.livesdkapi.depend.model.live.abs.IBaseRoom$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$isThirdParty(IBaseRoom iBaseRoom) {
            return false;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    String getAnchorId();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isD3Room();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isKoiRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isMatchRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.InterfaceC1593910rTG
    /* synthetic */ boolean isMediaRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isMergeFirstShow();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.InterfaceC1593910rTG
    /* synthetic */ boolean isMergeVSRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isStar();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    boolean isThirdParty();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isVsRoom();
}
