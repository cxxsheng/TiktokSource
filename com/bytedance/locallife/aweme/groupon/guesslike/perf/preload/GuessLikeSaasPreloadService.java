package com.bytedance.locallife.aweme.groupon.guesslike.perf.preload;

import X.C01KT;
import X.C353401Ir;
import X.C976780bPt;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.locallife.aweme.groupon.api.IGuessLikeSaasPreloadHandleService;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeSaasPreloadService implements IGuessLikeSaasPreloadHandleService {
    public static volatile GuessLikeSaasPreloadService LIZ;

    public static GuessLikeSaasPreloadService LIZ() {
        if (LIZ == null) {
            synchronized (GuessLikeSaasPreloadService.class) {
                if (LIZ == null) {
                    LIZ = new GuessLikeSaasPreloadService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.IGuessLikeSaasPreloadHandleService
    public final void handle(ContextProviderFactory providerFactory, Uri uri) {
        Object obj;
        String str;
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Context context = (Context) providerFactory.provideInstance(Context.class);
        if (context == null) {
            return;
        }
        C353401Ir c353401Ir = C353401Ir.LIZ;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c353401Ir.getClass();
        C01KT c01ktLIZ = C353401Ir.LIZ(string);
        if (c01ktLIZ == null) {
            return;
        }
        Map<String, Object> map = c01ktLIZ.LIZ;
        Activity activity = null;
        if (map != null) {
            obj = map.get(Scene.SCENE_SERVICE);
        } else {
            obj = null;
        }
        if ((obj instanceof String) && (str = (String) obj) != null) {
            IBulletActivityWrapper iBulletActivityWrapper = (IBulletActivityWrapper) providerFactory.provideInstance(IBulletActivityWrapper.class);
            if (iBulletActivityWrapper != null) {
                activity = iBulletActivityWrapper.getActivity();
            }
            if ((!(activity instanceof FragmentActivity) || (componentActivity = (ComponentActivity) activity) == null) && (!(context instanceof FragmentActivity) || (componentActivity = (ComponentActivity) context) == null)) {
                return;
            }
            GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
            Lifecycle lifecycle = componentActivity.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            guessLikePerfManager.LIZJ(context, lifecycle, str);
            C976780bPt c976780bPt = C976780bPt.LIZ;
            C976780bPt.LIZ(str);
        }
    }
}
