package com.ss.android.ugc.aweme.topic.container.card.impl;

import X.AbstractC882730YdI;
import X.C1972707hK;
import X.C873730Y9g;
import X.C900420ZDx;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.monitor.card.RenderType;
import com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct;
import com.ss.android.ugc.aweme.topic.vm.TopicDetailViewModel;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public abstract class AbsTopicVideoCardImpl extends AbstractC882730YdI<TopicVideoCardStruct> {
    public final CachalotContext e;
    public final ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsTopicVideoCardImpl(final CachalotContext cachalotContext, ViewGroup parent) {
        new AbstractCachalotCard<Data>(cachalotContext) { // from class: X.0YdI
            public abstract void LJJLIIIJJIZ(Object obj);

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext);
                Intrinsics.checkNotNullParameter(cachalotContext, "context");
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Data data, JSONObject jSONObject) {
                String str;
                Object objLJFF = getContext().LJFF(Scene.SCENE_SERVICE);
                if (!(objLJFF instanceof String) || (str = (String) objLJFF) == null) {
                    str = "";
                }
                C0Z8G.LJIIIZ(0, getBindPosition(), str);
                LJJLIIIJJIZ(data);
                C0Z8G.LJIIJ(new C0Z8H(str, 0, getBindPosition(), RenderType.NATIVE, 1));
            }
        };
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.e = cachalotContext;
        this.f = parent;
    }

    public final ItemMobParam LJJLIIIJLLLLLLLZ(Context context, TopicVideoCardStruct topicVideoCardStruct) {
        FragmentActivity fragmentActivity;
        String str;
        Aweme aweme;
        Map<String, String> map;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(context, "context");
        ItemMobParam itemMobParamLIZ = C873730Y9g.LIZ(context, new ALambdaS494S0200000_21(this, topicVideoCardStruct, 67));
        String aid = null;
        if (itemMobParamLIZ == null) {
            return null;
        }
        Context context2 = this.f.getContext();
        if (context2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context2;
        } else {
            fragmentActivity = null;
        }
        TopicDetailViewModel topicDetailViewModelLIZ = C900420ZDx.LIZ(fragmentActivity);
        if (topicDetailViewModelLIZ != null && (map = topicDetailViewModelLIZ.e) != null) {
            if (topicVideoCardStruct != null && (aweme2 = topicVideoCardStruct.getAweme()) != null) {
                aid = aweme2.getAid();
            }
            aid = (String) ((HashMap) map).get(aid);
        }
        if (topicVideoCardStruct != null && (aweme = topicVideoCardStruct.getAweme()) != null) {
            aweme.setRequestId(aid);
        }
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(aid);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAwemeLogPb(...)");
        itemMobParamLIZ.LJIILL(strLIZIZ);
        Object objLJFF = this.e.LJFF("refreshSearchId");
        if (!(objLJFF instanceof String) || (str = (String) objLJFF) == null) {
            str = "";
        }
        itemMobParamLIZ.LJIIL = str;
        return itemMobParamLIZ;
    }
}
