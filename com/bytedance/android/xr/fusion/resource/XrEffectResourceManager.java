package com.bytedance.android.xr.fusion.resource;

import X.C0GDR;
import X.C1823180xR3;
import X.C1823200xR5;
import X.InterfaceC1813020xAf;
import X.InterfaceC1823210xR6;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrEffectResourceManager {
    public static final C1823180xR3 LJ = new C1823180xR3();
    public static volatile XrEffectResourceManager LJFF;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(139));
    public final HashMap<String, List<InterfaceC1823210xR6>> LIZIZ = new HashMap<>();
    public final CopyOnWriteArrayList<InterfaceC1813020xAf> LIZJ = new CopyOnWriteArrayList<>();
    public final C1823200xR5 LIZLLL = new IFetchEffectChannelListener() { // from class: X.0xR5
        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
        public final void onFail(ExceptionResult exceptionResult) {
            Iterator<InterfaceC1813020xAf> it = this.LIZ.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().onFailed(String.valueOf(exceptionResult));
            }
        }

        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
        public final void onSuccess(EffectChannelResponse effectChannelResponse) {
            EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
            if (effectChannelResponse2 != null) {
                if (Lists.isEmpty(effectChannelResponse2.getCategoryResponseList()) && Lists.isEmpty(effectChannelResponse2.getAllCategoryEffects())) {
                    return;
                }
                Iterator<InterfaceC1813020xAf> it = this.LIZ.LIZJ.iterator();
                while (it.hasNext()) {
                    it.next().onSucceed(effectChannelResponse2.getAllCategoryEffects());
                }
            }
        }
    };

    public final C0GDR LIZLLL() {
        return (C0GDR) this.LIZ.getValue();
    }

    public final void LIZ(final String panel) {
        EffectManager effectManager;
        Intrinsics.checkNotNullParameter(panel, "panel");
        C0GDR c0gdrLIZLLL = LIZLLL();
        if (c0gdrLIZLLL != null && (effectManager = c0gdrLIZLLL.getEffectManager()) != null) {
            effectManager.checkPanelIsUpdate(panel, new ICheckChannelListener() { // from class: X.0xR7
                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelSuccess(boolean z) {
                    this.LIZ.LIZIZ(panel, z);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelFailed(ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.LIZ.LIZIZ(panel, false);
                }
            });
        }
    }

    public final void LIZIZ(String str, boolean z) {
        EffectManager effectManager;
        EffectManager effectManager2;
        EffectManager effectManager3;
        if (XQContextImpl.LJIIIIZZ().isNetworkAvailable()) {
            if (z) {
                C0GDR c0gdrLIZLLL = LIZLLL();
                if (c0gdrLIZLLL != null && (effectManager3 = c0gdrLIZLLL.getEffectManager()) != null) {
                    effectManager3.fetchEffectList(str, false, (IFetchEffectChannelListener) this.LIZLLL);
                    return;
                }
                return;
            }
            C0GDR c0gdrLIZLLL2 = LIZLLL();
            if (c0gdrLIZLLL2 == null || (effectManager2 = c0gdrLIZLLL2.getEffectManager()) == null) {
                return;
            }
            effectManager2.fetchEffectListFromCache(str, this.LIZLLL);
            return;
        }
        C0GDR c0gdrLIZLLL3 = LIZLLL();
        if (c0gdrLIZLLL3 == null || (effectManager = c0gdrLIZLLL3.getEffectManager()) == null) {
            return;
        }
        effectManager.fetchEffectListFromCache(str, this.LIZLLL);
    }

    public final synchronized void LIZJ(final Effect effect, InterfaceC1823210xR6 listener) {
        EffectManager effectManager;
        EffectManager effectManager2;
        EffectManager effectManager3;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0GDR c0gdrLIZLLL = LIZLLL();
        if (c0gdrLIZLLL != null && (effectManager3 = c0gdrLIZLLL.getEffectManager()) != null && effectManager3.isEffectDownloaded(effect)) {
            listener.LIZLLL(effect);
            return;
        }
        C0GDR c0gdrLIZLLL2 = LIZLLL();
        if (c0gdrLIZLLL2 != null && (effectManager2 = c0gdrLIZLLL2.getEffectManager()) != null && effectManager2.isEffectDownloading(effect)) {
            List<InterfaceC1823210xR6> list = this.LIZIZ.get(effect.getEffectId());
            if (list != null && !list.isEmpty()) {
                List<InterfaceC1823210xR6> list2 = this.LIZIZ.get(effect.getEffectId());
                if (list2 != null) {
                    list2.add(listener);
                }
            } else {
                this.LIZIZ.put(effect.getEffectId(), CollectionsKt__CollectionsKt.arrayListOf(listener));
            }
            return;
        }
        this.LIZIZ.put(effect.getEffectId(), CollectionsKt__CollectionsKt.arrayListOf(listener));
        C0GDR c0gdrLIZLLL3 = LIZLLL();
        if (c0gdrLIZLLL3 != null && (effectManager = c0gdrLIZLLL3.getEffectManager()) != null) {
            effectManager.fetchEffect(effect, new IEffectDownloadProgressListener() { // from class: X.0xR4
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                    List<InterfaceC1823210xR6> list3 = this.LIZ.LIZIZ.get(effect.getEffectId());
                    if (list3 != null) {
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1823210xR6) it.next()).onStart();
                        }
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Effect effect3 = effect2;
                    List<InterfaceC1823210xR6> list3 = this.LIZ.LIZIZ.get(effect.getEffectId());
                    if (list3 != null) {
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1823210xR6) it.next()).LIZLLL(effect3);
                        }
                    }
                    List<InterfaceC1823210xR6> list4 = this.LIZ.LIZIZ.get(effect.getEffectId());
                    if (list4 != null) {
                        list4.clear();
                    }
                    this.LIZ.LIZIZ.remove(effect.getEffectId());
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    List<InterfaceC1823210xR6> list3 = this.LIZ.LIZIZ.get(effect.getEffectId());
                    if (list3 != null) {
                        for (InterfaceC1823210xR6 interfaceC1823210xR6 : list3) {
                            String msg = e.getMsg();
                            Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
                            interfaceC1823210xR6.LIZJ(effect2, msg);
                        }
                    }
                    List<InterfaceC1823210xR6> list4 = this.LIZ.LIZIZ.get(effect.getEffectId());
                    if (list4 != null) {
                        list4.clear();
                    }
                    this.LIZ.LIZIZ.remove(effect.getEffectId());
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect2, int i, long j) {
                    List<InterfaceC1823210xR6> list3 = this.LIZ.LIZIZ.get(effect.getEffectId());
                    if (list3 != null) {
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1823210xR6) it.next()).LIZIZ(i);
                        }
                    }
                }
            });
        }
    }
}
