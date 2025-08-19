package com.bytedance.android.shopping.yata.biz.popup;

import X.C0E37;
import X.C361570Dzk;
import X.C362460E2v;
import X.InterfaceC362430E2s;
import X.InterfaceC362440E2t;
import X.InterfaceC362450E2u;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PopupLayer implements InterfaceC362440E2t {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public FrameLayout LIZIZ;
    public InterfaceC362430E2s LIZJ;
    public C0E37 LIZLLL;

    @Override // X.C0E32
    public final void LIZIZ(C362460E2v card) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    @Override // X.C0E32
    public final void LIZLLL(C361570Dzk config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.C0E32
    public final void LJ(C362460E2v card) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    @Override // X.C0E32
    public final void LJFF(InterfaceC362450E2u card) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    public static final class UnInitializeExceptions extends RuntimeException {
        public UnInitializeExceptions() {
            super("must call popup layer init first");
        }
    }

    public final InterfaceC362450E2u LJIIIZ() {
        C0E37 c0e37 = this.LIZLLL;
        if (c0e37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("queue");
            c0e37 = null;
        }
        return c0e37.LIZJ();
    }

    @Override // X.InterfaceC362440E2t
    public final boolean dismiss(String str) {
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            InterfaceC362450E2u interfaceC362450E2uLJII = LJII(str);
            if (interfaceC362450E2uLJII != null) {
                interfaceC362450E2uLJII.dismiss();
            }
            if (LJII(str) != null) {
                return true;
            }
            return false;
        }
        C0E37 c0e37 = this.LIZLLL;
        C0E37 c0e372 = null;
        if (c0e37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("queue");
            c0e37 = null;
        }
        InterfaceC362450E2u interfaceC362450E2uLIZJ = c0e37.LIZJ();
        if (interfaceC362450E2uLIZJ != null) {
            interfaceC362450E2uLIZJ.dismiss();
        }
        C0E37 c0e373 = this.LIZLLL;
        if (c0e373 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("queue");
        } else {
            c0e372 = c0e373;
        }
        if (c0e372.LIZJ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0E32
    public final void LIZ(C362460E2v card) {
        Intrinsics.checkNotNullParameter(card, "card");
        FrameLayout frameLayout = this.LIZIZ;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, card.LIZIZ());
        FrameLayout frameLayout3 = this.LIZIZ;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout3 = null;
        }
        if (frameLayout3.getChildCount() == 0) {
            InterfaceC362430E2s interfaceC362430E2s = this.LIZJ;
            if (interfaceC362430E2s == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
                interfaceC362430E2s = null;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(interfaceC362430E2s.getHost(), R.id.bz__res_0x7f0a110f) != null) {
                InterfaceC362430E2s interfaceC362430E2s2 = this.LIZJ;
                if (interfaceC362430E2s2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("host");
                    interfaceC362430E2s2 = null;
                }
                FrameLayout host = interfaceC362430E2s2.getHost();
                FrameLayout frameLayout4 = this.LIZIZ;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("container");
                } else {
                    frameLayout2 = frameLayout4;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(host, frameLayout2);
            }
        }
    }

    @Override // X.C0E32
    public final void LIZJ(C362460E2v card) {
        Intrinsics.checkNotNullParameter(card, "card");
        InterfaceC362430E2s interfaceC362430E2s = this.LIZJ;
        FrameLayout frameLayout = null;
        if (interfaceC362430E2s == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
            interfaceC362430E2s = null;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(interfaceC362430E2s.getHost(), R.id.bz__res_0x7f0a110f) == null) {
            InterfaceC362430E2s interfaceC362430E2s2 = this.LIZJ;
            if (interfaceC362430E2s2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
                interfaceC362430E2s2 = null;
            }
            FrameLayout host = interfaceC362430E2s2.getHost();
            FrameLayout frameLayout2 = this.LIZIZ;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                frameLayout2 = null;
            }
            host.addView(frameLayout2);
        }
        FrameLayout frameLayout3 = this.LIZIZ;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            frameLayout = frameLayout3;
        }
        frameLayout.addView(card.LIZIZ());
    }

    public final InterfaceC362450E2u LJII(String id) {
        InterfaceC362450E2u next;
        Intrinsics.checkNotNullParameter(id, "id");
        C0E37 c0e37 = this.LIZLLL;
        InterfaceC362450E2u interfaceC362450E2u = null;
        if (c0e37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("queue");
            c0e37 = null;
        }
        c0e37.getClass();
        Iterator<InterfaceC362450E2u> it = c0e37.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getId(), id)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC362450E2u interfaceC362450E2u2 = next;
        if (interfaceC362450E2u2 == null) {
            Iterator<InterfaceC362450E2u> it2 = c0e37.LIZIZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                InterfaceC362450E2u next2 = it2.next();
                if (Intrinsics.areEqual(next2.getId(), id)) {
                    interfaceC362450E2u = next2;
                    break;
                }
            }
            return interfaceC362450E2u;
        }
        return interfaceC362450E2u2;
    }

    public final void LJIIIIZZ(InterfaceC362430E2s host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (this.LIZ.compareAndSet(false, true)) {
            this.LIZJ = host;
            FrameLayout frameLayout = new FrameLayout(host.getContext());
            frameLayout.setId(R.id.bz__res_0x7f0a110f);
            SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.android.shopping.yata.biz.popup.PopupLayer.initOnce()");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("popup_container_tag.");
            sb.append(frameLayout.getId());
            frameLayout.setTag(R.id.b0a, StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, host.getLayoutParams());
            this.LIZIZ = frameLayout;
            this.LIZLLL = new C0E37();
        }
    }

    public final void LJI(C361570Dzk config, Function1 function1) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LIZJ != null) {
            InterfaceC362430E2s interfaceC362430E2s = this.LIZJ;
            C0E37 c0e37 = null;
            if (interfaceC362430E2s == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
                interfaceC362430E2s = null;
            }
            C362460E2v c362460E2v = new C362460E2v(new WeakReference(interfaceC362430E2s.getContext()), config);
            Intrinsics.checkNotNull(c362460E2v, "null cannot be cast to non-null type com.bytedance.android.shopping.yata.biz.popup.PopupCard");
            c362460E2v.LIZJ = function1;
            c362460E2v.LJ = this;
            C0E37 c0e372 = this.LIZLLL;
            if (c0e372 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("queue");
            } else {
                c0e37 = c0e372;
            }
            c0e37.getClass();
            c0e37.LIZIZ.offer(c362460E2v);
            c0e37.LIZIZ();
            return;
        }
        throw new UnInitializeExceptions();
    }
}
