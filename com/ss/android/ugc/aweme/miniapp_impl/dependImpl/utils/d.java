package com.ss.android.ugc.aweme.miniapp_impl.dependImpl.utils;

import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import java.util.Map;

/* loaded from: classes16.dex */
public final class d implements AttachUserData {
    public final /* synthetic */ Map LIZ;

    @Override // com.bytedance.crash.AttachUserData
    public final Map<String, String> getUserData(CrashType crashType) {
        return this.LIZ;
    }

    public d(Map map) {
        this.LIZ = map;
    }
}
