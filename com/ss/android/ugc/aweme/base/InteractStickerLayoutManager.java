package com.ss.android.ugc.aweme.base;

import X.AbstractC946720adP;
import X.C1338490kpI;
import X.C1338630kpW;
import X.C1347440l3j;
import X.C1665590tKs;
import X.C1665620tKv;
import X.C1666210tLs;
import X.C1666220tLt;
import X.C1666230tLu;
import X.C1666240tLv;
import X.C1666250tLw;
import X.C1666260tLx;
import X.C1666270tLy;
import X.C1666280tLz;
import X.C1666830tMs;
import X.C1666840tMt;
import X.C1666850tMu;
import X.C418520GMl;
import X.C946560ad9;
import X.C946570adA;
import X.C946580adB;
import X.C946590adC;
import X.C946600adD;
import X.C952700an3;
import X.InterfaceC1665500tKj;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.FlashMobFeedExperiment;
import com.ss.android.ugc.aweme.setting.HashTagStickerNewStyle;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.common.text.TextInteractStickerComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class InteractStickerLayoutManager {
    public final InteractStickerContainer LIZ;
    public InteractStickerParams LIZIZ;
    public final C1665620tKv LIZJ;
    public final Function0<Long> LIZLLL;
    public final List<AbstractC946720adP> LJ;
    public final Map<Integer, Class<? extends AbstractC946720adP>> LJFF;
    public final WeakHashMap<InterfaceC1665500tKj, C1665590tKs> LJI;
    public final List<InterfaceC1665500tKj> LJII;
    public Aweme LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final void LIZ() {
        Iterator<InterfaceC1665500tKj> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().S9();
        }
    }

    public final void LIZIZ() {
        boolean z;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InteractStickerLayoutManager#removeAllStickerViews] container != null ");
        if (this.LIZ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
        LIZ();
        ((ArrayList) this.LJII).clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
    }

    public InteractStickerLayoutManager(InteractStickerContainer container, InteractStickerParams interactStickerParams, C1665620tKv containerPosition, Function0<Long> curPosition) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(curPosition, "curPosition");
        this.LIZ = container;
        this.LIZIZ = interactStickerParams;
        this.LIZJ = containerPosition;
        this.LIZLLL = curPosition;
        this.LJ = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJFF = linkedHashMap;
        this.LJI = new WeakHashMap<>();
        this.LJII = new ArrayList();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 153));
        linkedHashMap.put(16, C1666850tMu.class);
        linkedHashMap.put(4, C1666840tMt.class);
        linkedHashMap.put(17, C1666830tMs.class);
        linkedHashMap.put(3, C1666280tLz.class);
        linkedHashMap.put(11, C946580adB.class);
        linkedHashMap.put(29, C946590adC.class);
        linkedHashMap.put(22, C946570adA.class);
        linkedHashMap.put(1, C1666230tLu.class);
        linkedHashMap.put(9, C1666250tLw.class);
        linkedHashMap.put(12, C1666250tLw.class);
        linkedHashMap.put(8, C1666260tLx.class);
        linkedHashMap.put(14, C1666240tLv.class);
        linkedHashMap.put(13, TextInteractStickerComponent.class);
        linkedHashMap.put(15, C1666270tLy.class);
        linkedHashMap.put(23, C1666270tLy.class);
        linkedHashMap.put(20, C1666210tLs.class);
        linkedHashMap.put(2, C1666220tLt.class);
        linkedHashMap.put(21, C946560ad9.class);
        linkedHashMap.put(25, C952700an3.class);
        linkedHashMap.put(26, C946600adD.class);
        if (FlashMobFeedExperiment.enable()) {
            linkedHashMap.put(24, C1338490kpI.class);
        }
        if (HashTagStickerNewStyle.getEnable()) {
            linkedHashMap.put(30, C1338630kpW.class);
        }
        linkedHashMap.put(27, C1347440l3j.class);
    }
}
