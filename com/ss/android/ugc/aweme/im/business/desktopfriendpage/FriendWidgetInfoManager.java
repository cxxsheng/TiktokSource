package com.ss.android.ugc.aweme.im.business.desktopfriendpage;

import X.C0FF8;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C470940ISb;
import X.C552420Len;
import X.C552500Lev;
import X.C552630Lf8;
import X.C559630LqQ;
import X.InterfaceC552700LfF;
import Y.AConsumerS100S0100000_13;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.ImWidgetFriendExperiment;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS45S1300000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS95S1200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class FriendWidgetInfoManager {
    public final InterfaceC552700LfF LIZ;
    public final ConcurrentHashMap<String, C552500Lev> LIZIZ;
    public final ConcurrentHashMap<Integer, String> LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public final AtomicBoolean LJFF;
    public final Lazy LJI;
    public final Paint LJII;

    public boolean LJIIIZ() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAccount().isLogin() && !platformAbility.getSecurityCompliance().isTeenModeON()) {
            return true;
        }
        return false;
    }

    public final void LJIILJJIL() {
        this.LIZJ.clear();
        this.LIZJ.putAll(C1754050vdY.LJ().LJJLI());
    }

    public List<String> LJI() {
        ArrayList arrayList = new ArrayList();
        Collection<String> collectionValues = this.LIZJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (Object obj : collectionValues) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        String str = this.LIZLLL;
        if (str != null) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public FriendWidgetInfoManager() {
        IMWidgetManager callback = IMWidgetManager.LIZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = new ConcurrentHashMap<>();
        ConcurrentHashMap<Integer, String> concurrentHashMap = new ConcurrentHashMap<>();
        this.LIZJ = concurrentHashMap;
        this.LJFF = new AtomicBoolean(false);
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(230));
        Paint paint = new Paint(1);
        paint.setTextSize(UnitUtils.dp2px(14.0d));
        this.LJII = paint;
        LJIILJJIL();
        ImTask.postTaskAfterBootFinish("FriendWidgetInfoManager_checkTopFriendValid", new ALambdaS844S0100000_13(this, 449));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("manager init：");
        sb.append(concurrentHashMap.toString());
        IMLog.i(StringBuilderCache.release(sb));
    }

    public final void LIZ() {
        CopyOnWriteArraySet<String> copyOnWriteArraySetLJ;
        String str;
        boolean z = false;
        TopKFriendsManager.LJI.LIZ("initData", false);
        TopKFriendsManager.TopKFriendListData topKFriendListData = TopKFriendsManager.LIZJ;
        String secUid = null;
        if (topKFriendListData != null && (copyOnWriteArraySetLJ = topKFriendListData.LJ()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull(copyOnWriteArraySetLJ)) != null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = str;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "IMFriendWidgetInfoManager-getValidTopFriend";
            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(this, 424));
            if (iMUserLJIILJJIL == null || iMUserLJIILJJIL.isBlocked() || iMUserLJIILJJIL.getFollowStatus() != 2) {
                z = true;
            }
            this.LJ = z;
            if (iMUserLJIILJJIL != null) {
                secUid = iMUserLJIILJJIL.getSecUid();
            }
            this.LIZLLL = secUid;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkTopFriendValid, topOneFriendInvalid=");
            sb.append(this.LJ);
            IMLog.i(StringBuilderCache.release(sb));
        }
    }

    public boolean LJIILL(String str) {
        if (str == null || !ImWidgetFriendExperiment.LIZ() || !Intrinsics.areEqual(this.LIZLLL, str)) {
            return false;
        }
        return true;
    }

    public boolean LJIILLIIL(String str) {
        if (str == null) {
            return false;
        }
        if (!LJIILL(str) && !this.LIZJ.values().contains(str)) {
            return false;
        }
        return true;
    }

    public static int[] LJIIIIZZ(Context context) {
        int[] appWidgetIds;
        Class<?> clsLJ = PlatformAbility.LIZIZ.getUg().LJ();
        if (clsLJ == null) {
            return new int[0];
        }
        try {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            if (appWidgetManager == null || (appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, clsLJ))) == null) {
                return new int[0];
            }
            return appWidgetIds;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.desktopfriendpage.fri11", "gwidids", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            IMLog.e("widget_manager", th);
            return new int[0];
        }
    }

    public void LJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceEmpty:reason = ");
        sb.append(reason);
        sb.append(", top1=");
        sb.append(this.LIZLLL);
        IMLog.i(StringBuilderCache.release(sb));
        this.LIZIZ.clear();
        this.LIZLLL = null;
        this.LIZJ.clear();
    }

    public void LJFF(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZIZ.clear();
        LIZ();
        LJIILJJIL();
        if (LJIIIZ()) {
            LIZIZ(reason);
        } else {
            this.LIZ.LIZ(reason);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceReinit:reason = ");
        sb.append(reason);
        sb.append(", top1=");
        sb.append(this.LIZLLL);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public boolean LJIIJJI(IMUser iMUser) {
        boolean z;
        if (iMUser == null) {
            return false;
        }
        if (!iMUser.isBlocked() && iMUser.getFollowStatus() == 2) {
            z = false;
        } else {
            z = true;
        }
        if (Intrinsics.areEqual(iMUser.getSecUid(), this.LIZLLL) && z == this.LJ) {
            return false;
        }
        return true;
    }

    public void LIZLLL(Set<String> secUidList) {
        String str;
        Intrinsics.checkNotNullParameter(secUidList, "secUidList");
        int[] iArrLJIIIIZZ = LJIIIIZZ(C1740710vI2.LIZJ());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (ImWidgetFriendExperiment.LIZ()) {
            str = this.LIZLLL;
        } else {
            str = null;
        }
        for (int i : iArrLJIIIIZZ) {
            String str2 = this.LIZJ.get(Integer.valueOf(i));
            if ((str2 != null || (str2 = str) != null) && str2.length() > 0 && secUidList.contains(str2)) {
                linkedHashMap.put(Integer.valueOf(i), str2);
            }
        }
        LIZJ("receive_message", linkedHashMap);
    }

    public void LIZIZ(String updateSource) {
        String str;
        Intrinsics.checkNotNullParameter(updateSource, "updateSource");
        int[] iArrLJIIIIZZ = LJIIIIZZ(C1740710vI2.LIZJ());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (ImWidgetFriendExperiment.LIZ()) {
            str = this.LIZLLL;
        } else {
            str = null;
        }
        for (int i : iArrLJIIIIZZ) {
            String str2 = this.LIZJ.get(Integer.valueOf(i));
            if (IMExtensionsKt.isNonNullOrEmpty(str2)) {
                Integer numValueOf = Integer.valueOf(i);
                Intrinsics.checkNotNull(str2);
                linkedHashMap.put(numValueOf, str2);
            } else if (IMExtensionsKt.isNonNullOrEmpty(str)) {
                Integer numValueOf2 = Integer.valueOf(i);
                Intrinsics.checkNotNull(str);
                linkedHashMap.put(numValueOf2, str);
            } else {
                InterfaceC552700LfF interfaceC552700LfF = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(updateSource);
                sb.append("_widget_no_secuid");
                interfaceC552700LfF.LIZJ(i, StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fetchAllWidgetFriendInfo:");
        sb2.append(updateSource);
        sb2.append(", list=");
        sb2.append(linkedHashMap);
        sb2.append(", isMainThread=");
        sb2.append(C470940ISb.LIZ());
        IMLog.i(StringBuilderCache.release(sb2));
        LIZJ(updateSource, linkedHashMap);
    }

    public C552500Lev LJII(int i) {
        boolean z;
        C552500Lev c552500Lev;
        C552500Lev c552500Lev2;
        if (!LJIIIZ()) {
            return (C552500Lev) this.LJI.getValue();
        }
        String str = this.LIZJ.get(Integer.valueOf(i));
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFriendInfoByWidgetId,did not edit widget yet, wid= ");
            sb.append(i);
            IMLog.i(StringBuilderCache.release(sb));
            Integer numLJIJI = null;
            if (this.LJ) {
                c552500Lev = null;
            } else {
                ConcurrentHashMap<String, C552500Lev> concurrentHashMap = this.LIZIZ;
                String str2 = this.LIZLLL;
                if (str2 == null) {
                    str2 = "";
                }
                c552500Lev = concurrentHashMap.get(str2);
            }
            if (((Number) ImWidgetFriendExperiment.LIZ.getValue()).intValue() == 2) {
                c552500Lev2 = new C552500Lev();
                c552500Lev2.LJIL(3);
            } else if (ImWidgetFriendExperiment.LIZ() && c552500Lev != null) {
                c552500Lev2 = c552500Lev;
            } else {
                c552500Lev2 = (C552500Lev) this.LJI.getValue();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getFriendInfoByWidgetId, info success");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(c552500Lev2.LJIIZILJ());
            sb2.append(" ,");
            sb2.append(c552500Lev2.LJIJI());
            sb2.append(", top1type=");
            if (c552500Lev != null) {
                numLJIJI = c552500Lev.LJIJI();
            }
            sb2.append(numLJIJI);
            IMLog.LIZJ(StringBuilderCache.release(sb2));
            return c552500Lev2;
        }
        C552500Lev c552500Lev3 = this.LIZIZ.get(str);
        if (c552500Lev3 == null) {
            IMLog.LIZJ("getFriendInfoByWidgetId, info failed");
            return (C552500Lev) this.LJI.getValue();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getFriendInfoByWidgetId, info success");
        sb3.append(i);
        sb3.append(", ");
        sb3.append(c552500Lev3.LJIIZILJ());
        sb3.append(" ,");
        sb3.append(c552500Lev3.LJIJI());
        IMLog.LIZJ(StringBuilderCache.release(sb3));
        return c552500Lev3;
    }

    public final void LJIIJ(final int i, final C552500Lev c552500Lev) {
        String strLIZJ;
        C552420Len c552420LenLJII = c552500Lev.LJII();
        String strLIZJ2 = null;
        if (c552420LenLJII != null && (strLIZJ = c552420LenLJII.LIZJ()) != null && strLIZJ.length() != 0) {
            C552420Len c552420LenLJII2 = c552500Lev.LJII();
            if (c552420LenLJII2 != null) {
                strLIZJ2 = c552420LenLJII2.LIZJ();
            }
            LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load((Object) strLIZJ2);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.with(C1740710vI2.LIZJ());
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJJIIZI = ThreadPoolHelper.getBackgroundExecutor();
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(new C552630Lf8() { // from class: X.0Lf7
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C552510Lew c552510LewLJI = c552500Lev.LJI();
                    if (c552510LewLJI != null) {
                        c552510LewLJI.LJFF = bitmap;
                    }
                    this.LIZ.LIZJ(i, "updateSource_bitmap_success");
                }
            });
        }
    }

    public void LJIIL(int i, boolean z) {
        String strLJIIJJI;
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        HashMap<Integer, String> mapLJJLI = c1754050vdYLJ.LJJLI();
        try {
            mapLJJLI.remove(Integer.valueOf(i));
            strLJIIJJI = GsonUtil.LJIIJJI(mapLJJLI);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "remwidfri1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            IMLog.e("setWidgetFriendUid", e.getMessage());
            strLJIIJJI = null;
        }
        if (z) {
            strLJIIJJI = "";
        }
        c1754050vdYLJ.LIZ.storeString("widget_friend_list_uid", strLJIIJJI);
        LJIILJJIL();
        if (z) {
            LJ("onDeleteWidget_disable");
        } else {
            LIZIZ("onDeleteWidget");
        }
    }

    public void LJIILIIL(int i, String secUid) {
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.getClass();
        if (!TextUtils.isEmpty(secUid)) {
            HashMap<Integer, String> mapLJJLI = c1754050vdYLJ.LJJLI();
            try {
                mapLJJLI.put(Integer.valueOf(i), secUid);
                strLJIIJJI = GsonUtil.LJIIJJI(mapLJJLI);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "sewidfri1secuid", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJ(e);
                IMLog.e("setWidgetFriendUid", e.getMessage());
                strLJIIJJI = null;
            }
            c1754050vdYLJ.LIZ.storeString("widget_friend_list_uid", strLJIIJJI);
        }
        LJIILJJIL();
        LIZIZ("onSelectedFriend");
    }

    public final void LIZJ(String str, Map map) {
        boolean z;
        Boolean boolValueOf;
        boolean z2;
        if (this.LJFF.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchWidgetFriendInfo:fetching=");
            sb.append(this.LJFF);
            sb.append(", ");
            sb.append(str);
            IMLog.i(StringBuilderCache.release(sb));
            return;
        }
        AhaUtil.Companion.getClass();
        Context context = C1740710vI2.LIZJ();
        Intrinsics.checkNotNullParameter(context, "context");
        if (!NetworkUtils.isNetworkAvailable(context)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchWidgetFriendInfo:network unavailable, ");
            sb2.append(str);
            IMLog.i(StringBuilderCache.release(sb2));
            return;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.values().isEmpty()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fetchWidgetFriendInfo:secUidList is empty, ");
            sb3.append(str);
            sb3.append(", top1=");
            sb3.append(this.LIZLLL);
            IMLog.i(StringBuilderCache.release(sb3));
            return;
        }
        if (ImWidgetFriendExperiment.LIZ() && Intrinsics.areEqual(str, "user_update") && CollectionsKt___CollectionsKt.contains(linkedHashMap.values(), this.LIZLLL)) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "IMFriendWidgetInfoManager-fetchWidgetFriendInfo";
            userRequestParam.LIZIZ = this.LIZLLL;
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
            if (iMUserLJJ == null) {
                LIZ();
            } else {
                if (!iMUserLJJ.isBlocked() && iMUserLJJ.getFollowStatus() == 2) {
                    z = false;
                } else {
                    z = true;
                }
                this.LJ = z;
                this.LIZLLL = iMUserLJJ.getSecUid();
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("fetchWidgetFriendInfo: isBlocked=");
            if (iMUserLJJ != null) {
                boolValueOf = Boolean.valueOf(iMUserLJJ.isBlocked());
            } else {
                boolValueOf = null;
            }
            sb4.append(boolValueOf);
            sb4.append(", isFriend=");
            if (iMUserLJJ != null && iMUserLJJ.getFollowStatus() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb4.append(z2);
            IMLog.i(StringBuilderCache.release(sb4));
        }
        this.LJFF.getAndSet(true);
        List list = CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.toSet(linkedHashMap.values()));
        ChatRoomApiUtil.LIZ.getImWidgetFriendInfo(UExKt.LIZLLL(list), 0, UExKt.LIZLLL(CollectionsKt__CollectionsKt.emptyList()), false).subscribeOn(ImThreadManager.LIZLLL()).observeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS45S1300000_13(list, (List<String>) str, (String) map, (Map<Integer, String>) this, (FriendWidgetInfoManager) 1), 53), new AConsumerS100S0100000_13((Function1) new ALambdaS95S1200000_13(this, (FriendWidgetInfoManager) list, (List<String>) str, (String) 4), 53));
    }
}
