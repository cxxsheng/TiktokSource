package com.ss.android.ugc.aweme.im.service.sub.sharevideotask;

import X.C1726820uvd;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class ShareVideoToIMTask implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String queryParameter;
        String queryParameter2;
        long jLongValue;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String str2;
        String queryParameter6;
        Long longOrNull;
        if (!ImTaskShareFeed2IMSettings.LIZ().getEnable()) {
            return Boolean.FALSE;
        }
        if (context == null) {
            return Boolean.FALSE;
        }
        Uri uri = Uri.parse(str);
        ShareVideoTaskManager shareVideoTaskManager = ShareVideoTaskManager.LIZ;
        C1726820uvd c1726820uvd = new C1726820uvd();
        if (uri != null) {
            queryParameter = uri.getQueryParameter("task_token");
        } else {
            queryParameter = null;
        }
        c1726820uvd.LIZ = queryParameter;
        if (uri != null) {
            queryParameter2 = uri.getQueryParameter("task_id");
        } else {
            queryParameter2 = null;
        }
        c1726820uvd.LIZIZ = queryParameter2;
        if (uri != null && (queryParameter6 = uri.getQueryParameter("expire_time")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter6)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 60;
        }
        c1726820uvd.LIZLLL = (jLongValue * 1000) + System.currentTimeMillis();
        if (uri != null) {
            queryParameter3 = uri.getQueryParameter("group_id");
        } else {
            queryParameter3 = null;
        }
        c1726820uvd.LIZJ = queryParameter3;
        if (uri != null) {
            queryParameter4 = uri.getQueryParameter("share_tip");
        } else {
            queryParameter4 = null;
        }
        c1726820uvd.LJ = queryParameter4;
        if (queryParameter4 == null || queryParameter4.length() == 0) {
            c1726820uvd.LJ = context.getString(R.string.__res_0x7f114a93);
        }
        if (uri != null) {
            queryParameter5 = uri.getQueryParameter("notice_title");
        } else {
            queryParameter5 = null;
        }
        c1726820uvd.LJFF = queryParameter5;
        if (queryParameter5 == null || queryParameter5.length() == 0) {
            c1726820uvd.LJFF = context.getString(R.string.__res_0x7f114a94);
        }
        shareVideoTaskManager.getClass();
        C1726820uvd c1726820uvd2 = ShareVideoTaskManager.LIZIZ;
        if (c1726820uvd2 != null) {
            str2 = c1726820uvd2.LIZJ;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, c1726820uvd.LIZJ)) {
            ShareVideoTaskManager.LIZIZ = null;
            ShareVideoTaskManager.LIZLLL(false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNewTaskInfo ");
        sb.append(c1726820uvd.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        ShareVideoTaskManager.LIZIZ = c1726820uvd;
        ShareVideoTaskManager.LIZJ = true;
        SmartRouter.buildRoute(context, "aweme://land_tab?tabid=homepage_hot").open();
        return Boolean.TRUE;
    }
}
