package com.ss.android.ugc.aweme.im.camera;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes29.dex */
public class ImShootBaseData implements Serializable {
    public String conversationId;
    public String conversationShortId;
    public Integer conversationType;
    public String enterFrom;
    public String enterMethod;
    public String imEntrance;
    public boolean imFinishActivity;
    public String imStoryToUserId;
    public String shareImageUrl;
    public String shootWay;
    public String startActivityClass;
    public String ugTaskGroup;
    public String ugTaskId;
    public String ugTaskToken;

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getConversationShortId() {
        return this.conversationShortId;
    }

    public final Integer getConversationType() {
        return this.conversationType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getImEntrance() {
        return this.imEntrance;
    }

    public final boolean getImFinishActivity() {
        return this.imFinishActivity;
    }

    public final String getImStoryToUserId() {
        return this.imStoryToUserId;
    }

    public final String getShareImageUrl() {
        return this.shareImageUrl;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final String getStartActivityClass() {
        return this.startActivityClass;
    }

    public final String getUgTaskGroup() {
        return this.ugTaskGroup;
    }

    public final String getUgTaskId() {
        return this.ugTaskId;
    }

    public final String getUgTaskToken() {
        return this.ugTaskToken;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImShootBaseData(shootWay=");
        sb.append(this.shootWay);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(", conversationId=");
        sb.append(this.conversationId);
        sb.append(", imStoryToUserId=");
        sb.append(this.imStoryToUserId);
        sb.append(", imEntrance=");
        sb.append(this.imEntrance);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationShortId(String str) {
        this.conversationShortId = str;
    }

    public final void setConversationType(Integer num) {
        this.conversationType = num;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setImEntrance(String str) {
        this.imEntrance = str;
    }

    public final void setImFinishActivity(boolean z) {
        this.imFinishActivity = z;
    }

    public final void setImStoryToUserId(String str) {
        this.imStoryToUserId = str;
    }

    public final void setShareImageUrl(String str) {
        this.shareImageUrl = str;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setStartActivityClass(String str) {
        this.startActivityClass = str;
    }

    public final void setUgTaskGroup(String str) {
        this.ugTaskGroup = str;
    }

    public final void setUgTaskId(String str) {
        this.ugTaskId = str;
    }

    public final void setUgTaskToken(String str) {
        this.ugTaskToken = str;
    }
}
