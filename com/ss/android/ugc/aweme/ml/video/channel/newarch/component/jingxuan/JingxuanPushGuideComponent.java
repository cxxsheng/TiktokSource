package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.jingxuan;

import X.C15D6;
import X.C1B8J;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes36.dex */
public final class JingxuanPushGuideComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(658));

    @Override // X.C1B8J
    public final void onDestroy() {
        IPushApi iPushApi = (IPushApi) this.b.getValue();
        if (iPushApi != null) {
            iPushApi.unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_BACK_HOMEPAGE_MEDIUMVIDEO);
        }
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        IPushApi iPushApi;
        Fragment fragment = LJIILIIL().getFragment();
        if (fragment != null && (iPushApi = (IPushApi) this.b.getValue()) != null) {
            iPushApi.registerPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_BACK_HOMEPAGE_MEDIUMVIDEO, new C15D6(fragment));
        }
    }
}
