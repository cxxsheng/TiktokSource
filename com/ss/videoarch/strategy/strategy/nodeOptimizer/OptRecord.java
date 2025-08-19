package com.ss.videoarch.strategy.strategy.nodeOptimizer;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.xiaomi.mipush.sdk.Constants;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class OptRecord {
    public static String ipv6Addr = "(^((([0-9A-Fa-f]{1,4}:){7}(([0-9A-Fa-f]{1,4}){1}|:))|(([0-9A-Fa-f]{1,4}:){6}((:[0-9A-Fa-f]{1,4}){1}|((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){5}((:[0-9A-Fa-f]{1,4}){1,2}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){4}((:[0-9A-Fa-f]{1,4}){1,3}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){3}((:[0-9A-Fa-f]{1,4}){1,4}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){2}((:[0-9A-Fa-f]{1,4}){1,5}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(([0-9A-Fa-f]{1,4}:){1}((:[0-9A-Fa-f]{1,4}){1,6}|:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:))|(:((:[0-9A-Fa-f]{1,4}){1,7}|(:[fF]{4}){0,1}:((22[0-3]|2[0-1][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})([.](25[0-5]|2[0-4][0-9]|[0-1][0-9][0-9]|([0-9]){1,2})){3})|:)))$)";
    public final String host;
    public int parseType;
    public List<String> httpDnsResult = new ArrayList();
    public List<String> localDnsResult = new ArrayList();
    public List<String> remoteLocalDnsResult = new ArrayList();
    public Map<Integer, List<String>> httpDnsResultMap = new HashMap();
    public Map<Integer, List<String>> localDnsResultMap = new HashMap();
    public Map<Integer, List<String>> remoteLocalDnsResultMap = new HashMap();
    public List<String> blackIPList = new ArrayList();
    public ReentrantLock mLock = new ReentrantLock();
    public final List<String> toPingIps = new ArrayList(10);
    public final List<String> nativeSortedIps = new ArrayList();
    public String evaluatorSymbol = null;
    public int hasLocalDNSResult = -1;
    public int mIpMode = 2;

    public List<String> getLocalDnsResult() {
        return this.localDnsResult;
    }

    public List<String> getToPingIps() {
        return Collections.unmodifiableList(this.toPingIps);
    }

    public List<String> getAllResolveResults() {
        this.mLock.lock();
        ArrayList arrayList = new ArrayList();
        List<String> list = this.httpDnsResult;
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(this.httpDnsResult);
        }
        List<String> list2 = this.remoteLocalDnsResult;
        if (list2 != null && !list2.isEmpty()) {
            arrayList.addAll(this.remoteLocalDnsResult);
        }
        List<String> list3 = this.localDnsResult;
        if (list3 != null && !list3.isEmpty()) {
            arrayList.addAll(this.localDnsResult);
        }
        this.mLock.unlock();
        return arrayList;
    }

    public List<String> getAllIPList() {
        ArrayList arrayList = new ArrayList();
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableUseNewOptRecordStruct == 1) {
            int i = DnsOptimizer.inst().mCurrentNetworkType;
            List<String> currentNetworkIpList = getCurrentNetworkIpList(i, 1);
            List<String> currentNetworkIpList2 = getCurrentNetworkIpList(i, 2);
            List<String> currentNetworkIpList3 = getCurrentNetworkIpList(i, 3);
            if (currentNetworkIpList != null && !currentNetworkIpList.isEmpty()) {
                arrayList.addAll(currentNetworkIpList);
            }
            if (currentNetworkIpList2 != null && !currentNetworkIpList2.isEmpty()) {
                arrayList.addAll(currentNetworkIpList2);
            }
            if (currentNetworkIpList3 != null && !currentNetworkIpList3.isEmpty()) {
                arrayList.addAll(currentNetworkIpList3);
            }
            return arrayList;
        }
        return getAllResolveResults();
    }

    public JSONArray getRemoteResults() {
        this.mLock.lock();
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.httpDnsResult;
        if (list != null && this.remoteLocalDnsResult != null) {
            if (!list.isEmpty()) {
                for (int i = 0; i < this.httpDnsResult.size(); i++) {
                    jSONArray.put(this.httpDnsResult.get(i));
                }
            }
            if (!this.remoteLocalDnsResult.isEmpty()) {
                for (int i2 = 0; i2 < this.remoteLocalDnsResult.size(); i2++) {
                    jSONArray.put(this.remoteLocalDnsResult.get(i2));
                }
            }
        }
        this.mLock.unlock();
        return jSONArray;
    }

    private boolean extractPingIps() {
        this.toPingIps.clear();
        List<String> list = this.httpDnsResult;
        if (list == null || this.localDnsResult == null) {
            return false;
        }
        if (list.size() > 5) {
            this.toPingIps.addAll(this.httpDnsResult.subList(0, 5));
        } else {
            this.toPingIps.addAll(this.httpDnsResult);
        }
        ArrayList arrayList = new ArrayList(this.localDnsResult);
        arrayList.removeAll(this.httpDnsResult);
        int size = 10 - this.toPingIps.size();
        if (arrayList.size() >= size) {
            this.toPingIps.addAll(arrayList.subList(0, size));
            return true;
        }
        this.toPingIps.addAll(arrayList);
        int size2 = 10 - this.toPingIps.size();
        if (this.httpDnsResult.size() - 5 > size2) {
            this.toPingIps.addAll(this.httpDnsResult.subList(5, size2 + 5));
            return true;
        }
        if (this.httpDnsResult.size() - 5 <= 0) {
            return true;
        }
        List<String> list2 = this.toPingIps;
        List<String> list3 = this.httpDnsResult;
        list2.addAll(list3.subList(5, list3.size()));
        return true;
    }

    public void setParseType(int i) {
        this.parseType = i;
    }

    public void setSymbol(String str) {
        this.evaluatorSymbol = str;
    }

    public boolean setHttpDnsResult(List<String> list) {
        this.mLock.lock();
        this.httpDnsResult = list;
        this.mLock.unlock();
        return true;
    }

    public boolean setRemoteLocalDnsResult(List<String> list) {
        this.mLock.lock();
        this.remoteLocalDnsResult = list;
        this.mLock.unlock();
        return true;
    }

    public void updateBlackIPList(String str) {
        this.mLock.lock();
        this.blackIPList.add(str);
        this.mLock.unlock();
    }

    public boolean setLocalDnsResult(List<String> list) {
        this.mLock.lock();
        this.localDnsResult = list;
        if (list != null && !list.isEmpty()) {
            this.hasLocalDNSResult = 1;
        } else {
            this.hasLocalDNSResult = 0;
        }
        this.mLock.unlock();
        return true;
    }

    public JSONArray newGetRemoteResults(int i) {
        this.mLock.lock();
        JSONArray jSONArray = new JSONArray();
        List<String> currentNetworkIpList = getCurrentNetworkIpList(i, 1);
        List<String> currentNetworkIpList2 = getCurrentNetworkIpList(i, 2);
        if (currentNetworkIpList != null && !currentNetworkIpList.isEmpty()) {
            for (int i2 = 0; i2 < currentNetworkIpList.size(); i2++) {
                jSONArray.put(currentNetworkIpList.get(i2));
            }
        }
        if (currentNetworkIpList2 != null && !currentNetworkIpList2.isEmpty()) {
            for (int i3 = 0; i3 < currentNetworkIpList2.size(); i3++) {
                jSONArray.put(currentNetworkIpList2.get(i3));
            }
        }
        this.mLock.unlock();
        return jSONArray;
    }

    public JSONObject getEvaluatorSymbol(String str) {
        this.mLock.lock();
        JSONObject jSONObject = new JSONObject();
        List<String> list = this.localDnsResult;
        if (list != null && list.size() != 0) {
            try {
                jSONObject.put("local_dns", new JSONArray((Collection) this.localDnsResult));
                if (this.localDnsResult.contains(str)) {
                    jSONObject.put(str, "local_dns");
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.OptRecord", "getEvaluatorSymbol", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        List<String> list2 = this.remoteLocalDnsResult;
        if (list2 != null && list2.size() != 0) {
            try {
                jSONObject.put("remote_local_dns", new JSONArray((Collection) this.remoteLocalDnsResult));
                if (this.remoteLocalDnsResult.contains(str)) {
                    jSONObject.put(str, "remote_local_dns");
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.vid8.str.str.nodeOptimizer.OptRecord", "getEvaluatorSymbol", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        List<String> list3 = this.httpDnsResult;
        if (list3 != null && list3.size() != 0) {
            try {
                jSONObject.put("http_dns", new JSONArray((Collection) this.httpDnsResult));
                if (this.httpDnsResult.contains(str)) {
                    jSONObject.put(str, "http_dns");
                }
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.vid8.str.str.nodeOptimizer.OptRecord", "getEvaluatorSymbol", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        this.mLock.unlock();
        return jSONObject;
    }

    public static boolean isValidIpv4Addr(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (z) {
            return str.contains(".");
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.([01]?\\d\\d?|2[0-4]\\d|25[0-5])$").matcher(Normalizer.normalize(str, Normalizer.Form.NFKC)).matches();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.OptRecord", "isValidIpv4Addr", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isValidIpv6Addr(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (z) {
            return str.contains(Constants.COLON_SEPARATOR);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(ipv6Addr).matcher(Normalizer.normalize(str, Normalizer.Form.NFKC)).matches();
    }

    public List<String> getIpListByKey(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        this.mLock.lock();
        List<String> list = this.httpDnsResult;
        List<String> list2 = this.localDnsResult;
        int i3 = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mRequiredHttpIpCount;
        int i4 = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mRequiredLocalIpCount;
        getIpResultFromRecord(i, i2, list, arrayList, hashSet, i3);
        getIpResultFromRecord(i, i2, list2, arrayList, hashSet, i4);
        this.mLock.unlock();
        return arrayList;
    }

    public OptRecord(String str, int i) {
        this.host = str;
        this.parseType = i;
    }

    private List<String> getCurrentNetworkIpList(int i, int i2) {
        Map<Integer, List<String>> map;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3 && (map = this.localDnsResultMap) != null && map.containsKey(Integer.valueOf(i))) {
                    return this.localDnsResultMap.get(Integer.valueOf(i));
                }
                return null;
            }
            Map<Integer, List<String>> map2 = this.remoteLocalDnsResultMap;
            if (map2 != null && map2.containsKey(Integer.valueOf(i))) {
                return this.remoteLocalDnsResultMap.get(Integer.valueOf(i));
            }
            return null;
        }
        Map<Integer, List<String>> map3 = this.httpDnsResultMap;
        if (map3 != null && map3.containsKey(Integer.valueOf(i))) {
            return this.httpDnsResultMap.get(Integer.valueOf(i));
        }
        return null;
    }

    private String getIpAsType(List<String> list, int i) {
        boolean z;
        if (list != null && list.size() != 0) {
            if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPerfOptIpValid == 1) {
                z = true;
            } else {
                z = false;
            }
            if (i == 1) {
                for (String str : list) {
                    if (isValidIpv6Addr(str, z)) {
                        return str;
                    }
                }
            } else if (i == 0) {
                for (String str2 : list) {
                    if (isValidIpv4Addr(str2, z)) {
                        return str2;
                    }
                }
            }
        }
        return null;
    }

    public JSONObject newGetEvaluatorSymbol(String str, int i) {
        this.mLock.lock();
        JSONObject jSONObject = new JSONObject();
        List<String> currentNetworkIpList = getCurrentNetworkIpList(i, 3);
        if (currentNetworkIpList != null && currentNetworkIpList.size() > 0) {
            try {
                jSONObject.put("local_dns", new JSONArray((Collection) currentNetworkIpList));
                if (currentNetworkIpList.contains(str)) {
                    jSONObject.put(str, "local_dns");
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.str.nodeOptimizer.OptRecord", "newGetEvaluatorSymbol", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        List<String> currentNetworkIpList2 = getCurrentNetworkIpList(i, 2);
        if (currentNetworkIpList2 != null && currentNetworkIpList2.size() > 0) {
            try {
                jSONObject.put("remote_local_dns", new JSONArray((Collection) currentNetworkIpList2));
                if (currentNetworkIpList2.contains(str)) {
                    jSONObject.put(str, "remote_local_dns");
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.vid8.str.str.nodeOptimizer.OptRecord", "newGetEvaluatorSymbol", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        List<String> currentNetworkIpList3 = getCurrentNetworkIpList(i, 1);
        if (currentNetworkIpList3 != null && currentNetworkIpList3.size() > 0) {
            try {
                jSONObject.put("http_dns", new JSONArray((Collection) currentNetworkIpList3));
                if (currentNetworkIpList3.contains(str)) {
                    jSONObject.put(str, "http_dns");
                }
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.vid8.str.str.nodeOptimizer.OptRecord", "newGetEvaluatorSymbol", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        this.mLock.unlock();
        return jSONObject;
    }

    public String lookup(boolean z, int i) {
        boolean z2;
        List<String> list;
        List<String> list2;
        this.mLock.lock();
        List<String> list3 = this.httpDnsResult;
        List<String> list4 = this.remoteLocalDnsResult;
        List<String> list5 = this.localDnsResult;
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableCheckHttpDnsAndLocalIntersection == 1 && (list = this.httpDnsResult) != null && list.size() > 0 && (list2 = this.localDnsResult) != null && list2.size() > 0 && Collections.disjoint(this.httpDnsResult, this.localDnsResult)) {
            list3 = this.remoteLocalDnsResult;
            list4 = this.httpDnsResult;
        }
        if (list3 != null && !list3.isEmpty() && this.blackIPList.size() > 0) {
            list3.removeAll(this.blackIPList);
        }
        if (list4 != null && !list4.isEmpty() && this.blackIPList.size() > 0) {
            list4.removeAll(this.blackIPList);
        }
        if (list5 != null && !list5.isEmpty() && this.blackIPList.size() > 0) {
            list5.removeAll(this.blackIPList);
        }
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPerfOptIpValid == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (DnsOptimizer.inst().mCurrentNetworkType == 4 && LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mForbidUseIpv6InWiFi == 1) {
            if (list3 != null) {
                for (String str : list3) {
                    if (!isValidIpv6Addr(str, z2)) {
                        this.mLock.unlock();
                        return str;
                    }
                }
            }
            if (list4 != null) {
                for (String str2 : list4) {
                    if (!isValidIpv6Addr(str2, z2)) {
                        this.mLock.unlock();
                        return str2;
                    }
                }
            }
            if (list5 != null) {
                for (String str3 : list5) {
                    if (!isValidIpv6Addr(str3, z2)) {
                        this.mLock.unlock();
                        return str3;
                    }
                }
            }
        }
        if (list3 != null && !list3.isEmpty()) {
            String str4 = list3.get(0);
            this.mLock.unlock();
            return str4;
        }
        if (list4 != null && !list4.isEmpty()) {
            String str5 = list4.get(0);
            this.mLock.unlock();
            return str5;
        }
        if (list5 != null && !list5.isEmpty()) {
            for (String str6 : list5) {
                if (isValidIpv6Addr(str6, z2)) {
                    if (z) {
                        this.mLock.unlock();
                        return str6;
                    }
                } else if (!z) {
                    this.mLock.unlock();
                    return str6;
                }
            }
            String str7 = list5.get(0);
            this.mLock.unlock();
            return str7;
        }
        this.mLock.unlock();
        return null;
    }

    public boolean setDnsResult(List<String> list, int i, int i2) {
        Map<Integer, List<String>> map;
        this.mLock.lock();
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (map = this.localDnsResultMap) != null) {
                    map.put(Integer.valueOf(i2), list);
                }
            } else {
                Map<Integer, List<String>> map2 = this.remoteLocalDnsResultMap;
                if (map2 != null) {
                    map2.put(Integer.valueOf(i2), list);
                }
            }
        } else {
            Map<Integer, List<String>> map3 = this.httpDnsResultMap;
            if (map3 != null) {
                map3.put(Integer.valueOf(i2), list);
            }
        }
        this.mLock.unlock();
        return true;
    }

    public List<String> getIpListByKeyWithNetworkType(int i, int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        this.mLock.lock();
        int i4 = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mRequiredHttpIpCount;
        int i5 = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mRequiredLocalIpCount;
        List<String> currentNetworkIpList = getCurrentNetworkIpList(i3, 1);
        List<String> currentNetworkIpList2 = getCurrentNetworkIpList(i3, 3);
        getIpResultFromRecord(i, i2, currentNetworkIpList, arrayList, hashSet, i4);
        getIpResultFromRecord(i, i2, currentNetworkIpList2, arrayList, hashSet, i5);
        this.mLock.unlock();
        return arrayList;
    }

    public String newLookUp(boolean z, int i, int i2) {
        String ipAsType;
        boolean z2;
        this.mLock.lock();
        List<String> currentNetworkIpList = getCurrentNetworkIpList(i, 1);
        List<String> currentNetworkIpList2 = getCurrentNetworkIpList(i, 2);
        List<String> currentNetworkIpList3 = getCurrentNetworkIpList(i, 3);
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mEnableCheckHttpDnsAndLocalIntersection == 1 && currentNetworkIpList != null && currentNetworkIpList.size() > 0 && currentNetworkIpList3 != null && currentNetworkIpList3.size() > 0 && Collections.disjoint(currentNetworkIpList, currentNetworkIpList3)) {
            currentNetworkIpList2 = currentNetworkIpList;
            currentNetworkIpList = currentNetworkIpList2;
        }
        ArrayList arrayList = new ArrayList();
        if (currentNetworkIpList != null && currentNetworkIpList.size() > 0) {
            if (this.blackIPList.size() > 0) {
                currentNetworkIpList.removeAll(this.blackIPList);
            }
            arrayList.addAll(currentNetworkIpList);
        }
        if (currentNetworkIpList2 != null && currentNetworkIpList2.size() > 0) {
            if (this.blackIPList.size() > 0) {
                currentNetworkIpList2.removeAll(this.blackIPList);
            }
            arrayList.addAll(currentNetworkIpList2);
        }
        if (currentNetworkIpList3 != null && currentNetworkIpList3.size() > 0) {
            if (this.blackIPList.size() > 0) {
                currentNetworkIpList3.removeAll(this.blackIPList);
            }
            arrayList.addAll(currentNetworkIpList3);
        }
        if (i2 != -1) {
            ipAsType = getIpAsType(arrayList, i2);
            if (ipAsType != null) {
                this.mLock.unlock();
                return ipAsType;
            }
        } else {
            ipAsType = null;
        }
        if (currentNetworkIpList != null && currentNetworkIpList.size() > 0) {
            String str = currentNetworkIpList.get(0);
            this.mLock.unlock();
            return str;
        }
        if (currentNetworkIpList2 != null && currentNetworkIpList2.size() > 0) {
            String str2 = currentNetworkIpList2.get(0);
            this.mLock.unlock();
            return str2;
        }
        if (currentNetworkIpList3 != null && currentNetworkIpList3.size() > 0) {
            for (String str3 : currentNetworkIpList3) {
                if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPerfOptIpValid == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (isValidIpv6Addr(str3, z2)) {
                    if (z) {
                        this.mLock.unlock();
                        return str3;
                    }
                } else if (!z) {
                    this.mLock.unlock();
                    return str3;
                }
            }
            String str4 = currentNetworkIpList3.get(0);
            this.mLock.unlock();
            return str4;
        }
        this.mLock.unlock();
        return ipAsType;
    }

    public void getIpResultFromRecord(int i, int i2, List<String> list, List<String> list2, Set<String> set, int i3) {
        boolean z;
        boolean zIsValidIpv4Addr;
        int size = list2.size();
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettings.mPerfOptIpValid == 1) {
            z = true;
        } else {
            z = false;
        }
        if (list != null && !list.isEmpty()) {
            int i4 = 0;
            for (String strRelease : list) {
                if (i4 < i3 && size < i2) {
                    if (i != 0) {
                        if (i == 1) {
                            zIsValidIpv4Addr = isValidIpv6Addr(strRelease, z);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('[');
                            sb.append(strRelease);
                            sb.append(']');
                            strRelease = StringBuilderCache.release(sb);
                        }
                    } else {
                        zIsValidIpv4Addr = isValidIpv4Addr(strRelease, z);
                    }
                    if (zIsValidIpv4Addr && !set.contains(strRelease)) {
                        list2.add(strRelease);
                        set.add(strRelease);
                        size++;
                        i4++;
                    }
                } else {
                    return;
                }
            }
        }
    }
}
