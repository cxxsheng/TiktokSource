package com.bytedance.im.core.db.model;

/* loaded from: classes37.dex */
public class IMConversationBuildParams {
    public int queryConversationType = -1;
    public boolean fullInfo = true;
    public boolean buildNeedMember = true;
    public boolean buildNeedLastMsg = true;
    public boolean buildNeedSortOrderMsg = true;
    public boolean buildNeedCore = true;
    public boolean buildNeedSetting = true;
    public boolean buildNeedUnreadSelfMentionedMsg = true;
    public boolean buildNeedKv = true;
    public boolean LIZ = true;
    public boolean LIZIZ = true;

    public final void LIZ() {
        this.fullInfo = false;
        this.buildNeedMember = false;
        this.buildNeedLastMsg = true;
        this.buildNeedSortOrderMsg = false;
        this.buildNeedCore = true;
        this.buildNeedSetting = true;
        this.buildNeedUnreadSelfMentionedMsg = false;
        this.buildNeedKv = true;
        this.LIZ = false;
    }

    public final void LIZIZ(boolean z) {
        if (z) {
            this.fullInfo = true;
            return;
        }
        this.fullInfo = false;
        this.buildNeedMember = false;
        this.buildNeedLastMsg = false;
        this.buildNeedSortOrderMsg = false;
        this.buildNeedCore = false;
        this.buildNeedSetting = false;
        this.buildNeedUnreadSelfMentionedMsg = false;
        this.buildNeedKv = false;
        this.LIZ = false;
    }
}
