package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class MobFeelGoodItemHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        mobFeelGoodItem(interfaceC1020340cY9.request().LIZ, interfaceC1020340cY9.LIZIZ().y.getIndexOfBatch());
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:8|(1:35)(3:12|(1:39)(5:36|14|(1:16)(1:29)|17|(1:37)(1:40))|38)|19|(1:23)|31|24|27|28|41|38|6) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009a, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009b, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.pla3.sim5.rep7.jso13", "bu", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void mobFeelGoodItem(com.ss.android.ugc.aweme.feed.model.FeedItemList r14, int r15) {
        /*
            r13 = this;
            if (r14 == 0) goto Lbf
            java.util.List r0 = r14.getItems()
            if (r0 == 0) goto Lbf
            java.util.Iterator r5 = r0.iterator()
        Lc:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lbf
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            int r1 = r4.getAwemeType()
            r0 = 108(0x6c, float:1.51E-43)
            r7 = 0
            if (r1 == r0) goto L3b
            int r1 = r4.getAwemeType()
            r0 = 111(0x6f, float:1.56E-43)
            if (r1 == r0) goto L3b
            int r0 = r4.getAwemeType()
            if (r0 != 0) goto Lc
            com.ss.ugc.aweme.QuestionnaireStruct r0 = r4.questionnaire
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r0.taskId
        L35:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto Lc
        L3b:
            X.0b6n r3 = new X.0b6n
            r3.<init>()
            java.lang.String r2 = r4.getAid()
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r3.LIZ
            java.lang.String r0 = "group_id"
            r1.put(r0, r2)
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r3.LIZ
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "homepage_hot"
            r2.put(r1, r0)
            int r0 = r4.getAwemeType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r3.LIZ
            java.lang.String r0 = "aweme_type"
            r1.put(r0, r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r15)
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r3.LIZ
            java.lang.String r0 = "index"
            r1.put(r0, r2)
            int r0 = r4.getAwemeType()
            if (r0 != 0) goto L92
            com.ss.ugc.aweme.QuestionnaireStruct r0 = r4.questionnaire
            if (r0 == 0) goto L92
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r2 = r0.version
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r3.LIZ
            java.lang.String r0 = "question_version"
            r1.put(r0, r2)
            com.ss.ugc.aweme.QuestionnaireStruct r0 = r4.questionnaire
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r2 = r0.taskId
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r3.LIZ
            java.lang.String r0 = "task_id"
            r1.put(r0, r2)
        L92:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L9a
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r3.LIZ     // Catch: java.lang.Exception -> L9a
            r1.<init>(r0)     // Catch: java.lang.Exception -> L9a
            goto Laa
        L9a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.pla3.sim5.rep7.jso13"
            java.lang.String r0 = "bu"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            goto Lab
        Laa:
            r7 = r1
        Lab:
            java.lang.String r6 = "feed_request_get_survery"
            java.lang.String r8 = "com.ss.android.ugc.aweme.feed.presenter.msghandler.MobFeelGoodItemHandler"
            java.lang.String r9 = "com.ss.android.ugc.aweme.feed.presenter.msghandler.MobFeelGoodItemHandler"
            java.lang.String r10 = "mobFeelGoodItem"
            java.lang.String r11 = "(Lcom/ss/android/ugc/aweme/feed/model/FeedItemList;I)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            goto Lc
        Lbc:
            r0 = r7
            goto L35
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.MobFeelGoodItemHandler.mobFeelGoodItem(com.ss.android.ugc.aweme.feed.model.FeedItemList, int):void");
    }
}
