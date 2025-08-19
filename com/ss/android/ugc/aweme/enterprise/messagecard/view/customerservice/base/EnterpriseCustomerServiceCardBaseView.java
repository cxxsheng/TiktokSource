package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base;

import X.AbstractC1707290uQ8;
import X.AbstractC575740MbJ;
import X.C0XNL;
import X.C1748680vUt;
import X.C951910alm;
import X.InterfaceC1028630clW;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.messagecard.api.EnterpriseMessageCardApi;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes32.dex */
public abstract class EnterpriseCustomerServiceCardBaseView extends AbstractC1707290uQ8 {
    public LinkedHashMap<String, String> b;
    public boolean c;
    public Message d;
    public C1748680vUt e;
    public InterfaceC1028630clW f;
    public final Lazy g;
    public final Lazy h;
    public long i;
    public long j;
    public boolean k;

    public abstract int getLayoutRes();

    public final C1748680vUt getContent() {
        return this.e;
    }

    public final InterfaceC1028630clW getEnterpriseMessageCardAction() {
        return this.f;
    }

    public final Message getMessage() {
        return this.d;
    }

    public final LinkedHashMap<String, String> getTemplateValues() {
        return this.b;
    }

    public final EnterpriseMessageCardApi getEnterpriseNetworkService() {
        return (EnterpriseMessageCardApi) this.h.getValue();
    }

    public final CoroutineScope getEnterpriseUIScope() {
        return (CoroutineScope) this.g.getValue();
    }

