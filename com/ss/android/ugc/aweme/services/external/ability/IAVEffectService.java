package com.ss.android.ugc.aweme.services.external.ability;

import X.C0GU1;
import X.InterfaceC1885970z4K;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public interface IAVEffectService {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    public interface EffectPlatformLoader {
        void load(Continuation<C0GU1, Void> continuation);
    }

    /* loaded from: classes31.dex */
    public interface IAVEffectReadyCallback<T> {
        void finish(T t2);
    }

    /* loaded from: classes31.dex */
    public interface ResourceFinder {
        long createNativeResourceFinder(long j);

        void release(long j);
    }

    void buildEffectPlatform(Context context, IAVEffectReadyCallback<C0GU1> iAVEffectReadyCallback, Function1<? super EffectPlatformBuilder, Unit> function1);

    int checkUrlValid(String str);

    void downloadEffectWithMusic(Effect effect, C0GU1 c0gu1, IFetchEffectListener iFetchEffectListener);

    void fetchEffectListResource(List<String> list, Map<String, String> map, boolean z, C0GU1 c0gu1, IFetchEffectListListener iFetchEffectListListener);

    void fetchEffectModel(String[] strArr, IAVEffectReadyCallback<String[]> iAVEffectReadyCallback);

    void fetchEffectResource(String str, boolean z, Map<String, String> map, C0GU1 c0gu1, IFetchEffectListener iFetchEffectListener);

    Effect findFirstEffectApplyForDuet(List<? extends Effect> list);

    Integer getCameraFacingWithEffect(Effect effect);

    InterfaceC1885970z4K getVideoCoverBitmapCache(LifecycleOwner lifecycleOwner, String str, int i, int i2, int i3, float f);

    void preloadEffectResource(Context context, Effect effect, ReuseMobParamModel reuseMobParamModel);

    void preloadHintIconIfNeed(Effect effect);

    void provideResourceFinder(IAVEffectReadyCallback<ResourceFinder> iAVEffectReadyCallback);
}
