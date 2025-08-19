package com.ss.android.ugc.route_monitor.impl;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes21.dex */
public enum PresetStageEnum {
    APPLICATION_ATTACH_BASE_CONTEXT_START("Application_attachBaseContext_start", -1),
    APPLICATION_ON_CREATE_START("Application_onCreate_start", 0),
    APPLICATION_ON_CREATE_END("Application_onCreate_end", 49),
    PUSH_ACTIVITY_ON_CREATE_START("PushActivity_onCreate_start", 50),
    PUSH_ACTIVITY_ON_CREATE_END("PushActivity_onCreate_end", 99),
    DEEPLINK_ACTIVITY_ON_CREATE_START("DeepLinkActivity_onCreate_start", 100),
    DEEPLINK_ACTIVITY_ON_CREATE_END("DeepLinkActivity_onCreate_end", 149),
    DEEPLINK_ACTIVITY_ON_START_START("DeepLinkActivity_onCreate_start", 150),
    DEEPLINK_ACTIVITY_ON_START_END("DeepLinkActivity_onCreate_end", 199),
    DEEPLINK_END("DeepLink_end", 299),
    TRANSITION_PAGE_ON_CREATE_START("TransitionPage_onCreate_start", 300),
    TRANSITION_PAGE_ON_CREATE_END("TransitionPage_onCreate_end", 399),
    TRANSITION_PAGE_ON_RESUME_START("TransitionPage_onResume_start", 400),
    TRANSITION_PAGE_ON_RESUME_END("TransitionPage_onResume_end", 499),
    TRANSITION_PAGE_ON_VIEW_SHOW("TransitionPage_onView_show", LivePhotoEditExperiments.DEFAULT),
    DEFAULT_TIMEOUT_END("Default_timeout_end", 600),
    SESSION_INTERRUPTION("Session_interruption", 601),
    UNDERTAKE_PAGE_ON_CREATE_START("UndertakePage_onCreate_start", 1000),
    UNDERTAKE_PAGE_ON_CREATE_END("UndertakePage_onCreate_end", 1099),
    UNDERTAKE_PAGE_ON_RESUME_START("UndertakePage_onResume_start", 1100),
    UNDERTAKE_PAGE_ON_RESUME_END("UndertakePage_onResume_end", 1199),
    UNDERTAKE_PAGE_ON_VIEW_SHOW("UndertakePage_onViewShow", 1200);

    public final int stageCode;
    public final String stageName;

    public final int getStageCode() {
        return this.stageCode;
    }

    public final String getStageName() {
        return this.stageName;
    }

    PresetStageEnum(String str, int i) {
        this.stageName = str;
        this.stageCode = i;
    }
}
