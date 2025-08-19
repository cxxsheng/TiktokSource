package com.bytedance.osfix.fdleak;

import android.os.Build;

/* loaded from: classes13.dex */
public class TrackerConfig {
    public int maxFdThreshold;
    public int threshold;
    public boolean use_inline_hook;
    public int timenterval = 600009;
    public int classyCount = 150;
    public boolean javaStackSwitch = true;

    public TrackerConfig() {
        this.threshold = 601;
        this.maxFdThreshold = 951;
        if (Build.VERSION.SDK_INT >= 28) {
            this.threshold = 1601;
            this.maxFdThreshold = 1951;
        }
    }
}
