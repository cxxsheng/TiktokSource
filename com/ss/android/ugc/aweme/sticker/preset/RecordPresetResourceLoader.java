package com.ss.android.ugc.aweme.sticker.preset;

import X.C0G7Y;
import X.C0GDR;
import X.C0GU1;
import X.C0R63;
import X.C0R9W;
import X.C0RHL;
import X.C0RIN;
import X.C0RQ4;
import X.C0RQ5;
import X.C0RQD;
import X.C0RQE;
import X.C0RQF;
import X.C0RQG;
import X.C0RQJ;
import X.C0RQU;
import X.C0RQV;
import X.C0RQX;
import X.C0RVN;
import X.C0RVP;
import X.C0RWJ;
import X.C1339120kqJ;
import X.C1DR4;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C414600G7j;
import X.C414940G8r;
import X.C418520GMl;
import X.C418540GMn;
import X.C428370GkC;
import X.C432510Gqs;
import X.C679170Qdk;
import X.C699650RPs;
import X.C699860RQn;
import X.C700060RRh;
import X.C701110RVi;
import X.C701330RWe;
import X.C701690RXo;
import X.InterfaceC2259851DQm;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import X.InterfaceC688810QtI;
import X.InterfaceC690230Qva;
import X.InterfaceC690670QwI;
import X.InterfaceC690730QwO;
import X.InterfaceC699710RPy;
import X.InterfaceC700100RRl;
import X.InterfaceC700130RRo;
import X.InterfaceC708950Rkg;
import X.InterfaceC722480SFn;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musicStream.EffectMusicUseStreamDownload;
import com.ss.android.ugc.aweme.property.EffectFollowupInheritMusic;
import com.ss.android.ugc.aweme.property.MultiLoraExp;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEffect;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.PropFollowRecordMusicNameFix;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ListUtilForJavaKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.StickerMusicFetcherImpl;
import com.ss.android.ugc.aweme.sticker.handler.EffectUGCDataHandler;
import com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader;
import com.ss.android.ugc.aweme.sticker.preset.effectugc.EffectUGCDownloader;
import com.ss.android.ugc.aweme.sticker.preset.presetOpti.StickerPresetOptimizeExperiment;
import com.ss.android.ugc.aweme.sticker.preset.presetOpti.StickerPresetOptimizeKeva;
import com.ss.android.ugc.aweme.sticker.repository.api.util.StickerFileFunctions;
import com.ss.android.ugc.aweme.sticker.types.DiyPropParser;
import com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.ugc.aweme.creation.camera.AutoPlayType;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS11S0401000_9;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS145S1200000_16;
import kotlin.jvm.internal.ALambdaS192S1100000_16;
import kotlin.jvm.internal.ALambdaS24S0600000_16;
import kotlin.jvm.internal.ALambdaS28S0500000_16;
import kotlin.jvm.internal.ALambdaS3S1300100_9;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes9.dex */
public final class RecordPresetResourceLoader implements C0RVN, ByteXGenericLifecycleObserver {
    public boolean A;
    public final Bundle B;
    public final Lazy C;
    public final Lazy D;
    public String E;
    public String F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC688810QtI f12795J;
    public C0RQ4 K;
    public final C0RQJ L;
    public final AppCompatActivity a;
    public final Intent b;
    public final LifecycleOwner c;
    public final InterfaceC687550QrG d;
    public final C0RHL e;
    public final C0GDR f;
    public final ShortVideoContext g;
    public final InterfaceC688550Qss h;
    public final C0RWJ i;
    public final ObjectContainer j;
    public final Function0<Boolean> k;
    public final Function0<EffectUGCDownloader> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12796m;
    public final ConcurrentHashMap<String, Integer> n;
    public final ArrayList<C0RQE> o;
    public boolean p;
    public boolean q;
    public boolean r;
    public InterfaceC708950Rkg s;

    /* renamed from: t, reason: collision with root package name */
    public Effect f12797t;
    public boolean u;
    public boolean v;
    public Effect w;
    public Effect x;
    public boolean y;
    public AVMusic z;

    @Override // X.C0RVN
    public final void LIZIZ() {
        this.w = null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C0RVN
    public final Effect LIZ() {
        return this.w;
    }

    public final C0RQD LJIILL() {
        return (C0RQD) this.f12796m.getValue();
    }

    public final void LJ() {
        if (!this.v && !this.p) {
            Integer num = this.n.get("effect");
            if (num != null && num.intValue() == 100) {
                return;
            }
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "RecordPresetLoader : cancel");
            this.p = true;
            LJII();
            this.w = this.f12797t;
            this.f12797t = null;
        }
    }

