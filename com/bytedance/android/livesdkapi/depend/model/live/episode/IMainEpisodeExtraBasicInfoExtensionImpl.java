package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IMainEpisodeExtraBasicInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainEpisodeExtraBasicInfoExtensionImpl extends ModelExtensionBase<IEpisodeExtraBasicInfo, IMainEpisodeExtraBasicInfo> implements IMainEpisodeExtraBasicInfo, C07WH {
    public final int visibility;
    public final List<IBaseUser> visibilityAvailableUserList;
    public final List<IBaseUser> visibilityUnavailableUserList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainEpisodeExtraBasicInfoExtensionImpl(IEpisodeExtraBasicInfo flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    public IMainEpisodeExtraBasicInfoExtensionImpl() {
        this((IEpisodeExtraBasicInfo) ((FlexModel) C21248617yr.LIZLLL(IEpisodeExtraBasicInfo.class)));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMainEpisodeExtraBasicInfo
    public int getVisibility() {
        FlexDataNode dataNode = getDataNode();
        IMainEpisodeExtraBasicInfo.Companion.getClass();
        return ((Integer) dataNode.get(IMainEpisodeExtraBasicInfo.Companion.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMainEpisodeExtraBasicInfo
    public List<IBaseUser> getVisibilityAvailableUserList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IMainEpisodeExtraBasicInfo.Companion.getClass();
        return (List) dataNode.get(IMainEpisodeExtraBasicInfo.Companion.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IMainEpisodeExtraBasicInfo
    public List<IBaseUser> getVisibilityUnavailableUserList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IMainEpisodeExtraBasicInfo.Companion.getClass();
        return (List) dataNode.get(IMainEpisodeExtraBasicInfo.Companion.LIZLLL, arrayList);
    }
}
