package com.bytedance.bdlocation.service;

import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.BDPoint;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.entity.LastLocationEntity;
import com.bytedance.bdlocation.entity.LocationExtraBean;
import com.bytedance.bdlocation.entity.LogIdCacheEntity;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationExtraDataTraceLogger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.network.ServerApi;
import com.bytedance.bdlocation.network.model.LocationUploadExtra;
import com.bytedance.bdlocation.network.response.LocationResp;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.scan.bluetooth.BDBleInfo;
import com.bytedance.bdlocation.scan.bluetooth.BLECacheEntity;
import com.bytedance.bdlocation.scan.bluetooth.BluetoothInfoManager;
import com.bytedance.bdlocation.scan.gps.BDGpsInfo;
import com.bytedance.bdlocation.scan.gps.BDScanLocationInfo;
import com.bytedance.bdlocation.scan.gps.GpsCollectCallback;
import com.bytedance.bdlocation.scan.gps.GpsInfoManager;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.bytedance.bdlocation.utils.CollectionUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes41.dex */
public class BDLocationExtraDataServer {
    public volatile List<BDBleInfo> mBleInfoList;
    public volatile int mBleInfoListStatus;
    public volatile GpsInfoManager mGpsInfoManager;
    public volatile int mGpsInfoStatus;
    public volatile ArrayList<BDLocationExtraDataServer> mLocationExtraDataServerList;
    public volatile Handler mLocationHandler;
    public final AtomicInteger uploadGpsAndBleNum = new AtomicInteger(0);
    public BluetoothInfoManager mBluetoothInfoManager = new BluetoothInfoManager(BDLocationConfig.getContext());

    public GpsInfoManager getGpsInfoManager() {
        return this.mGpsInfoManager;
    }

    public void clearExtraData() {
        Logger.i("BDLocationExtraDataServer:clearExtraData");
        BDLocationConfig.setBleCacheEntity(null);
        BDLocationConfig.setLogIdCacheEntity(null);
    }

    public void stopCollectExtraData() {
        BluetoothInfoManager bluetoothInfoManager = this.mBluetoothInfoManager;
        if (bluetoothInfoManager != null) {
            bluetoothInfoManager.stopScan();
        }
        if (this.mGpsInfoManager != null) {
            this.mGpsInfoManager.stopGpsCollect();
        }
    }

    public class BluetoothScanCallback implements BluetoothInfoManager.BluetoothScanCallback {
        public LocationExtraDataTraceLogger extraDataTraceLogger;
        public LocationOption mOption;

        @Override // com.bytedance.bdlocation.scan.bluetooth.BluetoothInfoManager.BluetoothScanCallback
        public void onScan(BDBleInfo bDBleInfo) {
        }

        @Override // com.bytedance.bdlocation.scan.bluetooth.BluetoothInfoManager.BluetoothScanCallback
        public void onError() {
            Logger.i("BDLocationExtraDataServer:scanBlueToothData error");
            BDLocationExtraDataServer.this.mBleInfoListStatus = 2;
            LocationMonitor.locationExtraDataTracePutCategoryData(this.extraDataTraceLogger, "scan_ble_success", Boolean.FALSE);
            LocationMonitor.locationExtraDataTraceLogEnd(this.extraDataTraceLogger, "ble_scan_duration");
            BDLocationExtraDataServer.this.uploadGpsAndBleInfos(this.mOption);
        }

        @Override // com.bytedance.bdlocation.scan.bluetooth.BluetoothInfoManager.BluetoothScanCallback
        public void onSuccess(List<BDBleInfo> list) {
            boolean z;
            Logger.i("BDLocationExtraDataServer:scanBlueToothData success");
            LocationMonitor.locationExtraDataTracePutCategoryData(this.extraDataTraceLogger, "scan_ble_success", Boolean.TRUE);
            LocationExtraDataTraceLogger locationExtraDataTraceLogger = this.extraDataTraceLogger;
            if (list != null && !list.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "collect_has_ble_info", Boolean.valueOf(z));
            LocationMonitor.locationExtraDataTraceLogEnd(this.extraDataTraceLogger, "ble_scan_duration");
            List<BDBleInfo> newBleInfos = BDLocationExtraDataServer.this.getNewBleInfos(list);
            if (BDLocationConfig.isUploadBleImmediately()) {
                BDLocationExtraDataServer.this.uploadBleCacheEntity(newBleInfos, this.mOption);
                return;
            }
            BDLocationExtraDataServer.this.mBleInfoListStatus = 2;
            BDLocationExtraDataServer.this.uploadGpsAndBleInfos(this.mOption);
            BDLocationExtraDataServer.this.setBleCacheEntity(newBleInfos, this.mOption.getStartLocationTime());
        }

