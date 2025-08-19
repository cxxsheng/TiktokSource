package com.bytedance.im.core.internal.link.handler;

import X.InterfaceC20423614p5;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.SdkNetworkMetrics;
import com.bytedance.im.core.model.TraceStruct;

/* loaded from: classes37.dex */
public class SdkNetworkTraceInterceptor extends MultiInstanceBaseObject implements InterfaceC20423614p5 {
    public final SdkNetworkMetrics a;

    @Override // X.InterfaceC20423614p5
    public final void LLD(long j) {
    }

    @Override // X.InterfaceC20423614p5
    public final void LLJI(int i) {
    }

    @Override // X.InterfaceC20423614p5
    public final void LLJJIJI(int i) {
    }

    @Override // X.InterfaceC20423614p5
    public final void LLLI(long j) {
    }

    @Override // X.InterfaceC20423614p5
    public final void LLLLLLZZ(int i) {
    }

    @Override // X.InterfaceC20423614p5
    public final void LLZ(int i) {
    }

    @Override // X.InterfaceC20423614p5
    public final void R0(long j, TraceStruct traceStruct) {
    }

    @Override // X.InterfaceC20423614p5
    public final void f(int i) {
    }

    @Override // X.InterfaceC20423614p5
    public final void g0(int i, int i2, boolean z, boolean z2) {
    }

    @Override // X.InterfaceC20423614p5
    public final void u0() {
    }

    @Override // X.InterfaceC20423614p5
    public final void LLLLL() {
        SdkNetworkMetrics sdkNetworkMetrics = this.a;
        if (sdkNetworkMetrics != null) {
            sdkNetworkMetrics.LIZ = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void LLZL() {
        SdkNetworkMetrics sdkNetworkMetrics = this.a;
        if (sdkNetworkMetrics != null) {
            sdkNetworkMetrics.LIZLLL = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void LLZLL() {
        SdkNetworkMetrics sdkNetworkMetrics = this.a;
        if (sdkNetworkMetrics != null) {
            sdkNetworkMetrics.LIZIZ = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void g1() {
        SdkNetworkMetrics sdkNetworkMetrics = this.a;
        if (sdkNetworkMetrics != null) {
            sdkNetworkMetrics.LJ = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void R(long j) {
        this.a.LJFF = j;
    }

    @Override // X.InterfaceC20423614p5
    public final void Y0(long j) {
        SdkNetworkMetrics sdkNetworkMetrics = this.a;
        if (sdkNetworkMetrics != null && sdkNetworkMetrics.LJFF > 0) {
            sdkNetworkMetrics.LJI = j;
        }
    }

    @Override // X.InterfaceC20423614p5
    public final void c(int i) {
        SdkNetworkMetrics sdkNetworkMetrics = this.a;
        if (sdkNetworkMetrics != null) {
            sdkNetworkMetrics.LIZJ = System.currentTimeMillis();
        }
    }

    public SdkNetworkTraceInterceptor(IMSdkContext iMSdkContext, SdkNetworkMetrics sdkNetworkMetrics) {
        super(iMSdkContext);
        this.a = sdkNetworkMetrics;
    }
}
