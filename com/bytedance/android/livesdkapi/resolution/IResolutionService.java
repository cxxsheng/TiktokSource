package com.bytedance.android.livesdkapi.resolution;

import X.C0ZUV;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.resolution.newresolution.ResolutionService")
/* loaded from: classes16.dex */
public interface IResolutionService extends IService {

    public static final class DefaultImpls {
    }

    void clearAutoModeFlag();

    String getMultiStreamDefaultQualitySdkKey(IRoom iRoom);

    C0ZUV getPreviewResolution(IRoom iRoom);

    C0ZUV getPreviewResolutionNew(IRoom iRoom);

    C0ZUV getPullStreamResolution(long j, IBaseStreamUrl iBaseStreamUrl, boolean z);

    C0ZUV getPullStreamResolutionNew(long j, IBaseStreamUrl iBaseStreamUrl, boolean z);

    C0ZUV getWindowDefaultResolutionSdkKey(IRoom iRoom, String str);

    C0ZUV getWindowDefaultResolutionSdkKeyNew(IRoom iRoom, String str);

    void initRoomResolutionSetting(DataCenter dataCenter);

    void onRoomEnter(Context context, LifecycleOwner lifecycleOwner, long j, DataCenter dataCenter);

    void onRoomExit(long j);

    void reportResolutionChangeEvent(String str, IRoom iRoom);
}
