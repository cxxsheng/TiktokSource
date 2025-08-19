package com.bytedance.pia.core.plugins;

import X.AbstractC2332661GCn;
import X.C19854212fR;
import X.C19869612hv;
import X.C1GBB;
import X.C1GBK;
import X.C2332391GBm;
import X.InterfaceC19854112fQ;
import Y.ARunnableS181S0200000_50;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ManifestPlugin extends AbstractC2332661GCn {
    public final AtomicReference<JsonObject> LIZJ;

    @Override // X.AbstractC2332661GCn
    public final String LIZ() {
        return "manifest";
    }

    @Override // X.AbstractC2332661GCn
    public final void LIZIZ() {
        JsonObject jsonObject;
        if (!this.LIZIZ.LIZLLL.LJI() || (jsonObject = (JsonObject) this.LIZIZ.LJIILL.LIZ("manifest", JsonObject.class)) == null) {
            return;
        }
        try {
            if (jsonObject.get("version").getAsString().equals(this.LIZIZ.LIZLLL.LJ())) {
                jsonObject.add("from", new JsonPrimitive("cache"));
                LJI(jsonObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.plu2.ManifestPlugin", "ini", "java/lang/Throwable", ProfileManager.VERSION);
            C1GBK.LIZJ("[Manifest] Get cached manifest version failed:", th);
        }
    }

    public ManifestPlugin(C2332391GBm c2332391GBm) {
        super(c2332391GBm);
        this.LIZJ = new AtomicReference<>(null);
    }

    public final void LJI(JsonObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        AtomicReference<JsonObject> atomicReference = this.LIZJ;
        while (!atomicReference.compareAndSet(null, jsonObject)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[manifest] use manifest:");
        sb.append(jsonObject);
        C1GBK.LJFF(StringBuilderCache.release(sb));
        this.LIZIZ.LJIIJJI("event-on-manifest-ready", jsonObject);
        AbstractC2332661GCn abstractC2332661GCnLJFF = this.LIZIZ.LJFF("pia_props");
        if (abstractC2332661GCnLJFF instanceof PiaPropsPlugin) {
            ((PiaPropsPlugin) abstractC2332661GCnLJFF).LIZJ.add("getManifest", new JsonPrimitive(jsonObject.toString()));
        }
    }

    @Override // X.AbstractC2332661GCn
    public final void onEvent(String str, Object... objArr) {
        InterfaceC19854112fQ interfaceC19854112fQ;
        C19854212fR pIAConfig;
        List<String> listLJFF;
        if ("event-on-manifest-in-html-ready".equals(str)) {
            Object obj = objArr[0];
            if (obj instanceof JsonObject) {
                if (this.LIZIZ.LIZLLL.LJI()) {
                    this.LIZIZ.LJIILL.LIZIZ("manifest", obj);
                }
                String url = this.LIZIZ.LJFF;
                Lazy<Settings> lazy = Settings.LJJIII;
                Intrinsics.checkNotNullParameter(url, "url");
                if (C19869612hv.LIZIZ() && (interfaceC19854112fQ = C1GBB.LIZJ) != null && (pIAConfig = interfaceC19854112fQ.getPIAConfig()) != null && (listLJFF = pIAConfig.LJFF()) != null && listLJFF.contains(url)) {
                    ThreadUtil.LIZLLL(new ARunnableS181S0200000_50(this, obj, 11));
                }
                LJI((JsonObject) obj);
            }
        }
    }
}
