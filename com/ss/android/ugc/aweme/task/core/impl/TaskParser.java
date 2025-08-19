package com.ss.android.ugc.aweme.task.core.impl;

import X.C1103920eix;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.core.api.ITaskParser;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class TaskParser implements ITaskParser {
    public static final /* synthetic */ int LIZJ = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(508));
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public final C1103920eix LIZIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("campaign_task_token");
        String queryParameter2 = uri.getQueryParameter("activity_id");
        String queryParameter3 = uri.getQueryParameter("campaign_task_id");
        String queryParameter4 = uri.getQueryParameter("campaign_task_type");
        String queryParameter5 = uri.getQueryParameter("campaign_base_task_type");
        String queryParameter6 = uri.getQueryParameter("campaign_extra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the extra is ");
        sb.append(queryParameter6);
        ALog.d("TaskParser", StringBuilderCache.release(sb));
        if (queryParameter == null || queryParameter2 == null || queryParameter3 == null || queryParameter4 == null) {
            return null;
        }
        return new C1103920eix("TaskParser", queryParameter4, null, null, queryParameter, queryParameter3, queryParameter2, queryParameter6, str, queryParameter5);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b2  */
    @Override // com.ss.android.ugc.aweme.task.core.api.ITaskParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.Object r19, kotlin.jvm.functions.Function0 r20, kotlin.jvm.functions.Function1 r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.task.core.impl.TaskParser.LIZ(java.lang.Object, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):boolean");
    }
}
