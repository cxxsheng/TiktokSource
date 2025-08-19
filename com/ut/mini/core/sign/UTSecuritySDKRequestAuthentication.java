package com.ut.mini.core.sign;

import com.GlobalProxyLancet;
import com.alibaba.a.b.d.i;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes41.dex */
public class UTSecuritySDKRequestAuthentication implements IUTRequestAuthentication {
    public boolean F;

    /* renamed from: Y, reason: collision with root package name */
    public String f14202Y;
    public Class a;

    /* renamed from: a, reason: collision with other field name */
    public Field f98a;

    /* renamed from: a, reason: collision with other field name */
    public Method f99a;
    public Object b;

    /* renamed from: b, reason: collision with other field name */
    public Field f100b;
    public Object c;

    /* renamed from: c, reason: collision with other field name */
    public Field f101c;
    public String g;
    public int z = 1;

    public UTSecuritySDKRequestAuthentication(String str, String str2) {
        this.g = str;
        this.f14202Y = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e A[Catch: all -> 0x00cd, TRY_ENTER, TryCatch #4 {all -> 0x00cd, blocks: (B:16:0x0050, B:19:0x007e, B:30:0x00b1, B:26:0x00a1, B:23:0x0090, B:24:0x0099, B:17:0x0074), top: B:47:0x0050, outer: #3, inners: #0, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void D() {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ut.mini.core.sign.UTSecuritySDKRequestAuthentication.D():void");
    }

    @Override // com.ut.mini.core.sign.IUTRequestAuthentication
    public String getAppkey() {
        return this.g;
    }

    public String getAuthCode() {
        return this.f14202Y;
    }

    @Override // com.ut.mini.core.sign.IUTRequestAuthentication
    public String getSign(String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException {
        Class cls;
        if (!this.F) {
            D();
        }
        if (this.g == null) {
            i.a("UTSecuritySDKRequestAuthentication:getSign", "There is no appkey,please check it!");
            return null;
        }
        if (str != null && this.b != null && (cls = this.a) != null && this.f98a != null && this.f100b != null && this.f101c != null && this.f99a != null && this.c != null) {
            try {
                Object objNewInstance = cls.newInstance();
                this.f98a.set(objNewInstance, this.g);
                ((Map) this.f100b.get(objNewInstance)).put("INPUT", str);
                this.f101c.set(objNewInstance, Integer.valueOf(this.z));
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.f99a, this.c, new Object[]{objNewInstance, this.f14202Y});
            } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }
}
