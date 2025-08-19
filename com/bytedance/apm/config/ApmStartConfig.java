package com.bytedance.apm.config;

import X.C1284530jQG;
import X.C1285410jRg;
import X.InterfaceC1284300jPt;
import X.InterfaceC1286470jTO;
import X.InterfaceC1286480jTP;
import android.content.Context;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.IDynamicParams;
import com.bytedance.apm.core.IQueryParams;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.apm.util.Preconditions;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IDeviceInfoBridge;
import com.bytedance.services.apm.api.IEncrypt;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.IRequestTagHeaderProvider;
import com.bytedance.services.apm.api.IWidget;
import com.xiaomi.mipush.sdk.Constants;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ApmStartConfig {
    public List<String> LIZ;
    public List<String> LIZIZ;
    public List<String> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final long LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final JSONObject LJIILIIL;
    public final IDynamicParams LJIILJJIL;
    public final IQueryParams LJIILL;
    public final IHttpService LJIILLIIL;
    public final Set<IWidget> LJIIZILJ;
    public final long LJIJ;
    public final InterfaceC1286480jTP LJIJI;
    public final InterfaceC1286470jTO LJIJJ;
    public final IEncrypt LJIJJLI;
    public final String LJIL;
    public final IRequestTagHeaderProvider LJJ;
    public final IDeviceInfoBridge LJJI;

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        public final boolean LIZ;
        public boolean LIZIZ;
        public final boolean LIZJ;
        public boolean LIZLLL;
        public final long LJ;
        public final boolean LJFF;
        public boolean LJI;
        public final boolean LJII;
        public final boolean LJIIIIZZ;
        public boolean LJIIIZ;
        public List<String> LJIIJ;
        public final List<String> LJIIJJI;
        public final List<String> LJIIL;
        public final JSONObject LJIILIIL;
        public IDynamicParams LJIILJJIL;
        public IHttpService LJIILL;
        public final Set<IWidget> LJIILLIIL;
        public long LJIIZILJ;
        public InterfaceC1286480jTP LJIJ;
        public InterfaceC1286470jTO LJIJI;
        public IQueryParams LJIJJ;
        public final IEncrypt LJIJJLI;
        public InterfaceC1284300jPt LJIL;
        public IRequestTagHeaderProvider LJJ;
        public String LJJI;
        public final IDeviceInfoBridge LJJIFFI;

        public Builder() {
            this.LJII = true;
            this.LJIIJ = C1284530jQG.LIZ;
            this.LJIIJJI = C1284530jQG.LIZIZ;
            this.LJIIL = C1284530jQG.LIZLLL;
            this.LJIILIIL = new JSONObject();
            this.LJIILLIIL = new HashSet();
            this.LJIIZILJ = 0L;
            this.LJ = 2500L;
            this.LJIJJLI = new IEncrypt() { // from class: X.0jPB
                @Override // com.bytedance.services.apm.api.IEncrypt
                public final byte[] encrypt(byte[] bArr) {
                    return TTEncryptUtils.encrypt(bArr, bArr.length);
                }
            };
            this.LIZIZ = false;
            this.LJFF = false;
            this.LJJIFFI = new IDeviceInfoBridge() { // from class: X.0HPu
                @Override // com.bytedance.services.apm.api.IDeviceInfoBridge
                public final Enumeration<NetworkInterface> NetworkInterface_getNetworkInterfaces() {
                    if (!HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
                        Object[] objArr = new Object[0];
                        if (!HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
                            extraInfo.setHashTokenValue(-1930061030);
                            extraInfo.psm = 0;
                            Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
                            if (resultPreInvoke.isIntercept()) {
                                return (Enumeration) resultPreInvoke.getReturnValue();
                            }
                        }
                    }
                    return NetworkInterface.getNetworkInterfaces();
                }

                @Override // com.bytedance.services.apm.api.IDeviceInfoBridge
                public final int TelephonyManager_getNetworkType(Context context) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (telephonyManager != null) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType(telephonyManager);
                    }
                    return 0;
                }
            };
        }

        public ApmStartConfig build() {
            Preconditions.checkNotEmpty(this.LJIILIIL.optString("aid"), "aid");
            Preconditions.checkNotNull(this.LJIILJJIL, "dynamicParams");
            Preconditions.checkNotEmptySafely(this.LJIILIIL.optString(Constants.EXTRA_KEY_APP_VERSION), Constants.EXTRA_KEY_APP_VERSION);
            Preconditions.checkNotEmptySafely(this.LJIILIIL.optString("update_version_code"), "update_version_code");
            Preconditions.checkNotEmptySafely(this.LJIILIIL.optString("device_id"), "device_id");
            Preconditions.checkNotEmptySafely(this.LJIILIIL.optString("release_build"), "release_build");
            return new ApmStartConfig(this);
        }

        public Builder dynamicParams(IDynamicParams iDynamicParams) {
            this.LJIILJJIL = iDynamicParams;
            return this;
        }

        public Builder appVersion(String str) {
            LIZ(Constants.EXTRA_KEY_APP_VERSION, str);
            return this;
        }

        public Builder channel(String str) {
            LIZ("channel", str);
            return this;
        }

        public Builder deviceId(String str) {
            LIZ("device_id", str);
            return this;
        }

        public final void LIZIZ(JSONObject jSONObject) {
            try {
                JsonUtils.copyJson2(this.LJIILIIL, jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.con1.ApmStartConfig$Builder", "params", "org/json/JSONException", ProfileManager.VERSION);
            }
        }

        public Builder aid(int i) {
            try {
                this.LJIILIIL.put("aid", i);
                return this;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.con1.ApmStartConfig$Builder", "param", "org/json/JSONException", ProfileManager.VERSION);
                return this;
            }
        }

        public Builder widget(IWidget iWidget) {
            if (iWidget == null || (!ApmContext.isMainProcess() && iWidget.isOnlyMainProcess())) {
                return this;
            }
            this.LJIILLIIL.add(iWidget);
            return this;
        }

        public Builder(ApmStartConfig apmStartConfig) {
            this.LJII = true;
            this.LJIIJ = apmStartConfig.LIZ;
            this.LJIIJJI = apmStartConfig.LIZIZ;
            this.LJIIL = apmStartConfig.LIZJ;
            this.LIZIZ = apmStartConfig.LJFF;
            this.LIZJ = apmStartConfig.LJI;
            this.LIZLLL = apmStartConfig.LJII;
            this.LJI = apmStartConfig.LJIIJ;
            this.LJ = apmStartConfig.LJIIIIZZ;
            this.LJFF = apmStartConfig.LJIIIZ;
            this.LJIIIIZZ = apmStartConfig.LJ;
            this.LJIIIZ = apmStartConfig.LJIIJJI;
            this.LJIILIIL = apmStartConfig.LJIILIIL;
            this.LJIILJJIL = apmStartConfig.LJIILJJIL;
            this.LJIILLIIL = apmStartConfig.LJIIZILJ;
            this.LJIILL = apmStartConfig.LJIILLIIL;
            this.LJIJI = apmStartConfig.LJIJJ;
            this.LJIJJLI = apmStartConfig.LJIJJLI;
            this.LIZ = apmStartConfig.LJIIL;
            this.LJIJJ = apmStartConfig.LJIILL;
            this.LJJIFFI = apmStartConfig.LJJI;
        }

        public final void LIZ(String str, String str2) {
            try {
                this.LJIILIIL.put(str, str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.con1.ApmStartConfig$Builder", "param", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApmStartConfig{mSlardarConfigUrls=");
        sb.append(this.LIZ);
        sb.append(", mDefaultLogReportUrls=");
        sb.append(this.LIZIZ);
        sb.append(", mExceptionLogReportUrls=");
        sb.append(this.LIZJ);
        sb.append(", mMemoryReachTopListener=");
        sb.append((Object) null);
        sb.append(", mWithExceptionTrafficDetect=");
        sb.append(false);
        sb.append(", mEnableTrafficDetect=");
        sb.append(this.LIZLLL);
        sb.append(", mWithWebViewTrafficDetect=");
        sb.append(this.LJ);
        sb.append(", mWithBlockDetect=");
        sb.append(this.LJFF);
        sb.append(", mEnableBlockOnlySampled=");
        sb.append(this.LJI);
        sb.append(", mWithSeriousBlockDetect=");
        sb.append(this.LJII);
        sb.append(", mBlockThresholdMs=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mWithTemperatureDetect=");
        sb.append(this.LJIIIZ);
        sb.append(", mWithDiskSampleBeforeCollect=");
        sb.append(this.LJIIJ);
        sb.append(", mWithBatteryDetect=");
        sb.append(this.LJIIJJI);
        sb.append(", mForceUpdateSlardarSetting=");
        sb.append(false);
        sb.append(", mEnableMultiProcessRequestSetting=");
        sb.append(false);
        sb.append(", mNetMonitorWithDisconnected=");
        sb.append(this.LJIIL);
        sb.append(", mHeader=");
        sb.append(this.LJIILIIL);
        sb.append(", mDynamicParams=");
        sb.append(this.LJIILJJIL);
        sb.append(", mQueryParams=");
        sb.append(this.LJIILL);
        sb.append(", mHttpService=");
        sb.append(this.LJIILLIIL);
        sb.append(", mWidgets=");
        sb.append(this.LJIIZILJ);
        sb.append(", mDelayNetRequestSeconds=");
        sb.append(this.LJIJ);
        sb.append(", mApmStartListener=");
        sb.append(this.LJIJI);
        sb.append(", mApmLogListener=");
        sb.append(this.LJIJJ);
        sb.append(", mStorageCheckListener=");
        sb.append((Object) null);
        sb.append(", mExecutor=");
        sb.append((Object) null);
        sb.append(", mEncryptor=");
        sb.append(this.LJIJJLI);
        sb.append(", mAlogFilesDir='");
        sb.append(this.LJIL);
        sb.append('\'');
        sb.append(", mCallback=");
        sb.append((Object) null);
        sb.append(", mNtpTimeService=");
        sb.append((Object) null);
        sb.append(", provider=");
        sb.append(this.LJJ);
        sb.append(", mDeviceInfoBridge=");
        sb.append(this.LJJI);
        sb.append(", mInterceptor=");
        sb.append((Object) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ApmStartConfig(Builder builder) {
        this.LJIILIIL = builder.LJIILIIL;
        this.LJIILJJIL = builder.LJIILJJIL;
        this.LIZ = builder.LJIIJ;
        this.LJIILLIIL = builder.LJIILL;
        this.LIZLLL = builder.LJII;
        this.LJFF = builder.LIZIZ;
        this.LJI = builder.LIZJ;
        this.LJII = builder.LIZLLL;
        this.LJIIIIZZ = builder.LJ;
        this.LJIIJJI = builder.LJIIIZ;
        this.LJIIZILJ = builder.LJIILLIIL;
        this.LIZIZ = builder.LJIIJJI;
        this.LIZJ = builder.LJIIL;
        this.LJIJ = builder.LJIIZILJ;
        this.LJIIIZ = builder.LJFF;
        this.LJIIJ = builder.LJI;
        this.LJ = builder.LJIIIIZZ;
        this.LJIJJ = builder.LJIJI;
        this.LJIJI = builder.LJIJ;
        this.LJIJJLI = builder.LJIJJLI;
        this.LJIIL = builder.LIZ;
        this.LJIL = builder.LJJI;
        this.LJIILL = builder.LJIJJ;
        this.LJJ = builder.LJJ;
        this.LJJI = builder.LJJIFFI;
        InterfaceC1284300jPt interfaceC1284300jPt = builder.LJIL;
        C1285410jRg.LIZJ = interfaceC1284300jPt;
        if (interfaceC1284300jPt != null) {
            C1285410jRg.LIZ = true;
        }
    }
}
