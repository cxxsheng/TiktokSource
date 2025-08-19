package com.ss.android.ugc.aweme.watchlater.service;

import X.C010Q;
import X.C1498805n5;
import X.C167800dt;
import X.C1699130uCy;
import X.C234300oc;
import X.C3185015g;
import X.C565250LzU;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.settings.WatchLaterWatchFinishedSettings;
import com.ss.android.ugc.aweme.watchlater.utils.DataOperator;
import com.ss.android.ugc.aweme.watchlater.utils.WatchLaterKeva;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WatchLaterServiceImpl implements IWatchLaterService {
    public static volatile WatchLaterServiceImpl LIZ;

    public static WatchLaterServiceImpl LJIIL() {
        if (LIZ == null) {
            synchronized (WatchLaterServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new WatchLaterServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean enable() {
        return C3185015g.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final IWatchLaterNetApiService LIZLLL() {
        return new WatchLaterNetApiServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final void LJFF() {
        WatchLaterKeva.LIZ().storeString("watch_later_entrance_anim", LJIILIIL());
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean LJI() {
        return !WatchLaterKeva.LIZ().contains("watch_later_card_bubble");
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final void LJIIJ() {
        WatchLaterKeva.LIZ().storeInt("watch_later_card_bubble", 1);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean LJIIJJI() {
        return !Intrinsics.areEqual(WatchLaterKeva.LIZ().getString("watch_later_entrance_anim", ""), LJIILIIL());
    }

    public static String LJIILIIL() {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(i2);
        sb.append(i3);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean LIZJ(Aweme aweme) {
        int[] iArr = C010Q.LIZ;
        if (iArr == null) {
            iArr = new int[0];
        }
        if (aweme == null) {
            return false;
        }
        if (C1699130uCy.LJ(aweme) && CompilationDistributionStyleExperiment.LIZ()) {
            return false;
        }
        if (aweme.isCopyRightLongVideo()) {
            if (!C167800dt.LIZ || ArraysKt___ArraysKt.contains(iArr, aweme.getAwemeType())) {
                return false;
            }
            return true;
        }
        if (aweme.isAd() || aweme.isMultiImage() || ArraysKt___ArraysKt.contains(iArr, aweme.getAwemeType())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final void LJIIIIZZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int iHashCode = enterFrom.hashCode();
        if (iHashCode != -1763074219) {
            if (iHashCode != -756743561) {
                if (iHashCode == 1691937916 && enterFrom.equals("homepage_hot")) {
                    WatchLaterKeva.LIZ().storeInt("watch_later_pop_over_homepage_hot", 1);
                    return;
                }
                return;
            }
            if (!enterFrom.equals("watch_later_play")) {
                return;
            }
            WatchLaterKeva.LIZ().storeInt("watch_later_pop_over_watch_later", 1);
            return;
        }
        if (!enterFrom.equals("homepage_mediumvideo")) {
            return;
        }
        WatchLaterKeva.LIZ().storeInt("watch_later_pop_over_channel", 1);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean LJIIIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        int iHashCode = enterFrom.hashCode();
        if (iHashCode != -1763074219) {
            if (iHashCode != -756743561) {
                if (iHashCode == 1691937916 && enterFrom.equals("homepage_hot") && !WatchLaterKeva.LIZ().contains("watch_later_pop_over_homepage_hot")) {
                    return true;
                }
                return false;
            }
            if (enterFrom.equals("watch_later_play") && !WatchLaterKeva.LIZ().contains("watch_later_pop_over_watch_later")) {
                return true;
            }
            return false;
        }
        if (enterFrom.equals("homepage_mediumvideo") && !WatchLaterKeva.LIZ().contains("watch_later_pop_over_channel")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final boolean LJ(long j, Aweme aweme) {
        int duration;
        if (aweme == null) {
            return false;
        }
        PlayProgressStruct playProgressStruct = aweme.playProgress;
        if (playProgressStruct == null || playProgressStruct.watchTimes <= 0) {
            Video video = aweme.getVideo();
            if (video != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            if (WatchLaterPageOptExperiment.LIZIZ) {
                Map map = (Map) WatchLaterWatchFinishedSettings.LIZ.getValue();
                if (map == null) {
                    return false;
                }
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Intrinsics.checkNotNullExpressionValue(((Map.Entry) it.next()).getKey(), "<get-key>(...)");
                    if (duration <= Integer.parseInt((String) r1) * 1000) {
                        if (duration - j > ((Number) r5.getValue()).intValue() * 1000) {
                            return false;
                        }
                    }
                }
                return false;
            }
            if (duration <= 0 || j / duration < C234300oc.LIZ) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final void LIZIZ(Context context, List<? extends Aweme> list, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C565250LzU.LIZ(context, list, bundle);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final void LJII(Context context, Bundle params, List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C1498805n5.LIZ(context, params, list, z);
    }

    @Override // com.ss.android.ugc.aweme.watchlater.service.IWatchLaterService
    public final Object LIZ(Context context, Aweme aweme, boolean z, boolean z2, Map<String, ? extends Object> map, Continuation<? super Boolean> continuation) {
        return new DataOperator().LIZIZ(context, aweme, z, z2, map, continuation);
    }
}
