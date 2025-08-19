package com.ss.android.ugc.aweme.tools.draft.monitor;

import X.C0GFS;
import X.C1G59;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C427260GiP;
import X.C756580TfJ;
import android.text.format.DateFormat;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.setting.RecordDraftDBLog;
import com.ss.android.ugc.aweme.tools.draft.monitor.DraftDBLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Type;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DraftDBLog {
    public static final DraftDBLog LIZ = new DraftDBLog();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(664));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(665));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(663));

    public static int LIZJ() {
        return ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJFF();
    }

    public static Keva LIZLLL() {
        return (Keva) LIZIZ.getValue();
    }

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LIZLLL(C0GFS.LIZIZ, "aweme-draft-monitor", msg);
    }

    public static void LJ(final C427260GiP c427260GiP) {
        if (!RecordDraftDBLog.INSTANCE.isEnabled()) {
            return;
        }
        C756580TfJ.LIZ.execute(new Runnable() { // from class: X.0Ghx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
                DraftDBLog draftDBLog = DraftDBLog.LIZ;
                String string = DraftDBLog.LIZLLL().getString("db_event", "");
                if (string != null && string.length() != 0) {
                    Type type = new TypeToken<List<? extends C427260GiP>>() { // from class: X.08Bn
                    }.getType();
                    Object objFromJson = GsonProtectorUtils.fromJson(gson, string, type);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    List list = (List) objFromJson;
                    list.add(0, c427260GiP);
                    DraftDBLog.LIZLLL().storeString("db_event", GsonProtectorUtils.toJson(gson, list, type));
                    return;
                }
                DraftDBLog.LIZLLL().storeString("db_event", GsonProtectorUtils.toJson(gson, CollectionsKt__CollectionsJVMKt.listOf(c427260GiP)));
            }
        });
    }

    public static String LIZIZ(DraftDBLog draftDBLog, long j) {
        draftDBLog.getClass();
        if (j <= 0) {
            return "";
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setTimeInMillis(j);
        return DateFormat.format("yyyy-MM-dd hh:mm:ss a", calendar).toString();
    }
}
