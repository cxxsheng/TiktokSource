package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.ui.LandscapePicTypeService")
/* loaded from: classes16.dex */
public interface ILandscapePicTypeService extends IService {
    boolean autoAdapterSandwichLayout(long j);

    boolean isSandwich();
}
