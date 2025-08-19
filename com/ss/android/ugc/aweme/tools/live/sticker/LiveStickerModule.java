package com.ss.android.ugc.aweme.tools.live.sticker;

import X.AbstractC716790RxK;
import X.C0G77;
import X.C0G8B;
import X.C0GR3;
import X.C0GU1;
import X.C0JXB;
import X.C0R3E;
import X.C0RBT;
import X.C0RO1;
import X.C0RQ1;
import X.C0RSB;
import X.C0RV4;
import X.C0RVS;
import X.C0RVY;
import X.C0RVZ;
import X.C2268221DjV;
import X.C406090FpM;
import X.C701070RVe;
import X.C701180RVp;
import X.C716760RxH;
import X.InterfaceC1825350xUY;
import X.InterfaceC288860BDt;
import X.InterfaceC413960G4x;
import X.InterfaceC691960QyN;
import X.InterfaceC692370Qz2;
import X.InterfaceC700130RRo;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.StickerTagChangeData;
import com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.favorite.FavoriteViewStickerHandler;
import com.ss.android.ugc.aweme.sticker.preference.StickerPreferencesLiveAdapter;
import com.ss.android.ugc.aweme.sticker.presenter.BaseStickerModule;
import com.ss.android.ugc.aweme.sticker.presenter.DefaultStickerDataManager;
import com.ss.android.ugc.aweme.sticker.repository.internals.postprocessor.favorite.fetcher.FavoriteStickerFetcher;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.category.FavoriteCategoryView;
import com.ss.android.ugc.aweme.tools.live.sticker.LiveStickerModule;
import com.ss.android.ugc.aweme.tools.live.sticker.interceptor.StickerCheckStoragePermissionInterceptor;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LiveStickerModule extends BaseStickerModule implements ByteXGenericLifecycleObserver {
    public final C0RVS A;
    public final ObjectContainer B;
    public final Lazy C;
    public volatile boolean D;
    public final C0RVZ E;
    public C0JXB F;
    public final AppCompatActivity n;
    public final LifecycleOwner o;
    public final String p;
    public final Lazy<C0GU1> q;
    public final DefaultStickerDataManager r;
    public final C701070RVe s;

    /* renamed from: t, reason: collision with root package name */
    public final C0RV4 f13612t;
    public final C0RSB u;
    public volatile boolean v;
    public Effect w;
    public FrameLayout x;
    public FragmentManager y;
    public final CompositeDisposable z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            release();
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final InterfaceC700130RRo B() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.BaseStickerModule
    public final C0RBT De() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.BaseStickerModule, com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final LifecycleOwner getLifecycleOwner() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.sticker.presenter.IStickerModule
    public final InterfaceC691960QyN z() {
        return this.f13612t;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void release() {
        this.r.onDestroy();
        this.z.clear();
        if (this.q.isInitialized()) {
            this.q.getValue().removeListener();
        }
        if (this.D) {
            this.D = false;
            MessageCenter.removeListener(this.E);
        }
    }

    public final void LJ(C0JXB c0jxb) {
        if (!C2268221DjV.LIZ().LJIILLIIL().isRecordActivity(this.n)) {
            return;
        }
        this.F = c0jxb;
        if (!this.D) {
            this.D = true;
            MessageCenter.addListener(this.E);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0RVZ] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0RSB] */
    public LiveStickerModule(final AppCompatActivity activity, final LifecycleOwner lifecycleOwner, String panel) {
        super(activity, C0RQ1.LIZ, 0, false);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.n = activity;
        this.o = lifecycleOwner;
        this.p = panel;
        Lazy<C0GU1> lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1084));
        this.q = lazy;
        final DefaultStickerDataManager defaultStickerDataManagerCreate = C2268221DjV.LIZ().LJIILLIIL().getEffectService().recordStickerDataManagerFactory(null, activity, null, new C0G77("livestreaming", true, false, true, 0, null, false, null, 0, null, null, null, false, null, false, false, false, 0, false, false, false, 0, 0, false, null, 0, null, null, null, null, false, -16, 3), C2268221DjV.LIZ().LJIILLIIL().getEffectService().createStickerMusicFetcher(), lazy.getValue(), C0G8B.LIZ(activity)).create();
        C0RO1 c0ro1LIZ = defaultStickerDataManagerCreate.i.LIZ();
        C0RVY filter = C0RVY.LIZ;
        Intrinsics.checkNotNullParameter(c0ro1LIZ, "<this>");
        Intrinsics.checkNotNullParameter(filter, "filter");
        C701180RVp c701180RVpLIZIZ = c0ro1LIZ.LIZIZ();
        c701180RVpLIZIZ.LIZ(filter);
        c701180RVpLIZIZ.LIZIZ();
        this.r = defaultStickerDataManagerCreate;
        this.s = C701070RVe.LIZ;
        C0RV4 c0rv4 = new C0RV4(defaultStickerDataManagerCreate, null, 30);
        this.f13612t = c0rv4;
        this.u = new C0GR3() { // from class: X.0RSB
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                C0ROC c0roc;
                if (i != 4 || (c0roc = this.a.l) == null || !c0roc.isShowing()) {
                    return false;
                }
                C0ROC c0roc2 = this.a.l;
                if (c0roc2 != null) {
                    c0roc2.hide();
                }
                return true;
            }
        };
        this.v = true;
        this.z = new CompositeDisposable();
        final C0RVS c0rvs = new C0RVS();
        this.A = c0rvs;
        C716760RxH c716760RxH = new C716760RxH();
        Intrinsics.checkNotNullExpressionValue(c716760RxH.LIZLLL(InterfaceC288860BDt.class, null, new AbstractC716790RxK<InterfaceC288860BDt>() { // from class: X.0RRV
            @Override // X.AbstractC716790RxK
            public final InterfaceC288860BDt LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return C2268221DjV.LIZ().LJIILLIIL().getEffectService().createFavoriteStickerProcessor();
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(c716760RxH.LIZLLL(InterfaceC1825350xUY.class, null, new AbstractC716790RxK<InterfaceC1825350xUY<?, ?>>() { // from class: X.0RVT
            @Override // X.AbstractC716790RxK
            public final InterfaceC1825350xUY<?, ?> LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                C0RHG c0rhg = new C0RHG(null);
                c0rhg.LIZ("sticker_category:favorite", new FavoriteCategoryView(this.LIZIZ.n, (InterfaceC288860BDt) container.LJII(null, InterfaceC288860BDt.class), this.LIZIZ.r, (C0R3E) container.LJII(null, C0R3E.class)));
                return c0rhg;
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(c716760RxH.LIZLLL(C0R3E.class, null, new AbstractC716790RxK<C0R3E>() { // from class: X.0RRP
            /* JADX WARN: Type inference failed for: r0v4, types: [X.0R3E, java.lang.Object] */
            @Override // X.AbstractC716790RxK
            public final C0R3E LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                C841800WtT c841800WtT = new C841800WtT(new C02LY());
                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                return c841800WtT.LIZ(applicationLIZIZ, StickerPreferencesLiveAdapter.class);
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        ObjectContainer objectContainerLIZ = c716760RxH.LIZ();
        Intrinsics.checkNotNullExpressionValue(objectContainerLIZ, "build(...)");
        this.B = objectContainerLIZ;
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(824));
        lifecycleOwner.getLifecycle().addObserver(this);
        FavoriteStickerFetcher favoriteStickerFetcher = new FavoriteStickerFetcher(LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 494)));
        InterfaceC413960G4x interfaceC413960G4xLIZIZ = defaultStickerDataManagerCreate.i.LIZIZ();
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        interfaceC413960G4xLIZIZ.addCustomStickerCategory(new C406090FpM(favoriteStickerFetcher, applicationContext, true));
        final InterfaceC288860BDt interfaceC288860BDt = (InterfaceC288860BDt) objectContainerLIZ.LJII(null, InterfaceC288860BDt.class);
        final C0R3E c0r3e = (C0R3E) objectContainerLIZ.LJII(null, C0R3E.class);
        final ALambdaS847S0100000_16 aLambdaS847S0100000_16 = new ALambdaS847S0100000_16(this, 1083);
        c(new FavoriteViewStickerHandler(activity, lifecycleOwner, defaultStickerDataManagerCreate, c0rvs, interfaceC288860BDt, c0r3e, aLambdaS847S0100000_16) { // from class: X.0RVU
            @Override // com.ss.android.ugc.aweme.sticker.favorite.FavoriteViewStickerHandler, X.C0RQ2
            public final boolean LIZLLL(C700330RSi session) {
                Intrinsics.checkNotNullParameter(session, "session");
                Bundle bundle = session.LJ;
                if (bundle == null) {
                    return true;
                }
                Intrinsics.checkNotNull(bundle);
                if (!bundle.getBoolean("is_video_used_sticker")) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(activity, lifecycleOwner, interfaceC288860BDt, defaultStickerDataManagerCreate, c0rvs, c0r3e, null, aLambdaS847S0100000_16, 192);
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(defaultStickerDataManagerCreate, "stickerDataManager");
                Intrinsics.checkNotNullParameter(c0rvs, "stickerMobHelper");
                Intrinsics.checkNotNullParameter(interfaceC288860BDt, "favoriteStickerProcessor");
                Intrinsics.checkNotNullParameter(c0r3e, "stickerPreferences");
                Intrinsics.checkNotNullParameter(aLambdaS847S0100000_16, "configureProvider");
            }
        });
        c0rv4.LIZ(new InterfaceC692370Qz2() { // from class: X.0RVR
            @Override // X.InterfaceC692370Qz2
            public final <T> InterceptResult LIZ(C0RVK<T> request) throws Resources.NotFoundException {
                StickerTagChangeData stickerTagChangeData;
                String tabName;
                MutableLiveData mutableLiveDataGT;
                Intrinsics.checkNotNullParameter(request, "request");
                if (request instanceof C700680RTr) {
                    C700680RTr c700680RTr = (C700680RTr) request;
                    Effect effect = c700680RTr.LIZ;
                    C0ROC c0roc = this.LIZ.l;
                    if (c0roc != null && (mutableLiveDataGT = c0roc.gT()) != null) {
                        stickerTagChangeData = (StickerTagChangeData) mutableLiveDataGT.getValue();
                    } else {
                        stickerTagChangeData = null;
                    }
                    if (c700680RTr.LIZJ == RequestSource.UI_CLICK) {
                        if (stickerTagChangeData != null) {
                            tabName = stickerTagChangeData.getTabName();
                        }
                        tabName = "";
                        int i = c700680RTr.LIZIZ;
                        LiveStickerModule liveStickerModule = this.LIZ;
                        liveStickerModule.A.LJIIJ(effect, C701110RVi.LJFF(liveStickerModule.r, effect), tabName, "click_main_panel", i, false, null);
                    } else {
                        String[] stringArray = this.LIZ.n.getResources().getStringArray(R.array.__res_0x7f030017);
                        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                        tabName = (String) ArraysKt___ArraysKt.firstOrNull(stringArray);
                    }
                    if (tabName == null) {
                        tabName = "";
                    }
                    int i2 = c700680RTr.LIZIZ;
                    LiveStickerModule liveStickerModule2 = this.LIZ;
                    liveStickerModule2.A.LJIIJ(effect, C701110RVi.LJFF(liveStickerModule2.r, effect), tabName, "click_main_panel", i2, false, null);
                }
                return new InterceptResult(false, null);
            }
        });
        c0rv4.LIZ(new StickerCheckStoragePermissionInterceptor(activity));
        LIZLLL();
        this.E = new MessageCenter.Listener() { // from class: X.0RVZ
            @Override // com.bef.effectsdk.message.MessageCenter.Listener
            public final void onMessageReceived(int i, int i2, int i3, String str) {
                if (i != 45) {
                    if (i != 48) {
                        if (i == 49) {
                            LiveStickerModule liveStickerModule = this.a;
                            if (liveStickerModule.F != null) {
                                C1434690nKS.LIZIZ(liveStickerModule.w);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    LiveStickerModule liveStickerModule2 = this.a;
                    if (liveStickerModule2.F == null) {
                        return;
                    }
                    C1434690nKS.LIZIZ(liveStickerModule2.w);
                    return;
                }
                LiveStickerModule liveStickerModule3 = this.a;
                if (liveStickerModule3.F == null) {
                    return;
                }
                C1434690nKS.LIZIZ(liveStickerModule3.w);
            }
        };
    }
}
