package com.bytedance.ies.ugc.classroom_host_impl.foundation;

import X.C18RR;
import com.bytedance.classroom.hostapi.foundation.IHostStorage;
import com.bytedance.keva.Keva;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ClassroomHostStorage implements IHostStorage {
    public static final C18RR Companion = new C18RR();
    public static final ConcurrentHashMap<String, Keva> CACHE = new ConcurrentHashMap<>();

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public boolean getBoolean(String repoName, String key, boolean z) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Companion.getClass();
        return C18RR.LIZ(repoName).getBoolean(key, z);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public double getDouble(String repoName, String key, double d) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Companion.getClass();
        return C18RR.LIZ(repoName).getDouble(key, d);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public float getFloat(String repoName, String key, float f) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Companion.getClass();
        return C18RR.LIZ(repoName).getFloat(key, f);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public int getInt(String repoName, String key, int i) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Companion.getClass();
        return C18RR.LIZ(repoName).getInt(key, i);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public long getLong(String repoName, String key, long j) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Companion.getClass();
        return C18RR.LIZ(repoName).getLong(key, j);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public void storeBoolean(String repoName, String key, boolean z) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Companion.getClass();
        C18RR.LIZ(repoName).storeBoolean(key, z);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public void storeDouble(String repoName, String key, double d) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Companion.getClass();
        C18RR.LIZ(repoName).storeDouble(key, d);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public void storeFloat(String repoName, String key, float f) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Companion.getClass();
        C18RR.LIZ(repoName).storeFloat(key, f);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public void storeInt(String repoName, String key, int i) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Companion.getClass();
        C18RR.LIZ(repoName).storeInt(key, i);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public void storeLong(String repoName, String key, long j) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Companion.getClass();
        C18RR.LIZ(repoName).storeLong(key, j);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public void storeString(String repoName, String key, String value) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Companion.getClass();
        C18RR.LIZ(repoName).storeString(key, value);
    }

    @Override // com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage
    public String getString(String repoName, String key, String defValue) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        Companion.getClass();
        String string = C18RR.LIZ(repoName).getString(key, defValue);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
