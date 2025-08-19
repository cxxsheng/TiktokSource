package com.heytap.mcssdk.d;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.PushService;
import com.heytap.mcssdk.utils.d;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.mode.DataMessage;
import com.heytap.msp.push.mode.NotificationSortMessage;
import com.heytap.msp.push.notification.ISortListener;
import com.heytap.msp.push.notification.PushNotification;
import com.heytap.msp.push.statis.StatisticUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class b {
    public int c;
    public int d;
    public int f;
    public int g;
    public StatusBarNotification h;
    public int a = 3;
    public List<NotificationSortMessage> b = new ArrayList();
    public List<String> e = new ArrayList();

    public static class a {
        public static final b a = new b();
    }

    private int a(List<NotificationSortMessage> list, int i) {
        int size = list == null ? 0 : list.size();
        if (i <= 0 || size == 0) {
            return i;
        }
        if (size < i) {
            int i2 = i - size;
            list.clear();
            return i2;
        }
        int i3 = 0;
        do {
            list.remove((size - 1) - i3);
            i3++;
        } while (i3 < i);
        return 0;
    }

    public static b a() {
        return a.a;
    }

    private DataMessage a(Context context, NotificationSortMessage notificationSortMessage) throws JSONException {
        DataMessage dataMessage = new DataMessage(context.getPackageName(), notificationSortMessage.getMessageId());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isMcs", "false");
            String statisticData = notificationSortMessage.getStatisticData();
            if (!TextUtils.isEmpty(statisticData)) {
                jSONObject.put("clientStatisticData", statisticData);
            }
            dataMessage.setStatisticsExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException unused) {
        }
        return dataMessage;
    }

    private void a(int i) {
        if (i == 7) {
            this.c++;
        } else if (i == 5) {
            this.d++;
        }
    }

    private void a(NotificationManager notificationManager, Context context, int i) {
        a(com.heytap.mcssdk.d.a.a(notificationManager, context.getPackageName()), i);
    }

    private void a(Context context, NotificationManager notificationManager, int i) throws JSONException {
        a(this.b, i);
        a(context, notificationManager, this.b);
    }

    private void a(Context context, NotificationManager notificationManager, List<NotificationSortMessage> list) throws JSONException {
        if (list == null || list.size() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = new ArrayList();
        a(context, notificationManager, jSONArray, list, arrayList);
        if (jSONArray.length() != 0) {
            try {
                jSONObject.put("SORT_ARRAY", jSONArray);
                HeytapPushManager.cancelNotification(jSONObject);
            } catch (JSONException unused) {
            }
        }
        if (arrayList.size() != 0) {
            HashMap map = new HashMap();
            map.put("push_delete_by_fold", arrayList);
            StatisticUtils.statisticEvent(context, map);
        }
    }

    private void a(Context context, NotificationManager notificationManager, JSONArray jSONArray, List<NotificationSortMessage> list, List<DataMessage> list2) throws JSONException {
        for (NotificationSortMessage notificationSortMessage : list) {
            if (notificationSortMessage.isMcs()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("EXTRA_MESSAGE_ID", notificationSortMessage.getMessageId());
                    jSONObject.put("EXTRA_NOTIFY_ID", notificationSortMessage.getNotifyId());
                    jSONArray.put(jSONObject);
                } catch (JSONException unused) {
                }
            } else {
                list2.add(a(context, notificationSortMessage));
                this.e.add(notificationSortMessage.getMessageId());
            }
            notificationManager.cancel(notificationSortMessage.getNotifyId());
        }
    }

    private void a(NotificationSortMessage notificationSortMessage) {
        if (notificationSortMessage.getAutoDelete() != 1) {
            return;
        }
        if (this.b.size() != 0) {
            for (int size = this.b.size() - 1; size >= 0; size--) {
                NotificationSortMessage notificationSortMessage2 = this.b.get(size);
                if (notificationSortMessage.getImportantLevel() >= notificationSortMessage2.getImportantLevel() && notificationSortMessage.getPostTime() >= notificationSortMessage2.getPostTime()) {
                    this.b.add(size + 1, notificationSortMessage2);
                    return;
                }
            }
        }
        this.b.add(0, notificationSortMessage);
    }

    private void a(ISortListener iSortListener, boolean z, PushNotification.Builder builder) {
        if (iSortListener != null) {
            iSortListener.buildCompleted(z, builder, this.e);
        }
    }

    private void a(PushNotification.Builder builder, NotificationSortMessage notificationSortMessage) {
        Bundle bundle = new Bundle();
        bundle.putInt("EXTRA_AUTO_DELETE", notificationSortMessage.getAutoDelete());
        bundle.putInt("EXTRA_IMPORTANT_LEVEL", notificationSortMessage.getImportantLevel());
        bundle.putString("EXTRA_MESSAGE_ID", notificationSortMessage.getMessageId());
        bundle.putLong("EXTRA_POST_TIME", System.currentTimeMillis());
        bundle.putBoolean("EXTRA_IS_MCS", false);
        bundle.putString("EXTRA_STATISTIC_DATA", notificationSortMessage.getStatisticData());
        builder.addExtras(bundle);
        builder.setGroup(notificationSortMessage.getGroup());
    }

    private void a(StatusBarNotification[] statusBarNotificationArr, int i) {
        b();
        if (statusBarNotificationArr != null && statusBarNotificationArr.length != 0) {
            for (StatusBarNotification statusBarNotification : statusBarNotificationArr) {
                Bundle bundle = statusBarNotification.getNotification().extras;
                boolean z = bundle.getBoolean("EXTRA_IS_MCS", true);
                long j = bundle.getLong("EXTRA_POST_TIME", statusBarNotification.getPostTime());
                String string = bundle.getString("EXTRA_MESSAGE_ID", "");
                int i2 = bundle.getInt("EXTRA_AUTO_DELETE", 1);
                int i3 = bundle.getInt("EXTRA_IMPORTANT_LEVEL", 5);
                String string2 = bundle.getString("EXTRA_STATISTIC_DATA");
                int id = statusBarNotification.getId();
                if (i == id) {
                    this.h = statusBarNotification;
                    return;
                }
                NotificationSortMessage notificationSortMessage = new NotificationSortMessage(string, i3, i2, z, j, id, string2);
                b(i2);
                a(i3);
                a(notificationSortMessage);
            }
        }
        if (d.g()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initParams : notDelete:");
            sb.append(this.g);
            sb.append(" canDelete : ");
            sb.append(this.f);
            sb.append('\n');
            sb.append(" highSize : ");
            sb.append(this.c);
            sb.append(" normalSize :");
            sb.append(this.d);
            sb.append('\n');
            d.b(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canDeleteList size : ");
            sb2.append(this.b.size());
            d.b(StringBuilderCache.release(sb2));
            for (int i4 = 0; i4 < this.b.size(); i4++) {
                NotificationSortMessage notificationSortMessage2 = this.b.get(i4);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("第");
                sb3.append(i4);
                sb3.append("条消息 messageId : ");
                sb3.append(notificationSortMessage2.getMessageId());
                sb3.append(" importanceLevel : ");
                sb3.append(notificationSortMessage2.getImportantLevel());
                sb3.append(" autoDelete : ");
                sb3.append(notificationSortMessage2.getAutoDelete());
                sb3.append(" notifyId: ");
                sb3.append(notificationSortMessage2.getNotifyId());
                sb3.append(" postTime:");
                sb3.append(notificationSortMessage2.getPostTime());
                d.b(StringBuilderCache.release(sb3));
            }
        }
    }

    private boolean a(NotificationManager notificationManager, Context context, PushNotification.Builder builder, NotificationSortMessage notificationSortMessage) throws JSONException {
        StringBuilder sb;
        if (d.g()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dealCurrentMessage : deleteNumber");
            sb2.append(this.f + this.g);
            sb2.append(" keepNumber : ");
            sb2.append(this.a);
            d.b(StringBuilderCache.release(sb2));
        }
        boolean zA = true;
        if (this.f + this.g < this.a) {
            if (notificationSortMessage.getAutoDelete() == -1) {
                sb = StringBuilderCache.get();
                sb.append("mcs.");
            } else {
                sb = StringBuilderCache.get();
                sb.append("mcs.enable.");
            }
            sb.append(context.getPackageName());
            notificationSortMessage.setGroup(StringBuilderCache.release(sb));
        } else if (notificationSortMessage.getAutoDelete() == -1) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mcs.");
            sb3.append(context.getPackageName());
            notificationSortMessage.setGroup(StringBuilderCache.release(sb3));
            int i = this.a - this.g;
            if (d.g()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("dealCurrentMessage : allowDelete :");
                sb4.append(i);
                d.b(StringBuilderCache.release(sb4));
            }
            if (i > 0) {
                a(context, notificationManager, i - 1);
            } else {
                Notification notificationA = com.heytap.mcssdk.d.a.a(context, notificationSortMessage.getGroup(), builder);
                if (notificationA != null) {
                    notificationManager.notify(4096, notificationA);
                }
            }
        } else {
            zA = a(context, notificationManager, notificationSortMessage);
        }
        if (d.g()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("dealCurrentMessage : needPost :");
            sb5.append(zA);
            d.b(StringBuilderCache.release(sb5));
        }
        if (zA) {
            a(builder, notificationSortMessage);
            return zA;
        }
        com.heytap.mcssdk.g.a.a(context, "push_no_show_by_fold", a(context, notificationSortMessage));
        return zA;
    }

    private boolean a(Context context, NotificationManager notificationManager, NotificationSortMessage notificationSortMessage) throws JSONException {
        int i = this.g;
        int i2 = this.a;
        if (i >= i2) {
            return false;
        }
        int i3 = i2 - i;
        if (d.g()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("judgeShowCurrentMessage : allowDelete");
            sb.append(i3);
            d.b(StringBuilderCache.release(sb));
        }
        if (notificationSortMessage.getImportantLevel() != 7) {
            if (notificationSortMessage.getImportantLevel() == 5) {
                if (this.c >= i3) {
                    return false;
                }
            } else if (this.c + this.d >= i3) {
                return false;
            }
        }
        a(context, notificationManager, i3 - 1);
        return true;
    }

    private boolean a(Context context, PushNotification.Builder builder, NotificationSortMessage notificationSortMessage) {
        Notification notification;
        StringBuilder sb;
        String str;
        int verifyNotifyId = builder.getVerifyNotifyId();
        StatusBarNotification statusBarNotification = this.h;
        if (statusBarNotification == null || verifyNotifyId == -1 || (notification = statusBarNotification.getNotification()) == null) {
            return false;
        }
        if (notificationSortMessage.getAutoDelete() == 1) {
            sb = StringBuilderCache.get();
            str = "mcs.enable.";
        } else {
            sb = StringBuilderCache.get();
            str = "mcs.";
        }
        sb.append(str);
        sb.append(context.getPackageName());
        notificationSortMessage.setGroup(StringBuilderCache.release(sb));
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return false;
        }
        String string = bundle.getString("EXTRA_MESSAGE_ID", "");
        a(builder, notificationSortMessage);
        this.e.add(string);
        return true;
    }

    private boolean a(PushNotification.Builder builder, int i, int i2, String str, String str2) {
        Context context = PushService.getInstance().getContext();
        if (builder == null || context == null) {
            return false;
        }
        NotificationManager notificationManagerA = com.heytap.mcssdk.d.a.a(context);
        NotificationSortMessage notificationSortMessage = new NotificationSortMessage(str, i2, i, false, System.currentTimeMillis(), str2);
        if (!a(context, notificationManagerA, notificationSortMessage, builder)) {
            return true;
        }
        a(notificationManagerA, context, builder.getVerifyNotifyId());
        if (a(context, builder, notificationSortMessage)) {
            return true;
        }
        return a(notificationManagerA, context, builder, notificationSortMessage);
    }

    private void b() {
        this.f = 0;
        this.g = 0;
        this.c = 0;
        this.d = 0;
        this.b.clear();
        this.e.clear();
        this.h = null;
    }

    private void b(int i) {
        if (i == -1) {
            this.g++;
        } else if (i == 1) {
            this.f++;
        }
    }

    public void a(PushNotification.Builder builder, ISortListener iSortListener) {
        if (builder == null) {
            return;
        }
        a(iSortListener, a(builder, builder.getAutoDelete(), builder.getImportantLevel(), builder.getMessageId(), builder.getStatisticData()), builder);
    }

    public boolean a(Context context, NotificationManager notificationManager, NotificationSortMessage notificationSortMessage, PushNotification.Builder builder) {
        int i;
        if (notificationSortMessage.getAutoDelete() == 0 || (i = Build.VERSION.SDK_INT) < 24 || i >= 30) {
            return false;
        }
        if (!com.heytap.mcssdk.d.a.a(notificationManager, context.getPackageName(), 4096)) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mcs.");
        sb.append(context.getPackageName());
        notificationSortMessage.setGroup(StringBuilderCache.release(sb));
        a(builder, notificationSortMessage);
        return false;
    }
}
