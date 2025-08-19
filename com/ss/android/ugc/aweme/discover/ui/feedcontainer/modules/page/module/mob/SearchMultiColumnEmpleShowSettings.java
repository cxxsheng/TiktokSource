package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_water_fall_emple_show_track_enable")
/* loaded from: classes.dex */
public final class SearchMultiColumnEmpleShowSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchMultiColumnEmpleShowSettings$open$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.SearchMultiColumnEmpleShowSettings$open$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_water_fall_emple_show_track_enable", true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.mob.SearchMultiColumnEmpleShowSettings$open$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                Lazy lazy = SearchMultiColumnEmpleShowSettings.LIZ;
                objCreateFailure = Boolean.TRUE;
            }
            return (Boolean) objCreateFailure;
        }
    });
}
