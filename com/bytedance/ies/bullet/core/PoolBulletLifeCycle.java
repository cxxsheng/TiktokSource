package com.bytedance.ies.bullet.core;

import X.AbstractC1528910pmQ;
import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.PoolBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.xml.transform.Transformer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class PoolBulletLifeCycle implements IBulletLifeCycle {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public ILynxClientDelegate b = new AbstractC1528910pmQ() { // from class: X.0pmO
        public boolean a;
        public IKitViewService b;
        public String c;
        public boolean d;
        public boolean e;
        public boolean f;
        public boolean g;
        public String h;
        public boolean i;
        public String j;
        public boolean k;
        public LynxError l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f3401m;
        public JSONObject n;
        public boolean o;
        public JSONObject p;
        public boolean q;

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void loadImage(IKitViewService iKitViewService, Context context, String str, String str2, float f, float f2, Transformer transformer, Function2<Object, ? super Throwable, Unit> handler) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(handler, "handler");
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final String shouldRedirectImageUrl(String str) {
            return null;
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onFirstScreen(IKitViewService iKitViewService) {
            this.e = true;
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onLoadSuccess(IKitViewService iKitViewService) {
            this.d = true;
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onPageUpdate(IKitViewService iKitViewService) {
            this.f = true;
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onRuntimeReady(IKitViewService iKitViewService) {
            this.q = true;
        }

        @Override // X.AbstractC1528910pmQ
        public final void LIZ(ConcurrentLinkedQueue<IBulletLifeCycle> lifeCycles) {
            ILynxClientDelegate lynxClient;
            ILynxClientDelegate lynxClient2;
            ILynxClientDelegate lynxClient3;
            ILynxClientDelegate lynxClient4;
            ILynxClientDelegate lynxClient5;
            ILynxClientDelegate lynxClient6;
            ILynxClientDelegate lynxClient7;
            ILynxClientDelegate lynxClient8;
            ILynxClientDelegate lynxClient9;
            ILynxClientDelegate lynxClient10;
            Intrinsics.checkNotNullParameter(lifeCycles, "lifeCycles");
            if (this.a) {
                Iterator<IBulletLifeCycle> it = lifeCycles.iterator();
                while (it.hasNext()) {
                    IBulletLifeCycle it2 = it.next();
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    if (!(it2 instanceof PoolBulletLifeCycle) && (lynxClient10 = it2.getLynxClient()) != null) {
                        lynxClient10.onPageStart(this.b, this.c);
                    }
                }
            }
            if (this.d) {
                Iterator<IBulletLifeCycle> it3 = lifeCycles.iterator();
                while (it3.hasNext()) {
                    IBulletLifeCycle it4 = it3.next();
                    Intrinsics.checkNotNullExpressionValue(it4, "it");
                    if (!(it4 instanceof PoolBulletLifeCycle) && (lynxClient9 = it4.getLynxClient()) != null) {
                        lynxClient9.onLoadSuccess(this.b);
                    }
                }
            }
            if (this.e) {
                Iterator<IBulletLifeCycle> it5 = lifeCycles.iterator();
                while (it5.hasNext()) {
                    IBulletLifeCycle it6 = it5.next();
                    Intrinsics.checkNotNullExpressionValue(it6, "it");
                    if (!(it6 instanceof PoolBulletLifeCycle) && (lynxClient8 = it6.getLynxClient()) != null) {
                        lynxClient8.onFirstScreen(this.b);
                    }
                }
            }
            if (this.f) {
                Iterator<IBulletLifeCycle> it7 = lifeCycles.iterator();
                while (it7.hasNext()) {
                    IBulletLifeCycle it8 = it7.next();
                    Intrinsics.checkNotNullExpressionValue(it8, "it");
                    if (!(it8 instanceof PoolBulletLifeCycle) && (lynxClient7 = it8.getLynxClient()) != null) {
                        lynxClient7.onPageUpdate(this.b);
                    }
                }
            }
            if (this.g) {
                Iterator<IBulletLifeCycle> it9 = lifeCycles.iterator();
                while (it9.hasNext()) {
                    IBulletLifeCycle it10 = it9.next();
                    Intrinsics.checkNotNullExpressionValue(it10, "it");
                    if (!(it10 instanceof PoolBulletLifeCycle) && (lynxClient6 = it10.getLynxClient()) != null) {
                        lynxClient6.onLoadFailed(this.b, this.h);
                    }
                }
                this.h = null;
            }
            if (this.i) {
                Iterator<IBulletLifeCycle> it11 = lifeCycles.iterator();
                while (it11.hasNext()) {
                    IBulletLifeCycle it12 = it11.next();
                    Intrinsics.checkNotNullExpressionValue(it12, "it");
                    if (!(it12 instanceof PoolBulletLifeCycle) && (lynxClient5 = it12.getLynxClient()) != null) {
                        lynxClient5.onReceivedError(this.b, this.j);
                    }
                }
                this.j = null;
            }
            if (this.k) {
                Iterator<IBulletLifeCycle> it13 = lifeCycles.iterator();
                while (it13.hasNext()) {
                    IBulletLifeCycle it14 = it13.next();
                    Intrinsics.checkNotNullExpressionValue(it14, "it");
                    if (!(it14 instanceof PoolBulletLifeCycle) && (lynxClient4 = it14.getLynxClient()) != null) {
                        lynxClient4.onReceivedError(this.b, this.l);
                    }
                }
                this.l = null;
            }
            if (this.f3401m) {
                Iterator<IBulletLifeCycle> it15 = lifeCycles.iterator();
                while (it15.hasNext()) {
                    IBulletLifeCycle it16 = it15.next();
                    Intrinsics.checkNotNullExpressionValue(it16, "it");
                    if (!(it16 instanceof PoolBulletLifeCycle) && (lynxClient3 = it16.getLynxClient()) != null) {
                        lynxClient3.onFirstLoadPerfReady(this.b, this.n);
                    }
                }
                this.n = null;
            }
            if (this.o) {
                Iterator<IBulletLifeCycle> it17 = lifeCycles.iterator();
                while (it17.hasNext()) {
                    IBulletLifeCycle it18 = it17.next();
                    Intrinsics.checkNotNullExpressionValue(it18, "it");
                    if (!(it18 instanceof PoolBulletLifeCycle) && (lynxClient2 = it18.getLynxClient()) != null) {
                        lynxClient2.onUpdatePerfReady(this.b, this.p);
                    }
                }
                this.p = null;
            }
            if (this.q) {
                Iterator<IBulletLifeCycle> it19 = lifeCycles.iterator();
                while (it19.hasNext()) {
                    IBulletLifeCycle it20 = it19.next();
                    Intrinsics.checkNotNullExpressionValue(it20, "it");
                    if (!(it20 instanceof PoolBulletLifeCycle) && (lynxClient = it20.getLynxClient()) != null) {
                        lynxClient.onRuntimeReady(this.b);
                    }
                }
            }
            this.b = null;
            this.c = null;
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onFirstLoadPerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
            this.f3401m = true;
            this.n = jSONObject;
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onLoadFailed(IKitViewService iKitViewService, String str) {
            this.g = true;
            this.h = str;
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onPageStart(IKitViewService iKitViewService, String str) {
            this.a = true;
            this.b = iKitViewService;
            this.c = str;
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
            this.k = true;
            this.l = lynxError;
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onUpdatePerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
            this.o = true;
            this.p = jSONObject;
        }

        @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
        public final void onReceivedError(IKitViewService iKitViewService, String str) {
            this.i = true;
            this.j = str;
        }
    };
    public boolean c;
    public boolean d;
    public Uri e;
    public IBulletContainer f;
    public boolean g;
    public SchemaModelUnion h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7569m;
    public Throwable n;
    public boolean o;
    public Throwable p;

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
        this.c = true;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
        this.j = true;
    }

    public final AtomicBoolean getHasCallback() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.b = iLynxClientDelegate;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        this.o = true;
        this.p = e;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.i = true;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        this.f7569m = true;
        this.n = e;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.d = true;
        this.e = uri;
        this.f = iBulletContainer;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.l = true;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.k = true;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        this.g = true;
        this.h = schemaModelUnion;
    }
}
