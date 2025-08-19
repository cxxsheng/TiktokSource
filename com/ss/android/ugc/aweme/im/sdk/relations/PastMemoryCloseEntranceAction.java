package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C1389030m8o;
import X.C1745380vPZ;
import X.C1849320y7D;
import X.C1866710yZG;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PastMemoryCloseEntranceAction extends BaseActionbarRoute {
    public static final C1745380vPZ Companion = new Object() { // from class: X.0vPZ
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public /* bridge */ /* synthetic */ Object doAction(Context context, String str, Bundle bundle) {
        m920doAction(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* renamed from: doAction, reason: collision with other method in class */
    public void m920doAction(Context context, String url, Bundle bundle) {
        Activity topActivity;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", "remove_guide");
        c1849320y7D.LJJIFFI("type", "flash_back");
        C1866710yZG.LJFF("online_board_cell_long_press_more", c1849320y7D.builder());
        if (getParam("version") == null) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAvTools().LJFF();
        if (((context instanceof Activity) && (topActivity = (Activity) context) != null) || (topActivity = ActivityStack.getTopActivity()) != null) {
            platformAbility.getAvTools().showFlashbackCloseNotice(topActivity);
        }
        try {
            String string = bundle.getString("icon_info");
            if (string != null && string.length() != 0) {
                IconInfo iconInfo = (IconInfo) GsonUtil.LIZ(string, IconInfo.class);
                C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D2.LIZ.appendParam(platformAbility.getAvTools().LJJJJLI(iconInfo));
                C1866710yZG.LJFF("click_close_flashback_function", c1849320y7D2.builder());
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.pas9", "doact", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        EventBusWrapper.post(new C1389030m8o());
    }
}
