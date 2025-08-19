package com.huawei.hms.common.internal;

import O.O;
import com.huawei.hms.utils.StringUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

/* loaded from: classes.dex */
public class TransactionIdCreater {
    public static String getId(String str, String str2) {
        new StringBuilder();
        String strAddByteForNum = StringUtil.addByteForNum(str, 9, '0');
        String strAddByteForNum2 = StringUtil.addByteForNum(str2, 6, '0');
        Locale locale = Locale.ENGLISH;
        return O.C(strAddByteForNum, strAddByteForNum2, new SimpleDateFormat("yyyyMMddHHmmssSSS", locale).format(new Date()), String.format(locale, "%06d", Integer.valueOf(new Random().nextInt(1000000))));
    }
}
