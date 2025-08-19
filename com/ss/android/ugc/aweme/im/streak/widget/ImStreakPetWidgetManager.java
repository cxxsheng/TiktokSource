package com.ss.android.ugc.aweme.im.streak.widget;

import X.C15NF;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1748600vUl;
import X.C1748610vUm;
import X.C552410Lem;
import X.C552420Len;
import X.C552430Leo;
import X.C552500Lev;
import X.C552510Lew;
import X.C552520Lex;
import X.C552530Ley;
import X.C552550Lf0;
import X.C555290LjQ;
import Y.AConsumerS100S0100000_13;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.transfer.model.GroupSplitBillInfoResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.utils.IMResManager;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.widget.utils.ResFetchScene;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetDescExp;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes6.dex */
public final class ImStreakPetWidgetManager {
    public static long LIZLLL;
    public static final ImStreakPetWidgetManager LIZ = new ImStreakPetWidgetManager();
    public static final C555290LjQ LIZIZ = new C555290LjQ();
    public static final ConcurrentHashMap<String, Long> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C15NF> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1748610vUm> LJFF = new ConcurrentHashMap<>();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(198));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(348));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(199));
    public static final CoroutineScope LJIIIZ = CoroutineScopeKt.CoroutineScope(ImThreadManager.LJ().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C552520Lex(CoroutineExceptionHandler.Key)));

    public static boolean LJ() {
        return ((Boolean) LJI.getValue()).booleanValue();
    }

    public static void LJIIJJI() {
        if (!LJ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LJIIIZ, null, null, new ImStreakPetWidgetManager$startListenStreakDataChange$1(null), 3, null);
    }

    public final void LJIIJ() {
        Class<?> clsLIZJ;
        if (!LJ() || (clsLIZJ = PlatformAbility.LIZIZ.getUg().LIZJ()) == null) {
            return;
        }
        int[] appWidgetIds = AppWidgetManager.getInstance(C1740710vI2.LIZJ()).getAppWidgetIds(new ComponentName(C1740710vI2.LIZJ(), clsLIZJ));
        Intrinsics.checkNotNull(appWidgetIds);
        for (int i : appWidgetIds) {
            C555290LjQ c555290LjQ = LIZIZ;
            Context contextLIZJ = C1740710vI2.LIZJ();
            c555290LjQ.getClass();
            C555290LjQ.LIZIZ(i, contextLIZJ);
        }
        LIZJ(C1740710vI2.LIZJ(), true, false, appWidgetIds);
    }

    public static int[] LIZ(List list) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : C552550Lf0.LIZIZ().entrySet()) {
            if (list.contains(entry.getValue())) {
                arrayList.add(entry.getKey());
            }
        }
        return CollectionsKt___CollectionsKt.toIntArray(arrayList);
    }

    public static void LJIIL(String conversationId, boolean z) {
        Conversation conversationLJII;
        String strLJIJ;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (LJ() && (conversationLJII = C1723450uqC.LIZ().LJII(conversationId)) != null && (strLJIJ = ConversationExtKt.LJIJ(conversationLJII)) != null && strLJIJ.length() != 0) {
            int[] iArrLIZ = LIZ(CollectionsKt__CollectionsKt.mutableListOf(strLJIJ));
            if (iArrLIZ.length == 0) {
                C1748600vUl.LJFF(C1748600vUl.LIZ, "ImStreakPetWidgetManager", "trtFetchStreakPetWidget widgetIds is empty", 4);
            } else {
                LIZJ(C1740710vI2.LIZJ(), false, z, iArrLIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJFF(boolean r11, int[] r12) {
        /*
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            int r6 = r12.length
            r5 = 0
        L7:
            if (r5 >= r6) goto Lb7
            r9 = r12[r5]
            java.util.HashMap r1 = X.C552550Lf0.LIZIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L23
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r7.put(r0, r1)
        L20:
            int r5 = r5 + 1
            goto L7
        L23:
            if (r11 == 0) goto L20
            com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager r0 = com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager.LIZ
            r0.getClass()
            java.lang.String r0 = X.C552550Lf0.LIZJ
            r4 = 4
            java.lang.String r3 = "ImStreakPetWidgetManager"
            if (r0 == 0) goto L54
            java.util.List r1 = X.C552550Lf0.LIZ()
            boolean r1 = r1.contains(r0)
            if (r1 != 0) goto L54
        L3b:
            boolean r1 = X.C1748690vUu.LIZ(r0)
            if (r1 == 0) goto Lae
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            r7.put(r1, r0)
            X.C552550Lf0.LIZJ(r9, r0)
            com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager r0 = com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager.LIZ
            r0.getClass()
            LJIIJJI()
            goto L20
        L54:
            java.util.Set r10 = com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager.LIZIZ()
            X.0vUl r2 = X.C1748600vUl.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "topFriendList "
            r1.append(r0)
            r0 = 0
            if (r10 == 0) goto L6a
            java.lang.String r0 = r10.toString()
        L6a:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1748600vUl.LJFF(r2, r3, r0, r4)
            if (r10 == 0) goto Lab
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r2 = r10.iterator()
        L7f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r1 = r2.next()
            java.util.List r0 = X.C552550Lf0.LIZ()
            boolean r0 = r0.contains(r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto L7f
            r8.add(r1)
            goto L7f
        L99:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r8)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L3b
            if (r10 == 0) goto Lab
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r10)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L3b
        Lab:
            java.lang.String r0 = ""
            goto L3b
        Lae:
            X.0vUl r1 = X.C1748600vUl.LIZ
            java.lang.String r0 = "secUid is empty"
            X.C1748600vUl.LJFF(r1, r3, r0, r4)
            goto L20
        Lb7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager.LJFF(boolean, int[]):java.util.Map");
    }

    public static void LIZLLL(Context context, String secUid, Function1 function1) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LJ()) {
            C1748600vUl.LJFF(C1748600vUl.LIZ, "ImStreakPetWidgetManager", "widget is not enable", 4);
            return;
        }
        IMResManager iMResManager = IMResManager.LIZ;
        ResFetchScene resFetchScene = ResFetchScene.WIDGET;
        iMResManager.getClass();
        if (!IMResManager.LIZLLL(resFetchScene)) {
            IMResManager.LIZ(resFetchScene);
        }
        BuildersKt__Builders_commonKt.launch$default(LJIIIZ, null, null, new ImStreakPetWidgetManager$fetchWidgetGuideData$job$1(secUid, function1, context, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(X.C552500Lev r8, X.C552510Lew r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetMessageInfo$1
            if (r0 == 0) goto L88
            r5 = r10
            com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetMessageInfo$1 r5 = (com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetMessageInfo$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L88
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r2 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            if (r0 == 0) goto L47
            if (r0 != r4) goto L8e
            java.lang.Object r9 = r5.L$0
            X.0Lew r9 = (X.C552510Lew) r9
            kotlin.ResultKt.throwOnFailure(r2)
        L26:
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            if (r2 == 0) goto L42
            r0 = 20
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            float r0 = (float) r0
            android.graphics.Bitmap r2 = X.C552530Ley.LJII(r2, r0)
        L42:
            r9.LJ = r2
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0vUl r2 = X.C1748600vUl.LIZ
            java.lang.String r1 = r8.LJIIJ()
            java.lang.String r0 = r8.LJIIIZ()
            java.lang.String r3 = r2.LIZIZ(r1, r0)
            if (r3 == 0) goto L44
            r0 = 155(0x9b, float:2.17E-43)
            float r2 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r2, r0)
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r2, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r5.L$0 = r9
            r5.label = r4
            java.lang.Object r2 = X.C552530Ley.LJIIIIZZ(r1, r0, r3, r5)
            if (r2 != r6) goto L26
            return r6
        L88:
            com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetMessageInfo$1 r5 = new com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager$processWidgetMessageInfo$1
            r5.<init>(r7, r10)
            goto L12
        L8e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager.LJII(X.0Lev, X.0Lew, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object LJI(boolean z, List list, List list2, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ChatRoomApiUtil.LIZ.getImWidgetFriendInfo(UExKt.LIZLLL(list), 1, UExKt.LIZLLL(list2), z).timeout(ImSdkSlowDbOpCostLimitSettings.DEFAULT, TimeUnit.MILLISECONDS).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(cancellableContinuationImpl, (CancellableContinuation<? super GroupSplitBillInfoResponse>) 546), 82), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(cancellableContinuationImpl, (CancellableContinuation<? super GroupSplitBillInfoResponse>) 547), 82));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static void LIZJ(Context context, boolean z, boolean z2, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        try {
            if (!LJ()) {
                C1748600vUl.LJFF(C1748600vUl.LIZ, "ImStreakPetWidgetManager", "widget is not enable", 4);
                return;
            }
            if (System.currentTimeMillis() - LIZLLL < ((Number) LJIIIIZZ.getValue()).intValue() && !z2) {
                C1748600vUl.LJFF(C1748600vUl.LIZ, "ImStreakPetWidgetManager", "widget data update too frequently", 4);
                return;
            }
            AhaUtil.Companion.getClass();
            Context context2 = C1740710vI2.LIZJ();
            Intrinsics.checkNotNullParameter(context2, "context");
            if (!NetworkUtils.isNetworkAvailable(context2)) {
                C1748600vUl.LJFF(C1748600vUl.LIZ, "ImStreakPetWidgetManager", "network is not available", 4);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i : widgetIds) {
                if (i != 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            List list = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) LJFF(z, CollectionsKt___CollectionsKt.toIntArray(arrayList))).values());
            C1748600vUl c1748600vUl = C1748600vUl.LIZ;
            C1748600vUl.LJFF(c1748600vUl, "ImStreakPetWidgetManager", String.valueOf(list), 4);
            if (list.isEmpty()) {
                C1748600vUl.LJFF(c1748600vUl, "ImStreakPetWidgetManager", "setUidList is empty", 4);
                for (int i2 : widgetIds) {
                    LIZIZ.getClass();
                    C555290LjQ.LIZIZ(i2, context);
                }
                return;
            }
            LIZLLL = System.currentTimeMillis();
            BuildersKt__Builders_commonKt.launch$default(LJIIIZ, null, null, new ImStreakPetWidgetManager$fetchWidgetDataAndGenerateBitmap$job$1(list, context, null), 3, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.w.ImStreakPetWidgetManager", "fetchWidgetDataAndGenerateBitmap", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchWidgetDataAndGenerateBitmap error: ");
            sb.append(e.getMessage());
            C1748600vUl.LJI(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIIZZ(X.C552510Lew r9, X.C552500Lev r10, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager.LJIIIIZZ(X.0Lew, X.0Lev, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Bitmap LIZIZ(C552500Lev c552500Lev, Context context, boolean z, C552410Lem dynamicConfig, C552430Leo c552430Leo) {
        Bitmap bitmap;
        Object next;
        long jLongValue;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        C552510Lew c552510LewLJI = c552500Lev.LJI();
        String strLJFF = null;
        if (c552510LewLJI != null && c552510LewLJI.LJIIIIZZ != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dynamicConfig, "dynamicConfig");
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1c8c, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s_1_res_0x7f0a7ef6);
            C552510Lew c552510LewLJI2 = c552500Lev.LJI();
            if (c552510LewLJI2 != null) {
                bitmap = c552510LewLJI2.LJIIIIZZ;
            } else {
                bitmap = null;
            }
            imageView.setImageBitmap(bitmap);
            int iIntValue = 0;
            if (((Number) IMStreakPetWidgetDescExp.LIZ.getValue()).intValue() == 1) {
                strLJFF = dynamicConfig.LJI();
            } else {
                long jLIZJ = C1748600vUl.LIZJ();
                List<C552430Leo> listLJIILL = c552500Lev.LJIILL();
                if (listLJIILL != null) {
                    Iterator<T> it = listLJIILL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            C552430Leo c552430Leo2 = (C552430Leo) next;
                            Long lLIZ = c552430Leo2.LIZ();
                            long jLongValue2 = 0;
                            if (lLIZ != null) {
                                jLongValue = lLIZ.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            if (jLongValue <= jLIZJ) {
                                Long lLIZJ = c552430Leo2.LIZJ();
                                if (lLIZJ != null) {
                                    jLongValue2 = lLIZJ.longValue();
                                }
                                if (jLIZJ <= jLongValue2) {
                                    Integer numLIZIZ3 = c552430Leo2.LIZIZ();
                                    C552420Len c552420LenLJII = c552500Lev.LJII();
                                    if (c552420LenLJII != null) {
                                        numLIZIZ = c552420LenLJII.LIZIZ();
                                    } else {
                                        numLIZIZ = null;
                                    }
                                    if (Intrinsics.areEqual(numLIZIZ3, numLIZIZ)) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C552430Leo c552430Leo3 = (C552430Leo) next;
                    if (c552430Leo3 != null) {
                        strLJFF = c552430Leo3.LJFF();
                    }
                }
            }
            C552420Len c552420LenLJII2 = c552500Lev.LJII();
            if (c552420LenLJII2 != null && (numLIZIZ2 = c552420LenLJII2.LIZIZ()) != null) {
                iIntValue = numLIZIZ2.intValue();
            }
            return C552530Ley.LIZIZ(viewInflate, iIntValue, strLJFF, c552500Lev, z);
        }
        if (c552430Leo != null) {
            return C552530Ley.LJI(context, c552500Lev, c552430Leo, z);
        }
        return C552530Ley.LIZLLL(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIIZ(X.C552500Lev r24, android.content.Context r25, boolean r26, java.lang.String r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 1503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.streak.widget.ImStreakPetWidgetManager.LJIIIZ(X.0Lev, android.content.Context, boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
