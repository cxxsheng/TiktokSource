package com.ss.android.ugc.aweme.feed.adapter;

import X.C1056660dUj;
import X.C21629519e6;
import X.InterfaceC1056670dUk;
import X.InterfaceC1971307h6;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.dataguard.cacheinvalidate.BusinessType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.experiment.SafetyCheckRecallCrashOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes45.dex */
public final class FeedRecallHelper {
    public static final FeedRecallHelper LIZ = new FeedRecallHelper();
    public static final Set<String> LIZIZ = Collections.synchronizedSet(new HashSet());
    public static final ArrayList<WeakReference<InterfaceC1971307h6>> LIZJ = new ArrayList<>();
    public static final TransmitHandler LIZLLL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedRecallHelper_<clinit>_mHandler");
        LIZLLL = transmitHandler;
        C1056660dUj.LIZIZ(BusinessType.FEED_VIDEO, new InterfaceC1056670dUk() { // from class: X.087n
            @Override // X.InterfaceC1056670dUk
            public final void LLJJJJJIL(BusinessType businessType, String str) {
                FeedRecallHelper.LIZ.getClass();
                FeedRecallHelper.LJFF("ICacheInvalidateCallback: jsonStr = " + str + ' ');
                if (businessType != BusinessType.FEED_VIDEO || TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    ArrayList arrayList = (ArrayList) new Gson().fromJson(str, new TypeToken<ArrayList<C086S>>() { // from class: X.087o
                    }.getType());
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            String strLIZ = ((C086S) next).LIZ();
                            if (strLIZ != null) {
                                FeedRecallHelper.LIZIZ.add(strLIZ);
                            }
                        }
                        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
                        String str2 = "ICacheInvalidateCallback: mRecallAidSet = " + FeedRecallHelper.LIZIZ + ' ';
                        feedRecallHelper.getClass();
                        FeedRecallHelper.LJFF(str2);
                        FeedRecallHelper.LIZLLL.post(new Runnable() { // from class: X.07iT
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Iterator<WeakReference<InterfaceC1971307h6>> it2 = FeedRecallHelper.LIZJ.iterator();
                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                while (it2.hasNext()) {
                                    WeakReference<InterfaceC1971307h6> next2 = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                    InterfaceC1971307h6 interfaceC1971307h6 = next2.get();
                                    if (interfaceC1971307h6 != null) {
                                        Set<String> set = FeedRecallHelper.LIZIZ;
                                        Intrinsics.checkNotNullExpressionValue(set, "access$getMRecallAidSet$p(...)");
                                        interfaceC1971307h6.LLLLLJLJLL(set);
                                    }
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ada.FeedRecallHelper$1", "ocal1", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        });
    }

    public static boolean LJ(Aweme aweme) {
        return PrivacyPermissionService.LIZIZ.LIZ(aweme);
    }

    public static boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        return LIZIZ.contains(str);
    }

    public static void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log(4, "FeedRecallHelperALog", msg);
    }

    public static void LJII(InterfaceC1971307h6 interfaceC1971307h6) {
        LIZ(new ALambdaS835S0100000_4(interfaceC1971307h6, 193));
    }

    public static void LJIIIZ(InterfaceC1971307h6 interfaceC1971307h6) {
        LIZ(new ALambdaS835S0100000_4(interfaceC1971307h6, 194));
    }

    public static void LIZ(final Function0 function0) {
        if (((Boolean) SafetyCheckRecallCrashOptExp.LIZ.getValue()).booleanValue()) {
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                function0.invoke();
                return;
            } else {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.07pY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
                return;
            }
        }
        function0.invoke();
    }

    public static String LIZLLL(Aweme aweme) {
        String aid;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (C21629519e6.LJIILLIIL(aweme)) {
            if (aid != null) {
                if (StringsKt__StringsJVMKt.startsWith$default(aid, "story_", false, 2, null)) {
                    String strSubstring = aid.substring(6);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return strSubstring;
                }
                return aid;
            }
            return "";
        }
        if (aid != null) {
            return aid;
        }
        return "";
    }

    public static void LJIIIIZZ(String str) {
        if (str == null || LIZIZ(str)) {
            return;
        }
        LIZIZ.add(str);
        Iterator<WeakReference<InterfaceC1971307h6>> it = LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<InterfaceC1971307h6> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            InterfaceC1971307h6 interfaceC1971307h6 = next.get();
            if (interfaceC1971307h6 != null) {
                Set<String> mRecallAidSet = LIZIZ;
                Intrinsics.checkNotNullExpressionValue(mRecallAidSet, "mRecallAidSet");
                interfaceC1971307h6.LLLLLJLJLL(mRecallAidSet);
            }
        }
    }

    public static void LIZJ(List list, boolean z) {
        Aweme awemeM838clone;
        String aid;
        String nickname;
        User author;
        String aid2;
        String nickname2;
        User author2;
        String nickname3;
        if (z) {
            if (LIZIZ.size() > 0 && list != null && !list.isEmpty()) {
                Iterator it = list.iterator();
                Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlin.collections.MutableIterator<com.ss.android.ugc.aweme.feed.model.Aweme?>");
                Iterator itAsMutableIterator = TypeIntrinsics.asMutableIterator(it);
                while (itAsMutableIterator.hasNext()) {
                    Aweme aweme = (Aweme) itAsMutableIterator.next();
                    if (!LJ(aweme)) {
                        String strLIZLLL = LIZLLL(aweme);
                        if (!TextUtils.isEmpty(strLIZLLL) && LIZIZ.contains(strLIZLLL)) {
                            if (aweme != null && !aweme.isJumpDetailVideoErrorType()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("deleteFilterRecallAwemeForSetData: deleteAweme, aid = ");
                                sb.append(aweme.getAid());
                                sb.append(" , ");
                                User author3 = aweme.getAuthor();
                                if (author3 != null) {
                                    nickname3 = author3.getNickname();
                                } else {
                                    nickname3 = null;
                                }
                                sb.append(nickname3);
                                LJFF(StringBuilderCache.release(sb));
                                itAsMutableIterator.remove();
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("deleteFilterRecallAwemeForSetData: isJumpDetailVideoErrorType = true, aid = ");
                                if (aweme != null) {
                                    aid2 = aweme.getAid();
                                } else {
                                    aid2 = null;
                                }
                                sb2.append(aid2);
                                sb2.append(" , ");
                                if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                                    nickname2 = author2.getNickname();
                                } else {
                                    nickname2 = null;
                                }
                                sb2.append(nickname2);
                                LJFF(StringBuilderCache.release(sb2));
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        if (LIZIZ.size() > 0 && list != null && list.size() > 0) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Aweme aweme2 = (Aweme) list.get(i);
                if (!LJ(aweme2)) {
                    if (LIZIZ.contains(LIZLLL(aweme2))) {
                        if (aweme2 != null) {
                            if (aweme2.getAwemeType() != -1) {
                                aweme2.setAwemeType(-1);
                                awemeM838clone = aweme2.m838clone();
                                if (awemeM838clone != null) {
                                    TypeIntrinsics.asMutableList(list).set(i, awemeM838clone);
                                }
                            }
                        } else {
                            awemeM838clone = null;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("updateFilterRecallAwemeForSetData: cloneAweme(type = -1) aid = ");
                        if (awemeM838clone != null) {
                            aid = awemeM838clone.getAid();
                        } else {
                            aid = null;
                        }
                        sb3.append(aid);
                        sb3.append(" , ");
                        if (awemeM838clone != null && (author = awemeM838clone.getAuthor()) != null) {
                            nickname = author.getNickname();
                        } else {
                            nickname = null;
                        }
                        sb3.append(nickname);
                        LJFF(StringBuilderCache.release(sb3));
                    }
                }
            }
        }
    }

    public static int LJI(int i, List list, boolean z, boolean z2) {
        String nickname;
        String nickname2;
        String nickname3;
        int i2 = 0;
        if (z2) {
            if (LIZIZ.size() > 0 && list != null && list.size() > 0) {
                ArrayList arrayList = new ArrayList();
                int size = list.size();
                int i3 = 0;
                while (i2 < size) {
                    Aweme aweme = (Aweme) list.get(i2);
                    if (!LJ(aweme)) {
                        if (LIZIZ.contains(LIZLLL(aweme))) {
                            if (i2 == i && !z) {
                                if (aweme.getAwemeType() != -1) {
                                    Aweme awemeM838clone = aweme.m838clone();
                                    Intrinsics.checkNotNullExpressionValue(awemeM838clone, "clone(...)");
                                    awemeM838clone.setAwemeType(-1);
                                    list.set(i2, awemeM838clone);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("recallCurrentAwemeDeleteCache: cloneAweme(type = -1) aid = ");
                                    sb.append(awemeM838clone.getAid());
                                    sb.append(" , ");
                                    User author = awemeM838clone.getAuthor();
                                    if (author != null) {
                                        nickname3 = author.getNickname();
                                    } else {
                                        nickname3 = null;
                                    }
                                    sb.append(nickname3);
                                    LJFF(StringBuilderCache.release(sb));
                                    i3 = 1;
                                }
                            } else {
                                arrayList.add(aweme);
                            }
                        }
                    }
                    i2++;
                }
                if (arrayList.isEmpty()) {
                    return i3;
                }
                Iterator it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Aweme aweme2 = (Aweme) next;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("recallCurrentAwemeDeleteCache: deleteAweme aid = ");
                    sb2.append(aweme2.getAid());
                    sb2.append(" , ");
                    User author2 = aweme2.getAuthor();
                    if (author2 != null) {
                        nickname2 = author2.getNickname();
                    } else {
                        nickname2 = null;
                    }
                    sb2.append(nickname2);
                    LJFF(StringBuilderCache.release(sb2));
                    list.remove(aweme2);
                }
                if (i3 == 1) {
                    return 3;
                }
                return 2;
            }
        } else if (LIZIZ.size() > 0 && list != null && list.size() > 0) {
            int size2 = list.size();
            int i4 = 0;
            while (i2 < size2) {
                Aweme aweme3 = (Aweme) list.get(i2);
                if (!LJ(aweme3)) {
                    String strLIZLLL = LIZLLL(aweme3);
                    Set<String> set = LIZIZ;
                    if ((set.contains(strLIZLLL) || set.contains(aweme3.getAid())) && aweme3.getAwemeType() != -1) {
                        Aweme awemeM838clone2 = aweme3.m838clone();
                        Intrinsics.checkNotNullExpressionValue(awemeM838clone2, "clone(...)");
                        awemeM838clone2.setAwemeType(-1);
                        list.set(i2, awemeM838clone2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("recallCurrentAwemeUpdateStatus: cloneAweme(type = -1) aid = ");
                        sb3.append(awemeM838clone2.getAid());
                        sb3.append(" , ");
                        User author3 = awemeM838clone2.getAuthor();
                        if (author3 != null) {
                            nickname = author3.getNickname();
                        } else {
                            nickname = null;
                        }
                        sb3.append(nickname);
                        LJFF(StringBuilderCache.release(sb3));
                        i4 = 1;
                    }
                }
                i2++;
            }
            return i4;
        }
        return 0;
    }
}
