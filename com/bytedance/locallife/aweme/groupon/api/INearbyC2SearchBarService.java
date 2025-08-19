package com.bytedance.locallife.aweme.groupon.api;

import X.C1189550gx4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.coroutines.Continuation;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes17.dex */
public interface INearbyC2SearchBarService {
    boolean LIZ();

    EventBus LIZIZ(NearbyPageType nearbyPageType);

    void LIZJ(String str, Map<String, String> map);

    int LIZLLL(NearbyPageType nearbyPageType);

    Float LJ(NearbyOpenSubPageStruct nearbyOpenSubPageStruct, NearbyHalfType nearbyHalfType);

    Object LJFF(String str, NearbyPageType nearbyPageType, Continuation continuation);

    float LJI(Context context);

    boolean LJII();

    View LJIIIIZZ(ViewGroup viewGroup);

    View LJIIIZ(LifecycleOwner lifecycleOwner);

    C1189550gx4 LJIIJ(NearbyPageType nearbyPageType);

    void LJIIJJI(NearbyPageType nearbyPageType);
}
