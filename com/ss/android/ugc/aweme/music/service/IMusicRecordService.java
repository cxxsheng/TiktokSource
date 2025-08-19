package com.ss.android.ugc.aweme.music.service;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;

/* loaded from: classes18.dex */
public interface IMusicRecordService {
    void startRecord(LifecycleOwner lifecycleOwner, Activity activity, MusicModel musicModel, String str, int i, int i2, String str2, String str3, String str4, String str5, Bundle bundle, String str6);

    void startRecord(LifecycleOwner lifecycleOwner, Activity activity, boolean z, MusicModel musicModel, String str, String str2, int i, int i2, int i3, String str3, String str4, String str5, String str6, Bundle bundle, String str7, String str8, String str9);
}
