package com.ss.android.ugc.aweme.launcher;

import android.net.Uri;
import com.ss.android.ugc.aweme.legoImp.task.CJUIInitTask;
import com.ss.android.ugc.aweme.legoImp.task.InitBDPoiSdkTask;
import com.ss.android.ugc.aweme.legoImp.task.InitServiceSettingTask;
import com.ss.android.ugc.aweme.legoImp.task.InternalFeedbackSdkInit;
import com.ss.android.ugc.aweme.legoImp.task.LogLaunchModeTask;
import com.ss.android.ugc.aweme.legoImp.task.VEHookTask;

/* loaded from: classes21.dex */
public interface ILauncherTaskService {
    CJUIInitTask LIZ();

    EmptyTask LIZIZ();

    EmptyTask LIZJ();

    InitBDPoiSdkTask LIZLLL();

    InternalFeedbackSdkInit LJ();

    InitServiceSettingTask LJFF();

    LogLaunchModeTask LJI(Uri uri, String str, String str2);

    VEHookTask LJII();
}
