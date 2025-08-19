package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusic;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MIK;
import X.C0MKK;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1740710vI2;
import X.C1746200vQt;
import X.C1HGM;
import X.C555440Ljf;
import X.C570250MIa;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import X.InterfaceC1754250vds;
import X.InterfaceC581950MlK;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMusicCellUI extends AbsCellUI<ShareMusicState> implements InterfaceC1702450uIK {
    public static final C570250MIa Companion = new Object() { // from class: X.0MIa
    };
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public ShareMusicContent content;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public RemoteImageView img1View;
    public RemoteImageView img2View;
    public RemoteImageView img3View;
    public boolean isSelfMessage;
    public C0MKK itemData;
    public DmtTextView titleView;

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

    private final C0MKK getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.music.MusicData");
        return (C0MKK) c0mxr;
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShareMusicCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 41);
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
        if (message == null) {
            return;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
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
    }

    public final void initViewRefs(View itemView) {
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        GenericDraweeHierarchy hierarchy3;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
        this.img1View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.li0);
        this.img2View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.li1);
        this.img3View = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.li2);
        if (ABIMExperienceOptPart1.LJFF()) {
            RemoteImageView remoteImageView = this.iconView;
            if (remoteImageView != null && (hierarchy3 = remoteImageView.getHierarchy()) != null) {
                hierarchy3.setRoundingParams(RoundingParams.fromCornersRadii(ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
            }
            RemoteImageView remoteImageView2 = this.img1View;
            if (remoteImageView2 != null && (hierarchy2 = remoteImageView2.getHierarchy()) != null) {
                hierarchy2.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL()));
            }
            RemoteImageView remoteImageView3 = this.img3View;
            if (remoteImageView3 != null && (hierarchy = remoteImageView3.getHierarchy()) != null) {
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), 0.0f));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19be, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void enterMusicDetailActivity(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1754250vds legacy = platformAbility.getLegacy();
        Activity activityLJ = C1740710vI2.LJ();
        InterfaceC1754250vds legacy2 = platformAbility.getLegacy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://music/detail/");
        sb.append(str);
        C0MIK c0mikLJJIJIIJIL = legacy2.LJJIJIIJIL(StringBuilderCache.release(sb));
        c0mikLJJIJIIJIL.LIZ.LIZIZ("process_id", str2);
        c0mikLJJIJIIJIL.LIZ.LIZ(1, "multi_music");
        legacy.LJJIL(activityLJ, c0mikLJJIJIIJIL.LIZIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((ShareMusicState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(ShareMusicState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        C0MXR<?> c0mxr;
        C0MKK c0mkk;
        UrlModel coverThumb;
        List<C1746200vQt> listLJIIJJI;
        UrlModel urlModel;
        UrlModel urlModel2;
        List<UrlModel> awemeCoverList;
        List<UrlModel> awemeCoverList2;
        List<UrlModel> awemeCoverList3;
        long userCount;
        String musicName;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        UrlModel urlModel3 = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MKK) {
            c0mkk = (C0MKK) c0mxr;
        } else {
            c0mkk = null;
        }
        this.itemData = c0mkk;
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
        C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
        ShareMusicContent shareMusicContent2 = (ShareMusicContent) getItem().LIZIZ;
        if (shareMusicContent2 != null) {
            coverThumb = shareMusicContent2.getCoverThumb();
        } else {
            coverThumb = null;
        }
        c555440Ljf.LIZ.setUrlModel(coverThumb);
        c555440Ljf.LIZ("cause_ShareMusicViewHolder");
        Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_icon_share_challenge_default_opt);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIZ = drawable;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        DmtTextView dmtTextView3 = this.descView;
        if (dmtTextView3 != null) {
            String string = getItemView().getContext().getResources().getString(R.string.__res_0x7f114507);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Object[] objArr = new Object[1];
            ShareMusicContent shareMusicContent3 = (ShareMusicContent) getItem().LIZIZ;
            if (shareMusicContent3 != null) {
                userCount = shareMusicContent3.getUserCount();
            } else {
                userCount = 0;
            }
            objArr[0] = C1HGM.LIZ(userCount);
            String str = String.format(string, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView3.setText(str);
        }
        C0MKK c0mkk2 = this.itemData;
        if (c0mkk2 != null) {
            listLJIIJJI = c0mkk2.LJIIJJI();
        } else {
            listLJIIJJI = null;
        }
        if (listLJIIJJI != null && listLJIIJJI.size() > 2) {
            ImFrescoHelper.LJIIIZ(listLJIIJJI.get(0), this.img1View, null, null, null, false);
            ImFrescoHelper.LJIIIZ(listLJIIJJI.get(1), this.img2View, null, null, null, false);
            ImFrescoHelper.LJIIIZ(listLJIIJJI.get(2), this.img3View, null, null, null, false);
            return;
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(this.img1View);
        c555440Ljf2.LIZ("cause_ShareMusicViewHolder2");
        ShareMusicContent shareMusicContent4 = (ShareMusicContent) getItem().LIZIZ;
        if (shareMusicContent4 != null && (awemeCoverList3 = shareMusicContent4.getAwemeCoverList()) != null) {
            urlModel = awemeCoverList3.get(0);
        } else {
            urlModel = null;
        }
        c555440Ljf2.LIZ.setUrlModel(urlModel);
        ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
        C555440Ljf c555440Ljf3 = new C555440Ljf(this.img2View);
        c555440Ljf3.LIZ("cause_ShareMusicViewHolder3");
        ShareMusicContent shareMusicContent5 = (ShareMusicContent) getItem().LIZIZ;
        if (shareMusicContent5 != null && (awemeCoverList2 = shareMusicContent5.getAwemeCoverList()) != null) {
            urlModel2 = awemeCoverList2.get(1);
        } else {
            urlModel2 = null;
        }
        c555440Ljf3.LIZ.setUrlModel(urlModel2);
        ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
        C555440Ljf c555440Ljf4 = new C555440Ljf(this.img3View);
        c555440Ljf4.LIZ("cause_ShareMusicViewHolder4");
        ShareMusicContent shareMusicContent6 = (ShareMusicContent) getItem().LIZIZ;
        if (shareMusicContent6 != null && (awemeCoverList = shareMusicContent6.getAwemeCoverList()) != null) {
            urlModel3 = awemeCoverList.get(2);
        }
        c555440Ljf4.LIZ.setUrlModel(urlModel3);
        ImFrescoHelper.loadFresco(c555440Ljf4.LIZ);
    }
}
