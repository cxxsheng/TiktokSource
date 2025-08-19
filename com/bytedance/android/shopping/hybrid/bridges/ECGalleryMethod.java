package com.bytedance.android.shopping.hybrid.bridges;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;

/* loaded from: classes53.dex */
public final class ECGalleryMethod extends ECBaseBridgeMethod {
    public final String a = "ecGallery";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b2  */
    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r18, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.hybrid.bridges.ECGalleryMethod.handle(org.json.JSONObject, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod$IReturn):void");
    }
}
