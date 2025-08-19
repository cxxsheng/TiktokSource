package com.heytap.mcssdk.utils;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.PushService;
import com.heytap.mcssdk.constant.MessageConstant;
import com.heytap.msp.push.mode.MessageStat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes43.dex */
public class StatUtil {
    public static final String TYPE = "type";

    public static boolean isSupportStatisticByMcs(Context context) {
        String mcsPackageName = PushService.getInstance().getMcsPackageName(context);
        return Utils.isExistPackage(context, mcsPackageName) && Utils.getVersionCode(context, mcsPackageName) >= 1017;
    }

    public static void statisticMessage(Context context, MessageStat messageStat) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(messageStat);
        statisticMessage(context, linkedList);
    }

    public static boolean statisticMessage(Context context, List<MessageStat> list) {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(list);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSupportStatisticByMcs:");
        sb.append(isSupportStatisticByMcs(context));
        sb.append(",list size:");
        sb.append(linkedList.size());
        d.b(StringBuilderCache.release(sb));
        if (linkedList.size() <= 0 || !isSupportStatisticByMcs(context)) {
            return false;
        }
        return statisticMessageByMcs(context, linkedList);
    }

    public static boolean statisticMessageByMcs(Context context, List<MessageStat> list) {
        try {
            Intent intent = new Intent();
            intent.setAction(PushService.getInstance().getReceiveSdkAction(context));
            intent.setPackage(PushService.getInstance().getMcsPackageName(context));
            intent.putExtra("appPackage", context.getPackageName());
            intent.putExtra("type", MessageConstant.CommandId.COMMAND_STATISTIC);
            intent.putExtra("count", list.size());
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<MessageStat> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toJsonObject());
            }
            intent.putStringArrayListExtra("list", arrayList);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
            return true;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("statisticMessage--Exception");
            sb.append(e.getMessage());
            d.e(StringBuilderCache.release(sb));
            return false;
        }
    }
}
