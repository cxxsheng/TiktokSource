package com.heytap.mcssdk.c;

import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import com.heytap.msp.push.mode.BaseMode;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes43.dex */
public class b extends BaseMode {
    public String b;
    public String c;
    public String d;
    public String e;
    public int f;
    public String g;
    public int h = -2;
    public String i;
    public String j;

    public static <T> String a(List<T> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append("&");
        }
        return sb.toString();
    }

    public String a() {
        return this.b;
    }

    public void a(int i) {
        this.f = i;
    }

    public void a(String str) {
        this.b = str;
    }

    public String b() {
        return this.c;
    }

    public void b(int i) {
        this.h = i;
    }

    public void b(String str) {
        this.c = str;
    }

    public String c() {
        return this.d;
    }

    public void c(String str) {
        this.d = str;
    }

    public String d() {
        return this.e;
    }

    public void d(String str) {
        this.e = str;
    }

    public int e() {
        return this.f;
    }

    public void e(String str) {
        this.g = str;
    }

    public String f() {
        return this.g;
    }

    public void f(String str) {
        this.j = str;
    }

    public int g() {
        return this.h;
    }

    public void g(String str) {
        this.i = str;
    }

    @Override // com.heytap.msp.push.mode.BaseMode
    public int getType() {
        return MessageConstant.MessageType.MESSAGE_CALL_BACK;
    }

    public String h() {
        return this.j;
    }

    public String i() {
        return this.i;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CallBackResult{, mRegisterID='");
        sb.append(this.d);
        sb.append('\'');
        sb.append(", mSdkVersion='");
        sb.append(this.e);
        sb.append('\'');
        sb.append(", mCommand=");
        sb.append(this.f);
        sb.append('\'');
        sb.append(", mContent='");
        sb.append(this.g);
        sb.append('\'');
        sb.append(", mAppPackage=");
        sb.append(this.i);
        sb.append('\'');
        sb.append(", mResponseCode=");
        sb.append(this.h);
        sb.append(", miniProgramPkg=");
        sb.append(this.j);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
