package com.tt.miniapp.trust;

import android.view.ViewGroup;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface BdpTrustService extends IBdpService {
    boolean handleAppDistrusted(Object obj, String str, String str2, DistrustUIType distrustUIType, SchemaInfo schemaInfo, DistrustedCallback distrustedCallback);

    void handleOrderComment(Object obj, ViewGroup viewGroup);

    boolean maybeV3(Object obj);
}
