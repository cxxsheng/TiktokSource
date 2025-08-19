package com.bytedance.android.livesdkapi.depend.model.live.episode.main;

import X.C07WH;
import X.C21248617yr;
import X.C2556109tE;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSGiftPannel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainEpisodeExtensionImpl extends ModelExtensionBase<IEpisode, IMainEpisode> implements IMainEpisode, C07WH {
    public final long _ownerUserId;
    public final String ownerOpenId;
    public Map<Integer, C2556109tE> privilegeInfo;
    public ReplayPaidInfo replayPaidInfo;
    public NullableCachedModelProperty<ReplayPaidInfo> replayPaidInfoDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public final VSGiftPannel getGiftPanel() {
        return getFlexInstance().getGiftPanel();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public final long getId() {
        return getFlexInstance().getId();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public final long getIdExt() {
        return getFlexInstance().getIdExt();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public final IBaseUser getOwnerExt() {
        return getFlexInstance().getOwnerExt();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public final List<IVSToolbarConfigData> getPannelToolbarList() {
        return getFlexInstance().getPannelToolbarList();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public ReplayPaidInfo getReplayPaidInfo() {
        return this.replayPaidInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public final IRoomAuthStatus getRoomAuthStatus() {
        return getFlexInstance().getRoomAuthStatus();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public final long getRoomIdExt() {
        return getFlexInstance().getRoomIdExt();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public final String getSeasonIdFlex() {
        return getFlexInstance().getSeasonIdFlex();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public final void setId(long j) {
        getFlexInstance().setId(j);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public void setReplayPaidInfo(ReplayPaidInfo replayPaidInfo) {
        this.replayPaidInfoDelegate.setValue(replayPaidInfo);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode
    public final void setRoomAuthStatus(IRoomAuthStatus iRoomAuthStatus) {
        getFlexInstance().setRoomAuthStatus(iRoomAuthStatus);
    }

    public IMainEpisodeExtensionImpl() {
        this((IEpisode) ((FlexModel) C21248617yr.LIZLLL(IEpisode.class)));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public boolean isPaidCameraReplay() {
        ReplayPaidInfo replayPaidInfo = getReplayPaidInfo();
        if (replayPaidInfo != null && replayPaidInfo.isPaidCamera()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public String getOwnerOpenId() {
        FlexDataNode dataNode = getDataNode();
        IMainEpisode.Companion.getClass();
        return (String) dataNode.get(IMainEpisode.Companion.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public Map<Integer, C2556109tE> getPrivilegeInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IMainEpisode.Companion.getClass();
        return (Map) dataNode.get(IMainEpisode.Companion.LJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public long get_ownerUserId() {
        FlexDataNode dataNode = getDataNode();
        IMainEpisode.Companion.getClass();
        return ((Long) dataNode.get(IMainEpisode.Companion.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public boolean isPaidReplay() {
        ReplayPaidInfo replayPaidInfo = getReplayPaidInfo();
        if ((replayPaidInfo != null && replayPaidInfo.isPaidEpisode()) || isPrivilegeCameraReplay() || subscribeReplayInfo() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public boolean isPrivilegeClarity() {
        Map<Integer, C2556109tE> privilegeInfo = getPrivilegeInfo();
        if (privilegeInfo != null && privilegeInfo.get(4) != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public C2556109tE privilegeCameraReplayInfo() {
        Map<Integer, C2556109tE> privilegeInfo = getPrivilegeInfo();
        if (privilegeInfo != null) {
            return privilegeInfo.get(6);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public C2556109tE subscribeReplayInfo() {
        Map<Integer, C2556109tE> privilegeInfo = getPrivilegeInfo();
        if (privilegeInfo != null) {
            return privilegeInfo.get(101);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public boolean isPrivilegeCameraReplay() {
        Episode episode;
        IEpisode flexInstance = getFlexInstance();
        EpisodeBasicInfo episodeBasicInfo = null;
        if ((flexInstance instanceof Episode) && (episode = (Episode) flexInstance) != null) {
            episodeBasicInfo = episode.episodeBasicInfo;
        }
        if (getPrivilegeInfo() != null && privilegeCameraReplayInfo() != null && episodeBasicInfo != null && episodeBasicInfo.isReplayCamera()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode
    public void setPrivilegeInfo(Map<Integer, C2556109tE> map) {
        FlexDataNode dataNode = getDataNode();
        IMainEpisode.Companion.getClass();
        dataNode.set(IMainEpisode.Companion.LJ, map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainEpisodeExtensionImpl(IEpisode flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IMainEpisode.Companion.getClass();
        this.replayPaidInfoDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), IMainEpisode.Companion.LIZLLL, null);
    }
}
