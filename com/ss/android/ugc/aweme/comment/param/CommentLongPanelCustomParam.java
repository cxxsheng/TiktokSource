package com.ss.android.ugc.aweme.comment.param;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentLongPanelCustomParam implements Serializable {
    public final CustomData customData;
    public final CommentLongPanelScene scene;

    public final CommentLongPanelCustomParam copy(CommentLongPanelScene scene, CustomData customData) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new CommentLongPanelCustomParam(scene, customData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentLongPanelCustomParam)) {
            return false;
        }
        CommentLongPanelCustomParam commentLongPanelCustomParam = (CommentLongPanelCustomParam) obj;
        return this.scene == commentLongPanelCustomParam.scene && Intrinsics.areEqual(this.customData, commentLongPanelCustomParam.customData);
    }

    public int hashCode() {
        int iHashCode = this.scene.hashCode() * 31;
        CustomData customData = this.customData;
        return iHashCode + (customData == null ? 0 : customData.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentLongPanelCustomParam(scene=");
        sb.append(this.scene);
        sb.append(", customData=");
        sb.append(this.customData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CustomData getCustomData() {
        return this.customData;
    }

    public final CommentLongPanelScene getScene() {
        return this.scene;
    }

    public CommentLongPanelCustomParam(CommentLongPanelScene scene, CustomData customData) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.scene = scene;
        this.customData = customData;
    }
}
