package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2565209uh;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RelevantRecommendation.Episode")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RelevantEpisode extends FlexModelBase<IRelevantEpisode> implements IRelevantEpisode, InterfaceC2508409lX, C07WH {
    public static final C2565209uh Companion = new C2565209uh();
    public static final InterfaceC21248117ym<RelevantEpisode> META;
    public static final InterfaceC21252217zR meta_current_period;
    public static final InterfaceC21252217zR meta_episode_cover;
    public static final InterfaceC21252217zR meta_episode_id;
    public static final InterfaceC21252217zR meta_episode_name;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_season_id;

    @SerializedName("current_period")
    public String currentPeriod;

    @SerializedName("episode_cover")
    public ImageModel episodeCover;
    public NullableCachedModelProperty<ImageModel> episodeCoverDelegate;

    @SerializedName("episode_id")
    public Long episodeId;

    @SerializedName("episode_name")
    public String episodeName;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("season_id")
    public Long seasonId;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantEpisode
    public String getCurrentPeriod() {
        return (String) getDataNode().get(meta_current_period, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantEpisode
    public ImageModel getEpisodeCover() {
        return this.episodeCoverDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantEpisode
    public Long getEpisodeId() {
        return (Long) getDataNode().get(meta_episode_id, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantEpisode
    public String getEpisodeName() {
        return (String) getDataNode().get(meta_episode_name, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantEpisode
    public String getItemId() {
        return (String) getDataNode().get(meta_item_id, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRelevantEpisode
    public Long getSeasonId() {
        return (Long) getDataNode().get(meta_season_id, null);
    }

    public void setCurrentPeriod(String str) {
        getDataNode().set(meta_current_period, str);
    }

    public void setEpisodeCover(ImageModel imageModel) {
        this.episodeCoverDelegate.setValue(imageModel);
    }

    public void setEpisodeId(Long l) {
        getDataNode().set(meta_episode_id, l);
    }

    public void setEpisodeName(String str) {
        getDataNode().set(meta_episode_name, str);
    }

    public void setItemId(String str) {
        getDataNode().set(meta_item_id, str);
    }

    public void setSeasonId(Long l) {
        getDataNode().set(meta_season_id, l);
    }

    public RelevantEpisode() {
        super(IRelevantEpisode.class);
        this.episodeCoverDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_episode_cover, null);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("episode_id", 1, c0a2z, null);
        meta_episode_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("episode_name", 2, c260390A2g, null);
        meta_episode_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("episode_cover", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2647));
        meta_episode_cover = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("current_period", 4, c260390A2g, null);
        meta_current_period = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("season_id", 5, c0a2z, null);
        meta_season_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("item_id", 6, c260390A2g, null);
        meta_item_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk6, c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RelevantEpisode.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RelevantRecommendation.Episode");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(RelevantEpisode.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RelevantEpisode(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.episodeCoverDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_episode_cover, null);
        getDataNode().initWith(reader, META);
    }
}
