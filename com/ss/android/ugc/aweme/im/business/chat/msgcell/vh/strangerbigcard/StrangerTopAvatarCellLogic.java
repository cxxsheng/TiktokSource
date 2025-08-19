package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard;

import X.C0MXW;
import X.C1704980uMP;
import X.C570970MKu;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class StrangerTopAvatarCellLogic extends AbsCellLogic<StrangerTopAvatarState, StrangerTopAvatarCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatStillServiceLogic$delegate;
    public final Function0<Unit> clickListener;
    public final C1704980uMP<C570970MKu> param;

    public final int getPaddingTopByConv() {
        return 24;
    }

    public final C1704980uMP<C570970MKu> getParam() {
        return this.param;
    }

    private final ChatListStillServiceLogic getChatStillServiceLogic() {
        return (ChatListStillServiceLogic) this.chatStillServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C570970MKu getSplitData() {
        return (C570970MKu) this.param.LIZIZ;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StrangerTopAvatarCellLogic.class, "chatStillServiceLogic", "getChatStillServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatListStillServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d A[PHI: r3
      0x001d: PHI (r3v1 com.ss.android.ugc.aweme.base.model.UrlModel) = 
      (r3v0 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r3v0 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r3v4 com.ss.android.ugc.aweme.base.model.UrlModel)
     binds: [B:3:0x0005, B:5:0x000b, B:10:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void asyncUpdateState() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r4.getSessionInfo()
            r3 = 0
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getSingleChatFromUser()
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r0.getAvatarLarger()
            if (r3 != 0) goto L17
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r0.getDisplayAvatar()
        L17:
            java.lang.String r2 = X.C1729700v0H.LJJ(r0)
            if (r2 != 0) goto L1f
        L1d:
            java.lang.String r2 = ""
        L1f:
            kotlin.jvm.internal.ALambdaS95S1200000_13 r1 = new kotlin.jvm.internal.ALambdaS95S1200000_13
            r0 = 2
            r1.<init>(r3, r2, r4, r0)
            r4.setState(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard.StrangerTopAvatarCellLogic.asyncUpdateState():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StrangerTopAvatarCellLogic(C1704980uMP<? extends C570970MKu> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.chatStillServiceLogic$delegate = getInjectionAware().LJI(this, ChatListStillServiceLogic.class, null);
        this.clickListener = new ALambdaS844S0100000_13(this, 428);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        ChatListStillServiceLogic chatStillServiceLogic = getChatStillServiceLogic();
        if (chatStillServiceLogic != null) {
            chatStillServiceLogic.c = 0L;
        }
    }
}
