package com.ss.android.ugc.aweme.im.service.sub.sharevideotask;

import X.C1726820uvd;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes29.dex */
public final class ShareVideoTaskManager {
    public static final ShareVideoTaskManager LIZ = new ShareVideoTaskManager();
    public static C1726820uvd LIZIZ;
    public static boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static DuxPopover LJ;

    public static void LIZ(Map map) {
        String str;
        String str2;
        if (!ImTaskShareFeed2IMSettings.LIZ().getEnableMob()) {
            return;
        }
        String str3 = "";
        if (map != null) {
            C1726820uvd c1726820uvd = LIZIZ;
            if (c1726820uvd == null || (str = c1726820uvd.LIZJ) == null) {
                str = "";
            }
            map.put("pitaya24_activity_name", str);
            C1726820uvd c1726820uvd2 = LIZIZ;
            if (c1726820uvd2 != null && (str2 = c1726820uvd2.LIZIZ) != null) {
                str3 = str2;
            }
            map.put("pitaya24_task_name", str3);
            map.put("params_for_activity", "ug_activity");
        }
    }

    public static void LIZLLL(boolean z) {
        if (!ImTaskShareFeed2IMSettings.LIZ().getCanInsertNotice()) {
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.INIT, "ShareVideoTaskManager start  deleteNotice", null);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new ShareVideoTaskManager$deleteNotice$1(z, null), 3, null);
    }

    public final boolean LIZJ(String eventType) {
        List<String> allowEventType;
        C1726820uvd c1726820uvd;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (LIZIZ == null || !ImTaskShareFeed2IMSettings.LIZ().getCanShowTips() || (allowEventType = ImTaskShareFeed2IMSettings.LIZ().getAllowEventType()) == null || !allowEventType.contains(eventType) || (c1726820uvd = LIZIZ) == null || !c1726820uvd.LIZ()) {
            return false;
        }
        return true;
    }

    public final boolean LJ(SharePackage sharePackage) {
        List<String> allowEventType;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1726820uvd c1726820uvd = LIZIZ;
        if (c1726820uvd != null && c1726820uvd.LIZ() && Intrinsics.areEqual(sharePackage.getItemType(), "aweme") && (allowEventType = ImTaskShareFeed2IMSettings.LIZ().getAllowEventType()) != null && allowEventType.contains(sharePackage.getExtras().getString("enter_from", ""))) {
            return true;
        }
        return false;
    }

    public final void LJFF(View view) {
        String str;
        if (view != null && view.getVisibility() == 0) {
            LIZJ = false;
            C1726820uvd c1726820uvd = LIZIZ;
            if (c1726820uvd != null && (str = c1726820uvd.LJ) != null && str.length() != 0) {
                DuxPopover duxPopover = LJ;
                if (duxPopover != null) {
                    duxPopover.LJFF();
                }
                Context context = view.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                DuxPopover.Builder builder = new DuxPopover.Builder((Activity) context);
                builder.setBubbleText(str);
                builder.LJIJ = -1;
                builder.LJI = true;
                builder.setTextSize(13.0f);
                builder.setAutoDismissDelayMillis(5000L);
                builder.LJI = true;
                builder.setOutSideTouchable(true);
                builder.LIZ(8388611);
                builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0vNv
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                    public final void bubbleDismiss() {
                        ShareVideoTaskManager.LJ = null;
                    }
                });
                DuxPopover duxPopoverBuild = builder.build();
                duxPopoverBuild.show(view, 8388611, true);
                LJ = duxPopoverBuild;
            }
        }
    }

    public final void LIZIZ(SharePackage sharePackage, Map map) {
        String string;
        Bundle extras;
        if (ImTaskShareFeed2IMSettings.LIZ().getEnableMob() && LIZIZ != null) {
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                string = extras.getString("im_spring_share_video_task");
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                LIZ(map);
            }
        }
    }
}
