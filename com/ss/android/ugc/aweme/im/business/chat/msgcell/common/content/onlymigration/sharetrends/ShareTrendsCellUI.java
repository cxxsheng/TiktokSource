package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharetrends;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MUY;
import X.C0MXR;
import X.C0MYS;
import X.C0MZ8;
import X.C1349440l6x;
import X.C1866710yZG;
import X.C1HGM;
import X.C2248041Cs3;
import X.C555440Ljf;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTrendsContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class ShareTrendsCellUI extends AbsCellUI<ShareTrendsState> {
    public static final C2248041Cs3 Companion = new Object() { // from class: X.1Cs3
    };
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public ShareTrendsContent content;
    public RemoteImageView coverFirstView;
    public RemoteImageView coverSecondView;
    public RemoteImageView coverThirdView;
    public Message currentMessage;
    public DmtTextView descView;
    public RemoteImageView iconView;
    public boolean isSelfMessage;
    public C0MUY itemData;
    public DmtTextView rightButton;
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

    private final C0MUY getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.trends.TrendsData");
        return (C0MUY) c0mxr;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShareTrendsCellLogic.class);
        }
        return null;
    }

    public final void setOnClickListener() {
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS984S0100000_48 aLambdaS984S0100000_48 = new ALambdaS984S0100000_48(this, 23);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS984S0100000_48));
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
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.isSelfMessage);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(c0mysLIZ.LJIIJ);
        }
        DmtTextView dmtTextView = this.titleView;
        if (dmtTextView != null) {
            Context context = dmtTextView.getContext();
            Intrinsics.checkNotNull(context);
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, c0mysLIZ.LJIIJJI));
        }
        DmtTextView dmtTextView2 = this.descView;
        if (dmtTextView2 != null) {
            Context context2 = dmtTextView2.getContext();
            Intrinsics.checkNotNull(context2);
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, c0mysLIZ.LJIIL));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getTrendsType(C0MUY c0muy) {
        ShareTrendsContent shareTrendsContent = (ShareTrendsContent) c0muy.LIZIZ;
        if (shareTrendsContent == null) {
            return "music_id";
        }
        if (StringExtKt.isNotNullOrEmpty(shareTrendsContent.getTrendsId()) && !Intrinsics.areEqual(shareTrendsContent.getTrendsId(), "0")) {
            return "hot";
        }
        if (StringExtKt.isNotNullOrEmpty(shareTrendsContent.getFlashMobId())) {
            return "ugc_flash";
        }
        if (!StringExtKt.isNotNullOrEmpty(shareTrendsContent.getUgId()) || Intrinsics.areEqual(shareTrendsContent.getTrendsId(), "0")) {
            return "music_id";
        }
        return "ugid";
    }

    private final void initViewRefs(View view) {
        GenericDraweeHierarchy hierarchy;
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fw7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jev);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.rightButton = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.coverFirstView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li0);
        this.coverSecondView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li1);
        this.coverThirdView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.li2);
        RemoteImageView remoteImageView = this.iconView;
        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(R.drawable.__res_0x7f082824);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void mobEnterFlashMobDetail(C0MUY c0muy) {
        ShareTrendsContent shareTrendsContent = (ShareTrendsContent) c0muy.LIZIZ;
        if (shareTrendsContent != null) {
            C1866710yZG.LJFF("enter_flash_mob_detail", MapsKt__MapsKt.mapOf(TuplesKt.to("flash_mob_id", shareTrendsContent.getFlashMobId()), TuplesKt.to("flash_mob_title", shareTrendsContent.getFlashMobTitle()), TuplesKt.to("trends_id", shareTrendsContent.getTrendsId()), TuplesKt.to("trends_name", shareTrendsContent.getTrendsName()), TuplesKt.to("ugid", shareTrendsContent.getUgId()), TuplesKt.to("trends_type", getTrendsType(c0muy)), TuplesKt.to("music_type", "ugc"), TuplesKt.to("enter_from", "chat"), TuplesKt.to("enter_method", "chat_share_trends_page_cell"), TuplesKt.to("music_id", shareTrendsContent.getMusicId())));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void enterTrendsDetailActivity(C0MUY c0muy) {
        boolean z;
        long jLongValue;
        long jLongValue2;
        String flashMobId;
        String trendsName;
        long jLongValue3;
        String originalMaterial;
        String awemeId;
        String flashMobTitle;
        String userCount;
        String string;
        ShareTrendsContent shareTrendsContent;
        String userCount2;
        Long longOrNull;
        String trendsId;
        String string2;
        ShareTrendsContent shareTrendsContent2;
        String trendsId2;
        Long longOrNull2;
        String ugId;
        String string3;
        ShareTrendsContent shareTrendsContent3;
        String ugId2;
        Long longOrNull3;
        ShareTrendsContent shareTrendsContent4;
        String musicId;
        Long longOrNull4;
        String musicId2;
        TrendsInfo trendsInfo = new TrendsInfo();
        ShareTrendsContent shareTrendsContent5 = (ShareTrendsContent) c0muy.LIZIZ;
        String string4 = null;
        if (shareTrendsContent5 != null && (musicId2 = shareTrendsContent5.getMusicId()) != null) {
            string4 = StringsKt__StringsKt.trim((CharSequence) musicId2).toString();
        }
        if (string4 != null && string4.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long jLongValue4 = 0;
        if (!z && (shareTrendsContent4 = (ShareTrendsContent) c0muy.LIZIZ) != null && (musicId = shareTrendsContent4.getMusicId()) != null && (longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(musicId)) != null) {
            jLongValue = longOrNull4.longValue();
        } else {
            jLongValue = 0;
        }
        trendsInfo.musicId = jLongValue;
        ShareTrendsContent shareTrendsContent6 = (ShareTrendsContent) c0muy.LIZIZ;
        if (shareTrendsContent6 != null && (ugId = shareTrendsContent6.getUgId()) != null && (string3 = StringsKt__StringsKt.trim((CharSequence) ugId).toString()) != null && string3.length() != 0 && (shareTrendsContent3 = (ShareTrendsContent) c0muy.LIZIZ) != null && (ugId2 = shareTrendsContent3.getUgId()) != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(ugId2)) != null) {
            jLongValue2 = longOrNull3.longValue();
        } else {
            jLongValue2 = 0;
        }
        trendsInfo.ugId = jLongValue2;
        ShareTrendsContent shareTrendsContent7 = (ShareTrendsContent) c0muy.LIZIZ;
        if (shareTrendsContent7 != null && (trendsId = shareTrendsContent7.getTrendsId()) != null && (string2 = StringsKt__StringsKt.trim((CharSequence) trendsId).toString()) != null && string2.length() != 0 && (shareTrendsContent2 = (ShareTrendsContent) c0muy.LIZIZ) != null && (trendsId2 = shareTrendsContent2.getTrendsId()) != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(trendsId2)) != null) {
            jLongValue4 = longOrNull2.longValue();
        }
        trendsInfo.id = jLongValue4;
        ShareTrendsContent shareTrendsContent8 = (ShareTrendsContent) c0muy.LIZIZ;
        String str = "";
        if (shareTrendsContent8 == null || (flashMobId = shareTrendsContent8.getFlashMobId()) == null) {
            flashMobId = "";
        }
        trendsInfo.flashMobId = flashMobId;
        ShareTrendsContent shareTrendsContent9 = (ShareTrendsContent) c0muy.LIZIZ;
        if (shareTrendsContent9 == null || (trendsName = shareTrendsContent9.getTrendsName()) == null) {
            trendsName = "";
        }
        trendsInfo.title = trendsName;
        ShareTrendsContent shareTrendsContent10 = (ShareTrendsContent) c0muy.LIZIZ;
        if (shareTrendsContent10 != null && (userCount = shareTrendsContent10.getUserCount()) != null && (string = StringsKt__StringsKt.trim((CharSequence) userCount).toString()) != null && string.length() != 0 && (shareTrendsContent = (ShareTrendsContent) c0muy.LIZIZ) != null && (userCount2 = shareTrendsContent.getUserCount()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(userCount2)) != null) {
            jLongValue3 = longOrNull.longValue();
        } else {
            jLongValue3 = 1;
        }
        trendsInfo.useCount = jLongValue3;
        ShareTrendsContent shareTrendsContent11 = (ShareTrendsContent) c0muy.LIZIZ;
        if (shareTrendsContent11 == null || (originalMaterial = shareTrendsContent11.getOriginalMaterial()) == null) {
            originalMaterial = "";
        }
        trendsInfo.originalMaterials = originalMaterial;
        ShareTrendsContent shareTrendsContent12 = (ShareTrendsContent) c0muy.LIZIZ;
        if (shareTrendsContent12 != null && (flashMobTitle = shareTrendsContent12.getFlashMobTitle()) != null) {
            str = flashMobTitle;
        }
        trendsInfo.flashMobTitle = str;
        C1349440l6x c1349440l6x = new C1349440l6x();
        ShareTrendsContent shareTrendsContent13 = (ShareTrendsContent) c0muy.LIZIZ;
        if (shareTrendsContent13 != null && (awemeId = shareTrendsContent13.getAwemeId()) != null) {
            c1349440l6x.LIZ.putString("aweme_id", awemeId);
        }
        c1349440l6x.LIZ.putSerializable("trends_info", trendsInfo);
        Integer num = 4;
        if (num != null) {
            c1349440l6x.LIZ.putInt("trends_detail_enter_from", num.intValue());
        }
        c1349440l6x.LIZ.putString("trneds_page_enter_method", "chat_share_trends_page_cell");
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "chat"), TuplesKt.to("enter_method", "chat_share_trends_page_cell"));
        if (mapHashMapOf != null) {
            Bundle bundle = c1349440l6x.LIZ;
            HashMap map = new HashMap();
            map.putAll(mapHashMapOf);
            bundle.putSerializable("mob_param", map);
        }
        mobEnterFlashMobDetail(c0muy);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getItemView().getContext(), "aweme://trends/detail/");
        smartRouteBuildRoute.withParam(c1349440l6x.LIZ);
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19c9, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException, NumberFormatException {
        onBindState((ShareTrendsState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(ShareTrendsState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException, NumberFormatException {
        C0MXR<?> c0mxr;
        C0MUY c0muy;
        String string;
        long j;
        UrlModel coverThumb;
        ShareTrendsContent shareTrendsContent;
        String userCount;
        String userCount2;
        String trendsName;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        DmtTextView dmtTextView = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MUY) {
            c0muy = (C0MUY) c0mxr;
        } else {
            c0muy = null;
        }
        this.itemData = c0muy;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        DmtTextView dmtTextView2 = this.titleView;
        if (dmtTextView2 != null) {
            ShareTrendsContent shareTrendsContent2 = (ShareTrendsContent) getItem().LIZIZ;
            if (shareTrendsContent2 != null) {
                trendsName = shareTrendsContent2.getTrendsName();
            } else {
                trendsName = null;
            }
            dmtTextView2.setText(trendsName);
        }
        DmtTextView dmtTextView3 = this.descView;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(0);
        }
        ShareTrendsContent shareTrendsContent3 = (ShareTrendsContent) getItem().LIZIZ;
        if (shareTrendsContent3 != null && (userCount2 = shareTrendsContent3.getUserCount()) != null) {
            string = StringsKt__StringsKt.trim((CharSequence) userCount2).toString();
        } else {
            string = null;
        }
        if (string != null && string.length() != 0 && (shareTrendsContent = (ShareTrendsContent) getItem().LIZIZ) != null && (userCount = shareTrendsContent.getUserCount()) != null) {
            j = Long.parseLong(userCount);
        } else {
            j = 1;
        }
        DmtTextView dmtTextView4 = this.descView;
        if (dmtTextView4 != null) {
            String string2 = getItemView().getContext().getResources().getString(R.string.__res_0x7f114c41);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str = String.format(string2, Arrays.copyOf(new Object[]{C1HGM.LIZ(j)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView4.setText(str);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
        ShareTrendsContent shareTrendsContent4 = (ShareTrendsContent) getItem().LIZIZ;
        if (shareTrendsContent4 != null) {
            coverThumb = shareTrendsContent4.getCoverThumb();
        } else {
            coverThumb = null;
        }
        c555440Ljf.LIZ.setUrlModel(coverThumb);
        c555440Ljf.LIZ("cause_ShareTrendsViewHolder");
        Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_icon_share_challenge_default_opt);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIZ = drawable;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        DmtTextView dmtTextView5 = this.rightButton;
        if (dmtTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
            dmtTextView5 = null;
        }
        dmtTextView5.setVisibility(0);
        DmtTextView dmtTextView6 = this.rightButton;
        if (dmtTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightButton");
        } else {
            dmtTextView = dmtTextView6;
        }
        dmtTextView.setText(getItemView().getContext().getString(R.string.__res_0x7f114c40));
    }
}
