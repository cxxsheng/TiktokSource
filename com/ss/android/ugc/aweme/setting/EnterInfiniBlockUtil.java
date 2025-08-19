package com.ss.android.ugc.aweme.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class EnterInfiniBlockUtil {
    public static final String DRAFT_LIVE_BACK_RECORD = "draft_live_back_record";
    public static final int ENTER_INFINI_CHECK = 1909;
    public static final EnterInfiniBlockUtil INSTANCE = new EnterInfiniBlockUtil();
    public static final String LIVE_ANCHOR_RECORD = "anchor_live_record";
    public static final String LIVE_AUDIENCE_BACK_RECORD = "audience_live_watched_record";
    public static final String LIVE_AUDIENCE_RECORD = "audience_live_record";
    public static final String LIVE_BACK_RECORD = "live_back_record";
    public static final String LIVE_HIGHLIGHT = "live_highlight";
    public static final String LIVE_MANAGER_LIVE_RECORD = "manager_live_record";
    public static final String LIVE_VE_RECORD_VIDEO = "vs_record_video";
    public static final String LIVE_VS_BACKTRACK_VIDEO = "vs_backtrack_video";
    public static final Set<String> cacheShootWay;
    public static final Lazy shootWayCollector$delegate;

    public final Set<String> getCacheShootWay() {
        return cacheShootWay;
    }

    private final ArrayList<Field> getShootWayCollector() {
        return (ArrayList) shootWayCollector$delegate.getValue();
    }

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("self_share");
        cacheShootWay = linkedHashSet;
        shootWayCollector$delegate = LazyKt__LazyJVMKt.lazy((EnterInfiniBlockUtil$shootWayCollector$2) new Function0<ArrayList<Field>>() { // from class: com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil$shootWayCollector$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ArrayList<Field> invoke() throws SecurityException {
                ArrayList<Field> arrayList = new ArrayList<>();
                Field[] declaredFields = EnterInfiniBlockUtil.class.getDeclaredFields();
                Intrinsics.checkNotNull(declaredFields);
                for (Field field : declaredFields) {
                    field.setAccessible(true);
                    if (field.getType().isAssignableFrom(String.class)) {
                        arrayList.add(field);
                    }
                }
                return arrayList;
            }
        });
    }

    public final List<String> getDefaultBlockShootWay() {
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<Field> it = INSTANCE.getShootWayCollector().iterator();
            while (it.hasNext()) {
                Object obj = it.next().get(INSTANCE);
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.EnterInfiniBlockUtil", "getDefaultBlockShootWay", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return arrayList;
        }
    }
}
