package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.compose;

import X.C418520GMl;
import X.C735590SmY;
import X.C737430SpW;
import X.C742300SxN;
import X.C742310SxO;
import X.C742320SxP;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC735510SmQ;
import X.InterfaceC739900StV;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.list.PoiStickerStyleCache;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PoiStickerStyleComposeComponent extends LogicComponent<InterfaceC735510SmQ> implements InterfaceC735510SmQ, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public C742320SxP d;
    public final Lazy e;
    public final PoiStickerStyleComposeComponent f;
    public final String g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final Map<String, C742320SxP> t0() {
        return (Map) this.c.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C742310SxO[] c742310SxOArrLIZ = C742300SxN.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PoiStickerStyleComposeComponent:fetchDefaultStyle] size: ");
        sb.append(c742310SxOArrLIZ.length);
        sb.append(", configBundle: ");
        sb.append(c742310SxOArrLIZ);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        ALambdaS490S0200000_17 aLambdaS490S0200000_17 = new ALambdaS490S0200000_17(c742310SxOArrLIZ, this, 467);
        ArrayList arrayList = new ArrayList();
        for (C742310SxO c742310SxO : c742310SxOArrLIZ) {
            String strLIZIZ = c742310SxO.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                arrayList.add(c742310SxO.LIZIZ());
                String strLIZ = c742310SxO.LIZ();
                if (strLIZ != null && strLIZ.length() != 0) {
                    arrayList.add(c742310SxO.LIZ());
                }
                String strLIZJ = c742310SxO.LIZJ();
                if (strLIZJ != null && strLIZJ.length() != 0) {
                    arrayList.add(c742310SxO.LIZJ());
                }
            }
        }
        Lazy lazy = PoiStickerStyleCache.LIZ;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj = ((HashMap) PoiStickerStyleCache.LIZ.getValue()).get(it.next());
            if (obj != null) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.size() == arrayList.size()) {
            aLambdaS490S0200000_17.invoke(arrayList2);
            return;
        }
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PoiStickerStyleComposeComponent.kt, fetchDefaultStyle, sticker load, toDownloadList=");
        sb2.append(arrayList);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb2));
    }

    public PoiStickerStyleComposeComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = GamoraAlsExtKt.LIZ(this, InterfaceC739900StV.class);
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(403));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(402));
        this.f = this;
        this.g = "PoiStickerStyleComposeComponent";
    }

    public final Effect s0(Effect effect) {
        Effect effect2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PoiStickerStyleComposeComponent:ensureEffect] select: ");
        sb.append(effect);
        sb.append(", default: ");
        C742320SxP c742320SxP = this.d;
        if (c742320SxP != null) {
            effect2 = c742320SxP.LIZ;
        } else {
            effect2 = null;
        }
        sb.append(effect2);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        if (effect == null) {
            C742320SxP c742320SxP2 = this.d;
            if (c742320SxP2 == null) {
                return null;
            }
            return c742320SxP2.LIZIZ;
        }
        return effect;
    }

    @Override // X.InterfaceC735510SmQ
    public final C735590SmY u21(Effect effect, String str) {
        if (str == null) {
            return null;
        }
        return u0(s0(effect), null, str);
    }

    @Override // X.InterfaceC735510SmQ
    public final C735590SmY Zg0(Effect effect, C735590SmY c735590SmY, String str) {
        if (c735590SmY == null) {
            return null;
        }
        Effect effectS0 = s0(effect);
        if (str == null && (str = c735590SmY.LIZLLL()) == null) {
            str = "";
        }
        return u0(effectS0, c735590SmY, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C735590SmY u0(com.ss.android.ugc.effectmanager.effect.model.Effect r19, X.C735590SmY r20, java.lang.String r21) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.compose.PoiStickerStyleComposeComponent.u0(com.ss.android.ugc.effectmanager.effect.model.Effect, X.0SmY, java.lang.String):X.0SmY");
    }
}
