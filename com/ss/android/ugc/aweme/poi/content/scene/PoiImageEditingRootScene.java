package com.ss.android.ugc.aweme.poi.content.scene;

import X.AbstractC2274651Dts;
import X.C0KNV;
import X.C0R1K;
import X.C0R7N;
import X.C0S5B;
import X.C0S5Q;
import X.C0S5Y;
import X.C0S7H;
import X.C0SD3;
import X.C0SX7;
import X.C2274291DtI;
import X.C2312821FYf;
import X.C510830Jtu;
import X.C693630R2o;
import X.C694510R5y;
import X.C701690RXo;
import X.C709450RlU;
import X.C721270SAw;
import X.C721380SBh;
import X.C732490ShY;
import X.InterfaceC520690KNk;
import X.InterfaceC680210QfQ;
import X.InterfaceC715670RvW;
import X.InterfaceC716300RwX;
import X.InterfaceC716750RxG;
import X.InterfaceC719760S5b;
import X.InterfaceC719860S5l;
import X.InterfaceC720500S7x;
import X.InterfaceC727360SYh;
import Y.AConsumerS104S0100000_17;
import Y.AObjectS155S0100000_17;
import Y.AObjectS287S0100000_17;
import Y.ATListenerS623S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.poi.content.manager.PoiEditPageMobHelper;
import com.ss.android.ugc.aweme.poi.content.scene.PoiImageEditingRootScene;
import com.ss.android.ugc.aweme.privewedit.PreviewImageItemScene;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.CustomStickerImageModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.core.image.ImageEditStickerScene;
import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS45S0100100_17;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;

/* loaded from: classes10.dex */
public final class PoiImageEditingRootScene extends AbstractC2274651Dts implements BaseJediView, InterfaceC680210QfQ, InterfaceC715670RvW {
    public int A;
    public boolean B;
    public boolean C;
    public float D;
    public volatile boolean E;
    public long F;
    public final Lazy G;
    public final ObjectContainer a;
    public final String b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public C732490ShY h;
    public C721380SBh i;
    public ViewGroup j;
    public final CompositeDisposable k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11685m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11686t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public boolean x;
    public boolean y;
    public int z;

