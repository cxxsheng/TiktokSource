package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.xiaomi.push.gr;
import com.xiaomi.push.hh;
import java.util.List;

/* loaded from: classes3.dex */
public class PushMessageHelper {
    public static final String ERROR_MESSAGE = "error_message";
    public static final String ERROR_TYPE = "error_type";
    public static final String ERROR_TYPE_NEED_PERMISSION = "error_lack_of_permission";
    public static final String KEY_COMMAND = "key_command";
    public static final String KEY_MESSAGE = "key_message";
    public static final int MESSAGE_COMMAND = 3;
    public static final int MESSAGE_ERROR = 5;
    public static final int MESSAGE_QUIT = 4;
    public static final int MESSAGE_RAW = 1;
    public static final int MESSAGE_SENDMESSAGE = 2;
    public static final String MESSAGE_TYPE = "message_type";
    public static final int PUSH_MODE_BROADCAST = 2;
    public static final int PUSH_MODE_CALLBACK = 1;
    public static int pushMode;

    public static void setPushMode(int i) {
        pushMode = i;
    }

    public static int getPushMode(Context context) {
        if (pushMode == 0) {
            if (isUseCallbackPushMode(context)) {
                setPushMode(1);
            } else {
                setPushMode(2);
            }
        }
        return pushMode;
    }

    public static boolean isUseCallbackPushMode(Context context) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setClassName(context.getPackageName(), "com.xiaomi.mipush.sdk.PushServiceReceiver");
        return isIntentAvailable(context, intent);
    }

    public static void sendQuitMessageBroadcast(Context context) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        intent.putExtra(MESSAGE_TYPE, 4);
        new PushServiceReceiver().onReceive(context, intent);
    }

    public static gr generateMessage(MiPushMessage miPushMessage) {
        gr grVar = new gr();
        grVar.a(miPushMessage.getMessageId());
        grVar.b(miPushMessage.getTopic());
        grVar.d(miPushMessage.getDescription());
        grVar.c(miPushMessage.getTitle());
        grVar.c(miPushMessage.getNotifyId());
        grVar.a(miPushMessage.getNotifyType());
        grVar.b(miPushMessage.getPassThrough());
        grVar.a(miPushMessage.getExtra());
        return grVar;
    }

    public static boolean isIntentAvailable(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                if (!listQueryBroadcastReceivers.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public static void sendCommandMessageBroadcast(Context context, MiPushCommandMessage miPushCommandMessage) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        intent.putExtra(MESSAGE_TYPE, 3);
        intent.putExtra(KEY_COMMAND, miPushCommandMessage);
        new PushServiceReceiver().onReceive(context, intent);
    }

    public static MiPushMessage generateMessage(hh hhVar, gr grVar, boolean z) {
        MiPushMessage miPushMessage = new MiPushMessage();
        miPushMessage.setMessageId(hhVar.m1643a());
        if (!TextUtils.isEmpty(hhVar.d())) {
            miPushMessage.setMessageType(1);
            miPushMessage.setAlias(hhVar.d());
        } else if (!TextUtils.isEmpty(hhVar.c())) {
            miPushMessage.setMessageType(2);
            miPushMessage.setTopic(hhVar.c());
        } else if (!TextUtils.isEmpty(hhVar.f())) {
            miPushMessage.setMessageType(3);
            miPushMessage.setUserAccount(hhVar.f());
        } else {
            miPushMessage.setMessageType(0);
        }
        miPushMessage.setCategory(hhVar.e());
        if (hhVar.a() != null) {
            miPushMessage.setContent(hhVar.a().c());
        }
        if (grVar != null) {
            if (TextUtils.isEmpty(miPushMessage.getMessageId())) {
                miPushMessage.setMessageId(grVar.m1570a());
            }
            if (TextUtils.isEmpty(miPushMessage.getTopic())) {
                miPushMessage.setTopic(grVar.m1575b());
            }
            miPushMessage.setDescription(grVar.d());
            miPushMessage.setTitle(grVar.m1578c());
            miPushMessage.setNotifyType(grVar.a());
            miPushMessage.setNotifyId(grVar.c());
            miPushMessage.setPassThrough(grVar.b());
            miPushMessage.setExtra(grVar.m1571a());
        }
        miPushMessage.setNotified(z);
        return miPushMessage;
    }

    public static MiPushCommandMessage generateCommandMessage(String str, List<String> list, long j, String str2, String str3, List<String> list2) {
        MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
        miPushCommandMessage.setCommand(str);
        miPushCommandMessage.setCommandArguments(list);
        miPushCommandMessage.setResultCode(j);
        miPushCommandMessage.setReason(str2);
        miPushCommandMessage.setCategory(str3);
        miPushCommandMessage.setAutoMarkPkgs(list2);
        return miPushCommandMessage;
    }
}
