package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle;

import X.AbstractC1510410pIa;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.container.IPopupContainer;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.State;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class TTPayAnniePageLifecycleService extends AbstractC1510410pIa implements ITTPayAnnieService, ICJTag {
    static {
        new Companion(0);
    }

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "TTPayAnniePageLifecycleService";
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public static final class LifecycleStateService {
        public final List<AbstractC1510410pIa> LIZ;

        /* JADX WARN: Multi-variable type inference failed */
        public LifecycleStateService(List<? extends AbstractC1510410pIa> lifecycleList) {
            Intrinsics.checkNotNullParameter(lifecycleList, "lifecycleList");
            this.LIZ = lifecycleList;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJZZI(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r4, com.bytedance.android.anniex.base.container.IContainer r5) {
        /*
            com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.State r3 = com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService.DefaultImpls.LJIIIZ(r4, r5)
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.LIZJ
            boolean r0 = r0.get()
            r2 = 0
            if (r0 != 0) goto L29
            if (r4 == 0) goto L29
            java.lang.Class<com.bytedance.ies.bullet.ui.common.BulletContainerView> r0 = com.bytedance.ies.bullet.ui.common.BulletContainerView.class
            java.lang.Object r0 = r4.provideInstance(r0)
            com.bytedance.ies.bullet.ui.common.BulletCardView r0 = (com.bytedance.ies.bullet.ui.common.BulletCardView) r0
            if (r0 == 0) goto L3b
            boolean r0 = r0.isLoadSuccess()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L21:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L39
        L29:
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.LIZJ
            boolean r0 = r0.get()
            if (r0 == 0) goto L3a
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.LIZLLL
            boolean r0 = r0.get()
            if (r0 == 0) goto L3a
        L39:
            r2 = 1
        L3a:
            return r2
        L3b:
            r1 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService.LJJZZI(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.android.anniex.base.container.IContainer):boolean");
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLL(IPopupContainer iPopupContainer, float f) {
        Iterator<T> it = LJJZ(null, iPopupContainer).iterator();
        while (it.hasNext()) {
            ((AbstractC1510410pIa) it.next()).LJJLL(iPopupContainer, f);
        }
        LJJZZIII(new CJEvent("cj_anniex_event_popup_frame_change", new JSONObject(), System.currentTimeMillis()), null, iPopupContainer);
    }

    @Override // X.AbstractC1510410pIa
    public final boolean LJJLIIIJLLLLLLLZ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        Boolean boolValueOf;
        for (AbstractC1510410pIa abstractC1510410pIa : LJJZ(contextProviderFactory, iContainer)) {
            if (abstractC1510410pIa.LJJLIIIJLLLLLLLZ(contextProviderFactory, iContainer)) {
                abstractC1510410pIa.LJJLIIJ(contextProviderFactory, iContainer);
                return true;
            }
        }
        State stateLJIIIZ = ITTPayAnnieService.DefaultImpls.LJIIIZ(contextProviderFactory, iContainer);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInterceptor: isBlockLoadingBackPress=");
        AtomicBoolean atomicBoolean = stateLJIIIZ.LIZIZ;
        Boolean boolValueOf2 = null;
        if (atomicBoolean != null) {
            boolValueOf2 = Boolean.valueOf(atomicBoolean.get());
        }
        sb.append(boolValueOf2);
        sb.append(", isLoadSuccess=");
        sb.append(LJJZZI(contextProviderFactory, iContainer));
        ICJTagKt.i(this, StringBuilderCache.release(sb));
        AtomicBoolean atomicBoolean2 = stateLJIIIZ.LIZIZ;
        if (atomicBoolean2 != null && (boolValueOf = Boolean.valueOf(atomicBoolean2.get())) != null && boolValueOf.booleanValue() && !LJJZZI(contextProviderFactory, iContainer)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    @Override // X.AbstractC1510410pIa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r6, com.bytedance.android.anniex.base.container.IContainer r7) {
        /*
            r5 = this;
            java.util.List r0 = r5.LJJZ(r6, r7)
            java.util.Iterator r1 = r0.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.next()
            X.0pIa r0 = (X.AbstractC1510410pIa) r0
            r0.LJJLJ(r6, r7)
            goto L8
        L18:
            r1 = 0
            if (r6 == 0) goto L23
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAbsPopupFragment> r0 = com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAbsPopupFragment.class
            java.lang.Object r0 = r6.provideInstance(r0)
            if (r0 != 0) goto L31
        L23:
            if (r7 == 0) goto L29
            java.lang.String r1 = r7.getViewType()
        L29:
            java.lang.String r0 = "popup"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L44
        L31:
            com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent r4 = new com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent
            java.lang.String r3 = "cj_anniex_event_popup_close"
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            long r0 = java.lang.System.currentTimeMillis()
            r4.<init>(r3, r2, r0)
            r5.LJJZZIII(r4, r6, r7)
        L44:
            com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent r4 = new com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent
            java.lang.String r3 = "cj_anniex_event_page_close"
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            long r0 = java.lang.System.currentTimeMillis()
            r4.<init>(r3, r2, r0)
            r5.LJJZZIII(r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService.LJJLJ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.android.anniex.base.container.IContainer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0053 A[PHI: r5
      0x0053: PHI (r5v1 com.bytedance.ies.bullet.core.model.context.ContextProviderFactory) = 
      (r5v0 com.bytedance.ies.bullet.core.model.context.ContextProviderFactory)
      (r5v2 com.bytedance.ies.bullet.core.model.context.ContextProviderFactory)
     binds: [B:21:0x0049, B:24:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC1510410pIa> LJJZ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r5, com.bytedance.android.anniex.base.container.IContainer r6) {
        /*
            r4 = this;
            r3 = 0
            if (r5 != 0) goto L1a
            if (r6 == 0) goto L1c
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r6.getContextProviderFactory()
            if (r1 == 0) goto L1c
        Lb:
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService$LifecycleStateService> r0 = com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService.LifecycleStateService.class
            java.lang.Object r0 = r1.provideInstance(r0)
            com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService$LifecycleStateService r0 = (com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService.LifecycleStateService) r0
            if (r0 == 0) goto L1c
            java.util.List<X.0pIa> r0 = r0.LIZ
            if (r0 == 0) goto L1c
            return r0
        L1a:
            r1 = r5
            goto Lb
        L1c:
            com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.BizExtension r2 = com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService.DefaultImpls.LIZJ(r4, r5, r6)
            if (r2 == 0) goto L35
            com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.ContainerContext r1 = com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService.DefaultImpls.LIZ(r2, r5, r6)
            com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IBizExtension r0 = r2.a
            com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.extension.IPageLifecycle r0 = r0.getLifecycle(r1)
            if (r0 == 0) goto L35
            com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.base.BizPageLifecycle r3 = new com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.biz.base.BizPageLifecycle
            com.bytedance.caijing.sdk.infra.base.api.plugin.container.biz.base.IBizExtension r0 = r2.a
            r3.<init>(r5, r6, r0)
        L35:
            r0 = 1
            X.0pIa[] r2 = new X.AbstractC1510410pIa[r0]
            com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.PageLifecycleState r1 = new com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.PageLifecycleState
            r1.<init>()
            r0 = 0
            r2[r0] = r1
            java.util.ArrayList r2 = kotlin.collections.CollectionsKt.arrayListOf(r2)
            if (r3 == 0) goto L49
            r2.add(r3)
        L49:
            if (r5 != 0) goto L53
            if (r6 == 0) goto L5d
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r5 = r6.getContextProviderFactory()
            if (r5 == 0) goto L5d
        L53:
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService$LifecycleStateService> r1 = com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService.LifecycleStateService.class
            com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService$LifecycleStateService r0 = new com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService$LifecycleStateService
            r0.<init>(r2)
            r5.registerHolder(r1, r0)
        L5d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService.LJJZ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.android.anniex.base.container.IContainer):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    @Override // X.AbstractC1510410pIa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJLI(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r6, com.bytedance.android.anniex.base.container.IContainer r7) {
        /*
            r5 = this;
            java.util.List r0 = r5.LJJZ(r6, r7)
            java.util.Iterator r1 = r0.iterator()
        L8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r1.next()
            X.0pIa r0 = (X.AbstractC1510410pIa) r0
            r0.LJJLJLI(r6, r7)
            goto L8
        L18:
            r3 = 0
            if (r6 == 0) goto L82
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAbsPopupFragment> r0 = com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAbsPopupFragment.class
            java.lang.Object r2 = r6.provideInstance(r0)
            com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAbsPopupFragment r2 = (com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.popup.TTPayAbsPopupFragment) r2
        L23:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            if (r2 == 0) goto L74
            int r0 = r2.getPopupHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L32:
            if (r0 == 0) goto L47
            int r1 = r0.intValue()
            com.bytedance.android.anniex.container.util.ResUtil r0 = com.bytedance.android.anniex.container.util.ResUtil.INSTANCE
            float r0 = r0.px2Dp(r1)
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "height"
            com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt.safePut(r4, r0, r1)
        L47:
            if (r2 != 0) goto L57
        L49:
            if (r7 == 0) goto L4f
            java.lang.String r3 = r7.getViewType()
        L4f:
            java.lang.String r0 = "popup"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L65
        L57:
            com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent r3 = new com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent
            java.lang.String r2 = "cj_anniex_event_popup_appear"
            long r0 = java.lang.System.currentTimeMillis()
            r3.<init>(r2, r4, r0)
            r5.LJJZZIII(r3, r6, r7)
        L65:
            com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent r3 = new com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent
            java.lang.String r2 = "cj_anniex_event_page_appear"
            long r0 = java.lang.System.currentTimeMillis()
            r3.<init>(r2, r4, r0)
            r5.LJJZZIII(r3, r6, r7)
            return
        L74:
            boolean r0 = r7 instanceof com.bytedance.android.anniex.base.container.IPopupContainer
            if (r0 == 0) goto L49
            r0 = r7
            com.bytedance.android.anniex.base.container.IPopupContainer r0 = (com.bytedance.android.anniex.base.container.IPopupContainer) r0
            if (r0 == 0) goto L49
            java.lang.Integer r0 = r0.LJIIJJI()
            goto L32
        L82:
            r2 = r3
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService.LJJLJLI(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.android.anniex.base.container.IContainer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1510410pIa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIJ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r20, com.bytedance.android.anniex.base.container.IContainer r21) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService.LJJLIIJ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.android.anniex.base.container.IContainer):void");
    }

    public final void LJJZZIII(CJEvent cJEvent, ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        Boolean boolValueOf;
        String strLIZLLL;
        boolean zBooleanValue;
        Boolean boolValueOf2;
        State stateLJIIIZ = ITTPayAnnieService.DefaultImpls.LJIIIZ(contextProviderFactory, iContainer);
        String strLIZLLL2 = null;
        if (stateLJIIIZ.LJ == null) {
            ISchemaData iSchemaDataLJII = ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
            if (iSchemaDataLJII != null) {
                strLIZLLL = ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaDataLJII, "cj_enable_lifecycle_event");
                if (strLIZLLL == null) {
                    strLIZLLL = ITTPayAnnieService.DefaultImpls.LJ(iSchemaDataLJII, "cj_enable_popup_event");
                }
            } else {
                strLIZLLL = null;
            }
            if (strLIZLLL != null && (boolValueOf2 = Boolean.valueOf(strLIZLLL.equals(ProfileManager.VERSION))) != null) {
                zBooleanValue = boolValueOf2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            stateLJIIIZ.LJ = new AtomicBoolean(zBooleanValue);
        }
        if (stateLJIIIZ.LJFF == null) {
            ISchemaData iSchemaDataLJII2 = ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
            if (iSchemaDataLJII2 != null && (strLIZLLL2 = ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaDataLJII2, "cj_session_id")) == null) {
                strLIZLLL2 = ITTPayAnnieService.DefaultImpls.LJ(iSchemaDataLJII2, "cj_popup_session_id");
            }
            stateLJIIIZ.LJFF = strLIZLLL2;
        }
        AtomicBoolean atomicBoolean = stateLJIIIZ.LJ;
        if (atomicBoolean != null && (boolValueOf = Boolean.valueOf(atomicBoolean.get())) != null && boolValueOf.booleanValue()) {
            JSONObject params = cJEvent.getParams();
            String str = stateLJIIIZ.LJFF;
            if (str != null) {
                KtSafeMethodExtensionKt.safePut(params, "session_id", str);
            }
            ITTPayAnnieService.DefaultImpls.LJIIJ(cJEvent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x018d  */
    @Override // X.AbstractC1510410pIa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIL(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r20, com.bytedance.android.anniex.base.container.IContainer r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle.TTPayAnniePageLifecycleService.LJJLIL(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.android.anniex.base.container.IContainer, android.os.Bundle):void");
    }
}
