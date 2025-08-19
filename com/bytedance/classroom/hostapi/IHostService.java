package com.bytedance.classroom.hostapi;

import X.C1HMY;
import com.bytedance.classroom.hostapi.business.IHostAccount;
import com.bytedance.classroom.hostapi.business.IHostHomework;
import com.bytedance.classroom.hostapi.business.IHostMessage;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.IHostDownloader;
import com.bytedance.classroom.hostapi.foundation.IHostExecutors;
import com.bytedance.classroom.hostapi.foundation.IHostNetwork;
import com.bytedance.classroom.hostapi.foundation.IHostPad;
import com.bytedance.classroom.hostapi.foundation.IHostRouter;
import com.bytedance.classroom.hostapi.foundation.IHostStorage;
import com.bytedance.classroom.hostapi.foundation.IHostUI;
import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.classroom.hostapi.platform.IHostAppLog;
import com.bytedance.classroom.hostapi.platform.IHostExperiments;
import com.bytedance.classroom.hostapi.platform.IHostFilePicker;
import com.bytedance.classroom.hostapi.platform.IHostMonitor;
import com.bytedance.classroom.hostapi.platform.IHostPlayer;
import com.bytedance.classroom.hostapi.platform.IHostSettings;

/* loaded from: classes48.dex */
public interface IHostService {
    IHostALog aLog();

    C1HMY action();

    IHostApp app();

    IHostAppLog appLog();

    IHostDownloader downloader();

    IHostExecutors executors();

    IHostExperiments experiments();

    IHostFilePicker fileSelector();

    IHostHomework homework();

    IHostMessage message();

    IHostMonitor monitor();

    IHostNetwork network();

    IHostPad pad();

    IHostPlayer player();

    IHostRouter router();

    IHostSettings settings();

    IHostStorage storage();

    IHostUI ui();

    IHostAccount user();
}
