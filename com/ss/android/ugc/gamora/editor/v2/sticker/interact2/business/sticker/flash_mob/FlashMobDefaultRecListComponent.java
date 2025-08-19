package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob;

import X.C743850Szs;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobDefaultRecListApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FlashMobDefaultRecListComponent extends LogicComponent<FlashMobDefaultRecListApi> implements FlashMobDefaultRecListApi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public boolean b;
    public boolean c;
    public String d;
    public String e;
    public final HashMap<String, FlashMobDefaultRecListApi.FlashMobRecList> f;
    public final MutableLiveData<FlashMobDefaultRecListApi.FlashMobRecList> g;
    public final MutableLiveData<Boolean> h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final String l;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.l;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobDefaultRecListApi
    public final MutableLiveData rS() {
        return this.g;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        super.onCreate();
        InteractStickerStruct interactStickerStructLJ = ((IEditDataDelegate) this.j.getValue()).LJZ().LJ();
        if (interactStickerStructLJ != null && (flashMobInfoStruct = interactStickerStructLJ.flashMobInfo) != null) {
            str = flashMobInfoStruct.text;
        } else {
            str = null;
        }
        this.d = str;
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinFromFlashMobTitle:");
        sb.append(this.d);
        c743850Szs.LJIILIIL("FlashMobRec", "onCreate", StringBuilderCache.release(sb));
        this.e = ((IEditDataDelegate) this.j.getValue()).LJLLL().LJIIIIZZ();
    }

    public FlashMobDefaultRecListComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.f = new HashMap<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = GamoraAlsExtKt.LIZ(this, InterfaceC730710Seg.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1169));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(393));
        this.l = "FlashMobDefaultRecListComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobDefaultRecListApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mJ0(final kotlin.jvm.functions.Function1 r22) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobDefaultRecListComponent.mJ0(kotlin.jvm.functions.Function1):void");
    }
}
