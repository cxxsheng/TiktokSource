package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomCellInitInThreadFix;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class AIMsgErrorRetryCellLogic extends AbsCellLogic<AIMsgErrorRetryState, AIMsgErrorRetryCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty listLogic$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        super.asyncUpdateState();
        if (ImAbChatRoomCellInitInThreadFix.LIZ()) {
            return;
        }
        updateState();
    }

    public final ListLogicApi getListLogic() {
        return (ListLogicApi) this.listLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void updateState() {
        setState(new ALambdaS918S0100000_34(this, 576));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIMsgErrorRetryCellLogic.class, "listLogic", "getListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AIMsgErrorRetryCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.listLogic$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean canShow(com.bytedance.im.core.model.Message r7) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi r0 = r6.getListLogic()
            r2 = 0
            if (r0 == 0) goto L89
            java.util.List r0 = r0.getAdapterList()
            if (r0 == 0) goto L89
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            if (r0 == 0) goto L89
            java.lang.String r1 = r0.getUuid()
        L19:
            java.lang.String r0 = r7.getUuid()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.Object r1 = r7.getContentObj()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
            if (r0 == 0) goto L2c
            r2 = r1
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r2
        L2c:
            r4 = 0
            if (r2 != 0) goto L78
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = X.C576640Mcl.LIZ(r7)
            if (r2 != 0) goto L78
        L35:
            r3 = 0
        L36:
            java.lang.Integer r0 = X.C1708980uSr.LJII(r7)
            if (r0 == 0) goto L76
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L76
            r2 = 0
        L44:
            java.util.Map r1 = r7.getLocalExt()
            if (r1 == 0) goto L74
            X.0uON r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgErrorRetryCellUI.Companion
            r0.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgErrorRetryCellUI.KEY_RETRY_COUNT
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L74
            int r1 = X.C522410KUa.LIZIZ(r4, r0)
        L5d:
            if (r5 == 0) goto L73
            if (r2 == 0) goto L73
            if (r3 == 0) goto L73
            boolean r0 = r7.isSelf()
            if (r0 != 0) goto L73
            X.0uON r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgErrorRetryCellUI.Companion
            r0.getClass()
            int r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgErrorRetryCellUI.maxCount
            if (r1 >= r0) goto L73
            r4 = 1
        L73:
            return r4
        L74:
            r1 = 0
            goto L5d
        L76:
            r2 = 1
            goto L44
        L78:
            com.ss.android.ugc.aweme.im.sdk.chat.model.AIBusinessExt r0 = r2.getAiBusinessExt()
            if (r0 == 0) goto L35
            java.lang.Boolean r0 = r0.getNeedRetry()
            if (r0 == 0) goto L35
            boolean r3 = r0.booleanValue()
            goto L36
        L89:
            r1 = r2
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai.AIMsgErrorRetryCellLogic.canShow(com.bytedance.im.core.model.Message):boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        updateState();
    }
}
