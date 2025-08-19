package com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SubscribeFeedModel {
    public final Boolean allScene;
    public final List<String> contentIds;
    public final Integer scene;
    public final Boolean subAll;

    public final SubscribeFeedModel copy(List<String> list, Integer num, Boolean bool, Boolean bool2) {
        return new SubscribeFeedModel(list, num, bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscribeFeedModel)) {
            return false;
        }
        SubscribeFeedModel subscribeFeedModel = (SubscribeFeedModel) obj;
        return Intrinsics.areEqual(this.contentIds, subscribeFeedModel.contentIds) && Intrinsics.areEqual(this.scene, subscribeFeedModel.scene) && Intrinsics.areEqual(this.allScene, subscribeFeedModel.allScene) && Intrinsics.areEqual(this.subAll, subscribeFeedModel.subAll);
    }

    public int hashCode() {
        List<String> list = this.contentIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.scene;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.allScene;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.subAll;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeFeedModel(contentIds=");
        sb.append(this.contentIds);
        sb.append(", scene=");
        sb.append(this.scene);
        sb.append(", allScene=");
        sb.append(this.allScene);
        sb.append(", subAll=");
        sb.append(this.subAll);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getAllScene() {
        return this.allScene;
    }

    public final List<String> getContentIds() {
        return this.contentIds;
    }

    public final Integer getScene() {
        return this.scene;
    }

    public final Boolean getSubAll() {
        return this.subAll;
    }

    public SubscribeFeedModel(List<String> list, Integer num, Boolean bool, Boolean bool2) {
        this.contentIds = list;
        this.scene = num;
        this.allScene = bool;
        this.subAll = bool2;
    }
}
