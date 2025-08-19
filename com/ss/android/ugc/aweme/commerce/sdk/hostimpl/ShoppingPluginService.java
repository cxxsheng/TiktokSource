package com.ss.android.ugc.aweme.commerce.sdk.hostimpl;

import X.C1033470ctK;
import X.C1281390jLC;
import X.C1A9S;
import X.C1B0P;
import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C2320021Fkr;
import X.C618430O7i;
import X.InterfaceC2320041Fkt;
import X.InterfaceC618370O7c;
import X.InterfaceC618470O7m;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECNewHostJsbRegisterAB;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class ShoppingPluginService implements InterfaceC618370O7c {
    @Override // X.InterfaceC618370O7c
    public String getPluginPackageName() {
        return "com.bytedance.android.shopping.lite";
    }

    @Override // X.InterfaceC618370O7c
    public boolean isPluginEnv() {
        return true;
    }

    @Override // X.InterfaceC618370O7c
    public boolean enableNewHostJsbRegister() {
        return ((Boolean) ECNewHostJsbRegisterAB.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC618370O7c
    public boolean isPluginInstalled() {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled("com.bytedance.android.shopping.lite");
    }

    @Override // X.InterfaceC618370O7c
    public boolean isPluginLoaded() {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginLoaded("com.bytedance.android.shopping.lite");
    }

    @Override // X.InterfaceC618370O7c
    public boolean load() {
        return OldPluginService.createIPluginServicebyMonsterPlugin(false).load("com.bytedance.android.shopping.lite");
    }

    @Override // X.InterfaceC618370O7c
    public boolean isDependPluginLoaded() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (!iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("m.l.lynx.svs.impl") || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("m.l.live.plugin") || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded("m.l.plugin.veffect_engine")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC618370O7c
    public void downloadAndInstallImmediately(C1033470ctK snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        synchronized (C1B0P.LIZ) {
            HashMap<C1033470ctK, C1281390jLC> map = C1B0P.LIZIZ;
            C1B0P.LIZ(snapshot, map.get(snapshot));
            map.remove(snapshot);
        }
    }

    @Override // X.InterfaceC618370O7c
    public void downloadAndInstall(C1033470ctK c1033470ctK) {
        if (c1033470ctK != null) {
            synchronized (C1B0P.LIZ) {
                HashMap<C1033470ctK, C1281390jLC> map = C1B0P.LIZIZ;
                C1B0P.LIZ(c1033470ctK, map.get(c1033470ctK));
                map.remove(c1033470ctK);
            }
            return;
        }
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = "com.bytedance.android.shopping.lite";
        c2219431Bn0.LIZJ = true;
        c2219431Bn0.LIZLLL = false;
        c2219431Bn0.LJII = "shopping_boot";
        iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, X.0O7i] */
    @Override // X.InterfaceC618370O7c
    public void init(final InterfaceC618470O7m stateCallback) {
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new C618430O7i("com.bytedance.android.shopping.lite", 126);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ((CopyOnWriteArrayList) C2320021Fkr.LIZ().LIZIZ).add(new InterfaceC2320041Fkt() { // from class: X.1Fkq
                /* JADX WARN: Type inference failed for: r0v11, types: [T, X.0O7i] */
                /* JADX WARN: Type inference failed for: r0v15, types: [T, X.0O7i] */
                /* JADX WARN: Type inference failed for: r0v20, types: [T, X.0O7i] */
                /* JADX WARN: Type inference failed for: r0v25, types: [T, X.0O7i] */
                /* JADX WARN: Type inference failed for: r0v29, types: [T, X.0O7i] */
                /* JADX WARN: Type inference failed for: r0v3, types: [T, X.0O7i] */
                /* JADX WARN: Type inference failed for: r0v7, types: [T, X.0O7i] */
                @Override // X.InterfaceC2320041Fkt
                public final void LIZ(C2320001Fkp c2320001Fkp) {
                    if (!Intrinsics.areEqual(c2320001Fkp.LIZ, "com.bytedance.android.shopping.lite")) {
                    }
                    switch (c2320001Fkp.LIZJ) {
                        case 2:
                            Ref.ObjectRef<C618430O7i> objectRef2 = objectRef;
                            C618430O7i c618430O7i = objectRef2.element;
                            int i = c2320001Fkp.LIZIZ;
                            long j = c2320001Fkp.LIZLLL;
                            long j2 = c2320001Fkp.LJ;
                            objectRef2.element = C618430O7i.LIZ(c618430O7i, i, 2, j, j2, j2 / j, c2320001Fkp.LJFF, 1);
                            stateCallback.LIZ(objectRef.element);
                            break;
                        case 3:
                            Ref.ObjectRef<C618430O7i> objectRef3 = objectRef;
                            C618430O7i c618430O7i2 = objectRef3.element;
                            int i2 = c2320001Fkp.LIZIZ;
                            long j3 = c2320001Fkp.LIZLLL;
                            long j4 = c2320001Fkp.LJ;
                            objectRef3.element = C618430O7i.LIZ(c618430O7i2, i2, 3, j3, j4, j4 / j3, c2320001Fkp.LJFF, 1);
                            stateCallback.LIZ(objectRef.element);
                            break;
                        case 4:
                            Ref.ObjectRef<C618430O7i> objectRef4 = objectRef;
                            objectRef4.element = C618430O7i.LIZ(objectRef4.element, c2320001Fkp.LIZIZ, 4, 0L, 0L, 0.0f, 0L, BuildConfig.VERSION_CODE);
                            stateCallback.LIZ(objectRef.element);
                            break;
                        case 5:
                            Ref.ObjectRef<C618430O7i> objectRef5 = objectRef;
                            objectRef5.element = C618430O7i.LIZ(objectRef5.element, c2320001Fkp.LIZIZ, 5, 0L, 0L, 0.0f, 0L, BuildConfig.VERSION_CODE);
                            stateCallback.LIZ(objectRef.element);
                            break;
                        case 6:
                            Ref.ObjectRef<C618430O7i> objectRef6 = objectRef;
                            objectRef6.element = C618430O7i.LIZ(objectRef6.element, c2320001Fkp.LIZIZ, 6, 0L, 0L, 0.0f, 0L, BuildConfig.VERSION_CODE);
                            stateCallback.LIZ(objectRef.element);
                            break;
                        case 7:
                        case 9:
                            Ref.ObjectRef<C618430O7i> objectRef7 = objectRef;
                            objectRef7.element = C618430O7i.LIZ(objectRef7.element, c2320001Fkp.LIZIZ, 7, 0L, 0L, 0.0f, 0L, BuildConfig.VERSION_CODE);
                            stateCallback.LIZ(objectRef.element);
                            break;
                        case 8:
                        default:
                            Ref.ObjectRef<C618430O7i> objectRef8 = objectRef;
                            objectRef8.element = C618430O7i.LIZ(objectRef8.element, c2320001Fkp.LIZIZ, 1, 0L, 0L, 0.0f, 0L, BuildConfig.VERSION_CODE);
                            stateCallback.LIZ(objectRef.element);
                            break;
                    }
                }
            });
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // X.InterfaceC618370O7c
    public void onUserTrackStart(C1033470ctK snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        C1281390jLC c1281390jLC = new C1281390jLC(snapshot.LIZIZ, snapshot.LIZJ, snapshot.LIZLLL);
        if (!OldPluginService.createIPluginServicebyMonsterPlugin(false).checkPluginInstalled("com.bytedance.android.shopping.lite")) {
            C1B0P.LIZIZ.put(snapshot, c1281390jLC);
        }
        switch (C1A9S.LIZ[snapshot.LIZ.ordinal()]) {
            case 1:
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.bytedance.android.shopping.lite"}, c1281390jLC);
                return;
            case 2:
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.bytedance.android.shopping.lite"}, c1281390jLC);
                return;
            case 3:
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.bytedance.android.shopping.lite"}, c1281390jLC);
                return;
            case 4:
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.bytedance.android.shopping.lite"}, c1281390jLC);
                return;
            case 5:
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.bytedance.android.shopping.lite"}, c1281390jLC);
                return;
            case 6:
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.bytedance.android.shopping.lite"}, c1281390jLC);
                return;
            case 7:
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.bytedance.android.shopping.lite"}, c1281390jLC);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // X.InterfaceC618370O7c
    public void reportPluginsEnter(C1033470ctK ecSnapshot, boolean z) {
        Intrinsics.checkNotNullParameter(ecSnapshot, "ecSnapshot");
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsEnter(new String[]{"com.bytedance.android.shopping.lite"}, new C1281390jLC(ecSnapshot.LIZIZ, ecSnapshot.LIZJ, ecSnapshot.LIZLLL), z);
    }
}
