package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.C1740430vHa;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$observePageEvent$2", f = "EmoticonPanelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class EmoticonPanelImpl$observePageEvent$2 extends SuspendLambda implements Function2<C1740430vHa, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ EmoticonPanelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmoticonPanelImpl$observePageEvent$2(EmoticonPanelImpl emoticonPanelImpl, Continuation<? super EmoticonPanelImpl$observePageEvent$2> continuation) {
        super(2, continuation);
        this.this$0 = emoticonPanelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EmoticonPanelImpl$observePageEvent$2 emoticonPanelImpl$observePageEvent$2 = new EmoticonPanelImpl$observePageEvent$2(this.this$0, continuation);
        emoticonPanelImpl$observePageEvent$2.L$0 = obj;
        return emoticonPanelImpl$observePageEvent$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1740430vHa c1740430vHa, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1740430vHa, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(38:6|(2:12|(1:(1:(1:(1:17))(1:27))(1:28))(1:29))|18|(1:22)|23|(1:25)|26|191|30|31|(1:33)(2:84|(1:86)(2:87|(1:92)(1:91)))|34|(2:72|(2:74|(2:76|(2:78|(1:80))(1:81))(1:82))(1:83))(2:38|(2:40|(2:42|(2:44|(1:46))(1:69))(1:70))(1:71))|47|(1:49)(1:68)|50|(1:67)(1:54)|55|(1:66)(1:61)|62|(1:64)|65|195|93|94|(1:96)(2:125|(1:127)(12:128|98|(2:100|(1:(2:103|(9:105|106|(1:110)|111|(2:113|(2:115|(2:117|(4:119|184|129|(1:131)))(5:134|189|135|(4:137|199|138|(1:140))|188))(5:145|197|146|186|147))(5:152|182|153|(3:155|193|156)|181)|201|161|170|(3:172|(1:174)(1:178)|175))(1:120))(1:123))(1:121))(1:122)|124|106|(2:108|110)|111|(0)(0)|201|161|170|(0)))|97|98|(0)(0)|124|106|(0)|111|(0)(0)|201|161|170|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0561, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0562, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.s.a.u.aw.em.emo1.pop2.big2", "s", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x056e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelImpl$observePageEvent$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
