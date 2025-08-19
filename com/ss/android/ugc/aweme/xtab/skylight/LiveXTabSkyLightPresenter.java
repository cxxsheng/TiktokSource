package com.ss.android.ugc.aweme.xtab.skylight;

import X.C1ER5;
import X.C1ER7;
import X.C925300a4r;
import Y.AConsumerS136S0100000_49;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.area.api.FeedApi;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S0110100_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;

/* loaded from: classes46.dex */
public final class LiveXTabSkyLightPresenter {
    public final String LIZ = "homepage_xlive";
    public final String LIZIZ = "card_cover";
    public Disposable LIZJ;
    public Disposable LIZLLL;
    public C1ER7 LJ;
    public boolean LJFF;
    public C1ER5 LJI;
    public Function0<Unit> LJII;

    public final void LIZJ() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = Observable.interval(5L, TimeUnit.MINUTES).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 294), 88));
    }

    public final void LIZ(boolean z, boolean z2) {
        if (this.LJFF && !z) {
            return;
        }
        this.LJFF = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('_');
        sb.append(this.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ);
        sb2.append('-');
        sb2.append(this.LIZIZ);
        String strRelease2 = StringBuilderCache.release(sb2);
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", this.LIZ);
        bundle.putString("user_id", AccountProxyService.userService().getCurUserId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_find_start_fetch", bundle, "com.ss.android.ugc.aweme.xtab.skylight.LiveXTabSkyLightPresenter", "com.ss.android.ugc.aweme.xtab.skylight.LiveXTabSkyLightPresenter", "logStartFetch", "()V", "0");
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        FeedApi.LIZ.getClass();
        this.LIZJ = C925300a4r.LIZ().skyLightFeed(1L, strRelease, "refresh", strRelease2, 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS10S0110100_49(this, jCurrentTimeMillis, z2, 2), 88), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 293), 88));
    }

    public final void LIZIZ(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", this.LIZ);
        bundle.putString("user_id", AccountProxyService.userService().getCurUserId());
        bundle.putString(MiPushCommandMessage.KEY_REASON, str);
        bundle.putString("error_code", str2);
        bundle.putString("error_msg", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_find_fetch_fail", bundle, "com.ss.android.ugc.aweme.xtab.skylight.LiveXTabSkyLightPresenter", "com.ss.android.ugc.aweme.xtab.skylight.LiveXTabSkyLightPresenter", "logFetchFail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
