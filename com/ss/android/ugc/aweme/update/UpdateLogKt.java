package com.ss.android.ugc.aweme.update;

import X.C19765312Eu;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.update.ab.UpdateMobAB;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes35.dex */
public final class UpdateLogKt {
    public static final void LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ALog.i(LJII("Dialog"), str);
    }

    public static final String LJII(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QUpdate");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ALog.i(LJII("Delete"), str);
        if (UpdateMobAB.LIZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("msg", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("update_apk_delete", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateLogKt", "com.ss.android.ugc.aweme.update.UpdateLogKt", "logDelete", "(Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    public static final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ALog.i(LJII("Download"), str);
        if (UpdateMobAB.LIZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("msg", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("update_dialog_download", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateLogKt", "com.ss.android.ugc.aweme.update.UpdateLogKt", "logDownloadMsg", "(Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    public static final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ALog.i(LJII("Install"), str);
        if (UpdateMobAB.LIZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("msg", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("update_dialog_download", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateLogKt", "com.ss.android.ugc.aweme.update.UpdateLogKt", "logInstallMsg", "(Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    public static final void LIZLLL(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ALog.i(LJII("PreInstall"), str);
        if (UpdateMobAB.LIZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("msg", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("update_dialog_pre_install", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateLogKt", "com.ss.android.ugc.aweme.update.UpdateLogKt", "logPreInstall", "(Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    public static final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ALog.i(LJII("DialogNotShow"), str);
        if (UpdateMobAB.LIZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("msg", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("update_dialog_not_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateLogKt", "com.ss.android.ugc.aweme.update.UpdateLogKt", "logUpdateDialogCanNotShow", "(Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    public static final void LJI(String str, C19765312Eu c19765312Eu) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ALog.i(LJII("Request"), str);
        if (!UpdateMobAB.LIZ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new UpdateLogKt$logUpdateRequest$1(c19765312Eu, str, null), 2, null);
    }
}
