package com.bytedance.ies.xelement.text.emoji;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class LynxBaseEmoji {
    public LynxEmoji detailLynxEmoji;
    public int iconId;
    public String localFilePath;
    public String text;

    public final LynxEmoji getDetailLynxEmoji() {
        return this.detailLynxEmoji;
    }

    public final int getIconId() {
        return this.iconId;
    }

    public final String getLocalFilePath() {
        return this.localFilePath;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean hasDetailEmoji() {
        if (this.detailLynxEmoji != null) {
            return true;
        }
        return false;
    }

    public final void setDetailLynxEmoji(LynxEmoji lynxEmoji) {
        this.detailLynxEmoji = lynxEmoji;
    }

    public final void setIconId(int i) {
        this.iconId = i;
    }

    public final void setLocalFilePath(String str) {
        this.localFilePath = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LynxBaseEmoji)) {
            return false;
        }
        LynxBaseEmoji lynxBaseEmoji = (LynxBaseEmoji) obj;
        if ((lynxBaseEmoji.iconId <= 0 && TextUtils.isEmpty(lynxBaseEmoji.localFilePath)) || lynxBaseEmoji.iconId != this.iconId || !TextUtils.equals(lynxBaseEmoji.localFilePath, this.localFilePath) || !TextUtils.equals(lynxBaseEmoji.text, this.text)) {
            LynxEmoji lynxEmoji = lynxBaseEmoji.detailLynxEmoji;
            if (lynxEmoji == null) {
                return false;
            }
            Intrinsics.checkNotNull(lynxEmoji);
            if (!lynxEmoji.equals(this.detailLynxEmoji)) {
                return false;
            }
        }
        return true;
    }
}
