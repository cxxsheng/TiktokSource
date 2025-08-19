package com.ss.android.ugc.aweme.notification.sidebar;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SceneNoticeCount {

    @SerializedName("counts")
    public List<NoticeCount> items;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("tile_groups")
    public List<Integer> tileGroups;

    public final SceneNoticeCount copy(int i, List<Integer> list, List<NoticeCount> list2) {
        return new SceneNoticeCount(i, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneNoticeCount)) {
            return false;
        }
        SceneNoticeCount sceneNoticeCount = (SceneNoticeCount) obj;
        return this.scene == sceneNoticeCount.scene && Intrinsics.areEqual(this.tileGroups, sceneNoticeCount.tileGroups) && Intrinsics.areEqual(this.items, sceneNoticeCount.items);
    }

    public int hashCode() {
        int i = this.scene * 31;
        List<Integer> list = this.tileGroups;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<NoticeCount> list2 = this.items;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneNoticeCount(scene=");
        sb.append(this.scene);
        sb.append(", tileGroups=");
        sb.append(this.tileGroups);
        sb.append(", items=");
        sb.append(this.items);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<NoticeCount> getItems() {
        return this.items;
    }

    public final int getScene() {
        return this.scene;
    }

    public final List<Integer> getTileGroups() {
        return this.tileGroups;
    }

    public SceneNoticeCount() {
        this(0, null, null);
    }

    public final SceneNoticeCount clone() {
        List mutableList;
        int i = this.scene;
        List<Integer> list = this.tileGroups;
        List mutableList2 = null;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        List<NoticeCount> list2 = this.items;
        if (list2 != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((NoticeCount) it.next()).clone());
            }
            mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        return new SceneNoticeCount(i, mutableList, mutableList2);
    }

    public final void setItems(List<NoticeCount> list) {
        this.items = list;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setTileGroups(List<Integer> list) {
        this.tileGroups = list;
    }

    public SceneNoticeCount(int i, List<Integer> list, List<NoticeCount> list2) {
        this.scene = i;
        this.tileGroups = list;
        this.items = list2;
    }
}
