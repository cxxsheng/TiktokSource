package com.ss.android.vesdk.clipparam;

import X.InterfaceC1755970vge;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes45.dex */
public class VEAICutOutClipParam {
    public InterfaceC1755970vge listener;
    public int trimIn;
    public int trimOut;
    public String mWorkSpace = "";
    public String mModelPath = "";
    public int archerStrategy = -1;
    public String originPicForMask = "";

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAICutOutClipParam{trimIn=");
        sb.append(this.trimIn);
        sb.append(", maskPath='");
        sb.append(this.mWorkSpace);
        sb.append('\'');
        sb.append(", mModelPath='");
        sb.append(this.mModelPath);
        sb.append('\'');
        sb.append(", trimOut='");
        sb.append(this.trimOut);
        sb.append('\'');
        sb.append(", archerStrategy='");
        sb.append(this.archerStrategy);
        sb.append('\'');
        sb.append(", originPicForMask='");
        sb.append(this.originPicForMask);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
