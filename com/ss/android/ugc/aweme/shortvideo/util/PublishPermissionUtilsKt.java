package com.ss.android.ugc.aweme.shortvideo.util;

import X.C0TAY;
import X.C0TRM;
import X.C1DRD;
import X.C682360Qit;
import X.C739390Ssg;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishPermissionUtilsKt {
    public static final String LIZJ(List<String> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(list.size());
            sb.append(" 人");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static final boolean LIZLLL(User user) {
        if (user == null || (user.getFollowStatus() != 1 && user.getFollowStatus() != 2 && user.getFollowerStatus() == 0)) {
            return true;
        }
        return false;
    }

    public static final void LJ(final HashMap<String, String> params, final String str) {
        Intrinsics.checkNotNullParameter(params, "params");
        CreativeMonitorExperiment.LJII("task_privacy_hint_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.util.PublishPermissionUtilsKt$mobActivityPrivateDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                for (Map.Entry<String, String> entry : params.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    creativeMobEvent.appendParam(key, value);
                }
                if (!TextUtils.isEmpty(str)) {
                    C0TRM.LJIILJJIL(str, creativeMobEvent);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final boolean LIZ(List<User> list, List<User> list2) {
        if (list != null && list2 != null) {
            if (list.isEmpty() && list.isEmpty()) {
                return true;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((User) it.next()).getUid());
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((User) it2.next()).getUid());
            }
            if (arrayList.size() == arrayList2.size() && arrayList.containsAll(arrayList2)) {
                return true;
            }
            return false;
        }
        return Intrinsics.areEqual(list, list2);
    }

    public static final boolean LIZIZ(List<? extends User> list, List<? extends User> list2) {
        if (list != null && list2 != null) {
            if (list.isEmpty() && list.isEmpty()) {
                return true;
            }
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
            Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                arrayList.add(((User) it.next()).getUid());
            }
            List listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(list2);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull2, 10));
            Iterator it2 = listFilterNotNull2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((User) it2.next()).getUid());
            }
            if (arrayList.size() == arrayList2.size() && arrayList.containsAll(arrayList2)) {
                return true;
            }
            return false;
        }
        return Intrinsics.areEqual(list, list2);
    }

    public static final boolean LJI(int i, C0TAY descriptions, String str, BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(descriptions, "descriptions");
        descriptions.LIZ();
        descriptions.LIZIZ();
        return LJII(i, str, baseShortVideoContext, false, 32);
    }

    public static final boolean LJFF(Context context, int i, int i2, String exitMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        try {
            int[] iArr = (int[]) SettingsManager.getInstance().getValueSafely("publish_page_private_bubble_activity_video_types", int[].class, null);
            if (iArr != null) {
                if (!ArraysKt___ArraysKt.contains(iArr, i) || !TextUtils.equals(exitMethod, "click_confirm") || i2 != 1) {
                    return false;
                }
                long j = Keva.getRepo("activity").getLong("last_show_time_festival_private_dialog", -1L);
                if (j != -1 && C682360Qit.LIZIZ(j)) {
                    return false;
                }
                C1DRD c1drd = new C1DRD();
                c1drd.LIZ.LIZIZ = C739390Ssg.LIZJ(R.string.__res_0x7f1187f1);
                c1drd.LIZ.LIZ = C739390Ssg.LIZJ(R.string.__res_0x7f110234);
                c1drd.LIZIZ(C739390Ssg.LIZJ(R.string.__res_0x7f1187f0), null);
                c1drd.LIZ.LJIIZILJ = true;
                CreativeStyleDialogFactory.LIZ(context, 1815, c1drd).show();
                Keva.getRepo("activity").storeLong("last_show_time_festival_private_dialog", System.currentTimeMillis());
                return true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.act.act39", "sacpridi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(int r10, java.lang.String r11, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r12, boolean r13, int r14) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.util.PublishPermissionUtilsKt.LJII(int, java.lang.String, com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, boolean, int):boolean");
    }
}
