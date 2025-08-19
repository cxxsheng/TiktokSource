package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatReportLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatReportLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatReportLogic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatReportLogic.class, "loggerServiceLogic", "getLoggerServiceLogic()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatReportLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.d = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.e = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        r4 = new org.json.JSONObject(r0);
        r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r4, "msg_review_id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        if (r1 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0080, code lost:
    
        r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r4, "msg_his_offset_id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        if (r0 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0088, code lost:
    
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        r7 = r8;
        r8 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009c, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009d, code lost:
    
        r7 = "";
        r8 = r1;
     */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C775650UOa r11) {
        /*
            r10 = this;
            java.lang.String r8 = ""
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            kotlin.properties.ReadOnlyProperty r1 = r10.d
            kotlin.reflect.KProperty<java.lang.Object>[] r4 = com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatReportLogic.f
            r6 = 1
            r0 = r4[r6]
            java.lang.Object r0 = r1.getValue(r10, r0)
            com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic r0 = (com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic) r0
            X.0uWg r0 = r0.e
            if (r0 == 0) goto L41
            X.04Zy r0 = r0.kl1()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.im.format.model.FormatRoom r0 = (com.ss.android.ugc.aweme.im.format.model.FormatRoom) r0
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.im.format.model.Owner r0 = r0.getOwner()
            if (r0 == 0) goto L41
            long r2 = r0.getUserId()
        L30:
            kotlin.properties.ReadOnlyProperty r1 = r10.c
            r0 = 0
            r0 = r4[r0]
            java.lang.Object r0 = r1.getValue(r10, r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi) r0
            java.util.List r1 = r0.getMemoryMsgList()
            r5 = 0
            goto L44
        L41:
            r2 = 0
            goto L30
        L44:
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L99
            r0 = r0 ^ 1
            if (r0 == 0) goto L8e
            java.util.Iterator r4 = r1.iterator()     // Catch: java.lang.Throwable -> L99
        L50:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L8c
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Throwable -> L99
            com.bytedance.im.core.model.Message r1 = (com.bytedance.im.core.model.Message) r1     // Catch: java.lang.Throwable -> L99
            boolean r0 = X.C1709040uSx.LIZLLL(r1)     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L50
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r1, r0, r6)     // Catch: java.lang.Throwable -> L99
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r0     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getAiExt()     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L50
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L99
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L99
            java.lang.String r0 = "msg_review_id"
            java.lang.String r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r4, r0)     // Catch: java.lang.Throwable -> L99
            if (r1 != 0) goto L80
            r1 = r8
        L80:
            java.lang.String r0 = "msg_his_offset_id"
            java.lang.String r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r4, r0)     // Catch: java.lang.Throwable -> L9c
            if (r0 == 0) goto L89
            r8 = r0
        L89:
            r7 = r8
            r8 = r1
            goto L91
        L8c:
            r7 = r8
            goto L91
        L8e:
            r7 = r8
            r0 = r5
            goto L93
        L91:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L97
        L93:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L97
            goto Lb1
        L97:
            r9 = move-exception
            goto L9f
        L99:
            r9 = move-exception
            r7 = r8
            goto L9f
        L9c:
            r9 = move-exception
            r7 = r8
            r8 = r1
        L9f:
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r4 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.for.ch.sin.log1.for36"
            java.lang.String r0 = "oe"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r1, r0, r6, r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r9)
            kotlin.Result.m1866constructorimpl(r0)
        Lb1:
            com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService r4 = X.C1754270vdu.LJ()
            android.content.Context r1 = r11.LIZ
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r8, r7)
            r4.launchReportView(r1, r2, r0)
            kotlin.properties.ReadOnlyProperty r2 = r10.e
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatReportLogic.f
            r0 = 2
            r0 = r1[r0]
            java.lang.Object r1 = r2.getValue(r10, r0)
            com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic r1 = (com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic) r1
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic.u
            java.lang.String r0 = "format_report_click"
            r1.LJIJ(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatReportLogic.onEvent(X.0UOa):void");
    }
}
