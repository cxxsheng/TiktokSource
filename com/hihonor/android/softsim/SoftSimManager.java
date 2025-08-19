package com.hihonor.android.softsim;

/* loaded from: classes.dex */
public class SoftSimManager {

    public static class SimInfo {
        public int getSerial() {
            throw new RuntimeException("Stub!");
        }

        public int getSlotId() {
            throw new RuntimeException("Stub!");
        }

        public SimInfo(int i, int i2) {
            throw new RuntimeException("Stub!");
        }
    }

    public String getDeviceOperationId() {
        throw new RuntimeException("Stub!");
    }

    public byte[] getRsaPublicKey() {
        throw new RuntimeException("Stub!");
    }

    public boolean isSupportKi() {
        throw new RuntimeException("Stub!");
    }

    public void unRegisterSoftSimCommandListener() {
        throw new RuntimeException("Stub!");
    }

    public void unRegisterSoftSimStatusListener() {
        throw new RuntimeException("Stub!");
    }

    public SoftSimManager() {
        throw new RuntimeException("Stub!");
    }

    public boolean deleteKi(byte[] bArr) {
        throw new RuntimeException("Stub!");
    }

    public byte[] insertKi(byte[] bArr) {
        throw new RuntimeException("Stub!");
    }

    public void registerSoftSimCommandListener(SoftSimCommandListener softSimCommandListener) {
        throw new RuntimeException("Stub!");
    }

    public void registerSoftSimStatusListener(SoftSimStatusListener softSimStatusListener) {
        throw new RuntimeException("Stub!");
    }

    public byte[] aesEncryptKi(byte[] bArr, byte[] bArr2) {
        throw new RuntimeException("Stub!");
    }

    public long getDataFlow(String str, long j, long j2) {
        throw new RuntimeException("Stub!");
    }

    public void setSoftSimEnable(SimInfo simInfo, boolean z, SoftSimResponseCallback softSimResponseCallback) {
        throw new RuntimeException("Stub!");
    }

    public int operateNetwork(ApnOperation apnOperation, String str, String str2, int i) {
        throw new RuntimeException("Stub!");
    }

    public void sendData(SimInfo simInfo, SimCommandType simCommandType, byte[] bArr, SoftSimResponseCallback softSimResponseCallback) {
        throw new RuntimeException("Stub!");
    }
}
