package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class DynamicDSRConfig {

    @SerializedName("delay")
    public long mDelay = 30000;

    @SerializedName("enable")
    public boolean mEnable;

    @SerializedName("exit_restore")
    public boolean mExitRestore;
}
