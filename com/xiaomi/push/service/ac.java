package com.xiaomi.push.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.push.gr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class ac {
    public static final boolean a = Log.isLoggable("NCHelper", 3);

    public static int a(NotificationChannel notificationChannel) {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) com.xiaomi.push.av.b((Object) notificationChannel, "getUserLockedFields", new Object[0])).intValue();
            if (a) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isUserLockedChannel:");
                sb.append(iIntValue);
                sb.append(" ");
                sb.append(notificationChannel);
                a(StringBuilderCache.release(sb));
                return iIntValue;
            }
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("is user locked error");
            sb2.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1120a("NCHelper", StringBuilderCache.release(sb2));
        }
        return iIntValue;
    }

    public static NotificationChannel a(String str, NotificationChannel notificationChannel) {
        NotificationChannel notificationChannel2 = new NotificationChannel(str, notificationChannel.getName(), notificationChannel.getImportance());
        notificationChannel2.setDescription(notificationChannel.getDescription());
        notificationChannel2.enableVibration(notificationChannel.shouldVibrate());
        notificationChannel2.enableLights(notificationChannel.shouldShowLights());
        notificationChannel2.setSound(notificationChannel.getSound(), notificationChannel.getAudioAttributes());
        notificationChannel2.setLockscreenVisibility(notificationChannel.getLockscreenVisibility());
        return notificationChannel2;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1750a(Context context, String str) {
        if (a) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCopeidChannel:newFullChannelId:");
            sb.append(str);
            sb.append("  ");
            sb.append(a(context).getBoolean(str, false));
            a(StringBuilderCache.release(sb));
        }
        return a(context).getBoolean(str, false);
    }

    public static SharedPreferences a(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, "mipush_channel_copy_sp", 0);
    }

    public static void a(String str) {
        com.xiaomi.channel.commonutils.logger.b.m1120a("NCHelper", str);
    }

    public static void a(gr grVar) {
        Map<String, String> map;
        if (grVar != null && (map = grVar.f665a) != null && map.containsKey("REMOVE_CHANNEL_MARK")) {
            grVar.f661a = 0;
            grVar.f665a.remove("channel_id");
            grVar.f665a.remove("channel_importance");
            grVar.f665a.remove("channel_name");
            grVar.f665a.remove("channel_description");
            grVar.f665a.remove("channel_perm");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete channel info by:");
            sb.append(grVar.f665a.get("REMOVE_CHANNEL_MARK"));
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            grVar.f665a.remove("REMOVE_CHANNEL_MARK");
        }
    }

    public static void a(Context context, String str) {
        if (com.xiaomi.push.j.m1703a(context) && !TextUtils.isEmpty(str)) {
            c(context, str);
            f.a(context, str);
        }
    }

    public static void a(Context context, List<String> list) {
        if (a) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteCopiedChannelRecord:");
            sb.append(list);
            a(StringBuilderCache.release(sb));
        }
        if (!list.isEmpty()) {
            SharedPreferences.Editor editorEdit = a(context).edit();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                editorEdit.remove(it.next());
            }
            editorEdit.apply();
        }
    }

    public static void b(Context context, String str) {
        if (a) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordCopiedChannel:");
            sb.append(str);
            a(StringBuilderCache.release(sb));
        }
        a(context).edit().putBoolean(str, true).apply();
    }

    public static void c(Context context, String str) {
        try {
            af afVarA = af.a(context, str);
            Set<String> setKeySet = a(context).getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (String str2 : setKeySet) {
                if (afVarA.m1765a(str2)) {
                    arrayList.add(str2);
                    if (a) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("delete channel copy record:");
                        sb.append(str2);
                        a(StringBuilderCache.release(sb));
                    }
                }
            }
            a(context, arrayList);
        } catch (Exception unused) {
        }
    }

    public static boolean a(NotificationChannel notificationChannel, NotificationChannel notificationChannel2) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (notificationChannel == null || notificationChannel2 == null) {
            return false;
        }
        boolean z4 = true;
        if (!TextUtils.equals(notificationChannel.getName(), notificationChannel2.getName())) {
            if (a) {
                a("appHack channelConfigLowerCompare:getName");
            }
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.equals(notificationChannel.getDescription(), notificationChannel2.getDescription())) {
            if (a) {
                a("appHack channelConfigLowerCompare:getDescription");
            }
            z = true;
        }
        if (notificationChannel.getImportance() != notificationChannel2.getImportance()) {
            notificationChannel.setImportance(Math.min(notificationChannel.getImportance(), notificationChannel2.getImportance()));
            if (a) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appHack channelConfigLowerCompare:getImportance  ");
                sb.append(notificationChannel.getImportance());
                sb.append(" ");
                sb.append(notificationChannel2.getImportance());
                a(StringBuilderCache.release(sb));
            }
            z = true;
        }
        if (notificationChannel.shouldVibrate() != notificationChannel2.shouldVibrate()) {
            notificationChannel.enableVibration(false);
            if (a) {
                a("appHack channelConfigLowerCompare:enableVibration");
            }
            z = true;
        }
        if (notificationChannel.shouldShowLights() != notificationChannel2.shouldShowLights()) {
            notificationChannel.enableLights(false);
            if (a) {
                a("appHack channelConfigLowerCompare:enableLights");
            }
            z = true;
        }
        if (notificationChannel.getSound() == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (notificationChannel2.getSound() != null) {
            z3 = true;
        }
        if (z2 != z3) {
            notificationChannel.setSound(null, null);
            if (a) {
                a("appHack channelConfigLowerCompare:setSound");
            }
        } else {
            z4 = z;
        }
        if (a) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("appHack channelConfigLowerCompare:isDifferent:");
            sb2.append(z4);
            a(StringBuilderCache.release(sb2));
        }
        return z4;
    }

    public static void a(af afVar, NotificationChannel notificationChannel, String str) {
        int iA;
        boolean z;
        char c;
        boolean z2;
        boolean z3;
        Context contextM1761a = afVar.m1761a();
        String id = notificationChannel.getId();
        String strA = af.a(id, afVar.m1762a());
        boolean z4 = a;
        if (z4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appChannelId:");
            sb.append(id);
            sb.append(" oldChannelId:");
            sb.append(strA);
            a(StringBuilderCache.release(sb));
        }
        if (com.xiaomi.push.j.m1703a(contextM1761a) && !TextUtils.equals(id, strA)) {
            NotificationManager notificationManager = (NotificationManager) contextM1761a.getSystemService("notification");
            NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(strA);
            NotificationChannel notificationChannelM1760a = afVar.m1760a(id);
            if (z4) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("xmsfChannel:");
                sb2.append(notificationChannel2);
                a(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("appChannel:");
                sb3.append(notificationChannelM1760a);
                a(StringBuilderCache.release(sb3));
            }
            if (notificationChannel2 != null) {
                NotificationChannel notificationChannelA = a(id, notificationChannel2);
                if (z4) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("copyXmsf copyXmsfChannel:");
                    sb4.append(notificationChannelA);
                    a(StringBuilderCache.release(sb4));
                }
                if (notificationChannelM1760a != null) {
                    iA = a(notificationChannelM1760a);
                    if (iA == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    afVar.a(notificationChannelA, z3);
                    c = 3;
                } else {
                    iA = a(notificationChannel2);
                    a(contextM1761a, afVar, notificationChannelA, iA, notificationChannel2.getId());
                    c = 4;
                }
                b(contextM1761a, id);
                notificationManager.deleteNotificationChannel(strA);
            } else if (notificationChannelM1760a != null) {
                if (!m1750a(contextM1761a, id) && a(notificationChannel, notificationChannelM1760a)) {
                    if (z4) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("appHack updateNotificationChannel:");
                        sb5.append(notificationChannel);
                        a(StringBuilderCache.release(sb5));
                    }
                    iA = a(notificationChannelM1760a);
                    if (iA == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    afVar.a(notificationChannel, z2);
                    c = 2;
                } else {
                    iA = 0;
                    c = 0;
                }
            } else {
                if (z4) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("appHack createNotificationChannel:");
                    sb6.append(notificationChannel);
                    a(StringBuilderCache.release(sb6));
                }
                afVar.a(notificationChannel);
                c = 1;
                iA = 0;
            }
            if (c == 1 || c == 4 || c == 3) {
                z = true;
            }
            f.a(afVar.m1761a(), afVar.m1762a(), id, notificationChannel.getImportance(), str, z, iA);
        }
        NotificationChannel notificationChannelM1760a2 = afVar.m1760a(id);
        if (z4) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("elseLogic getNotificationChannel:");
            sb7.append(notificationChannelM1760a2);
            a(StringBuilderCache.release(sb7));
        }
        if (notificationChannelM1760a2 == null) {
            afVar.a(notificationChannel);
        }
        iA = 0;
        z = false;
        f.a(afVar.m1761a(), afVar.m1762a(), id, notificationChannel.getImportance(), str, z, iA);
    }

    public static void a(Context context, af afVar, NotificationChannel notificationChannel, int i, String str) {
        int iA;
        if (i > 0) {
            if (com.xiaomi.push.g.a(context) >= 2) {
                iA = f.a(context.getPackageName(), str);
            } else {
                iA = 0;
            }
            NotificationChannel notificationChannelA = a(notificationChannel.getId(), notificationChannel);
            if ((i & 32) != 0) {
                if (notificationChannel.getSound() != null) {
                    notificationChannelA.setSound(null, null);
                } else {
                    notificationChannelA.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            }
            if ((i & 16) != 0) {
                if (notificationChannel.shouldVibrate()) {
                    notificationChannelA.enableVibration(false);
                } else {
                    notificationChannelA.enableVibration(true);
                }
            }
            if ((i & 8) != 0) {
                if (notificationChannel.shouldShowLights()) {
                    notificationChannelA.enableLights(false);
                } else {
                    notificationChannelA.enableLights(true);
                }
            }
            if ((i & 4) != 0) {
                int importance = notificationChannel.getImportance() - 1;
                if (importance <= 0) {
                    importance = 2;
                }
                notificationChannelA.setImportance(importance);
            }
            if ((i & 2) != 0) {
                notificationChannelA.setLockscreenVisibility(notificationChannel.getLockscreenVisibility() - 1);
            }
            afVar.a(notificationChannelA);
            afVar.a(notificationChannel, true);
            f.a(afVar.m1762a(), notificationChannel.getId(), iA, 0);
            return;
        }
        afVar.a(notificationChannel);
    }

    public static String a(af afVar, String str, CharSequence charSequence, String str2, int i, int i2, String str3, String str4) {
        boolean z;
        String strM1763a = afVar.m1763a(str);
        boolean z2 = a;
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createChannel: appChannelId:");
            sb.append(strM1763a);
            sb.append(" serverChannelId:");
            sb.append(str);
            sb.append(" serverChannelName:");
            sb.append((Object) charSequence);
            sb.append(" serverChannelDesc:");
            sb.append(str2);
            sb.append(" serverChannelNotifyType:");
            sb.append(i);
            sb.append(" serverChannelName:");
            sb.append((Object) charSequence);
            sb.append(" serverChannelImportance:");
            sb.append(i2);
            sb.append(" channelSoundStr:");
            sb.append(str3);
            sb.append(" channelPermissions:");
            sb.append(str4);
            a(StringBuilderCache.release(sb));
        }
        NotificationChannel notificationChannel = new NotificationChannel(strM1763a, charSequence, i2);
        notificationChannel.setDescription(str2);
        boolean z3 = false;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        notificationChannel.enableVibration(z);
        if ((i & 4) != 0) {
            z3 = true;
        }
        notificationChannel.enableLights(z3);
        if ((i & 1) != 0) {
            if (!TextUtils.isEmpty(str3)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("android.resource://");
                sb2.append(afVar.m1762a());
                if (str3.startsWith(StringBuilderCache.release(sb2))) {
                    notificationChannel.setSound(Uri.parse(str3), Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            }
        } else {
            notificationChannel.setSound(null, null);
        }
        if (z2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("create channel:");
            sb3.append(notificationChannel);
            a(StringBuilderCache.release(sb3));
        }
        a(afVar, notificationChannel, str4);
        return strM1763a;
    }
}