        public BluetoothScanCallback(LocationOption locationOption) {
            this.mOption = locationOption;
            if (locationOption != null) {
                this.extraDataTraceLogger = locationOption.getLocationExtraDataTraceLogger();
            }
        }
    }

    public List<BDBleInfo> getBleEntryList() {
        LogIdCacheEntity logIdCacheEntity = BDLocationConfig.getLogIdCacheEntity();
        if (logIdCacheEntity == null) {
            Logger.i("BDLocationExtraDataServer:getLogIdCache cache is null");
            return null;
        }
        BLECacheEntity bleCacheEntity = BDLocationConfig.getBleCacheEntity();
        if (bleCacheEntity != null && bleCacheEntity.getTimeStamp() == logIdCacheEntity.timestamp && !TextUtils.isEmpty(logIdCacheEntity.logId)) {
            Logger.i("BDLocationExtraDataServer:getBleEntryList success");
            return bleCacheEntity.getBleInfoList();
        }
        Logger.i("BDLocationExtraDataServer:getBleEntryList error");
        return null;
    }

    public void uploadGpsAndBleInfos(LocationOption locationOption) {
        uploadGpsAndBleInfosAndRemove(locationOption);
        if (this.mLocationHandler != null) {
            this.mLocationHandler.post(new Runnable() { // from class: com.bytedance.bdlocation.service.BDLocationExtraDataServer.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (BDLocationExtraDataServer.this.mLocationExtraDataServerList != null && BDLocationExtraDataServer.this.mLocationExtraDataServerList.contains(BDLocationExtraDataServer.this)) {
                        BDLocationExtraDataServer.this.mLocationExtraDataServerList.remove(BDLocationExtraDataServer.this);
                    }
                }
            });
        }
    }

    private void collectGpsInfo(final LocationOption locationOption) {
        this.mGpsInfoStatus = 0;
        this.mBleInfoListStatus = 0;
        this.mBleInfoList = null;
        if (locationOption == null) {
            Logger.i("BDLocationExtraDataServer:collectGpsInfo option is null");
            this.mGpsInfoStatus = 1;
            uploadGpsAndBleInfos(locationOption);
        } else {
            final LocationExtraDataTraceLogger locationExtraDataTraceLogger = locationOption.getLocationExtraDataTraceLogger();
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "upload_source", locationOption.getUploadSource());
            this.mGpsInfoManager = new GpsInfoManager();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            this.mGpsInfoManager.startGpsCollect(new GpsCollectCallback() { // from class: com.bytedance.bdlocation.service.BDLocationExtraDataServer.1
                @Override // com.bytedance.bdlocation.scan.gps.GpsCollectCallback
                public void onFail(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BDLocationExtraDataServer:collectGpsInfo error:");
                    sb.append(i);
                    Logger.i(StringBuilderCache.release(sb));
                    BDLocationExtraDataServer.this.mGpsInfoStatus = i;
                    LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "collect_location_info_success", Boolean.FALSE);
                    LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "collect_location_info_error_code", Integer.valueOf(i));
                    LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "collect_location_info_duration", System.currentTimeMillis() - jCurrentTimeMillis);
                    BDLocationExtraDataServer.this.uploadGpsAndBleInfos(locationOption);
                }

                @Override // com.bytedance.bdlocation.scan.gps.GpsCollectCallback
                public void onSuccess(BDScanLocationInfo bDScanLocationInfo) {
                    boolean z;
                    boolean z2;
                    Logger.i("BDLocationExtraDataServer:collectGpsInfo success");
                    BDLocationExtraDataServer.this.mGpsInfoStatus = 3;
                    LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "collect_location_info_success", Boolean.TRUE);
                    LocationExtraDataTraceLogger locationExtraDataTraceLogger2 = locationExtraDataTraceLogger;
                    boolean z3 = true;
                    if (bDScanLocationInfo.getGpsInfo() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger2, "collect_has_gps_info", Boolean.valueOf(z));
                    LocationExtraDataTraceLogger locationExtraDataTraceLogger3 = locationExtraDataTraceLogger;
                    if (bDScanLocationInfo.getSysLocation() != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger3, "collect_has_network_info", Boolean.valueOf(z2));
                    LocationExtraDataTraceLogger locationExtraDataTraceLogger4 = locationExtraDataTraceLogger;
                    if (bDScanLocationInfo.getAMapLocation() == null) {
                        z3 = false;
                    }
                    LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger4, "collect_has_amap_info", Boolean.valueOf(z3));
                    LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "collect_location_info_duration", System.currentTimeMillis() - jCurrentTimeMillis);
                    BDLocationExtraDataServer.this.uploadGpsAndBleInfos(locationOption);
                }
            }, locationOption);
        }
    }

    private void setExtraData(LocationOption locationOption) {
        LogIdCacheEntity logIdCacheEntity;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDLocationExtraDataServer:setExtraData startLocationTime:");
        sb.append(locationOption.getStartLocationTime());
        Logger.i(StringBuilderCache.release(sb));
        LocationExtraBean locationExtraBean = new LocationExtraBean();
        locationExtraBean.setBleInfoList(getBleEntryList());
        if (BDLocationConfig.getLogIdCacheEntity() != null) {
            logIdCacheEntity = BDLocationConfig.getLogIdCacheEntity();
        } else {
            logIdCacheEntity = new LogIdCacheEntity();
        }
        locationExtraBean.setLogIdCacheEntity(logIdCacheEntity);
        locationOption.setLocationExtraBean(locationExtraBean);
    }

    public List<BDBleInfo> getNewBleInfos(List<BDBleInfo> list) {
        if (list != null && list.size() >= 1) {
            List<String> disableUuidList = BDLocationConfig.getDisableUuidList();
            if (disableUuidList != null && disableUuidList.size() > 0) {
                Logger.i("BDLocationExtraDataServer:getNewBleInfos disableUuidList is not null");
                ArrayList arrayList = new ArrayList();
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (BDBleInfo bDBleInfo : list) {
                    if (bDBleInfo.isBeacon && CollectionUtil.containsIgnoreCase(disableUuidList, bDBleInfo.beaconUuid)) {
                        Logger.i("BDLocationExtraDataServer:getNewBleInfos and ignore the beacon");
                    } else {
                        arrayList.add(bDBleInfo);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getNewBleInfos and filter beacon duration(ms) is ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                Logger.i("BDLocationExtraDataServer:", StringBuilderCache.release(sb));
                return arrayList;
            }
            Logger.i("BDLocationExtraDataServer:getNewBleInfos disableUuidList is null");
            return new ArrayList(list);
        }
        Logger.i("BDLocationExtraDataServer:getNewBleInfos bleInfos is null");
        return null;
    }

    public void startCollectBluetoothData(LocationOption locationOption) {
        this.mBleInfoListStatus = 0;
        this.mBleInfoList = null;
        if (locationOption != null && locationOption.isOnceLocation() && locationOption.scanBle()) {
            LocationExtraDataTraceLogger locationExtraDataTraceLogger = locationOption.getLocationExtraDataTraceLogger();
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "enable_scan_ble", Boolean.valueOf(BDLocationConfig.enableScanBle()));
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "first_request_location", Boolean.valueOf(BDLocationConfig.firstRequestLocation()));
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "enable_collect_ble_in_battery_saving_mode", Boolean.valueOf(BDLocationConfig.enableCollectBleInBatterySavingMode()));
            if (!BDLocationConfig.enableCollectBleInBatterySavingMode() && locationOption.getMode() == 0) {
                Logger.i("BDLocationExtraDataServer:startCollectBluetoothData Battery_Saving mode");
                this.mBleInfoListStatus = 1;
                uploadGpsAndBleInfos(locationOption);
                return;
            } else if (!BDLocationConfig.isUploadBleImmediately() && BDLocationConfig.firstRequestLocation()) {
                Logger.i("BDLocationExtraDataServer:startCollectBluetoothData firstRequestLocation");
                this.mBleInfoListStatus = 1;
                uploadGpsAndBleInfos(locationOption);
                return;
            } else {
                if (BDLocationConfig.enableScanBle() && BDLocationConfig.getScanBleInterval() > 0) {
                    scanBlueToothData(0L, BDLocationConfig.getScanBleInterval(), locationOption);
                    return;
                }
                Logger.i("BDLocationExtraDataServer:startCollectBluetoothData not enable scan ble");
                this.mBleInfoListStatus = 1;
                uploadGpsAndBleInfos(locationOption);
                return;
            }
        }
        Logger.i("BDLocationExtraDataServer:startCollectBluetoothData option is null");
        this.mBleInfoListStatus = 1;
        uploadGpsAndBleInfos(locationOption);
    }

    private void uploadGpsAndBleInfosAndRemove(LocationOption locationOption) {
        boolean z;
        boolean z2;
        LogIdCacheEntity logIdCacheEntity;
        String strRelease;
        boolean z3;
        boolean z4;
        long j;
        String str;
        boolean z5;
        Object objValueOf;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDLocationExtraDataServer: uploadGpsAndBleInfos and mGpsInfoStatus:");
        sb.append(this.mGpsInfoStatus);
        sb.append(", mBleInfoListStatus:");
        sb.append(this.mBleInfoListStatus);
        Logger.i(StringBuilderCache.release(sb));
        if ((!BDLocationConfig.isEnableGpsScan() || this.mGpsInfoStatus != 0) && this.mBleInfoListStatus != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BDLocationExtraDataServer: uploadGpsAndBleInfos and gpsinfo:");
            if (this.mGpsInfoStatus != 3) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            sb2.append(", bleinfos:");
            if (this.mBleInfoList != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb2.append(z2);
            Logger.i(StringBuilderCache.release(sb2));
            LocationExtraDataTraceLogger locationExtraDataTraceLogger = locationOption.getLocationExtraDataTraceLogger();
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "upload_gps_and_ble_num", Integer.valueOf(this.uploadGpsAndBleNum.incrementAndGet()));
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "gps_info_status", Integer.valueOf(this.mGpsInfoStatus));
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "ble_info_list_status", Integer.valueOf(this.mBleInfoListStatus));
            if (this.mGpsInfoStatus != 3 && this.mBleInfoList == null) {
                Logger.i("BDLocationExtraDataServer: extra data scan failed");
                this.mGpsInfoStatus = 0;
                this.mBleInfoListStatus = 0;
                LocationMonitor.locationExtraDataTraceLogErrorReport(locationOption, new BDLocationException("extra data scan failed", "bdlocation", "140"));
                return;
            }
            LocationUploadExtra locationUploadExtra = new LocationUploadExtra();
            locationUploadExtra.locationOption = locationOption;
            if (BDLocationConfig.enableCheckLastLogId()) {
                logIdCacheEntity = BDLocationConfig.getLogIdCacheEntity();
            } else {
                if (locationOption.getLocationExtraBean() != null) {
                    logIdCacheEntity = locationOption.getLocationExtraBean().getLogIdCacheEntity();
                } else {
                    logIdCacheEntity = null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("uploadGpsAndBleInfosAndRemove ");
                if (logIdCacheEntity == null) {
                    strRelease = "logIdCacheEntity = null";
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("logIdCacheEntity.logId: ");
                    sb4.append(logIdCacheEntity.logId);
                    sb4.append(", logIdCacheEntity.timestamp: ");
                    sb4.append(logIdCacheEntity.timestamp);
                    strRelease = StringBuilderCache.release(sb4);
                }
                sb3.append(strRelease);
                Logger.i(StringBuilderCache.release(sb3));
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("BDLocationExtraDataServer: enableCheckLastLogId:");
            sb5.append(BDLocationConfig.enableCheckLastLogId());
            Logger.i(StringBuilderCache.release(sb5));
            if (logIdCacheEntity == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "log_id_cache_entity_is_null", Boolean.valueOf(z3));
            if (logIdCacheEntity != null && logIdCacheEntity.timestamp == locationOption.getStartLocationTime()) {
                z4 = true;
            } else {
                z4 = false;
            }
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "log_id_cache_entity_time_check", Boolean.valueOf(z4));
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "enable_check_last_log_id", Boolean.valueOf(BDLocationConfig.enableCheckLastLogId()));
            LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "enable_check_upload_compliance", Boolean.valueOf(BDLocationConfig.enableCheckUploadCompliance()));
            if (logIdCacheEntity == null) {
                j = 0;
            } else {
                j = logIdCacheEntity.timestamp;
            }
            LocationMonitor.locationExtraDataTracePutExtraData(locationExtraDataTraceLogger, "log_id_cache_time", Long.valueOf(j));
            LocationMonitor.locationExtraDataTracePutExtraData(locationExtraDataTraceLogger, "start_location_time", Long.valueOf(locationOption.getStartLocationTime()));
            if (logIdCacheEntity == null) {
                str = "";
            } else {
                str = logIdCacheEntity.logId;
            }
            LocationMonitor.locationExtraDataTracePutExtraData(locationExtraDataTraceLogger, "location_log_id", str);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("BDLocationExtraDataServer: gpsCacheEntity:");
            if (logIdCacheEntity == null) {
                objValueOf = "null";
            } else {
                if (logIdCacheEntity.timestamp == locationOption.getStartLocationTime()) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objValueOf = Boolean.valueOf(z5);
            }
            sb6.append(objValueOf);
            Logger.i(StringBuilderCache.release(sb6));
            if (!BDLocationConfig.enableUploadLastLogId() || !BDLocationConfig.enableCheckLastLogId() || (logIdCacheEntity != null && logIdCacheEntity.timestamp == locationOption.getStartLocationTime() && !TextUtils.isEmpty(logIdCacheEntity.logId))) {
                Logger.i("BDLocationExtraDataServer: uploadGpsAndBleInfos and gpsCacheEntity != null");
                if (BDLocationConfig.enableUploadLastLogId()) {
                    locationUploadExtra.setLogIdCache(logIdCacheEntity);
                }
                locationUploadExtra.setLocationExtraDataServer(this);
                if (locationUploadExtra.getGpsInfo(BDScanLocationInfo.TakeStrategy.firstResult) != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "upload_has_gps_info", Boolean.valueOf(z6));
                if (locationUploadExtra.getSysLocation() != null) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "upload_has_sys_location_info", Boolean.valueOf(z7));
                if (locationUploadExtra.getAMapLocation() != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "upload_has_amap_location_info", Boolean.valueOf(z8));
                locationUploadExtra.setLocateId(locationOption.getLocateId());
                if (this.mBleInfoList != null && !this.mBleInfoList.isEmpty()) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "upload_has_ble_info_list", Boolean.valueOf(z9));
                locationUploadExtra.setBleList(this.mBleInfoList);
                if (this.mGpsInfoStatus != 0 && this.mGpsInfoStatus != 1) {
                    if (this.mBleInfoListStatus != 3) {
                        locationUploadExtra.setGpsAndBleMark("gps");
                    } else {
                        locationUploadExtra.setGpsAndBleMark("ble_gps");
                    }
                } else {
                    locationUploadExtra.setGpsAndBleMark("ble");
                }
                locationUploadExtra.setTriggerType(locationOption.getTriggerType());
                locationUploadExtra.setUploadSource(locationOption.getUploadSource());
                LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "extra_data_mark", locationUploadExtra.getGpsAndBleMark());
                uploadGpsAndBleInfos(locationUploadExtra, locationOption, locationExtraDataTraceLogger);
            } else {
                Logger.i("BDLocationExtraDataServer: uploadGpsAndBleInfos and gpsCacheEntity is null");
                LocationMonitor.locationExtraDataTraceLogEnd(locationExtraDataTraceLogger, "collect_extra_data_duration");
                LocationMonitor.locationExtraDataTraceLogErrorReport(locationOption, new BDLocationException("logId Cache Entity Error", "bdlocation", "142"));
            }
            this.mGpsInfoStatus = 0;
            this.mBleInfoListStatus = 0;
        }
    }

    public void setBleCacheEntity(List<BDBleInfo> list, long j) {
        if (list != null && list.size() >= 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDLocationExtraDataServer:setBleCacheEntity size:");
            sb.append(list.size());
            Logger.i(StringBuilderCache.release(sb));
            Collections.sort(list);
            if (list.size() > BDLocationConfig.getUploadBleNum()) {
                list = list.subList(0, BDLocationConfig.getUploadBleNum());
            }
            BLECacheEntity bLECacheEntity = new BLECacheEntity();
            bLECacheEntity.setBleInfoList(list);
            bLECacheEntity.setTimeStamp(j);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BDLocationExtraDataServer:setBleCacheEntity size:");
            sb2.append(list.size());
            sb2.append("--startLocationTime：");
            sb2.append(j);
            Logger.i(StringBuilderCache.release(sb2));
            BDLocationConfig.setBleCacheEntity(bLECacheEntity);
        }
    }

    public void uploadBleCacheEntity(List<BDBleInfo> list, LocationOption locationOption) {
        if (locationOption == null) {
            Logger.i("BDLocationExtraDataServer:uploadBleCacheEntity option is null");
            this.mBleInfoListStatus = 2;
            uploadGpsAndBleInfos(locationOption);
            return;
        }
        if (list != null && list.size() >= 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDLocationExtraDataServer:setBleCacheEntity size:");
            sb.append(list.size());
            Logger.i(StringBuilderCache.release(sb));
            Collections.sort(list);
            if (list.size() > BDLocationConfig.getUploadBleNum()) {
                list = list.subList(0, BDLocationConfig.getUploadBleNum());
            }
            this.mBleInfoListStatus = 3;
            this.mBleInfoList = list;
            uploadGpsAndBleInfos(locationOption);
            return;
        }
        Logger.i("BDLocationExtraDataServer:uploadBleCacheEntity bleInfos is null");
        this.mBleInfoListStatus = 2;
        uploadGpsAndBleInfos(locationOption);
    }

    private void uploadGpsAndBleInfos(final LocationUploadExtra locationUploadExtra, final LocationOption locationOption, final LocationExtraDataTraceLogger locationExtraDataTraceLogger) {
        if (LocationUtil.isMainThread()) {
            AppExecutors.getInstance().networkIO().execute(new Runnable() { // from class: com.bytedance.bdlocation.service.BDLocationExtraDataServer.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BDLocationExtraDataServer.this.upLoadServerApi(locationUploadExtra, locationOption, locationExtraDataTraceLogger);
                }
            });
        } else {
            upLoadServerApi(locationUploadExtra, locationOption, locationExtraDataTraceLogger);
        }
    }

    public void startCollectGpsData(LocationOption locationOption, Handler handler, ArrayList<BDLocationExtraDataServer> arrayList) {
        if (locationOption != null && locationOption.isOnceLocation()) {
            this.mLocationHandler = handler;
            this.mLocationExtraDataServerList = arrayList;
            long jCurrentTimeMillis = System.currentTimeMillis();
            locationOption.setStartLocationTime(jCurrentTimeMillis);
            Logger.i("BDLocationExtraDataServer:startCollectGpsData");
            setExtraData(locationOption);
            clearExtraData();
            collectGpsInfo(locationOption);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("location-trace-core startCollectGpsData duration:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            Logger.i(StringBuilderCache.release(sb));
        }
    }

    private void scanBlueToothData(long j, long j2, LocationOption locationOption) {
        Logger.i("BDLocationExtraDataServer:scanBlueToothData");
        LocationExtraDataTraceLogger locationExtraDataTraceLogger = locationOption.getLocationExtraDataTraceLogger();
        int targetSdkVersion = LocationUtil.getTargetSdkVersion();
        LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "target_sdk_version", Integer.valueOf(targetSdkVersion));
        int i = Build.VERSION.SDK_INT;
        LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, LocationExtraDataTraceLogger.SDK_INT, Integer.valueOf(i));
        if (targetSdkVersion >= 31 && i >= 31 && !PermissionManager.hasBluetoothPermissions(BDLocationConfig.getContext())) {
            Logger.i("BDLocationExtraDataServer: scanBlueToothData and has no permission");
            this.mBleInfoListStatus = 1;
            uploadGpsAndBleInfos(locationOption);
        } else {
            Logger.i("ble_scan_trace", "scanBlueToothData run:");
            LocationMonitor.locationExtraDataTraceLogBegin(locationExtraDataTraceLogger, "ble_scan_duration");
            this.mBluetoothInfoManager.startScan(new BluetoothScanCallback(locationOption), j, j2, locationOption.getBpeaCert());
        }
    }

    public void upLoadServerApi(LocationUploadExtra locationUploadExtra, LocationOption locationOption, LocationExtraDataTraceLogger locationExtraDataTraceLogger) {
        String str;
        LocationResp locationRespUploadGpsAndBleInfos = ServerApi.uploadGpsAndBleInfos(locationUploadExtra);
        if (BDLocationConfig.enableUploadLastLocationInfo()) {
            extraDataTraceLoggerAddLastLocationInfo(locationExtraDataTraceLogger, locationUploadExtra, locationOption);
        }
        LocationMonitor.locationExtraDataTraceLogEnd(locationExtraDataTraceLogger, "collect_extra_data_duration");
        if (locationRespUploadGpsAndBleInfos != null && locationRespUploadGpsAndBleInfos.resultCode == 0) {
            LocationMonitor.locationExtraDataTraceLogSuccessReport(locationOption);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("server error:");
        String strRelease = "";
        if (locationRespUploadGpsAndBleInfos == null) {
            str = "";
        } else {
            str = locationRespUploadGpsAndBleInfos.resultMsg;
        }
        sb.append(str);
        String strRelease2 = StringBuilderCache.release(sb);
        if (locationRespUploadGpsAndBleInfos != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(locationRespUploadGpsAndBleInfos.resultCode);
            sb2.append("");
            strRelease = StringBuilderCache.release(sb2);
        }
        LocationMonitor.locationExtraDataTraceLogErrorReport(locationOption, new BDLocationException(strRelease2, "bdlocation", strRelease));
    }

    private void extraDataTraceLoggerAddLastLocationInfo(LocationExtraDataTraceLogger locationExtraDataTraceLogger, LocationUploadExtra locationUploadExtra, LocationOption locationOption) {
        float fCalculateLineDistance;
        boolean z;
        float fCalculateLineDistance2;
        boolean z2;
        if (locationExtraDataTraceLogger != null && locationUploadExtra != null && locationOption != null) {
            BDGpsInfo gpsInfo = locationUploadExtra.getGpsInfo(BDScanLocationInfo.TakeStrategy.lastResult);
            if (gpsInfo != null && locationOption.getLightLocation() != null && locationOption.getLastLocationEntity() != null && locationOption.getLightLocationWifiGap() >= 0) {
                if (!"gps".equals(gpsInfo.provider)) {
                    Logger.i("extraDataTraceLoggerAddLastLocationInfo !LocationManager.GPS_PROVIDER.equals(extra.getGpsInfo().provider)");
                    return;
                }
                LastLocationEntity lastLocationEntity = locationOption.getLastLocationEntity();
                if (!lastLocationEntity.coordinateSystemSuccess) {
                    Logger.i("extraDataTraceLoggerAddLastLocationInfo!lastLocationEntity.coordinateSystemSuccess");
                    return;
                }
                BDLocation lightLocation = locationOption.getLightLocation();
                long j = lastLocationEntity.gpsLocationDuration;
                long j2 = lastLocationEntity.networkLocationDuration;
                long j3 = lastLocationEntity.totalLocationDuration;
                long lightLocationWifiGap = locationOption.getLightLocationWifiGap();
                long j4 = lastLocationEntity.gpsLocationGap;
                long j5 = lastLocationEntity.networkLocationGap;
                long j6 = j4 - lightLocationWifiGap;
                long j7 = j5 - lightLocationWifiGap;
                Location location = lastLocationEntity.gpsLocation;
                Location location2 = lastLocationEntity.networkLocation;
                float fCalculateLineDistance3 = LocationUtil.calculateLineDistance(new BDPoint(gpsInfo.latitude, gpsInfo.longitude), new BDPoint(lightLocation.getLatitude(), lightLocation.getLongitude()));
                if (location != null) {
                    fCalculateLineDistance = LocationUtil.calculateLineDistance(new BDPoint(gpsInfo.latitude, gpsInfo.longitude), new BDPoint(location.getLatitude(), location.getLongitude()));
                    z = true;
                } else {
                    fCalculateLineDistance = -1.0f;
                    z = false;
                }
                if (location2 != null) {
                    fCalculateLineDistance2 = LocationUtil.calculateLineDistance(new BDPoint(gpsInfo.latitude, gpsInfo.longitude), new BDPoint(location2.getLatitude(), location2.getLongitude()));
                    z2 = true;
                } else {
                    fCalculateLineDistance2 = -1.0f;
                    z2 = false;
                }
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "last_gps_location_duration", j);
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "last_network_location_duration", j2);
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "last_total_location_duration", j3);
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "light_location_wifi_gap", lightLocationWifiGap);
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "last_gps_location_gap", j4);
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "last_network_location_gap", j5);
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "last_gps_and_light_location_gap", j6);
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "last_network_and_light_location_gap", j7);
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "last_gps_and_light_location_distance_gap", (long) ((fCalculateLineDistance - fCalculateLineDistance3) * 100.0f));
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "last_network_and_light_location_distance_gap", (long) ((fCalculateLineDistance2 - fCalculateLineDistance3) * 100.0f));
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "light_location_distance", (long) (fCalculateLineDistance3 * 100.0f));
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "last_gps_distance", (long) (fCalculateLineDistance * 100.0f));
                LocationMonitor.locationExtraDataTracePutMetricData(locationExtraDataTraceLogger, "last_network_distance", (long) (fCalculateLineDistance2 * 100.0f));
                LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "has_last_gps_location", Boolean.valueOf(z));
                LocationMonitor.locationExtraDataTracePutCategoryData(locationExtraDataTraceLogger, "has_last_network_location", Boolean.valueOf(z2));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lastGpsLocationDuration:");
                sb.append(j);
                sb.append(", lastNetworkLocationDuration:");
                sb.append(j2);
                sb.append(", lastTotalLocationDuration:");
                sb.append(j3);
                sb.append(", lightLocationWifiGap:");
                sb.append(lightLocationWifiGap);
                sb.append(", lastGpsLocationGap:");
                sb.append(j4);
                sb.append(", lastNetworkLocationGap:");
                sb.append(j5);
                sb.append(", lastGpsAndLightLocationGap:");
                sb.append(j6);
                sb.append(", lastNetworkAndLightLocationGap:");
                sb.append(j7);
                sb.append(", lightLocationDistance:");
                sb.append(fCalculateLineDistance3);
                sb.append(", lastGpsDistance:");
                sb.append(fCalculateLineDistance);
                sb.append(", lastNetworkDistance:");
                sb.append(fCalculateLineDistance2);
                sb.append(", hasLastGpsLocation:");
                sb.append(z);
                sb.append(", hasLastNetworkLocation:");
                sb.append(z2);
                Logger.i("LOCATION_INFO", StringBuilderCache.release(sb));
                return;
            }
            Logger.i("extraDataTraceLoggerAddLastLocationInfo extra.getGpsInfo() == null || option.getLightLocation() == null || option.getLastLocationEntity() == null || option.getLightLocationWifiGap() < 0");
            return;
        }
        Logger.i("extraDataTraceLoggerAddLastLocationInfo extraDataTraceLogger == null || extra == null || option == null");
    }
}
