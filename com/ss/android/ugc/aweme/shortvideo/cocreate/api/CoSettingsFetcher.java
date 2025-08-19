package com.ss.android.ugc.aweme.shortvideo.cocreate.api;

import X.C2325508x8;
import X.C748050TFw;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSettingDataStruct;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes2.dex */
public final class CoSettingsFetcher implements ByteXGenericLifecycleObserver {
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void destroy() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            destroy();
        }
    }

    public final CoSettingDataStruct LIZJ() {
        CoSettingDataStruct coSettingDataStruct;
        try {
            Keva keva = C748050TFw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("COSETTINGS_CACHE_KEY");
            String curUserId = AccountProxyService.get().userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            sb.append(curUserId);
            coSettingDataStruct = (CoSettingDataStruct) C2325508x8.LIZ(keva.getString(StringBuilderCache.release(sb), ""), CoSettingDataStruct.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.coc.api.cos", "glocd", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (coSettingDataStruct == null) {
            return new CoSettingDataStruct(0, 0, 0, null, 0, 0, null, "", 0, "", null, null, null);
        }
        return coSettingDataStruct;
    }

    public final Object LIZ(String str, Continuation<? super GetCoInfoResponse> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new CoSettingsFetcher$checkExternalImport$2(str, null), continuation);
    }

    public final Object LIZIZ(CoCreateMobParam coCreateMobParam, Continuation<? super CoSettingDataStruct> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new CoSettingsFetcher$fetchSettings$2(coCreateMobParam, this, null), continuation);
    }
}
