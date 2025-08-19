package com.bytedance.android.livesdk.module;

import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.room.IHighlightAnnouncementService;
import com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAnchorWidgetOpt;
import com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidget;

/* loaded from: classes25.dex */
public class HighlightAnnouncementService implements IHighlightAnnouncementService {
    @Override // com.bytedance.android.live.room.IHighlightAnnouncementService
    public Class<? extends LiveWidget> getAnchorAnnouncementHighlightWidget() {
        return AnnouncementHighlightAnchorWidgetOpt.class;
    }

    @Override // com.bytedance.android.live.room.IHighlightAnnouncementService
    public Class<? extends LiveWidget> getAudienceAnnouncementHighlightWidget() {
        return AnnouncementHighlightAudienceWidget.class;
    }
}
