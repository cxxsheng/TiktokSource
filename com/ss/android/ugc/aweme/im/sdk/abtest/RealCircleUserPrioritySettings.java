package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_real_contact_layer_priority")
/* loaded from: classes.dex */
public final class RealCircleUserPrioritySettings {

    @Group(isDefault = true)
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(3, 1, 2, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((RealCircleUserPrioritySettings$group$2) new Function0<ArrayList<Integer>>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.RealCircleUserPrioritySettings$group$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<Integer> invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = (ArrayList) SettingsManager.getInstance().getValueSafely("im_real_contact_layer_priority", ArrayList.class, RealCircleUserPrioritySettings.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.RealCircleUserPrioritySettings$group$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                ArrayList<Integer> arrayList = RealCircleUserPrioritySettings.LIZ;
                objCreateFailure = RealCircleUserPrioritySettings.LIZ;
            }
            return (ArrayList) objCreateFailure;
        }
    });
}
