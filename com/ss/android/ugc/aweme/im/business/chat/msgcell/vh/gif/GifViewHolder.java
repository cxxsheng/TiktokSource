package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif;

import X.C05EB;
import X.C0XNL;
import X.C1705400uN5;
import X.C1705410uN6;
import X.C1706800uPL;
import X.C1722030unu;
import X.C1722070uny;
import X.C1728220uxt;
import X.C1729600v07;
import X.C1729700v0H;
import X.C1730850v28;
import X.C1730870v2A;
import X.C1731120v2Z;
import X.C1731140v2b;
import X.C1735790vA6;
import X.C1736770vBg;
import X.C1740710vI2;
import X.C1740800vIB;
import X.C1741480vJH;
import X.C1744080vNT;
import X.C1746200vQt;
import X.C1751100vYn;
import X.C1752410vau;
import X.C1752620vbF;
import X.C1854630yFm;
import X.C522410KUa;
import X.C575070MaE;
import X.C577040MdP;
import X.C580790MjS;
import X.InterfaceC1709500uTh;
import X.RunnableC1731010v2O;
import Y.ACListenerS46S0200000_34;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.util.UriUtil;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.view.AudioEmojiPlayView;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioEmojiPlayHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect.GifCollectServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.audioemoji.AudioEmojiHolderDelegate;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomScrollTaskServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABEmojiCollectIconSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StickerEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.aweme.im.service.sub.emoji.IXEmojiBiz$LongClickOption;
import com.ss.android.ugc.aweme.im.service.sub.emoji.XEmojiBiz;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS39S0500000_34;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class GifViewHolder extends BasicViewHolder<C1730850v28> {
    public static final int o5 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 180.0f);
    public static final int p5 = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 50.0f);
    public RemoteImageView M4;
    public View N4;
    public View O4;
    public C1731140v2b P4;
    public C05EB Q4;
    public C1722070uny R4;
    public CollectBtnViewStub S4;
    public CollectBtnViewStub T4;
    public LottieComposition U4;
    public TransmitHandler V4;
    public View W4;
    public final GifRecomReplyApi X4;
    public final GifCollectServiceLogic Y4;
    public boolean Z4;
    public boolean a5;
    public String b5;
    public StickerEmojiContent c5;
    public AudioEmojiHolderDelegate d5;
    public ChatRoomState e5;
    public UrlModel f5;
    public final PanelApi g5;
    public final AObjectS171S0100000_34 h5;
    public final AObjectS171S0100000_34 i5;
    public final AObjectS171S0100000_34 j5;
    public final Lazy k5;
    public final Lazy l5;
    public final RunnableC1731010v2O m5;
    public C1752620vbF n5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return false;
    }

    public final void B4() {
        GenericDraweeHierarchy hierarchy;
        RemoteImageView remoteImageView = this.M4;
        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
            hierarchy.setBackgroundImage(ResourcesCompat.getDrawable(C1740710vI2.LIZJ().getResources(), R.color.Transparent, null));
        }
    }

    public final boolean s4() {
        if (Z2().getLocalExt() != null) {
            return Intrinsics.areEqual("true", Z2().getLocalExt().get("ext_first_lite_emoji_msg"));
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        MutableLiveData<Long> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        LiveData<Long> showBtnMsgIndexLivedata;
        super.unbind();
        GifRecomReplyApi gifRecomReplyApi = this.X4;
        if (gifRecomReplyApi != null && (showBtnMsgIndexLivedata = gifRecomReplyApi.getShowBtnMsgIndexLivedata()) != null) {
            showBtnMsgIndexLivedata.removeObserver(this.h5);
        }
        GifCollectServiceLogic gifCollectServiceLogic = this.Y4;
        if (gifCollectServiceLogic != null && (mutableLiveData2 = gifCollectServiceLogic.h) != null) {
            mutableLiveData2.removeObserver(this.i5);
        }
        GifCollectServiceLogic gifCollectServiceLogic2 = this.Y4;
        if (gifCollectServiceLogic2 != null && (mutableLiveData = gifCollectServiceLogic2.i) != null) {
            mutableLiveData.removeObserver(this.j5);
        }
        ChatRoomScrollTaskServiceLogic chatRoomScrollTaskServiceLogic = (ChatRoomScrollTaskServiceLogic) this.k5.getValue();
        if (chatRoomScrollTaskServiceLogic != null) {
            chatRoomScrollTaskServiceLogic.LJIIZILJ(this.n5);
        }
    }

    public final boolean v4() {
        String str;
        if (!Z2().isSelf() || (str = Z2().getLocalExt().get("ext_emoji_send_time")) == null || System.currentTimeMillis() - C522410KUa.LJ(str) >= 2000) {
            return false;
        }
        return true;
    }

    public final void w4() {
        LottieComposition lottieComposition;
        C1731140v2b c1731140v2b;
        BaseContent baseContent = this.C1;
        if (baseContent != null && baseContent.getType() == 505) {
            C1731140v2b c1731140v2b2 = this.P4;
            if (c1731140v2b2 != null) {
                c1731140v2b2.LIZJ();
                return;
            }
            return;
        }
        BaseContent baseContent2 = this.C1;
        if (baseContent2 == null || baseContent2.getType() != 506 || (lottieComposition = this.U4) == null || (c1731140v2b = this.P4) == null) {
            return;
        }
        c1731140v2b.LIZLLL(lottieComposition);
    }

    public final void C4() {
        EmojiContent emojiContent;
        C1746200vQt c1746200vQt;
        List<C1746200vQt> listLJIIJJI;
        BaseContent baseContent = this.C1;
        EmojiContent emojiContent2 = null;
        if ((baseContent instanceof EmojiContent) && (emojiContent = (EmojiContent) baseContent) != null && emojiContent.getSpecialResourceType() == 5) {
            BaseContent baseContent2 = this.C1;
            Intrinsics.checkNotNull(baseContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent");
            EmojiContent emojiContent3 = (EmojiContent) baseContent2;
            C577040MdP c577040MdP = (C577040MdP) this.v2;
            if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
                c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
            } else {
                c1746200vQt = null;
            }
            if (c1746200vQt != null && Intrinsics.areEqual(c1746200vQt.LJII, "resolved")) {
                G4(emojiContent3);
                BaseContent baseContent3 = this.C1;
                if (baseContent3 instanceof EmojiContent) {
                    emojiContent2 = (EmojiContent) baseContent3;
                }
                q4(emojiContent3, c1746200vQt, u4(emojiContent2));
            } else {
                C1752410vau.LIZIZ("solidRandomResult", new ALambdaS257S0300000_34(this, (GifViewHolder) G4(emojiContent3), (Pair<Integer, Integer>) emojiContent3, (EmojiContent) 18));
            }
            if (!Intrinsics.areEqual(Z2().getLocalExt().get("animating_status"), "resolved")) {
                Map<String, String> localExt = Z2().getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                localExt.put("animating_status", "resolved");
                C1736770vBg.LJJII(Z2());
            }
        }
    }

    public final void F4() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        if (this.Z4 && !z3()) {
            if (this.R4 == null) {
                this.R4 = new C1722070uny((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k65));
            }
            C1722070uny c1722070uny = this.R4;
            if (c1722070uny != null) {
                Message currentMessage = Z2();
                Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                c1722070uny.a = currentMessage;
                c1722070uny.g = C1722030unu.LIZ(currentMessage);
                View view = c1722070uny.f;
                if (view != null) {
                    C1744080vNT.LIZJ(view, currentMessage.getConversationId());
                }
            }
            C1722070uny c1722070uny2 = this.R4;
            if (c1722070uny2 != null) {
                c1722070uny2.LJFF();
            }
            C1722070uny c1722070uny3 = this.R4;
            if (c1722070uny3 != null) {
                boolean zIsWallpaperFinalSet = isWallpaperFinalSet();
                View parentView = c1722070uny3.getParentView();
                if (parentView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.laz)) != null) {
                    if (zIsWallpaperFinalSet) {
                        i = R.drawable.im_bg_back_quick_reply_icon_wallpaper;
                    } else {
                        i = R.drawable.im_bg_back_quick_reply_icon;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
                }
            }
            C1705410uN6.LIZ(new C1705400uN5(10, Z2(), this.C1, this.n4));
            return;
        }
        C1722070uny c1722070uny4 = this.R4;
        if (c1722070uny4 == null) {
            return;
        }
        c1722070uny4.LIZJ(false);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        boolean z;
        BaseContent baseContent;
        String authorId;
        String str;
        EmojiContent emojiContent;
        String xmojiId;
        super.onAttachedToWindow();
        View view = this.W4;
        if (view != null && view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StickerEmojiContent stickerEmojiContent = this.c5;
            if (stickerEmojiContent != null) {
                xmojiId = stickerEmojiContent.getXmojiId();
            } else {
                xmojiId = null;
            }
            C1854630yFm.LJI(xmojiId);
        }
        AudioEmojiHolderDelegate audioEmojiHolderDelegate = this.d5;
        if (audioEmojiHolderDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioEmojiDelegate");
            audioEmojiHolderDelegate = null;
        }
        if (audioEmojiHolderDelegate.LIZIZ()) {
            C1735790vA6.LIZLLL(audioEmojiHolderDelegate.LIZJ);
            AudioEmojiPlayHelper audioEmojiPlayHelper = audioEmojiHolderDelegate.LIZ;
            if (audioEmojiPlayHelper != null) {
                Object callback = audioEmojiHolderDelegate.LJI.getValue();
                Intrinsics.checkNotNullParameter(callback, "callback");
                ((ArrayList) audioEmojiPlayHelper.LJFF).add(callback);
            }
        }
        if (Z2().getMsgType() == 5 && (baseContent = this.C1) != null && baseContent.getType() == 515) {
            BaseContent baseContent2 = this.C1;
            if (!(baseContent2 instanceof EmojiContent) || (emojiContent = (EmojiContent) baseContent2) == null || (authorId = emojiContent.getAuthorId()) == null) {
                authorId = "";
            }
            SessionInfo sessionInfo = this.n4;
            if (sessionInfo != null && sessionInfo.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            C1740800vIB.LJFF(authorId, str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        AudioEmojiPlayHelper audioEmojiPlayHelper;
        EmojiContent emojiContent;
        super.onDetachedFromWindow();
        C1706800uPL c1706800uPL = (C1706800uPL) Y2(C1706800uPL.class);
        if (c1706800uPL != null) {
            c1706800uPL.LJIJI(this.Q4);
        }
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof EmojiContent) && (emojiContent = (EmojiContent) baseContent) != null && emojiContent.getSpecialResourceType() == 5 && Intrinsics.areEqual(Z2().getLocalExt().get("animating_status"), "animating")) {
            Map<String, String> localExt = Z2().getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("animating_status", "resolved");
            C1736770vBg.LJJII(Z2());
            RemoteImageView remoteImageView = this.M4;
            if (remoteImageView != null) {
                TimonTransmit.android_view_View_removeCallbacks(remoteImageView, this.m5);
            }
            this.m5.b = null;
        }
        AudioEmojiHolderDelegate audioEmojiHolderDelegate = this.d5;
        if (audioEmojiHolderDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioEmojiDelegate");
            audioEmojiHolderDelegate = null;
        }
        if (audioEmojiHolderDelegate.LIZIZ() && (audioEmojiPlayHelper = audioEmojiHolderDelegate.LIZ) != null) {
            Object callback = audioEmojiHolderDelegate.LJI.getValue();
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((ArrayList) audioEmojiPlayHelper.LJFF).remove(callback);
        }
        this.f5 = null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void s3() {
        Context context;
        View view;
        super.s3();
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tc8);
        this.O4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r5__res_0x7f0a77b1);
        this.N4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lnf);
        this.P4 = new C1731140v2b((ViewStub) H2(R.id.k_i_res_0x7f0a4c97));
        C05EB c05eb = new C05EB((ViewStub) H2(R.id.te5));
        c05eb.a = new GifViewHolder$initView$1$1(this);
        this.Q4 = c05eb;
        this.S4 = new CollectBtnViewStub((ViewStub) H2(R.id.k67));
        this.T4 = new CollectBtnViewStub((ViewStub) H2(R.id.k64));
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "GifViewHolder_initView_mUiHandler");
        this.V4 = transmitHandler;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lfd);
        this.W4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AudioEmojiPlayHelper audioEmojiPlayHelper = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
        } else {
            context = null;
        }
        if ((context instanceof FragmentActivity) && (view = this.W4) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS46S0200000_34(this, context, 9));
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder$initView$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, GifViewHolder$initView$3.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(GifViewHolder$initView$3 gifViewHolder$initView$3, View view2) {
                    String simpleName;
                    String str;
                    boolean z;
                    String str2;
                    if (!gifViewHolder$initView$3.a.z3() && !CommonExtKt.LJJJLL(gifViewHolder$initView$3.a.Z2()) && (!C1729600v07.LJJI(gifViewHolder$initView$3.a.Z2()) || gifViewHolder$initView$3.a.Z2().isSuccessOrNormal())) {
                        AudioEmojiHolderDelegate audioEmojiHolderDelegate = gifViewHolder$initView$3.a.d5;
                        if (audioEmojiHolderDelegate == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("audioEmojiDelegate");
                            audioEmojiHolderDelegate = null;
                        }
                        if (audioEmojiHolderDelegate.LIZIZ()) {
                            AudioEmojiHolderDelegate audioEmojiHolderDelegate2 = gifViewHolder$initView$3.a.d5;
                            if (audioEmojiHolderDelegate2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("audioEmojiDelegate");
                                audioEmojiHolderDelegate2 = null;
                            }
                            audioEmojiHolderDelegate2.LIZJ(true, "im_message_emoji", 2);
                        } else if (C1731120v2Z.LIZIZ(gifViewHolder$initView$3.a.Z2(), gifViewHolder$initView$3.a.C1)) {
                            SessionInfo sessionInfo = gifViewHolder$initView$3.a.n4;
                            if (sessionInfo != null && sessionInfo.isGroupChat()) {
                                str = "group";
                            } else {
                                str = "private";
                            }
                            if (gifViewHolder$initView$3.a.Z2().getMsgStatus() != 2 && gifViewHolder$initView$3.a.Z2().getMsgStatus() != 5) {
                                z = false;
                            } else {
                                z = true;
                            }
                            ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(gifViewHolder$initView$3.a, 533);
                            Context context2 = gifViewHolder$initView$3.a.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            String conversationId = gifViewHolder$initView$3.a.Z2().getConversationId();
                            BaseContent baseContent = gifViewHolder$initView$3.a.C1;
                            Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent");
                            EmojiContent emojiContent = (EmojiContent) baseContent;
                            long msgId = gifViewHolder$initView$3.a.Z2().getMsgId();
                            long conversationShortId = gifViewHolder$initView$3.a.Z2().getConversationShortId();
                            long sender = gifViewHolder$initView$3.a.Z2().getSender();
                            Fragment fragmentLIZ = C1728220uxt.LIZ(21, gifViewHolder$initView$3.a.itemView);
                            SessionInfo sessionInfo2 = gifViewHolder$initView$3.a.n4;
                            if (sessionInfo2 != null && sessionInfo2.getFromHalfScreen()) {
                                str2 = "chat_half";
                            } else {
                                str2 = "chat";
                            }
                            C1731120v2Z.LIZLLL(context2, conversationId, emojiContent, str, "single_click", z, msgId, conversationShortId, sender, aLambdaS865S0100000_34, fragmentLIZ, false, null, str2, 22528);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(gifViewHolder$initView$3.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.gif3.GifViewHolder$initView$3", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_gif_GifViewHolder$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C1751100vYn c1751100vYn = (C1751100vYn) InjectionViewModelKt.LIZJ(this, "audio_helper");
        if (c1751100vYn != null) {
            audioEmojiPlayHelper = c1751100vYn.LJIILJJIL;
        }
        this.d5 = new AudioEmojiHolderDelegate(audioEmojiPlayHelper, this.n4);
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.H0;
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 83));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean t4() {
        T t2;
        EmojiContent emojiContent;
        String uri;
        LiveData<Long> showBtnMsgIndexLivedata;
        if (!this.a5) {
            return false;
        }
        GifRecomReplyApi gifRecomReplyApi = this.X4;
        if (gifRecomReplyApi != null && (showBtnMsgIndexLivedata = gifRecomReplyApi.getShowBtnMsgIndexLivedata()) != null) {
            Long value = showBtnMsgIndexLivedata.getValue();
            long index = Z2().getIndex();
            if (value != null && value.longValue() == index) {
                return false;
            }
        }
        GifCollectServiceLogic gifCollectServiceLogic = this.Y4;
        if (gifCollectServiceLogic != null && (t2 = this.v2) != 0 && !gifCollectServiceLogic.d.isConsultChat() && !gifCollectServiceLogic.d.isThreadChat() && (emojiContent = (EmojiContent) t2.LIZIZ) != null && emojiContent.getType() != 514 && t2.LIZ.getMsgType() == 5 && ArraysKt___ArraysKt.contains((String[]) ABEmojiCollectIconSetting.LIZIZ.getValue(), emojiContent.emojiFrom)) {
            long imageId = emojiContent.getImageId();
            UrlModel url = emojiContent.getUrl();
            if (url != null) {
                uri = url.getUri();
            } else {
                uri = null;
            }
            EmojiServiceProxy.get().LJIILLIIL();
            if (!C1741480vJH.LIZ.LJIILJJIL(imageId, uri)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y4() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder.y4():void");
    }

    public final Drawable u4(EmojiContent emojiContent) {
        if (emojiContent == null || emojiContent.getType() == 500 || emojiContent.getType() == 501 || emojiContent.getSpecialResourceType() == 5) {
            return null;
        }
        return this.itemView.getContext().getDrawable(R.drawable.im_placeholder_gif_search);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GifViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.X4 = (GifRecomReplyApi) InjectionViewModelKt.LIZJ(this, "gif_recomm_reply_api");
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RipsScene ripsScene = RipsScene.ChatRoom;
        this.Y4 = (GifCollectServiceLogic) RipsDslKt.getRipsService(context, GifCollectServiceLogic.class, ripsScene);
        this.b5 = "";
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.g5 = (PanelApi) RipsDslKt.getRipsService(context2, PanelApi.class, ripsScene);
        this.h5 = new AObjectS171S0100000_34(this, 81);
        this.i5 = new AObjectS171S0100000_34(this, 80);
        this.j5 = new AObjectS171S0100000_34(this, 82);
        this.k5 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 417));
        this.l5 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 532));
        this.m5 = new RunnableC1731010v2O(this);
    }

    public final Pair<Integer, Integer> G4(EmojiContent emojiContent) {
        Context context;
        Context context2;
        if (this.v2 != 0) {
            Pair pairLJIIZILJ = C1730850v28.LJIIZILJ(emojiContent);
            List<Integer> list = ZoomUtils.LIZ;
            RemoteImageView remoteImageView = this.M4;
            ViewGroup.LayoutParams layoutParams = null;
            if (remoteImageView != null) {
                context = remoteImageView.getContext();
            } else {
                context = null;
            }
            int iIntValue = ((Number) pairLJIIZILJ.getFirst()).intValue();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            Integer numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(platformAbility.getFont().LIZJ(context) * iIntValue));
            RemoteImageView remoteImageView2 = this.M4;
            if (remoteImageView2 != null) {
                context2 = remoteImageView2.getContext();
            } else {
                context2 = null;
            }
            Pair pair = new Pair(numValueOf, Integer.valueOf(MathKt__MathJVMKt.roundToInt(platformAbility.getFont().LIZJ(context2) * ((Number) pairLJIIZILJ.getSecond()).intValue())));
            int iIntValue2 = ((Number) pair.getFirst()).intValue();
            int iIntValue3 = ((Number) pair.getSecond()).intValue();
            RemoteImageView remoteImageView3 = this.M4;
            if (remoteImageView3 != null && (layoutParams = remoteImageView3.getLayoutParams()) != null) {
                layoutParams.width = iIntValue2;
                layoutParams.height = iIntValue3;
            }
            RemoteImageView remoteImageView4 = this.M4;
            if (remoteImageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView4, layoutParams);
            }
            return new Pair<>(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3));
        }
        return new Pair<>(-1, -1);
    }

    public final void r4(EmojiContent emojiContent) {
        ViewGroup.LayoutParams layoutParams;
        GenericDraweeHierarchy hierarchy;
        float dimensionPixelSize;
        Resources resources = C1740710vI2.LIZJ().getResources();
        RemoteImageView remoteImageView = this.M4;
        AudioEmojiHolderDelegate audioEmojiHolderDelegate = null;
        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
            hierarchy.setBackgroundImage(ResourcesCompat.getDrawable(resources, R.color.BGInput, null));
            if (ABIMExperienceOptPart1.LJFF()) {
                dimensionPixelSize = ABIMExperienceOptPart1.LJIIL();
            } else {
                dimensionPixelSize = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
            }
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(dimensionPixelSize));
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER);
        }
        RemoteImageView remoteImageView2 = this.M4;
        if (remoteImageView2 != null) {
            remoteImageView2.setImageURI(UriUtil.getUriForResourceId(R.drawable.im_ic_rip_media));
        }
        RemoteImageView remoteImageView3 = this.M4;
        if (remoteImageView3 != null) {
            layoutParams = remoteImageView3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (emojiContent != null) {
            Pair<Integer, Integer> pairLIZJ = MediaViewSizeHelper.LIZJ(emojiContent.getWidth(), emojiContent.getHeight());
            if (layoutParams != null) {
                layoutParams.height = pairLIZJ.getFirst().intValue();
                layoutParams.width = pairLIZJ.getSecond().intValue();
            }
        } else if (layoutParams != null) {
            layoutParams.height = resources.getDimensionPixelSize(R.dimen.__res_0x7f070650);
            layoutParams.width = resources.getDimensionPixelSize(R.dimen.__res_0x7f070651);
        }
        RemoteImageView remoteImageView4 = this.M4;
        if (remoteImageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView4, layoutParams);
        }
        AudioEmojiHolderDelegate audioEmojiHolderDelegate2 = this.d5;
        if (audioEmojiHolderDelegate2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioEmojiDelegate");
        } else {
            audioEmojiHolderDelegate = audioEmojiHolderDelegate2;
        }
        if (audioEmojiHolderDelegate.LIZIZ()) {
            C1730870v2A c1730870v2A = audioEmojiHolderDelegate.LJ;
            if (c1730870v2A != null) {
                c1730870v2A.setVisibility(8);
            }
            C1730870v2A c1730870v2A2 = audioEmojiHolderDelegate.LJFF;
            if (c1730870v2A2 != null) {
                c1730870v2A2.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0v2U
            public final /* synthetic */ Message LJIIIZ;
            public final /* synthetic */ BaseContent LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJI() {
                return C1731120v2Z.LIZ(this.LJIIIZ, this.LJIIJ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZIZ() {
                if (C1729600v07.LJJI(this.LJIIIZ) && !this.LJIIIZ.isSuccessOrNormal()) {
                    return false;
                }
                return super.LIZIZ();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZJ() {
                BaseContent baseContent2 = this.LJIIJ;
                if ((baseContent2 instanceof EmojiContent) && baseContent2.getType() == 508 && ((EmojiContent) this.LJIIJ).getPackageId() > 0) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIIIZZ() {
                if (C1729600v07.LJJI(this.LJIIIZ) && !this.LJIIIZ.isSuccessOrNormal()) {
                    return false;
                }
                return super.LJIIIIZZ();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                if (C1729600v07.LJJI(this.LJIIIZ)) {
                    return this.LJIIIZ.isSuccessOrNormal();
                }
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIJI() {
                BaseContent baseContent2 = this.LJIIJ;
                if (baseContent2 != null && baseContent2.getType() == 501) {
                    return true;
                }
                BaseContent baseContent3 = this.LJIIJ;
                if (baseContent3 != null && baseContent3.getType() == 508) {
                    return true;
                }
                BaseContent baseContent4 = this.LJIIJ;
                if (baseContent4 != null && baseContent4.getType() == 516) {
                    return true;
                }
                BaseContent baseContent5 = this.LJIIJ;
                if (baseContent5 != null && baseContent5.getType() == 510) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                BaseContent baseContent2;
                BaseContent baseContent3;
                if ((this.LJIIIZ.getMsgType() != 5 || (baseContent3 = this.LJIIJ) == null || baseContent3.getType() != 504) && (this.LJIIIZ.getMsgType() != 5 || !CommonExtKt.LJJIIJZLJL(this.LIZIZ))) {
                    if (this.LIZIZ.getMsgType() == 51) {
                        BaseContent baseContent4 = this.LJIIJ;
                        if ((baseContent4 instanceof StickerEmojiContent) && baseContent4.getType() == 5101) {
                            Lazy lazy = XEmojiBiz.LIZ;
                            return XEmojiBiz.LIZIZ(IXEmojiBiz$LongClickOption.FORWAD);
                        }
                    }
                    if (C1729600v07.LJJI(this.LJIIIZ)) {
                        return this.LJIIIZ.isSuccessOrNormal();
                    }
                    if (this.LJIIIZ.getMsgType() != 5 || (baseContent2 = this.LJIIJ) == null || baseContent2.getType() != 515) {
                        return true;
                    }
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                this.LJIIIZ = message;
                this.LJIIJ = baseContent;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void E4(ChatRoomState chatRoomState, boolean z) {
        boolean z2;
        Message message;
        C1730870v2A c1730870v2A;
        AudioEmojiPlayView audioEmojiPlayView;
        AudioEmojiPlayView audioEmojiPlayView2;
        AudioEmojiHolderDelegate audioEmojiHolderDelegate = this.d5;
        if (audioEmojiHolderDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioEmojiDelegate");
            audioEmojiHolderDelegate = null;
        }
        int i = 0;
        if (audioEmojiHolderDelegate.LIZIZ()) {
            if (z) {
                AudioEmojiHolderDelegate audioEmojiHolderDelegate2 = this.d5;
                if (audioEmojiHolderDelegate2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("audioEmojiDelegate");
                    audioEmojiHolderDelegate2 = null;
                }
                audioEmojiHolderDelegate2.getClass();
                Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
                if (chatRoomState == ChatRoomState.NORMAL) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                audioEmojiHolderDelegate2.LJII = z2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updatePlayable, value=");
                sb.append(z2);
                IMLog.i(StringBuilderCache.release(sb));
                if (audioEmojiHolderDelegate2.LIZIZ() && (message = audioEmojiHolderDelegate2.LIZLLL) != null) {
                    if (message.isSelf()) {
                        c1730870v2A = audioEmojiHolderDelegate2.LJ;
                    } else {
                        c1730870v2A = audioEmojiHolderDelegate2.LJFF;
                    }
                    if (c1730870v2A != null && (audioEmojiPlayView = c1730870v2A.a) != null && audioEmojiPlayView.LIZ() && (audioEmojiPlayView2 = c1730870v2A.a) != null) {
                        audioEmojiPlayView2.LIZLLL("roomStateChange");
                    }
                }
            }
        } else if (C580790MjS.LIZ[chatRoomState.ordinal()] != 1) {
            i = 8;
        }
        View view = this.O4;
        if (view != null) {
            view.setVisibility(i);
        }
        View view2 = this.N4;
        if (view2 != null) {
            view2.setVisibility(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x027a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x027b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o4(com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent r13, com.bytedance.im.core.model.Message r14) {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder.o4(com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent, com.bytedance.im.core.model.Message):void");
    }

    public final void q4(EmojiContent emojiContent, C1746200vQt c1746200vQt, Drawable drawable) {
        if (Intrinsics.areEqual(this.f5, c1746200vQt.LIZ)) {
            return;
        }
        this.f5 = c1746200vQt.LIZ;
        RemoteImageView remoteImageView = this.M4;
        if (remoteImageView == null) {
            return;
        }
        B4();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("emojiCard_");
        sb.append(emojiContent.emojiType);
        C1752410vau.LIZ(StringBuilderCache.release(sb), new ALambdaS39S0500000_34(remoteImageView, emojiContent, c1746200vQt, drawable, this, 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x0174, code lost:
    
        if (r9 == 1) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0566  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /* renamed from: p4, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void r2(X.C1730850v28 r18, int r19, java.util.List<java.lang.Object> r20) {
        /*
            Method dump skipped, instructions count: 1431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder.r2(X.0v28, int, java.util.List):void");
    }

    public static String x4(String str, String str2, String str3, EmojiContent emojiContent, boolean z, boolean z2) {
        String uid;
        if (str != null && str2 != null) {
            if (StringsKt__StringsKt.indexOf$default((CharSequence) str, "{replace_nick}", 0, false, 6, (Object) null) == -1) {
                return str;
            }
            String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(str, "{replace_nick}", (String) null, 2, (Object) null);
            String strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(str, "{replace_nick}", (String) null, 2, (Object) null);
            long jLJ = C522410KUa.LJ(str2);
            if (jLJ != 0 && jLJ != -1) {
                User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
                if (curUser != null) {
                    uid = curUser.getUid();
                } else {
                    uid = null;
                }
                if (Intrinsics.areEqual(str2, uid) && !z) {
                    return emojiContent.topDescUidMatch;
                }
                String strLIZ = IMUserExtKt.LIZ(C1729700v0H.LJIIZILJ("member.name", jLJ, null, str3, null, 52), z2);
                if (strLIZ.length() == 0) {
                    return null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstringBefore$default);
                sb.append(strLIZ);
                sb.append(strSubstringAfter$default);
                return StringBuilderCache.release(sb);
            }
        }
        return null;
    }
}