    @Override // X.InterfaceC715670RvW
    public final void LLILZ(String path, int i, int i2, AVMusic aVMusic, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(this);
        Intrinsics.checkNotNull(objectContainerLJIIIIZZ);
        return objectContainerLJIIIIZZ;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final InterfaceC716300RwX LLJJIJIL() {
        return (InterfaceC716300RwX) this.p.getValue();
    }

    public final InterfaceC719760S5b LLJJJ() {
        return (InterfaceC719760S5b) this.n.getValue();
    }

    public final VideoPublishEditModel LLJJJIL() {
        return (VideoPublishEditModel) this.e.getValue();
    }

    public final C709450RlU LLJJL() {
        return (C709450RlU) this.f.getValue();
    }

    public final C0S5Q LLJLIL() {
        return (C0S5Q) this.f11685m.getValue();
    }

    public final C0S7H LLJLLIL() {
        return (C0S7H) this.l.getValue();
    }

    public final List<ImageEditBean> getItems() {
        return LLJJJIL().getImageAlbumData().getImageAlbumItems();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    public final ViewPager getViewPager() {
        return (ViewPager) this.c.getValue();
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C0SD3.LIZ.LIZJ(null);
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        VEImageBufferManager.LIZ();
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        LLJLIL().Pj();
    }

    @Override // com.bytedance.scene.Scene
    public final void onStart() {
        super.onStart();
        InterfaceC719760S5b interfaceC719760S5bLLJJJ = LLJJJ();
        if (interfaceC719760S5bLLJJJ != null) {
            interfaceC719760S5bLLJJJ.resume();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        InterfaceC719760S5b interfaceC719760S5bLLJJJ = LLJJJ();
        if (interfaceC719760S5bLLJJJ != null) {
            interfaceC719760S5bLLJJJ.pause(false);
        }
    }

    @Override // X.AbstractC2274651Dts
    public final void onPostActivityCreated() {
        super.onPostActivityCreated();
        final boolean z = this.y;
        final int i = this.A;
        SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0S5N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float f;
                InterfaceC719760S5b interfaceC719760S5bLLJJJ = this.a.LLJJJ();
                if (interfaceC719760S5bLLJJJ != null) {
                    interfaceC719760S5bLLJJJ.se(this.a.getItems().size(), z);
                }
                InterfaceC719760S5b interfaceC719760S5bLLJJJ2 = this.a.LLJJJ();
                if (interfaceC719760S5bLLJJJ2 != null) {
                    int i2 = i;
                    int i3 = this.a.A;
                    if (i2 == i3) {
                        i2 = i3;
                    }
                    if (z) {
                        f = 0.0f;
                    } else {
                        f = 1.0f;
                    }
                    interfaceC719760S5bLLJJJ2.J7(f, i2);
                }
            }
        }, 200L);
        ((C0R7N) this.s.getValue()).P31();
        ((InterfaceC720500S7x) this.f11686t.getValue()).dd1();
        SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.0S5M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final PoiImageEditingRootScene poiImageEditingRootScene = this.a;
                poiImageEditingRootScene.g.getValue().getClass();
                C0S5S.LIZ.LIZIZ(poiImageEditingRootScene, (C0S5B) poiImageEditingRootScene.r.getValue(), poiImageEditingRootScene.LLJLIL());
                C0S5B c0s5b = (C0S5B) poiImageEditingRootScene.r.getValue();
                if (c0s5b != null) {
                    c0s5b.Nb(new InterfaceC1375510ln0() { // from class: X.0S62
                        @Override // X.InterfaceC1375510ln0
                        public final void LLZILL() {
                            ((ImageEditStickerScene) poiImageEditingRootScene.g.getValue()).LLZILL();
                        }

                        @Override // X.InterfaceC1375510ln0
                        public final void a2() {
                            ((ImageEditStickerScene) poiImageEditingRootScene.g.getValue()).a2();
                        }

                        @Override // X.InterfaceC1375510ln0
                        public final void b2(Effect effect, String str, StickerMobParams stickerMobParams) throws NumberFormatException {
                            PreviewImageItemScene currentScene;
                            Intrinsics.checkNotNullParameter(effect, "effect");
                            ((ImageEditStickerScene) poiImageEditingRootScene.g.getValue()).b2(effect, str, stickerMobParams);
                            if (C739500Ssr.LIZLLL(effect)) {
                                if (TextUtils.isEmpty(str)) {
                                    return;
                                }
                                ConcurrentHashMap<String, Object> concurrentHashMapLIZ = C01ZR.LIZ(str);
                                if (concurrentHashMapLIZ != null && (currentScene = poiImageEditingRootScene.LLJLIL().getCurrentScene()) != null) {
                                    String effectId = effect.getEffectId();
                                    Object obj = concurrentHashMapLIZ.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                    Object obj2 = concurrentHashMapLIZ.get("width");
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                    int i2 = Integer.parseInt((String) obj2);
                                    Object obj3 = concurrentHashMapLIZ.get("height");
                                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                    currentScene.LLJJIJIL(effectId, (String) obj, i2, Integer.parseInt((String) obj3), stickerMobParams);
                                }
                            } else {
                                PreviewImageItemScene currentScene2 = poiImageEditingRootScene.LLJLIL().getCurrentScene();
                                if (currentScene2 != null) {
                                    currentScene2.LLJJJ(effect, str);
                                }
                            }
                            poiImageEditingRootScene.LLJLIL().be0();
                        }

                        @Override // X.InterfaceC1375510ln0
                        public final void l2(Context context, CustomSticker customSticker, String str, StickerMobParams stickerMobParams) {
                            String id;
                            int width;
                            CustomStickerImageModel sticker;
                            PreviewImageItemScene currentScene = poiImageEditingRootScene.LLJLIL().getCurrentScene();
                            if (currentScene != null) {
                                String str2 = "";
                                if (customSticker == null || (id = customSticker.getId()) == null) {
                                    id = "";
                                }
                                if (str != null) {
                                    str2 = str;
                                }
                                int height = 0;
                                if (customSticker != null && (sticker = customSticker.getSticker()) != null) {
                                    width = sticker.getWidth();
                                } else {
                                    width = 0;
                                    if (customSticker != null) {
                                    }
                                    currentScene.LLJJIJIL(id, str2, width, height, stickerMobParams);
                                }
                                CustomStickerImageModel sticker2 = customSticker.getSticker();
                                if (sticker2 != null) {
                                    height = sticker2.getHeight();
                                }
                                currentScene.LLJJIJIL(id, str2, width, height, stickerMobParams);
                            }
                        }
                    });
                }
            }
        });
    }

    public final String LLJJIJIIJIL(FilterBean filterBean) {
        if (filterBean == null) {
            return null;
        }
        String resId = filterBean.getResId();
        Intrinsics.checkNotNullExpressionValue(resId, "getResId(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(resId);
        sb.append(getItems().get(this.z).getOriginalImageInfo().getFilePath());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        boolean z;
        Intent intent;
        String stringExtra;
        Observable<AVMusic> observableLIZLLL;
        String musicId;
        C694510R5y<Boolean> c694510R5yN71;
        C694510R5y<Integer> c694510R5yQT;
        C694510R5y<Integer> c694510R5yQa;
        super.onActivityCreated(bundle);
        this.F = System.currentTimeMillis();
        C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 104), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS901S0100000_17(this, 105));
        ViewPager viewPager = getViewPager();
        if (viewPager != null) {
            this.i = new C721380SBh(viewPager);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewPager, new ATListenerS623S0100000_17(this, 2));
            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0S5L
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    boolean z2 = false;
                    if (i == 0) {
                        InterfaceC719760S5b interfaceC719760S5bLLJJJ = this.a.LLJJJ();
                        if (interfaceC719760S5bLLJJJ != null) {
                            interfaceC719760S5bLLJJJ.resume();
                        }
                        this.a.x = false;
                    }
                    PoiImageEditingRootScene poiImageEditingRootScene = this.a;
                    if (i == 0) {
                        z2 = true;
                    }
                    poiImageEditingRootScene.C = z2;
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    InterfaceC719760S5b interfaceC719760S5bLLJJJ;
                    float f;
                    this.a.LLJJIJIL().tc(true, false, true);
                    PoiImageEditingRootScene poiImageEditingRootScene = this.a;
                    poiImageEditingRootScene.z = i;
                    VideoEditPageMobHelper.LJJIIJZLJL(poiImageEditingRootScene.LLJJJIL(), i + 1, true ^ this.a.x);
                    PoiImageEditingRootScene poiImageEditingRootScene2 = this.a;
                    if ((poiImageEditingRootScene2.x || !poiImageEditingRootScene2.y) && (interfaceC719760S5bLLJJJ = poiImageEditingRootScene2.LLJJJ()) != null) {
                        if (this.a.y) {
                            f = 0.0f;
                        } else {
                            f = 1.0f;
                        }
                        interfaceC719760S5bLLJJJ.J7(f, i);
                    }
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                    boolean z2;
                    PoiImageEditingRootScene poiImageEditingRootScene = this.a;
                    if (f == 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    poiImageEditingRootScene.B = z2;
                }
            });
            ViewPager viewPager2 = getViewPager();
            if (viewPager2 != null) {
                LLJLIL().cH(viewPager2);
            }
            LLJLIL().El(LLJJJIL(), getItems());
            ViewPager viewPager3 = getViewPager();
            if (viewPager3 != null) {
                viewPager3.setCurrentItem(this.A, false);
            }
        }
        getViewPager();
        ViewPager viewPager4 = getViewPager();
        if (viewPager4 != null) {
            C732490ShY c732490ShY = this.h;
            if (c732490ShY == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gestureService");
                c732490ShY = null;
            }
            c732490ShY.LJ(new C2312821FYf(0, new C0SX7(viewPager4, new ALambdaS848S0100000_17(this, 140), new ALambdaS848S0100000_17(this, 141))));
        }
        InterfaceC719760S5b interfaceC719760S5bLLJJJ = LLJJJ();
        if (interfaceC719760S5bLLJJJ != null && (c694510R5yQa = interfaceC719760S5bLLJJJ.qa()) != null) {
            c694510R5yQa.observe(this, new AObjectS287S0100000_17(this, 17));
        }
        InterfaceC719760S5b interfaceC719760S5bLLJJJ2 = LLJJJ();
        if (interfaceC719760S5bLLJJJ2 != null && (c694510R5yQT = interfaceC719760S5bLLJJJ2.qT()) != null) {
            c694510R5yQT.observe(this, new AObjectS287S0100000_17(this, 18));
        }
        InterfaceC719760S5b interfaceC719760S5bLLJJJ3 = LLJJJ();
        if (interfaceC719760S5bLLJJJ3 != null && (c694510R5yN71 = interfaceC719760S5bLLJJJ3.N71()) != null) {
            c694510R5yN71.observe(this, new AObjectS287S0100000_17(this, 19));
        }
        LLJJIJIL().qO().observe(this, new AObjectS155S0100000_17(this, 8));
        LLJJIJIL().K31().observe(this, new C510830Jtu(new ALambdaS901S0100000_17(this, 101)));
        LLJJIJIL().f2().observe(this, new C510830Jtu(new ALambdaS901S0100000_17(this, 102)));
        InterfaceC719860S5l interfaceC719860S5l = (InterfaceC719860S5l) this.u.getValue();
        interfaceC719860S5l.hX(11, false);
        interfaceC719860S5l.hX(2, false);
        if (!VideoPublishEditModelExt.LJJLIIIJ(LLJJJIL())) {
            interfaceC719860S5l.hX(1, false);
        }
        ((InterfaceC719860S5l) this.u.getValue()).Wj0().observe(this, new AObjectS155S0100000_17(this, 9));
        LLJJJIL().musicVolume = 1.0f;
        LLJJJIL().voiceVolume = 1.0f;
        PoiContentSetting.LIZ.getClass();
        C0KNV c0knv = (C0KNV) SettingsManager.getInstance().getValueSafely("poi_content_setting", C0KNV.class, null);
        if (c0knv != null && c0knv.LJ() != 1) {
            z = false;
        } else {
            z = true;
        }
        if (z && LLJJL().LIZ) {
            String str = LLJJJIL().musicId;
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null && (musicId = aVMusic.getMusicId()) != null && Intrinsics.areEqual(musicId, str)) {
                C721270SAw.LJ("PoiImageEditingRootScene", "currentMusic != null && currentMusicId != null && currentMusicId == musicId");
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object objLJII = getDiContainer().LJII(null, StaticImageVideoAutoMusicLoader.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                StaticImageVideoAutoMusicLoader staticImageVideoAutoMusicLoader = (StaticImageVideoAutoMusicLoader) objLJII;
                staticImageVideoAutoMusicLoader.LJIIIZ = true;
                staticImageVideoAutoMusicLoader.LIZLLL = new ALambdaS901S0100000_17(this, 103);
                staticImageVideoAutoMusicLoader.LJIIJ = false;
                staticImageVideoAutoMusicLoader.LJIILIIL = LLJJL();
                Activity activity = getActivity();
                Intrinsics.checkNotNull(activity);
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                staticImageVideoAutoMusicLoader.LIZJ(applicationContext, LLJJJIL());
                if (str != null && str.length() != 0) {
                    observableLIZLLL = staticImageVideoAutoMusicLoader.LJ(str);
                } else {
                    observableLIZLLL = staticImageVideoAutoMusicLoader.LIZLLL();
                }
                C721270SAw.LJ("PoiImageEditingRootScene", "loadMusicStart");
                this.k.add(observableLIZLLL.subscribe(new AConsumerS104S0100000_17(new ALambdaS45S0100100_17(jCurrentTimeMillis, staticImageVideoAutoMusicLoader, 0), 5), new AConsumerS104S0100000_17(new ALambdaS45S0100100_17(jCurrentTimeMillis, staticImageVideoAutoMusicLoader, 1), 5)));
            }
        } else {
            C721270SAw.LJ("PoiImageEditingRootScene", "!enableMusicAsyncLoad || !mPoiImageEditModel.needLoadMusic");
        }
        PoiEditPageMobHelper.LIZ(LLJJJIL());
        Activity activity2 = getActivity();
        if (activity2 != null && (intent = activity2.getIntent()) != null && (stringExtra = intent.getStringExtra("extra_enter_edit_transfer_event_name")) != null) {
            PoiEditPageMobHelper.LIZJ(stringExtra);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    public PoiImageEditingRootScene(ObjectContainer objectContainer, String veImagePoolSessionKey) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        Intrinsics.checkNotNullParameter(veImagePoolSessionKey, "veImagePoolSessionKey");
        this.a = objectContainer;
        this.b = veImagePoolSessionKey;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 150));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 142));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 285));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 286));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 149));
        this.k = new CompositeDisposable();
        this.l = GamoraAlsExtKt.LIZ(this, C0S7H.class);
        this.f11685m = GamoraAlsExtKt.LIZ(this, C0S5Q.class);
        this.n = GamoraAlsExtKt.LIZIZ(this, InterfaceC719760S5b.class);
        this.o = GamoraAlsExtKt.LIZIZ(this, InterfaceC727360SYh.class);
        this.p = GamoraAlsExtKt.LIZ(this, InterfaceC716300RwX.class);
        this.q = GamoraAlsExtKt.LIZ(this, InterfaceC520690KNk.class);
        this.r = GamoraAlsExtKt.LIZIZ(this, C0S5B.class);
        this.s = GamoraAlsExtKt.LIZ(this, C0R7N.class);
        this.f11686t = GamoraAlsExtKt.LIZ(this, InterfaceC720500S7x.class);
        this.u = GamoraAlsExtKt.LIZ(this, InterfaceC719860S5l.class);
        this.v = GamoraAlsExtKt.LIZIZ(this, InterfaceC716750RxG.class);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 404));
        this.B = true;
        this.C = true;
        this.D = 1.0f;
        this.G = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 143));
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e5f, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.j = viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.hf7);
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.h = C0S5Y.LIZ(context, viewGroup2);
        return viewGroup;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
