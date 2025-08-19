package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic;

import X.C05I4;
import X.C0KA0;
import X.C0MM6;
import X.C0MXR;
import X.C11A6;
import X.C1723450uqC;
import X.C1844510xzS;
import X.C1854570yFg;
import X.C1855030yGQ;
import X.C1IQP;
import X.C20433414qf;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.p027private.settings.IncentiveMsgCardSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public abstract class BaseIncentiveInviteCellUI<S extends BaseIncentiveInviteState> extends AbsCellUI<S> {
    public static final C1IQP Companion = new Object() { // from class: X.1IQP
    };
    public DuxTextView applyState;
    public RemoteImageView centerIcon;
    public IncentiveContent content;
    public Message currentMessage;
    public DmtTextView invalidTv;
    public boolean isSelfMessage;
    public C0MM6 itemData;
    public RemoteImageView rivSpringBg;
    public DuxTextView subTitle;
    public View subTitleArrow;
    public DuxTextView title;
    public View validCardView;

    public void bindSpringBg() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public void handleFallback(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public abstract View onCreateView(Context context, ViewGroup viewGroup);

    public void onSubTitleClick(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    public final DuxTextView getApplyState() {
        return this.applyState;
    }

    public final RemoteImageView getCenterIcon() {
        return this.centerIcon;
    }

    public final DmtTextView getInvalidTv() {
        return this.invalidTv;
    }

    public final RemoteImageView getRivSpringBg() {
        return this.rivSpringBg;
    }

    public final DuxTextView getSubTitle() {
        return this.subTitle;
    }

    public final View getSubTitleArrow() {
        return this.subTitleArrow;
    }

    public final DuxTextView getTitle() {
        return this.title;
    }

    public final View getValidCardView() {
        return this.validCardView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final C0MM6 getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.BaseIncentiveInviteData");
        return (C0MM6) c0mxr;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(BaseIncentiveInviteCellLogic.class);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:3:0x0008, B:5:0x0015, B:9:0x001e, B:18:0x0035, B:20:0x003b, B:22:0x003f, B:23:0x0042, B:25:0x0046, B:32:0x005c, B:34:0x0062, B:36:0x0066, B:37:0x0069, B:39:0x006d, B:41:0x0074, B:43:0x007a, B:58:0x00a7, B:57:0x009d, B:60:0x00ac, B:62:0x00b2, B:77:0x00e1, B:76:0x00d7, B:78:0x00e5, B:28:0x0051, B:30:0x0055, B:10:0x0023, B:14:0x002c, B:68:0x00be, B:70:0x00c6, B:71:0x00c9, B:73:0x00cd, B:74:0x00d2, B:51:0x0089, B:53:0x008d, B:54:0x0096), top: B:85:0x0008, inners: #0, #2 }] */
    /* renamed from: bindSkin-d1pmJ48, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object m904bindSkind1pmJ48() {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI.m904bindSkind1pmJ48():java.lang.Object");
    }

    public final void setApplyState(DuxTextView duxTextView) {
        this.applyState = duxTextView;
    }

    public final void setCenterIcon(RemoteImageView remoteImageView) {
        this.centerIcon = remoteImageView;
    }

    public final void setInvalidTv(DmtTextView dmtTextView) {
        this.invalidTv = dmtTextView;
    }

    public final void setRivSpringBg(RemoteImageView remoteImageView) {
        this.rivSpringBg = remoteImageView;
    }

    public final void setSubTitle(DuxTextView duxTextView) {
        this.subTitle = duxTextView;
    }

    public final void setSubTitleArrow(View view) {
        this.subTitleArrow = view;
    }

    public final void setTitle(DuxTextView duxTextView) {
        this.title = duxTextView;
    }

    public final void setValidCardView(View view) {
        this.validCardView = view;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    public final void bindDynamicUI(String configName) {
        Intrinsics.checkNotNullParameter(configName, "configName");
        Map<String, C1854570yFg> map = IncentiveMsgCardSetting.LIZ;
        IncentiveContent incentiveContent = this.content;
        if (!(incentiveContent instanceof IncentiveContent)) {
            incentiveContent = null;
        }
        C1854570yFg c1854570yFgLIZ = IncentiveMsgCardSetting.LIZ(incentiveContent, configName, null);
        bindUIText(c1854570yFgLIZ);
        IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
        if (!IMIncentiveMangoControlSettings.LIZ().LJ()) {
            return;
        }
        bindSubTitleArrow(c1854570yFgLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindSubTitleArrow(X.C1854570yFg r6) {
        /*
            r5 = this;
            boolean r0 = r5.isSelfMessage
            r1 = 0
            if (r0 == 0) goto L52
            if (r6 == 0) goto L59
            java.lang.String r4 = r6.LJII()
        Lb:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r4)
            if (r0 == 0) goto L3a
            com.bytedance.dux.text.DuxTextView r3 = r5.subTitle
            if (r3 == 0) goto L21
            kotlin.jvm.internal.ALambdaS176S1100000_52 r2 = new kotlin.jvm.internal.ALambdaS176S1100000_52
            r0 = 11
            r2.<init>(r5, r4, r0)
            r0 = 500(0x1f4, double:2.47E-321)
            com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt.onDebounceClick(r0, r3, r2)
        L21:
            android.view.View r3 = r5.subTitleArrow
            if (r3 == 0) goto L31
            kotlin.jvm.internal.ALambdaS176S1100000_52 r2 = new kotlin.jvm.internal.ALambdaS176S1100000_52
            r0 = 12
            r2.<init>(r5, r4, r0)
            r0 = 500(0x1f4, double:2.47E-321)
            com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt.onDebounceClick(r0, r3, r2)
        L31:
            android.view.View r1 = r5.subTitleArrow
            if (r1 == 0) goto L39
            r0 = 0
            r1.setVisibility(r0)
        L39:
            return
        L3a:
            com.bytedance.dux.text.DuxTextView r0 = r5.subTitle
            if (r0 == 0) goto L41
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r1)
        L41:
            android.view.View r0 = r5.subTitleArrow
            if (r0 == 0) goto L48
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r1)
        L48:
            android.view.View r1 = r5.subTitleArrow
            if (r1 == 0) goto L39
            r0 = 8
            r1.setVisibility(r0)
            return
        L52:
            if (r6 == 0) goto L59
            java.lang.String r4 = r6.LIZLLL()
            goto Lb
        L59:
            r4 = r1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI.bindSubTitleArrow(X.0yFg):void");
    }

    private final void bindUIText(C1854570yFg c1854570yFg) {
        String strLIZIZ;
        String strLIZJ;
        String strLJFF;
        String strLJI;
        String strLIZ = null;
        if (this.isSelfMessage) {
            DuxTextView duxTextView = this.title;
            if (duxTextView != null) {
                if (c1854570yFg != null) {
                    strLJI = c1854570yFg.LJI();
                } else {
                    strLJI = null;
                }
                updateText(duxTextView, strLJI);
            }
            DuxTextView duxTextView2 = this.subTitle;
            if (duxTextView2 != null) {
                if (c1854570yFg != null) {
                    strLJFF = c1854570yFg.LJFF();
                } else {
                    strLJFF = null;
                }
                updateText(duxTextView2, strLJFF);
            }
            DuxTextView duxTextView3 = this.applyState;
            if (duxTextView3 != null) {
                if (c1854570yFg != null) {
                    strLIZ = c1854570yFg.LJ();
                }
                updateText(duxTextView3, strLIZ);
                return;
            }
            return;
        }
        DuxTextView duxTextView4 = this.title;
        if (duxTextView4 != null) {
            if (c1854570yFg != null) {
                strLIZJ = c1854570yFg.LIZJ();
            } else {
                strLIZJ = null;
            }
            updateText(duxTextView4, strLIZJ);
        }
        DuxTextView duxTextView5 = this.subTitle;
        if (duxTextView5 != null) {
            if (c1854570yFg != null) {
                strLIZIZ = c1854570yFg.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            updateText(duxTextView5, strLIZIZ);
        }
        DuxTextView duxTextView6 = this.applyState;
        if (duxTextView6 == null) {
            return;
        }
        if (c1854570yFg != null) {
            strLIZ = c1854570yFg.LIZ();
        }
        updateText(duxTextView6, strLIZ);
    }

    public final void handleApproveErrorResponse(C1844510xzS<C0KA0> c1844510xzS) {
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (c1844510xzS != null && (numValueOf = Integer.valueOf(c1844510xzS.LIZIZ())) != null) {
            if (numValueOf.intValue() == 170013) {
                handleFallback("2147483647");
            } else if (numValueOf.intValue() == 170014) {
                handleFallback("7");
            }
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(message.getConversationId());
        if (conversationLJII == null) {
            return;
        }
        Message message2 = this.currentMessage;
        if (message2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message2 = null;
        }
        String strValueOf = String.valueOf(message2.getSender());
        String strLJII = C11A6.LJII(conversationLJII);
        String conversationId = conversationLJII.getConversationId();
        if (c1844510xzS != null) {
            numValueOf2 = Integer.valueOf(c1844510xzS.LIZIZ());
        }
        C1855030yGQ.LJFF(strValueOf, strLJII, conversationId, String.valueOf(numValueOf2), false);
    }

    private final void updateText(DuxTextView duxTextView, String str) {
        if (str == null) {
            duxTextView.setVisibility(8);
        } else {
            duxTextView.setVisibility(0);
            duxTextView.setText(str);
        }
    }

    private final void replaceDrawableColor(View view, int i) {
        Drawable drawableMutate = view.getBackground().mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        drawableMutate.setTint(i);
        view.setBackground(drawableMutate);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((BaseIncentiveInviteCellUI<S>) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(S state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MM6 c0mm6;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        Message message = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MM6) {
            c0mm6 = (C0MM6) c0mxr;
        } else {
            c0mm6 = null;
        }
        this.itemData = c0mm6;
        Message msg = state.getMsg();
        Intrinsics.checkNotNull(msg);
        this.currentMessage = msg;
        this.content = state.getContent();
        Message message2 = this.currentMessage;
        if (message2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        } else {
            message = message2;
        }
        this.isSelfMessage = message.isSelf();
        m904bindSkind1pmJ48();
    }
}
