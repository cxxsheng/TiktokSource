package com.bytedance.crash.monitor;

import X.C1263620isX;
import X.C1264000it9;
import X.C1264590iu6;
import X.C1265410ivQ;
import X.C1266670ixS;
import X.C2048007tT;
import X.HandlerThreadC1252510iac;
import X.InterfaceC1264110itK;
import X.RunnableC1263990it8;
import X.RunnableC1264070itG;
import android.text.TextUtils;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class EventMonitor {
    public InterfaceC1264110itK bodyDumper;
    public RunnableC1264070itG ensureDeliver;
    public C1264000it9 eventDeliverer;
    public volatile String mAppId;
    public volatile String mChannel;
    public volatile String mDeviceId;
    public JSONObject mMPParams;
    public volatile long mManifestVersionCode;
    public volatile long mUpdateVersionCode;
    public final C1264590iu6 mUserDataCenter;
    public volatile long mUserId;
    public volatile long mVersionCode;
    public volatile String mVersionName;

    public Map<String, Object> getCommParams() {
        return null;
    }

    public String getTobUserId() {
        return "";
    }

    public String getAppId() {
        return this.mAppId;
    }

    public InterfaceC1264110itK getBodyDumper() {
        return this.bodyDumper;
    }

    public String getChannel() {
        return this.mChannel;
    }

    public JSONObject getMPParams() {
        return this.mMPParams;
    }

    public long getManifestVersionCode() {
        return this.mManifestVersionCode;
    }

    public long getUpdateVersionCode() {
        return this.mUpdateVersionCode;
    }

    public C1264590iu6 getUserDataCenter() {
        return this.mUserDataCenter;
    }

    public long getUserId() {
        return this.mUserId;
    }

    public long getVersionCode() {
        return this.mVersionCode;
    }

    public String getVersionName() {
        return this.mVersionName;
    }

    public C1266670ixS getVersion() {
        return new C1266670ixS(this.mVersionCode, this.mUpdateVersionCode, 0L, this.mVersionName);
    }

    public RunnableC1264070itG getEnsureDeliver() {
        if (this.ensureDeliver == null) {
            synchronized (this) {
                if (this.ensureDeliver == null) {
                    this.ensureDeliver = new RunnableC1264070itG(this);
                }
            }
        }
        return this.ensureDeliver;
    }

    public C1264000it9 getEventDeliverer() {
        if (this.eventDeliverer == null) {
            synchronized (this) {
                if (this.eventDeliverer == null) {
                    this.eventDeliverer = new C1264000it9(this);
                }
            }
        }
        return this.eventDeliverer;
    }

    public void registerBodyHeaderDumper(InterfaceC1264110itK interfaceC1264110itK) {
        this.bodyDumper = interfaceC1264110itK;
    }

    public void setChannel(String str) {
        this.mChannel = str;
    }

    public void setDeviceId(String str) {
        this.mDeviceId = str;
    }

    public void setUserId(long j) {
        this.mUserId = j;
    }

    public EventMonitor(C1264590iu6 c1264590iu6) {
        this.mUserDataCenter = c1264590iu6;
    }

    public void addTags(Map<? extends String, ? extends String> map) {
        this.mUserDataCenter.LIZJ(map);
    }

    public void removeTag(String str) {
        this.mUserDataCenter.LJIIIIZZ(str);
    }

    public String getDeviceId(String str) {
        if (TextUtils.isEmpty(this.mDeviceId)) {
            return str;
        }
        return this.mDeviceId;
    }

    public void setMPParams(Map<String, Object> map) {
        if (map == null) {
            this.mMPParams = null;
            return;
        }
        if (this.mMPParams == null) {
            this.mMPParams = new JSONObject();
        }
        C1265410ivQ.LJIIIIZZ(map, this.mMPParams);
    }

    public void addAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        this.mUserDataCenter.LIZ(attachUserData, crashType);
    }

    public void addAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        this.mUserDataCenter.LIZ(attachUserData, crashType);
    }

    public void addTag(String str, String str2) {
        this.mUserDataCenter.LIZIZ(str, str2);
    }

    public void removeAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        this.mUserDataCenter.LJII(attachUserData, crashType);
    }

    public void removeAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        this.mUserDataCenter.LJII(attachUserData, crashType);
    }

    public void reportEnsure(String str, Throwable th) {
        getEnsureDeliver().LJIIIZ(str, "core_exception_monitor", th, null);
    }

    public void reportEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        C1264000it9 eventDeliverer = getEventDeliverer();
        eventDeliverer.getClass();
        if (!TextUtils.isEmpty(str)) {
            if (eventDeliverer.LIZ == null && C1264000it9.LJII.get() > 100) {
                return;
            }
            C2048007tT c2048007tT = eventDeliverer.LIZ;
            if (c2048007tT != null && !c2048007tT.LIZ(str)) {
                return;
            }
            C1263620isX c1263620isX = new C1263620isX(ThreadMethodProxy.currentThread().getName(), System.currentTimeMillis(), str, i, jSONObject, jSONObject2);
            if (eventDeliverer.LIZ == null) {
                eventDeliverer.LIZJ.add(c1263620isX);
                C1264000it9.LJII.addAndGet(1);
            } else {
                eventDeliverer.LIZIZ.add(c1263620isX);
                C1264000it9.LJI.addAndGet(1);
            }
            if (C1264000it9.LJIIIIZZ) {
                return;
            }
            RunnableC1263990it8 runnableC1263990it8 = RunnableC1263990it8.b;
            if (runnableC1263990it8.a) {
                return;
            }
            runnableC1263990it8.a = true;
            C1264000it9.LJIIIIZZ = true;
            HandlerThreadC1252510iac.removeCallbacks(runnableC1263990it8);
            HandlerThreadC1252510iac.postDelayed(runnableC1263990it8, 30000L);
        }
    }

    public EventMonitor(String str, String str2, long j, long j2, long j3) {
        this(new C1264590iu6(), str, str2, j, j2, j3);
    }

    public EventMonitor(C1264590iu6 c1264590iu6, String str, String str2, long j, long j2, long j3) {
        this.mAppId = str;
        this.mVersionName = str2;
        this.mVersionCode = j;
        this.mManifestVersionCode = j3;
        this.mUpdateVersionCode = j2;
        this.mUserDataCenter = c1264590iu6;
    }
}
