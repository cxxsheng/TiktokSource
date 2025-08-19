package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C262580AAr;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class EpisodeExtraBasicInfo extends FlexModelBase<IEpisodeExtraBasicInfo> implements IEpisodeExtraBasicInfo, InterfaceC2508409lX, C07WH {
    public static final C262580AAr Companion = new C262580AAr();
    public static final InterfaceC21248117ym<EpisodeExtraBasicInfo> META;
    public static final InterfaceC21252217zR meta_room_start_time;

    @SerializedName("room_start_time")
    public final long roomStartTime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EpisodeExtraBasicInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public final long getRoomStartTime() {
        return ((Long) getDataNode().get(meta_room_start_time, 0L)).longValue();
    }

    public EpisodeExtraBasicInfo() {
        super(IEpisodeExtraBasicInfo.class);
    }

    public final Integer getVisibility() {
        IMainEpisodeExtraBasicInfo iMainEpisodeExtraBasicInfo = (IMainEpisodeExtraBasicInfo) castToOrNull(IMainEpisodeExtraBasicInfo.class);
        if (iMainEpisodeExtraBasicInfo != null) {
            return Integer.valueOf(iMainEpisodeExtraBasicInfo.getVisibility());
        }
        return null;
    }

    public final List<IBaseUser> getVisibilityAvailableUserList() {
        List<IBaseUser> visibilityAvailableUserList;
        IMainEpisodeExtraBasicInfo iMainEpisodeExtraBasicInfo = (IMainEpisodeExtraBasicInfo) castToOrNull(IMainEpisodeExtraBasicInfo.class);
        if (iMainEpisodeExtraBasicInfo == null || (visibilityAvailableUserList = iMainEpisodeExtraBasicInfo.getVisibilityAvailableUserList()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return visibilityAvailableUserList;
    }

    public final List<IBaseUser> getVisibilityUnavailableUserList() {
        List<IBaseUser> visibilityUnavailableUserList;
        IMainEpisodeExtraBasicInfo iMainEpisodeExtraBasicInfo = (IMainEpisodeExtraBasicInfo) castToOrNull(IMainEpisodeExtraBasicInfo.class);
        if (iMainEpisodeExtraBasicInfo == null || (visibilityUnavailableUserList = iMainEpisodeExtraBasicInfo.getVisibilityUnavailableUserList()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return visibilityUnavailableUserList;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("room_start_time", 2, C0A2Z.LIZJ, null);
        meta_room_start_time = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EpisodeExtraBasicInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EpisodeExtraBasicInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(EpisodeExtraBasicInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
