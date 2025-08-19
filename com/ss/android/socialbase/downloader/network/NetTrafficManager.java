package com.ss.android.socialbase.downloader.network;

import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadNetTrafficManagerService;

/* loaded from: classes35.dex */
public class NetTrafficManager {
    public IDownloadNetTrafficManagerService service;

    public static class ConnectionClassManagerHolder {
        public static final NetTrafficManager instance = new NetTrafficManager();
    }

    public interface NetworkStateChangeListener {
        void onBandwidthStateChange(NetworkQuality networkQuality);
    }

    public static NetTrafficManager getInstance() {
        return ConnectionClassManagerHolder.instance;
    }

    public NetworkQuality getCurrentNetworkQuality() {
        return this.service.getCurrentNetworkQuality();
    }

    public double getDownloadKBitsPerSecond() {
        return this.service.getDownloadKBitsPerSecond();
    }

    public double getRealTimeSpeed() {
        return this.service.getRealTimeSpeed();
    }

    public long getTaskRunningTime() {
        return this.service.getTaskRunningTime();
    }

    public void reset() {
        this.service.reset();
    }

    public NetTrafficManager() {
        this.service = (IDownloadNetTrafficManagerService) DownloadServiceManager.getService(IDownloadNetTrafficManagerService.class);
    }

    public NetworkQuality register(NetworkStateChangeListener networkStateChangeListener) {
        return this.service.register(networkStateChangeListener);
    }

    public void remove(NetworkStateChangeListener networkStateChangeListener) {
        this.service.remove(networkStateChangeListener);
    }

    public void addBandwidth(long j, long j2) {
        this.service.addBandwidth(j, j2);
    }
}
