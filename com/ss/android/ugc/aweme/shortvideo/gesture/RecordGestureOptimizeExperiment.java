package com.ss.android.ugc.aweme.shortvideo.gesture;

import X.C685960Qoh;
import X.C698220RKf;
import X.C707530RiO;
import X.C707540RiP;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("tools_record_gesture_config")
/* loaded from: classes9.dex */
public final class RecordGestureOptimizeExperiment {

    @Group(isDefault = true, value = "default")
    public static final C707540RiP LIZ = new C707540RiP(false, true, true, true, null, null, null, null, null, null, null, null, null, null, new C707530RiO(new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false), new C698220RKf(false, false)));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(516));

    @JvmStatic
    public static final boolean LIZ(ShortVideoContext shortVideoContext) {
        boolean zContains;
        if (shortVideoContext == null) {
            return ((C707540RiP) LIZIZ.getValue()).LJFF();
        }
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        if (shootWay != null && shootWay.length() != 0) {
            if (Intrinsics.areEqual(shortVideoContext.getEditReportModel().getShootWay(), "duet") && !C685960Qoh.LIZ(shortVideoContext)) {
                return false;
            }
            Lazy lazy = LIZIZ;
            List<String> listLJII = ((C707540RiP) lazy.getValue()).LJII();
            if (listLJII != null) {
                zContains = CollectionsKt___CollectionsKt.contains(listLJII, shortVideoContext.getEditReportModel().getShootWay());
            } else {
                zContains = false;
            }
            if (((C707540RiP) lazy.getValue()).LJFF() && !zContains) {
                return true;
            }
            return false;
        }
        return ((C707540RiP) LIZIZ.getValue()).LJFF();
    }
}
