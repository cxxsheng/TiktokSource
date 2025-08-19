package defpackage;

import com.bytedance.dux.compose.api_service.IDuxComposeApi;

/* loaded from: classes12.dex */
public final class DuxComposeApiImplAndroid implements IDuxComposeApi {
    public static volatile DuxComposeApiImplAndroid LIZ;

    public static DuxComposeApiImplAndroid LJJLIIJ() {
        if (LIZ == null) {
            synchronized (DuxComposeApiImplAndroid.class) {
                if (LIZ == null) {
                    LIZ = new DuxComposeApiImplAndroid();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.dux.compose.api_service.IDuxComposeApi
    public final void LJJLIIIJL() {
    }

    @Override // com.bytedance.dux.compose.api_service.IDuxComposeApi
    public final void getStatusBarHeight() {
    }
}
