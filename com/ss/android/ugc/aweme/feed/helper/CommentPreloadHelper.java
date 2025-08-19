package com.ss.android.ugc.aweme.feed.helper;

import X.C087300Ei;
import X.C087400Ej;
import X.C1020003s3;
import X.C1049360dIx;
import X.C1053000dOp;
import X.C1066400dkR;
import X.C1066410dkS;
import X.C1067430dm6;
import X.C1070590drC;
import X.C16EO;
import X.C1894850zIe;
import X.C1975607hn;
import X.C199875132g;
import X.C2026907q4;
import X.C21629219e3;
import X.C21629519e6;
import X.InterfaceC1070580drB;
import Y.ACallableS411S0100000_24;
import Y.AObjectS144S0100000_4;
import android.app.Activity;
import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.CommentPreloadOptAB;
import com.ss.android.ugc.aweme.experiment.FeedAdCommentPreloadOpt;
import com.ss.android.ugc.aweme.feed.helper.CommentPreloadHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService;
import com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPreloadHelper {
    public static Aweme LIZIZ;
    public static Aweme LJ;
    public static volatile long LJFF;
    public static C1049360dIx LJI;
    public static C1894850zIe LJII;
    public static Task<CommentItemList> LJIIIIZZ;
    public static AObjectS144S0100000_4 LJIIIZ;
    public static boolean LJIIJ;
    public static int LJIIJJI;
    public static final int LJIILIIL;
    public static final Boolean[] LJIILJJIL;
    public static boolean LJIILL;
    public static int LJIILLIIL;
    public static final int LJIIZILJ;
    public static final Map<Integer, String> LJIJ;
    public static final Lazy LJIJI;
    public static final Lazy LJIJJ;
    public static final Lazy LJIJJLI;
    public static final Lazy LJIL;
    public static boolean LIZ = true;
    public static String LIZJ = "";
    public static int LIZLLL = -1;
    public static final Map<String, Boolean> LJIIL = new LinkedHashMap();

    public static final Runnable LIZJ() {
        return (Runnable) LJIJJ.getValue();
    }

    public static final Handler LIZLLL() {
        return (Handler) LJIJI.getValue();
    }

    public static Runnable LJ() {
        return (Runnable) LJIJJLI.getValue();
    }

    static {
        int i = C1070590drC.LIZJ;
        LJIILIIL = i;
        Boolean[] boolArr = new Boolean[i];
        for (int i2 = 0; i2 < i; i2++) {
            boolArr[i2] = Boolean.FALSE;
        }
        LJIILJJIL = boolArr;
        LJIIZILJ = C1070590drC.LIZLLL;
        LJIJ = new LinkedHashMap();
        LJIJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS300S0000000_4.get$arr$(382));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LJIJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS322S0000000_24.get$arr$(381));
        LJIJJLI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS322S0000000_24.get$arr$(382));
        LJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS322S0000000_24.get$arr$(380));
    }

    @JvmStatic
    public static final void LIZIZ() {
        C1066400dkR c1066400dkR;
        C1049360dIx c1049360dIx = LJI;
        if (c1049360dIx != null) {
            String aid = c1049360dIx.LIZ.getAid();
            String str = c1049360dIx.LIZIZ;
            synchronized (C1066410dkS.class) {
                if (StringUtilsKt.isNonNullOrEmpty(aid) && (c1066400dkR = C1066410dkS.LIZ) != null) {
                    if (c1066400dkR.LIZJ && TextUtils.equals(c1066400dkR.LIZ, aid) && TextUtils.equals(c1066400dkR.LIZIZ, str)) {
                        C1066410dkS.LIZ(3, aid);
                    }
                    C1066410dkS.LIZ = null;
                }
            }
            LJI = null;
        }
        LIZ = true;
        LJIIJJI = 0;
        LIZIZ = null;
        if (LJ != null) {
            QmiHandler.removeCallbacks2(LIZLLL(), LIZJ());
            LJ = null;
        }
        LJIILLIIL = 0;
        ((LinkedHashMap) LJIIL).clear();
        Arrays.fill(LJIILJJIL, Boolean.FALSE);
        QmiHandler.removeCallbacks2(LIZLLL(), LJ());
        LIZJ = "";
        if (LJIIIIZZ != null) {
            C1894850zIe c1894850zIe = LJII;
            if (c1894850zIe != null) {
                c1894850zIe.cancel();
                LJII = null;
            }
            LJIIIIZZ = null;
        }
    }

    @JvmStatic
    public static final boolean LJI(String str) {
        if (Intrinsics.areEqual("homepage_hot", str)) {
            return true;
        }
        SmartCommentPreloadService.Companion.getClass();
        if (C1067430dm6.LIZ.isMoreScene(str)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJII(String str) {
        LJIIJ = true;
        if (LJI(str) && LJIIIIZZ == null) {
            if (LJ != null) {
                QmiHandler.removeCallbacks2(LIZLLL(), LIZJ());
                QmiHandler.removeCallbacks2(LIZLLL(), LJ());
                LJ = null;
            }
            LIZ = false;
        }
    }

    @JvmStatic
    public static final void LJIIIZ(C1049360dIx c1049360dIx) {
        int iHashCode;
        FragmentActivity fragmentActivity;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPreloadHelper preloadReal(): aid=");
        sb.append(c1049360dIx.LIZ.getAid());
        sb.append(", act's aid=");
        Map<Integer, String> map = LJIJ;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Activity currentActivity = appMonitor.getCurrentActivity();
        int iHashCode2 = 0;
        if (currentActivity != null) {
            iHashCode = currentActivity.hashCode();
        } else {
            iHashCode = 0;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        sb.append((String) linkedHashMap.get(Integer.valueOf(iHashCode)));
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        Map<String, Boolean> map2 = LJIIL;
        Object obj = ((LinkedHashMap) map2).get(c1049360dIx.LIZ.getAid());
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return;
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        Activity currentActivity2 = appMonitor.getCurrentActivity();
        if (currentActivity2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity2;
        } else {
            fragmentActivity = null;
        }
        if (iPadMultiScreenDelegate.LJIILL(fragmentActivity, null)) {
            return;
        }
        AwemeControl awemeControl = c1049360dIx.LIZ.getAwemeControl();
        if (awemeControl != null && !awemeControl.canComment()) {
            return;
        }
        String aid = c1049360dIx.LIZ.getAid();
        Activity currentActivity3 = appMonitor.getCurrentActivity();
        if (currentActivity3 != null) {
            iHashCode2 = currentActivity3.hashCode();
        }
        if (!StringExtKt.LIZIZ(aid, (String) linkedHashMap.get(Integer.valueOf(iHashCode2))) && C087300Ei.LIZ) {
            C1053000dOp.LJFF("CommentPreloadHelper preloadReal return: activity's aid not equals");
            return;
        }
        map2.put(c1049360dIx.LIZ.getAid(), bool);
        C1894850zIe c1894850zIe = new C1894850zIe();
        LJFF = System.currentTimeMillis();
        LJIIIIZZ = Task.call(new ACallableS411S0100000_24(c1049360dIx, 14), ThreadPoolHelper.getDefaultExecutor(), c1894850zIe.LIZ());
        LJI = c1049360dIx;
        LJII = c1894850zIe;
        String aid2 = c1049360dIx.LIZ.getAid();
        String str = c1049360dIx.LIZIZ;
        synchronized (C1066410dkS.class) {
            C1066410dkS.LIZ = new C1066400dkR(aid2, str);
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJJIJIIJIL(appMonitor.getCurrentActivity(), c1049360dIx.LIZ, c1049360dIx.LIZJ);
    }

    @JvmStatic
    public static final boolean LJFF(String str, String str2) {
        C1049360dIx c1049360dIx = LJI;
        if (c1049360dIx != null && C1020003s3.LIZ(c1049360dIx.LIZ.getAid(), str) && C1020003s3.LIZ(c1049360dIx.LIZIZ, str2)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZ(String str, Aweme aweme, int i) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPreloadHelper checkWhetherShouldPreload(): aid=");
        sb.append(aweme.getAid());
        sb.append(", eventType=");
        sb.append(str);
        sb.append(", videoType=");
        sb.append(i);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        Aweme aweme2 = LIZIZ;
        if (aweme2 != null && Intrinsics.areEqual(aweme2, aweme) && LIZ) {
            Aweme aweme3 = LJ;
            if (aweme3 == null || !Intrinsics.areEqual(aweme3, aweme)) {
                QmiHandler.removeCallbacks2(LIZLLL(), LIZJ());
                QmiHandler.removeCallbacks2(LIZLLL(), LJ());
                LIZLLL().postDelayed(LIZJ(), CommentPreloadOptAB.LJ);
                LIZJ = str;
                LIZLLL = i;
                LJ = aweme;
                Map<Integer, String> map = LJIJ;
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    iHashCode = currentActivity.hashCode();
                } else {
                    iHashCode = 0;
                }
                map.put(Integer.valueOf(iHashCode), aweme.getAid());
            }
        }
    }

    @JvmStatic
    public static final void LJIIIIZZ(String eventType, Aweme aweme, int i) {
        Aweme awemeLJII;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPreloadHelper judge preload: aid=");
        sb.append(aweme.getAid());
        sb.append(", eventType=");
        sb.append(eventType);
        sb.append(", videoType=");
        sb.append(i);
        sb.append(", isLongVideo=");
        sb.append(LJIILL);
        sb.append(", times=");
        sb.append(LJIILLIIL);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        String strJoinToString$default = null;
        if (!C2026907q4.LIZIZ(aweme) && aweme.isCanPlay() && !aweme.isDelete()) {
            if (!C21629519e6.LJJJJLL(aweme)) {
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if (!privacyPermissionService.LIZ(aweme)) {
                    if (privacyPermissionService.LJIIJJI(aweme)) {
                        C1975607hn.LIZ.getClass();
                        if (!C1975607hn.LIZ(aweme)) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            if (aweme.getVideoControl() != null) {
                VideoControl videoControl = aweme.getVideoControl();
                Intrinsics.checkNotNull(videoControl);
                if (videoControl.timerStatus == 0) {
                    return;
                }
            }
            boolean zLIZJ = C21629219e3.LIZJ(eventType);
            if (!zLIZJ) {
                awemeLJII = C21629519e6.LJII(aweme);
                Intrinsics.checkNotNullExpressionValue(awemeLJII, "getContentAweme(...)");
            } else {
                awemeLJII = aweme;
            }
            if (awemeLJII.isCmtSwt()) {
                return;
            }
            CommentService.LIZ.getClass();
            if (CommentServiceImpl.LLLL().LLII(aweme)) {
                return;
            }
            if ((C16EO.LJJJJJL(aweme) && aweme.isProhibited()) || CommonAdDataBaseUtils.LJJIL(aweme)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (aweme.getOriginCommentIds() != null && !zLIZJ) {
                List<String> originCommentIds = aweme.getOriginCommentIds();
                Intrinsics.checkNotNull(originCommentIds);
                arrayList.addAll(originCommentIds);
            }
            if (!arrayList.isEmpty()) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            final C1049360dIx c1049360dIx = new C1049360dIx(awemeLJII, strJoinToString$default, eventType);
            if (!C087400Ej.LIZ) {
                Lazy lazy = FeedAdCommentPreloadOpt.LIZ;
                if (!aweme.isAd() || ((Number) FeedAdCommentPreloadOpt.LIZ.getValue()).intValue() != 1) {
                    SmartCommentPreloadService.Companion.getClass();
                    ISmartCommentPreloadService iSmartCommentPreloadService = C1067430dm6.LIZ;
                    if (!iSmartCommentPreloadService.enable() && (!aweme.isAd() || ((Number) FeedAdCommentPreloadOpt.LIZ.getValue()).intValue() != 2)) {
                        return;
                    }
                    SmartInputData smartInputDataLJFF = C199875132g.LJFF(aweme, eventType);
                    Map<String, Object> mapImportantMap = smartInputDataLJFF.importantMap();
                    mapImportantMap.put("trigger_type", Integer.valueOf(LJIIJJI));
                    mapImportantMap.put("predict_times", Integer.valueOf(LJIILLIIL));
                    iSmartCommentPreloadService.startSmartPreloadJudge(smartInputDataLJFF, new InterfaceC1070580drB() { // from class: X.0dr5
                        @Override // X.InterfaceC1070580drB
                        public final void LIZ(final Aweme aweme2, int i2, boolean z, float f) {
                            String aid;
                            String aid2;
                            String aid3;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("CommentPreloadHelper judge preload: result=");
                            sb2.append(z);
                            sb2.append(" score=");
                            sb2.append(f);
                            sb2.append(" errCode=");
                            sb2.append(i2);
                            C1053000dOp.LJI(StringBuilderCache.release(sb2));
                            if (i2 != 0) {
                                CommentPreloadHelper.LIZ = false;
                                return;
                            }
                            if (aweme2 != null) {
                                if (z) {
                                    Handler handlerLIZLLL = CommentPreloadHelper.LIZLLL();
                                    final C1049360dIx c1049360dIx2 = c1049360dIx;
                                    handlerLIZLLL.post(new Runnable() { // from class: X.0dr6
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (Intrinsics.areEqual(aweme2, CommentPreloadHelper.LIZIZ) && CommentPreloadHelper.LIZ) {
                                                CommentPreloadHelper.LJIIIZ(c1049360dIx2);
                                            }
                                        }
                                    });
                                    return;
                                }
                            } else if (z) {
                                return;
                            }
                            String aid4 = null;
                            if (aweme2 == null || (aid = aweme2.getAid()) == null || aid.length() == 0) {
                                return;
                            }
                            if (aweme2 != null) {
                                aid2 = aweme2.getAid();
                            } else {
                                aid2 = null;
                            }
                            Aweme aweme3 = CommentPreloadHelper.LIZIZ;
                            if (aweme3 != null) {
                                aid3 = aweme3.getAid();
                            } else {
                                aid3 = null;
                            }
                            if (!Intrinsics.areEqual(aid2, aid3)) {
                                return;
                            }
                            Map<String, Boolean> map = CommentPreloadHelper.LJIIL;
                            if (aweme2 != null) {
                                aid4 = aweme2.getAid();
                            }
                            map.put(aid4, Boolean.FALSE);
                            if (CommentPreloadHelper.LJIILL || CommentPreloadHelper.LJIILLIIL >= CommentPreloadHelper.LJIIZILJ) {
                                return;
                            }
                            CommentPreloadHelper.LJIILLIIL++;
                            QmiHandler.removeCallbacks2(CommentPreloadHelper.LIZLLL(), CommentPreloadHelper.LIZJ());
                            QmiHandler.removeCallbacks2(CommentPreloadHelper.LIZLLL(), CommentPreloadHelper.LJ());
                            CommentPreloadHelper.LIZLLL().postDelayed(CommentPreloadHelper.LIZJ(), C1070590drC.LIZIZ);
                        }
                    });
                    return;
                }
            }
            LJIIIZ(c1049360dIx);
        }
    }
}
