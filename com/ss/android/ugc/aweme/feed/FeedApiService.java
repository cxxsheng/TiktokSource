package com.ss.android.ugc.aweme.feed;

import X.C0M5B;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.FeedApiService;
import com.ss.android.ugc.aweme.feed.api.FeedApi;
import com.ss.android.ugc.aweme.feed.cache.IFeedApi;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.netdetector.AwemeNetDetector;
import com.ss.android.ugc.aweme.feed.netdetector.base.BlockHookThrowableWrap;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.FetchFeedDetectorManager;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.FetchFeedRequestDetectInterceptor;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public class FeedApiService implements IFeedApi {
    public static FeedApiService createNewServiceImplInstanceForSPI() {
        return new FeedApiService();
    }

    public static IFeedApi createIFeedApibyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedApi.class, z);
        if (serviceFromMap != null) {
            return (IFeedApi) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    public static /* synthetic */ FeedItemList lambda$fetchFeedList$0(int i, long j, long j2, int i2, Integer num, String str, int i3, int i4, String str2, String str3, String str4, long j3, C0M5B c0m5b, Bundle bundle, int i5, Map map) {
        try {
            return FeedApi.LIZIZ(i, j, j2, i2, num, str, i3, str3, str4, c0m5b, bundle, i5, map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.fee181", "lam15felis6", "java/lang/Throwable", ProfileManager.VERSION);
            throw new BlockHookThrowableWrap(th);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.cache.IFeedApi
    public FeedItemList fetchFeedList(final int i, final long j, final long j2, final int i2, final Integer num, final String str, final int i3, final int i4, final String str2, final String str3, final String str4, final long j3, final C0M5B c0m5b, final Bundle bundle, final int i5, final Map<String, String> map) throws Throwable {
        FetchFeedRequestDetectInterceptor fetchFeedRequestDetectInterceptor;
        boolean z = true;
        boolean zIsNetworkAvailable = NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) & true;
        if ((i != 1 && i != 0) || i3 == 8) {
            z = false;
        }
        if (zIsNetworkAvailable & z) {
            AwemeNetDetector.LIZ.getClass();
            Lazy lazy = AwemeNetDetector.LIZIZ;
            fetchFeedRequestDetectInterceptor = new FetchFeedRequestDetectInterceptor((FetchFeedDetectorManager) lazy.getValue());
            FetchFeedDetectorManager fetchFeedDetectorManager = (FetchFeedDetectorManager) lazy.getValue();
            synchronized (fetchFeedDetectorManager) {
                if (fetchFeedDetectorManager.LIZIZ == null) {
                    fetchFeedDetectorManager.LIZIZ = fetchFeedRequestDetectInterceptor;
                }
                ((ArrayList) fetchFeedDetectorManager.LIZ).add(fetchFeedRequestDetectInterceptor);
            }
        } else {
            fetchFeedRequestDetectInterceptor = null;
        }
        Function0 function0 = new Function0() { // from class: X.0i8L
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FeedApiService.lambda$fetchFeedList$0(i, j, j2, i2, num, str, i3, i4, str2, str3, str4, j3, c0m5b, bundle, i5, map);
            }
        };
        if (fetchFeedRequestDetectInterceptor != null) {
            try {
                fetchFeedRequestDetectInterceptor.LIZLLL();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.net5.ba.blo8", "blho", "java/lang/Throwable", ProfileManager.VERSION);
                if (th instanceof BlockHookThrowableWrap) {
                    throw th.getRealThrowable();
                }
                throw th;
            }
        }
        Object objInvoke = function0.invoke();
        if (fetchFeedRequestDetectInterceptor != null) {
            fetchFeedRequestDetectInterceptor.LIZJ();
        }
        return (FeedItemList) objInvoke;
    }
}
