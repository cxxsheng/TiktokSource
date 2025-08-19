package com.xiaomi.dist.handoff.sdk;

import X.BinderC2221091Bpg;
import X.C2215191BgA;
import X.C2267571DiS;
import X.C2268451Djs;
import X.C2268501Djx;
import android.R;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.xiaomi.dist.handoff.sdk.callback.DeepLinkCallback;
import com.xiaomi.dist.handoff.sdk.callback.HandoffCallback;
import java.security.InvalidParameterException;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* loaded from: classes46.dex */
public final class HandoffSession {
    public final Activity a;
    public final Supplier<Uri> b;
    public final Supplier<Uri> c;
    public final DeepLinkCallback d;
    public final C2268451Djs e;

    public HandoffSession(Activity activity, Supplier<Uri> supplier, Supplier<Uri> supplier2, DeepLinkCallback deepLinkCallback, int i) {
        this.a = activity;
        this.b = supplier;
        this.c = supplier2;
        this.d = deepLinkCallback;
        this.e = new C2268451Djs(this, i);
    }

    /* loaded from: classes43.dex */
    public static final class Builder {
        public final Activity a;
        public Supplier<Uri> b = null;
        public Supplier<Uri> c = null;
        public DeepLinkCallback d = null;
        public int e = 0;

        public Builder(Activity activity) {
            Objects.requireNonNull(activity);
            this.a = activity;
        }

        public Builder addFlags(int i) {
            this.e = i | this.e;
            return this;
        }

        public Builder removeFlags(int i) {
            this.e = (~i) & this.e;
            return this;
        }

        public Builder setFlags(int i) {
            this.e = i;
            return this;
        }

        public HandoffSession build() {
            Supplier<Uri> supplier = this.b;
            if (supplier == null && this.c == null) {
                throw new InvalidParameterException("deeplink or appLink is required");
            }
            return new HandoffSession(this.a, supplier, this.c, this.d, this.e);
        }

        public Builder setAppLink(Supplier<Uri> supplier) {
            C2215191BgA.LIZJ("session", "setAppLink", null);
            this.c = supplier;
            return this;
        }

        public Builder setDeepLink(Supplier<Uri> supplier) {
            C2215191BgA.LIZJ("session", "setDeepLink without callback", null);
            this.b = supplier;
            return this;
        }

        public Builder setDeepLink(Supplier<Uri> supplier, DeepLinkCallback deepLinkCallback) {
            C2215191BgA.LIZJ("session", "setDeepLink with callback", null);
            this.b = supplier;
            this.d = deepLinkCallback;
            return this;
        }
    }

    public void cancel() {
        C2215191BgA.LIZJ("session", "cancel", null);
        C2268451Djs c2268451Djs = this.e;
        c2268451Djs.LIZ.LJFF();
        C2267571DiS c2267571DiS = c2268451Djs.LIZIZ;
        if (c2267571DiS != null) {
            c2267571DiS.LIZIZ.obtainMessage(2).sendToTarget();
        }
    }

    public void onNewIntent(Intent intent) {
        C2215191BgA.LIZJ("session", "onNewIntent", null);
        C2268451Djs c2268451Djs = this.e;
        final C2268501Djx c2268501Djx = c2268451Djs.LIZ;
        c2268501Djx.getClass();
        final int intExtra = intent.getIntExtra("com.xiaomi.dist.intent.extra.REF_TAG", 0);
        C2215191BgA.LIZJ("HH", "onNewIntent, ref %s", Integer.valueOf(intExtra));
        c2268501Djx.LIZLLL(new Consumer() { // from class: X.1Djt
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                c2268501Djx.LIZJ((InterfaceC2268431Djq) obj, true, intExtra);
            }
        }, null);
        C2267571DiS c2267571DiS = c2268451Djs.LIZIZ;
        if (c2267571DiS != null) {
            c2267571DiS.LIZ(intent);
        }
    }

    public void publish(HandoffCallback handoffCallback) {
        C2215191BgA.LIZJ("session", "publish", null);
        C2268451Djs c2268451Djs = this.e;
        Objects.requireNonNull(handoffCallback);
        final C2268501Djx c2268501Djx = c2268451Djs.LIZ;
        c2268501Djx.getClass();
        C2215191BgA.LIZJ("HH", "publish", null);
        HandoffCallback handoffCallback2 = c2268501Djx.LJIIL;
        c2268501Djx.LJIIL = handoffCallback;
        c2268501Djx.LIZJ = new BinderC2221091Bpg(handoffCallback);
        if (handoffCallback2 == null) {
            c2268501Djx.LJFF.a.registerActivityLifecycleCallbacks(c2268501Djx.LIZLLL);
            View viewFindViewById = c2268501Djx.LJFF.a.findViewById(R.id.content);
            c2268501Djx.LJIILIIL = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.addOnLayoutChangeListener(c2268501Djx.LJ);
            }
        }
        c2268501Djx.LIZLLL(new Consumer() { // from class: X.1Djr
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C2268501Djx c2268501Djx2 = c2268501Djx;
                c2268501Djx2.LIZJ((InterfaceC2268431Djq) obj, true, c2268501Djx2.LJFF.a.getIntent().getIntExtra("com.xiaomi.dist.intent.extra.REF_TAG", 0));
            }
        }, null);
        C2267571DiS c2267571DiS = c2268451Djs.LIZIZ;
        if (c2267571DiS != null) {
            c2267571DiS.LIZIZ.obtainMessage(1, handoffCallback).sendToTarget();
        }
    }
}
