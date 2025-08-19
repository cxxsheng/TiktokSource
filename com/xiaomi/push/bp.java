package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.bv;

/* loaded from: classes3.dex */
public class bp extends br {
    public CallbackRunnable _d_p;

    private void a(long j) {
        String[] strArr = ((bv.d) this).f275a;
        if (strArr != null && strArr.length > 0) {
            strArr[0] = String.valueOf(j);
        }
    }

    @Override // com.xiaomi.push.bv.a
    public void a(Context context, Object obj) {
        if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            long jA = bz.a(m1268a());
            long j = bn.f257a;
            if (jA > j) {
                long j2 = (long) ((((jA - j) * 1.2d) / j) * jLongValue);
                a(j2);
                bm bmVarA = bm.a(context);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("begin delete ");
                sb.append(j2);
                sb.append("noUpload messages , because db size is ");
                sb.append(jA);
                sb.append("B");
                bmVarA.a(StringBuilderCache.release(sb));
                super.a(context, obj);
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.b("db size is suitable");
        }
    }

    public static bp a(Context context, String str, int i) {
        com.xiaomi.channel.commonutils.logger.b.b("delete  messages when db size is too bigger");
        String strM1266a = bv.a(context).m1266a(str);
        if (TextUtils.isEmpty(strM1266a)) {
            return null;
        }
        StringBuilder sb = new StringBuilder("rowDataId in (select ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("rowDataId from ");
        sb2.append(strM1266a);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(" order by createTimeStamp asc limit ?)");
        return new bp(str, sb.toString(), new String[]{String.valueOf(i)}, "a job build to delete history message");
    }

    public bp(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr, str3);
    }
}
