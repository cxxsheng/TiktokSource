package com.bytedance.bdlocation.exception;

import android.text.TextUtils;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public class BDLocationException extends Exception {
    public final List<Throwable> causes;
    public final String code;
    public final String detailMessage;
    public final Map<String, String> extra;
    public final int isAssembleError;
    public LocationOption option;
    public final String sdkName;

    public List<Throwable> getCauses() {
        return this.causes;
    }

    public String getDetailMessage() {
        return this.detailMessage;
    }

    public LocationOption getOption() {
        return this.option;
    }

    public List<Throwable> getRootCauses() {
        ArrayList arrayList = new ArrayList();
        addRootCauses(this, arrayList);
        return arrayList;
    }

    public String getCode() {
        if (this.isAssembleError == 0) {
            return this.code;
        }
        for (Throwable th : getRootCauses()) {
            if (th instanceof BDLocationException) {
                return ((BDLocationException) th).getCode();
            }
        }
        return "";
    }

    public Map<String, String> getExtra() {
        if (this.isAssembleError == 0) {
            return this.extra;
        }
        HashMap map = new HashMap(0);
        for (Throwable th : getRootCauses()) {
            if (th instanceof BDLocationException) {
                return ((BDLocationException) th).getExtra();
            }
        }
        return map;
    }

    public String getSdkName() {
        if (this.isAssembleError == 0) {
            return this.sdkName;
        }
        for (Throwable th : getRootCauses()) {
            if (th instanceof BDLocationException) {
                return ((BDLocationException) th).getSdkName();
            }
        }
        return "";
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String strRelease;
        String strRelease2;
        String strRelease3;
        StringBuffer stringBuffer = new StringBuffer(71);
        String strRelease4 = "";
        if (TextUtils.isEmpty(this.detailMessage)) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("错误信息: ");
            sb.append(this.detailMessage);
            sb.append('\n');
            strRelease = StringBuilderCache.release(sb);
        }
        stringBuffer.append(strRelease);
        if (TextUtils.isEmpty(this.code)) {
            strRelease2 = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("错误码: ");
            sb2.append(this.code);
            sb2.append('\n');
            strRelease2 = StringBuilderCache.release(sb2);
        }
        stringBuffer.append(strRelease2);
        if (TextUtils.isEmpty(this.sdkName)) {
            strRelease3 = "";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SdkName: ");
            sb3.append(this.sdkName);
            sb3.append('\n');
            strRelease3 = StringBuilderCache.release(sb3);
        }
        stringBuffer.append(strRelease3);
        if (getExtra().size() != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("错误描述: ");
            sb4.append(getExtra());
            sb4.append('\n');
            strRelease4 = StringBuilderCache.release(sb4);
        }
        stringBuffer.append(strRelease4);
        List<Throwable> rootCauses = getRootCauses();
        if (rootCauses.isEmpty()) {
            return stringBuffer.toString();
        }
        if (rootCauses.size() == 1) {
            stringBuffer.append("There was 1 cause:\n");
        } else {
            stringBuffer.append("There were ");
            stringBuffer.append(rootCauses.size());
            stringBuffer.append(" causes:\n");
        }
        for (Throwable th : rootCauses) {
            stringBuffer.append(th.getClass().getName());
            stringBuffer.append("\n(");
            stringBuffer.append(th.getMessage());
            stringBuffer.append(")\n");
        }
        return stringBuffer.toString();
    }

    public void setOption(LocationOption locationOption) {
        this.option = locationOption;
    }

    public String getExtra(String str) {
        return this.extra.get(str);
    }

    public BDLocationException(List<Throwable> list) {
        this("定位失败", "", "", new HashMap(), list, 1);
    }

    public BDLocationException addExtra(String str, String str2) {
        this.extra.put(str, str2);
        return this;
    }

    private void addRootCauses(Throwable th, List<Throwable> list) {
        if (th instanceof BDLocationException) {
            for (Throwable th2 : ((BDLocationException) th).getCauses()) {
                addRootCauses(th2, list);
                if ((th2 instanceof BDLocationException) && ((BDLocationException) th2).isAssembleError == 0) {
                    list.add(th2);
                }
            }
            return;
        }
        list.add(th);
    }

    public BDLocationException(Throwable th, String str, String str2) {
        this("", str, str2, new HashMap(), Collections.singletonList(th), 0);
    }

    public BDLocationException(String str, String str2, String str3) {
        this(str, str2, str3, new HashMap(), Collections.emptyList(), 0);
    }

    public BDLocationException(String str, String str2, String str3, Map<String, String> map, List<Throwable> list, int i) {
        this.detailMessage = str;
        this.sdkName = str2;
        this.code = str3;
        this.extra = map;
        this.causes = list;
        this.isAssembleError = i;
    }
}
