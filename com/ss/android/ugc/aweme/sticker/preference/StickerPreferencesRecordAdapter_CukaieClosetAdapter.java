package com.ss.android.ugc.aweme.sticker.preference;

import X.C1I0N;
import X.C1I0P;

/* loaded from: classes49.dex */
public final class StickerPreferencesRecordAdapter_CukaieClosetAdapter extends C1I0P implements StickerPreferencesRecordAdapter {
    public StickerPreferencesRecordAdapter_CukaieClosetAdapter(C1I0N c1i0n) {
        super(c1i0n);
    }

    @Override // X.C0R3E
    public long getAutoApplyStickerTime(long j) {
        return getStore().getLong("time_auto_apply_sticker", j);
    }

    public boolean getBubbleGuideShown(boolean z) {
        return getStore().getBoolean("setting_bubble_guide_shown", z);
    }

    @Override // X.C0R3E
    public boolean getStickerFirst(boolean z) {
        return getStore().getBoolean("setting_sticker_first", z);
    }

    @Override // X.C0R3E
    public void setAutoApplyStickerTime(long j) {
        getStore().saveLong("time_auto_apply_sticker", j);
    }

    public void setBubbleGuideShown(boolean z) {
        getStore().saveBoolean("setting_bubble_guide_shown", z);
    }

    @Override // X.C0R3E
    public void setStickerFirst(boolean z) {
        getStore().saveBoolean("setting_sticker_first", z);
    }
}
