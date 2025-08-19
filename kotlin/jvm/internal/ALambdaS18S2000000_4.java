package kotlin.jvm.internal;

import X.C2386509Gq;
import X.C2386609Gr;
import android.util.LruCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.WatchHistory;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.ml.video.model.FeedItemListV2;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class ALambdaS18S2000000_4 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S2000000_4 aLambdaS18S2000000_4, Object obj) {
        Pair oldList = (Pair) obj;
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        IMUserRepository.LJJJJIZL(aLambdaS18S2000000_4.s1, aLambdaS18S2000000_4.s0, "user_info", (String) oldList.getSecond(), (List) oldList.getFirst());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS18S2000000_4 aLambdaS18S2000000_4, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", -1);
        creativeMobEvent.appendParam("album_id", aLambdaS18S2000000_4.s0);
        creativeMobEvent.appendParam("asset_id", aLambdaS18S2000000_4.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S2000000_4 aLambdaS18S2000000_4, Object obj) {
        Throwable th = (Throwable) obj;
        String str = aLambdaS18S2000000_4.s0;
        Intrinsics.checkNotNull(str);
        String str2 = aLambdaS18S2000000_4.s1;
        Intrinsics.checkNotNull(th);
        String strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(th);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("top_activity", str);
        eventMapBuilder.appendParam("url", str2);
        eventMapBuilder.appendParam("method_stack", strStackTraceToString);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_route_tracker", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logMusicRouteStatusInternal", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S2000000_4 aLambdaS18S2000000_4, Object obj) {
        Aweme aweme;
        long jIntValue;
        Integer numLIZ;
        FeedItemListV2 it = (FeedItemListV2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<Aweme> items = it.getItems();
        if (items != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.first((List) items)) != null) {
            String str = aLambdaS18S2000000_4.s0;
            String str2 = aLambdaS18S2000000_4.s1;
            LruCache<String, C2386609Gr> lruCache = C2386509Gq.LIZ;
            WatchHistory watchHistoryLJJLIIIJLJLI = it.LJJLIIIJLJLI();
            if (watchHistoryLJJLIIIJLJLI != null && (numLIZ = watchHistoryLJJLIIIJLJLI.LIZ()) != null) {
                jIntValue = numLIZ.intValue();
            } else {
                jIntValue = 0;
            }
            C2386509Gq.LIZJ(jIntValue, aweme, str, str2, true);
            AwemeService.LJIJI().LLIIIZ(aweme);
        }
        List<Aweme> items2 = it.getItems();
        if (items2 != null) {
            return (Aweme) CollectionsKt___CollectionsKt.first((List) items2);
        }
        return null;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS18S2000000_4(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto L5;
                case 3: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS18S2000000_4.<init>(java.lang.String, java.lang.String, int):void");
    }
}
