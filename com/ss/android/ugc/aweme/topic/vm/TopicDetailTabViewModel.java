package com.ss.android.ugc.aweme.topic.vm;

import androidx.lifecycle.LiveData;
import com.bytedance.fastgjson.FastJSONObject;
import com.ss.android.ugc.aweme.topic.base.BaseTopicViewModel;
import com.ss.android.ugc.aweme.topic.network.request.TabContainerRequest;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class TopicDetailTabViewModel extends BaseTopicViewModel {
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(596));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(595));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(594));

    public static Map cl1(TabContainerRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.getGson(), request);
        Iterator<String> itKeys = jSONObjectAnyToJSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, jSONObjectAnyToJSONObject.get(next).toString());
        }
        return linkedHashMap;
    }

    public final FeedModel bl1(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -80148248) {
            if (iHashCode != 103501) {
                if (iHashCode == 108960 && str.equals("new")) {
                    return (FeedModel) ((LiveData) this.g.getValue()).getValue();
                }
                return null;
            }
            if (str.equals("hot")) {
                return (FeedModel) ((LiveData) this.h.getValue()).getValue();
            }
            return null;
        }
        if (str.equals("general")) {
            return (FeedModel) ((LiveData) this.f.getValue()).getValue();
        }
        return null;
    }

    public final void dl1(String labelName, TabContainerRequest request) {
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        Intrinsics.checkNotNullParameter(request, "request");
        al1(new TopicDetailTabViewModel$loadTabContainer$1(this, request, labelName, null));
    }
}
