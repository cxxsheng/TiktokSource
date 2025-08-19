package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import O.O;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class RemoteFlashbackEntranceInfoKt {
    public static final LaunchConfig toPlayerLaunchConfig(String str) {
        String queryParameter;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        ALog.d("Tools-Client.album.memories", O.C("start toPlayerLaunchConfig. uri=", str));
        try {
            Uri uri = Uri.parse(str);
            if (uri == null || (queryParameter = uri.getQueryParameter("type")) == null || !queryParameter.equals("config") || (queryParameter2 = uri.getQueryParameter("data")) == null) {
                return null;
            }
            try {
                return (LaunchConfig) GsonUtil.fromJson(queryParameter2, LaunchConfig.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.so.mem1.sha34.mo.rem11", "tplalaucon", "java/lang/Exception", ProfileManager.VERSION);
                ALog.d("Tools-Client.album.memories", "gson parse error");
                return null;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser.so.mem1.sha34.mo.rem11", "tplalaucon", "java/lang/Exception", ProfileManager.VERSION);
            ALog.d("Tools-Client.album.memories", "uri parse error");
            return null;
        }
    }
}
