package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentLongPanelCustomParam;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BravoCommengLongPanelConfig implements Serializable {
    public List<String> configItem;
    public CommentLongPanelCustomParam customItem;
    public Map<String, String> extraMobParams;
    public int pageType;
    public Comment parentComment;
    public CommentListScene sceneId;

    public final BravoCommengLongPanelConfig copy(int i, CommentListScene sceneId, Comment comment, List<String> list, CommentLongPanelCustomParam commentLongPanelCustomParam, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        return new BravoCommengLongPanelConfig(i, sceneId, comment, list, commentLongPanelCustomParam, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BravoCommengLongPanelConfig)) {
            return false;
        }
        BravoCommengLongPanelConfig bravoCommengLongPanelConfig = (BravoCommengLongPanelConfig) obj;
        return this.pageType == bravoCommengLongPanelConfig.pageType && this.sceneId == bravoCommengLongPanelConfig.sceneId && Intrinsics.areEqual(this.parentComment, bravoCommengLongPanelConfig.parentComment) && Intrinsics.areEqual(this.configItem, bravoCommengLongPanelConfig.configItem) && Intrinsics.areEqual(this.customItem, bravoCommengLongPanelConfig.customItem) && Intrinsics.areEqual(this.extraMobParams, bravoCommengLongPanelConfig.extraMobParams);
    }

    public int hashCode() {
        int iHashCode = ((this.pageType * 31) + this.sceneId.hashCode()) * 31;
        Comment comment = this.parentComment;
        int iHashCode2 = (iHashCode + (comment == null ? 0 : comment.hashCode())) * 31;
        List<String> list = this.configItem;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        CommentLongPanelCustomParam commentLongPanelCustomParam = this.customItem;
        int iHashCode4 = (iHashCode3 + (commentLongPanelCustomParam == null ? 0 : commentLongPanelCustomParam.hashCode())) * 31;
        Map<String, String> map = this.extraMobParams;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BravoCommengLongPanelConfig(pageType=");
        sb.append(this.pageType);
        sb.append(", sceneId=");
        sb.append(this.sceneId);
        sb.append(", parentComment=");
        sb.append(this.parentComment);
        sb.append(", configItem=");
        sb.append(this.configItem);
        sb.append(", customItem=");
        sb.append(this.customItem);
        sb.append(", extraMobParams=");
        sb.append(this.extraMobParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getConfigItem() {
        return this.configItem;
    }

    public final CommentLongPanelCustomParam getCustomItem() {
        return this.customItem;
    }

    public final Map<String, String> getExtraMobParams() {
        return this.extraMobParams;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public final Comment getParentComment() {
        return this.parentComment;
    }

    public final CommentListScene getSceneId() {
        return this.sceneId;
    }

    public final void setConfigItem(List<String> list) {
        this.configItem = list;
    }

    public final void setCustomItem(CommentLongPanelCustomParam commentLongPanelCustomParam) {
        this.customItem = commentLongPanelCustomParam;
    }

    public final void setExtraMobParams(Map<String, String> map) {
        this.extraMobParams = map;
    }

    public final void setPageType(int i) {
        this.pageType = i;
    }

    public final void setParentComment(Comment comment) {
        this.parentComment = comment;
    }

    public final void setSceneId(CommentListScene commentListScene) {
        Intrinsics.checkNotNullParameter(commentListScene, "<set-?>");
        this.sceneId = commentListScene;
    }

    public BravoCommengLongPanelConfig(int i, CommentListScene sceneId, Comment comment, List<String> list, CommentLongPanelCustomParam commentLongPanelCustomParam, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        this.pageType = i;
        this.sceneId = sceneId;
        this.parentComment = comment;
        this.configItem = list;
        this.customItem = commentLongPanelCustomParam;
        this.extraMobParams = map;
    }
}
