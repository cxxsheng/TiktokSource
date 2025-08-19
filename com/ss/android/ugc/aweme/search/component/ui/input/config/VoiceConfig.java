package com.ss.android.ugc.aweme.search.component.ui.input.config;

import com.ss.android.ugc.aweme.R;
import java.io.Serializable;

/* loaded from: classes20.dex */
public class VoiceConfig implements Serializable {
    public final int maskLayoutResId;

    public final int getMaskLayoutResId() {
        return this.maskLayoutResId;
    }

    public VoiceConfig() {
        this(R.drawable.__res_0x7f08536d);
    }

    public VoiceConfig(int i) {
        this.maskLayoutResId = i;
    }
}
