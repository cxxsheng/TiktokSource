package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C1023480cdD;
import X.C1023780cdh;
import X.C1023810cdk;
import X.C1025110cfq;
import X.C19336210e5;
import X.C19391710n2;
import X.InterfaceC1023790cdi;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class FamiliarCompOpMateUser extends FamiliarAbsComp {
    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompOpMateUser";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJJLL() {
        /*
            r9 = this;
            boolean r0 = com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp.LIZ()
            r2 = 0
            if (r0 == 0) goto L35
            X.0cdD r1 = r9.LJLIL()
            if (r1 == 0) goto L42
            com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene r0 = com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene.FAMILIAR_COMP_OP_MATE_USER
            java.util.List r1 = r1.H60(r0)
        L13:
            boolean r0 = r1 instanceof java.util.List
            if (r0 == 0) goto L44
            if (r1 == 0) goto L44
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L44
            kotlinx.coroutines.GlobalScope r3 = kotlinx.coroutines.GlobalScope.INSTANCE
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r4 = r0.getImmediate()
            r5 = 0
            com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpMateUser$tryToInsertMateCard$1 r6 = new com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpMateUser$tryToInsertMateCard$1
            r6.<init>(r1, r9, r2)
            r7 = 2
            r8 = r5
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            return
        L35:
            X.0cdi r1 = X.C1025110cfq.LIZJ()
            if (r1 == 0) goto L42
            com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene r0 = com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene.FAMILIAR_COMP_OP_MATE_USER
            java.util.List r1 = r1.H60(r0)
            goto L13
        L42:
            r1 = r2
            goto L13
        L44:
            java.lang.String r1 = "FamiliarCompOpMateUser"
            java.lang.String r0 = "推人比 familiar/feed 先返回，不补偿插入"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpMateUser.LJLJJLL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompOpMateUser(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMateUserResponseArriveEvent(C1023780cdh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RelationLog.i("FamiliarCompOpMateUser", "obd数据返回");
        LJLJJLL();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMateUserResponseArriveEvent(C19336210e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        RelationLog.i("FamiliarCompOpMateUser", "推人数据返回");
        C19391710n2.LIZIZ.LJIIJJI(new ALambdaS854S0100000_23(this, 398));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onRecUserFeedAwemeChangeEvent(C1023810cdk c1023810cdk) {
        if (c1023810cdk == null) {
            return;
        }
        int i = 0;
        for (Aweme aweme : this.a.feedDataContext().v3()) {
            RelationService relationService = RelationService.INSTANCE;
            String recUserBigCardAwemeUniqueKey = relationService.getRecUserBigCardAwemeUniqueKey(aweme);
            if ((!StringsKt__StringsKt.isBlank(recUserBigCardAwemeUniqueKey)) && Intrinsics.areEqual(recUserBigCardAwemeUniqueKey, relationService.getRecUserBigCardAwemeUniqueKey(c1023810cdk.LIZ))) {
                if (i != -1) {
                    if (FTFeedOptExp.LIZ()) {
                        C1023480cdD c1023480cdDLJLIL = LJLIL();
                        if (c1023480cdDLJLIL != null) {
                            c1023480cdDLJLIL.gt0(c1023810cdk.LIZ, 1, i, FTFeedCRUDScene.FAMILIAR_COMP_OP_MATE_USER);
                            return;
                        }
                        return;
                    }
                    InterfaceC1023790cdi interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ();
                    if (interfaceC1023790cdiLIZJ == null) {
                        return;
                    }
                    interfaceC1023790cdiLIZJ.gt0(c1023810cdk.LIZ, 1, i, FTFeedCRUDScene.FAMILIAR_COMP_OP_MATE_USER);
                    return;
                }
                return;
            }
            i++;
        }
    }
}
