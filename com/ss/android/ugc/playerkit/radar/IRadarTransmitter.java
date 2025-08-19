package com.ss.android.ugc.playerkit.radar;

import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface IRadarTransmitter {
    public static final IRadarTransmitter DEF = new IRadarTransmitter() { // from class: com.ss.android.ugc.playerkit.radar.IRadarTransmitter.1
        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ boolean aLogWriteFuncAddrEnabled() {
            return CC.$default$aLogWriteFuncAddrEnabled(this);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ boolean analyzerEnabled() {
            return CC.$default$analyzerEnabled(this);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ boolean enabled() {
            return CC.$default$enabled(this);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ long getALogSimpleWriteFuncAddr() {
            return CC.$default$getALogSimpleWriteFuncAddr(this);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ int kernelLogLever() {
            return CC.$default$kernelLogLever(this);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ int kernelLogLeverPrecise() {
            return CC.$default$kernelLogLeverPrecise(this);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ int logNotifyLevel() {
            return CC.$default$logNotifyLevel(this);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ int networkHttpRttMs() {
            return CC.$default$networkHttpRttMs(this);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ int networkQualityType() {
            return CC.$default$networkQualityType(this);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ boolean remoteTransmitEnabled() {
            return CC.$default$remoteTransmitEnabled(this);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ boolean sdkTransmitEnabled() {
            return CC.$default$sdkTransmitEnabled(this);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ void startVideo(String str) {
            CC.$default$startVideo(this, str);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ void tag(String str) {
            CC.$default$tag(this, str);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ void transmitE(String str, Exception exc) {
            CC.$default$transmitE(this, str, exc);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ void transmitE(String str, String str2, Exception exc) {
            CC.$default$transmitE(this, str, str2, exc);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ void transmitEvent(String str, JSONObject jSONObject) {
            CC.$default$transmitEvent(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ void transmitI(String str) {
            CC.$default$transmitI(this, str);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ void transmitI(String str, String str2) {
            CC.$default$transmitI(this, str, str2);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ void transmitW(String str, String str2) {
            CC.$default$transmitW(this, str, str2);
        }

        @Override // com.ss.android.ugc.playerkit.radar.IRadarTransmitter
        public final /* synthetic */ boolean ttSDKALogOptEnabled() {
            return CC.$default$ttSDKALogOptEnabled(this);
        }
    };

    /* renamed from: com.ss.android.ugc.playerkit.radar.IRadarTransmitter$-CC, reason: invalid class name */
    /* loaded from: classes50.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$aLogWriteFuncAddrEnabled(IRadarTransmitter iRadarTransmitter) {
            return false;
        }

        public static boolean $default$analyzerEnabled(IRadarTransmitter iRadarTransmitter) {
            return true;
        }

        public static boolean $default$enabled(IRadarTransmitter iRadarTransmitter) {
            return false;
        }

        public static long $default$getALogSimpleWriteFuncAddr(IRadarTransmitter iRadarTransmitter) {
            return -1L;
        }

        public static int $default$kernelLogLever(IRadarTransmitter iRadarTransmitter) {
            return 5;
        }

        public static int $default$kernelLogLeverPrecise(IRadarTransmitter iRadarTransmitter) {
            return 50331648;
        }

        public static int $default$logNotifyLevel(IRadarTransmitter iRadarTransmitter) {
            return 2;
        }

        public static int $default$networkHttpRttMs(IRadarTransmitter iRadarTransmitter) {
            return -1;
        }

        public static int $default$networkQualityType(IRadarTransmitter iRadarTransmitter) {
            return -2;
        }

        public static boolean $default$remoteTransmitEnabled(IRadarTransmitter iRadarTransmitter) {
            return false;
        }

        public static boolean $default$sdkTransmitEnabled(IRadarTransmitter iRadarTransmitter) {
            return false;
        }

        public static void $default$startVideo(IRadarTransmitter iRadarTransmitter, String str) {
        }

        public static void $default$tag(IRadarTransmitter iRadarTransmitter, String str) {
        }

        public static void $default$transmitE(IRadarTransmitter iRadarTransmitter, String str, Exception exc) {
        }

        public static void $default$transmitE(IRadarTransmitter iRadarTransmitter, String str, String str2, Exception exc) {
        }

        public static void $default$transmitEvent(IRadarTransmitter iRadarTransmitter, String str, JSONObject jSONObject) {
        }

        public static void $default$transmitI(IRadarTransmitter iRadarTransmitter, String str) {
        }

        public static void $default$transmitI(IRadarTransmitter iRadarTransmitter, String str, String str2) {
        }

        public static void $default$transmitW(IRadarTransmitter iRadarTransmitter, String str, String str2) {
        }

        public static boolean $default$ttSDKALogOptEnabled(IRadarTransmitter iRadarTransmitter) {
            return false;
        }
    }

    boolean aLogWriteFuncAddrEnabled();

    boolean analyzerEnabled();

    boolean enabled();

    long getALogSimpleWriteFuncAddr();

    int kernelLogLever();

    int kernelLogLeverPrecise();

    int logNotifyLevel();

    int networkHttpRttMs();

    int networkQualityType();

    boolean remoteTransmitEnabled();

    boolean sdkTransmitEnabled();

    void startVideo(String str);

    void tag(String str);

    void transmitE(String str, Exception exc);

    void transmitE(String str, String str2, Exception exc);

    void transmitEvent(String str, JSONObject jSONObject);

    void transmitI(String str);

    void transmitI(String str, String str2);

    void transmitW(String str, String str2);

    boolean ttSDKALogOptEnabled();
}
