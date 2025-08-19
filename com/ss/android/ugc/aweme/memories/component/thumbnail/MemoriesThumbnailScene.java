package com.ss.android.ugc.aweme.memories.component.thumbnail;

import X.C0QX2;
import X.C1374960lm7;
import X.C1386870m5K;
import X.C1386880m5L;
import X.C1386890m5M;
import X.C1386900m5N;
import X.C1386920m5P;
import X.C1387700m6f;
import X.C2268221DjV;
import X.C736230Sna;
import X.C759160TjT;
import X.InterfaceC1386740m57;
import X.InterfaceC1387010m5Y;
import X.InterfaceC2289691Ed2;
import X.InterfaceC674680QRr;
import Y.ASListenerS19S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene;
import com.ss.android.ugc.aweme.memories.data.IThumbnailFling;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryBottomUIOptimize;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryOptimize;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryWhiteSelectedBGEnable;
import com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesAdapter;
import com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesBaseViewHolder;
import com.ss.android.ugc.aweme.memories.ui.gallery.GalleryThumbnailView;
import com.ss.android.ugc.aweme.memories.ui.gallery.GalleryZoomLayoutManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class MemoriesThumbnailScene extends UIScene<C1374960lm7, C1386920m5P> implements InterfaceC1386740m57 {
    public ViewGroup a;
    public GalleryThumbnailView b;
    public View c;
    public TextView d;
    public View e;
    public MemoriesAdapter i;
    public GalleryZoomLayoutManager j;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f11225m;
    public int n;
    public Aweme o;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 532));
    public final float g = UIUtils.dip2Px(10.0f);
    public final int h = (int) C736230Sna.LIZ(55.0f);
    public final float k = UIUtils.dip2Px(12.0f);
    public final boolean p = C0QX2.LIZ(C2268221DjV.LIZIZ());
    public final C1386870m5K q = new InterfaceC674680QRr() { // from class: X.0m5K
        @Override // X.InterfaceC674680QRr
        public final void LIZ(int i, MemoriesBaseViewHolder memoriesBaseViewHolder) {
            MemoriesThumbnailScene memoriesThumbnailScene = this.LIZ;
            if (memoriesThumbnailScene.f11225m != 0) {
                return;
            }
            GalleryThumbnailView galleryThumbnailView = null;
            memoriesThumbnailScene.LLJJL(null);
            GalleryZoomLayoutManager galleryZoomLayoutManager = this.LIZ.j;
            Intrinsics.checkNotNull(galleryZoomLayoutManager);
            if (galleryZoomLayoutManager.c == i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MemoriesThumbnailScene onItemClick: ");
                sb.append(this.LIZ.o);
                sb.append(' ');
                this.LIZ.getClass();
                sb.append((Object) null);
                StringBuilderCache.release(sb);
                return;
            }
            if (this.LIZ.n != i) {
                MemoriesDataCenter.LJI(0, i, null);
            }
            MemoriesThumbnailScene memoriesThumbnailScene2 = this.LIZ;
            memoriesThumbnailScene2.n = i;
            GalleryThumbnailView galleryThumbnailView2 = memoriesThumbnailScene2.b;
            if (galleryThumbnailView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                galleryThumbnailView = galleryThumbnailView2;
            }
            galleryThumbnailView.smoothScrollToPosition(i);
        }
    };
    public final C1386880m5L r = new InterfaceC2289691Ed2() { // from class: X.0m5L
        @Override // X.InterfaceC2289691Ed2
        public final void LIZ(int i, boolean z) {
            IThumbnailFling.FlingStatus flingStatus;
            if (z) {
                flingStatus = IThumbnailFling.FlingStatus.FLINGING;
            } else {
                flingStatus = IThumbnailFling.FlingStatus.END;
            }
            MemoriesDataCenter.LJI(0, i, flingStatus);
        }

        @Override // X.InterfaceC2289691Ed2
        public final void LIZIZ(View view, int i) {
            Integer numValueOf;
            if (view == null) {
                return;
            }
            if (this.LIZ.p) {
                view.performAccessibilityAction(64, null);
                view.sendAccessibilityEvent(32768);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h6_res_0x7f0aacae);
            MemoriesAdapter memoriesAdapter = this.LIZ.i;
            if (memoriesAdapter != null) {
                numValueOf = Integer.valueOf(memoriesAdapter.getItemViewType(i));
            } else {
                numValueOf = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTranslationX() == 0.0f && numValueOf != null && numValueOf.intValue() != -2 && numValueOf.intValue() != -1) {
                numValueOf.intValue();
            }
            if (this.LIZ.n != i) {
                MemoriesDataCenter.LJI(0, i, null);
            }
            this.LIZ.n = i;
        }
    };
    public final C1386900m5N s = new InterfaceC1387010m5Y() { // from class: X.0m5N
        @Override // X.InterfaceC1387010m5Y
        public final void LIZ(View view, float f) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h6_res_0x7f0aacae);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h4_res_0x7f0aacac);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h9_res_0x7f0aacb1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h5_res_0x7f0aacad);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0go_res_0x7f0aac71);
            float fAbs = Math.abs(f);
            Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.zyh);
            if (tag != null && Intrinsics.areEqual(tag, Boolean.TRUE)) {
                float f2 = this.LIZ.g * f;
                float f3 = (1 + 0.25f) - (0.25f * fAbs);
                view.setScaleX(f3);
                view.setScaleY(f3);
                view.setTranslationX(f2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(fAbs);
                }
            } else {
                float f4 = this.LIZ.g * f;
                float f5 = (1 + 0.25f) - (0.25f * fAbs);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(fAbs);
                }
                view.setScaleX(f5);
                view.setScaleY(f5);
                view.setTranslationX(f4);
            }
            view.invalidate();
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final C1386890m5M f11226t = new InterfaceC1387010m5Y() { // from class: X.0m5M
        @Override // X.InterfaceC1387010m5Y
        public final void LIZ(View view, float f) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h6_res_0x7f0aacae);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h4_res_0x7f0aacac);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0h5_res_0x7f0aacad);
            float fAbs = Math.abs(f);
            Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getTag(R.id.zyh);
            if (PastMemoryWhiteSelectedBGEnable.LIZ()) {
                if (tag != null && Intrinsics.areEqual(tag, Boolean.TRUE)) {
                    float f2 = this.LIZ.k * f;
                    float f3 = 1;
                    float f4 = (f3 + 0.42105263f) - (0.42105263f * fAbs);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(f4);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setScaleY((f3 + 0.18181819f) - (0.18181819f * fAbs));
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setScaleX((f3 / f4) * ((f3 + 0.57575756f) - (0.57575756f * fAbs)));
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(f4 * 0.7f);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(f2);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setTranslationX((-2) * (f3 - fAbs));
                } else {
                    float f5 = this.LIZ.k * f;
                    float f6 = 1;
                    float f7 = (f6 + 0.4473684f) - (0.4473684f * fAbs);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(f7);
                    float f8 = (f6 + 0.57575756f) - (fAbs * 0.57575756f);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(f8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleX((f6 / f7) * f8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(f5);
                }
            } else if (tag != null && Intrinsics.areEqual(tag, Boolean.TRUE)) {
                float f9 = this.LIZ.k * f;
                float f10 = (1 + 0.33f) - (fAbs * 0.33f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(0.7f * f10);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(f10);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(f9);
            } else {
                float f11 = this.LIZ.k * f;
                float f12 = (1 + 0.33f) - (fAbs * 0.33f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(f12);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(f12);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(f11);
            }
            view.invalidate();
        }
    };
    public final ASListenerS19S0100000_29 u = new ASListenerS19S0100000_29(this, 10);

    @Override // X.InterfaceC1386730m56
    public final void LJJJJJL(Memento memento) {
    }

    @Override // X.InterfaceC1386750m58
    public final void LJJLIIIJJIZ(int i, int i2) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLFII() {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLLLIIIILLL(String str) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLZIL(int i, int i2) {
    }

    @Override // X.InterfaceC1386750m58
    public final void b() {
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        MemoriesDataCenter.LJIIIIZZ(this);
        GalleryZoomLayoutManager galleryZoomLayoutManager = this.j;
        if (galleryZoomLayoutManager != null) {
            galleryZoomLayoutManager.LJIJJ();
        }
    }

    public final void LLJJJIL() {
        if (PastMemoryWhiteSelectedBGEnable.LIZ()) {
            Object value = this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).setVisibility(0);
        }
    }

    public final void LLJJJ() {
        MemoriesAdapter memoriesAdapter = this.i;
        if (memoriesAdapter != null) {
            memoriesAdapter.LLLLJI(true);
        }
        GalleryThumbnailView galleryThumbnailView = this.b;
        if (galleryThumbnailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            galleryThumbnailView = null;
        }
        galleryThumbnailView.setVisibility(8);
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setVisibility(8);
    }

    public final boolean hasMore() {
        boolean zHasMore = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().hasMore();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[hasMore][thumbnail] hasMore=");
        sb.append(zHasMore);
        C1387700m6f.LIZIZ("MemoriesThumbnailScene", StringBuilderCache.release(sb));
        return zHasMore;
    }

    public final void LLJJIJIIJIL() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z;
        C1387700m6f.LIZIZ("MemoriesThumbnailScene", "[initialList][thumbnail]");
        if (getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            Activity activity = getActivity();
            if (activity != null) {
                boolValueOf = Boolean.valueOf(activity.isDestroyed());
            } else {
                boolValueOf = null;
            }
            if (!C759160TjT.LIZLLL(boolValueOf) && getActivity() != null) {
                Activity activity2 = getActivity();
                if (activity2 != null) {
                    boolValueOf2 = Boolean.valueOf(activity2.isDestroyed());
                } else {
                    boolValueOf2 = null;
                }
                if (!C759160TjT.LIZLLL(boolValueOf2)) {
                    if (this.i != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        C1387700m6f.LIZIZ("MemoriesThumbnailScene", "[initList][thumbnail]");
                        GalleryThumbnailView galleryThumbnailView = this.b;
                        if (galleryThumbnailView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            galleryThumbnailView = null;
                        }
                        galleryThumbnailView.setVisibility(0);
                        ViewGroup viewGroup = this.a;
                        if (viewGroup == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                            viewGroup = null;
                        }
                        Context context = viewGroup.getContext();
                        ViewGroup viewGroup2 = this.a;
                        if (viewGroup2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                            viewGroup2 = null;
                        }
                        Context context2 = viewGroup2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        this.i = new MemoriesAdapter(context2, 0);
                        Intrinsics.checkNotNull(context);
                        GalleryZoomLayoutManager galleryZoomLayoutManager = new GalleryZoomLayoutManager(context);
                        this.j = galleryZoomLayoutManager;
                        galleryZoomLayoutManager.LJIJJ();
                        GalleryZoomLayoutManager galleryZoomLayoutManager2 = this.j;
                        if (galleryZoomLayoutManager2 != null) {
                            GalleryThumbnailView galleryThumbnailView2 = this.b;
                            if (galleryThumbnailView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                                galleryThumbnailView2 = null;
                            }
                            galleryZoomLayoutManager2.LJIILLIIL(galleryThumbnailView2);
                        }
                        GalleryZoomLayoutManager galleryZoomLayoutManager3 = this.j;
                        if (galleryZoomLayoutManager3 != null) {
                            galleryZoomLayoutManager3.k = this.r;
                        }
                        MemoriesAdapter memoriesAdapter = this.i;
                        Intrinsics.checkNotNull(memoriesAdapter);
                        memoriesAdapter.b = this.q;
                        if (!PastMemoryOptimize.LIZ()) {
                            GalleryZoomLayoutManager galleryZoomLayoutManager4 = this.j;
                            if (galleryZoomLayoutManager4 != null) {
                                galleryZoomLayoutManager4.j = this.f11226t;
                            }
                        } else {
                            GalleryZoomLayoutManager galleryZoomLayoutManager5 = this.j;
                            if (galleryZoomLayoutManager5 != null) {
                                galleryZoomLayoutManager5.j = this.s;
                            }
                        }
                        GalleryThumbnailView galleryThumbnailView3 = this.b;
                        if (galleryThumbnailView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            galleryThumbnailView3 = null;
                        }
                        galleryThumbnailView3.setAdapter(this.i);
                        GalleryThumbnailView galleryThumbnailView4 = this.b;
                        if (galleryThumbnailView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            galleryThumbnailView4 = null;
                        }
                        galleryThumbnailView4.addOnScrollListener(this.u);
                        GalleryThumbnailView galleryThumbnailView5 = this.b;
                        if (galleryThumbnailView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            galleryThumbnailView5 = null;
                        }
                        galleryThumbnailView5.setClipChildren(false);
                        GalleryThumbnailView galleryThumbnailView6 = this.b;
                        if (galleryThumbnailView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            galleryThumbnailView6 = null;
                        }
                        galleryThumbnailView6.setHasFixedSize(true);
                    }
                    if (this.l) {
                        GalleryThumbnailView galleryThumbnailView7 = this.b;
                        if (galleryThumbnailView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            galleryThumbnailView7 = null;
                        }
                        galleryThumbnailView7.setVisibility(0);
                        LLJJJIL();
                        MemoriesAdapter memoriesAdapter2 = this.i;
                        if (memoriesAdapter2 != null) {
                            memoriesAdapter2.setData(MemoriesDataCenter.LIZLLL(null));
                        }
                        if (!MemoriesDataCenter.LIZLLL(null).isEmpty()) {
                            MemoriesDataCenter.LJII(0, 0, null, new Pair(0, 0));
                            return;
                        }
                        return;
                    }
                    LLJJJ();
                }
            }
        }
    }

    @Override // X.InterfaceC1386750m58
    public final void LLLLZ(List<Memento> appendList) {
        Intrinsics.checkNotNullParameter(appendList, "appendList");
    }

    public final void LLJJL(GalleryThumbnailView galleryThumbnailView) {
        Object objCreateFailure;
        Vibrator vibrator;
        if (galleryThumbnailView == null) {
            try {
                ViewGroup viewGroup = this.a;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup = null;
                }
                Object systemService = viewGroup.getContext().getSystemService("vibrator");
                if (systemService instanceof Vibrator) {
                    vibrator = (Vibrator) systemService;
                } else {
                    vibrator = null;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    VibrationEffect vibrationEffectCreateOneShot = VibrationEffect.createOneShot(10L, 255);
                    if (vibrator != null) {
                        vibrator.vibrate(vibrationEffectCreateOneShot, (AudioAttributes) null);
                        return;
                    }
                    return;
                }
                if (vibrator != null) {
                    vibrator.vibrate(10L);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.com3.thumbnail.MemoriesThumbnailScene", "vib", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        try {
            objCreateFailure = Boolean.valueOf(galleryThumbnailView.performHapticFeedback(1, 2));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.com3.thumbnail.MemoriesThumbnailScene", "saf1per1hapfee", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1387700m6f.LJFF(thM1869exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        ((Boolean) objCreateFailure).booleanValue();
    }

    public final void LLJJIJIL(final int i) {
        int itemCount;
        C1387700m6f.LIZIZ("MemoriesThumbnailScene", "[loadMore][thumbnail] start");
        GalleryThumbnailView galleryThumbnailView = this.b;
        if (galleryThumbnailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            galleryThumbnailView = null;
        }
        if (galleryThumbnailView.getLayoutManager() != null && hasMore()) {
            GalleryThumbnailView galleryThumbnailView2 = this.b;
            if (galleryThumbnailView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                galleryThumbnailView2 = null;
            }
            if (galleryThumbnailView2.getLayoutManager() instanceof GalleryZoomLayoutManager) {
                GalleryThumbnailView galleryThumbnailView3 = this.b;
                if (galleryThumbnailView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    galleryThumbnailView3 = null;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) galleryThumbnailView3.getLayoutManager();
                Intrinsics.checkNotNull(linearLayoutManager);
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                MemoriesAdapter memoriesAdapter = this.i;
                if (memoriesAdapter != null) {
                    itemCount = memoriesAdapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (itemCount - iFindLastVisibleItemPosition < 20) {
                    C1387700m6f.LIZIZ("MemoriesThumbnailScene", "[loadMore][thumbnail] loading");
                    MemoriesAdapter memoriesAdapter2 = this.i;
                    if (memoriesAdapter2 != null) {
                        memoriesAdapter2.LLLLLLLZIL();
                    }
                    getUiActions().LIZ.invoke(PlaceholderAweme.StatusType.DEFAULT);
                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().loadMoreMemories(20, new IMemoryLoadCallback() { // from class: X.0m5J
                        @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                        public final void onEmpty() {
                            C1387700m6f.LIZIZ("MemoriesThumbnailScene", "[loadMore][thumbnail] fetch memory empty");
                            if (i == 1) {
                                GalleryThumbnailView galleryThumbnailView4 = this.b;
                                GalleryThumbnailView galleryThumbnailView5 = null;
                                if (galleryThumbnailView4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                                    galleryThumbnailView4 = null;
                                }
                                Context context = galleryThumbnailView4.getContext();
                                GalleryThumbnailView galleryThumbnailView6 = this.b;
                                if (galleryThumbnailView6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                                } else {
                                    galleryThumbnailView5 = galleryThumbnailView6;
                                }
                                CreativeStyleToastFactory.LIZJ(context, galleryThumbnailView5.getContext().getString(R.string.__res_0x7f1157a9));
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                        public final void onResult(List<? extends Memory> result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            C1387700m6f.LIZIZ("MemoriesThumbnailScene", "[loadMore][thumbnail] fetch memory success");
                        }

                        @Override // com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoryLoadCallback
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            if (i != 1) {
                                MemoriesAdapter memoriesAdapter3 = this.i;
                                if (memoriesAdapter3 != null) {
                                    memoriesAdapter3.LLLLLLLLLL();
                                }
                                this.getUiActions().LIZ.invoke(PlaceholderAweme.StatusType.NET_ERROR);
                            }
                            C1387700m6f.LIZIZ("MemoriesThumbnailScene", "[loadMore][thumbnail] fetch memory error");
                        }
                    });
                }
            }
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        View view;
        super.onActivityCreated(bundle);
        MemoriesDataCenter.LJ(this);
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        Object parent = viewGroup.getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = AVScreenAdaptPresenter.LIZ.LJIILJJIL(null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene.onActivityCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374960lm7) obj).LIZ;
            }
        }), new ALambdaS913S0100000_29(this, 436));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene.onActivityCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374960lm7) obj).LIZIZ;
            }
        }), new ALambdaS913S0100000_29(this, 437));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene.onActivityCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374960lm7) obj).LIZJ;
            }
        }), new ALambdaS913S0100000_29(this, 438));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene.onActivityCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374960lm7) obj).LIZLLL;
            }
        }), new ALambdaS913S0100000_29(this, 439));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene.onActivityCreated.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374960lm7) obj).LJ;
            }
        }), new ALambdaS913S0100000_29(this, 434));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene.onActivityCreated.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374960lm7) obj).LJFF;
            }
        }), new ALambdaS913S0100000_29(this, 435));
    }

    @Override // X.InterfaceC1386730m56
    public final void LLJJJJ(List awemes, boolean z) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(final View view, Bundle bundle) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1387700m6f.LIZIZ("MemoriesThumbnailScene", "[onViewCreated][thumbnail]");
        View view2 = this.c;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3eo_res_0x7f0abf14);
        } else {
            textView = null;
        }
        this.d = textView;
        View view3 = this.c;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._3ep_res_0x7f0abf15);
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374960lm7) obj).LJI;
            }
        }, null, new ALambdaS885S0100000_1(view, 212), 2, null);
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0486
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                float fDip2Px;
                view.removeOnLayoutChangeListener(this);
                int i9 = C14HE.LJIIL;
                if (!C920003bv.LIZ.LJIIIIZZ) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpp).setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qpr).setVisibility(0);
                    fDip2Px = UIUtils.dip2Px(66.0f);
                } else {
                    fDip2Px = UIUtils.dip2Px(8.0f);
                }
                ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qps).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = (int) fDip2Px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qps), marginLayoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qps).setVisibility(0);
            }
        });
        View view4 = this.c;
        if (view4 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view4, new ALambdaS913S0100000_29(this, 440));
        }
        LLJJIJIIJIL();
    }

    @Override // com.ss.android.ugc.aweme.memories.data.IThumbnailFling
    public final void LJLJJL(Pair<Integer, Integer> curAwemePos, int i, IThumbnailFling.FlingStatus status) {
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
        Intrinsics.checkNotNullParameter(status, "status");
        if (status != IThumbnailFling.FlingStatus.END) {
            GalleryThumbnailView galleryThumbnailView = this.b;
            if (galleryThumbnailView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                galleryThumbnailView = null;
            }
            LLJJL(galleryThumbnailView);
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        View view;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d43f0, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qpq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (GalleryThumbnailView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qp_);
        this.e = viewGroup;
        this.a = viewGroup;
        if (PastMemoryBottomUIOptimize.LIZ() && (view = this.e) != null) {
            ViewExKt.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
        }
        if (PastMemoryOptimize.LIZ()) {
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0gm_res_0x7f0aac6f);
        }
        if (PastMemoryWhiteSelectedBGEnable.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qps);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.height = this.h;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, marginLayoutParams);
            }
            GalleryThumbnailView galleryThumbnailView = this.b;
            if (galleryThumbnailView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                galleryThumbnailView = null;
            }
            ViewGroup.LayoutParams layoutParams2 = galleryThumbnailView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.height = this.h;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(galleryThumbnailView, marginLayoutParams2);
        }
        C1387700m6f.LIZIZ("MemoriesThumbnailScene", "[onCreateView][thumbnail]");
        return viewGroup;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016e  */
    @Override // X.InterfaceC1386740m57
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(int r11, final int r12, kotlin.Pair r13) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene.m(int, int, kotlin.Pair):void");
    }
}
