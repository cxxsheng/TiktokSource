package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard;

import X.AbstractC542220L8f;
import X.C05I4;
import X.C0FEA;
import X.C0IF4;
import X.C0MFG;
import X.C0MFH;
import X.C0MYS;
import X.C0MZ8;
import X.C1707880uR5;
import X.C1730800v23;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1743720vMt;
import X.C1892540zEv;
import X.C20304214Qb;
import X.C2249761Cup;
import X.C2249771Cuq;
import X.C2249791Cus;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C571770MNw;
import X.C573740MVl;
import X.InterfaceC1214770hbk;
import X.InterfaceC1702450uIK;
import X.InterfaceC581950MlK;
import Y.AActionS419S0200000_44;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkViewManager;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.WebLinkCardInfoResponse;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlVisualGetAddConversationId;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS29S2300000_48;
import kotlin.jvm.internal.ALambdaS349S0300000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class TextWebLinkCardCellUI extends AbsCellUI<TextWebLinkCardState> implements InterfaceC1702450uIK {
    public TextContent content;
    public Message currentMessage;
    public RemoteImageView defaultIconView;
    public DmtTextView descView;
    public View divider;
    public RemoteImageView iconView;
    public boolean isSelfMessage;
    public C573740MVl itemData;
    public boolean needScrollToBottom;
    public DmtTextView tagView;
    public TextWebLinkViewManager textWebLinkViewManager;
    public DmtTextView titleView;
    public static final C1730800v23 Companion = new Object() { // from class: X.0v23
    };
    public static final Lazy<Long> AUTH_VIDEO_REQ_INTERVAL$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(355));
    public final Lazy callerId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 174));
    public final Lazy listLogicApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 451));
    public final Lazy listApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 450));
    public final HashMap<Long, Boolean> parseRequestCtrMap = new HashMap<>();
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final boolean getNeedScrollToBottom() {
        return this.needScrollToBottom;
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
        this.needScrollToBottom = false;
    }

    private final ListApi getListApi() {
        return (ListApi) this.listApi$delegate.getValue();
    }

    private final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final String getCallerId() {
        return (String) this.callerId$delegate.getValue();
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

    private final float getCornersRadii() {
        if (ABIMExperienceOptPart1.LJFF()) {
            return ABIMExperienceOptPart1.LJIIL();
        }
        return C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(TextWebLinkCardCellLogic.class);
        }
        return null;
    }

    private final void resetUIData() {
        String text;
        loadDefaultIcon("on requestWebLink");
        DmtTextView dmtTextView = this.titleView;
        if (dmtTextView != null) {
            dmtTextView.setText(C0FEA.LIZ(R.string.__res_0x7f114d08));
        }
        TextContent textContent = this.content;
        String text2 = null;
        if ((textContent instanceof TextContent) && textContent != null) {
            text = textContent.getText();
        } else {
            text = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(text)) {
            DmtTextView dmtTextView2 = this.descView;
            if (dmtTextView2 != null) {
                TextContent textContent2 = this.content;
                if ((textContent2 instanceof TextContent) && textContent2 != null) {
                    text2 = textContent2.getText();
                }
                dmtTextView2.setText(text2);
            }
            DmtTextView dmtTextView3 = this.descView;
            if (dmtTextView3 != null) {
                dmtTextView3.setMaxLines(2);
            }
            DmtTextView dmtTextView4 = this.descView;
            if (dmtTextView4 != null) {
                C1707880uR5.LJFF(dmtTextView4);
                return;
            }
            return;
        }
        DmtTextView dmtTextView5 = this.descView;
        if (dmtTextView5 == null) {
            return;
        }
        C1707880uR5.LIZLLL(dmtTextView5);
    }

    private final void setDefaultIconViewBg() {
        Drawable drawable;
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        RemoteImageView remoteImageView = this.iconView;
        if (remoteImageView != null) {
            GenericDraweeHierarchy hierarchy = remoteImageView.getHierarchy();
            if (ABIMExperienceOptPart1.LJFF()) {
                Drawable drawable2 = ContextCompat.getDrawable(remoteImageView.getContext(), R.drawable.im_share_simple_item_bg_v2);
                drawable = null;
                if (drawable2 != null) {
                    drawableMutate = drawable2.mutate();
                } else {
                    drawableMutate = null;
                }
                if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                    gradientDrawable.setCornerRadii(new float[]{ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), 0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
                    drawable = gradientDrawable;
                }
            } else {
                drawable = ContextCompat.getDrawable(remoteImageView.getContext(), R.drawable.im_share_simple_item_bg_v2);
            }
            if (hierarchy != null) {
                hierarchy.setBackgroundImage(drawable);
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(getCornersRadii(), 0.0f, 0.0f, getCornersRadii()));
            }
            remoteImageView.setHierarchy(hierarchy);
        }
    }

    public final void setNeedScrollToBottom(boolean z) {
        this.needScrollToBottom = z;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final String getContentText(BaseContent baseContent) {
        TextContent textContent;
        if (!(baseContent instanceof TextContent) || (textContent = (TextContent) baseContent) == null) {
            return null;
        }
        return textContent.getText();
    }

    public final void adjustDescView(Integer num) {
        if (num != null && num.intValue() >= 2) {
            setMaxLine(this.descView, 1);
        } else {
            setMaxLine(this.descView, 2);
        }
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
    }

    public final void loadDefaultIcon(String str) {
        RemoteImageView remoteImageView = this.iconView;
        if (remoteImageView != null) {
            remoteImageView.setActualImageResource(R.color.__res_0x7f06002d);
        }
        RemoteImageView remoteImageView2 = this.defaultIconView;
        if (remoteImageView2 != null) {
            Drawable drawable = ContextCompat.getDrawable(remoteImageView2.getContext(), R.drawable.__res_0x7f082d69);
            if (drawable != null) {
                DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(remoteImageView2.getContext(), R.color.__res_0x7f060187));
                remoteImageView2.setImageDrawable(drawable);
            }
            C1707880uR5.LJFF(remoteImageView2);
        }
    }

    public final void updateUrlTypeForMob(String type) {
        Message currentMessage;
        Map<String, String> localExt;
        Intrinsics.checkNotNullParameter(type, "type");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.LJJJJZ() && (currentMessage = getCurrentMessage()) != null && (localExt = currentMessage.getLocalExt()) != null) {
            localExt.put("url_type", type);
        }
    }

    private final void checkPicValidAndSet(final C2249761Cup c2249761Cup) {
        final String str;
        File fileLJII;
        Context context = null;
        if (c2249761Cup != null && (str = c2249761Cup.LIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
            RemoteImageView remoteImageView = this.iconView;
            if (remoteImageView != null) {
                remoteImageView.setTag(str);
            }
            InterfaceC1214770hbk interfaceC1214770hbkLIZ = Lighten.LIZ();
            if (interfaceC1214770hbkLIZ != null && (fileLJII = interfaceC1214770hbkLIZ.LJII(Uri.parse(str))) != null && fileLJII.exists()) {
                loadCover(fileLJII);
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(str);
            RemoteImageView remoteImageView2 = this.iconView;
            if (remoteImageView2 != null) {
                context = remoteImageView2.getContext();
            }
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.with(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_callerId(lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load, getCallerId());
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.download(new AbstractC542220L8f() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI.checkPicValidAndSet.1
                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onFailed(Throwable th) {
                    TextWebLinkCardCellUI.this.loadDefaultIcon("checkPicValidAndSet download pic error");
                    if (th != null) {
                        C559630LqQ.LJI(th, false, false, 14);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCompleted(File file) {
                    if (file != null && file.exists()) {
                        ThreadExtensionKt.LIZ(new ALambdaS29S2300000_48(C0IF4.LIZJ(file), c2249761Cup, str, TextWebLinkCardCellUI.this, file, 1));
                    } else {
                        TextWebLinkCardCellUI.this.loadDefaultIcon("checkPicValidAndSet file not exists");
                    }
                }
            });
            return;
        }
        loadDefaultIcon("checkPicValidAndSet url is null ");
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
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.textWebLinkViewManager = new TextWebLinkViewManager(itemView);
        this.iconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.defaultIconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ft4);
        this.titleView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.descView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
        this.tagView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vj3);
        this.divider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5w);
        DmtTextView dmtTextView = this.titleView;
        if (dmtTextView != null) {
            dmtTextView.setMaxLines(2);
        }
        DmtTextView dmtTextView2 = this.descView;
        if (dmtTextView2 != null) {
            dmtTextView2.setMaxLines(1);
        }
        setDefaultIconViewBg();
        DmtTextView dmtTextView3 = this.descView;
        if (dmtTextView3 != null) {
            C1707880uR5.LIZJ(dmtTextView3);
        }
    }

    public final void loadCover(File file) {
        GenericDraweeHierarchy hierarchy;
        C1740710vI2.LIZJ().getResources();
        C555440Ljf c555440Ljf = new C555440Ljf(this.iconView);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.LJFF = new C1892540zEv(getCornersRadii(), 0.0f, 0.0f, getCornersRadii());
        c555440Ljf.LIZ.LJJ = builderNewBuilder.build();
        String string = Uri.fromFile(file).toString();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LIZLLL = string;
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
        frescoLoadParams.LJJIJIIJIL = scaleType;
        frescoLoadParams.LJJII = true;
        c555440Ljf.LIZ("cause_TextWebLinkCardViewHolder");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        RemoteImageView remoteImageView = this.iconView;
        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(R.color.__res_0x7f06002d, scaleType);
        }
        RemoteImageView remoteImageView2 = this.defaultIconView;
        if (remoteImageView2 != null) {
            C1707880uR5.LIZLLL(remoteImageView2);
        }
    }

    private final void setMaxLine(DmtTextView dmtTextView, int i) {
        if (dmtTextView != null && dmtTextView.getMaxLines() != i) {
            dmtTextView.setMaxLines(i);
        }
    }

    private final int estimateCount(TextView textView, float f) {
        CharSequence text;
        if (textView != null && (text = textView.getText()) != null) {
            return new StaticLayout(text, textView.getPaint(), (int) f, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount();
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19c6, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void saveWebCardInfoToLocalExt(C2249761Cup c2249761Cup, Message message) {
        if (c2249761Cup != null && message != null) {
            try {
                message.addLocalExt("web_link_card_content_1", GsonUtil.LJIIJJI(c2249761Cup));
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.textweblinkcard.TextWebLinkCardCellUI", "sawecaritlocext1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    }

    public final void setOnClickListener(Message msg, C2249761Cup c2249761Cup) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS349S0300000_34 aLambdaS349S0300000_34 = new ALambdaS349S0300000_34(c2249761Cup, msg, this, 2);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS349S0300000_34));
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    private final void requestWebLinkCardInfo(C2249791Cus c2249791Cus, Message message) {
        Observable<WebLinkCardInfoResponse> webLinkCardInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextWebLinkCardViewHolder requestWebLinkCardInfo ");
        sb.append(message.getMsgId());
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (!((Boolean) ImUrlVisualGetAddConversationId.LIZ.getValue()).booleanValue() && !message.isThreadChat().booleanValue()) {
            webLinkCardInfo = ChatRoomApiUtil.LIZ.getWebLinkCardInfo(message.getMsgId());
        } else {
            webLinkCardInfo = ChatRoomApiUtil.LIZ.getWebLinkCardInfo(message.getMsgId(), message.getConversationShortId(), message.getConversationId(), message.getConversationType());
        }
        webLinkCardInfo.subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS419S0200000_44(message, this, 0)).subscribe(new AConsumerS121S0100000_34(new ALambdaS270S0300000_48(message, this, c2249791Cus, 5), 48), new AConsumerS121S0100000_34(new ALambdaS270S0300000_48(this, c2249791Cus, message, 6), 48));
    }

    private final void bindCard(C2249761Cup c2249761Cup, C2249791Cus c2249791Cus) {
        boolean z;
        Integer numLIZ;
        String text;
        String str;
        String str2;
        String string;
        String str3;
        String str4;
        String str5;
        boolean z2;
        Integer numLIZ2;
        String str6;
        String str7;
        String text2;
        String str8;
        String str9;
        Integer numLIZIZ;
        String string2;
        String str10;
        String str11;
        Integer numLIZIZ2;
        updateUrlTypeForMob("url_card");
        String text3 = null;
        if (ImUrlParseToVideoExp.LIZ()) {
            if (c2249761Cup == null || (str11 = c2249761Cup.LIZ) == null || StringsKt__StringsKt.isBlank(str11) || ((numLIZIZ2 = C2249771Cuq.LIZIZ(c2249761Cup, c2249791Cus)) != null && (numLIZIZ2.intValue() & 1) == 1)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("default icon url ");
                if (c2249761Cup != null) {
                    str5 = c2249761Cup.LIZ;
                } else {
                    str5 = null;
                }
                sb.append(str5);
                IMLog.i(StringBuilderCache.release(sb));
                StringBuilder sb2 = new StringBuilder("cover is valid = ");
                if (c2249791Cus != null && (numLIZ2 = c2249791Cus.LIZ()) != null && numLIZ2.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb2.append(z2);
                sb2.append(" then url is null");
                loadDefaultIcon(sb2.toString());
            } else {
                checkPicValidAndSet(c2249761Cup);
            }
            if (c2249761Cup == null || (str9 = c2249761Cup.LIZIZ) == null || StringsKt__StringsKt.isBlank(str9) || ((numLIZIZ = C2249771Cuq.LIZIZ(c2249761Cup, c2249791Cus)) != null && (numLIZIZ.intValue() & 2) == 2)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("default title ");
                if (c2249761Cup != null) {
                    str6 = c2249761Cup.LIZIZ;
                } else {
                    str6 = null;
                }
                sb3.append(str6);
                IMLog.i(StringBuilderCache.release(sb3));
                DmtTextView dmtTextView = this.titleView;
                if (dmtTextView != null) {
                    dmtTextView.setText(C0FEA.LIZ(R.string.__res_0x7f114d08));
                }
            } else {
                DmtTextView dmtTextView2 = this.titleView;
                if (dmtTextView2 != null) {
                    if (c2249761Cup != null && (str10 = c2249761Cup.LIZIZ) != null) {
                        string2 = StringsKt__StringsKt.trim((CharSequence) str10).toString();
                    } else {
                        string2 = null;
                    }
                    dmtTextView2.setText(string2);
                }
            }
            if (c2249761Cup != null) {
                str7 = c2249761Cup.LJI;
            } else {
                str7 = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(str7)) {
                DmtTextView dmtTextView3 = this.descView;
                if (dmtTextView3 != null) {
                    if (c2249761Cup != null) {
                        text3 = c2249761Cup.LJI;
                    }
                    dmtTextView3.setText(text3);
                }
                DmtTextView dmtTextView4 = this.descView;
                if (dmtTextView4 != null) {
                    C1707880uR5.LJFF(dmtTextView4);
                }
            } else {
                TextContent textContent = this.content;
                if ((textContent instanceof TextContent) && textContent != null) {
                    text2 = textContent.getText();
                } else {
                    text2 = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text2)) {
                    DmtTextView dmtTextView5 = this.descView;
                    if (dmtTextView5 != null) {
                        TextContent textContent2 = this.content;
                        if ((textContent2 instanceof TextContent) && textContent2 != null) {
                            text3 = textContent2.getText();
                        }
                        dmtTextView5.setText(text3);
                    }
                    DmtTextView dmtTextView6 = this.descView;
                    if (dmtTextView6 != null) {
                        C1707880uR5.LJFF(dmtTextView6);
                    }
                } else {
                    if (c2249761Cup != null) {
                        str8 = c2249761Cup.LIZJ;
                    } else {
                        str8 = null;
                    }
                    if (IMExtensionsKt.isNonNullOrEmpty(str8)) {
                        DmtTextView dmtTextView7 = this.descView;
                        if (dmtTextView7 != null) {
                            if (c2249761Cup != null) {
                                text3 = c2249761Cup.LIZJ;
                            }
                            dmtTextView7.setText(text3);
                        }
                        DmtTextView dmtTextView8 = this.descView;
                        if (dmtTextView8 != null) {
                            C1707880uR5.LJFF(dmtTextView8);
                        }
                    } else {
                        DmtTextView dmtTextView9 = this.descView;
                        if (dmtTextView9 != null) {
                            C1707880uR5.LIZLLL(dmtTextView9);
                        }
                    }
                }
            }
        } else {
            if (c2249761Cup == null || (str4 = c2249761Cup.LIZ) == null || StringsKt__StringsKt.isBlank(str4) || (c2249791Cus != null && c2249791Cus.LJ())) {
                StringBuilder sb4 = new StringBuilder("cover is valid = ");
                if (c2249791Cus != null && (numLIZ = c2249791Cus.LIZ()) != null && numLIZ.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                sb4.append(z);
                sb4.append(" then url is null");
                loadDefaultIcon(sb4.toString());
            } else {
                checkPicValidAndSet(c2249761Cup);
            }
            if (c2249761Cup == null || (str2 = c2249761Cup.LIZIZ) == null || StringsKt__StringsKt.isBlank(str2) || (c2249791Cus != null && c2249791Cus.LJFF())) {
                DmtTextView dmtTextView10 = this.titleView;
                if (dmtTextView10 != null) {
                    dmtTextView10.setText(C0FEA.LIZ(R.string.__res_0x7f114d08));
                }
            } else {
                DmtTextView dmtTextView11 = this.titleView;
                if (dmtTextView11 != null) {
                    if (c2249761Cup != null && (str3 = c2249761Cup.LIZIZ) != null) {
                        string = StringsKt__StringsKt.trim((CharSequence) str3).toString();
                    } else {
                        string = null;
                    }
                    dmtTextView11.setText(string);
                }
            }
            TextContent textContent3 = this.content;
            if ((textContent3 instanceof TextContent) && textContent3 != null) {
                text = textContent3.getText();
            } else {
                text = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(text)) {
                DmtTextView dmtTextView12 = this.descView;
                if (dmtTextView12 != null) {
                    TextContent textContent4 = this.content;
                    if ((textContent4 instanceof TextContent) && textContent4 != null) {
                        text3 = textContent4.getText();
                    }
                    dmtTextView12.setText(text3);
                }
                DmtTextView dmtTextView13 = this.descView;
                if (dmtTextView13 != null) {
                    C1707880uR5.LJFF(dmtTextView13);
                }
            } else {
                if (c2249761Cup != null) {
                    str = c2249761Cup.LIZJ;
                } else {
                    str = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(str)) {
                    DmtTextView dmtTextView14 = this.descView;
                    if (dmtTextView14 != null) {
                        if (c2249761Cup != null) {
                            text3 = c2249761Cup.LIZJ;
                        }
                        dmtTextView14.setText(text3);
                    }
                    DmtTextView dmtTextView15 = this.descView;
                    if (dmtTextView15 != null) {
                        C1707880uR5.LJFF(dmtTextView15);
                    }
                } else {
                    DmtTextView dmtTextView16 = this.descView;
                    if (dmtTextView16 != null) {
                        C1707880uR5.LIZLLL(dmtTextView16);
                    }
                }
            }
        }
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZ = C1743720vMt.LIZ(0, context, false);
        Context context2 = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iLJI = iLIZ - ZoomUtils.LJI(context2, 104);
        if (iLJI > 0) {
            adjustDescView(Integer.valueOf(estimateCount(this.titleView, iLJI)));
        }
        DmtTextView dmtTextView17 = this.titleView;
        if (dmtTextView17 != null) {
            TimonTransmit.android_view_View_post(dmtTextView17, new Runnable() { // from class: X.1Cuo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    TextWebLinkCardCellUI textWebLinkCardCellUI = this.a;
                    DmtTextView dmtTextView18 = textWebLinkCardCellUI.titleView;
                    if (dmtTextView18 != null) {
                        numValueOf = Integer.valueOf(dmtTextView18.getLineCount());
                    } else {
                        numValueOf = null;
                    }
                    textWebLinkCardCellUI.adjustDescView(numValueOf);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((TextWebLinkCardState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(TextWebLinkCardState state, int i, List<? extends Object> payloads) {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C573740MVl c573740MVl = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C573740MVl) {
            c573740MVl = (C573740MVl) obj;
        }
        this.itemData = c573740MVl;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        updateContentBg(getCurrentMessage());
        updateUrlTypeForMob("url_card");
        Message currentMessage = getCurrentMessage();
        C2249791Cus c2249791CusLJI = C2249771Cuq.LJI(currentMessage);
        C2249761Cup c2249761CupLJII = C2249771Cuq.LJII(currentMessage);
        setOnClickListener(currentMessage, c2249761CupLJII);
        if (C2249771Cuq.LIZJ(c2249791CusLJI, c2249761CupLJII, currentMessage)) {
            resetUIData();
            if (ImUrlParseToVideoExp.LIZ()) {
                if (!this.parseRequestCtrMap.containsKey(Long.valueOf(currentMessage.getMsgId()))) {
                    this.parseRequestCtrMap.put(Long.valueOf(currentMessage.getMsgId()), Boolean.TRUE);
                    requestWebLinkCardInfo(c2249791CusLJI, currentMessage);
                    return;
                }
                return;
            }
            requestWebLinkCardInfo(c2249791CusLJI, currentMessage);
            return;
        }
        updateCardView(c2249791CusLJI, c2249761CupLJII, currentMessage);
    }

    public final void updateCardView(C2249791Cus c2249791Cus, C2249761Cup c2249761Cup, Message message) {
        Long lValueOf;
        ListLogicApi listLogicApi;
        String uuid;
        Integer numValueOf;
        String str;
        if (C2249771Cuq.LJFF(message)) {
            if (C2249771Cuq.LIZLLL(message, c2249761Cup)) {
                Integer numLIZIZ = C2249771Cuq.LIZIZ(c2249761Cup, c2249791Cus);
                boolean z = true;
                if (numLIZIZ != null && (numLIZIZ.intValue() & 8) == 8) {
                    IMLog.i("downGradeToVideo due to video conver banned");
                    updateUrlTypeForMob("url_card");
                    TextWebLinkViewManager textWebLinkViewManager = this.textWebLinkViewManager;
                    if (textWebLinkViewManager != null) {
                        textWebLinkViewManager.LIZIZ();
                    }
                    bindCard(c2249761Cup, c2249791Cus);
                    return;
                }
                SessionInfo mSessionInfo = getMSessionInfo();
                if (mSessionInfo == null || message.getMsgId() != mSessionInfo.getLastMessageId()) {
                    z = false;
                }
                Map<String, String> localExt = message.getLocalExt();
                if (localExt != null) {
                    if (c2249761Cup != null) {
                        str = c2249761Cup.LJII;
                    } else {
                        str = null;
                    }
                    localExt.put("msg_text_web_video_link_aweme_id", str);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isLastMsg ");
                sb.append(z);
                sb.append(" ses last ");
                SessionInfo mSessionInfo2 = getMSessionInfo();
                if (mSessionInfo2 != null) {
                    lValueOf = Long.valueOf(mSessionInfo2.getLastMessageId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(" cur id ");
                sb.append(message.getMsgId());
                IMLog.LIZJ(StringBuilderCache.release(sb));
                TextWebLinkViewManager textWebLinkViewManager2 = this.textWebLinkViewManager;
                if (textWebLinkViewManager2 != null) {
                    textWebLinkViewManager2.LIZ(c2249761Cup, message);
                }
                if (((C20304214Qb) ImUrlParseToVideoSetting.LIZIZ.getValue()).LIZ() && (listLogicApi = getListLogicApi()) != null) {
                    Message value = listLogicApi.getLastMessageLiveData().getValue();
                    if (value != null) {
                        uuid = value.getUuid();
                    } else {
                        uuid = null;
                    }
                    if (Intrinsics.areEqual(uuid, message.getUuid())) {
                        ListApi listApi = getListApi();
                        if (listApi != null) {
                            numValueOf = Integer.valueOf(listApi.findLastVisibleItemPositionInScreen());
                        } else {
                            numValueOf = null;
                        }
                        int iSwitchPositionInAdapter = listLogicApi.switchPositionInAdapter(listLogicApi.getMessagePositionInAdapter(message));
                        if (numValueOf != null && iSwitchPositionInAdapter == numValueOf.intValue() && this.needScrollToBottom) {
                            this.needScrollToBottom = false;
                            listLogicApi.scrollToBottom("card_to_video", true, null, -1);
                        }
                    }
                }
                updateUrlTypeForMob("url_video");
                return;
            }
            IMLog.i("downGradeToVideo due to video invisiable");
            updateUrlTypeForMob("url_card");
            TextWebLinkViewManager textWebLinkViewManager3 = this.textWebLinkViewManager;
            if (textWebLinkViewManager3 != null) {
                textWebLinkViewManager3.LIZIZ();
            }
            bindCard(c2249761Cup, c2249791Cus);
            return;
        }
        bindCard(c2249761Cup, c2249791Cus);
    }
}
