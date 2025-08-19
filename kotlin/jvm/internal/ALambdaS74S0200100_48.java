package kotlin.jvm.internal;

import X.C1709040uSx;
import X.C2245971Coi;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.familiar.repetition.data.db.VideoRecordDatabaseHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class ALambdaS74S0200100_48 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS74S0200100_48 aLambdaS74S0200100_48) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) aLambdaS74S0200100_48.l0;
        ((VideoRecordDatabaseHelper) aLambdaS74S0200100_48.l1).getClass();
        sQLiteDatabase.delete(VideoRecordDatabaseHelper.LJ(), "view_time_timestamp < ?", new String[]{String.valueOf(aLambdaS74S0200100_48.j2)});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS74S0200100_48 aLambdaS74S0200100_48) throws JSONException {
        if (C1709040uSx.LJIILJJIL(((NotificationContent) aLambdaS74S0200100_48.l1).getImMessage())) {
            ((JSONObject) aLambdaS74S0200100_48.l0).put("format_enter_from", C2245971Coi.LIZ());
            ((JSONObject) aLambdaS74S0200100_48.l0).put("format_enter_method", "inner_push");
            ((JSONObject) aLambdaS74S0200100_48.l0).put("format_bot_id", String.valueOf(aLambdaS74S0200100_48.j2));
            ((JSONObject) aLambdaS74S0200100_48.l0).put("right_slide_in", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0200100_48(NotificationContent notificationContent, JSONObject jSONObject, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = notificationContent;
        this.l0 = jSONObject;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS74S0200100_48(SQLiteDatabase sQLiteDatabase, VideoRecordDatabaseHelper videoRecordDatabaseHelper, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = sQLiteDatabase;
        this.l1 = videoRecordDatabaseHelper;
        this.j2 = j;
    }
}
