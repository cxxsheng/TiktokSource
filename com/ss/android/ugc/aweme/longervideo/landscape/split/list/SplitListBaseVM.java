package com.ss.android.ugc.aweme.longervideo.landscape.split.list;

import X.C1695870u7i;
import X.C374370EfI;
import X.C847670X7a;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public abstract class SplitListBaseVM extends EzListViewModel<Integer, LandscapeFeedItem> {
    public final MutableLiveData<String> d;
    public final Lazy e;

    public SplitListBaseVM() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
        this.d = new MutableLiveData<>();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(482));
    }

    public final String bl1(String str) {
        VideoHighLightIds videoHighLightIdsLIZ;
        if (str != null && str.length() != 0) {
            Aweme awemeById = ((IAwemeService) this.e.getValue()).getAwemeById(str);
            if (!C1695870u7i.LIZ(awemeById) && (videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(awemeById)) != null) {
                return videoHighLightIdsLIZ.getParentAid();
            }
            return str;
        }
        return str;
    }
}
