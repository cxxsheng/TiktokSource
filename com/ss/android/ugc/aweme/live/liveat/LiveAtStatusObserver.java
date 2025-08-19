package com.ss.android.ugc.aweme.live.liveat;

import O.O;
import X.C19RT;
import X.C19TB;
import X.C19TR;
import X.C1EWE;
import X.C978530bSi;
import Y.AConsumerS128S0100000_41;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS169S1100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class LiveAtStatusObserver extends C19TB {
    public static final LiveAtStatusObserver LIZ = new LiveAtStatusObserver();
    public static final HashMap<String, Long> LIZIZ = new HashMap<>();

    public static void LJIILLIIL(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        C1EWE.LIZIZ(4, "LiveAtStatus_", log);
    }

    @Override // X.C19TB
    public final void LIZ(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        LJIILL(mContext, "bind");
    }

    @Override // X.C19TB
    public final void LIZJ(final MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        C978530bSi.LIZ.getClass();
        C978530bSi.LIZIZ.postDelayed(new Runnable() { // from class: X.19TQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19TR c19tr = mContext.getMParams().LJJIJIIJI;
                if (c19tr != null) {
                    c19tr.LIZIZ();
                }
            }
        }, 400L);
        LJIILL(mContext, "select");
    }

    @Override // X.C19TB
    public final void LIZLLL(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        C19TR c19tr = mContext.getMParams().LJJIJIIJI;
        if (c19tr != null) {
            c19tr.LIZLLL();
        }
        Aweme awemeLIZIZ = C19RT.LIZIZ(mContext);
        if (awemeLIZIZ != null) {
            awemeLIZIZ.isMobliveAtStatusClick = false;
        }
    }

    @Override // X.C19TB
    public final void LJFF(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        C19TR c19tr = mContext.getMParams().LJJIJIIJI;
        if (c19tr != null) {
            c19tr.clear();
        }
        mContext.getMParams().LJJIJIIJI = null;
    }

    @Override // X.C19TB
    public final void LJIIIIZZ(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        C19TR c19tr = mContext.getMParams().LJJIJIIJI;
        if (c19tr != null) {
            c19tr.pause();
        }
    }

    @Override // X.C19TB
    public final void LJIIIZ(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        C19TR c19tr = mContext.getMParams().LJJIJIIJI;
        if (c19tr != null) {
            c19tr.resume();
        }
    }

    @JvmStatic
    public static final void LJIILL(MensaContext mContext, String from) {
        String nickname;
        User author;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(from, "from");
        try {
            LJIILJJIL(mContext, from);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv125.liv703", "fetrosta", "java/lang/Exception", ProfileManager.VERSION);
            Aweme awemeLIZIZ = C19RT.LIZIZ(mContext);
            if (awemeLIZIZ != null && (author = awemeLIZIZ.getAuthor()) != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            LJIILLIIL(O.C("from = ", from, "   fetch error  ", nickname));
        }
    }

    public static void LJIILJJIL(MensaContext mensaContext, String str) {
        Boolean boolValueOf;
        ArrayList arrayList;
        String aid;
        String strRelease;
        String strRelease2;
        String strRelease3;
        String strRelease4;
        String aid2;
        User author;
        String aid3;
        long jLongValue;
        User author2;
        User author3;
        User author4;
        List<TextExtraStruct> textExtra;
        User author5;
        List<TextExtraStruct> textExtra2;
        boolean z;
        Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        String nickname = null;
        int i = 0;
        if (awemeLIZIZ != null && (textExtra2 = awemeLIZIZ.getTextExtra()) != null) {
            if ((textExtra2 instanceof Collection) && textExtra2.isEmpty()) {
                z = false;
                boolValueOf = Boolean.valueOf(z);
            } else {
                for (TextExtraStruct struct : textExtra2) {
                    LiveAtStatusObserver liveAtStatusObserver = LIZ;
                    Intrinsics.checkNotNull(struct);
                    liveAtStatusObserver.getClass();
                    Intrinsics.checkNotNullParameter(struct, "struct");
                    if (struct.getType() == 0 && (struct.getSubtype() == 3 || struct.getSubtype() == 4)) {
                        z = true;
                        break;
                    }
                }
                z = false;
                boolValueOf = Boolean.valueOf(z);
            }
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("from = ");
            sb.append(str);
            sb.append("   该短视频直接展示老的直播态  ");
            Aweme awemeLIZIZ2 = C19RT.LIZIZ(mensaContext);
            if (awemeLIZIZ2 != null && (author5 = awemeLIZIZ2.getAuthor()) != null) {
                nickname = author5.getNickname();
            }
            sb.append(nickname);
            LJIILLIIL(StringBuilderCache.release(sb));
            return;
        }
        Aweme awemeLIZIZ3 = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ3 != null && (textExtra = awemeLIZIZ3.getTextExtra()) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : textExtra) {
                if (((TextExtraStruct) obj).getType() == 0) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((TextExtraStruct) it.next()).getUserId());
            }
        } else {
            arrayList = null;
        }
        if (CollectionUtils.isEmpty(arrayList)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("from = ");
            sb2.append(str);
            sb2.append("   该短视频没有at对象  ");
            Aweme awemeLIZIZ4 = C19RT.LIZIZ(mensaContext);
            if (awemeLIZIZ4 != null && (author4 = awemeLIZIZ4.getAuthor()) != null) {
                nickname = author4.getNickname();
            }
            sb2.append(nickname);
            LJIILLIIL(StringBuilderCache.release(sb2));
            return;
        }
        Aweme awemeLIZIZ5 = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ5 != null && awemeLIZIZ5.cantDrawLiveStatus) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("from = ");
            sb3.append(str);
            sb3.append("   该短视频没法成功绘制  ");
            Aweme awemeLIZIZ6 = C19RT.LIZIZ(mensaContext);
            if (awemeLIZIZ6 != null && (author3 = awemeLIZIZ6.getAuthor()) != null) {
                nickname = author3.getNickname();
            }
            sb3.append(nickname);
            LJIILLIIL(StringBuilderCache.release(sb3));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Long> map = LIZIZ;
        Aweme awemeLIZIZ7 = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ7 != null) {
            aid = awemeLIZIZ7.getAid();
        } else {
            aid = null;
        }
        if (map.containsKey(aid)) {
            Aweme awemeLIZIZ8 = C19RT.LIZIZ(mensaContext);
            if (awemeLIZIZ8 != null) {
                aid3 = awemeLIZIZ8.getAid();
            } else {
                aid3 = null;
            }
            Long l = map.get(aid3);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (jCurrentTimeMillis - jLongValue <= UnitUtils.second2Mill(ABManager.getInstance().getLongValue(true, "live_x_video_at_fetch_time", 31744, 10L))) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("from = ");
                sb4.append(str);
                sb4.append("   ");
                sb4.append(ABManager.getInstance().getLongValue(true, "live_x_video_at_fetch_time", 31744, 10L));
                sb4.append("s之内已经请求过了  ");
                Aweme awemeLIZIZ9 = C19RT.LIZIZ(mensaContext);
                if (awemeLIZIZ9 != null && (author2 = awemeLIZIZ9.getAuthor()) != null) {
                    nickname = author2.getNickname();
                }
                sb4.append(nickname);
                LJIILLIIL(StringBuilderCache.release(sb4));
                return;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("from = ");
        sb5.append(str);
        sb5.append("   开始请求探活  ");
        Aweme awemeLIZIZ10 = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ10 != null && (author = awemeLIZIZ10.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb5.append(nickname);
        LJIILLIIL(StringBuilderCache.release(sb5));
        IAdSupportService iAdSupportServiceLJIJ = LiveAdSupportService.LJIJ();
        Aweme awemeLIZIZ11 = C19RT.LIZIZ(mensaContext);
        String str2 = "";
        if (arrayList == null) {
            strRelease = "";
            strRelease2 = "";
            strRelease3 = "";
            strRelease4 = "";
        } else {
            Iterator it2 = arrayList.iterator();
            strRelease = "";
            strRelease2 = "";
            strRelease3 = "";
            strRelease4 = "";
            while (it2.hasNext()) {
                Object next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str3 = (String) next;
                if (i != arrayList.size() - 1) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease);
                    sb6.append(str3);
                    sb6.append(',');
                    strRelease = StringBuilderCache.release(sb6);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(strRelease2);
                    sb7.append("2,");
                    strRelease2 = StringBuilderCache.release(sb7);
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(strRelease3);
                    sb8.append(iAdSupportServiceLJIJ.LJIIIIZZ(awemeLIZIZ11));
                    sb8.append(',');
                    strRelease3 = StringBuilderCache.release(sb8);
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(strRelease4);
                    sb9.append(iAdSupportServiceLJIJ.LJIIL(awemeLIZIZ11));
                    sb9.append(',');
                    strRelease4 = StringBuilderCache.release(sb9);
                } else {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(strRelease);
                    sb10.append(str3);
                    strRelease = StringBuilderCache.release(sb10);
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append(strRelease2);
                    sb11.append('2');
                    strRelease2 = StringBuilderCache.release(sb11);
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append(strRelease3);
                    sb12.append(iAdSupportServiceLJIJ.LJIIIIZZ(awemeLIZIZ11));
                    strRelease3 = StringBuilderCache.release(sb12);
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append(strRelease4);
                    sb13.append(iAdSupportServiceLJIJ.LJIIL(awemeLIZIZ11));
                    strRelease4 = StringBuilderCache.release(sb13);
                }
                i = i2;
            }
        }
        HashMap<String, Long> map2 = LIZIZ;
        Aweme awemeLIZIZ12 = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ12 != null && (aid2 = awemeLIZIZ12.getAid()) != null) {
            str2 = aid2;
        }
        map2.put(str2, Long.valueOf(jCurrentTimeMillis));
        LiveOuterService.LLLLLLIL().LLLIILIL().LJI().checkUserLiveStatus(strRelease, strRelease2, strRelease3, strRelease4, null, ProfileManager.VERSION, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.live.liveat.LiveAtStatusObserver$doFetchRoomStatus$2
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second, "at", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS169S1100000_44(mensaContext, str, 6), 39), new AConsumerS128S0100000_41((Function1) AFLambdaS383S0000000_25.get$arr$(429), 39));
    }
}
