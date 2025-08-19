package com.ss.android.socialbase.downloader.downloader;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadTTNetException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class NetworkFailoverStrategy {
    public String mDownloadHost;
    public Set<Integer> mIsolationErrorCodeSet = new HashSet();
    public int mIsolationCount = 0;
    public int mIsolationHttpProtoType = 0;
    public Set<Integer> mTimeoutErrorCodeSet = new HashSet();
    public List<Long> mConnectTimeoutList = new ArrayList();
    public List<Long> mIoTimeoutList = new ArrayList();
    public Set<Integer> mIpChangeErrorCodeSet = new HashSet();
    public int mIpChangeCountLimit = 0;
    public List<String> mBackHostList = new ArrayList();
    public Set<Integer> mBackHostErrorCodeSet = new HashSet();
    public int mBackHostCountLimit = 0;
    public List<FailoverStrategy> mFailoverStrategyList = new ArrayList();
    public int mDownloadId = 0;

    public interface FailoverStrategy {
        boolean handleError(BaseException baseException);

        void handleHeader(List<HttpHeader> list);

        boolean isFailoverOnly();
    }

    public class BackHostStrategyImpl implements FailoverStrategy {
        public boolean mBackHostEnable;
        public int mCurrentBackHostCount = -1;
        public boolean mHandleCurrentBackHostHeader;

        @Override // com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.FailoverStrategy
        public boolean isFailoverOnly() {
            return true;
        }

        @Override // com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.FailoverStrategy
        public void handleHeader(List<HttpHeader> list) {
            handleBackHostHeader(list);
        }

        @Override // com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.FailoverStrategy
        public boolean handleError(BaseException baseException) {
            boolean zHandleBackHostError = handleBackHostError(baseException);
            this.mHandleCurrentBackHostHeader = zHandleBackHostError;
            return zHandleBackHostError;
        }

        public BackHostStrategyImpl() {
            if (NetworkFailoverStrategy.this.mBackHostCountLimit > 0 && !NetworkFailoverStrategy.this.mBackHostList.isEmpty()) {
                this.mBackHostEnable = true;
            }
        }

        private void handleBackHostHeader(List<HttpHeader> list) {
            int i;
            if (this.mBackHostEnable && this.mHandleCurrentBackHostHeader && (i = this.mCurrentBackHostCount) >= 0) {
                NetworkFailoverStrategy networkFailoverStrategy = NetworkFailoverStrategy.this;
                if (i < networkFailoverStrategy.mBackHostCountLimit) {
                    this.mHandleCurrentBackHostHeader = false;
                    List<String> list2 = networkFailoverStrategy.mBackHostList;
                    String str = list2.get(i % list2.size());
                    if (Logger.debug()) {
                        int i2 = NetworkFailoverStrategy.this.mDownloadId;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Add BackHost Header: ");
                        sb.append(str);
                        Logger.taskDebug("NetworkFailoverStrategy", i2, "handleBackHostHeader", StringBuilderCache.release(sb));
                    }
                    list.add(new HttpHeader("extra_ttnet_back_host", str));
                }
            }
        }

        private boolean handleBackHostError(BaseException baseException) {
            boolean z;
            if (this.mBackHostEnable) {
                int i = this.mCurrentBackHostCount;
                NetworkFailoverStrategy networkFailoverStrategy = NetworkFailoverStrategy.this;
                if (i < networkFailoverStrategy.mBackHostCountLimit) {
                    if (!networkFailoverStrategy.mBackHostErrorCodeSet.isEmpty() && !NetworkFailoverStrategy.this.mBackHostErrorCodeSet.contains(Integer.valueOf(baseException.getErrorCode()))) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        int i2 = this.mCurrentBackHostCount + 1;
                        this.mCurrentBackHostCount = i2;
                        if (i2 != NetworkFailoverStrategy.this.mBackHostCountLimit) {
                            return true;
                        }
                        if (Logger.debug()) {
                            int i3 = NetworkFailoverStrategy.this.mDownloadId;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("BackHostCountLimit");
                            sb.append(NetworkFailoverStrategy.this.mBackHostCountLimit);
                            sb.append(" currentBackHostCount:");
                            sb.append(this.mCurrentBackHostCount);
                            sb.append(" errorCode:");
                            sb.append(baseException.getErrorCode());
                            Logger.taskDebug("NetworkFailoverStrategy", i3, "handleBackHostError", StringBuilderCache.release(sb));
                        }
                        return false;
                    }
                    if (Logger.debug()) {
                        int i4 = NetworkFailoverStrategy.this.mDownloadId;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("IsMatch");
                        sb2.append(z);
                        sb2.append(" BackHostCountLimit:");
                        sb2.append(NetworkFailoverStrategy.this.mBackHostCountLimit);
                        sb2.append(" errorCode:");
                        sb2.append(baseException.getErrorCode());
                        Logger.taskDebug("NetworkFailoverStrategy", i4, "handleBackHostError", StringBuilderCache.release(sb2));
                    }
                }
            }
            return false;
        }
    }

    public class DefaultIpChangeStrategyImpl implements FailoverStrategy {
        public boolean mHandleCurrentIpChangeHeader;
        public boolean mIpChangeEnable;
        public int mCurrentIpChangeCount = -1;
        public Set<String> mIpChangeErrorIps = new HashSet();

        @Override // com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.FailoverStrategy
        public boolean isFailoverOnly() {
            return true;
        }

        @Override // com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.FailoverStrategy
        public void handleHeader(List<HttpHeader> list) {
            handleIpChangeHeader(list);
        }

        @Override // com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.FailoverStrategy
        public boolean handleError(BaseException baseException) {
            boolean zHandleIpChangeError = handleIpChangeError(baseException);
            this.mHandleCurrentIpChangeHeader = zHandleIpChangeError;
            return zHandleIpChangeError;
        }

        public DefaultIpChangeStrategyImpl() {
            if (NetworkFailoverStrategy.this.mIpChangeCountLimit > 0 && !NetworkFailoverStrategy.this.mIpChangeErrorCodeSet.isEmpty()) {
                this.mIpChangeEnable = true;
            }
        }

        private void handleIpChangeHeader(List<HttpHeader> list) {
            int i;
            if (this.mIpChangeEnable && this.mHandleCurrentIpChangeHeader && (i = this.mCurrentIpChangeCount) >= 0 && i < NetworkFailoverStrategy.this.mIpChangeCountLimit) {
                this.mHandleCurrentIpChangeHeader = false;
                StringBuilder sb = new StringBuilder();
                Iterator<String> it = this.mIpChangeErrorIps.iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                if (Logger.debug()) {
                    int i2 = NetworkFailoverStrategy.this.mDownloadId;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Add extra_ttnet_change_ip:");
                    sb2.append(sb.toString());
                    Logger.taskDebug("NetworkFailoverStrategy", i2, "handleIpChangeHeader", StringBuilderCache.release(sb2));
                }
                list.add(new HttpHeader("extra_ttnet_change_ip", sb.toString()));
            }
        }

        private boolean handleIpChangeError(BaseException baseException) {
            if (this.mIpChangeEnable && (baseException instanceof DownloadTTNetException)) {
                int i = this.mCurrentIpChangeCount;
                NetworkFailoverStrategy networkFailoverStrategy = NetworkFailoverStrategy.this;
                if (i >= networkFailoverStrategy.mIpChangeCountLimit || !networkFailoverStrategy.mIpChangeErrorCodeSet.contains(Integer.valueOf(baseException.getErrorCode()))) {
                    return false;
                }
                String remoteIp = ((DownloadTTNetException) baseException).getRemoteIp();
                int i2 = this.mCurrentIpChangeCount;
                int i3 = NetworkFailoverStrategy.this.mIpChangeCountLimit;
                if (i2 < i3) {
                    int i4 = i2 + 1;
                    this.mCurrentIpChangeCount = i4;
                    if (i4 == i3) {
                        if (Logger.debug()) {
                            int i5 = NetworkFailoverStrategy.this.mDownloadId;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("CurrentIpChangeCount:");
                            sb.append(this.mCurrentIpChangeCount);
                            sb.append(" mIpChangeCountLimit:");
                            sb.append(NetworkFailoverStrategy.this.mIpChangeCountLimit);
                            Logger.taskDebug("NetworkFailoverStrategy", i5, "handleIpChangeError", StringBuilderCache.release(sb));
                        }
                        return false;
                    }
                    if (!TextUtils.isEmpty(remoteIp)) {
                        this.mIpChangeErrorIps.add(remoteIp);
                        return true;
                    }
                    this.mIpChangeErrorIps.add("0.0.0.0");
                    return true;
                }
                if (Logger.debug()) {
                    int i6 = NetworkFailoverStrategy.this.mDownloadId;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" RemoteIp:");
                    sb2.append(remoteIp);
                    sb2.append(" currentIpChangeCount:");
                    sb2.append(this.mCurrentIpChangeCount);
                    sb2.append(" errorCode:");
                    sb2.append(baseException.getErrorCode());
                    sb2.append(" mIpChangeErrorIps:");
                    sb2.append(this.mIpChangeErrorIps.toString());
                    Logger.taskDebug("NetworkFailoverStrategy", i6, "handleIpChangeError", StringBuilderCache.release(sb2));
                }
            }
            return false;
        }
    }

    public class TimeoutStrategyImpl implements FailoverStrategy {
        public boolean mTimeoutEnable;
        public int mTimeoutIndex = -1;

        @Override // com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.FailoverStrategy
        public boolean isFailoverOnly() {
            return false;
        }

        @Override // com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.FailoverStrategy
        public void handleHeader(List<HttpHeader> list) {
            handleTimeoutHeader(list);
        }

        @Override // com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.FailoverStrategy
        public boolean handleError(BaseException baseException) {
            return handleTimeoutError(baseException);
        }

        public TimeoutStrategyImpl() {
            if (!NetworkFailoverStrategy.this.mTimeoutErrorCodeSet.isEmpty()) {
                if (!NetworkFailoverStrategy.this.mIoTimeoutList.isEmpty() || !NetworkFailoverStrategy.this.mConnectTimeoutList.isEmpty()) {
                    this.mTimeoutEnable = true;
                }
            }
        }

        private boolean handleTimeoutError(BaseException baseException) {
            if (!this.mTimeoutEnable) {
                return false;
            }
            boolean zContains = NetworkFailoverStrategy.this.mTimeoutErrorCodeSet.contains(Integer.valueOf(baseException.getErrorCode()));
            if (zContains) {
                this.mTimeoutIndex++;
                return true;
            }
            if (Logger.debug()) {
                int i = NetworkFailoverStrategy.this.mDownloadId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IsMatch:");
                sb.append(zContains);
                sb.append(" ttnetTimeoutIndex:");
                sb.append(this.mTimeoutIndex);
                sb.append(" errorCode:");
                sb.append(baseException.getErrorCode());
                Logger.taskDebug("NetworkFailoverStrategy", i, "handleTimeoutError", StringBuilderCache.release(sb));
            }
            return false;
        }

        private void handleTimeoutHeader(List<HttpHeader> list) {
            int size;
            int size2;
            if (this.mTimeoutEnable && this.mTimeoutIndex >= 0) {
                if (!NetworkFailoverStrategy.this.mConnectTimeoutList.isEmpty()) {
                    if (this.mTimeoutIndex < NetworkFailoverStrategy.this.mConnectTimeoutList.size()) {
                        size2 = this.mTimeoutIndex;
                    } else {
                        size2 = NetworkFailoverStrategy.this.mConnectTimeoutList.size() - 1;
                    }
                    String strValueOf = String.valueOf(NetworkFailoverStrategy.this.mConnectTimeoutList.get(size2));
                    if (Logger.debug()) {
                        int i = NetworkFailoverStrategy.this.mDownloadId;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Add ConnectTimeout:");
                        sb.append(strValueOf);
                        Logger.taskDebug("NetworkFailoverStrategy", i, "handleTimeoutHeader", StringBuilderCache.release(sb));
                    }
                    list.add(new HttpHeader("extra_ttnet_connect_timeout", strValueOf));
                }
                if (!NetworkFailoverStrategy.this.mIoTimeoutList.isEmpty()) {
                    if (this.mTimeoutIndex < NetworkFailoverStrategy.this.mIoTimeoutList.size()) {
                        size = this.mTimeoutIndex;
                    } else {
                        size = NetworkFailoverStrategy.this.mIoTimeoutList.size() - 1;
                    }
                    String strValueOf2 = String.valueOf(NetworkFailoverStrategy.this.mIoTimeoutList.get(size));
                    if (Logger.debug()) {
                        int i2 = NetworkFailoverStrategy.this.mDownloadId;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Add IoTimeout:");
                        sb2.append(strValueOf2);
                        Logger.taskDebug("NetworkFailoverStrategy", i2, "handleTimeoutHeader", StringBuilderCache.release(sb2));
                    }
                    list.add(new HttpHeader("extra_ttnet_io_timeout", strValueOf2));
                }
            }
        }
    }

    public class IsolationIpChangeStrategyImpl extends DefaultIpChangeStrategyImpl {
        public boolean mHandleCurrentIsolationHeader;
        public boolean mIsolationEnable;
        public int mIsolationIndex;

        @Override // com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.DefaultIpChangeStrategyImpl, com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.FailoverStrategy
        public boolean handleError(BaseException baseException) {
            boolean zHandleIsolationError = handleIsolationError(baseException);
            this.mHandleCurrentIsolationHeader = zHandleIsolationError;
            if (zHandleIsolationError) {
                super.handleError(baseException);
            }
            return this.mHandleCurrentIsolationHeader;
        }

        @Override // com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.DefaultIpChangeStrategyImpl, com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy.FailoverStrategy
        public void handleHeader(List<HttpHeader> list) {
            if (handleIsolationHeader(list)) {
                super.handleHeader(list);
            }
        }

        public IsolationIpChangeStrategyImpl() {
            super();
            this.mIsolationIndex = -1;
            if (NetworkFailoverStrategy.this.mIsolationCount > 0 && !NetworkFailoverStrategy.this.mIsolationErrorCodeSet.isEmpty()) {
                this.mIsolationEnable = true;
            }
        }

        private boolean handleIsolationHeader(List<HttpHeader> list) {
            int i;
            if (!this.mIsolationEnable || !this.mHandleCurrentIsolationHeader || (i = this.mIsolationIndex) < 0 || i >= NetworkFailoverStrategy.this.mIsolationCount) {
                return false;
            }
            this.mHandleCurrentIsolationHeader = false;
            if (Logger.debug()) {
                Logger.taskDebug("NetworkFailoverStrategy", NetworkFailoverStrategy.this.mDownloadId, "handleIsolationHeader", "Add handleIsolationHeader: https://dl");
            }
            list.add(new HttpHeader("x-ttnet-isolation-info", "https://dl"));
            if (NetworkFailoverStrategy.this.mIsolationHttpProtoType > 0) {
                if (Logger.debug()) {
                    int i2 = NetworkFailoverStrategy.this.mDownloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Add x-ttnet-http-proto-type: ");
                    sb.append(NetworkFailoverStrategy.this.mIsolationHttpProtoType);
                    Logger.taskDebug("NetworkFailoverStrategy", i2, "handleIsolationHeader", StringBuilderCache.release(sb));
                }
                DownloadHelper.removeHeaderKey(list, "x-ttnet-http-proto-type");
                list.add(new HttpHeader("x-ttnet-http-proto-type", String.valueOf(NetworkFailoverStrategy.this.mIsolationHttpProtoType)));
                return true;
            }
            return true;
        }

        private boolean handleIsolationError(BaseException baseException) {
            if (this.mIsolationEnable) {
                int i = this.mIsolationIndex;
                NetworkFailoverStrategy networkFailoverStrategy = NetworkFailoverStrategy.this;
                if (i < networkFailoverStrategy.mIsolationCount) {
                    boolean zContains = networkFailoverStrategy.mIsolationErrorCodeSet.contains(Integer.valueOf(baseException.getErrorCode()));
                    if (zContains) {
                        int i2 = this.mIsolationIndex + 1;
                        this.mIsolationIndex = i2;
                        if (i2 != NetworkFailoverStrategy.this.mIsolationCount) {
                            return true;
                        }
                        if (Logger.debug()) {
                            int i3 = NetworkFailoverStrategy.this.mDownloadId;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("IsolationCount");
                            sb.append(NetworkFailoverStrategy.this.mIsolationCount);
                            sb.append(" ttnetIsolationIndex:");
                            sb.append(this.mIsolationIndex);
                            sb.append(" errorCode:");
                            sb.append(baseException.getErrorCode());
                            Logger.taskDebug("NetworkFailoverStrategy", i3, "handleIsolationError", StringBuilderCache.release(sb));
                        }
                        return false;
                    }
                    if (Logger.debug()) {
                        int i4 = NetworkFailoverStrategy.this.mDownloadId;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("IsMatch");
                        sb2.append(zContains);
                        sb2.append(" ttnetIsolationIndex:");
                        sb2.append(this.mIsolationIndex);
                        sb2.append(" errorCode:");
                        sb2.append(baseException.getErrorCode());
                        Logger.taskDebug("NetworkFailoverStrategy", i4, "handleIsolationError", StringBuilderCache.release(sb2));
                    }
                }
            }
            return false;
        }
    }

    public void handleHeader(List<HttpHeader> list) {
        if (list == null) {
            return;
        }
        Iterator<FailoverStrategy> it = this.mFailoverStrategyList.iterator();
        while (it.hasNext()) {
            it.next().handleHeader(list);
        }
    }

    public void handleError(BaseException baseException) {
        if (baseException == null) {
            return;
        }
        for (FailoverStrategy failoverStrategy : this.mFailoverStrategyList) {
            boolean zHandleError = failoverStrategy.handleError(baseException);
            if (failoverStrategy.isFailoverOnly() && zHandleError) {
                return;
            }
        }
    }

    private void initInternal(DownloadInfo downloadInfo) {
        JSONObject jSONObjectOptJSONObject;
        String[] strArrSplit;
        if (downloadInfo != null) {
            this.mDownloadId = downloadInfo.getId();
            this.mDownloadHost = new URL(downloadInfo.getUrl()).getHost();
            jSONObjectOptJSONObject = DownloadSetting.obtain(this.mDownloadId).optJSONObject("network_failover_strategy");
        } else {
            jSONObjectOptJSONObject = DownloadSetting.obtainGlobal().optJSONObject("network_failover_strategy");
        }
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("ttnet_back_host_count_limit");
        if (iOptInt > 0) {
            this.mBackHostCountLimit = iOptInt;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ttnet_back_host");
        if (!TextUtils.isEmpty(this.mDownloadHost) && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            int i = 0;
            while (true) {
                if (i >= jSONArrayOptJSONArray.length()) {
                    break;
                }
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString) && (strArrSplit = strOptString.split(Constants.COLON_SEPARATOR)) != null && strArrSplit.length == 2 && this.mDownloadHost.equals(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                    String[] strArrSplit2 = strArrSplit[1].split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit2 != null && strArrSplit2.length > 0) {
                        for (String str : strArrSplit2) {
                            if (!TextUtils.isEmpty(str)) {
                                this.mBackHostList.add(str);
                            }
                        }
                    }
                } else {
                    i++;
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("ttnet_back_host_error_code");
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                int iOptInt2 = jSONArrayOptJSONArray2.optInt(i2);
                if (iOptInt2 > 0) {
                    this.mBackHostErrorCodeSet.add(Integer.valueOf(iOptInt2));
                }
            }
        }
        int iOptInt3 = jSONObjectOptJSONObject.optInt("ttnet_isolation_count");
        if (iOptInt3 > 0) {
            this.mIsolationCount = iOptInt3;
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("ttnet_isolation_error_code");
        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                int iOptInt4 = jSONArrayOptJSONArray3.optInt(i3);
                if (iOptInt4 > 0) {
                    this.mIsolationErrorCodeSet.add(Integer.valueOf(iOptInt4));
                }
            }
        }
        int iOptInt5 = jSONObjectOptJSONObject.optInt("ttnet_isolation_http_proto_type");
        if (1 == iOptInt5 || 2 == iOptInt5 || 3 == iOptInt5) {
            this.mIsolationHttpProtoType = iOptInt5;
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("ttnet_timeout_error_code");
        if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                int iOptInt6 = jSONArrayOptJSONArray4.optInt(i4);
                if (iOptInt6 > 0) {
                    this.mTimeoutErrorCodeSet.add(Integer.valueOf(iOptInt6));
                }
            }
        }
        JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject.optJSONArray("ttnet_timeout_connect");
        if (jSONArrayOptJSONArray5 != null && jSONArrayOptJSONArray5.length() > 0) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray5.length(); i5++) {
                long jOptLong = jSONArrayOptJSONArray5.optLong(i5);
                if (jOptLong > 0) {
                    this.mConnectTimeoutList.add(Long.valueOf(jOptLong));
                }
            }
        }
        JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject.optJSONArray("ttnet_timeout_io");
        if (jSONArrayOptJSONArray6 != null && jSONArrayOptJSONArray6.length() > 0) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray6.length(); i6++) {
                long jOptLong2 = jSONArrayOptJSONArray6.optLong(i6);
                if (jOptLong2 > 0) {
                    this.mIoTimeoutList.add(Long.valueOf(jOptLong2));
                }
            }
        }
        JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject.optJSONArray("ttnet_ip_change_error_code");
        if (jSONArrayOptJSONArray7 != null && jSONArrayOptJSONArray7.length() > 0) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray7.length(); i7++) {
                int iOptInt7 = jSONArrayOptJSONArray7.optInt(i7);
                if (iOptInt7 > 0) {
                    this.mIpChangeErrorCodeSet.add(Integer.valueOf(iOptInt7));
                }
            }
        }
        int iOptInt8 = jSONObjectOptJSONObject.optInt("ttnet_ip_change_count_limit");
        if (iOptInt8 > 0) {
            this.mIpChangeCountLimit = iOptInt8;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public NetworkFailoverStrategy(DownloadInfo downloadInfo) {
        try {
            initInternal(downloadInfo);
            if (Logger.debugScene(downloadInfo)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Init ttnetIsolationCount:");
                sb.append(this.mIsolationCount);
                sb.append(" mIsolationErrorCodeSet:");
                sb.append(this.mIsolationErrorCodeSet.toString());
                sb.append(" mIsolationHttpProtoType:");
                sb.append(this.mIsolationHttpProtoType);
                sb.append(" ttnetTimeoutErrorCodes:");
                sb.append(this.mTimeoutErrorCodeSet.toString());
                sb.append(" ttnetConnectTimeout:");
                sb.append(this.mConnectTimeoutList.toString());
                sb.append(" ttnetIoTimeout:");
                sb.append(this.mIoTimeoutList.toString());
                sb.append(" ipChangeCountLimit:");
                sb.append(this.mIpChangeCountLimit);
                sb.append(" ipChangeErrorCodeSet:");
                sb.append(this.mIpChangeErrorCodeSet);
                sb.append(" host:");
                sb.append(this.mDownloadHost);
                sb.append(" backHostList:");
                sb.append(this.mBackHostList.toString());
                sb.append(" backHostCountLimit:");
                sb.append(this.mBackHostCountLimit);
                sb.append(" backHostErrorCodeSet:");
                sb.append(this.mBackHostErrorCodeSet);
                Logger.taskDebug("NetworkFailoverStrategy", downloadInfo, "NetworkFailoverStrategy", StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.NetworkFailoverStrategy", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                int i = this.mDownloadId;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Init Error");
                sb2.append(th.toString());
                Logger.taskError("NetworkFailoverStrategy", i, "NetworkFailoverStrategy", StringBuilderCache.release(sb2));
                if (Logger.debugScene(downloadInfo)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Init ttnetIsolationCount:");
                    sb3.append(this.mIsolationCount);
                    sb3.append(" mIsolationErrorCodeSet:");
                    sb3.append(this.mIsolationErrorCodeSet.toString());
                    sb3.append(" mIsolationHttpProtoType:");
                    sb3.append(this.mIsolationHttpProtoType);
                    sb3.append(" ttnetTimeoutErrorCodes:");
                    sb3.append(this.mTimeoutErrorCodeSet.toString());
                    sb3.append(" ttnetConnectTimeout:");
                    sb3.append(this.mConnectTimeoutList.toString());
                    sb3.append(" ttnetIoTimeout:");
                    sb3.append(this.mIoTimeoutList.toString());
                    sb3.append(" ipChangeCountLimit:");
                    sb3.append(this.mIpChangeCountLimit);
                    sb3.append(" ipChangeErrorCodeSet:");
                    sb3.append(this.mIpChangeErrorCodeSet);
                    sb3.append(" host:");
                    sb3.append(this.mDownloadHost);
                    sb3.append(" backHostList:");
                    sb3.append(this.mBackHostList.toString());
                    sb3.append(" backHostCountLimit:");
                    sb3.append(this.mBackHostCountLimit);
                    sb3.append(" backHostErrorCodeSet:");
                    sb3.append(this.mBackHostErrorCodeSet);
                    Logger.taskDebug("NetworkFailoverStrategy", downloadInfo, "NetworkFailoverStrategy", StringBuilderCache.release(sb3));
                }
            } catch (Throwable th2) {
                if (Logger.debugScene(downloadInfo)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Init ttnetIsolationCount:");
                    sb4.append(this.mIsolationCount);
                    sb4.append(" mIsolationErrorCodeSet:");
                    sb4.append(this.mIsolationErrorCodeSet.toString());
                    sb4.append(" mIsolationHttpProtoType:");
                    sb4.append(this.mIsolationHttpProtoType);
                    sb4.append(" ttnetTimeoutErrorCodes:");
                    sb4.append(this.mTimeoutErrorCodeSet.toString());
                    sb4.append(" ttnetConnectTimeout:");
                    sb4.append(this.mConnectTimeoutList.toString());
                    sb4.append(" ttnetIoTimeout:");
                    sb4.append(this.mIoTimeoutList.toString());
                    sb4.append(" ipChangeCountLimit:");
                    sb4.append(this.mIpChangeCountLimit);
                    sb4.append(" ipChangeErrorCodeSet:");
                    sb4.append(this.mIpChangeErrorCodeSet);
                    sb4.append(" host:");
                    sb4.append(this.mDownloadHost);
                    sb4.append(" backHostList:");
                    sb4.append(this.mBackHostList.toString());
                    sb4.append(" backHostCountLimit:");
                    sb4.append(this.mBackHostCountLimit);
                    sb4.append(" backHostErrorCodeSet:");
                    sb4.append(this.mBackHostErrorCodeSet);
                    Logger.taskDebug("NetworkFailoverStrategy", downloadInfo, "NetworkFailoverStrategy", StringBuilderCache.release(sb4));
                }
                throw th2;
            }
        }
        this.mFailoverStrategyList.add(new TimeoutStrategyImpl());
        this.mFailoverStrategyList.add(new DefaultIpChangeStrategyImpl());
        this.mFailoverStrategyList.add(new IsolationIpChangeStrategyImpl());
        this.mFailoverStrategyList.add(new BackHostStrategyImpl());
        this.mFailoverStrategyList.add(new TimeoutStrategyImpl());
    }
}
