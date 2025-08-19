package com.huawei.hms.kit.awareness.b;

import com.huawei.hms.kit.awareness.a.a.r;
import com.huawei.hms.kit.awareness.a.a.s;
import com.huawei.hms.kit.awareness.a.a.t;
import com.huawei.hms.kit.awareness.a.a.u;
import com.huawei.hms.kit.awareness.barrier.BarrierQueryResponse;
import com.huawei.hms.kit.awareness.capture.AmbientLightResponse;
import com.huawei.hms.kit.awareness.capture.ApplicationStatusResponse;
import com.huawei.hms.kit.awareness.capture.BeaconStatusResponse;
import com.huawei.hms.kit.awareness.capture.BehaviorResponse;
import com.huawei.hms.kit.awareness.capture.BluetoothStatusResponse;
import com.huawei.hms.kit.awareness.capture.CapabilityResponse;
import com.huawei.hms.kit.awareness.capture.DarkModeStatusResponse;
import com.huawei.hms.kit.awareness.capture.HeadsetStatusResponse;
import com.huawei.hms.kit.awareness.capture.LocationResponse;
import com.huawei.hms.kit.awareness.capture.ScreenStatusResponse;
import com.huawei.hms.kit.awareness.capture.TimeCategoriesResponse;
import com.huawei.hms.kit.awareness.capture.WeatherStatusResponse;
import com.huawei.hms.kit.awareness.capture.WifiStatusResponse;
import com.huawei.hms.kit.awareness.capture.internal.SidInternalResult;
import com.huawei.hms.kit.awareness.donate.DonateResponse;
import com.huawei.hms.kit.awareness.donate.ServiceOpenIdResponse;

/* loaded from: classes49.dex */
public final class HHL {
    public static BarrierQueryResponse a(com.huawei.hms.kit.awareness.barrier.internal.b bVar) {
        BarrierQueryResponse barrierQueryResponse = new BarrierQueryResponse(bVar.b());
        barrierQueryResponse.checkStatus(bVar.c());
        return barrierQueryResponse;
    }

    public static AmbientLightResponse a(com.huawei.hms.kit.awareness.a.a.a aVar) {
        AmbientLightResponse ambientLightResponse = new AmbientLightResponse(aVar.a());
        ambientLightResponse.checkStatus(aVar.c());
        return ambientLightResponse;
    }

    public static ApplicationStatusResponse a(com.huawei.hms.kit.awareness.a.a.q qVar) {
        ApplicationStatusResponse applicationStatusResponse = new ApplicationStatusResponse(qVar.a());
        applicationStatusResponse.checkStatus(qVar.c());
        return applicationStatusResponse;
    }

    public static BeaconStatusResponse a(com.huawei.hms.kit.awareness.a.a.c cVar) {
        BeaconStatusResponse beaconStatusResponse = new BeaconStatusResponse(cVar.a());
        beaconStatusResponse.checkStatus(cVar.c());
        return beaconStatusResponse;
    }

    public static BehaviorResponse a(com.huawei.hms.kit.awareness.a.a.d dVar) {
        BehaviorResponse behaviorResponse = new BehaviorResponse(dVar.a());
        behaviorResponse.checkStatus(dVar.c());
        return behaviorResponse;
    }

    public static BluetoothStatusResponse a(com.huawei.hms.kit.awareness.a.a.l lVar) {
        BluetoothStatusResponse bluetoothStatusResponse = new BluetoothStatusResponse(lVar.a());
        bluetoothStatusResponse.checkStatus(lVar.c());
        return bluetoothStatusResponse;
    }

    public static CapabilityResponse a(com.huawei.hms.kit.awareness.a.a.n nVar) {
        CapabilityResponse capabilityResponse = new CapabilityResponse(nVar.a());
        capabilityResponse.checkStatus(nVar.c());
        return capabilityResponse;
    }

    public static DarkModeStatusResponse a(r rVar) {
        DarkModeStatusResponse darkModeStatusResponse = new DarkModeStatusResponse(rVar.a());
        darkModeStatusResponse.checkStatus(rVar.c());
        return darkModeStatusResponse;
    }

    public static HeadsetStatusResponse a(com.huawei.hms.kit.awareness.a.a.e eVar) {
        HeadsetStatusResponse headsetStatusResponse = new HeadsetStatusResponse(eVar.a());
        headsetStatusResponse.checkStatus(eVar.c());
        return headsetStatusResponse;
    }

    public static LocationResponse a(com.huawei.hms.kit.awareness.a.a.g gVar) {
        LocationResponse locationResponse = new LocationResponse(gVar.a());
        locationResponse.checkStatus(gVar.c());
        return locationResponse;
    }

    public static ScreenStatusResponse a(s sVar) {
        ScreenStatusResponse screenStatusResponse = new ScreenStatusResponse(sVar.a());
        screenStatusResponse.checkStatus(sVar.c());
        return screenStatusResponse;
    }

    public static TimeCategoriesResponse a(com.huawei.hms.kit.awareness.a.a.i iVar) {
        TimeCategoriesResponse timeCategoriesResponse = new TimeCategoriesResponse(iVar.a());
        timeCategoriesResponse.checkStatus(iVar.c());
        return timeCategoriesResponse;
    }

    public static WeatherStatusResponse a(com.huawei.hms.kit.awareness.a.a.j jVar) {
        WeatherStatusResponse weatherStatusResponse = new WeatherStatusResponse(jVar.a());
        weatherStatusResponse.checkStatus(jVar.c());
        return weatherStatusResponse;
    }

    public static WifiStatusResponse a(t tVar) {
        WifiStatusResponse wifiStatusResponse = new WifiStatusResponse(tVar.a());
        wifiStatusResponse.checkStatus(tVar.c());
        return wifiStatusResponse;
    }

    public static DonateResponse a(u uVar) {
        DonateResponse donateResponse = new DonateResponse(uVar.a());
        donateResponse.checkStatus(uVar.c());
        return donateResponse;
    }

    public static ServiceOpenIdResponse a(SidInternalResult sidInternalResult) {
        ServiceOpenIdResponse serviceOpenIdResponse = new ServiceOpenIdResponse(sidInternalResult.getSidStatus());
        serviceOpenIdResponse.checkStatus(sidInternalResult.c());
        return serviceOpenIdResponse;
    }
}
