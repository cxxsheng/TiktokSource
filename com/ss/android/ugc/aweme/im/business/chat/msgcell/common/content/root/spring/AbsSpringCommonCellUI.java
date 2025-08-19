package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring;

import X.C05I4;
import X.C0MFH;
import X.C2248451Csi;
import X.C555440Ljf;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class AbsSpringCommonCellUI extends AbsCellUI<FacialState> {
    public RemoteImageView clickBtnBg;
    public DuxTextView clickBtnText;
    public C2248451Csi clickListener = new C0MFH() { // from class: X.1Csi
        @Override // X.C0MFH
        public final void LJI(View view, SessionInfo sessionInfo) {
            Function2<View, SessionInfo, Unit> onCardClick;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            FacialState mState = this.a.getMState();
            if (mState != null && (onCardClick = mState.getOnCardClick()) != null) {
                onCardClick.invoke(view, sessionInfo);
            }
        }
    };
    public RemoteImageView contentViewBg;
    public RemoteImageView icon;
    public DuxTextView subNameTitle;
    public DuxTextView subTitle;
    public DuxTextView title;

    public final RemoteImageView getClickBtnBg() {
        return this.clickBtnBg;
    }

    public final DuxTextView getClickBtnText() {
        return this.clickBtnText;
    }

    public final RemoteImageView getContentViewBg() {
        return this.contentViewBg;
    }

    public final RemoteImageView getIcon() {
        return this.icon;
    }

    public final DuxTextView getSubNameTitle() {
        return this.subNameTitle;
    }

    public final DuxTextView getSubTitle() {
        return this.subTitle;
    }

    public final DuxTextView getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        Function0<Unit> mobAttachCallback;
        super.onAttachedToWindow();
        FacialState mState = getMState();
        if (mState != null && (mobAttachCallback = mState.getMobAttachCallback()) != null) {
            mobAttachCallback.invoke();
        }
    }

    public final void setClickBtnBg(RemoteImageView remoteImageView) {
        this.clickBtnBg = remoteImageView;
    }

    public final void setClickBtnText(DuxTextView duxTextView) {
        this.clickBtnText = duxTextView;
    }

    public final void setContentViewBg(RemoteImageView remoteImageView) {
        this.contentViewBg = remoteImageView;
    }

    public final void setIcon(RemoteImageView remoteImageView) {
        this.icon = remoteImageView;
    }

    public final void setSubNameTitle(DuxTextView duxTextView) {
        this.subNameTitle = duxTextView;
    }

    public final void setSubTitle(DuxTextView duxTextView) {
        this.subTitle = duxTextView;
    }

    public final void setTitle(DuxTextView duxTextView) {
        this.title = duxTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.contentViewBg = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k7x);
        this.icon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k72);
        this.title = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k77);
        this.subTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k76);
        this.subNameTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k75);
        this.clickBtnBg = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k70);
        this.clickBtnText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k71);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d198b, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((FacialState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(FacialState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsSpringCommonCellHolder-onBindState state: ");
        sb.append(state);
        sb.append(", position: ");
        sb.append(i);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        getMHolderContext().LIZLLL(this.clickListener);
        if (state.isDarkMode()) {
            DuxTextView duxTextView = this.title;
            if (duxTextView != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0601af));
            }
            DuxTextView duxTextView2 = this.subTitle;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0601b6));
            }
            DuxTextView duxTextView3 = this.subNameTitle;
            if (duxTextView3 != null) {
                duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0601b6));
            }
        } else {
            DuxTextView duxTextView4 = this.title;
            if (duxTextView4 != null) {
                duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0601ac));
            }
            DuxTextView duxTextView5 = this.subTitle;
            if (duxTextView5 != null) {
                duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0601b5));
            }
            DuxTextView duxTextView6 = this.subNameTitle;
            if (duxTextView6 != null) {
                duxTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0601b5));
            }
        }
        DuxTextView duxTextView7 = this.title;
        if (duxTextView7 != null) {
            duxTextView7.setText(state.getTitle());
        }
        DuxTextView duxTextView8 = this.subTitle;
        if (duxTextView8 != null) {
            duxTextView8.setText(state.getSubTitle());
        }
        DuxTextView duxTextView9 = this.subNameTitle;
        if (duxTextView9 != null) {
            duxTextView9.setText(state.getSubNameTitle());
        }
        DuxTextView duxTextView10 = this.clickBtnText;
        if (duxTextView10 != null) {
            duxTextView10.setText(state.getBtnText());
        }
        Integer btnTextColor = state.getBtnTextColor();
        if (btnTextColor != null) {
            DuxTextView duxTextView11 = this.clickBtnText;
            if (duxTextView11 != null) {
                duxTextView11.setTextColor(btnTextColor.intValue());
            }
        } else if (state.isDarkMode()) {
            DuxTextView duxTextView12 = this.clickBtnText;
            if (duxTextView12 != null) {
                duxTextView12.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0601af));
            }
        } else {
            DuxTextView duxTextView13 = this.clickBtnText;
            if (duxTextView13 != null) {
                duxTextView13.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0601ac));
            }
        }
        RemoteImageView remoteImageView = this.clickBtnBg;
        if (remoteImageView != null) {
            remoteImageView.setBackground(state.getBtnBgDefault());
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.clickBtnBg);
        c555440Ljf.LIZ("cause_FacialShareCellHolder_btn_bg");
        c555440Ljf.LIZ.LIZLLL = state.getBtnBg();
        Drawable btnBgDefault = state.getBtnBgDefault();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIZ = btnBgDefault;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        Float btnTextAlpha = state.getBtnTextAlpha();
        if (btnTextAlpha != null) {
            RemoteImageView remoteImageView2 = this.clickBtnBg;
            if (remoteImageView2 != null) {
                remoteImageView2.setAlpha(btnTextAlpha.floatValue());
            }
        } else {
            RemoteImageView remoteImageView3 = this.clickBtnBg;
            if (remoteImageView3 != null) {
                remoteImageView3.setAlpha(1.0f);
            }
        }
        RemoteImageView remoteImageView4 = this.contentViewBg;
        if (remoteImageView4 != null) {
            remoteImageView4.setBackground(state.getContentBgDefault());
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(this.contentViewBg);
        c555440Ljf2.LIZ("cause_FacialShareCellHolder_bg");
        c555440Ljf2.LIZ.LIZLLL = state.getContentBg();
        Drawable contentBgDefault = state.getContentBgDefault();
        FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
        frescoLoadParams2.LJJIIZ = contentBgDefault;
        ImFrescoHelper.loadFresco(frescoLoadParams2);
        if (state.getIcon() != null) {
            C555440Ljf c555440Ljf3 = new C555440Ljf(this.icon);
            c555440Ljf3.LIZ("cause_AbsSpringCommonCellHolder_bind");
            c555440Ljf3.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            c555440Ljf3.LIZ.setUsePrivate(true);
            c555440Ljf3.LIZ.setUseEncrypt(false);
            ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
            String strLIZJ = state.getIcon().LIZJ();
            String strLIZ = state.getIcon().LIZ();
            String strLIZLLL = state.getIcon().LIZLLL();
            imFrescoHelper.getClass();
            c555440Ljf3.LIZ.setUrlModel(ImFrescoHelper.LJIILL(strLIZJ, strLIZ, strLIZLLL));
            ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
            return;
        }
        if (state.getIconDefault() != null) {
            C555440Ljf c555440Ljf4 = new C555440Ljf(this.icon);
            c555440Ljf4.LIZ.LIZLLL = state.getIconDefault();
            c555440Ljf4.LIZ("cause_AbsSpringCommonCellHolder_bind");
            c555440Ljf4.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            ImFrescoHelper.loadFresco(c555440Ljf4.LIZ);
            return;
        }
        RemoteImageView remoteImageView5 = this.icon;
        if (remoteImageView5 == null) {
            return;
        }
        remoteImageView5.setImageDrawable(null);
    }
}
