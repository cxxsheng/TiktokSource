package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("publish_anchor_priority_setting")
/* loaded from: classes.dex */
public final class PublishAnchorPrioritySetting {

    @Group(isDefault = true)
    public static final ArrayList<Double> LIZ = CollectionsKt__CollectionsKt.arrayListOf(Double.valueOf(13092.0d), Double.valueOf(13057.0d), Double.valueOf(13079.0d), Double.valueOf(13052.0d), Double.valueOf(13080.0d), Double.valueOf(15.0d), Double.valueOf(1003.0d), Double.valueOf(1002.0d), Double.valueOf(11003.0d), Double.valueOf(13006.0d));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PublishAnchorPrioritySetting$priorities$2) new Function0<List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishAnchorPrioritySetting$priorities$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
            Object obj;
            SettingsManager settingsManager = SettingsManager.getInstance();
            ArrayList<Double> arrayList = PublishAnchorPrioritySetting.LIZ;
            ArrayList<Double> arrayList2 = (ArrayList) settingsManager.getValueSafely("publish_anchor_priority_setting", ArrayList.class, arrayList);
            if (arrayList2 == null) {
                ArrayList<Double> arrayList3 = PublishAnchorPrioritySetting.LIZ;
            } else {
                arrayList = arrayList2;
            }
            try {
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<Double> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList4.add(Integer.valueOf((int) it.next().doubleValue()));
                }
                Result.m1866constructorimpl(arrayList4);
                obj = arrayList4;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.PublishAnchorPrioritySetting$priorities$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = listEmptyList;
            }
            return (List) obj2;
        }
    });
}
