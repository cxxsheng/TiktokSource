package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C1722330uoO;
import Y.ACListenerS40S0100000_2;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadState;
import com.ss.android.ugc.aweme.im.business.readedpage.DmIconView;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.widget.MultiClipAvatarView;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1000S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public class ReadCellUI extends StubCellUI<ReadState> {
    public MultiClipAvatarView multiClipAvatarView;
    public DmIconView readStateImageView;
    public DmtTextView readStateTextEndView;
    public DmtTextView readStateTextPreView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.ppr;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1afd;
    }

    private final void setClickListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMMyView(), new ACListenerS40S0100000_2(this, 2403));
    }

    private final SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(ReadStateCellLogic.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 == null) {
            return null;
        }
        return cellInteractLIZ2.LJ(strCellName);
    }

    private final void setReadStateFixedMargin() {
        MultiClipAvatarView multiClipAvatarView = this.multiClipAvatarView;
        if (multiClipAvatarView != null) {
            float f = 0;
            ViewExtensionFunctionsKt.setMargin(multiClipAvatarView, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View mMyView = getMMyView();
        if (mMyView != null) {
            ViewExtensionFunctionsKt.setMargin(mMyView, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        View mMyView = getMMyView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mMyView, R.id._23d_res_0x7f0abcad);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.readStateTextPreView = dmtTextView;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readStateTextPreView");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mMyView, R.id._23c_res_0x7f0abcac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTextView dmtTextView3 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.readStateTextEndView = dmtTextView3;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readStateTextEndView");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        dmtTextView2.setVisibility(0);
        MultiClipAvatarView multiClipAvatarView = (MultiClipAvatarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mMyView, R.id.ney);
        this.multiClipAvatarView = multiClipAvatarView;
        if (multiClipAvatarView != null) {
            multiClipAvatarView.a = (int) (multiClipAvatarView.LIZLLL(7.5d) * 2);
            multiClipAvatarView.e = 3;
            multiClipAvatarView.c = 1;
            multiClipAvatarView.f = multiClipAvatarView.LIZLLL(1.0d);
        }
        setClickListener();
        setReadStateFixedMargin();
    }

    private final void applyGravityForView(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.gravity = i;
        if (view != null) {
            view.requestLayout();
        }
    }

    private final void loadBitmap(final ReadState readState, final Function3<? super Bitmap, ? super Integer, ? super ReadState, Unit> function3) {
        List<IMUser> userAvatars = readState.getUserAvatars();
        if (userAvatars != null) {
            final int i = 0;
            for (Object obj : userAvatars) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                IMUser iMUser = (IMUser) obj;
                if (iMUser != null) {
                    ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
                    UrlModel avatarThumb = iMUser.getAvatarThumb();
                    ConsumerC consumerC = new ConsumerC() { // from class: X.0Jd7
                        @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                        public final void accept(Object obj2) {
                            Function3<Bitmap, Integer, ReadState, Unit> function32 = function3;
                            Intrinsics.checkNotNull(obj2);
                            function32.invoke(obj2, Integer.valueOf(i), readState);
                        }
                    };
                    imFrescoUtils.getClass();
                    ImFrescoUtils.LIZLLL(0, 0, consumerC, avatarThumb, "ReadCellHolder1");
                }
                i = i2;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ReadState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ReadState state, int i, List<? extends Object> payloads) {
        String conversationId;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getShow() && !Intrinsics.areEqual(state.getEndText(), "")) {
            inflate();
            getMMyView().setVisibility(0);
            DmtTextView dmtTextView = this.readStateTextEndView;
            DmtTextView dmtTextView2 = null;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("readStateTextEndView");
                dmtTextView = null;
            }
            dmtTextView.setText(state.getEndText());
            SessionInfo sessionInfo = getSessionInfo();
            if (sessionInfo != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            SessionInfo sessionInfo2 = getSessionInfo();
            if (sessionInfo2 != null) {
                boolValueOf = Boolean.valueOf(sessionInfo2.getFromHalfScreen());
            } else {
                boolValueOf = null;
            }
            if (C1722330uoO.LIZ(boolValueOf, conversationId)) {
                DmtTextView dmtTextView3 = this.readStateTextPreView;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("readStateTextPreView");
                    dmtTextView3 = null;
                }
                C1722330uoO.LJII(dmtTextView3, Boolean.valueOf(C1722330uoO.LIZ), null);
                DmtTextView dmtTextView4 = this.readStateTextEndView;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("readStateTextEndView");
                    dmtTextView4 = null;
                }
                C1722330uoO.LJII(dmtTextView4, Boolean.valueOf(C1722330uoO.LIZ), null);
            }
            View mMyView = getMMyView();
            StringBuilder sb = StringBuilderCache.get();
            DmtTextView dmtTextView5 = this.readStateTextPreView;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("readStateTextPreView");
                dmtTextView5 = null;
            }
            sb.append((Object) dmtTextView5.getText());
            DmtTextView dmtTextView6 = this.readStateTextEndView;
            if (dmtTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("readStateTextEndView");
            } else {
                dmtTextView2 = dmtTextView6;
            }
            sb.append((Object) dmtTextView2.getText());
            mMyView.setContentDescription(StringBuilderCache.release(sb));
        } else {
            getMMyView().setVisibility(8);
        }
        if (getHasInflated()) {
            if (state.getShow() && state.getUserAvatars() != null) {
                Integer resetMaxAvatar = state.getResetMaxAvatar();
                if (resetMaxAvatar != null) {
                    int iIntValue = resetMaxAvatar.intValue();
                    MultiClipAvatarView multiClipAvatarView = this.multiClipAvatarView;
                    if (multiClipAvatarView != null) {
                        multiClipAvatarView.e = iIntValue;
                        multiClipAvatarView.d = 0;
                    }
                }
                loadBitmap(state, new ALambdaS1000S0100000_13(this, 1));
                MultiClipAvatarView multiClipAvatarView2 = this.multiClipAvatarView;
                if (multiClipAvatarView2 != null) {
                    multiClipAvatarView2.setVisibility(0);
                    return;
                }
                return;
            }
            MultiClipAvatarView multiClipAvatarView3 = this.multiClipAvatarView;
            if (multiClipAvatarView3 == null) {
                return;
            }
            multiClipAvatarView3.setVisibility(8);
        }
    }
}
