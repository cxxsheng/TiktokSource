package com.tt.miniapp.debug.devtool;

import android.os.Bundle;
import com.tt.miniapp.process.manager.base.LaunchBindInfo;
import java.util.List;

/* loaded from: classes40.dex */
public interface TechType {
    Bundle getDebugInfo(String str);

    List<LaunchBindInfo> getUsingLaunchBindInfoList();

    void sendToV8DebuggerMessage(String str, String str2);

    void sendToWebviewDebuggerMessage(String str, String str2);
}
