package com.bytedance.android.sif.container.loader;

import X.AbstractC1541720q75;
import X.C1541590q6s;
import X.C1541670q70;
import X.C1541770q7A;
import X.InterfaceC1541730q76;
import X.InterfaceC1542230q7u;
import X.InterfaceC1550700qLZ;
import X.InterfaceC1553110qPS;
import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.sif.container.SifContainerFragment;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SifContainerFragmentLoader implements InterfaceC1542230q7u {
    public static final Lazy<SparseArray<Map<String, WeakReference<SifContainerFragment>>>> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(83));

    @Override // X.InterfaceC1542230q7u
    public final InterfaceC1553110qPS load(final SifLoaderBuilder sifLoaderBuilder) {
        Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
        InterfaceC1541730q76 interfaceC1541730q76 = sifLoaderBuilder.LIZIZ;
        Intrinsics.checkNotNull(interfaceC1541730q76, "null cannot be cast to non-null type com.bytedance.android.sif.container.ContainerFragmentStrategy");
        final AbstractC1541720q75 abstractC1541720q75 = (AbstractC1541720q75) interfaceC1541730q76;
        C1541590q6s c1541590q6s = new C1541590q6s(abstractC1541720q75.LIZ());
        final SifContainerFragment sifContainerFragment = new SifContainerFragment();
        sifContainerFragment.f7298m = "sif";
        sifContainerFragment.e = sifLoaderBuilder;
        sifContainerFragment.c = c1541590q6s;
        Uri uri = C1541770q7A.LIZJ(sifLoaderBuilder, sifLoaderBuilder.LIZ);
        Intrinsics.checkNotNullParameter(uri, "uri");
        sifContainerFragment.f = uri;
        C1541670q70 c1541670q70LIZIZ = abstractC1541720q75.LIZIZ();
        if (c1541670q70LIZIZ != null) {
            sifContainerFragment.j = c1541670q70LIZIZ;
        }
        if (!abstractC1541720q75.LIZJ()) {
            sifContainerFragment.h = true;
        }
        abstractC1541720q75.LIZLLL(sifContainerFragment);
        return new InterfaceC1550700qLZ() { // from class: X.0q71
            @Override // X.InterfaceC1550700qLZ
            public final void onShow() {
                sifContainerFragment.getClass();
            }

            @Override // X.InterfaceC1553110qPS
            public final void reload() {
                sifContainerFragment.reLoadUri();
            }

            @Override // X.InterfaceC1553110qPS
            public final ViewGroup getBulletContainer() {
                AbstractC1543270q9a abstractC1543270q9a = sifContainerFragment.d;
                if (abstractC1543270q9a != null) {
                    return abstractC1543270q9a.provideBulletContainer();
                }
                return null;
            }

            @Override // X.InterfaceC1550700qLZ
            public final void onHide() {
                AbstractC1543270q9a abstractC1543270q9a = sifContainerFragment.d;
                if (abstractC1543270q9a != null) {
                    abstractC1543270q9a.LJIILIIL();
                }
            }

            @Override // X.InterfaceC1553110qPS
            public final ViewGroup LIZ() {
                View view;
                AbstractC1543270q9a abstractC1543270q9a = sifContainerFragment.d;
                if (abstractC1543270q9a != null) {
                    view = abstractC1543270q9a.f3411J;
                } else {
                    view = null;
                }
                if (!(view instanceof ViewGroup)) {
                    return null;
                }
                return (ViewGroup) view;
            }

            @Override // X.InterfaceC1553110qPS
            public final View LIZIZ() {
                View view;
                AbstractC1543270q9a abstractC1543270q9a = sifContainerFragment.d;
                if (abstractC1543270q9a == null || (view = abstractC1543270q9a.f3411J) == null) {
                    return null;
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ybg);
            }

            @Override // X.InterfaceC1553110qPS
            public final ViewGroup LIZJ() {
                View view;
                AbstractC1543270q9a abstractC1543270q9a = sifContainerFragment.d;
                if (abstractC1543270q9a == null || (view = abstractC1543270q9a.f3411J) == null) {
                    return null;
                }
                return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ybf);
            }

            @Override // X.InterfaceC1553110qPS
            public final ViewGroup jh() {
                View view;
                AbstractC1543270q9a abstractC1543270q9a = sifContainerFragment.d;
                if (abstractC1543270q9a == null || (view = abstractC1543270q9a.f3411J) == null) {
                    return null;
                }
                return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ybm);
            }

            @Override // X.InterfaceC1550700qLZ
            public final void loadNewUrl(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                AbstractC1543270q9a abstractC1543270q9a = sifContainerFragment.d;
                if (abstractC1543270q9a != null) {
                    abstractC1543270q9a.LIZIZ();
                }
                SifContainerFragment sifContainerFragment2 = sifContainerFragment;
                Uri uri2 = C1541770q7A.LIZJ(sifLoaderBuilder, url);
                sifContainerFragment2.getClass();
                Intrinsics.checkNotNullParameter(uri2, "uri");
                sifContainerFragment2.f = uri2;
                sifContainerFragment.wV(abstractC1541720q75.LIZ(), false);
            }

            @Override // X.InterfaceC1550700qLZ, X.InterfaceC1553110qPS
            public void onEvent(final String name, final Object obj) {
                Intrinsics.checkNotNullParameter(name, "name");
                sifContainerFragment.onEvent(new IEvent(name, obj) { // from class: X.0q72
                    public final String LIZ;
                    public final Object LIZIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZIZ;
                    }

                    {
                        this.LIZ = name;
                        this.LIZIZ = obj;
                    }
                });
            }
        };
    }
}
