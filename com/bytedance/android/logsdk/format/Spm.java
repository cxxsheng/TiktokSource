package com.bytedance.android.logsdk.format;

import X.C12J0;
import X.C1614140rzt;
import X.C1614210s00;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class Spm {
    public static final C1614140rzt Companion = new C1614140rzt();
    public static final int LENGTH = 256;
    public static ConcurrentLinkedQueue<SoftReference<Spm>> mSpmPools = new ConcurrentLinkedQueue<>();
    public Map<String, Object> args;
    public String fromSpm;
    public int priority;
    public String spm;
    public int type = 19999;
    public int result = CameraPositionSearchWaitTime.DEFAULT;
    public String alias = "";
    public String reason = "";
    public long timestamp = System.currentTimeMillis();

    @JvmStatic
    public static final Spm obtain(String str) {
        Companion.getClass();
        return C1614140rzt.LIZ(str);
    }

    @JvmStatic
    public static final Spm obtain(String str, int i) {
        Companion.getClass();
        return C1614140rzt.LIZIZ(str, i);
    }

    public final Spm resultSuccess() {
        this.result = 0;
        return this;
    }

    public final String getSpm() {
        return this.spm;
    }

    public final void apply() {
        C1614210s00.LIZIZ(this, "");
    }

    public final Spm d() {
        this.priority = 300;
        return this;
    }

    public final Spm e() {
        this.priority = 600;
        return this;
    }

    public final Spm i() {
        this.priority = 400;
        return this;
    }

    public final String logAndRecycle() {
        String strLog = log();
        recycle();
        return strLog;
    }

    public final int priority() {
        return this.priority;
    }

    public final int result() {
        return this.result;
    }

    public final Spm w() {
        this.priority = LivePhotoEditExperiments.DEFAULT;
        return this;
    }

    public final String log() {
        String json = GsonProtectorUtils.toJson(C12J0.LIZ, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @JvmStatic
    public static final Spm obtain() {
        Companion.getClass();
        return C1614140rzt.LIZ("a100.b7000");
    }

    private final void recycle() {
        if (mSpmPools.size() > LENGTH) {
            return;
        }
        this.spm = "";
        this.type = 19999;
        this.fromSpm = "";
        this.result = CameraPositionSearchWaitTime.DEFAULT;
        this.priority = 0;
        this.alias = "";
        this.reason = "";
        Map<String, Object> map = this.args;
        if (map != null) {
            map.clear();
        }
        mSpmPools.offer(new SoftReference<>(this));
    }

    public final void apply(String str) {
        C1614210s00.LIZIZ(this, str);
    }

    public final Spm priority(int i) {
        this.priority = i;
        return this;
    }

    public final Spm result(int i) {
        this.result = i;
        return this;
    }

    public final Spm type(int i) {
        this.type = i;
        return this;
    }

    public final Spm args(Map<String, Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        this.args = args;
        return this;
    }

    public final Spm fromSpm(String fromSpm) {
        Intrinsics.checkNotNullParameter(fromSpm, "fromSpm");
        this.fromSpm = fromSpm;
        return this;
    }

    public final void setSpm(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.spm = str;
    }

    public final Spm anchorId(String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        addArg("anchor_id", anchorId);
        return this;
    }

    public final Spm businessId(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        addArg("business_id", businessId);
        return this;
    }

    public final Spm roleType(String roleType) {
        Intrinsics.checkNotNullParameter(roleType, "roleType");
        addArg("role_type", roleType);
        return this;
    }

    public final Spm roomId(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        addArg("room_id", roomId);
        return this;
    }

    public final Spm userId(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        addArg("user_id", userId);
        return this;
    }

    public Spm(String str) {
        this.spm = str;
    }

    public final Spm addArgs(Map<String, Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (this.args == null) {
            this.args = new HashMap();
        }
        Map<String, Object> map = this.args;
        if (map != null) {
            map.putAll(args);
        }
        return this;
    }

    public final Spm aliasAppend(String str) {
        if (str != null && this.alias.length() < 1024) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.alias);
            sb.append(str);
            this.alias = StringBuilderCache.release(sb);
        }
        return this;
    }

    public final Spm reason(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason.length() == 0 && this.reason.length() == 0) {
            return this;
        }
        this.reason = reason;
        return this;
    }

    public final Spm result(int i, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.result = i;
        this.reason = reason;
        return this;
    }

    public final Spm addArg(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.args == null) {
            this.args = new HashMap();
        }
        if (obj != null) {
            Map<String, Object> map = this.args;
            Intrinsics.checkNotNull(map);
            map.put(key, obj);
        }
        return this;
    }
}
