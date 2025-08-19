package com.taobao.accs.net;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.taobao.accs.utl.ALog;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Calendar;

/* loaded from: classes3.dex */
public class e extends i {
    public PendingIntent c;
    public AlarmManager d;

    public e(Context context) {
        super(context);
    }

    @Override // com.taobao.accs.net.i
    public void a(long j) {
        if (this.d == null) {
            this.d = (AlarmManager) this.a.getSystemService("alarm");
        }
        if (this.d == null) {
            ALog.e("AlarmHeartBeatMgr", "setInner null", new Object[0]);
            return;
        }
        if (this.c == null) {
            Intent intent = new Intent();
            intent.setPackage(this.a.getPackageName());
            intent.addFlags(32);
            intent.setAction("com.taobao.accs.intent.action.COMMAND");
            intent.putExtra(MiPushCommandMessage.KEY_COMMAND, 201);
            this.c = PendingIntent.getBroadcast(this.a, 0, intent, 67108864);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(13, (int) j);
        this.d.set(0, calendar.getTimeInMillis(), this.c);
    }
}
