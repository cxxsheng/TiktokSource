package com.ss.android.ugc.aweme.im.topwindow.data;

import X.AbstractC1860600yPP;
import X.AbstractC1861480yQp;
import X.C0FF8;
import X.C1709920uUN;
import X.C1740710vI2;
import X.C1754620veT;
import X.C1859530yNg;
import X.C1859540yNh;
import X.C1860780yPh;
import X.C1860790yPi;
import X.C1861500yQr;
import X.C1861580yQz;
import X.C1861890yRU;
import X.C20433714qi;
import X.C579200Mgt;
import X.InterfaceC1109500erx;
import X.InterfaceC1863550yUA;
import X.InterfaceC515840K4t;
import Y.ACallableS15S1000000_36;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.im.core.service.IMCoreProxyService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.client.callback.IInitListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.SingleSessionData;
import com.ss.android.ugc.aweme.im.sdk.setting.IMGlobalPlaneTopWindowSessionLimitSettings;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalTopWindowUIExp;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.sessionlist.model.BaseCellModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS87S1000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GlobalPlaneTopWindowManager implements InterfaceC515840K4t {
    public static final GlobalPlaneTopWindowManager a;
    public static final ConcurrentHashMap<String, C1860790yPi> b;
    public static final MutableLiveData<List<C1860790yPi>> c;
    public static final MutableLiveData<Pair<String, String>> d;
    public static final NextLiveData<Pair<String, Boolean>> e;
    public static boolean f;
    public static boolean g;
    public static final List<InterfaceC1109500erx> h;
    public static final ConcurrentHashMap<String, Long> i;
    public static final C1861500yQr j;

    @Override // X.InterfaceC515840K4t
    public final void onDeleteExternalInteract(String id, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // X.InterfaceC515840K4t
    public final void onQuerySessionData(Map<String, AbstractC1860600yPP> dataList, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }

    @Override // X.InterfaceC515840K4t
    public final void onUpdateBusinessData(List<BaseCellModel> list, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // X.InterfaceC515840K4t
    public final void onUpdateExternalInteract(AbstractC1861480yQp interact, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(interact, "interact");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    public final void LJ() {
        BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
        companion.getClass();
        Intrinsics.checkNotNullParameter(this, "callback");
        if (!BaseSessionListLogic.mCallbacks.contains(this)) {
            companion.LJIIL(this);
        }
        String strLIZIZ = C1861890yRU.LIZIZ();
        LIZ(strLIZIZ, "cold_launch", true, new ALambdaS87S1000000_36(strLIZIZ, 5));
        ImTask.callInBackground("GlobalPlaneMobUtils_mobMessageStatusShow", new ACallableS15S1000000_36("cold_launch", 2));
    }

    public final void LJFF() {
        IMLog.i("ImPlane", "global_plane unSubscribe");
        b.clear();
        c.setValue(CollectionsKt__CollectionsKt.emptyList());
        f = false;
        g = false;
        C20433714qi c20433714qiLIZIZ = IMCoreProxyService.LIZJ().LIZIZ();
        C1861500yQr listener = j;
        c20433714qiLIZIZ.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        SDKManager.o.getIIMSdkDependencyInjectService().removeInitListener(listener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0yQr, com.bytedance.im.core.client.callback.IInitListener] */
    static {
        GlobalPlaneTopWindowManager globalPlaneTopWindowManager = new GlobalPlaneTopWindowManager();
        a = globalPlaneTopWindowManager;
        b = new ConcurrentHashMap<>();
        c = new MutableLiveData<>();
        d = new MutableLiveData<>();
        e = new NextLiveData<>();
        h = new ArrayList();
        i = new ConcurrentHashMap<>();
        ?? r2 = new IInitListener() { // from class: X.0yQr
            @Override // com.bytedance.im.core.client.callback.IInitListener
            public final void onInboxInitEnd(int i2) {
            }

            @Override // com.bytedance.im.core.client.callback.IInitListener
            public final void onInboxInitMessageEnd(int i2) {
            }

            @Override // com.bytedance.im.core.client.callback.IInitListener
            public final void onInitMessageEnd() {
            }

            @Override // com.bytedance.im.core.client.callback.IInitListener
            public final void onInitEnd() {
                if (ABImGlobalPlaneExp.LJ(-1)) {
                    GlobalPlaneTopWindowManager globalPlaneTopWindowManager2 = GlobalPlaneTopWindowManager.a;
                    String strLIZIZ = C1861890yRU.LIZIZ();
                    GlobalPlaneTopWindowManager.LIZ(strLIZIZ, BuiltinFetcher.BUILTIN_DIR, false, new ALambdaS87S1000000_36(strLIZIZ, 6));
                    ImTask.callInBackground("GlobalPlaneMobUtils_mobMessageStatusShow", new ACallableS15S1000000_36(BuiltinFetcher.BUILTIN_DIR, 2));
                }
            }
        };
        j = r2;
        BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
        companion.getClass();
        if (!BaseSessionListLogic.mCallbacks.contains(globalPlaneTopWindowManager)) {
            InterfaceC1863550yUA.LIZ.getClass();
            if (ABImGlobalPlaneExp.LIZ()) {
                companion.LJIIL(globalPlaneTopWindowManager);
            }
        }
        IMCoreProxyService.LIZJ().LIZIZ().getClass();
        SDKManager.o.getIIMSdkDependencyInjectService().addInitListener(r2);
    }

    public static int LIZJ() {
        int i2;
        Collection<C1860790yPi> collectionValues = b.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        int i3 = 0;
        for (C1860790yPi c1860790yPi : collectionValues) {
            Intrinsics.checkNotNull(c1860790yPi);
            if (C1861890yRU.LJFF(c1860790yPi) > 0) {
                i3++;
            }
        }
        int iMin = Math.min(i3, ((Number) IMGlobalPlaneTopWindowSessionLimitSettings.LIZ.getValue()).intValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTopWindowHeight itemCount = ");
        sb.append(iMin);
        IMLog.LIZIZ("ImPlane", StringBuilderCache.release(sb));
        if (iMin == 0) {
            return 0;
        }
        int statusBarHeight = UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext());
        if (ABImGlobalTopWindowUIExp.LIZ()) {
            i2 = 64;
        } else {
            i2 = 72;
        }
        int iDp = (int) UExKt.dp(i2);
        int iDp2 = (int) UExKt.dp(44);
        int iDp3 = (int) UExKt.dp(44);
        int i4 = 12;
        int iDp4 = (int) UExKt.dp(12);
        if (ABImGlobalTopWindowUIExp.LIZ()) {
            i4 = 20;
        }
        return (iDp * iMin) + iDp4 + iDp2 + iDp3 + ((int) UExKt.dp(i4)) + statusBarHeight;
    }

    public static C1860790yPi LIZIZ(final AbstractC1860600yPP abstractC1860600yPP) {
        final int i2;
        String strLJIIIIZZ;
        C1860780yPh c1860780yPhLIZIZ;
        int followStatus;
        int followerStatus;
        String str;
        String uid;
        String strLJ;
        int iLIZ;
        boolean z;
        boolean z2;
        Integer num;
        final Conversation conversation = abstractC1860600yPP.LIZ;
        String conversationId = conversation.getConversationId();
        long jLJ = C1754620veT.LJ(conversationId);
        String strLJIJ = ConversationExtKt.LJIJ(conversation);
        C0FF8 c0ff8 = new C0FF8();
        String strValueOf = String.valueOf(jLJ);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = strValueOf;
        userRequestParam.LIZIZ = strLJIJ;
        c0ff8.LIZ.LJ = "FamiliarTopDataManager-assembleSession";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        final IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
        Conversation conversation2 = abstractC1860600yPP.LIZ;
        Intrinsics.checkNotNullParameter(conversation2, "conversation");
        if (!conversation2.isSingleChat() && conversation2.isGroupChat()) {
            i2 = 20;
        } else {
            i2 = 0;
        }
        if (!conversation.isSingleChat() && conversation.isGroupChat()) {
            if (conversation.getCoreInfo() != null && !TextUtils.isEmpty(conversation.getCoreInfo().getName())) {
                strLJIIIIZZ = conversation.getCoreInfo().getName();
            } else {
                strLJIIIIZZ = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140cf);
            }
        } else {
            String conversationId2 = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            strLJIIIIZZ = C579200Mgt.LJIIIIZZ(jLJ, "session.name", conversationId2, strLJIJ);
        }
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "";
        }
        if (strLJIIIIZZ.length() == 0) {
            strLJIIIIZZ = abstractC1860600yPP.LJIIIZ();
        }
        if (strLJIIIIZZ.length() == 0) {
            return null;
        }
        C1859540yNh c1859540yNhLJ = abstractC1860600yPP.LJ();
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof FragmentActivity) {
            c1860780yPhLIZIZ = new C1859530yNg((FragmentActivity) mainActivity).LIZIZ(conversation, c1859540yNhLJ);
        } else {
            c1860780yPhLIZIZ = null;
        }
        UnreadState unreadStateLJIIJ = abstractC1860600yPP.LJIIJ();
        if (iMUserLJJIFFI != null) {
            followStatus = iMUserLJJIFFI.getFollowStatus();
            followerStatus = iMUserLJJIFFI.getFollowerStatus();
        } else {
            followStatus = -1;
            followerStatus = 0;
        }
        Pair[] pairArr = new Pair[3];
        if (conversation.isGroupChat()) {
            if (ConversationExtKt.LLD(conversation)) {
                str = "fans_group";
            } else {
                str = "group";
            }
            if (ConversationExtKt.LLIIZ(conversation)) {
                str = "nearby_group";
            }
            if (ConversationExtKt.LLJ(conversation)) {
                str = "school_group";
            }
        } else {
            str = "private";
        }
        pairArr[0] = new Pair("chat_type", str);
        pairArr[1] = new Pair("relation_tag", String.valueOf(followStatus));
        pairArr[2] = new Pair("to_relation_tag", String.valueOf(followerStatus));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("global_plane assembleSession, title1 = ");
        sb.append(strLJIIIIZZ);
        sb.append(", conversationId = ");
        sb.append(conversationId);
        sb.append(", uid = ");
        if (iMUserLJJIFFI != null) {
            uid = iMUserLJJIFFI.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", unread = ");
        sb.append(unreadStateLJIIJ.LIZLLL());
        sb.append("content = ");
        sb.append(c1859540yNhLJ.LIZIZ());
        sb.append(", readState = ");
        if (c1860780yPhLIZIZ != null) {
            strLJ = c1860780yPhLIZIZ.LJ();
        } else {
            strLJ = null;
        }
        sb.append(strLJ);
        sb.append(", ");
        IMLog.i("ImPlane", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(conversationId);
        String strValueOf2 = String.valueOf(jLJ);
        AppImageUri appImageUriLIZLLL = abstractC1860600yPP.LIZLLL();
        long sortOrder = conversation.getSortOrder();
        boolean z3 = abstractC1860600yPP.LJI;
        String strLIZIZ = abstractC1860600yPP.LIZLLL;
        if (strLIZIZ == null) {
            strLIZIZ = abstractC1860600yPP.LIZIZ();
            abstractC1860600yPP.LIZLLL = strLIZIZ;
        }
        String strLJIIIIZZ2 = abstractC1860600yPP.LJIIIIZZ();
        String strLJII = abstractC1860600yPP.LJII();
        if (abstractC1860600yPP instanceof SingleSessionData) {
            iLIZ = C1709920uUN.LIZ(((SingleSessionData) abstractC1860600yPP).LJJIFFI);
            z = ((SingleSessionData) abstractC1860600yPP).LJIIZILJ;
            z2 = ((SingleSessionData) abstractC1860600yPP).LJIJ;
            SingleSessionData singleSessionData = (SingleSessionData) abstractC1860600yPP;
            if (singleSessionData != null) {
                num = singleSessionData.LJIJI;
            }
            return new C1860790yPi(conversationId, strValueOf2, strLJIJ, c1860780yPhLIZIZ, i2, strLJIIIIZZ, c1859540yNhLJ, appImageUriLIZLLL, unreadStateLJIIJ, sortOrder, z3, strLIZIZ, mapMutableMapOf, strLJIIIIZZ2, strLJII, iLIZ, z, z2, num, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager$assembleSession$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(5);
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x01d4  */
                @Override // kotlin.jvm.functions.Function5
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.View r101, android.view.View r102, java.lang.Integer r103, java.lang.Integer r104, java.util.Map<java.lang.String, ? extends java.lang.String> r105) {
                    /*
                        Method dump skipped, instructions count: 727
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager$assembleSession$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            });
        }
        iLIZ = 0;
        z = false;
        z2 = false;
        num = null;
        return new C1860790yPi(conversationId, strValueOf2, strLJIJ, c1860780yPhLIZIZ, i2, strLJIIIIZZ, c1859540yNhLJ, appImageUriLIZLLL, unreadStateLJIIJ, sortOrder, z3, strLIZIZ, mapMutableMapOf, strLJIIIIZZ2, strLJII, iLIZ, z, z2, num, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager$assembleSession$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View v, View v2, Integer v3, Integer v4, Map<String, ? extends String> v5) {
                /*
                    Method dump skipped, instructions count: 727
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager$assembleSession$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
    }

    @Override // X.InterfaceC515840K4t
    public final void onDeleteSessionData(AbstractC1860600yPP data, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        if (!ABImGlobalPlaneExp.LJ(-1) || !c.hasObservers()) {
            return;
        }
        IMLog.i("ImPlane", "global_plane onDeleteSessionData");
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS867S0100000_36(data, 815));
    }

    @Override // X.InterfaceC515840K4t
    public final void insertOrUpdateSessionData(AbstractC1860600yPP data, UpdateConversationInfo updateConversationInfo, TraceLog traceLog) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
        if (!ABImGlobalPlaneExp.LJ(-1)) {
            return;
        }
        MutableLiveData<List<C1860790yPi>> mutableLiveData = c;
        if (!mutableLiveData.hasObservers()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("global_plane insertOrUpdateSessionData, topSessionList = ");
        List<C1860790yPi> value = mutableLiveData.getValue();
        if (value != null) {
            numValueOf = Integer.valueOf(value.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i("ImPlane", StringBuilderCache.release(sb));
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS867S0100000_36(data, 814));
    }

    public static boolean LIZLLL(String from, String showType, boolean z) {
        boolean zLJI;
        boolean z2;
        String str;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(showType, "showType");
        if (!ABImGlobalPlaneExp.LJ(-1)) {
            return false;
        }
        boolean z3 = !b.isEmpty();
        int iLIZJ = LIZJ();
        if (!z) {
            zLJI = C1861890yRU.LJI(from);
        } else {
            zLJI = true;
        }
        if (!Intrinsics.areEqual(from, "from_top_window_feed") ? !(!Intrinsics.areEqual(from, "from_top_window_familiar") || f) : !g) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTopWindowCanOpen = ");
        sb.append(z3);
        sb.append(", topWindowHeight = ");
        sb.append(iLIZJ);
        sb.append(" tabValid = ");
        sb.append(zLJI);
        sb.append(" singleShow = ");
        sb.append(z2);
        IMLog.LIZIZ("ImPlane", StringBuilderCache.release(sb));
        if (z3 && iLIZJ != 0 && zLJI && z2) {
            return true;
        }
        if (z3 && iLIZJ != 0) {
            if (!zLJI) {
                str = "wrong_page";
            } else {
                str = "another_page_has_showed";
            }
        } else {
            str = "no_message";
        }
        C1861580yQz.LIZ(str, from, showType, false);
        return false;
    }

    public static void LIZ(final String from, final String showType, final boolean z, final Function1 callback) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!ABImGlobalPlaneExp.LJ(-1)) {
            return;
        }
        IMLog.i("ImPlane", "global_plane checkOpenTopWindowView");
        if (!z && !C1861890yRU.LJI(from)) {
            C1861580yQz.LIZ("wrong_page", from, showType, false);
            return;
        }
        if (f) {
            if (!Intrinsics.areEqual(from, "from_top_window_feed")) {
                C1861580yQz.LIZ("another_page_has_showed", from, showType, false);
            }
        } else {
            if (g) {
                if (!Intrinsics.areEqual(from, "from_top_window_familiar")) {
                    C1861580yQz.LIZ("another_page_has_showed", from, showType, false);
                    return;
                }
                return;
            }
            NoticeSessionUtilsKt.LIZJ("GlobalPlaneTopWindowManager_checkOpenTopWindowView", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager$checkOpenTopWindowView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                /* JADX WARN: Removed duplicated region for block: B:170:0x01d8 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:184:0x00dc A[SYNTHETIC] */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    /*
                        Method dump skipped, instructions count: 1030
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager$checkOpenTopWindowView$1.invoke():java.lang.Object");
                }
            }, true);
        }
    }
}
