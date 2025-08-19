package com.ss.android.ugc.aweme.cjpay.hostimpl.container;

import android.net.Uri;
import android.view.View;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJAnnieWebCardContext;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJAnnieWebCardModel;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCardFactory;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieXWebCardLifeCycle;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.depend.IBaseCtxDepend;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJBulletCardViewFactory implements ICJAnnieWebCardFactory {
    public final CJAnnieWebCardContext a;
    public final CJAnnieWebCardModel b;

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IRelease
    public final void release() {
    }

    /* renamed from: com.ss.android.ugc.aweme.cjpay.hostimpl.container.CJBulletCardViewFactory$getWebCard$1, reason: invalid class name */
    public static final class AnonymousClass1 implements ICJAnnieWebCard {
        public CacheItem a;
        public final Lazy b;

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
        public final View getWebView() {
            return LIZLLL();
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
        public final void onHide() {
            LIZLLL().onEnterBackground();
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
        public final void onShow() {
            LIZLLL().onEnterForeground();
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.IRelease
        public final void release() {
            LIZLLL().release();
        }

        public final BulletContainerView LIZLLL() {
            return (BulletContainerView) this.b.getValue();
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
        public final String getContainerID() {
            return LIZLLL().getSessionId();
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
        public final boolean isPreRender() {
            CacheType cacheType;
            CacheItem cacheItem = this.a;
            if (cacheItem != null) {
                cacheType = cacheItem.getCacheType();
            } else {
                cacheType = null;
            }
            if (cacheType == CacheType.PRE_RENDER) {
                return true;
            }
            return false;
        }

        public AnonymousClass1() {
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS556S0200000_31(CJBulletCardViewFactory.this, this, 58));
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
        public final <T extends IBaseCtxDepend> T getCtx(Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return (T) LIZLLL().getProviderFactory().provideInstance(clazz);
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
        public final <T extends IBaseCtxDepend> void removeCtx(Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            LIZLLL().getProviderFactory().removeProvider(clazz);
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
        public final void loadUrl(final ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle) {
            IBulletLifeCycle.Base base;
            CacheType cacheType;
            IBulletLifeCycle.Base base2;
            String queryParameter = CJSchemaExtensionKt.getQueryParameter(CJBulletCardViewFactory.this.b.getSchema(), "url");
            if (queryParameter == null) {
                queryParameter = "";
            }
            Uri uri = Uri.parse(queryParameter);
            if (iCJAnnieXWebCardLifeCycle != null) {
                CJBulletCardViewFactory.this.getClass();
                base = new IBulletLifeCycle.Base() { // from class: X.0plQ
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri2, Throwable e) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onLoadFail(uri2, e);
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onLoadFail(uri2.toString(), null, e);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadStart(Uri uri2, IBulletContainer iBulletContainer) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onLoadStart(uri2, iBulletContainer);
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onLoadStart(uri2.toString(), null);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onLoadUriSuccess(uri2, iKitViewService);
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onLoadUriSuccess(uri2.toString(), null);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onRuntimeReady(Uri uri2, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onRuntimeReady(uri2, iKitViewService);
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onRuntimeReady(uri2.toString(), null);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onKitViewDestroy(Uri uri2, IKitViewService iKitViewService, Throwable th) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onKitViewDestroy(uri2, iKitViewService, th);
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onViewDestroy(uri2.toString(), null, th);
                        }
                    }
                };
            } else {
                base = null;
            }
            CacheItem cacheItem = this.a;
            if (cacheItem != null) {
                cacheType = cacheItem.getCacheType();
            } else {
                cacheType = null;
            }
            if (cacheType == CacheType.PRE_RENDER) {
                if (base != null) {
                    Intrinsics.checkNotNull(uri);
                    base.onLoadStart(uri, LIZLLL());
                }
                if (LIZLLL().isLoadSuccess()) {
                    if (base != null) {
                        Intrinsics.checkNotNull(uri);
                        base.onRuntimeReady(uri, LIZLLL().getKitView());
                        Intrinsics.checkNotNull(uri);
                        base.onLoadUriSuccess(uri, LIZLLL().getKitView());
                    }
                    LIZLLL().addLifeCycleListener(base);
                    return;
                }
                if (base == null) {
                    return;
                }
                Intrinsics.checkNotNull(uri);
                base.onLoadFail(uri, new Throwable("cjpay pre render failed"));
                return;
            }
            BulletContainerView bulletContainerViewLIZLLL = LIZLLL();
            Intrinsics.checkNotNull(uri);
            if (iCJAnnieXWebCardLifeCycle != null) {
                CJBulletCardViewFactory.this.getClass();
                base2 = new IBulletLifeCycle.Base() { // from class: X.0plQ
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri2, Throwable e) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onLoadFail(uri2, e);
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onLoadFail(uri2.toString(), null, e);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadStart(Uri uri2, IBulletContainer iBulletContainer) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onLoadStart(uri2, iBulletContainer);
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onLoadStart(uri2.toString(), null);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onLoadUriSuccess(uri2, iKitViewService);
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onLoadUriSuccess(uri2.toString(), null);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onRuntimeReady(Uri uri2, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onRuntimeReady(uri2, iKitViewService);
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onRuntimeReady(uri2.toString(), null);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onKitViewDestroy(Uri uri2, IKitViewService iKitViewService, Throwable th) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onKitViewDestroy(uri2, iKitViewService, th);
                        ICJAnnieXWebCardLifeCycle iCJAnnieXWebCardLifeCycle2 = iCJAnnieXWebCardLifeCycle;
                        if (iCJAnnieXWebCardLifeCycle2 != null) {
                            iCJAnnieXWebCardLifeCycle2.onViewDestroy(uri2.toString(), null, th);
                        }
                    }
                };
            } else {
                base2 = null;
            }
            bulletContainerViewLIZLLL.loadUri(uri, null, base2);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
        @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void setWindowProps(java.util.Map<java.lang.String, ? extends java.lang.Object> r14) {
            /*
                r13 = this;
                r6 = 0
                if (r14 == 0) goto L55
                java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L83
                int r0 = r14.size()     // Catch: java.lang.Throwable -> L83
                r4.<init>(r0)     // Catch: java.lang.Throwable -> L83
                java.util.Set r0 = r14.entrySet()     // Catch: java.lang.Throwable -> L83
                java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L83
            L14:
                boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L83
                if (r0 == 0) goto L46
                java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L83
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L83
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L83
                java.lang.String r0 = "window."
                r1.append(r0)     // Catch: java.lang.Throwable -> L83
                java.lang.Object r0 = r2.getKey()     // Catch: java.lang.Throwable -> L83
                java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L83
                r1.append(r0)     // Catch: java.lang.Throwable -> L83
                java.lang.String r0 = " = "
                r1.append(r0)     // Catch: java.lang.Throwable -> L83
                java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> L83
                r1.append(r0)     // Catch: java.lang.Throwable -> L83
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L83
                r4.add(r0)     // Catch: java.lang.Throwable -> L83
                goto L14
            L46:
                java.lang.String r5 = ";"
                r8 = 0
                r11 = 62
                r7 = r6
                r9 = r6
                r10 = r6
                r12 = r6
                java.lang.String r3 = kotlin.collections.CollectionsKt.joinToString$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L83
                if (r3 != 0) goto L57
            L55:
                java.lang.String r3 = ""
            L57:
                boolean r0 = kotlin.text.StringsKt.isBlank(r3)     // Catch: java.lang.Throwable -> L83
                r0 = r0 ^ 1
                if (r0 == 0) goto L7d
                com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r13.LIZLLL()     // Catch: java.lang.Throwable -> L83
                com.bytedance.ies.bullet.service.base.IKitViewService r2 = r0.getKitView()     // Catch: java.lang.Throwable -> L83
                if (r2 == 0) goto L7d
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L83
                java.lang.String r0 = "javascript:"
                r1.append(r0)     // Catch: java.lang.Throwable -> L83
                r1.append(r3)     // Catch: java.lang.Throwable -> L83
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L83
                r0 = 2
                com.bytedance.ies.bullet.service.base.IKitViewService.DefaultImpls.load$default(r2, r1, r6, r0, r6)     // Catch: java.lang.Throwable -> L83
            L7d:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L83
                kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L83
                return
            L83:
                r4 = move-exception
                java.lang.String r3 = "java/lang/Throwable"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.s.a.u.aw.cjp.hos1.con.CJBulletCardViewFactory$getWebCard$1"
                java.lang.String r0 = "setWindowProps"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.hostimpl.container.CJBulletCardViewFactory.AnonymousClass1.setWindowProps(java.util.Map):void");
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
        public final <T extends IBaseCtxDepend> void putCtx(Class<T> clazz, T t2) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            LIZLLL().getProviderFactory().registerHolder(clazz, t2);
        }

        @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCard
        public final void sendEvent(String eventName, Object obj) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            IKitViewService kitView = LIZLLL().getKitView();
            if (kitView != null) {
                kitView.sendEvent(eventName, obj);
            }
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieWebCardFactory
    public final ICJAnnieWebCard getWebCard() {
        return new AnonymousClass1();
    }

    public CJBulletCardViewFactory(CJAnnieWebCardContext cardContext, CJAnnieWebCardModel cardModel) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        this.a = cardContext;
        this.b = cardModel;
        BulletSdk.INSTANCE.ensureDefaultBidReady(cardContext.getContext());
    }
}
