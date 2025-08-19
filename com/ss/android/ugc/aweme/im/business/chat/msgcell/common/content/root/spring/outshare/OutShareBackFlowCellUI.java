package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.outshare;

import X.C05I4;
import X.C555440Ljf;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OutShareBackFlowCellUI extends AbsCellUI<BackFlowState> {
    public DuxTextView confirm;
    public DuxImageView contentBg;
    public RemoteImageView icon;
    public DuxTextView noticeTitle;
    public DuxTextView title;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.sjl;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        Function0<Unit> attachCallback;
        super.onAttachedToWindow();
        BackFlowState mState = getMState();
        if (mState != null && (attachCallback = mState.getAttachCallback()) != null) {
            attachCallback.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        DuxTextView duxTextView = this.confirm;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 2425));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.noticeTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.bka);
        this.contentBg = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.bj__res_0x7f0a0e7c);
        this.icon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.bj__res_0x7f0a0e7d);
        this.title = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.bkb);
        this.confirm = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.bkd);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1972, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((BackFlowState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(BackFlowState state, int i, List<? extends Object> payloads) {
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        DuxTextView duxTextView = this.noticeTitle;
        if (duxTextView != null) {
            duxTextView.setText(state.getNoticeText());
        }
        DuxTextView duxTextView2 = this.title;
        if (duxTextView2 != null) {
            duxTextView2.setText(state.getTitle());
        }
        DuxTextView duxTextView3 = this.confirm;
        if (duxTextView3 != null) {
            duxTextView3.setText(state.getBtnText());
        }
        Integer noticeColor = state.getNoticeColor();
        if (noticeColor != null) {
            int iIntValue = noticeColor.intValue();
            DuxTextView duxTextView4 = this.noticeTitle;
            if (duxTextView4 != null) {
                duxTextView4.setTextColor(iIntValue);
            }
        }
        Integer noticeBg = state.getNoticeBg();
        if (noticeBg != null) {
            int iIntValue2 = noticeBg.intValue();
            DuxTextView duxTextView5 = this.noticeTitle;
            if (duxTextView5 != null) {
                duxTextView5.setBackgroundResource(iIntValue2);
            }
        }
        Integer cardColor = state.getCardColor();
        if (cardColor != null) {
            int iIntValue3 = cardColor.intValue();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iIntValue3);
            gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(12.0f));
            DuxImageView duxImageView = this.contentBg;
            if (duxImageView != null) {
                duxImageView.setBackground(gradientDrawable);
            }
        }
        Integer btnTextColor = state.getBtnTextColor();
        if (btnTextColor != null) {
            int iIntValue4 = btnTextColor.intValue();
            DuxTextView duxTextView6 = this.confirm;
            if (duxTextView6 != null) {
                duxTextView6.setTextColor(iIntValue4);
            }
        }
        Integer btnColor = state.getBtnColor();
        if (btnColor != null) {
            int iIntValue5 = btnColor.intValue();
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(iIntValue5);
            gradientDrawable2.setCornerRadius(DuxUnitExtensionKt.dp2px(6.0f));
            DuxTextView duxTextView7 = this.confirm;
            if (duxTextView7 != null) {
                duxTextView7.setBackground(gradientDrawable2);
            }
        }
        RemoteImageView remoteImageView = this.icon;
        if (remoteImageView != null) {
            hierarchy = remoteImageView.getHierarchy();
            if (hierarchy != null) {
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setCornersRadius(DuxUnitExtensionKt.dp2px(5.75f));
                hierarchy.setRoundingParams(roundingParams);
            }
        } else {
            hierarchy = null;
        }
        RemoteImageView remoteImageView2 = this.icon;
        if (remoteImageView2 != null) {
            remoteImageView2.setHierarchy(hierarchy);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.icon);
        c555440Ljf.LIZ("cause_FacialBackFlowCellHolder_icon");
        String icon = state.getIcon();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LIZLLL = icon;
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }
}
