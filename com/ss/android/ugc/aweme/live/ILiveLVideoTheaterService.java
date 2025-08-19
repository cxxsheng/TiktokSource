package com.ss.android.ugc.aweme.live;

import X.C09L3;
import X.InterfaceC2392009It;
import X.InterfaceC525460KcP;
import X.InterfaceC941450aUu;
import X.InterfaceC941460aUv;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.dux.banner.BannerViewHolder;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface ILiveLVideoTheaterService {
    void bindLiveBusinessHistoryTag(TextView textView, EntItemStruct entItemStruct);

    void enterLiveReplay(Context context, long j, String str, String str2, HashMap<String, String> map);

    void enterLiveReplay(Context context, Episode episode, String str, String str2, HashMap<String, String> map);

    void enterLiveRoom(Context context, long j, String str, String str2, HashMap<String, String> map);

    void enterLiveRoom(Context context, Room room, String str, String str2, HashMap<String, String> map);

    HashMap<String, String> getLiveCommonMobParams(EntItemStruct entItemStruct);

    long getLiveSpuId(EntItemStruct entItemStruct);

    boolean isLiveBeforeData(EntItemStruct entItemStruct);

    boolean isLivePlayingData(EntItemStruct entItemStruct);

    boolean isLivePlayingData(JSONObject jSONObject);

    boolean isLiveReplayData(EntItemStruct entItemStruct);

    boolean isLiveReplayData(JSONObject jSONObject);

    C09L3 liveDynamicHolderFactory(Fragment fragment, HashMap<String, String> map);

    InterfaceC2392009It liveHolderFactory(Fragment fragment, HashMap<String, String> map);

    BannerViewHolder newTheaterLiveBannerVH(ViewGroup viewGroup, Fragment fragment, InterfaceC525460KcP interfaceC525460KcP, InterfaceC941450aUu interfaceC941450aUu, InterfaceC941460aUv interfaceC941460aUv, boolean z, HashMap<String, String> map);

    BannerViewHolder newTheaterRecordBannerVH(ViewGroup viewGroup, Fragment fragment, InterfaceC525460KcP interfaceC525460KcP, InterfaceC941450aUu interfaceC941450aUu, InterfaceC941460aUv interfaceC941460aUv, boolean z, HashMap<String, String> map);
}