    @Override // X.AbstractC1707290uQ8
    public final void D1() throws Throwable {
        this.k = true;
        this.i = System.currentTimeMillis();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getLayoutRes(), this, true);
    }

    public final void setContent(C1748680vUt c1748680vUt) {
        this.e = c1748680vUt;
    }

    public final void setEnterpriseMessageCardAction(InterfaceC1028630clW interfaceC1028630clW) {
        this.f = interfaceC1028630clW;
    }

    public final void setMessage(Message message) {
        this.d = message;
    }

    public final void setUpdated(boolean z) {
        this.c = z;
    }

    public final void setTemplateValues(LinkedHashMap<String, String> linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
        this.b = linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseCustomerServiceCardBaseView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LinkedHashMap<>();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(256));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(450));
    }

    @Override // X.AbstractC1707290uQ8, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.ba.ent21", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_base_EnterpriseCustomerServiceCardBaseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Message message = this.d;
        boolean zOnInterceptTouchEvent = true;
        if (message == null || !message.isSelf()) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.ba.ent21", "com_ss_android_ugc_aweme_enterprise_messagecard_view_customerservice_base_EnterpriseCustomerServiceCardBaseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.net.Uri] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H1(java.lang.String r19, java.util.Map r20, kotlin.jvm.functions.Function1 r21, boolean r22) {
        /*
            r18 = this;
            java.lang.String r4 = "c.s.a.u.aw.en.mes2.v.cus4.ba.ent21"
            java.lang.String r3 = "1"
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r0 = "valuesMap"
            r1 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "moduleId"
            r7 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6 = 0
            java.lang.String r5 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r1)     // Catch: java.lang.Exception -> L1a
            goto L21
        L1a:
            r1 = move-exception
            java.lang.String r0 = "gser13va"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)
            r5 = r6
        L21:
            r14 = r18
            if (r22 == 0) goto L42
            X.0vUt r1 = r14.e
            if (r1 == 0) goto L51
            java.lang.String r0 = "container_detail"
            com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Module r0 = r1.LIZ(r0)
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Module r0 = r0.getInnerModule(r7)
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Action r0 = r0.getAction()
            if (r0 == 0) goto L51
            java.lang.String r0 = r0.getApi()
            goto L52
        L42:
            X.0vUt r0 = r14.e
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.Module r0 = r0.LIZ(r7)
            if (r0 == 0) goto L51
            java.lang.String r0 = r0.getApi()
            goto L52
        L51:
            r0 = r6
        L52:
            android.net.Uri r2 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L59
            if (r2 == 0) goto L5f
            goto L62
        L59:
            r1 = move-exception
            java.lang.String r0 = "gpatandapipai2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)
        L5f:
            r1 = r6
            r0 = r6
            goto L6c
        L62:
            java.lang.String r1 = r2.getPath()
            java.lang.String r0 = "api"
            java.lang.String r0 = r2.getQueryParameter(r0)
        L6c:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.lang.Object r2 = r0.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r12 = r0.getSecond()
            java.lang.String r12 = (java.lang.String) r12
            if (r2 != 0) goto L7f
            return
        L7f:
            com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.EnterpriseMessageCardRequest r7 = new com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce.EnterpriseMessageCardRequest
            com.bytedance.im.core.model.Message r0 = r14.d
            if (r0 == 0) goto Ldc
            java.lang.String r8 = r0.getSecSender()
        L89:
            com.bytedance.im.core.model.Message r0 = r14.d
            java.lang.String r13 = ""
            if (r0 == 0) goto L9d
            long r0 = r0.getConversationShortId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r9 = r0.toString()
            if (r9 != 0) goto L9e
        L9d:
            r9 = r13
        L9e:
            X.0vUt r0 = r14.e
            if (r0 == 0) goto La6
            java.lang.String r10 = r0.LIZ
            if (r10 != 0) goto La7
        La6:
            r10 = r13
        La7:
            com.bytedance.im.core.model.Message r0 = r14.d
            if (r0 == 0) goto Lb3
            long r0 = r0.getMsgId()
            java.lang.Long r6 = java.lang.Long.valueOf(r0)
        Lb3:
            java.lang.String r11 = java.lang.String.valueOf(r6)
            if (r12 != 0) goto Lba
            r12 = r13
        Lba:
            if (r5 == 0) goto Lbd
            r13 = r5
        Lbd:
            r7.<init>(r8, r9, r10, r11, r12, r13)
            kotlinx.coroutines.CoroutineScope r0 = r14.getEnterpriseUIScope()
            r17 = 0
            com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView$sendCardAction$1 r12 = new com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView$sendCardAction$1
            r13 = r21
            r15 = r2
            r16 = r7
            r12.<init>(r13, r14, r15, r16, r17)
            r4 = 3
            r1 = r17
            r3 = r12
            r5 = r17
            r2 = r17
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            return
        Ldc:
            r8 = r6
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.base.EnterpriseCustomerServiceCardBaseView.H1(java.lang.String, java.util.Map, kotlin.jvm.functions.Function1, boolean):void");
    }

    @Override // X.AbstractC1707290uQ8
    public void E1(Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW enterpriseMessageCardAction) {
        C1748680vUt c1748680vUt;
        LinkedHashMap<String, String> linkedHashMap;
        Map<String, String> ext;
        String str;
        Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
        this.d = message;
        String cardName = null;
        if (abstractC575740MbJ instanceof C1748680vUt) {
            c1748680vUt = (C1748680vUt) abstractC575740MbJ;
        } else {
            c1748680vUt = null;
        }
        this.e = c1748680vUt;
        this.f = enterpriseMessageCardAction;
        if (message != null && (ext = message.getExt()) != null && (str = ext.get("a:fancy_template_value")) != null) {
            try {
                linkedHashMap = (LinkedHashMap) GsonUtil.fromJson(str, (Class) new LinkedHashMap().getClass());
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.cus4.ba.ent21", "sed", "java/lang/Exception", ProfileManager.VERSION);
                linkedHashMap = new LinkedHashMap<>();
            }
        } else {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.b = linkedHashMap;
        this.c = !linkedHashMap.isEmpty();
        if (this.k) {
            this.j = System.currentTimeMillis();
            EnterpriseMessageCardType messageCardType = getMessageCardType();
            if (messageCardType != null) {
                cardName = messageCardType.getCardName();
            }
            C951910alm.LIZ(1, Long.valueOf(this.j - this.i), "native", cardName);
            this.k = false;
        }
    }
}
