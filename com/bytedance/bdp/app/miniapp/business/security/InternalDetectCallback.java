package com.bytedance.bdp.app.miniapp.business.security;

import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import java.util.HashSet;

/* loaded from: classes4.dex */
public interface InternalDetectCallback {
    void onResult(EcoCoreEvent.Builder builder, HashSet<String> hashSet);
}
