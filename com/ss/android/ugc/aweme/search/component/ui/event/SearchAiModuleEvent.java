package com.ss.android.ugc.aweme.search.component.ui.event;

import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiModuleEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;

/* loaded from: classes20.dex */
public abstract class SearchAiModuleEvent<T extends SearchAiModuleEvent<T>> extends BaseSearchMobEvent<T> {
    public SearchAiModuleEvent() {
        super("search_ai_module_show");
    }
}
