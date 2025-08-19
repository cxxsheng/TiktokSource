package com.ss.android.ugc.aweme.player.sdk.smart;

import X.InterfaceC20041413Mz;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface ISmartServiceProvider {
    public static final ISmartServiceProvider DEF = new ISmartServiceProvider() { // from class: com.ss.android.ugc.aweme.player.sdk.smart.ISmartServiceProvider.1
        @Override // com.ss.android.ugc.aweme.player.sdk.smart.ISmartServiceProvider
        public final /* synthetic */ InterfaceC20041413Mz getSmartSrPredictor() {
            return CC.$default$getSmartSrPredictor(this);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.smart.ISmartServiceProvider
        public final /* synthetic */ void notifyEventData(String str, JSONObject jSONObject) {
            CC.$default$notifyEventData(this, str, jSONObject);
        }
    };

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.smart.ISmartServiceProvider$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static InterfaceC20041413Mz $default$getSmartSrPredictor(ISmartServiceProvider iSmartServiceProvider) {
            return null;
        }

        public static void $default$notifyEventData(ISmartServiceProvider iSmartServiceProvider, String str, JSONObject jSONObject) {
        }
    }

    InterfaceC20041413Mz getSmartSrPredictor();

    void notifyEventData(String str, JSONObject jSONObject);
}