    public final void LJFF() {
        Integer num = this.n.get("music");
        if (num != null && num.intValue() == 100) {
            return;
        }
        this.q = true;
        MusicServiceV2Impl.LIZJ().LJIILIIL(this.E);
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "RecordPresetLoader : cancelMusic success");
    }

    public final void LJII() {
        InterfaceC690230Qva interfaceC690230Qva;
        ObjectContainer objectContainer;
        InterfaceC690730QwO interfaceC690730QwO;
        InterfaceC690670QwI interfaceC690670QwIDW;
        ObjectContainer objectContainer2 = this.j;
        if (objectContainer2 != null && (interfaceC690230Qva = (InterfaceC690230Qva) ObjectContainerExtensionsKt.LIZ(objectContainer2, InterfaceC690230Qva.class)) != null && (objectContainer = interfaceC690230Qva.getObjectContainer()) != null && (interfaceC690730QwO = (InterfaceC690730QwO) objectContainer.LJIILIIL(null, InterfaceC690730QwO.class)) != null && (interfaceC690670QwIDW = interfaceC690730QwO.dW()) != null) {
            interfaceC690670QwIDW.j8();
        }
        if (!this.r) {
            return;
        }
        LJIILL().dismissLoading();
        this.r = false;
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "RecordPresetLoader : dismissLoading");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029 A[PHI: r2
      0x0029: PHI (r2v1 X.0QtI) = (r2v0 X.0QtI), (r2v4 X.0QtI) binds: [B:3:0x0002, B:13:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC688810QtI LJIILJJIL() {
        /*
            r3 = this;
            X.0QtI r2 = r3.f12795J
            if (r2 != 0) goto L29
            com.bytedance.objectcontainer.ObjectContainer r1 = r3.j
            r2 = 0
            if (r1 == 0) goto L2f
            java.lang.Class<X.0Qva> r0 = X.InterfaceC690230Qva.class
            java.lang.Object r0 = r1.LJIILIIL(r2, r0)
            X.0Qva r0 = (X.InterfaceC690230Qva) r0
            if (r0 == 0) goto L2f
            com.bytedance.objectcontainer.ObjectContainer r1 = r0.getObjectContainer()
            if (r1 == 0) goto L2f
            java.lang.Class<X.0QoS> r0 = X.InterfaceC685810QoS.class
            java.lang.Object r0 = r1.LJIILIIL(r2, r0)
            X.0QoS r0 = (X.InterfaceC685810QoS) r0
            if (r0 == 0) goto L2f
            X.0QtI r2 = r0.IH0()
            if (r2 == 0) goto L2f
        L29:
            X.0QtI r0 = r3.f12795J
            if (r0 != 0) goto L2f
            r3.f12795J = r2
        L2f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader.LJIILJJIL():X.0QtI");
    }

    public final void LJIJJLI() {
        if (!this.p && !this.v) {
            if (this.r) {
                LJIILL().hide();
            }
            Effect effect = this.f12797t;
            if (effect != null) {
                this.x = effect;
                this.w = effect;
            }
            this.A = true;
            return;
        }
        this.A = true;
    }

    public final void LJIL() {
        if (!this.p && !this.v) {
            if (this.r) {
                LJIILL().show();
            } else {
                Effect effect = this.x;
                if (effect != null) {
                    this.w = null;
                    LIZJ(effect);
                }
                this.v = true;
            }
            this.A = false;
            return;
        }
        this.A = false;
    }

    public final void LJJIFFI() {
        if (this.r) {
            ShortVideoContext shortVideoContext = this.g;
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            CreativeMonitorExperiment.LJII("loading_window_close", new ALambdaS141S1100000_16(shortVideoContext, "record_video", 48));
        }
        LJII();
        this.G = true;
        this.H = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LJ();
        C2317371Fga.LJII.LJIILIIL(null);
        C428370GkC.LIZJ(this);
        this.c.getLifecycle().removeObserver(this);
        C0RQ4 c0rq4 = this.K;
        if (c0rq4 != null) {
            NetworkStateManager.getInstance().unRegisterChangeListener(c0rq4);
        }
        this.K = null;
        ((LinkedHashMap) EffectUGCDataHandler.k).clear();
    }

    public final void LJJIII(boolean z) {
        LJ();
        this.p = false;
        if (z) {
            this.o.clear();
            this.y = false;
        }
    }

    @Subscribe
    public final void onEnterEditPage(C0RQV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.G = false;
        LJFF();
        LJ();
    }

    public final void LJI(boolean z) {
        if (z) {
            LJIILL().startAnimation();
        } else {
            LJIILL().stopAnimation();
        }
    }

    public final void LJIIL(RecordPresetResource recordPresetResource) {
        List<Effect> compatEffectList = recordPresetResource.getCompatEffectList();
        if (compatEffectList != null && !compatEffectList.isEmpty()) {
            LJIIJ(compatEffectList);
        } else {
            LJII();
        }
    }

    public final void LJIIZILJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (this.e != null) {
            InterfaceC688550Qss interfaceC688550Qss = this.h;
            if (interfaceC688550Qss != null) {
                interfaceC688550Qss.S30(effect);
                return;
            }
            return;
        }
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118ac5, this.a);
    }

    public final boolean LJJIIJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (this.g.LJLLLL() && !C0RQX.LJIILJJIL(effect)) {
            return true;
        }
        return false;
    }

    public final void LJIILLIIL(Effect effect) {
        InterfaceC688550Qss interfaceC688550Qss;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (C701330RWe.LJJJLL(this.g)) {
            if (this.e != null && (interfaceC688550Qss = this.h) != null) {
                interfaceC688550Qss.xE0(effect);
                return;
            }
            return;
        }
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112a8a, this.a);
    }

    @Subscribe
    public final void onBackToRecordPage(C0RIN event) {
        Effect effect;
        Intrinsics.checkNotNullParameter(event, "event");
        RecordPresetResource recordPresetResource = this.g.L1;
        if (recordPresetResource != null && recordPresetResource.containsEffect() && (effect = this.f12797t) != null && this.f.LJIJJ(effect)) {
            LIZJ(effect);
        }
    }

    public final void LJIIIIZZ(RecordPresetResource recordPresetResource) {
        Effect effect;
        if (recordPresetResource.getCustomizedProp() == null && recordPresetResource.getEffect() == null) {
            LJII();
        }
        Effect customizedProp = recordPresetResource.getCustomizedProp();
        if (customizedProp != null) {
            LJIIJ(CollectionsKt__CollectionsJVMKt.listOf(customizedProp));
        }
        if (!DiyPropParser.LIZJ(recordPresetResource.getCustomizedProp()) && (effect = recordPresetResource.getEffect()) != null) {
            C0RHL c0rhl = this.e;
            if (c0rhl == null) {
                LJJII(effect);
            } else {
                C700060RRh.LJFF(c0rhl, CollectionsKt__CollectionsJVMKt.listOf(effect), true, false, new C0RVP() { // from class: X.0RQ9
                    @Override // X.C0RVP
                    public final void onDownloading(Effect effect2, Bundle bundle) {
                    }

                    @Override // X.C0RVP
                    public final void onSuccess(Effect effect2, Bundle bundle) {
                        InterfaceC708950Rkg interfaceC708950RkgLJJIIZ;
                        if (effect2 != null && (interfaceC708950RkgLJJIIZ = this.a.LJJIIZ(effect2)) != null) {
                            interfaceC708950RkgLJJIIZ.LIZ(new C702950Rb0<>(effect2, CommonDataState.DOWNLOAD_SUCCESS, 100, null), true);
                        }
                    }

                    @Override // X.C0RVP
                    public final void onProgress(Effect effect2, int i, Bundle bundle) {
                        InterfaceC708950Rkg interfaceC708950RkgLJJIIZ;
                        if (effect2 != null && (interfaceC708950RkgLJJIIZ = this.a.LJJIIZ(effect2)) != null) {
                            interfaceC708950RkgLJJIIZ.LIZ(new C702950Rb0<>(effect2, CommonDataState.DOWNLOADING, Integer.valueOf(i), null), true);
                        }
                    }

                    @Override // X.C0RVP
                    public final void onFailed(Effect effect2, ExceptionResult exceptionResult, Bundle bundle) {
                        RecordPresetResourceLoader recordPresetResourceLoader = this.a;
                        AppCompatActivity activity = recordPresetResourceLoader.a;
                        Intent intent = recordPresetResourceLoader.b;
                        ShortVideoContext shortVideoContext = recordPresetResourceLoader.g;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(intent, "intent");
                        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                        CreativeMonitorExperiment.LJII("tool_performance_prop_reuse_apply_time", new ALambdaS94S0400000_16(intent, effect2, shortVideoContext, exceptionResult, 40));
                    }
                }, 0, this.L, null, true, this.B, null, 11688);
            }
        }
    }

    public final void LJIIIZ(RecordPresetResource recordPresetResource) {
        Effect effect = recordPresetResource.getEffect();
        if (effect != null) {
            StickerMusicFetcherImpl.LIZ.LIZ(effect);
        }
        if (C0RQ5.LIZJ(recordPresetResource)) {
            if (recordPresetResource.getCustomizedProp() != null) {
                LJIIIIZZ(recordPresetResource);
                return;
            }
            String customizedPropId = recordPresetResource.getCustomizedPropId();
            if (customizedPropId == null || customizedPropId.length() == 0) {
                return;
            }
            LJIILIIL(recordPresetResource.getCustomizedPropId(), recordPresetResource, new RecordPresetResourceLoader$fetchAndDownloadCustomizedEffect$1(this), new ALambdaS541S0200000_16(this, recordPresetResource, 94), false, null);
            return;
        }
        LJIIL(recordPresetResource);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(com.ss.android.ugc.aweme.shortvideo.AVMusic r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r5.g
            com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource r0 = r0.L1
            r3 = 1
            if (r0 == 0) goto L10
            boolean r0 = r0.containsEffect()
            if (r0 == 0) goto L10
            r5.y = r3
            return
        L10:
            r4 = 0
            if (r6 == 0) goto L44
            long r0 = r6.id
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L19:
            com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r5.z
            if (r0 == 0) goto L42
            long r0 = r0.id
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L23:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L40
            if (r6 == 0) goto L31
            long r0 = r6.id
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
        L31:
            java.lang.String r1 = java.lang.String.valueOf(r4)
            java.lang.String r0 = r5.E
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L40
        L3d:
            r5.y = r3
            return
        L40:
            r3 = 0
            goto L3d
        L42:
            r0 = r4
            goto L23
        L44:
            r2 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader.LJJ(com.ss.android.ugc.aweme.shortvideo.AVMusic):void");
    }

    public final void LJJI(String resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (!this.p && !this.G) {
            String shootWay = this.g.getEditReportModel().getShootWay();
            ShortVideoContext shortVideoContext = this.g;
            RecordPresetLoadMob.LIZIZ(resource, shootWay, shortVideoContext.F, this.F, this.E, shortVideoContext.G6);
            if (Intrinsics.areEqual(resource, "music")) {
                LJFF();
                return;
            }
            LJ();
            C1G59.LIZJ(C1339120kqJ.LIZIZ, "RecordPresetLoader : preset fail");
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11540f, this.a);
        }
    }

    public final void LJJII(Effect effect) {
        String parentId;
        if (StickerFileFunctions.checkEffectDownloaded(this.f, effect, false, true, false)) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("xmq# effect isEffectReady=");
            sb.append(effect.getName());
            C1G59.LJIILJJIL(c1339120kqJ, "RRDownloader", StringBuilderCache.release(sb));
            return;
        }
        if (C0RQX.LJJIIJZLJL(effect)) {
            this.f.LIZ(CollectionsKt__CollectionsJVMKt.listOf(effect.getEffectId()), null, new IFetchEffectListByIdsListener() { // from class: X.0RQC
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    List<Effect> collection;
                    Effect effect2;
                    EffectListResponse effectListResponse2 = effectListResponse;
                    if (effectListResponse2 != null && (collection = effectListResponse2.getCollection()) != null && (effect2 = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) collection)) != null) {
                        this.LIZ.f.LJJJLZIJ(effect2, new C0RQF());
                    }
                }
            });
            return;
        }
        if (!C699860RQn.LJIIJJI(effect) && (parentId = effect.getParentId()) != null && parentId.length() != 0) {
            C0GDR c0gdr = this.f;
            String parentId2 = effect.getParentId();
            Intrinsics.checkNotNull(parentId2);
            c0gdr.LIZ(CollectionsKt__CollectionsJVMKt.listOf(parentId2), null, new IFetchEffectListByIdsListener() { // from class: X.0RQB
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                public final void onFail(ExceptionResult exceptionResult) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectListResponse effectListResponse) {
                    List<Effect> data;
                    Effect effect2;
                    EffectListResponse effectListResponse2 = effectListResponse;
                    if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null && (effect2 = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) data)) != null) {
                        this.LIZ.f.LJJJLZIJ(effect2, new C0RQF());
                    }
                }
            });
            this.f.LJJJLZIJ(effect, new C0RQF());
            return;
        }
        this.f.LJJJLZIJ(effect, new C0RQF());
    }

    public final void LJIIJ(List<? extends Effect> list) {
        C0RHL c0rhl = this.e;
        if (c0rhl == null) {
            LJJII(list.get(0));
            return;
        }
        boolean z = true;
        if (c0rhl.B().LJJIJIIJIL().LJIIJ().LIZ(list.get(0))) {
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "RecordPresetLoader : pre download Effect success");
            ArrayList<C0RQE> arrayList = this.o;
            C0RQE c0rqe = new C0RQE("effect");
            c0rqe.LIZIZ = list.get(0);
            arrayList.add(c0rqe);
            LJJIIZI(100, "effect");
            if (this.e.ZK()) {
                ReuseMobParamModel reuseMobParamModel = this.g.G6;
                if (reuseMobParamModel != null) {
                    reuseMobParamModel.setEffectStatus(2);
                }
                LJIJI("effect", false);
            }
            if (list.size() > 1) {
                InterfaceC700130RRo interfaceC700130RRoB = this.e.B();
                List<? extends Effect> listSubList = list.subList(1, list.size());
                InterfaceC700130RRo interfaceC700130RRoB2 = this.e.B();
                Intrinsics.checkNotNullParameter(interfaceC700130RRoB2, "<this>");
                interfaceC700130RRoB.LJIJJLI(new C0G7Y(listSubList, C701110RVi.LIZJ(interfaceC700130RRoB2), -1, 24));
                return;
            }
            return;
        }
        C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "RecordPresetLoader: hasn't pre download Effect");
        this.g.getClass();
        this.f12797t = list.get(0);
        if (this.A) {
            this.x = list.get(0);
            this.w = list.get(0);
        }
        CukaieManifest.LJFF().d("FlowerTools processLoadResult: ");
        this.e.TF0().setValue(list.get(0));
        C0RVP c0rvp = new C0RVP() { // from class: X.0RQ7
            @Override // X.C0RVP
            public final void onDownloading(Effect effect, Bundle bundle) {
            }

            @Override // X.C0RVP
            public final void onSuccess(Effect effect, Bundle bundle) {
                String name;
                InterfaceC708950Rkg interfaceC708950RkgLJJIIZ;
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RecordPresetLoader xmq# :name=");
                if (effect != null) {
                    name = effect.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                sb.append(" downloadEffect success, isRecording=");
                sb.append(this.a.G);
                C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                this.a.LJJIIZI(100, "effect");
                ArrayList<C0RQE> arrayList2 = this.a.o;
                C0RQE c0rqe2 = new C0RQE("effect");
                c0rqe2.LIZIZ = effect;
                arrayList2.add(c0rqe2);
                ReuseMobParamModel reuseMobParamModel2 = this.a.g.G6;
                if (reuseMobParamModel2 != null) {
                    reuseMobParamModel2.setEffectStatus(2);
                }
                this.a.LJIJI("effect", false);
                RecordPresetResourceLoader recordPresetResourceLoader = this.a;
                if (recordPresetResourceLoader.A) {
                    recordPresetResourceLoader.v = false;
                }
                if (effect != null && (interfaceC708950RkgLJJIIZ = recordPresetResourceLoader.LJJIIZ(effect)) != null) {
                    interfaceC708950RkgLJJIIZ.LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOAD_SUCCESS, 100, null), true);
                }
                RecordPresetResourceLoader recordPresetResourceLoader2 = this.a;
                if (recordPresetResourceLoader2.I) {
                    recordPresetResourceLoader2.w = recordPresetResourceLoader2.f12797t;
                    recordPresetResourceLoader2.f12797t = null;
                }
            }

            @Override // X.C0RVP
            public final void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle) {
                ReuseMobParamModel reuseMobParamModel2 = this.a.g.G6;
                if (reuseMobParamModel2 != null) {
                    reuseMobParamModel2.setEffectStatus(-3);
                }
                this.a.LJJI("effect");
                RecordPresetResourceLoader recordPresetResourceLoader = this.a;
                AppCompatActivity activity = recordPresetResourceLoader.a;
                Intent intent = recordPresetResourceLoader.b;
                ShortVideoContext shortVideoContext = recordPresetResourceLoader.g;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(intent, "intent");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                CreativeMonitorExperiment.LJII("tool_performance_prop_reuse_apply_time", new ALambdaS94S0400000_16(intent, effect, shortVideoContext, exceptionResult, 40));
            }

            @Override // X.C0RVP
            public final void onProgress(Effect effect, int i, Bundle bundle) {
                String name;
                InterfaceC708950Rkg interfaceC708950RkgLJJIIZ;
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RecordPresetLoader :xmq# name=");
                if (effect != null) {
                    name = effect.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                sb.append("， downloadEffect progress is ");
                sb.append(i);
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                this.a.LJJIIZI(i, "effect");
                if (effect != null && (interfaceC708950RkgLJJIIZ = this.a.LJJIIZ(effect)) != null) {
                    interfaceC708950RkgLJJIIZ.LIZ(new C702950Rb0<>(effect, CommonDataState.DOWNLOADING, Integer.valueOf(i), null), true);
                }
            }
        };
        if (this.I || !this.g.U) {
            z = false;
            LJII();
        }
        C0RHL c0rhl2 = this.e;
        C0RQJ c0rqj = this.L;
        Bundle bundle = this.B;
        if (!c0rhl2.ZK()) {
            c0rvp = null;
        }
        C700060RRh.LJFF(c0rhl2, list, true, z, c0rvp, 0, c0rqj, null, true, bundle, null, 11432);
    }

    public final void LJIIJJI(RecordPresetResource resource) {
        final String strLJIJJLI;
        String strLIZIZ;
        String strLIZ;
        String urlKey;
        UrlModel url;
        UrlModel url2;
        Intrinsics.checkNotNullParameter(resource, "resource");
        MusicModel musicModel = resource.getMusicModel();
        if (musicModel != null) {
            final AVMusic aVMusicLJJIIJZLJL = C2317371Fga.LJII.LJJIIJZLJL(musicModel);
            Intrinsics.checkNotNull(aVMusicLJJIIJZLJL);
            UrlModel url3 = null;
            if (EffectMusicUseStreamDownload.LIZ()) {
                InterfaceC2259851DQm interfaceC2259851DQmLJ = MusicExternalServiceImpl.LJIIJJI().LJ();
                if (interfaceC2259851DQmLJ != null) {
                    MusicModel musicModel2 = resource.getMusicModel();
                    if (musicModel2 != null && (url2 = musicModel2.getUrl()) != null) {
                        strLIZ = C414940G8r.LIZ(url2);
                    } else {
                        strLIZ = null;
                    }
                    MusicModel musicModel3 = resource.getMusicModel();
                    if (musicModel3 != null && (url = musicModel3.getUrl()) != null) {
                        urlKey = url.getUrlKey();
                    } else {
                        urlKey = null;
                    }
                    strLIZIZ = interfaceC2259851DQmLJ.LIZIZ(strLIZ, urlKey);
                } else {
                    strLIZIZ = null;
                }
                strLJIJJLI = String.valueOf(strLIZIZ);
            } else {
                strLJIJJLI = C2317371Fga.LJII.LJIJJLI(aVMusicLJJIIJZLJL);
            }
            C0RQ5.LJ(this.g, resource, aVMusicLJJIIJZLJL);
            if (new File(strLJIJJLI).exists()) {
                ArrayList<C0RQE> arrayList = this.o;
                C0RQE c0rqe = new C0RQE("music");
                AVMusic aVMusicLJJIIJZLJL2 = C2317371Fga.LJII.LJJIIJZLJL(musicModel);
                Intrinsics.checkNotNull(aVMusicLJJIIJZLJL2);
                aVMusicLJJIIJZLJL2.path = strLJIJJLI;
                c0rqe.LIZJ = aVMusicLJJIIJZLJL2;
                arrayList.add(c0rqe);
                C2317371Fga.LJII.LJIILIIL(strLJIJJLI);
                C1G59.LIZJ(C1339120kqJ.LIZIZ, "RecordPresetLoader : pre download Music success");
                LJJIIZI(100, "music");
                ReuseMobParamModel reuseMobParamModel = this.g.G6;
                if (reuseMobParamModel != null) {
                    reuseMobParamModel.setMusicStatus(2);
                }
                LJIJI("music", true);
                return;
            }
            if (EffectMusicUseStreamDownload.LIZ()) {
                C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === RecordPresetResourceLoader.downloadMusic : start stream download ===");
                InterfaceC2259851DQm interfaceC2259851DQmLJ2 = MusicExternalServiceImpl.LJIIJJI().LJ();
                if (interfaceC2259851DQmLJ2 != null) {
                    MusicModel musicModel4 = resource.getMusicModel();
                    if (musicModel4 != null) {
                        url3 = musicModel4.getUrl();
                    }
                    String simpleName = RecordPresetResourceLoader.class.getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    interfaceC2259851DQmLJ2.LIZJ(url3, simpleName, new InterfaceC722480SFn() { // from class: com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader$downloadMusic$1$2
                        @Override // X.InterfaceC722480SFn
                        public final void onFinish(String str) {
                        }

                        @Override // X.InterfaceC722480SFn
                        public final void onStart() {
                        }

                        @Override // X.InterfaceC722480SFn
                        public final void LIZ(String str) {
                            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS145S1200000_16(str, this.LIZ, aVMusicLJJIIJZLJL, 2));
                        }

                        @Override // X.InterfaceC722480SFn
                        public final void onError(String str, String str2) {
                            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS192S1100000_16(this.LIZ, str2, 11));
                        }
                    });
                }
                ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === RecordPresetResourceLoader.downloadMusic : end stream download ===");
                return;
            }
            C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
            ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === RecordPresetResourceLoader.downloadMusic : start normal download ===");
            C2317371Fga.LJII.LJJJLIIL(this.a, aVMusicLJJIIJZLJL, 6, false, new C1DR4() { // from class: X.0RQA
                @Override // X.C1DR4
                public final void onStart() {
                }

                @Override // X.C1DR4
                public final void onProgress(int i) {
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("RecordPresetLoader : downloadMusic progress is ");
                    sb.append(i);
                    C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                    this.LJJIIZI(i, "music");
                }

                @Override // X.C1DR4
                public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                    Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                    this.LJIJJ(aVMusicLJJIIJZLJL, strLJIJJLI);
                }

                @Override // X.C1DR4
                public final void LIZIZ(Integer num, String str) {
                    ReuseMobParamModel reuseMobParamModel2 = this.g.G6;
                    if (reuseMobParamModel2 != null) {
                        reuseMobParamModel2.setMusicStatus(-3);
                    }
                    this.LJJI("music");
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("RecordPresetLoader : download music failed ");
                    sb.append(str);
                    C1G59.LJI(c1339120kqJ, StringBuilderCache.release(sb));
                }
            });
            ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === RecordPresetResourceLoader.downloadMusic : end normal download ===");
        }
    }

    public final void LJIJ(RecordPresetResource resource) {
        String str;
        Intrinsics.checkNotNullParameter(resource, "resource");
        List<Effect> compatEffectList = resource.getCompatEffectList();
        if (compatEffectList != null && !compatEffectList.isEmpty()) {
            C0RQ5.LJFF(this.g, this.I, compatEffectList.get(0));
            Effect effect = compatEffectList.get(0);
            if (effect != null) {
                this.g.getEditReportModel().getShootWay();
                if (Intrinsics.areEqual(C0RQU.LIZ(effect), C0RQG.LIZ) || (C418540GMn.LJJJJJL(effect) && (Intrinsics.areEqual(this.g.getEditReportModel().getShootWay(), "chat") || this.g.LJIIIZ() != null))) {
                    LJIILLIIL(effect);
                    LJ();
                    return;
                } else if (C0RQX.LJJIIJ(effect) && C701330RWe.LJJJLZIJ(this.g)) {
                    LJIIZILJ(effect);
                    LJ();
                    return;
                }
            }
            LJIIIZ(resource);
            return;
        }
        List<String> compatEffectIds = resource.getCompatEffectIds();
        if (compatEffectIds != null && !compatEffectIds.isEmpty()) {
            List<String> compatEffectIds2 = resource.getCompatEffectIds();
            if (compatEffectIds2 != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(compatEffectIds2, 0);
            } else {
                str = null;
            }
            LJIILIIL(str, resource, new RecordPresetResourceLoader$loadEffect$2(this), new ALambdaS541S0200000_16(resource, this, 95), !this.g.LJJIIJZLJL().booleanValue(), resource.getCompatEffectIds());
            return;
        }
        LJIJI("effect", false);
    }

    public final InterfaceC708950Rkg LJJIIZ(Effect effect) {
        String key;
        Intrinsics.checkNotNullParameter(effect, "effect");
        String parentId = effect.getParentId();
        if (parentId != null && parentId.length() != 0) {
            return this.i;
        }
        if (this.s == null) {
            C0RHL c0rhl = this.e;
            if (c0rhl != null) {
                List<EffectCategoryModel> listLIZIZ = C414600G7j.LIZIZ(c0rhl.B().LJJIJIIJIL().LJIIIZ());
                if (listLIZIZ != null) {
                    InterfaceC700130RRo interfaceC700130RRoB = this.e.B();
                    Intrinsics.checkNotNullParameter(interfaceC700130RRoB, "<this>");
                    EffectCategoryModel effectCategoryModel = (EffectCategoryModel) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, C701110RVi.LIZJ(interfaceC700130RRoB));
                    if (effectCategoryModel != null && (key = effectCategoryModel.getKey()) != null && key.length() != 0) {
                        this.s = ((C699650RPs) C0R63.LIZJ(this.j, this.a).get(C699650RPs.class)).Yk1(this.e.B().LJJIJIIJIL().LJIIJ(), key, this.f);
                    }
                }
            } else {
                this.s = ((C699650RPs) C0R63.LIZJ(this.j, this.a).get(C699650RPs.class)).Yk1(null, "defaultCategory", this.f);
            }
        }
        return this.s;
    }

    public final void LIZJ(Effect effect) {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraEffect effect2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (this.e == null) {
            return;
        }
        CukaieManifest.LJFF().d("FlowerTools applyEffect: preset");
        if (C0RQX.LJJIJIL(effect, "GreenScreen")) {
            return;
        }
        if ((C418540GMn.LJJIJIL(effect) && !C418540GMn.LJJIJL(effect) && !C418540GMn.LIZLLL(effect)) || this.k.invoke().booleanValue()) {
            return;
        }
        if (!C0RQ5.LIZIZ(this.a, effect)) {
            AppCompatActivity activity = this.a;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (C0RQX.LJJJI(effect) && !CreativePermissionManager.LJIILIIL(42, activity)) {
                C1G59.LIZJ(C1339120kqJ.LIZIZ, "RecordPresetLoader : voice sticker forbidden apply");
            } else {
                if (C418540GMn.LJJIJL(effect) && (creation = this.g.U6) != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (effect2 = feature.getEffect()) != null && Intrinsics.areEqual(effect2.getDisableAiDanceEffect(), Boolean.TRUE)) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112a8a, this.a);
                    return;
                }
                if (this.G) {
                    return;
                }
                AppCompatActivity activity2 = this.a;
                Intent intent = this.b;
                ShortVideoContext shortVideoContext = this.g;
                String stickerIds = effect.getEffectId();
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Intrinsics.checkNotNullParameter(intent, "intent");
                Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                Intrinsics.checkNotNullParameter(stickerIds, "stickerIds");
                if (!TextUtils.isEmpty(intent.getStringExtra("event_shoot_event_track"))) {
                    CreativeMonitorExperiment.LJII("auto_prop_show", new ALambdaS135S1100000_9(stickerIds, shortVideoContext, 50));
                } else {
                    CreativeMonitorExperiment.LJII("reuse_prop_release", new ALambdaS67S1000000_16(stickerIds, 31));
                }
                ShortVideoContext shortVideoContext2 = this.g;
                boolean booleanValue = shortVideoContext2.U;
                if (booleanValue && (C0RQ5.LIZ(this.a, effect, shortVideoContext2.getEditReportModel().getShootWay()) || (EffectFollowupInheritMusic.LIZ() && C0RQX.LJIILLIIL(effect) && !C0RQX.LIZ(effect) && !Intrinsics.areEqual(this.g.getEditReportModel().getShootWay(), "single_song") && TextUtils.isEmpty(this.g.T)))) {
                    C1G59.LIZJ(C1339120kqJ.LIZIZ, "RecordPresetLoader : clearMusic");
                    ShortVideoContext shortVideoContext3 = this.g;
                    RecordPresetResource recordPresetResource = shortVideoContext3.L1;
                    shortVideoContext3.L1 = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, null, null, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
                    this.g.T1 = false;
                    C2317371Fga.LJII.LJIILIIL(null);
                    InterfaceC688810QtI interfaceC688810QtILJIILJJIL = LJIILJJIL();
                    if (interfaceC688810QtILJIILJJIL != null) {
                        interfaceC688810QtILJIILJJIL.A7(true, "", null, "");
                    }
                    InterfaceC688810QtI interfaceC688810QtILJIILJJIL2 = LJIILJJIL();
                    if (interfaceC688810QtILJIILJJIL2 != null) {
                        AVChooseMusicResult.Companion.getClass();
                        interfaceC688810QtILJIILJJIL2.xe(AVChooseMusicResult.Companion.LIZ());
                    }
                    C701690RXo.LJ().LJI(null, false);
                    C0RQ5.LIZLLL(this.a, this.g, this.d);
                    this.z = null;
                    this.g.getEditReportModel().setOriginalFromMusicId(null);
                }
                this.e.TF0().setValue(effect);
                this.g.getClass();
                if (!C0RQX.LJIJI(effect) && !C0RQX.LJIJJLI(effect)) {
                    this.g.m5 = effect.getEffectId();
                    ShortVideoContext shortVideoContext4 = this.g;
                    shortVideoContext4.r5 = "0";
                    shortVideoContext4.q5 = "";
                } else {
                    ShortVideoContext shortVideoContext5 = this.g;
                    String effect_source_id = effect.getEffect_source_id();
                    if (effect_source_id == null) {
                        effect_source_id = effect.getEffectId();
                    }
                    shortVideoContext5.m5 = effect_source_id;
                    this.g.r5 = ProfileManager.VERSION;
                    if (C0RQX.LJIJJLI(effect)) {
                        ShortVideoContext shortVideoContext6 = this.g;
                        String effect_source_id2 = effect.getEffect_source_id();
                        if (effect_source_id2 == null) {
                            effect_source_id2 = effect.getEffectId();
                        }
                        shortVideoContext6.n5 = effect_source_id2;
                    } else if (C0RQX.LJIJI(effect)) {
                        this.g.n5 = effect.getEffectId();
                    }
                }
                this.g.o5 = effect.getParentId();
                this.e.ID0(CollectionsKt__CollectionsJVMKt.listOf(effect), false);
                this.e.t30(effect);
                if (this.g.LJLLLL()) {
                    if (C0R9W.LIZ(this.g.b.s)) {
                        booleanValue = ABManager.getInstance().getBooleanValue(true, "record_image_album_duet_prop_auto_apply_enable", 31744, false);
                    } else {
                        booleanValue = ABManager.getInstance().getBooleanValue(true, "record_video_duet_prop_auto_apply_enable", 31744, true);
                    }
                    this.g.b.s.D = Boolean.valueOf(booleanValue);
                }
                InterfaceC699710RPy interfaceC699710RPyLJLIIIL = C2268221DjV.LIZ().LJLIIIL();
                AppCompatActivity appCompatActivity = this.a;
                ShortVideoContext shortVideoContext7 = this.g;
                C0RHL c0rhl = this.e;
                C0RQJ c0rqj = this.L;
                Bundle bundle = this.B;
                IExternalService.Companion companion = IExternalService.Companion;
                interfaceC699710RPyLJLIIIL.LJJII(appCompatActivity, shortVideoContext7, effect, c0rhl, c0rqj, booleanValue, bundle, IExternalService.Companion.getOrDefault$default(companion, null, 1, null).getEffectFetchService().getChildrenEffectListResponse(), this.j);
                IExternalService.Companion.getOrDefault$default(companion, null, 1, null).getEffectFetchService().setChildrenEffectListResponse(null);
                C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "RecordPresetLoader : applyEffect");
                String shootWay = this.g.getEditReportModel().getShootWay();
                ShortVideoContext shortVideoContext8 = this.g;
                RecordPresetLoadMob.LIZIZ("effect", shootWay, shortVideoContext8.F, this.F, this.E, shortVideoContext8.G6);
                ReuseMobParamModel reuseMobParamModel = this.g.G6;
                if (reuseMobParamModel != null) {
                    reuseMobParamModel.setEffectReady(false);
                }
                this.f12797t = null;
                return;
            }
        }
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118603, this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x038d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(final com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource r19) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader.LJJIIJZLJL(com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource):void");
    }

    public final void LJJIIZI(int i, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.n.put(type, Integer.valueOf(i));
    }

    public final void LJIJJ(AVMusic avMusic, String path) {
        MusicModel musicModel;
        Music music;
        Intrinsics.checkNotNullParameter(avMusic, "avMusic");
        Intrinsics.checkNotNullParameter(path, "path");
        if (this.q) {
            return;
        }
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "RecordPresetLoader : downloadMusic success");
        LJJIIZI(100, "music");
        ArrayList<C0RQE> arrayList = this.o;
        C0RQE c0rqe = new C0RQE("music");
        avMusic.path = path;
        RecordPresetResource recordPresetResource = this.g.L1;
        if (recordPresetResource != null && (musicModel = recordPresetResource.getMusicModel()) != null && (music = musicModel.getMusic()) != null) {
            music.setPath(path);
        }
        c0rqe.LIZJ = avMusic;
        arrayList.add(c0rqe);
        C2317371Fga.LJII.LJIILIIL(path);
        if (!this.G && !this.H) {
            ReuseMobParamModel reuseMobParamModel = this.g.G6;
            if (reuseMobParamModel != null) {
                reuseMobParamModel.setMusicStatus(2);
            }
            LJIJI("music", false);
            return;
        }
        this.u = true;
    }

    public final void LIZLLL(AVMusic music, boolean z) {
        InterfaceC688810QtI interfaceC688810QtILJIILJJIL;
        InterfaceC688810QtI interfaceC688810QtILJIILJJIL2;
        InterfaceC688810QtI interfaceC688810QtILJIILJJIL3;
        Intrinsics.checkNotNullParameter(music, "music");
        if (this.g.b.f12347t > music.getPresenterDuration()) {
            this.g.b.f12347t = 0;
        }
        AVChooseMusicResult.Companion companion = AVChooseMusicResult.Companion;
        Boolean bool = Boolean.FALSE;
        ShortVideoContext shortVideoContext = this.g;
        String str = shortVideoContext.g;
        String str2 = music.path;
        int i = shortVideoContext.b.f12347t;
        companion.getClass();
        AVChooseMusicResult aVChooseMusicResultLIZJ = AVChooseMusicResult.Companion.LIZJ(bool, str, music, str2, i, "", true);
        aVChooseMusicResultLIZJ.setPreload(z);
        RecordPresetResource recordPresetResource = this.g.L1;
        if (recordPresetResource != null && !recordPresetResource.containsEffect()) {
            aVChooseMusicResultLIZJ.setAutoPlayMusic(true);
        }
        this.g.T1 = true;
        C2317371Fga.LJII.LJIILIIL(music.path);
        Lazy lazy = PropFollowRecordMusicNameFix.LIZ;
        if (((Boolean) lazy.getValue()).booleanValue() && (interfaceC688810QtILJIILJJIL3 = LJIILJJIL()) != null) {
            interfaceC688810QtILJIILJJIL3.xe(aVChooseMusicResultLIZJ);
        }
        InterfaceC688810QtI interfaceC688810QtILJIILJJIL4 = LJIILJJIL();
        if (interfaceC688810QtILJIILJJIL4 != null) {
            interfaceC688810QtILJIILJJIL4.A7(aVChooseMusicResultLIZJ.isCancelCurrentMusic(), aVChooseMusicResultLIZJ.getMusicOrigin(), aVChooseMusicResultLIZJ.getMusic(), aVChooseMusicResultLIZJ.getMusicLocalPath());
        }
        if (!((Boolean) lazy.getValue()).booleanValue() && (interfaceC688810QtILJIILJJIL2 = LJIILJJIL()) != null) {
            interfaceC688810QtILJIILJJIL2.xe(aVChooseMusicResultLIZJ);
        }
        if (this.g.S != AutoPlayType.AUTO_PLAY_TYPE_DEFAULT && (interfaceC688810QtILJIILJJIL = LJIILJJIL()) != null) {
            interfaceC688810QtILJIILJJIL.T5(false);
        }
        InterfaceC688810QtI interfaceC688810QtILJIILJJIL5 = LJIILJJIL();
        if (interfaceC688810QtILJIILJJIL5 != null) {
            interfaceC688810QtILJIILJJIL5.A6(music);
        }
        C0RQ5.LIZLLL(this.a, this.g, this.d);
        this.z = music;
        this.g.getEditReportModel().setOriginalFromMusicId(music.getMusicId());
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "RecordPresetLoader : applyMusic");
        String shootWay = this.g.getEditReportModel().getShootWay();
        ShortVideoContext shortVideoContext2 = this.g;
        RecordPresetLoadMob.LIZIZ("music", shootWay, shortVideoContext2.F, this.F, this.E, shortVideoContext2.G6);
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_music_record_first_frame", new ALambdaS86S0110000_16(music, z, 29));
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0121, code lost:
    
        r0 = r8.L1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0123, code lost:
    
        if (r0 == null) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0125, code lost:
    
        r4 = r0.getEffect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0135, code lost:
    
        if (X.C0RQ5.LIZ(r6, r4, r8.getEditReportModel().getShootWay()) == false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader.LJIJI(java.lang.String, boolean):void");
    }

    public final void LJIILIIL(String str, final RecordPresetResource recordPresetResource, final Function1<? super List<? extends Effect>, Unit> function1, final Function0<Unit> function0, final boolean z, List<String> list) {
        if (str == null && list == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        if (str != null && str.length() > 0) {
            arrayList.add(str);
        }
        if (list != null) {
            for (String str2 : list) {
                if (!Intrinsics.areEqual(str2, str) && str2.length() > 0) {
                    arrayList.add(str2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        final Stopwatch stopwatchCreateStarted = Stopwatch.createStarted();
        C0GDR c0gdr = this.f;
        HashMap map = new HashMap();
        InterfaceC688550Qss interfaceC688550Qss = this.h;
        if (interfaceC688550Qss != null) {
            String strFj0 = interfaceC688550Qss.fj0();
            if (strFj0 != null && strFj0.length() != 0) {
                String strFj02 = interfaceC688550Qss.fj0();
                Intrinsics.checkNotNull(strFj02);
                map.put(Scene.SCENE_SERVICE, strFj02);
            }
            String strH51 = interfaceC688550Qss.h51();
            if (strH51 != null && strH51.length() != 0) {
                String strH512 = interfaceC688550Qss.h51();
                Intrinsics.checkNotNull(strH512);
                map.put("grade_key", strH512);
            }
        }
        c0gdr.LIZ(arrayList, map, new IFetchEffectListByIdsListener() { // from class: com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader$fetchEffect$3
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r15v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.util.ArrayList] */
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectListResponse effectListResponse) {
                List<Effect> data;
                boolean z2;
                ?? EmptyList;
                List<Effect> data2;
                List<Effect> data3;
                EffectListResponse effectListResponse2 = effectListResponse;
                if (!this.LIZ.p) {
                    List<Effect> data4 = null;
                    if (effectListResponse2 != null) {
                        data = effectListResponse2.getData();
                    } else {
                        data = null;
                    }
                    if (data != null && !data.isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    String str3 = "";
                    if (!z2) {
                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("RecordPresetLoader: realFetchIdList= ");
                        sb.append(arrayList);
                        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("RecordPresetLoader: response.getData = ");
                        if (effectListResponse2 != null) {
                            data4 = effectListResponse2.getData();
                        }
                        sb2.append(data4);
                        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb2));
                        if (effectListResponse2 != null && (data3 = effectListResponse2.getData()) != null) {
                            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data3, 10));
                            Iterator it = data3.iterator();
                            while (it.hasNext()) {
                                EmptyList.add(((Effect) it.next()).getEffectId());
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        ArrayList arrayList2 = new ArrayList();
                        if (effectListResponse2 != null && (data2 = effectListResponse2.getData()) != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : data2) {
                                if (!C699860RQn.LJJ((Effect) obj)) {
                                    arrayList3.add(obj);
                                }
                            }
                            arrayList2.addAll(arrayList3);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.addAll(arrayList2);
                        if (!arrayList4.isEmpty()) {
                            if (C418540GMn.LJJJJI((Effect) arrayList4.get(0)) && !MultiLoraExp.LIZ()) {
                                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11860a, this.LIZ.a);
                                this.LIZ.LJII();
                                return;
                            }
                            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("RecordPresetLoader: fetch preset resource effect success, effect list size = ");
                            sb3.append(arrayList4.size());
                            C1G59.LJIILIIL(c1339120kqJ2, StringBuilderCache.release(sb3));
                            function1.invoke(arrayList4);
                        } else {
                            onFail(new ExceptionResult(77642));
                            C1G59.LJI(C1339120kqJ.LIZIZ, "RecordPresetLoader: insert prop list is all TemplateSticker");
                        }
                        ShortVideoContext shortVideoContext = this.LIZ.g;
                        long jElapsed = stopwatchCreateStarted.elapsed(TimeUnit.MILLISECONDS);
                        String str4 = (String) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                        if (str4 == null) {
                            str4 = "";
                        }
                        List<String> list2 = arrayList;
                        List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) list2, (Iterable) ListUtilForJavaKt.LIZIZ(arrayList4, AFLambdaS362S0000000_9.get$arr$(410)));
                        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
                        CreativeMonitorExperiment.LJII("tool_performance_api", new ALambdaS3S1300100_9(shortVideoContext, (ShortVideoContext) jElapsed, (long) str4, (String) list2, (List<String>) listMinus, (List<String>) 0));
                        if (EmptyList.size() < arrayList.size()) {
                            ShortVideoContext shortVideoContext2 = this.LIZ.g;
                            List<String> list3 = arrayList;
                            List listMinus2 = CollectionsKt___CollectionsKt.minus((Iterable) list3, (Iterable) ListUtilForJavaKt.LIZIZ(arrayList4, AFLambdaS362S0000000_9.get$arr$(411)));
                            Intrinsics.checkNotNullParameter(shortVideoContext2, "shortVideoContext");
                            CreativeMonitorExperiment.LJII("fetch_insert_prop_list_miss", new ALambdaS11S0401000_9(shortVideoContext2, (ShortVideoContext) 1, (int) list3, (List<String>) EmptyList, (List<String>) listMinus2, (List<String>) 1));
                            return;
                        }
                        ShortVideoContext shortVideoContext3 = this.LIZ.g;
                        List<String> list4 = arrayList;
                        Intrinsics.checkNotNullParameter(shortVideoContext3, "shortVideoContext");
                        CreativeMonitorExperiment.LJII("fetch_insert_prop_list_miss", new ALambdaS11S0401000_9(shortVideoContext3, (ShortVideoContext) 0, (int) list4, (List<String>) EmptyList, (List<String>) null, (List<String>) 1));
                        return;
                    }
                    ReuseMobParamModel reuseMobParamModel = this.LIZ.g.G6;
                    if (reuseMobParamModel != null) {
                        reuseMobParamModel.setEffectStatus(-2);
                    }
                    this.LIZ.LJJI("effect");
                    ShortVideoContext shortVideoContext4 = this.LIZ.g;
                    long jElapsed2 = stopwatchCreateStarted.elapsed(TimeUnit.MILLISECONDS);
                    String str5 = (String) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                    if (str5 != null) {
                        str3 = str5;
                    }
                    RecordPresetLoadMob.LIZ(shortVideoContext4, jElapsed2, str3, "", true, null, "fetch try sticker success, but data is zero", arrayList);
                    C1G59.LJI(C1339120kqJ.LIZIZ, "RecordPresetLoader: response data is empty");
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v4, types: [X.0RQ4, com.ss.android.ugc.aweme.base.utils.NetworkStateManager$NetworkStateChangeListener] */
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
            public final void onFail(ExceptionResult exceptionResult) {
                Integer numValueOf;
                Exception exception;
                Exception exception2;
                Exception exception3;
                if (this.LIZ.p) {
                    return;
                }
                String message = null;
                ExceptionResult exceptionResult2 = exceptionResult;
                if (exceptionResult2 != null) {
                    numValueOf = Integer.valueOf(exceptionResult2.getErrorCode());
                } else {
                    numValueOf = null;
                }
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = R.string.__res_0x7f112c8f;
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 2003) {
                        intRef.element = R.string.__res_0x7f112472;
                    } else if (numValueOf.intValue() == 2006) {
                        intRef.element = R.string.__res_0x7f11b52a;
                    } else if (numValueOf.intValue() == 2004 || numValueOf.intValue() == 2002 || numValueOf.intValue() == 77642) {
                        intRef.element = R.string.__res_0x7f112a8a;
                    }
                }
                int i = 1;
                if (StickerPresetOptimizeExperiment.LIZ(this.LIZ.g, true) && z) {
                    final C679170Qdk c679170Qdk = (C679170Qdk) this.LIZ.C.getValue();
                    if (c679170Qdk != null) {
                        exceptionResult2 = exceptionResult2;
                        final ALambdaS28S0500000_16 aLambdaS28S0500000_16 = new ALambdaS28S0500000_16(this.LIZ, (RecordPresetResourceLoader) intRef, (Ref.IntRef) stopwatchCreateStarted, (Stopwatch) arrayList, (List<String>) exceptionResult2, (ExceptionResult) 12);
                        final ALambdaS24S0600000_16 aLambdaS24S0600000_16 = new ALambdaS24S0600000_16(this.LIZ, (RecordPresetResourceLoader) stopwatchCreateStarted, (Stopwatch) arrayList, (List<String>) exceptionResult2, (ExceptionResult) intRef, (Ref.IntRef) numValueOf, (Integer) 1);
                        CategoryEffectModel categoryEffectModelLJI = c679170Qdk.LIZ.B().LJJIJIIJIL().LJIIIZ().LJI(0, "hot");
                        if (categoryEffectModelLJI != null) {
                            int i2 = 0;
                            for (Object obj : categoryEffectModelLJI.getEffects()) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                Effect effect = (Effect) obj;
                                if (!C0RQX.LJJJJIZL(effect)) {
                                    Pair pair = new Pair(effect, Integer.valueOf(i2));
                                    if (C700060RRh.LIZLLL(c679170Qdk.LIZ) == null) {
                                        Effect effect2 = (Effect) pair.getFirst();
                                        if (((Number) pair.getSecond()).intValue() != 0) {
                                            i = 0;
                                        }
                                        c679170Qdk.LIZ(effect2, aLambdaS24S0600000_16, aLambdaS28S0500000_16, i);
                                    } else {
                                        aLambdaS28S0500000_16.invoke("current sticker is not null");
                                    }
                                } else {
                                    i2 = i3;
                                }
                            }
                        } else {
                            ToolsLogUtil.d(C418520GMl.LIZIZ, "StickerPresetOptimizeModule getValidHotListFromStickerSource: null");
                        }
                        String string = ((Keva) StickerPresetOptimizeKeva.LIZ.getValue()).getString("sticker_preset_last_sticker_id", "");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("StickerPresetOptimizeModule getValidHotListFromKeva ");
                        sb.append(string);
                        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
                        if (string.length() == 0) {
                            aLambdaS28S0500000_16.invoke("keva sticker id is null");
                        } else {
                            C700060RRh.LIZIZ(c679170Qdk.LIZ, string, null, false, new IFetchEffectListListener() { // from class: X.0Qdl
                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                                public final void onFail(ExceptionResult exceptionResult3) {
                                    aLambdaS28S0500000_16.invoke("fetch success error");
                                }

                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final void onSuccess(List<Effect> list2) {
                                    Effect effect3;
                                    List<Effect> list3 = list2;
                                    if (list3 != null && (effect3 = (Effect) CollectionsKt___CollectionsKt.getOrNull(list3, 0)) != null) {
                                        C679170Qdk c679170Qdk2 = c679170Qdk;
                                        Function1<String, Unit> function12 = aLambdaS24S0600000_16;
                                        Function1<String, Unit> function13 = aLambdaS28S0500000_16;
                                        if (C700060RRh.LIZLLL(c679170Qdk2.LIZ) == null) {
                                            c679170Qdk2.LIZ(effect3, function12, function13, 0);
                                            return;
                                        } else {
                                            function13.invoke("current sticker is not null");
                                            return;
                                        }
                                    }
                                    aLambdaS28S0500000_16.invoke("fetch recommend sticker success, but data is zero");
                                }
                            });
                        }
                    }
                } else {
                    CreativeStyleToastFactory.LIZIZ(intRef.element, this.LIZ.a);
                    ShortVideoContext shortVideoContext = this.LIZ.g;
                    long jElapsed = stopwatchCreateStarted.elapsed(TimeUnit.MILLISECONDS);
                    String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                    if (str3 == null) {
                        str3 = "";
                    }
                    RecordPresetLoadMob.LIZ(shortVideoContext, jElapsed, str3, "", true, exceptionResult2, "no optimize experiment", arrayList);
                }
                if (numValueOf != null && ((numValueOf.intValue() == 10011 || numValueOf.intValue() == -2) && !NetworkUtils.isNetworkAvailable(this.LIZ.a))) {
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("RecordPresetLoader : fetch effect no net failed code:");
                    sb2.append(numValueOf);
                    sb2.append(", msg:");
                    if (exceptionResult2 != null && (exception3 = exceptionResult2.getException()) != null) {
                        message = exception3.getMessage();
                    }
                    sb2.append(message);
                    C1G59.LJI(c1339120kqJ, StringBuilderCache.release(sb2));
                    this.LIZ.LJII();
                    final RecordPresetResourceLoader recordPresetResourceLoader = this.LIZ;
                    final RecordPresetResource recordPresetResource2 = recordPresetResource;
                    recordPresetResourceLoader.getClass();
                    ?? r1 = new NetworkStateManager.NetworkStateChangeListener() { // from class: X.0RQ4
                        @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
                        public final void onChange(NetworkUtils.NetworkType networkType) {
                            if (NetworkStateManager.getInstance().LIZ()) {
                                C1G59.LJI(C1339120kqJ.LIZIZ, "RecordPresetLoader : fetch effect waitForNet Network Now Available");
                                NetworkStateManager.getInstance().unRegisterChangeListener(this);
                                RecordPresetResourceLoader recordPresetResourceLoader2 = recordPresetResourceLoader;
                                recordPresetResourceLoader2.K = null;
                                recordPresetResourceLoader2.LJIJ(recordPresetResource2);
                            }
                        }
                    };
                    NetworkStateManager.getInstance().registerChangeListener(r1);
                    recordPresetResourceLoader.K = r1;
                    return;
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                this.LIZ.LJ();
                if (exceptionResult2 != null && (exception2 = exceptionResult2.getException()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exception2);
                }
                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("RecordPresetLoader : fetch effect failed errorCode:");
                sb3.append(numValueOf);
                sb3.append(", msg:");
                if (exceptionResult2 != null && (exception = exceptionResult2.getException()) != null) {
                    message = exception.getMessage();
                }
                sb3.append(message);
                C1G59.LJI(c1339120kqJ2, StringBuilderCache.release(sb3));
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0RQJ] */
    public RecordPresetResourceLoader(AppCompatActivity activity, Intent intent, LifecycleOwner lifecycleOwner, InterfaceC687550QrG interfaceC687550QrG, C0RHL c0rhl, C0GU1 effectPlatform, ShortVideoContext shortVideoContext, InterfaceC688550Qss interfaceC688550Qss, C0RWJ c0rwj, ObjectContainer objectContainer, Function0 resetResourceIntercept, Function0 effectUGCDownloaderFun) {
        Bundle bundle;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(resetResourceIntercept, "resetResourceIntercept");
        Intrinsics.checkNotNullParameter(effectUGCDownloaderFun, "effectUGCDownloaderFun");
        this.a = activity;
        this.b = intent;
        this.c = lifecycleOwner;
        this.d = interfaceC687550QrG;
        this.e = c0rhl;
        this.f = effectPlatform;
        this.g = shortVideoContext;
        this.h = interfaceC688550Qss;
        this.i = c0rwj;
        this.j = objectContainer;
        this.k = resetResourceIntercept;
        this.l = effectUGCDownloaderFun;
        this.f12796m = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(675));
        this.n = new ConcurrentHashMap<>();
        this.o = new ArrayList<>();
        String str = shortVideoContext.T4;
        if (str != null) {
            bundle = new Bundle();
            bundle.putString("prop_search_params", str);
        } else {
            bundle = null;
        }
        this.B = bundle;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 843));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(610));
        lifecycleOwner.getLifecycle().addObserver(this);
        this.L = new InterfaceC700100RRl() { // from class: X.0RQJ
            @Override // X.InterfaceC700100RRl
            public final void LIZ() {
            }

            @Override // X.InterfaceC700100RRl
            public final void LIZIZ() {
            }
        };
    }
}
