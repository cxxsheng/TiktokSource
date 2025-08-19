package com.ss.android.ugc.aweme.feed.service;

import X.InterfaceC1340380ksL;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;

/* loaded from: classes22.dex */
public interface IMovieRecordService {
    void startRecordMovie(Activity activity, String str, int i, int i2, InterfaceC1340380ksL interfaceC1340380ksL);

    void startRecordMovie(Context context, String str, int i, int i2, RecordConfig recordConfig);

    void startRecordMovie(Context context, String str, int i, RecordConfig recordConfig);

    void startRecordMovie(Fragment fragment, String str);

    void startRecordMovie(Fragment fragment, String str, int i);
}
