package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.changevideo;

import X.AbstractC1714740uc9;
import X.C0FF8;
import X.C0MGX;
import X.C0MS6;
import X.C0MT1;
import X.C0MYI;
import X.C0MZI;
import X.C1435805cv;
import X.C1702090uHk;
import X.C1703080uJL;
import X.C1707880uR5;
import X.C1720520ulT;
import X.C1722340uoP;
import X.C1729600v07;
import X.C1740710vI2;
import X.C1745440vPf;
import X.C1754270vdu;
import X.C1900090zR6;
import X.C2143108La;
import X.C2171008Vt;
import X.C527780Kg9;
import X.C539450Kyy;
import X.C568800MCl;
import X.C573000MSp;
import X.C575070MaE;
import X.InterfaceC1702120uHn;
import X.InterfaceC1702790uIs;
import X.InterfaceC1709500uTh;
import X.InterfaceC2170908Vs;
import X.InterfaceC558320LoJ;
import X.ViewOnAttachStateChangeListenerC579670Mhe;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.StoryVideoReadSendStatusController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.UploadReadSendStatusUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.changevideo.StoryGroupPFPVideoViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMExcMediaShareExp;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.widget.EllipsizeLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import defpackage.v2;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StoryGroupPFPVideoViewHolder extends BasicViewHolder<C573000MSp> {
    public final int M4;
    public final String N4;
    public SmartImageView O4;
    public LinearLayout P4;
    public DmtTextView Q4;
    public ExchangeVideoContent R4;
    public CircleOptions S4;
    public final AbstractC1714740uc9 T4;
    public final AdapterController<Message> U4;
    public boolean V4;
    public FrameLayout W4;
    public View X4;
    public View Y4;
    public DmtTextView Z4;
    public DmtTextView a5;
    public DuxTextView b5;
    public ViewOnAttachStateChangeListenerC579670Mhe c5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean p3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C1702090uHk O2() {
        return new C0MT1();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return !C539450Kyy.LIZJ(Z2());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
        ViewOnAttachStateChangeListenerC579670Mhe viewOnAttachStateChangeListenerC579670Mhe = this.c5;
        if (viewOnAttachStateChangeListenerC579670Mhe != null) {
            viewOnAttachStateChangeListenerC579670Mhe.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean K2() {
        if (super.K2() && !C1729600v07.LJJIIZI(Z2(), this.C1)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r3() {
        C0MT1 c0mt1;
        if (j3() == null) {
            C1702090uHk c1702090uHkL3 = l3();
            ViewOnAttachStateChangeListenerC579670Mhe viewOnAttachStateChangeListenerC579670MheLJI = null;
            if ((c1702090uHkL3 instanceof C0MT1) && (c0mt1 = (C0MT1) c1702090uHkL3) != null) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                viewOnAttachStateChangeListenerC579670MheLJI = C0MT1.LJI(c0mt1, itemView);
            }
            this.c5 = viewOnAttachStateChangeListenerC579670MheLJI;
            if (viewOnAttachStateChangeListenerC579670MheLJI != null) {
                viewOnAttachStateChangeListenerC579670MheLJI.g = l3();
                return;
            }
            return;
        }
        InterfaceC1702120uHn interfaceC1702120uHnJ3 = j3();
        if (interfaceC1702120uHnJ3 == null) {
            return;
        }
        interfaceC1702120uHnJ3.LIZJ(this, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void x2() {
        boolean z;
        String strLJIIJJI;
        super.x2();
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        C527780Kg9 c527780Kg9LJ = GroupPFPHelper.LJ(Z2());
        boolean zLJIIIZ = GroupPFPHelper.LJIIIZ(this.R4);
        if (c527780Kg9LJ != null && c527780Kg9LJ.LIZIZ() == C568800MCl.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        if (zLJIIIZ) {
            String strLJIIJJI2 = CommonExtKt.LJIIJJI(R.string.__res_0x7f114636);
            EllipsizeLayout ellipsizeLayout = this.k;
            if (ellipsizeLayout != null) {
                C1707880uR5.LJFF(ellipsizeLayout);
            }
            DuxTextView duxTextView = this.l;
            if (duxTextView != null) {
                duxTextView.setText(strLJIIJJI2);
            }
            m4(this.l, null);
            DuxTextView duxTextView2 = this.f10482m;
            if (duxTextView2 != null) {
                C1707880uR5.LIZLLL(duxTextView2);
                return;
            }
            return;
        }
        if (z) {
            if (Z2().isSelf()) {
                strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f114758);
            } else {
                strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f114bac);
            }
            String strLJIIL = CommonExtKt.LJIIL(R.string.__res_0x7f11462a, strLJIIJJI);
            String strLJIIJJI3 = CommonExtKt.LJIIJJI(R.string.__res_0x7f114636);
            DuxTextView duxTextView3 = this.l;
            if (duxTextView3 != null) {
                duxTextView3.setText(strLJIIL);
            }
            DuxTextView duxTextView4 = this.f10482m;
            if (duxTextView4 != null) {
                duxTextView4.setText(strLJIIJJI3);
            }
            m4(this.l, null);
            m4(this.f10482m, null);
            EllipsizeLayout ellipsizeLayout2 = this.k;
            if (ellipsizeLayout2 != null) {
                C1707880uR5.LJFF(ellipsizeLayout2);
            }
            DuxTextView duxTextView5 = this.f10482m;
            if (duxTextView5 == null) {
                return;
            }
            C1707880uR5.LJFF(duxTextView5);
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        if (c527780Kg9LJ != null) {
            lValueOf = Long.valueOf(c527780Kg9LJ.LIZIZ());
        }
        c0ff8.LIZ.LIZ = String.valueOf(lValueOf);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "changestoryiamge-bindUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS486S0200000_13(this, c527780Kg9LJ, 74));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        Intrinsics.checkNotNullExpressionValue(this.itemView.getContext(), "getContext(...)");
        builderNewBuilder.LIZIZ = ZoomUtils.LJ(r3, 0.5d);
        builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0600f2);
        builderNewBuilder.cornersRadius(C1740710vI2.LIZJ().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070641));
        this.S4 = builderNewBuilder.build();
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d0e);
        View view = null;
        if (frameLayout != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (ZoomUtils.LJIIIZ(context)) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                layoutParams.width = ZoomUtils.LJI(context2, 148);
                ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                layoutParams2.height = ZoomUtils.LJI(context3, 148);
                frameLayout.requestLayout();
            }
        } else {
            frameLayout = null;
        }
        this.W4 = frameLayout;
        this.O4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tc8);
        this.X4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nl__res_0x7f0a5b6a);
        this.P4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._47t_res_0x7f0aca00);
        this.Q4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._470_res_0x7f0aca07);
        this.Z4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.h3g);
        this.a5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.h3f);
        this.b5 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nu6);
        this.Y4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._47__res_0x7f0aca14);
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(this.v);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            view = contentViewContainer.LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("图片,");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(view, StringBuilderCache.release(sb));
        DmtTextView dmtTextView = this.Q4;
        if (dmtTextView != null) {
            dmtTextView.setShadowLayer(8.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8f000000"));
        }
        C1703080uJL c1703080uJL = new C1703080uJL();
        if (this.x != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c1703080uJL.LIZJ(itemView);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        isWallpaperFinalSet();
        View view = this.Y4;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        super.n4(msg);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryGroupPFPVideoViewHolder(View itemView) {
        String str;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
        if (this.g2) {
            str = "GroupPFPVideoSend";
        } else {
            str = "GroupPFPVideoRec";
        }
        this.N4 = str;
        this.T4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        new C1722340uoP((RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view"), itemView, this.a5);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.U4 = (AdapterController) InjectionViewModelKt.LIZIZ(context, "DelegateAdapter");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC1702310uI6
    public final InterfaceC2170908Vs C(Message message, C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new StoryVideoReadSendStatusController(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.C0MT0
    public final C0MYI LLJ(BasicViewHolder<?> vh, C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new UploadReadSendStatusUI(vh, stateContext);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final boolean z = !CommonExtKt.LJJJLL(message);
        final Context context = this.itemView.getContext();
        final boolean z2 = this.u2;
        return new C575070MaE(baseContent, z, context, z2) { // from class: X.0MSO
            public final /* synthetic */ boolean LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return this.LJIIJ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIJ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (this.LJIIIZ.isSelf() && this.LJIIJ) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJI() {
                if (CommonExtKt.LJIILIIL(this.LJIIIZ) && this.LJIIJ) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                if (IMExcMediaShareExp.LIZ() && this.LJIIIZ.isSelf()) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this.LJIIIZ, baseContent, z2);
                this.LJIIJ = z;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final UrlModel o4(Message message, String str) {
        UrlModel displayPoster;
        ExchangeVideoContent exchangeVideoContent = this.R4;
        String localPoster = null;
        if (exchangeVideoContent != null) {
            displayPoster = exchangeVideoContent.getDisplayPoster("medium");
        } else {
            displayPoster = null;
        }
        if (message != null && this.g2) {
            ExchangeVideoContent exchangeVideoContent2 = this.R4;
            if (exchangeVideoContent2 != null) {
                localPoster = exchangeVideoContent2.getLocalPoster();
            }
            List<Attachment> attachments = message.getAttachments();
            if (!CollectionUtils.isEmpty(attachments)) {
                String localPath = attachments.get(0).getLocalPath();
                if (!C1900090zR6.LJIILL(localPath) ? !(TextUtils.isEmpty(localPath) || !BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(localPath))) : FileUtils.exists(localPath)) {
                    localPoster = localPath;
                }
            }
        }
        return C0MGX.LJ(displayPoster, localPoster);
    }

    @Override // X.AbstractC577610MeK
    public final void i2(InterfaceC1702790uIs item, int i, List payloads) {
        AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.i2(item, i, payloads);
        Context context = this.itemView.getContext();
        if (context != null && (absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(context, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom)) != null) {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Boolean boolShowReportWarningIfShould = absSingleServiceCombineLogic.showReportWarningIfShould(context2, Z2(), null);
            if (boolShowReportWarningIfShould != null && boolShowReportWarningIfShould.booleanValue() && !CommonExtKt.LJJJLL(Z2())) {
                Q3();
            }
        }
    }

    public final void p4(UrlModel urlModel, String str, Message message) {
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.O4);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setUrlModel(urlModel);
        frescoLoadParams.setCallerId(this.N4);
        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
        frescoLoadParams.setPostprocessor(C0MS6.LIZ(Z2(), this.V4));
        frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
        C2143108La.LIZ(0.0f, this.O4, false);
        frescoLoadParams.LJJ = this.S4;
        frescoLoadParams.setAutoPlayAnimations(true);
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx splitDataEx, int i, List payloads) {
        ExchangeMediaContent exchangeMediaContent;
        final EncryptUrlModel poster;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        C0MT1 c0mt1;
        GenericDraweeHierarchy hierarchy3;
        GenericDraweeHierarchy hierarchy4;
        final C573000MSp item = (C573000MSp) splitDataEx;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        boolean zLJJJLL = CommonExtKt.LJJJLL(item.LIZ);
        c4(i);
        boolean z = true;
        this.V1.LJIIJ(this.W4);
        FrameLayout frameLayout = this.W4;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS50S0100000_13(this, 155));
        }
        FrameLayout frameLayout2 = this.W4;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(frameLayout2, new View.OnLongClickListener() { // from class: X.051n
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13280051n.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13280051n viewOnLongClickListenerC13280051n, View v) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13280051n.toString());
                            sb.append(',');
                            if (v == null) {
                                simpleName = null;
                            } else {
                                simpleName = v.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sto2.changevideo.StoryGroupPFPVideoViewHolder$setOnClickListener$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_story_changevideo_StoryGroupPFPVideoViewHolder$setOnClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    StoryGroupPFPVideoViewHolder storyGroupPFPVideoViewHolder = viewOnLongClickListenerC13280051n.a;
                    Intrinsics.checkNotNull(v);
                    storyGroupPFPVideoViewHolder.getClass();
                    Intrinsics.checkNotNullParameter(v, "v");
                    Boolean boolValueOf = Boolean.valueOf(storyGroupPFPVideoViewHolder.e4(v));
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        this.R4 = (ExchangeVideoContent) item.LIZIZ;
        int i2 = C0MZI.LIZ;
        T t2 = this.v2;
        if (t2 != 0) {
            exchangeMediaContent = (ExchangeMediaContent) t2.LIZIZ;
        } else {
            exchangeMediaContent = null;
        }
        Pair pairLIZIZ = C0MZI.LIZIZ(exchangeMediaContent);
        C0MZI.LJ(((Number) pairLIZIZ.getFirst()).intValue(), ((Number) pairLIZIZ.getSecond()).intValue(), this.W4);
        GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
        this.V4 = GroupPFPHelper.LJIIIIZZ(Z2());
        LinearLayout linearLayout = this.P4;
        int i3 = 8;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        FrameLayout frameLayout3 = this.W4;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
        }
        DmtTextView dmtTextView = this.Z4;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        DmtTextView dmtTextView2 = this.a5;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        if (this.g2) {
            if (!this.V4) {
                LinearLayout linearLayout2 = this.P4;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                DmtTextView dmtTextView3 = this.Q4;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(this.itemView.getContext().getString(R.string.__res_0x7f113c54));
                }
            }
            DuxTextView duxTextView = this.b5;
            if (duxTextView != null) {
                C1707880uR5.LIZLLL(duxTextView);
            }
        } else if (!this.V4) {
            LinearLayout linearLayout3 = this.P4;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            DmtTextView dmtTextView4 = this.Q4;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(this.itemView.getContext().getString(R.string.__res_0x7f113c53));
            }
            int iLJI = GroupPFPHelper.LJI(Z2());
            if (iLJI >= 2) {
                DuxTextView duxTextView2 = this.b5;
                if (duxTextView2 != null) {
                    duxTextView2.setText(CommonExtKt.LJIIL(R.string.__res_0x7f114629, Integer.valueOf(iLJI)));
                }
                DuxTextView duxTextView3 = this.b5;
                if (duxTextView3 != null) {
                    C1707880uR5.LJFF(duxTextView3);
                }
            } else {
                DuxTextView duxTextView4 = this.b5;
                if (duxTextView4 != null) {
                    C1707880uR5.LIZLLL(duxTextView4);
                }
            }
        } else {
            DuxTextView duxTextView5 = this.b5;
            if (duxTextView5 != null) {
                C1707880uR5.LIZLLL(duxTextView5);
            }
        }
        View view = this.X4;
        if (view != null) {
            if (this.V4) {
                i3 = 0;
            }
            view.setVisibility(i3);
        }
        float f = this.M4;
        RoundingParams roundingParamsFromCornersRadii = RoundingParams.fromCornersRadii(f, f, f, f);
        roundingParamsFromCornersRadii.setBorderWidth(UIUtils.dip2Px(C1740710vI2.LIZJ(), 0.5f));
        roundingParamsFromCornersRadii.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0600f2));
        SmartImageView smartImageView = this.O4;
        if (smartImageView != null && (hierarchy4 = smartImageView.getHierarchy()) != null) {
            hierarchy4.setRoundingParams(roundingParamsFromCornersRadii);
        }
        if (zLJJJLL) {
            boolean zUserFrescoImPrivateCache = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
            boolean zUserFrescoImEncryptCache = C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache();
            Resources resources = C1740710vI2.LIZJ().getResources();
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZIZ(R.drawable.im_bg_story_cover_border_ui_opt);
            }
            SmartImageView smartImageView2 = this.O4;
            if (smartImageView2 != null && (hierarchy3 = smartImageView2.getHierarchy()) != null) {
                hierarchy3.setBackgroundImage(resources.getDrawable(R.color.BGInput));
                hierarchy3.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                hierarchy3.setRoundingParams(RoundingParams.fromCornersRadius(resources.getDimensionPixelSize(R.dimen.__res_0x7f070641)));
            }
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.O4);
            frescoLoadParams.setUsePrivate(zUserFrescoImPrivateCache);
            frescoLoadParams.setUseEncrypt(zUserFrescoImEncryptCache);
            frescoLoadParams.LJ = R.drawable.im_ic_rip_media;
            frescoLoadParams.LJI = (int) resources.getDimension(R.dimen.__res_0x7f070653);
            frescoLoadParams.LJFF = (int) resources.getDimension(R.dimen.__res_0x7f070654);
            frescoLoadParams.setCallerId(this.N4);
            frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
            C2143108La.LIZ(0.0f, this.O4, false);
            frescoLoadParams.LJJ = this.S4;
            frescoLoadParams.setAutoPlayAnimations(true);
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        } else {
            SmartImageView smartImageView3 = this.O4;
            if (smartImageView3 != null && (hierarchy2 = smartImageView3.getHierarchy()) != null) {
                hierarchy2.setOverlayImage(null);
            }
            SmartImageView smartImageView4 = this.O4;
            if (smartImageView4 != null && (hierarchy = smartImageView4.getHierarchy()) != null) {
                hierarchy.setProgressBarImage((Drawable) null);
            }
            ExchangeVideoContent exchangeVideoContent = this.R4;
            if (exchangeVideoContent != null) {
                poster = exchangeVideoContent.getPoster();
            } else {
                poster = null;
            }
            if (poster == null || !poster.hasUrlList("medium")) {
                z = false;
            }
            if (!C0MGX.LJI(item.LIZ, null, false, 6) && !z) {
                if (poster != null) {
                    poster.fetchUrlList("medium", new InterfaceC558320LoJ() { // from class: X.0MSN
                        @Override // X.InterfaceC558320LoJ
                        public final void LIZ(C408980Fu1 result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            StoryGroupPFPVideoViewHolder storyGroupPFPVideoViewHolder = this.LIZ;
                            ExchangeVideoContent exchangeVideoContent2 = storyGroupPFPVideoViewHolder.R4;
                            if (exchangeVideoContent2 != null) {
                                C573000MSp c573000MSp = item;
                                storyGroupPFPVideoViewHolder.p4(storyGroupPFPVideoViewHolder.o4(c573000MSp.LIZ, "medium"), null, c573000MSp.LIZ);
                                c573000MSp.LIZ.updateContent(exchangeVideoContent2);
                                Message message = c573000MSp.LIZ;
                                UpdateMessageParam.LJIIIIZZ.getClass();
                                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJ);
                            }
                        }

                        @Override // X.InterfaceC558320LoJ
                        public final void onFailure(Throwable t3) {
                            Intrinsics.checkNotNullParameter(t3, "t");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Failed fetching url_list! oid = ");
                            sb.append(poster.getOid());
                            sb.append(", size = medium");
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                        }
                    });
                }
            } else {
                UrlModel urlModelO4 = o4(item.LIZ, "medium");
                if (!CollectionUtils.isEmpty(urlModelO4.getUrlList())) {
                    List<String> urlList = urlModelO4.getUrlList();
                    Intrinsics.checkNotNull(urlList);
                    if (Intrinsics.areEqual("error_picture_path", urlList.get(0))) {
                        String str = C1745440vPf.LIZ;
                        String str2 = item.LIZ.getLocalExt().get("origin_video_poster_local_path");
                        if (!TextUtils.isEmpty(str2)) {
                            List<String> urlList2 = urlModelO4.getUrlList();
                            Intrinsics.checkNotNull(urlList2);
                            urlList2.set(0, str2);
                        }
                    }
                }
                p4(urlModelO4, null, item.LIZ);
            }
        }
        if (j3() == null) {
            C1702090uHk c1702090uHkL3 = l3();
            if ((c1702090uHkL3 instanceof C0MT1) && (c0mt1 = (C0MT1) c1702090uHkL3) != null) {
                Message messageZ2 = Z2();
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c0mt1.LJFF(messageZ2, context);
            }
            ViewOnAttachStateChangeListenerC579670Mhe viewOnAttachStateChangeListenerC579670Mhe = this.c5;
            if (viewOnAttachStateChangeListenerC579670Mhe != null) {
                viewOnAttachStateChangeListenerC579670Mhe.LIZ(Z2());
            }
        }
    }
}
