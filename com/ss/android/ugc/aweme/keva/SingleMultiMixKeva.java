package com.ss.android.ugc.aweme.keva;

import X.C458370HrU;
import X.C709802j7;
import X.C709902j8;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public class SingleMultiMixKeva extends Keva {
    public volatile Keva multi;
    public final boolean onlyMain;
    public final C458370HrU<Keva> originKeva;
    public final String repoName;
    public Keva single;
    public final AtomicInteger status;
    public final Object lock = new Object();
    public final ConcurrentHashMap<String, Integer> needCopyMap = new ConcurrentHashMap<>();
    public boolean debug = true;

    @Override // com.bytedance.keva.Keva
    public String name() {
        return this.repoName;
    }

    private boolean filter() {
        if (this.onlyMain) {
            return ThreadUtils.isMainThread();
        }
        return true;
    }

    @Override // com.bytedance.keva.Keva
    public void clear() {
        Keva multi = getMulti();
        Keva keva = this.single;
        if (keva != null) {
            keva.clear();
        }
        multi.clear();
    }

    @Override // com.bytedance.keva.Keva
    public int count() {
        return getMulti().count();
    }

    @Override // com.bytedance.keva.Keva
    public void dump() {
        Keva keva = this.single;
        if (keva != null) {
            keva.dump();
        } else {
            getMulti().dump();
        }
    }

    @Override // com.bytedance.keva.Keva
    public Map<String, ?> getAll() {
        return getMulti().getAll();
    }

    public Keva getMulti() {
        Keva kevaLIZ;
        Keva keva = this.multi;
        if (keva == null) {
            synchronized (this.lock) {
                kevaLIZ = this.multi;
                if (kevaLIZ == null) {
                    kevaLIZ = this.originKeva.LIZ();
                    this.multi = kevaLIZ;
                }
            }
            return kevaLIZ;
        }
        return keva;
    }

    public void saveDefaultValues() {
        if (this.status.get() != 0 && this.single != null) {
            Keva multi = getMulti();
            for (String str : this.needCopyMap.keySet()) {
                if (!multi.contains(str)) {
                    Keva keva = this.single;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("@default_pre_");
                    sb.append(str);
                    keva.storeBoolean(StringBuilderCache.release(sb), true);
                } else {
                    Integer num = this.needCopyMap.get(str);
                    if (num != null) {
                        switch (num.intValue()) {
                            case 1:
                                this.single.storeInt(str, multi.getInt(str, 0));
                                break;
                            case 2:
                                this.single.storeLong(str, multi.getInt(str, 0));
                                break;
                            case 3:
                                this.single.storeFloat(str, multi.getFloat(str, 0.0f));
                                break;
                            case 4:
                                this.single.storeDouble(str, multi.getDouble(str, 0.0d));
                                break;
                            case 5:
                                this.single.storeBoolean(str, multi.getBoolean(str, false));
                                break;
                            case 6:
                                this.single.storeString(str, multi.getString(str, null));
                                break;
                            case 7:
                                this.single.storeStringArray(str, multi.getStringArray(str, null));
                                break;
                            case 8:
                                this.single.storeStringSet(str, multi.getStringSet(str, null));
                                break;
                            case 9:
                                this.single.storeBytes(str, multi.getBytes(str, null));
                                break;
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.keva.Keva
    public void registerChangeListener(Keva.OnChangeListener onChangeListener) {
        getMulti().registerChangeListener(onChangeListener);
    }

    @Override // com.bytedance.keva.Keva
    public void unRegisterChangeListener(Keva.OnChangeListener onChangeListener) {
        getMulti().unRegisterChangeListener(onChangeListener);
    }

    @Override // com.bytedance.keva.Keva
    public Map<String, Object> buildNewMap(Map<String, Object> map) {
        return getMulti().buildNewMap(map);
    }

    @Override // com.bytedance.keva.Keva
    public void erase(String str) {
        Keva multi = getMulti();
        Keva keva = this.single;
        if (keva != null) {
            keva.erase(str);
        }
        multi.erase(str);
    }

    public static class DebugException extends RuntimeException {
        /* JADX WARN: Illegal instructions before constructor call */
        public DebugException(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("single mode value not equals multi mode value, key :");
            sb.append(str);
            super(StringBuilderCache.release(sb));
        }
    }

    private void tryThrowException(String str) {
        if (!this.debug) {
            return;
        }
        final DebugException debugException = new DebugException(str);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SingleMultiMixKeva_tryThrowException");
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                throw debugException;
            }
        });
    }

    @Override // com.bytedance.keva.Keva
    public boolean contains(String str) {
        Keva keva;
        if (this.status.get() == 2 && (keva = this.single) != null) {
            if (keva.contains(str)) {
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@default_pre_");
            sb.append(str);
            if (keva.contains(StringBuilderCache.release(sb))) {
                return false;
            }
        }
        return getMulti().contains(str);
    }

    @Override // com.bytedance.keva.Keva
    public boolean getBoolean(String str, boolean z) {
        boolean z2;
        boolean z3;
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            z2 = true;
            if (keva.contains(str)) {
                z3 = keva.getBoolean(str, z);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@default_pre_");
                sb.append(str);
                if (keva.contains(StringBuilderCache.release(sb))) {
                    z3 = z;
                }
                z2 = false;
                z3 = false;
            }
            if (!this.debug) {
                return z3;
            }
        } else {
            z2 = false;
            z3 = false;
        }
        boolean z4 = getMulti().getBoolean(str, z);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 5);
        }
        if (z2 && z3 != z4) {
            tryThrowException(str);
        }
        return z4;
    }

    @Override // com.bytedance.keva.Keva
    public byte[] getBytes(String str, byte[] bArr) {
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            if (keva.contains(str)) {
                return keva.getBytes(str, bArr);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@default_pre_");
            sb.append(str);
            if (keva.contains(StringBuilderCache.release(sb))) {
                return bArr;
            }
        }
        byte[] bytes = getMulti().getBytes(str, bArr);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 9);
        }
        return bytes;
    }

    @Override // com.bytedance.keva.Keva
    public byte[] getBytesJustDisk(String str, byte[] bArr) {
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            if (keva.contains(str)) {
                return keva.getBytesJustDisk(str, bArr);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@default_pre_");
            sb.append(str);
            if (keva.contains(StringBuilderCache.release(sb))) {
                return bArr;
            }
        }
        byte[] bytesJustDisk = getMulti().getBytesJustDisk(str, bArr);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 9);
        }
        return bytesJustDisk;
    }

    @Override // com.bytedance.keva.Keva
    public double getDouble(String str, double d) {
        boolean z;
        double d2;
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            z = true;
            if (keva.contains(str)) {
                d2 = keva.getDouble(str, d);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@default_pre_");
                sb.append(str);
                if (keva.contains(StringBuilderCache.release(sb))) {
                    d2 = d;
                }
                z = false;
                d2 = 0.0d;
            }
            if (!this.debug) {
                return d2;
            }
        } else {
            z = false;
            d2 = 0.0d;
        }
        double d3 = getMulti().getDouble(str, d);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 4);
        }
        if (z && d2 != d3) {
            tryThrowException(str);
        }
        return d3;
    }

    @Override // com.bytedance.keva.Keva
    public float getFloat(String str, float f) {
        boolean z;
        float f2;
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            z = true;
            if (keva.contains(str)) {
                f2 = keva.getFloat(str, f);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@default_pre_");
                sb.append(str);
                if (keva.contains(StringBuilderCache.release(sb))) {
                    f2 = f;
                }
                z = false;
                f2 = 0.0f;
            }
            if (!this.debug) {
                return f2;
            }
        } else {
            z = false;
            f2 = 0.0f;
        }
        float f3 = getMulti().getFloat(str, f);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 3);
        }
        if (z && f2 != f3) {
            tryThrowException(str);
        }
        return f3;
    }

    @Override // com.bytedance.keva.Keva
    public int getInt(String str, int i) {
        boolean z;
        int i2;
        Keva keva;
        int i3 = this.status.get();
        if (i3 == 2 && (keva = this.single) != null) {
            if (keva.contains(str)) {
                i2 = keva.getInt(str, i);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@default_pre_");
                sb.append(str);
                if (keva.contains(StringBuilderCache.release(sb))) {
                    i2 = i;
                }
                z = false;
                i2 = 0;
            }
            z = true;
            if (!this.debug) {
                return i2;
            }
        } else {
            z = false;
            i2 = 0;
        }
        int i4 = getMulti().getInt(str, i);
        if (i3 > 0 && filter()) {
            this.needCopyMap.put(str, 1);
        }
        if (z && i2 != i4) {
            tryThrowException(str);
        }
        return i4;
    }

    @Override // com.bytedance.keva.Keva
    public long getLong(String str, long j) {
        boolean z;
        long j2;
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            z = true;
            if (keva.contains(str)) {
                j2 = keva.getLong(str, j);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@default_pre_");
                sb.append(str);
                if (keva.contains(StringBuilderCache.release(sb))) {
                    j2 = j;
                }
                z = false;
                j2 = 0;
            }
            if (!this.debug) {
                return j2;
            }
        } else {
            z = false;
            j2 = 0;
        }
        long j3 = getMulti().getLong(str, j);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 2);
        }
        if (z && j2 != j3) {
            tryThrowException(str);
        }
        return j3;
    }

    @Override // com.bytedance.keva.Keva
    public String getString(String str, String str2) {
        boolean z;
        String string;
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            z = true;
            if (keva.contains(str)) {
                string = keva.getString(str, str2);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@default_pre_");
                sb.append(str);
                if (keva.contains(StringBuilderCache.release(sb))) {
                    string = str2;
                }
                z = false;
                string = null;
            }
            if (!this.debug) {
                return string;
            }
        } else {
            z = false;
            string = null;
        }
        String string2 = getMulti().getString(str, str2);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 6);
        }
        if (this.debug && z && !C709902j8.LIZ(string, string2)) {
            tryThrowException(str);
        }
        return string2;
    }

    @Override // com.bytedance.keva.Keva
    public String[] getStringArray(String str, String[] strArr) {
        boolean z;
        String[] stringArray;
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            z = true;
            if (keva.contains(str)) {
                stringArray = keva.getStringArray(str, strArr);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@default_pre_");
                sb.append(str);
                if (keva.contains(StringBuilderCache.release(sb))) {
                    stringArray = strArr;
                }
                z = false;
                stringArray = null;
            }
            if (!this.debug) {
                return stringArray;
            }
        } else {
            z = false;
            stringArray = null;
        }
        String[] stringArray2 = getMulti().getStringArray(str, strArr);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 7);
        }
        if (this.debug && z && !Arrays.equals(stringArray, stringArray2)) {
            tryThrowException(str);
        }
        return stringArray2;
    }

    @Override // com.bytedance.keva.Keva
    public String[] getStringArrayJustDisk(String str, String[] strArr) {
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            if (keva.contains(str)) {
                return keva.getStringArrayJustDisk(str, strArr);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@default_pre_");
            sb.append(str);
            if (keva.contains(StringBuilderCache.release(sb))) {
                return strArr;
            }
        }
        String[] stringArrayJustDisk = getMulti().getStringArrayJustDisk(str, strArr);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 7);
        }
        return stringArrayJustDisk;
    }

    @Override // com.bytedance.keva.Keva
    public String getStringJustDisk(String str, String str2) {
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            if (keva.contains(str)) {
                return keva.getStringJustDisk(str, str2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@default_pre_");
            sb.append(str);
            if (keva.contains(StringBuilderCache.release(sb))) {
                return str2;
            }
        }
        String stringJustDisk = getMulti().getStringJustDisk(str, str2);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 6);
        }
        return stringJustDisk;
    }

    @Override // com.bytedance.keva.Keva
    public Set<String> getStringSet(String str, Set<String> set) {
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            if (keva.contains(str)) {
                return keva.getStringSet(str, set);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@default_pre_");
            sb.append(str);
            if (keva.contains(StringBuilderCache.release(sb))) {
                return set;
            }
        }
        Set<String> stringSet = getMulti().getStringSet(str, set);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 8);
        }
        return stringSet;
    }

    @Override // com.bytedance.keva.Keva
    public Set<String> getStringSetJustDisk(String str, Set<String> set) {
        Keva keva;
        int i = this.status.get();
        if (i == 2 && (keva = this.single) != null) {
            if (keva.contains(str)) {
                return keva.getStringSetJustDisk(str, set);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@default_pre_");
            sb.append(str);
            if (keva.contains(StringBuilderCache.release(sb))) {
                return set;
            }
        }
        Set<String> stringSetJustDisk = getMulti().getStringSetJustDisk(str, set);
        if (i > 0 && filter()) {
            this.needCopyMap.put(str, 8);
        }
        return stringSetJustDisk;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeBoolean(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r3 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r2 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeBoolean(r5, r6)
        L53:
            r3.storeBoolean(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeBoolean(java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeBytes(java.lang.String r5, byte[] r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r3 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r2 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeBytes(r5, r6)
        L53:
            r3.storeBytes(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeBytes(java.lang.String, byte[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeBytesJustDisk(java.lang.String r5, byte[] r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r3 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r2 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeBytesJustDisk(r5, r6)
        L53:
            r3.storeBytesJustDisk(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeBytesJustDisk(java.lang.String, byte[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeDouble(java.lang.String r5, double r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r2 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r3 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeDouble(r5, r6)
        L53:
            r2.storeDouble(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeDouble(java.lang.String, double):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeFloat(java.lang.String r5, float r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r3 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r2 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeFloat(r5, r6)
        L53:
            r3.storeFloat(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeFloat(java.lang.String, float):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeInt(java.lang.String r5, int r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r3 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r2 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeInt(r5, r6)
        L53:
            r3.storeInt(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeInt(java.lang.String, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeLong(java.lang.String r5, long r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r2 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r3 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeLong(r5, r6)
        L53:
            r2.storeLong(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeLong(java.lang.String, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeString(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r3 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r2 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeString(r5, r6)
        L53:
            r3.storeString(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeString(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeStringArray(java.lang.String r5, java.lang.String[] r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r3 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r2 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeStringArray(r5, r6)
        L53:
            r3.storeStringArray(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeStringArray(java.lang.String, java.lang.String[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeStringArrayJustDisk(java.lang.String r5, java.lang.String[] r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r3 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r2 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeStringArrayJustDisk(r5, r6)
        L53:
            r3.storeStringArrayJustDisk(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeStringArrayJustDisk(java.lang.String, java.lang.String[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeStringJustDisk(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r3 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r2 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeStringJustDisk(r5, r6)
        L53:
            r3.storeStringJustDisk(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeStringJustDisk(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeStringSet(java.lang.String r5, java.util.Set<java.lang.String> r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r3 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r2 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeStringSet(r5, r6)
        L53:
            r3.storeStringSet(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeStringSet(java.lang.String, java.util.Set):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    @Override // com.bytedance.keva.Keva
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void storeStringSetJustDisk(java.lang.String r5, java.util.Set<java.lang.String> r6) {
        /*
            r4 = this;
            com.bytedance.keva.Keva r3 = r4.getMulti()
            java.util.concurrent.atomic.AtomicInteger r0 = r4.status
            int r0 = r0.get()
            if (r0 == 0) goto L53
            com.bytedance.keva.Keva r0 = r4.single
            if (r0 == 0) goto L53
            boolean r0 = r0.contains(r5)
            java.lang.String r2 = "@default_pre_"
            if (r0 != 0) goto L36
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L36
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L53
        L36:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = r4.needCopyMap
            r0.remove(r5)
            com.bytedance.keva.Keva r1 = r4.single
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.erase(r0)
            com.bytedance.keva.Keva r0 = r4.single
            r0.storeStringSetJustDisk(r5, r6)
        L53:
            r3.storeStringSetJustDisk(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.keva.SingleMultiMixKeva.storeStringSetJustDisk(java.lang.String, java.util.Set):void");
    }

    public SingleMultiMixKeva(String str, C458370HrU<Keva> c458370HrU, AtomicInteger atomicInteger, boolean z) {
        this.repoName = str;
        this.originKeva = c458370HrU;
        this.status = atomicInteger;
        this.onlyMain = z;
        if (C709802j7.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_single_copy");
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync(StringBuilderCache.release(sb), 0);
            this.single = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync;
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getAll();
            return;
        }
        getMulti();
    }
}
