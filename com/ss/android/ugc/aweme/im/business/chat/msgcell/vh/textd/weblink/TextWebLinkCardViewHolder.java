package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink;

import X.AbstractC542220L8f;
import X.C0FEA;
import X.C0IF4;
import X.C0MYS;
import X.C1707880uR5;
import X.C1732790v5G;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1743720vMt;
import X.C1892540zEv;
import X.C20201213uJ;
import X.C20304214Qb;
import X.C2121808Cv;
import X.C2121908Cw;
import X.C2249761Cup;
import X.C2249771Cuq;
import X.C2249791Cus;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C571770MNw;
import X.C573740MVl;
import X.C575070MaE;
import X.InterfaceC1214770hbk;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import Y.AActionS419S0200000_44;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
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
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiKt;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.WebLinkCardInfoResponse;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlVisualGetAddConversationId;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AwemeFilter;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS29S2300000_48;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class TextWebLinkCardViewHolder extends BasicViewHolder<C573740MVl> {
    public static final Lazy<Long> Y4 = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(356));
    public boolean M4;
    public RemoteImageView N4;
    public RemoteImageView O4;
    public DmtTextView P4;
    public DmtTextView Q4;
    public DmtTextView R4;
    public View S4;
    public TextWebLinkViewManager T4;
    public final String U4;
    public final Lazy V4;
    public final Lazy W4;
    public final HashMap<Long, Boolean> X4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return ImUrlParseToVideoSetting.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
        this.M4 = false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C571770MNw O3() {
        return new C571770MNw(R.id.content, false, false, 6);
    }

    public static float q4() {
        if (ABIMExperienceOptPart1.LJFF()) {
            return ABIMExperienceOptPart1.LJIIL();
        }
        return C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        Drawable drawable;
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.T4 = new TextWebLinkViewManager(itemView);
        this.N4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.O4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ft4);
        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.Q4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
        this.R4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vj3);
        this.S4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5w);
        DmtTextView dmtTextView = this.P4;
        if (dmtTextView != null) {
            dmtTextView.setMaxLines(2);
        }
        DmtTextView dmtTextView2 = this.Q4;
        if (dmtTextView2 != null) {
            dmtTextView2.setMaxLines(1);
        }
        RemoteImageView remoteImageView = this.N4;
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
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(q4(), 0.0f, 0.0f, q4()));
            }
            remoteImageView.setHierarchy(hierarchy);
        }
        DmtTextView dmtTextView3 = this.Q4;
        if (dmtTextView3 != null) {
            C1707880uR5.LIZJ(dmtTextView3);
        }
    }

    public final void w4(String type) {
        Message messageZ2;
        Map<String, String> localExt;
        Intrinsics.checkNotNullParameter(type, "type");
        if (ImUrlParseToVideoSetting.LIZ() && (messageZ2 = Z2()) != null && (localExt = messageZ2.getLocalExt()) != null) {
            localExt.put("url_type", type);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextWebLinkCardViewHolder(View itemView) {
        String str;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (this.g2) {
            str = "IMChatBgSend";
        } else {
            str = "IMChatBgRecv";
        }
        this.U4 = str;
        this.V4 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 549));
        this.W4 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 548));
        this.X4 = new HashMap<>();
    }

    public final void s4(String str) {
        RemoteImageView remoteImageView = this.N4;
        if (remoteImageView != null) {
            remoteImageView.setActualImageResource(R.color.__res_0x7f06002d);
        }
        RemoteImageView remoteImageView2 = this.O4;
        if (remoteImageView2 != null) {
            Drawable drawable = ContextCompat.getDrawable(remoteImageView2.getContext(), R.drawable.__res_0x7f082d69);
            if (drawable != null) {
                DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(remoteImageView2.getContext(), R.color.__res_0x7f060187));
                remoteImageView2.setImageDrawable(drawable);
            }
            C1707880uR5.LJFF(remoteImageView2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        if (c0mysLIZ != null) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.P4;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
            }
            DmtTextView dmtTextView2 = this.Q4;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
            }
            DmtTextView dmtTextView3 = this.R4;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIILIIL));
            }
            View view = this.S4;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c0mysLIZ.LJIILJJIL));
            }
        }
    }

    public final void p4(final C2249761Cup c2249761Cup) {
        final String str;
        File fileLJII;
        Context context = null;
        if (c2249761Cup != null && (str = c2249761Cup.LIZ) != null && !StringsKt__StringsKt.isBlank(str)) {
            RemoteImageView remoteImageView = this.N4;
            if (remoteImageView != null) {
                remoteImageView.setTag(str);
            }
            InterfaceC1214770hbk interfaceC1214770hbkLIZ = Lighten.LIZ();
            if (interfaceC1214770hbkLIZ != null && (fileLJII = interfaceC1214770hbkLIZ.LJII(Uri.parse(str))) != null && fileLJII.exists()) {
                r4(fileLJII);
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(str);
            RemoteImageView remoteImageView2 = this.N4;
            if (remoteImageView2 != null) {
                context = remoteImageView2.getContext();
            }
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.with(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_callerId(lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load, this.U4);
            lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.download(new AbstractC542220L8f() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder$checkPicValidAndSet$1
                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onFailed(Throwable th) {
                    this.LIZ.s4("checkPicValidAndSet download pic error");
                    if (th != null) {
                        C559630LqQ.LJI(th, false, false, 14);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCompleted(File file) {
                    if (file != null && file.exists()) {
                        ThreadExtensionKt.LIZ(new ALambdaS29S2300000_48(C0IF4.LIZJ(file), c2249761Cup, str, this.LIZ, file, 2));
                    } else {
                        this.LIZ.s4("checkPicValidAndSet file not exists");
                    }
                }
            });
            return;
        }
        s4("checkPicValidAndSet url is null ");
    }

    public final void r4(File file) {
        GenericDraweeHierarchy hierarchy;
        C1740710vI2.LIZJ().getResources();
        C555440Ljf c555440Ljf = new C555440Ljf(this.N4);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.LJFF = new C1892540zEv(q4(), 0.0f, 0.0f, q4());
        c555440Ljf.LIZ.LJJ = builderNewBuilder.build();
        String string = Uri.fromFile(file).toString();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LIZLLL = string;
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
        frescoLoadParams.LJJIJIIJIL = scaleType;
        frescoLoadParams.LJJII = true;
        c555440Ljf.LIZ("cause_TextWebLinkCardViewHolder");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        RemoteImageView remoteImageView = this.N4;
        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(R.color.__res_0x7f06002d, scaleType);
        }
        RemoteImageView remoteImageView2 = this.O4;
        if (remoteImageView2 != null) {
            C1707880uR5.LIZLLL(remoteImageView2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MZU
            public final boolean LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return this.LJIIIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                TextContent textContent;
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
                if (baseContent instanceof TextContent) {
                    textContent = (TextContent) baseContent;
                } else {
                    textContent = null;
                }
                boolean z2 = true;
                if (textContent != null && textContent.isDefault() && C1736770vBg.LJIIJJI(message)) {
                    z2 = false;
                }
                this.LJIIIZ = z2;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(message, baseContent, this, context) { // from class: X.0Mb8
            public final /* synthetic */ BaseContent LJIIIZ;
            public final /* synthetic */ TextWebLinkCardViewHolder LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                TextContent textContent;
                Intrinsics.checkNotNullParameter(v, "v");
                TextWebLinkCardViewHolder textWebLinkCardViewHolder = this.LJIIJ;
                BaseContent baseContent2 = this.LJIIIZ;
                textWebLinkCardViewHolder.getClass();
                String text = null;
                if ((baseContent2 instanceof TextContent) && (textContent = (TextContent) baseContent2) != null) {
                    text = textContent.getText();
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text)) {
                    Intrinsics.checkNotNull(text);
                    C205157159k.LIZ(text);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                Context context2;
                TextContent textContent;
                Intrinsics.checkNotNullParameter(v, "v");
                DmtTextView dmtTextView = this.LJIIJ.P4;
                String text = null;
                if (dmtTextView != null) {
                    context2 = dmtTextView.getContext();
                } else {
                    context2 = null;
                }
                TextWebLinkCardViewHolder textWebLinkCardViewHolder = this.LJIIJ;
                BaseContent baseContent2 = this.LJIIIZ;
                textWebLinkCardViewHolder.getClass();
                if ((baseContent2 instanceof TextContent) && (textContent = (TextContent) baseContent2) != null) {
                    text = textContent.getText();
                }
                Options.copyToClipboard(context2, text, "bpea-im_text_message_long_click_copy");
            }

            {
                this.LJIIIZ = baseContent;
                this.LJIIJ = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void u4(C2249761Cup c2249761Cup, Message message) {
        if (c2249761Cup != null && message != null) {
            try {
                message.addLocalExt("web_link_card_content_1", GsonUtil.LJIIJJI(c2249761Cup));
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.tex7.web21.tex54", "sawecaritlocext1", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
    }

    public final void t4(C2249791Cus c2249791Cus, Message message) {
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
        webLinkCardInfo.subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS419S0200000_44(message, this, 1)).subscribe(new AConsumerS121S0100000_34(new ALambdaS270S0300000_48(message, this, c2249791Cus, 7), 60), new AConsumerS121S0100000_34(new ALambdaS270S0300000_48(this, c2249791Cus, message, 8), 60));
    }

    public final void o4(C2249761Cup c2249761Cup, C2249791Cus c2249791Cus) {
        boolean z;
        Integer numLIZ;
        String text;
        String str;
        TextContent textContent;
        TextContent textContent2;
        String str2;
        String string;
        String str3;
        String str4;
        int lineCount;
        CharSequence text2;
        String str5;
        boolean z2;
        Integer numLIZ2;
        String str6;
        String str7;
        String text3;
        String str8;
        TextContent textContent3;
        TextContent textContent4;
        String str9;
        Integer numLIZIZ;
        String string2;
        String str10;
        String str11;
        Integer numLIZIZ2;
        w4("url_card");
        String text4 = null;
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
                s4(sb2.toString());
            } else {
                p4(c2249761Cup);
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
                DmtTextView dmtTextView = this.P4;
                if (dmtTextView != null) {
                    dmtTextView.setText(C0FEA.LIZ(R.string.__res_0x7f114d08));
                }
            } else {
                DmtTextView dmtTextView2 = this.P4;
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
                DmtTextView dmtTextView3 = this.Q4;
                if (dmtTextView3 != null) {
                    if (c2249761Cup != null) {
                        text4 = c2249761Cup.LJI;
                    }
                    dmtTextView3.setText(text4);
                }
                DmtTextView dmtTextView4 = this.Q4;
                if (dmtTextView4 != null) {
                    C1707880uR5.LJFF(dmtTextView4);
                }
            } else {
                BaseContent baseContent = this.C1;
                if ((baseContent instanceof TextContent) && (textContent4 = (TextContent) baseContent) != null) {
                    text3 = textContent4.getText();
                } else {
                    text3 = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(text3)) {
                    DmtTextView dmtTextView5 = this.Q4;
                    if (dmtTextView5 != null) {
                        BaseContent baseContent2 = this.C1;
                        if ((baseContent2 instanceof TextContent) && (textContent3 = (TextContent) baseContent2) != null) {
                            text4 = textContent3.getText();
                        }
                        dmtTextView5.setText(text4);
                    }
                    DmtTextView dmtTextView6 = this.Q4;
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
                        DmtTextView dmtTextView7 = this.Q4;
                        if (dmtTextView7 != null) {
                            if (c2249761Cup != null) {
                                text4 = c2249761Cup.LIZJ;
                            }
                            dmtTextView7.setText(text4);
                        }
                        DmtTextView dmtTextView8 = this.Q4;
                        if (dmtTextView8 != null) {
                            C1707880uR5.LJFF(dmtTextView8);
                        }
                    } else {
                        DmtTextView dmtTextView9 = this.Q4;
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
                s4(sb4.toString());
            } else {
                p4(c2249761Cup);
            }
            if (c2249761Cup == null || (str2 = c2249761Cup.LIZIZ) == null || StringsKt__StringsKt.isBlank(str2) || (c2249791Cus != null && c2249791Cus.LJFF())) {
                DmtTextView dmtTextView10 = this.P4;
                if (dmtTextView10 != null) {
                    dmtTextView10.setText(C0FEA.LIZ(R.string.__res_0x7f114d08));
                }
            } else {
                DmtTextView dmtTextView11 = this.P4;
                if (dmtTextView11 != null) {
                    if (c2249761Cup != null && (str3 = c2249761Cup.LIZIZ) != null) {
                        string = StringsKt__StringsKt.trim((CharSequence) str3).toString();
                    } else {
                        string = null;
                    }
                    dmtTextView11.setText(string);
                }
            }
            BaseContent baseContent3 = this.C1;
            if ((baseContent3 instanceof TextContent) && (textContent2 = (TextContent) baseContent3) != null) {
                text = textContent2.getText();
            } else {
                text = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(text)) {
                DmtTextView dmtTextView12 = this.Q4;
                if (dmtTextView12 != null) {
                    BaseContent baseContent4 = this.C1;
                    if ((baseContent4 instanceof TextContent) && (textContent = (TextContent) baseContent4) != null) {
                        text4 = textContent.getText();
                    }
                    dmtTextView12.setText(text4);
                }
                DmtTextView dmtTextView13 = this.Q4;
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
                    DmtTextView dmtTextView14 = this.Q4;
                    if (dmtTextView14 != null) {
                        if (c2249761Cup != null) {
                            text4 = c2249761Cup.LIZJ;
                        }
                        dmtTextView14.setText(text4);
                    }
                    DmtTextView dmtTextView15 = this.Q4;
                    if (dmtTextView15 != null) {
                        C1707880uR5.LJFF(dmtTextView15);
                    }
                } else {
                    DmtTextView dmtTextView16 = this.Q4;
                    if (dmtTextView16 != null) {
                        C1707880uR5.LIZLLL(dmtTextView16);
                    }
                }
            }
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZ = C1743720vMt.LIZ(0, context, false);
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iLJI = iLIZ - ZoomUtils.LJI(context2, 104);
        if (iLJI > 0) {
            DmtTextView dmtTextView17 = this.P4;
            float f = iLJI;
            if (dmtTextView17 != null && (text2 = dmtTextView17.getText()) != null) {
                lineCount = new StaticLayout(text2, dmtTextView17.getPaint(), (int) f, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount();
            } else {
                lineCount = 1;
            }
            Integer numValueOf = Integer.valueOf(lineCount);
            if (numValueOf != null && numValueOf.intValue() >= 2) {
                DmtTextView dmtTextView18 = this.Q4;
                if (dmtTextView18 != null && dmtTextView18.getMaxLines() != 1) {
                    dmtTextView18.setMaxLines(1);
                }
            } else {
                DmtTextView dmtTextView19 = this.Q4;
                if (dmtTextView19 != null && dmtTextView19.getMaxLines() != 2) {
                    dmtTextView19.setMaxLines(2);
                }
            }
        }
        DmtTextView dmtTextView20 = this.P4;
        if (dmtTextView20 != null) {
            TimonTransmit.android_view_View_post(dmtTextView20, new Runnable() { // from class: X.0Mb9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf2;
                    TextWebLinkCardViewHolder textWebLinkCardViewHolder = this.a;
                    DmtTextView dmtTextView21 = textWebLinkCardViewHolder.P4;
                    if (dmtTextView21 != null) {
                        numValueOf2 = Integer.valueOf(dmtTextView21.getLineCount());
                    } else {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null && numValueOf2.intValue() >= 2) {
                        DmtTextView dmtTextView22 = textWebLinkCardViewHolder.Q4;
                        if (dmtTextView22 != null && dmtTextView22.getMaxLines() != 1) {
                            dmtTextView22.setMaxLines(1);
                            return;
                        }
                        return;
                    }
                    DmtTextView dmtTextView23 = textWebLinkCardViewHolder.Q4;
                    if (dmtTextView23 == null || dmtTextView23.getMaxLines() == 2) {
                        return;
                    }
                    dmtTextView23.setMaxLines(2);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        String text;
        TextContent textContent;
        TextContent textContent2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        w4("url_card");
        final Message msg = item.LIZ;
        C2249791Cus c2249791CusLJI = C2249771Cuq.LJI(msg);
        final C2249761Cup c2249761CupLJII = C2249771Cuq.LJII(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder$setOnClickListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, TextWebLinkCardViewHolder$setOnClickListener$1.class.getName());
                        LIZ(this, view);
                    }
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder$setOnClickListener$1$3", f = "TextWebLinkCardViewHolder.kt", i = {0}, l = {228}, m = "invokeSuspend", n = {"aidToMsg"}, s = {"L$0"})
                /* renamed from: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder$setOnClickListener$1$3, reason: invalid class name */
                public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ Message $msg;
                    public final /* synthetic */ C2249761Cup $webLinkCardContent;
                    public Object L$0;
                    public int label;
                    public final /* synthetic */ TextWebLinkCardViewHolder this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(Message message, TextWebLinkCardViewHolder textWebLinkCardViewHolder, C2249761Cup c2249761Cup, Continuation<? super AnonymousClass3> continuation) {
                        super(2, continuation);
                        this.$msg = message;
                        this.this$0 = textWebLinkCardViewHolder;
                        this.$webLinkCardContent = c2249761Cup;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass3(this.$msg, this.this$0, this.$webLinkCardContent, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        String str;
                        List listListOf;
                        ArrayList<C2121908Cw> arrayListLIZIZ;
                        Object next;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                listListOf = (List) this.L$0;
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            Map<String, String> localExt = this.$msg.getLocalExt();
                            if (localExt != null) {
                                str = localExt.get("msg_text_web_video_link_aweme_id");
                            } else {
                                str = null;
                            }
                            listListOf = CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(str, this.$msg));
                            ArrayList arrayList = new ArrayList();
                            Iterator it = listListOf.iterator();
                            while (it.hasNext()) {
                                Object first = ((Pair) it.next()).getFirst();
                                if (first != null) {
                                    arrayList.add(first);
                                }
                            }
                            List listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listDistinct, 10));
                            Iterator it2 = listDistinct.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(new C20201213uJ((String) it2.next(), 0, 0, 0, null));
                            }
                            TextWebLinkCardViewHolder textWebLinkCardViewHolder = this.this$0;
                            C2249761Cup c2249761Cup = this.$webLinkCardContent;
                            if (c2249761Cup != null) {
                                c2249761Cup.LJIIJJI = System.currentTimeMillis();
                            } else {
                                c2249761Cup = null;
                            }
                            textWebLinkCardViewHolder.u4(c2249761Cup, this.$msg);
                            ChatRoomApiKt.LIZ.getClass();
                            ChatRoomApiKt chatRoomApiKtLIZ = ChatRoomApiKt.Companion.LIZ();
                            String strLJIIJJI = GsonUtil.LJIIJJI(arrayList2);
                            this.L$0 = listListOf;
                            this.label = 1;
                            obj = chatRoomApiKtLIZ.requestVideoSafetyCheck(strLJIIJJI, "link_video_chat_polling", this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        C2121808Cv c2121808Cv = (C2121808Cv) obj;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TextWebLinkCardViewHolder yyyyyyyyy req auth video ");
                        sb.append(c2121808Cv.LIZ());
                        IMLog.LIZ(StringBuilderCache.release(sb));
                        ArrayList<C2121908Cw> arrayListLIZIZ2 = c2121808Cv.LIZIZ();
                        if (arrayListLIZIZ2 != null) {
                            Message message = this.$msg;
                            Iterator<C2121908Cw> it3 = arrayListLIZIZ2.iterator();
                            while (it3.hasNext()) {
                                C2121908Cw next2 = it3.next();
                                Iterator it4 = listListOf.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        next = it4.next();
                                        if (Intrinsics.areEqual(((Pair) next).getFirst(), next2.LIZ())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                Pair pair = (Pair) next;
                                if (pair != null) {
                                    if (next2.LIZIZ() != 0) {
                                        AwemeFilter awemeFilter = new AwemeFilter((String) pair.getFirst(), 8);
                                        C1732790v5G.LIZ.getClass();
                                        C1732790v5G.LJIIJ(message, awemeFilter, null, "link_video_req");
                                    } else {
                                        C1732790v5G.LIZ.getClass();
                                        C1732790v5G.LJIIJ(message, null, null, "link_video_req");
                                    }
                                }
                            }
                        }
                        if (c2121808Cv.LIZJ() == 0 && (arrayListLIZIZ = c2121808Cv.LIZIZ()) != null && arrayListLIZIZ.size() == 0) {
                            C1732790v5G c1732790v5G = C1732790v5G.LIZ;
                            Message message2 = this.$msg;
                            c1732790v5G.getClass();
                            C1732790v5G.LJIIJ(message2, null, null, "link_video_req");
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:56:0x015a  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder$setOnClickListener$1 r19, android.view.View r20) {
                    /*
                        Method dump skipped, instructions count: 473
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder$setOnClickListener$1.LIZ(com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder$setOnClickListener$1, android.view.View):void");
                }
            });
        }
        ContentViewContainer contentViewContainer2 = this.x;
        if (contentViewContainer2 != null) {
            this.V1.LJIIL(contentViewContainer2);
        }
        n4(msg);
        if (C2249771Cuq.LIZJ(c2249791CusLJI, c2249761CupLJII, msg)) {
            s4("on requestWebLink");
            DmtTextView dmtTextView = this.P4;
            if (dmtTextView != null) {
                dmtTextView.setText(C0FEA.LIZ(R.string.__res_0x7f114d08));
            }
            BaseContent baseContent = this.C1;
            String text2 = null;
            if ((baseContent instanceof TextContent) && (textContent2 = (TextContent) baseContent) != null) {
                text = textContent2.getText();
            } else {
                text = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(text)) {
                DmtTextView dmtTextView2 = this.Q4;
                if (dmtTextView2 != null) {
                    BaseContent baseContent2 = this.C1;
                    if ((baseContent2 instanceof TextContent) && (textContent = (TextContent) baseContent2) != null) {
                        text2 = textContent.getText();
                    }
                    dmtTextView2.setText(text2);
                }
                DmtTextView dmtTextView3 = this.Q4;
                if (dmtTextView3 != null) {
                    dmtTextView3.setMaxLines(2);
                }
                DmtTextView dmtTextView4 = this.Q4;
                if (dmtTextView4 != null) {
                    C1707880uR5.LJFF(dmtTextView4);
                }
            } else {
                DmtTextView dmtTextView5 = this.Q4;
                if (dmtTextView5 != null) {
                    C1707880uR5.LIZLLL(dmtTextView5);
                }
            }
            if (ImUrlParseToVideoExp.LIZ()) {
                if (!this.X4.containsKey(Long.valueOf(msg.getMsgId()))) {
                    this.X4.put(Long.valueOf(msg.getMsgId()), Boolean.TRUE);
                    t4(c2249791CusLJI, msg);
                    return;
                }
                return;
            }
            t4(c2249791CusLJI, msg);
            return;
        }
        v4(c2249791CusLJI, c2249761CupLJII, msg);
    }

    public final void v4(C2249791Cus c2249791Cus, C2249761Cup c2249761Cup, Message message) {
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
                    w4("url_card");
                    TextWebLinkViewManager textWebLinkViewManager = this.T4;
                    if (textWebLinkViewManager != null) {
                        textWebLinkViewManager.LIZIZ();
                    }
                    o4(c2249761Cup, c2249791Cus);
                    return;
                }
                SessionInfo sessionInfo = this.n4;
                if (sessionInfo == null || message.getMsgId() != sessionInfo.getLastMessageId()) {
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
                SessionInfo sessionInfo2 = this.n4;
                if (sessionInfo2 != null) {
                    lValueOf = Long.valueOf(sessionInfo2.getLastMessageId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(" cur id ");
                sb.append(message.getMsgId());
                IMLog.LIZJ(StringBuilderCache.release(sb));
                TextWebLinkViewManager textWebLinkViewManager2 = this.T4;
                if (textWebLinkViewManager2 != null) {
                    textWebLinkViewManager2.LIZ(c2249761Cup, message);
                }
                if (((C20304214Qb) ImUrlParseToVideoSetting.LIZIZ.getValue()).LIZ() && (listLogicApi = (ListLogicApi) this.V4.getValue()) != null) {
                    Message value = listLogicApi.getLastMessageLiveData().getValue();
                    if (value != null) {
                        uuid = value.getUuid();
                    } else {
                        uuid = null;
                    }
                    if (Intrinsics.areEqual(uuid, message.getUuid())) {
                        ListApi listApi = (ListApi) this.W4.getValue();
                        if (listApi != null) {
                            numValueOf = Integer.valueOf(listApi.findLastVisibleItemPositionInScreen());
                        } else {
                            numValueOf = null;
                        }
                        int iSwitchPositionInAdapter = listLogicApi.switchPositionInAdapter(listLogicApi.getMessagePositionInAdapter(message));
                        if (numValueOf != null && iSwitchPositionInAdapter == numValueOf.intValue() && this.M4) {
                            this.M4 = false;
                            listLogicApi.scrollToBottom("card_to_video", true, null, -1);
                        }
                    }
                }
                w4("url_video");
                return;
            }
            IMLog.i("downGradeToVideo due to video invisiable");
            w4("url_card");
            TextWebLinkViewManager textWebLinkViewManager3 = this.T4;
            if (textWebLinkViewManager3 != null) {
                textWebLinkViewManager3.LIZIZ();
            }
            o4(c2249761Cup, c2249791Cus);
            return;
        }
        o4(c2249761Cup, c2249791Cus);
    }
}
