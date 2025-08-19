package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd;

import X.C1705250uMq;
import X.C1709040uSx;
import X.C1710760uVj;
import X.C1729600v07;
import X.C1732790v5G;
import X.C1750010vX2;
import X.C1750020vX3;
import X.C332801At;
import X.C539450Kyy;
import X.C573630MVa;
import X.C573750MVm;
import X.C575930Mbc;
import X.C577440Me3;
import Y.AObjectS151S0100000_13;
import android.view.View;
import com.ss.android.ugc.aweme.im.abtest.ImAddCardShowAndClickMobSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.utils.SystemContentExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TextOnlyForRefViewHolder extends C577440Me3<C573630MVa, C573750MVm> {
    public boolean O4;
    public final Lazy P4;
    public final AObjectS151S0100000_13 Q4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean I3() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean J3() {
        if (this.n4 != null && !this.g2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C571770MNw O3() {
        /*
            r5 = this;
            X.0MNw r4 = new X.0MNw
            com.bytedance.im.core.model.Message r0 = r5.Z2()
            r3 = 0
            if (r0 == 0) goto L18
            boolean r0 = r0.isSelf()
            r2 = 1
            if (r0 != r2) goto L18
        L10:
            r1 = 4
            r0 = 2131405710(0x7f0aab8e, float:1.8432423E38)
            r4.<init>(r0, r2, r3, r1)
            return r4
        L18:
            r2 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyForRefViewHolder.O3():X.0MNw");
    }

    @Override // X.C577440Me3, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SessionInfo sessionInfo = this.n4;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C575930Mbc.LJFF(sessionInfo, itemView, this.Q4);
        EventBusWrapper.unregister(this);
    }

    @Override // X.C577440Me3, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!C539450Kyy.LIZJ(Z2())) {
            C1705250uMq.LIZJ(Z2());
            if (ImAddCardShowAndClickMobSettings.LIZ()) {
                C1710760uVj.LIZ(this.itemView.getContext()).LIZIZ(Z2());
            }
        }
        this.O4 = false;
        SessionInfo sessionInfo = this.n4;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C575930Mbc.LJ(sessionInfo, itemView, this.Q4, new ALambdaS844S0100000_13(this, 431));
        EventBusWrapper.register(this);
    }

    public final void o4() {
        String str;
        String itemId;
        RefContent refContent;
        RefContent refContent2;
        this.O4 = true;
        if (x3(Z2())) {
            str = "group";
        } else {
            str = "private";
        }
        String conversationId = Z2().getConversationId();
        boolean z = this.g2;
        String str2 = (String) this.P4.getValue();
        String strValueOf = String.valueOf(Z2().getMsgId());
        BaseContent baseContent = this.C1;
        ShareAwemeContent.PoiTrackParams poiTrackParams = null;
        if ((baseContent instanceof RefContent) && (refContent2 = (RefContent) baseContent) != null) {
            itemId = refContent2.getItemId();
        } else {
            itemId = null;
        }
        String strValueOf2 = String.valueOf(Z2().getSender());
        SessionInfo sessionInfo = this.n4;
        BaseContent baseContent2 = this.C1;
        if ((baseContent2 instanceof RefContent) && (refContent = (RefContent) baseContent2) != null) {
            poiTrackParams = refContent.getPoiTrackParams();
        }
        Boolean boolIsGraphicOrVideoSync = Z2().isGraphicOrVideoSync();
        Intrinsics.checkNotNullExpressionValue(boolIsGraphicOrVideoSync, "isGraphicOrVideoSync(...)");
        C1750010vX2.LIZ(new C1750020vX3("chat_video_share_show", str, "0", conversationId, "share_video", z, str2, strValueOf, itemId, strValueOf2, sessionInfo, poiTrackParams, "0", boolIsGraphicOrVideoSync.booleanValue(), C575930Mbc.LIZIZ(Z2()), Z2().getLocalExt().containsKey("l:story_mask_url"), C575930Mbc.LIZ(this.n4), Boolean.valueOf(C575930Mbc.LIZLLL(Z2())), null, C1732790v5G.LIZJ(Z2()), C1709040uSx.LJIILL(Z2()), 3145728));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextOnlyForRefViewHolder(View itemView, Function0<? extends TextOnlyViewHolder> delegateProvider) {
        super(itemView, delegateProvider, AFLambdaS367S0000000_13.get$arr$(115));
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(delegateProvider, "delegateProvider");
        this.P4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 432));
        this.Q4 = new AObjectS151S0100000_13(this, 72);
    }

    @Override // X.C577440Me3, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        if (this.C1 != null && C1729600v07.LJJIFFI(Z2()) && !C332801At.LIZ().LIZLLL) {
            SystemContentExtKt.LIZ(Z2());
        }
    }
}
