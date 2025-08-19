package com.ss.android.ugc.pendant_base.impl;

import X.C1128530fMe;
import X.C1129410fO4;
import X.C1129430fO6;
import X.InterfaceC1129470fOA;
import X.InterfaceC1129490fOC;
import X.InterfaceC929120aB1;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter;
import com.ss.android.ugc.pendant_base.presenter.TopViewPresenter;
import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
import com.ss.android.ugc.pendant_base.presenter.gift.NewGiftPendantPresenter;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantFactoryImpl implements IPendantFactory {
    public static final ConcurrentHashMap<String, BasePendantPresenter> LIZ = new ConcurrentHashMap<>();
    public static volatile PendantFactoryImpl LIZIZ;

    public static PendantFactoryImpl LJIIIIZZ() {
        if (LIZIZ == null) {
            synchronized (PendantFactoryImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PendantFactoryImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final IVideoPendant LIZIZ() {
        IPendant iPendantLIZ = LIZ("watchVideo");
        if (iPendantLIZ instanceof IVideoPendant) {
            return (IVideoPendant) iPendantLIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final InterfaceC929120aB1 LIZJ() {
        IPendant iPendantLIZ = LIZ("watchTopView");
        if (iPendantLIZ instanceof InterfaceC929120aB1) {
            return (InterfaceC929120aB1) iPendantLIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final InterfaceC1129490fOC LJ() {
        IPendant iPendantLIZ = LIZ("newGift");
        if (iPendantLIZ instanceof InterfaceC1129490fOC) {
            return (InterfaceC1129490fOC) iPendantLIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final Set<IPendant> LJFF() {
        Collection<BasePendantPresenter> collectionValues = LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toSet(collectionValues);
    }

    public static IPendantFactory LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPendantFactory.class, false);
        if (serviceFromMap != null) {
            return (IPendantFactory) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final void LJI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removePendantFromMap");
        sb.append(key);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1128530fMe.LIZJ("pendantlog", msg);
        LIZ.remove(key);
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final IPendant LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, BasePendantPresenter> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(key)) {
            BasePendantPresenter basePendantPresenter = concurrentHashMap.get(key);
            Intrinsics.checkNotNull(basePendantPresenter);
            return basePendantPresenter;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can't find ");
        sb.append(key);
        sb.append(" impl:");
        C1128530fMe.LIZJ("PendantFactory", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("processName:");
        sb2.append(ToolUtils.getCurProcessName(AppContextManager.INSTANCE.getApplicationContext()));
        C1128530fMe.LIZJ("PendantFactory", StringBuilderCache.release(sb2));
        return null;
    }

    @Override // com.ss.android.ugc.pendant.IPendantFactory
    public final IPendant LIZLLL(final C1129430fO6 pipelineConfig, final String key) {
        C1129430fO6 c1129430fO6B;
        BasePendantPresenter videoCountPresenter;
        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, BasePendantPresenter> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey(key)) {
            int i = C1129410fO4.LIZ[pipelineConfig.LIZ.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            videoCountPresenter = new BasePendantPresenter(pipelineConfig, key);
                        } else {
                            videoCountPresenter = new NewGiftPendantPresenter(pipelineConfig, key);
                        }
                    } else {
                        videoCountPresenter = new TopViewPresenter(pipelineConfig, key);
                    }
                } else {
                    videoCountPresenter = new VideoCountPresenter(pipelineConfig, key);
                }
            } else {
                videoCountPresenter = new BasePendantPresenter(pipelineConfig, key) { // from class: X.0fOK
                    public final String o;
                    public final C1129430fO6 p;

                    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter, X.AbstractC1130810fQK
                    public final String LLZLLLL() {
                        return this.o;
                    }

                    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
                    public final C1129430fO6 b() {
                        return this.p;
                    }

                    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
                    public final void c() {
                        InterfaceC1129440fO7 interfaceC1129440fO7 = this.p.LIZJ;
                        if (interfaceC1129440fO7 instanceof InterfaceC1129580fOL) {
                            Intrinsics.checkNotNull(interfaceC1129440fO7, "null cannot be cast to non-null type com.ss.android.ugc.pendant.pipline.ICoolDownTimerPipeline");
                            ((InterfaceC1129580fOL) interfaceC1129440fO7).LJII();
                        } else {
                            super.c();
                        }
                    }

                    @Override // com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter
                    public final void d(InterfaceC1130900fQT view) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        View.OnClickListener onClickListener = this.p.LIZ.LJIILL;
                        if (onClickListener != null) {
                            view.setOnContentClickListener(onClickListener);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(pipelineConfig, key);
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
                        this.o = key;
                        this.p = pipelineConfig;
                    }
                };
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addPendantFromMap");
            sb.append(key);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            C1128530fMe.LIZJ("pendantlog", msg);
            concurrentHashMap.put(key, videoCountPresenter);
            C1128530fMe.LIZ("create pendant with config");
        } else {
            BasePendantPresenter basePendantPresenter = concurrentHashMap.get(key);
            if (basePendantPresenter != null && (c1129430fO6B = basePendantPresenter.b()) != null) {
                InterfaceC1129470fOA interfaceC1129470fOA = pipelineConfig.LIZIZ;
                Intrinsics.checkNotNullParameter(interfaceC1129470fOA, "<set-?>");
                c1129430fO6B.LIZIZ = interfaceC1129470fOA;
            }
            C1128530fMe.LIZ("create pendant without config");
        }
        BasePendantPresenter basePendantPresenter2 = concurrentHashMap.get(key);
        Intrinsics.checkNotNull(basePendantPresenter2);
        return basePendantPresenter2;
    }
}
