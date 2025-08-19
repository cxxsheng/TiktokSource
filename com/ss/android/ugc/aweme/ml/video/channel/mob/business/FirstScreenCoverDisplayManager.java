package com.ss.android.ugc.aweme.ml.video.channel.mob.business;

import X.C14PC;
import X.C1689420txJ;
import X.C1B6H;
import X.C1B6I;
import X.C1B6J;
import X.C1BCQ;
import android.net.Uri;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFirstScreenCoverOpt;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager$stopRecord$2;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS72S0200100_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class FirstScreenCoverDisplayManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(506));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(505));
    public static final TransmitHandler LIZJ;
    public static volatile boolean LIZLLL;
    public static C1B6H LJ;
    public static C1B6H LJFF;
    public static FirstScreenCoverDisplayManager$stopRecord$2.AnonymousClass1 LJI;
    public static final C1B6J LJII;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StopRecordType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StopRecordType[] $VALUES;
        public static final StopRecordType ManualRefresh;
        public static final StopRecordType Pause;
        public static final StopRecordType Scroll;
        public static final StopRecordType Unknown;

        public static EnumEntries<StopRecordType> getEntries() {
            return $ENTRIES;
        }

        public static StopRecordType[] values() {
            return (StopRecordType[]) $VALUES.clone();
        }

        static {
            StopRecordType stopRecordType = new StopRecordType("Unknown", 0);
            Unknown = stopRecordType;
            StopRecordType stopRecordType2 = new StopRecordType("Scroll", 1);
            Scroll = stopRecordType2;
            StopRecordType stopRecordType3 = new StopRecordType("Pause", 2);
            Pause = stopRecordType3;
            StopRecordType stopRecordType4 = new StopRecordType("ManualRefresh", 3);
            ManualRefresh = stopRecordType4;
            StopRecordType[] stopRecordTypeArr = {stopRecordType, stopRecordType2, stopRecordType3, stopRecordType4};
            $VALUES = stopRecordTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stopRecordTypeArr);
        }

        public static StopRecordType valueOf(String str) {
            return (StopRecordType) Enum.valueOf(StopRecordType.class, str);
        }

        public StopRecordType(String str, int i) {
        }
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZLLL() {
        C1B6H c1b6h = LJ;
        if (c1b6h != null && !c1b6h.LJIILJJIL) {
            return false;
        }
        C1B6H c1b6h2 = LJFF;
        if (c1b6h2 != null && !c1b6h2.LJIILJJIL) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1B6J] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FirstScreenCoverDisplayManager_<clinit>_handler");
        LIZJ = transmitHandler;
        LJII = new C1BCQ() { // from class: X.1B6J
            @Override // X.C1BCQ
            public final void LIZ(RecyclerView.ViewHolder vh) {
                Intrinsics.checkNotNullParameter(vh, "vh");
            }

            @Override // X.C1BCQ
            public final void LIZIZ(C2ItemViewHolder vh) {
                Intrinsics.checkNotNullParameter(vh, "vh");
            }

            @Override // X.C1BCQ
            public final void LIZJ(RecyclerView.ViewHolder vh) {
                Intrinsics.checkNotNullParameter(vh, "vh");
            }

            @Override // X.C1BCQ
            public final void onViewRecycled(RecyclerView.ViewHolder vh) {
                Intrinsics.checkNotNullParameter(vh, "vh");
            }

            @Override // X.C1BCQ
            public final void LIZLLL(RecyclerView.ViewHolder vh, C2Model c2Model, int i) {
                Intrinsics.checkNotNullParameter(vh, "vh");
                if (c2Model instanceof InterfaceC942300aWH) {
                    Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
                    FirstScreenCoverDisplayManager.LJ(((InterfaceC942300aWH) c2Model).getAweme());
                }
            }
        };
    }

    public static void LJ(Aweme aweme) {
        if (aweme != null && LIZLLL) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1B6H c1b6h = LJFF;
            if (c1b6h != null || (c1b6h = LJ) != null) {
                LJIIIIZZ(new ALambdaS72S0200100_46(aweme, jCurrentTimeMillis, c1b6h, 0));
            }
        }
    }

    public static void LJIIIIZZ(Function0 function0) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, (AbstractCoroutineContextElement) LIZIZ.getValue(), null, new FirstScreenCoverDisplayManager$runTask$1(function0, null), 2, null);
    }

    public static C1B6H LIZJ(Aweme aweme) {
        C1B6H c1b6h = LJ;
        if (c1b6h != null && !c1b6h.LJIILJJIL && c1b6h.LIZLLL.contains(aweme)) {
            return c1b6h;
        }
        C1B6H c1b6h2 = LJFF;
        if (c1b6h2 != null && !c1b6h2.LJIILJJIL && c1b6h2.LIZLLL.contains(aweme)) {
            return c1b6h2;
        }
        return null;
    }

    public static void LJIIJ(StopRecordType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (LIZLLL && LIZIZ()) {
            LIZLLL = false;
            LJIIIIZZ(new ALambdaS877S0100000_46(type, 904));
            LIZJ.post(new Runnable() { // from class: com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager$stopRecord$2
                public CallbackRunnable _d_p;

                /* renamed from: com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager$stopRecord$2$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Runnable {
                    public static final AnonymousClass1 a = new AnonymousClass1();
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FirstScreenCoverDisplayManager.LJI = null;
                        FirstScreenCoverDisplayManager.LJIIIIZZ(AFLambdaS344S0000000_46.get$arr$(446));
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TransmitHandler transmitHandler = FirstScreenCoverDisplayManager.LIZJ;
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.a;
                    FirstScreenCoverDisplayManager.LJI = anonymousClass1;
                    transmitHandler.postDelayed(anonymousClass1, ((C14PC) MLChannelFirstScreenCoverOpt.LIZIZ.getValue()).LIZ() * 1000);
                }
            });
        }
    }

    public static void LJIIIZ(C1B6H c1b6h) throws JSONException {
        Object objValueOf;
        int i;
        String str;
        int i2;
        int i3;
        Iterator it = ((LinkedHashMap) c1b6h.LJ).entrySet().iterator();
        while (true) {
            objValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            C1B6I c1b6i = (C1B6I) ((Map.Entry) it.next()).getValue();
            if (c1b6i.LJFF) {
                str = "homepage_mediumvideo_cover_loaded";
            } else {
                str = "homepage_mediumvideo_cover_fail";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("item_id", c1b6i.LIZ.getAid());
            jSONObject.put("url", String.valueOf(c1b6i.LIZIZ));
            jSONObject.put("load_duration", c1b6i.LIZJ);
            jSONObject.put("bind_gap", c1b6i.LJII - c1b6h.LJIIIZ);
            jSONObject.put("duration", c1b6i.LIZLLL);
            ImageInfo imageInfo = c1b6i.LJ;
            if (imageInfo != null) {
                i2 = imageInfo.LIZJ;
            } else {
                i2 = -1;
            }
            jSONObject.put("image_origin", i2);
            jSONObject.put("card_type", C1689420txJ.LIZ(c1b6i.LIZ));
            jSONObject.put("success_index", c1b6i.LJI);
            jSONObject.put("total_count", c1b6h.LJI + c1b6h.LJII);
            ChanFeedVideoStruct chanFeedVideoStruct = c1b6i.LIZ.chanFeedVideo;
            if (chanFeedVideoStruct != null) {
                objValueOf = chanFeedVideoStruct.source;
            }
            jSONObject.put("video_source", String.valueOf(objValueOf));
            jSONObject.put("reload_index", c1b6h.LIZ);
            if (!c1b6h.LIZIZ) {
                i3 = 0;
            } else if (c1b6h.LIZJ) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            jSONObject.put("cache_strategy", i3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager", "sendCoverLoadEvent", "(Lcom/ss/android/ugc/aweme/ml/video/channel/mob/business/FirstScreenCoverDisplayManager$RecordSession;Lcom/ss/android/ugc/aweme/ml/video/channel/mob/business/FirstScreenCoverDisplayManager$CoverInfo;)V", "0");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", c1b6h.LJIIJJI - c1b6h.LJIIIIZZ);
        jSONObject2.put("session_gap", c1b6h.LJIIJ - c1b6h.LJIIIZ);
        jSONObject2.put("success_count", c1b6h.LJI);
        jSONObject2.put("total_count", c1b6h.LJI + c1b6h.LJII);
        jSONObject2.put("all_success", c1b6h.LJIIL);
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        for (String str2 : c1b6h.LJFF) {
            if (!TextUtils.isEmpty(str2)) {
                if (i4 > 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(str2);
                i4++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        jSONObject2.put("video_source", string);
        jSONObject2.put("reload_index", c1b6h.LIZ);
        if (!c1b6h.LIZIZ) {
            i = 0;
        } else if (c1b6h.LIZJ) {
            i = 1;
        } else {
            i = 2;
        }
        jSONObject2.put("cache_strategy", i);
        StopRecordType stopRecordType = c1b6h.LJIILIIL;
        if (stopRecordType != null) {
            objValueOf = Integer.valueOf(stopRecordType.ordinal());
        }
        jSONObject2.put("finish_type", objValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_cover_load_finish", jSONObject2, "com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager", "sendCoverLoadFinishEvent", "(Lcom/ss/android/ugc/aweme/ml/video/channel/mob/business/FirstScreenCoverDisplayManager$RecordSession;)V", "0");
        StopRecordType stopRecordType2 = c1b6h.LJIILIIL;
        if (stopRecordType2 != null) {
            stopRecordType2.ordinal();
        }
    }

    public static void LJI(final Aweme aweme, boolean z) {
        if (aweme != null && !LIZLLL()) {
            if (z) {
                LJ(aweme);
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            LJIIIIZZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager$notifyCoverLoadStart$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
                    C1B6H c1b6hLIZJ = FirstScreenCoverDisplayManager.LIZJ(aweme);
                    if (c1b6hLIZJ != null) {
                        Aweme aweme2 = aweme;
                        long j = jCurrentTimeMillis;
                        if (c1b6hLIZJ.LIZLLL.contains(aweme2) && c1b6hLIZJ.LJIIIIZZ < 0) {
                            c1b6hLIZJ.LJIIIIZZ = j;
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZ(C1B6H c1b6h, StopRecordType stopRecordType) throws JSONException {
        if (c1b6h == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(stopRecordType, "<set-?>");
        c1b6h.LJIILIIL = stopRecordType;
        if (c1b6h.LJ.isEmpty()) {
            LJIIIZ(c1b6h);
            c1b6h.LIZ();
            return;
        }
        if (c1b6h.LJ.size() == c1b6h.LJI) {
            c1b6h.LJIIL = true;
        }
        if (c1b6h.LJ.size() != c1b6h.LJI + c1b6h.LJII) {
            return;
        }
        LJIIIZ(c1b6h);
        c1b6h.LIZ();
    }

    public static void LJFF(final Aweme aweme, final Uri uri, final long j) {
        if (aweme != null && !LIZLLL()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            LJIIIIZZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager$notifyCoverLoadFail$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    String str;
                    Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
                    C1B6H c1b6hLIZJ = FirstScreenCoverDisplayManager.LIZJ(aweme);
                    if (c1b6hLIZJ != null) {
                        Aweme aweme2 = aweme;
                        long j2 = jCurrentTimeMillis;
                        Uri uri2 = uri;
                        long j3 = j;
                        if (c1b6hLIZJ.LJ.containsKey(aweme2)) {
                            c1b6hLIZJ.LJIIJJI = j2;
                            Set<String> set = c1b6hLIZJ.LJFF;
                            ChanFeedVideoStruct chanFeedVideoStruct = aweme2.chanFeedVideo;
                            if (chanFeedVideoStruct != null) {
                                str = chanFeedVideoStruct.source;
                            } else {
                                str = null;
                            }
                            set.add(String.valueOf(str));
                            C1B6I c1b6i = (C1B6I) ((LinkedHashMap) c1b6hLIZJ.LJ).get(aweme2);
                            if (c1b6i != null && c1b6i.LIZJ < 0) {
                                c1b6i.LIZIZ = uri2;
                                c1b6i.LIZJ = j3;
                                c1b6i.LIZLLL = j2 - c1b6hLIZJ.LJIIIIZZ;
                                c1b6i.LJFF = false;
                                c1b6hLIZJ.LJII++;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("notifyCoverLoadFail aweme desc: ");
                                sb.append(aweme2.getDesc());
                                StringBuilderCache.release(sb);
                            }
                            if (!FirstScreenCoverDisplayManager.LIZLLL && c1b6hLIZJ.LJ.size() == c1b6hLIZJ.LJI + c1b6hLIZJ.LJII) {
                                FirstScreenCoverDisplayManager.LJIIIZ(c1b6hLIZJ);
                                c1b6hLIZJ.LIZ();
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LJII(final Aweme aweme, final Uri uri, final long j, final ImageInfo imageInfo) {
        if (aweme != null && !LIZLLL()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            LJIIIIZZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager$notifyCoverLoadSuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    String str;
                    Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
                    C1B6H c1b6hLIZJ = FirstScreenCoverDisplayManager.LIZJ(aweme);
                    if (c1b6hLIZJ != null) {
                        Aweme aweme2 = aweme;
                        long j2 = jCurrentTimeMillis;
                        Uri uri2 = uri;
                        long j3 = j;
                        ImageInfo imageInfo2 = imageInfo;
                        if (c1b6hLIZJ.LJ.containsKey(aweme2)) {
                            c1b6hLIZJ.LJIIJJI = j2;
                            Set<String> set = c1b6hLIZJ.LJFF;
                            ChanFeedVideoStruct chanFeedVideoStruct = aweme2.chanFeedVideo;
                            if (chanFeedVideoStruct != null) {
                                str = chanFeedVideoStruct.source;
                            } else {
                                str = null;
                            }
                            set.add(String.valueOf(str));
                            C1B6I c1b6i = (C1B6I) ((LinkedHashMap) c1b6hLIZJ.LJ).get(aweme2);
                            if (c1b6i != null && c1b6i.LIZJ < 0) {
                                c1b6i.LIZIZ = uri2;
                                c1b6i.LIZJ = j3;
                                c1b6i.LIZLLL = j2 - c1b6hLIZJ.LJIIIIZZ;
                                c1b6i.LJ = imageInfo2;
                                c1b6i.LJFF = true;
                                int i = c1b6hLIZJ.LJI;
                                c1b6hLIZJ.LJI = i + 1;
                                c1b6i.LJI = i;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("notifyCoverLoadSuccess aweme desc: ");
                                sb.append(aweme2.getDesc());
                                StringBuilderCache.release(sb);
                            }
                            if (!FirstScreenCoverDisplayManager.LIZLLL && c1b6hLIZJ.LJ.size() == c1b6hLIZJ.LJI + c1b6hLIZJ.LJII) {
                                FirstScreenCoverDisplayManager.LJIIIZ(c1b6hLIZJ);
                                c1b6hLIZJ.LIZ();
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
