package com.bytedance.android.livesdk.utils;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import java.util.Map;

/* loaded from: classes52.dex */
public interface IMessageManagerProviderService extends IService {
    IMessageManager configFloatWindow(Context context, long j, Map<String, String> map, WRDSManager wRDSManager);

    IMessageManager configOuter(String str, long j, Context context, Map<String, String> map);
}
