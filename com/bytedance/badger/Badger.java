package com.bytedance.badger;

import X.C0UR2;
import X.C0VTD;
import X.C20305114Qk;
import X.InterfaceC2353421Gxd;
import X.InterfaceC2353431Gxe;
import android.content.Context;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class Badger implements IBadger, InterfaceC2353421Gxd {
    public static final Badger INSTANCE = new Badger();
    public final /* synthetic */ IBadger $$delegate_0;
    public final /* synthetic */ InterfaceC2353421Gxd $$delegate_1;

    @Override // X.InterfaceC2353421Gxd
    public boolean checkUnfinishedTasks() {
        return this.$$delegate_1.checkUnfinishedTasks();
    }

    @Override // com.bytedance.badger.IBadger
    public C0UR2 getBadgerReport(C20305114Qk c20305114Qk, int i) {
        return this.$$delegate_0.getBadgerReport(c20305114Qk, i);
    }

    @Override // com.bytedance.badger.IBadger
    public Context getContext() {
        return this.$$delegate_0.getContext();
    }

    @Override // com.bytedance.badger.IBadger
    public C0VTD getNetRequestInterface() {
        return this.$$delegate_0.getNetRequestInterface();
    }

    @Override // com.bytedance.badger.IBadger
    public InterfaceC2353421Gxd getNetworkHandler() {
        return this.$$delegate_0.getNetworkHandler();
    }

    @Override // X.InterfaceC2353421Gxd
    public void handleResponse(String str, List<Pair<String, String>> list, List<Pair<String, String>> list2) {
        this.$$delegate_1.handleResponse(str, list, list2);
    }

    @Override // com.bytedance.badger.IBadger
    public boolean init(InterfaceC2353431Gxe interfaceC2353431Gxe) {
        return this.$$delegate_0.init(interfaceC2353431Gxe);
    }

    @Override // com.bytedance.badger.IBadger
    public boolean initCore() {
        return this.$$delegate_0.initCore();
    }

    @Override // X.InterfaceC2353421Gxd
    public boolean invalidateRecord() {
        return this.$$delegate_1.invalidateRecord();
    }

    @Override // com.bytedance.badger.IBadger
    public boolean isInitialized() {
        return this.$$delegate_0.isInitialized();
    }

    @Override // X.InterfaceC2353421Gxd
    public void sendFollowUpRequest(C20305114Qk c20305114Qk, long j) {
        this.$$delegate_1.sendFollowUpRequest(c20305114Qk, j);
    }

    @Override // com.bytedance.badger.IBadger
    public void updateConfig(JSONObject jSONObject) {
        this.$$delegate_0.updateConfig(jSONObject);
    }

    public Badger() {
        Lazy lazy = BadgerKt.LIZIZ;
        KProperty[] kPropertyArr = BadgerKt.LIZ;
        this.$$delegate_0 = (IBadger) lazy.getValue();
        this.$$delegate_1 = ((IBadger) lazy.getValue()).getNetworkHandler();
    }
}
