package com.ss.android.ugc.aweme.challenge.utils;

import X.C1326220kVV;
import X.C1331430kdu;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ab.ChallengeCoverFallback;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ChallengeCoverPreloadHelper {
    public static final ArrayList<Long> LIZ = new ArrayList<>();
    public static long LIZIZ = 1000;
    public static final ArrayList<Integer> LIZJ = new ArrayList<>();
    public static long LIZLLL;
    public static Disposable LJ;

    @JvmStatic
    public static final long LIZIZ() {
        long jSumOfLong;
        if (LIZIZ == 1000) {
            ArrayList<Long> arrayList = LIZ;
            if (arrayList.size() >= 5 && arrayList.size() >= 5) {
                jSumOfLong = CollectionsKt___CollectionsKt.sumOfLong(arrayList) / 5;
                LIZIZ = jSumOfLong;
            } else {
                jSumOfLong = LIZIZ;
            }
        } else {
            jSumOfLong = LIZIZ;
        }
        Lazy lazy = ChallengeCoverFallback.LIZ;
        return Math.min(jSumOfLong * ((Number) ChallengeCoverFallback.LIZ.getValue()).intValue(), PageSessionHandleDelay.DEFAULT);
    }

    public static boolean LIZLLL() {
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        if (activityLIZIZ == null) {
            return false;
        }
        if ((NetworkUtils.isNetworkAvailable(activityLIZIZ) && !C1326220kVV.LIZIZ(activityLIZIZ)) || !C1331430kdu.LIZLLL()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(UrlModel urlModel) {
        if (urlModel != null && urlModel.getUrlList() != null) {
            List<String> urlList = urlModel.getUrlList();
            Intrinsics.checkNotNull(urlList);
            if (!urlList.isEmpty()) {
                List<String> urlList2 = urlModel.getUrlList();
                Intrinsics.checkNotNull(urlList2);
                Iterator<String> it = urlList2.iterator();
                while (it.hasNext()) {
                    if (!TextUtils.isEmpty(it.next())) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LIZJ(List list, boolean z) {
        long j;
        if (list.isEmpty()) {
            return;
        }
        Disposable disposable = LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        long size = list.size();
        if (z) {
            j = 6;
        } else {
            j = 2;
        }
        LJ = Observable.intervalRange(0L, size, j, 50L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(list, (List<? extends Aweme>) 41), 22), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(267), 22));
    }
}
