package com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel;

import X.ComponentCallbacks2C1729540v01;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

/* loaded from: classes29.dex */
public class BaseHistoryMediaViewModel extends BaseMediaViewModel {
    public int o;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(381));
    public boolean p = true;
    public final Map<String, Aweme> q = new LinkedHashMap();

    public void fl1() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final String dl1(long j) {
        if (j > 9) {
            return String.valueOf(j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('0');
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    public final Aweme el1(String str) {
        if (str != null && str.length() != 0) {
            Aweme awemeLIZ = (Aweme) ((LinkedHashMap) this.q).get(str);
            if (awemeLIZ == null) {
                if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
                    awemeLIZ = ComponentCallbacks2C1729540v01.a.LIZ(str);
                } else {
                    awemeLIZ = AwemePreloadMemoryCacheModel.a.LIZ(str);
                }
                if (awemeLIZ != null) {
                    this.q.put(str, awemeLIZ);
                }
            }
            return awemeLIZ;
        }
        return null;
    }
}
