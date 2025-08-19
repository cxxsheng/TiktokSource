package com.ss.android.ugc.aweme.im.sdk.game;

import O.O;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class IMGameViewModel extends ViewModel implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int c = 0;
    public final Set<String> a = new LinkedHashSet();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(593));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void Yk1(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            new StringBuilder();
            String strC = O.C(str, str2);
            if (!this.a.contains(strC)) {
                this.a.add(strC);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", new JSONObject().put("_param_for_special", "micro_game").put(Scene.SCENE_SERVICE, "024001").put("mp_id", str).put("location", "chat_game_card").put("launch_from", "chat"), "com.ss.android.ugc.aweme.im.sdk.game.IMGameViewModel", "com.ss.android.ugc.aweme.im.sdk.game.IMGameViewModel", "addGameInviteCardShowPoint", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            }
        }
    }
}
