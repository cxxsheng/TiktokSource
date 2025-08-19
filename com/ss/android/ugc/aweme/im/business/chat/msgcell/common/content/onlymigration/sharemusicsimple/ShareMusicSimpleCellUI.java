package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusicsimple;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MIT;
import X.C0MKL;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1746200vQt;
import X.C1HGM;
import X.C555440Ljf;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMusicSimpleCellUI extends AbsCellUI<ShareMusicSimpleState> implements InterfaceC1702450uIK {
    public static final C0MIT Companion = new C0MIT();
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public ShareMusicContent content;
    public Message currentMessage;
    public DmtTextView descView;
    public View divider;
    public RemoteImageView iconView;
    public boolean isSelfMessage;
    public C0MKL itemData;
    public DmtTextView tagView;
    public DmtTextView titleView;

    @JvmStatic
    public static final void jumpToMusicDetail(ShareMusicContent shareMusicContent, SessionInfo sessionInfo) {
        Companion.getClass();
        C0MIT.LIZ(shareMusicContent, sessionInfo);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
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

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.c_b_res_0x7f0a1945, false, false, 6);
    }

    private final C0MKL getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.music.SimpleMusicData");
        return (C0MKL) c0mxr;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShareMusicSimpleCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 42);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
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
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        initViewRefs(contentView);
        setOnClickListener();
    }

    private final void updateContentBg(Message message) {
        C0MYS c0mysLIZ;
        if (message != null && (c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage)) != null) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.titleView;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
            }
            DmtTextView dmtTextView2 = this.descView;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
            }
            DmtTextView dmtTextView3 = this.tagView;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIILIIL));
            }
            View view = this.divider;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c0mysLIZ.LJIILJJIL));
            }
        }
    }

    public final void initViewRefs(View itemView) {
        RemoteImageView remoteImageView;
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
        this.tagView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vj3);
        this.divider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5w);
        if (ABIMExperienceOptPart1.LJFF() && (remoteImageView = this.iconView) != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19c7, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((ShareMusicSimpleState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(ShareMusicSimpleState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        C0MXR<?> c0mxr;
        C0MKL c0mkl;
        C1746200vQt c1746200vQt;
        List<C1746200vQt> listLJIIJJI;
        long userCount;
        String musicName;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        UrlModel coverThumb = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MKL) {
            c0mkl = (C0MKL) c0mxr;
        } else {
            c0mkl = null;
        }
        this.itemData = c0mkl;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        DmtTextView dmtTextView = this.titleView;
        if (dmtTextView != null) {
            ShareMusicContent shareMusicContent = (ShareMusicContent) getItem().LIZIZ;
            if (shareMusicContent != null) {
                musicName = shareMusicContent.getMusicName();
            } else {
                musicName = null;
            }
            dmtTextView.setText(musicName);
        }
        DmtTextView dmtTextView2 = this.descView;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(0);
        }
        DmtTextView dmtTextView3 = this.descView;
        if (dmtTextView3 != null) {
            String string = getItemView().getContext().getResources().getString(R.string.__res_0x7f114507);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Object[] objArr = new Object[1];
            ShareMusicContent shareMusicContent2 = (ShareMusicContent) getItem().LIZIZ;
            if (shareMusicContent2 != null) {
                userCount = shareMusicContent2.getUserCount();
            } else {
                userCount = 0;
            }
            objArr[0] = C1HGM.LIZ(userCount);
            String str = String.format(string, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView3.setText(str);
        }
        DmtTextView dmtTextView4 = this.tagView;
        if (dmtTextView4 != null) {
            dmtTextView4.setText(R.string.__res_0x7f114505);
        }
        C0MKL c0mkl2 = this.itemData;
        if (c0mkl2 != null && (listLJIIJJI = c0mkl2.LJIIJJI()) != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
        } else {
            c1746200vQt = null;
        }
        if (c1746200vQt != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, this.iconView, null, ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_icon_share_challenge_default_opt), null, false);
            return;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
        ShareMusicContent shareMusicContent3 = (ShareMusicContent) getItem().LIZIZ;
        if (shareMusicContent3 != null) {
            coverThumb = shareMusicContent3.getCoverThumb();
        }
        c555440Ljf.LIZ.setUrlModel(coverThumb);
        c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_icon_share_challenge_default_opt);
        c555440Ljf.LIZ("cause_ShareMusicSimpleViewHolder");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }
}
