package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core;

import X.AbstractC576280McB;
import X.C1750890vYS;
import X.C1838840xqJ;
import X.C2249311Cu6;
import X.C575900MbZ;
import X.C576240Mc7;
import X.C576460McT;
import X.C576500McX;
import X.C576510McY;
import X.C576590Mcg;
import X.C576600Mch;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.utils.IMToastUtils;
import com.im.infra.utils.LayoutParamsExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultChatRoomFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IIMChatRoomFlavorService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMMsgSupportBubbleExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.AudioSireCellNewStyle;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.EmojiSireCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.FacialGuessCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.NewShootTogetherSireCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.ShootTogetherSireCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCellNewStyle;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.TextSireCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.TextSireCellNewStyle;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest.SharedAlbumSireCell;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingsMateApplyConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentPageReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MateApplyInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ImImageView;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS1000S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public abstract class SireCellType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SireCellType[] $VALUES;
    public static final SireCellType AUDIO;
    public static final SireCellType AUDIO_UI_NEW_STYLE;
    public static final SireCellType BULLET_UI_NEW_STYLE;
    public static final SireCellType COMMENT_PAGE_SHARE_UI_NEW_STYLE;
    public static final SireCellType COMMENT_SHARE_SHARE_UI_NEW_STYLE;
    public static final SireCellType DEFAULT;
    public static final SireCellType DEFAULT_2;
    public static final SireCellType DEFAULT_2_CLICK;
    public static final SireCellType DEFAULT_UI_NEW_STYLE;
    public static final SireCellType EMOJI;
    public static final SireCellType EMOJI_UI_NEW_STYLE;
    public static final SireCellType EXCHANGE_REDPACKET;
    public static final SireCellType EXTERNAL_REF_FEED;
    public static final SireCellType EXTERNAL_REF_MATE_APPLY;
    public static final SireCellType EXTERNAL_REF_MATE_APPLY_2;
    public static final SireCellType FACIAL_GUESS;
    public static final SireCellType FACIAL_GUESS_UI_NEW_STYLE;
    public static final SireCellType FILE_UI_NEW_STYLE;
    public static final SireCellType FIRE_GO;
    public static final SireCellType INVALID;
    public static final SireCellType INVALID_2;
    public static final SireCellType INVALID_2_UI_NEW_STYLE;
    public static final SireCellType MARKDOWN;
    public static final SireCellType MEDIA;
    public static final SireCellType MEDIA_FOLD;
    public static final SireCellType MEDIA_FOLD_UI_NEW_STYLE;
    public static final SireCellType MEDIA_UI_NEW_STYLE;
    public static final SireCellType NEW_SHOOT_TOGETHER;
    public static final SireCellType NEW_SHOOT_TOGETHER_UI_NEW_STYLE;
    public static final SireCellType RED_PACKET_UI_NEW_STYLE;
    public static final SireCellType REF_FEED;
    public static final SireCellType SHARED_ALBUM;
    public static final SireCellType SHARE_CHAPTER_UI_NEW_STYLE;
    public static final SireCellType SHARE_DSP_MUSIC_INFO_UI_NEW_STYLE;
    public static final SireCellType SHARE_LIVE_UI_NEW_STYLE;
    public static final SireCellType SHARE_LOCATION_UI_NEW_STYLE;
    public static final SireCellType SHARE_MERGE;
    public static final SireCellType SHARE_MERGE_TEXT;
    public static final SireCellType SHARE_MERGE_TEXT_UI_NEW_STYLE;
    public static final SireCellType SHARE_MINI_APP_UI_NEW_STYLE;
    public static final SireCellType SHARE_SIMPLE_MUSIC_INFO_UI_NEW_STYLE;
    public static final SireCellType SHARE_USER_CARD_UI_NEW_STYLE;
    public static final SireCellType SHOOT_TOGETHER;
    public static final SireCellType STORY_MEDIA;
    public static final SireCellType STORY_MEDIA_FOLD;
    public static final SireCellType STORY_MEDIA_FOLD_UI_NEW_STYLE;
    public static final SireCellType STORY_MEDIA_UI_NEW_STYLE;
    public static final SireCellType TEXT;
    public static final SireCellType TEXT_2;
    public static final SireCellType TEXT_2_FOLD;
    public static final SireCellType TEXT_FOLD;
    public static final SireCellType TEXT_FOLD_UI_NEW_STYLE;
    public static final SireCellType TEXT_UI_NEW_STYLE;
    public static final SireCellType TRANSFER_UI_NEW_STYLE;
    public final int type;

    public SireCellType() {
        throw null;
    }

    public static EnumEntries<SireCellType> getEntries() {
        return $ENTRIES;
    }

    public abstract AbstractC576280McB generateSireCell(ViewGroup viewGroup);

    public final int getType() {
        return this.type;
    }

    public static SireCellType[] values() {
        return (SireCellType[]) $VALUES.clone();
    }

    static {
        SireCellType sireCellType = new SireCellType("DEFAULT", 0) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.DEFAULT
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new C576240Mc7(parentView, getType());
            }
        };
        DEFAULT = sireCellType;
        SireCellType sireCellType2 = new SireCellType("DEFAULT_UI_NEW_STYLE", 1) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.DEFAULT_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new C576500McX(parentView, getType());
            }
        };
        DEFAULT_UI_NEW_STYLE = sireCellType2;
        SireCellType sireCellType3 = new SireCellType("DEFAULT_2", 2) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.DEFAULT_2
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new AbstractC576280McB(parentView, type) { // from class: X.0LpJ
                    public DmtTextView i;

                    @Override // X.AbstractC576280McB
                    public final boolean LIZIZ(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LIZJ() {
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LJII() {
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        DmtTextView dmtTextView;
                        super.LJFF();
                        View view = this.d;
                        if (view != null) {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_hint);
                        } else {
                            dmtTextView = null;
                        }
                        this.i = dmtTextView;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c5a);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                        MessageCellStyleHelper.LIZ(false);
                    }

                    @Override // X.AbstractC576280McB
                    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        this.g = refMsgHint;
                        DmtTextView dmtTextView = this.i;
                        if (dmtTextView != null) {
                            dmtTextView.setText(refMsgHint.getContent());
                        }
                    }
                };
            }
        };
        DEFAULT_2 = sireCellType3;
        SireCellType sireCellType4 = new SireCellType("DEFAULT_2_CLICK", 3) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.DEFAULT_2_CLICK
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new AbstractC576280McB(parentView, type) { // from class: X.0LpL
                    public DmtTextView i;

                    @Override // X.AbstractC576280McB
                    public final boolean LIZJ() {
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        DmtTextView dmtTextView;
                        super.LJFF();
                        View view = this.d;
                        if (view != null) {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_hint);
                        } else {
                            dmtTextView = null;
                        }
                        this.i = dmtTextView;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c5a);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                        MessageCellStyleHelper.LIZ(false);
                    }

                    @Override // X.AbstractC576280McB
                    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        this.g = refMsgHint;
                        DmtTextView dmtTextView = this.i;
                        if (dmtTextView != null) {
                            dmtTextView.setText(refMsgHint.getContent());
                        }
                    }
                };
            }
        };
        DEFAULT_2_CLICK = sireCellType4;
        SireCellType sireCellType5 = new SireCellType("INVALID", 4) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.INVALID
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new AbstractC576280McB(parentView, type) { // from class: X.0Mc3
                    public C576190Mc2 i;
                    public boolean j;

                    @Override // X.AbstractC576280McB
                    public final boolean LIZIZ(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LJI() {
                        return false;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LJII() {
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final int LJIIJ() {
                        return 0;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                    }

                    @Override // X.AbstractC576280McB
                    public final int LJIILJJIL(boolean z) {
                        return 8388611;
                    }

                    @Override // X.AbstractC576280McB
                    public final int LJIJI(boolean z) {
                        return 8388611;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LIZLLL() {
                        return this.j;
                    }

                    @Override // X.AbstractC576280McB
                    public final int LJIIJJI() {
                        InterfaceC576230Mc6.LJIIL.getClass();
                        return C576220Mc5.LIZIZ;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        super.LJFF();
                        View view = this.d;
                        if (view != null) {
                            this.i = new C576190Mc2(view, 0);
                        }
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIILLIIL(Boolean bool) {
                        Message currentMsg;
                        if (!IMMsgSupportBubbleExp.LIZIZ()) {
                            return;
                        }
                        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                            C576190Mc2 c576190Mc2 = this.i;
                            if (c576190Mc2 != null) {
                                c576190Mc2.LIZ();
                                return;
                            }
                            return;
                        }
                        Message currentMsg2 = null;
                        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                            LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                            InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
                            if (interfaceC576170Mc0 != null) {
                                currentMsg = interfaceC576170Mc0.getCurrentMsg();
                            } else {
                                currentMsg = null;
                            }
                            if (!IMExtensionsKt.isNonNullOrEmpty(ChatBubbleHelper.LJFF(currentMsg))) {
                                return;
                            }
                        }
                        LruCache<Long, C1748140vU1> lruCache2 = ChatBubbleHelper.LIZ;
                        InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
                        if (interfaceC576170Mc02 != null) {
                            currentMsg2 = interfaceC576170Mc02.getCurrentMsg();
                        }
                        Integer numLJI = ChatBubbleHelper.LJI(currentMsg2);
                        if (numLJI == null) {
                            return;
                        }
                        int iIntValue = numLJI.intValue();
                        C576190Mc2 c576190Mc22 = this.i;
                        if (c576190Mc22 == null) {
                            return;
                        }
                        c576190Mc22.LIZJ(iIntValue);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c69);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                        this.j = true;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIIZILJ(Boolean bool, Integer num) {
                        C576190Mc2 c576190Mc2;
                        if (IMMsgSupportBubbleExp.LIZIZ() && (c576190Mc2 = this.i) != null && num != null) {
                            c576190Mc2.LIZIZ.setMaxWidth(num.intValue());
                        }
                    }

                    @Override // X.AbstractC576280McB
                    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
                        C576190Mc2 c576190Mc2;
                        String content;
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        this.g = refMsgHint;
                        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
                        if (interfaceC576170Mc0 != null && (c576190Mc2 = this.i) != null) {
                            C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(interfaceC576170Mc0.isMsgSender());
                            RefMsgHint refMsgHint2 = this.g;
                            if (refMsgHint2 == null || (content = refMsgHint2.getContent()) == null) {
                                content = "";
                            }
                            c576190Mc2.LIZIZ(c0mysLIZ, content, interfaceC576170Mc0);
                        }
                        InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
                        if (interfaceC576170Mc02 != null) {
                            if (interfaceC576170Mc02.provideTextContentContainer() != null) {
                                this.j = false;
                            } else {
                                this.j = true;
                            }
                            C576160Mbz.LJFF(interfaceC576170Mc02);
                            C576160Mbz.LIZLLL(interfaceC576170Mc02, c1702080uHj);
                        }
                    }
                };
            }
        };
        INVALID = sireCellType5;
        SireCellType sireCellType6 = new SireCellType("INVALID_2", 5) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.INVALID_2
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new AbstractC576280McB(parentView, type) { // from class: X.0LpK
                    public DmtTextView i;

                    @Override // X.AbstractC576280McB
                    public final boolean LIZIZ(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LIZJ() {
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LJII() {
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        DmtTextView dmtTextView;
                        super.LJFF();
                        View view = this.d;
                        if (view != null) {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_hint);
                        } else {
                            dmtTextView = null;
                        }
                        this.i = dmtTextView;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c5f);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                        MessageCellStyleHelper.LIZ(false);
                    }

                    @Override // X.AbstractC576280McB
                    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        this.g = refMsgHint;
                        DmtTextView dmtTextView = this.i;
                        if (dmtTextView != null) {
                            dmtTextView.setText(refMsgHint.getContent());
                        }
                    }
                };
            }
        };
        INVALID_2 = sireCellType6;
        SireCellType sireCellType7 = new SireCellType("INVALID_2_UI_NEW_STYLE", 6) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.INVALID_2_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new SireCellNewStyleWithTextAndIcon(parentView, getType()) { // from class: X.0MNF
                    @Override // X.AbstractC576280McB
                    public final boolean LIZIZ(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LJII() {
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, i, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final String LJJIIJZLJL(Message currentMessage, RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                        String content = refHint.getContent();
                        if (content == null) {
                            return "";
                        }
                        return content;
                    }
                };
            }
        };
        INVALID_2_UI_NEW_STYLE = sireCellType7;
        SireCellType sireCellType8 = new SireCellType("TEXT", 7) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.TEXT
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new TextSireCell(parentView, getType());
            }
        };
        TEXT = sireCellType8;
        SireCellType sireCellType9 = new SireCellType("TEXT_UI_NEW_STYLE", 8) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.TEXT_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new TextSireCellNewStyle(parentView, getType());
            }
        };
        TEXT_UI_NEW_STYLE = sireCellType9;
        SireCellType sireCellType10 = new SireCellType("TEXT_FOLD", 9) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.TEXT_FOLD
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new TextSireCell(parentView, type) { // from class: X.0Ma7
                    public final int k;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.TextSireCell
                    public final int LJIJJ() {
                        return this.k;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.TextSireCell, X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        TextView textView;
                        super.LJFF();
                        View view = this.d;
                        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3eh_res_0x7f0abf0d)) != null) {
                            textView.setMaxLines(1);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                        this.k = DuxUnitExtensionKt.dp2px(100);
                    }
                };
            }
        };
        TEXT_FOLD = sireCellType10;
        SireCellType sireCellType11 = new SireCellType("TEXT_FOLD_UI_NEW_STYLE", 10) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.TEXT_FOLD_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new TextSireCellNewStyle(parentView, type) { // from class: X.0MbY
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.TextSireCellNewStyle
                    public final int LJIJJ() {
                        return DuxUnitExtensionKt.dp2px(100);
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.TextSireCellNewStyle, X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        super.LJFF();
                        DmtTextView dmtTextView = this.i;
                        if (dmtTextView != null) {
                            dmtTextView.setSingleLine();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        TEXT_FOLD_UI_NEW_STYLE = sireCellType11;
        SireCellType sireCellType12 = new SireCellType("TEXT_2", 11) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.TEXT_2
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new C576460McT(parentView, getType());
            }
        };
        TEXT_2 = sireCellType12;
        SireCellType sireCellType13 = new SireCellType("TEXT_2_FOLD", 12) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.TEXT_2_FOLD
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new C576460McT(parentView, type) { // from class: X.0McV
                    public final int n;

                    @Override // X.C576460McT
                    public final int LJIJJ() {
                        return this.n;
                    }

                    @Override // X.C576460McT, X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        super.LJFF();
                        DmtTextView dmtTextView = this.i;
                        if (dmtTextView != null) {
                            dmtTextView.setMaxLines(1);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                        this.n = DuxUnitExtensionKt.dp2px(100);
                    }
                };
            }
        };
        TEXT_2_FOLD = sireCellType13;
        SireCellType sireCellType14 = new SireCellType("MEDIA", 13) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.MEDIA
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new C575900MbZ(parentView, getType(), R.layout.__res_0x7f0d1c62);
            }
        };
        MEDIA = sireCellType14;
        SireCellType sireCellType15 = new SireCellType("MEDIA_UI_NEW_STYLE", 14) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.MEDIA_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0MbW
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final void LJIJJ(Message currentMessage, RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                        C0MZL c0mzlGenerateCoverUrlModelWrapper = refHint.generateCoverUrlModelWrapper(currentMessage, null);
                        if (c0mzlGenerateCoverUrlModelWrapper == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("coverUrlModelRefWrapper is null when mediaSireCell updateRef");
                            sb.append(" msg->");
                            sb.append(currentMessage);
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                            return;
                        }
                        C0MZK.LIZ(this.j, this.k, c0mzlGenerateCoverUrlModelWrapper, "MediaSireCellNewStyle", SireCellNewStyleWithTextAndIcon.LJJIFFI(), SireCellNewStyleWithTextAndIcon.LJJI(), null, null);
                    }
                };
            }
        };
        MEDIA_UI_NEW_STYLE = sireCellType15;
        SireCellType sireCellType16 = new SireCellType("SHARED_ALBUM", 15) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHARED_ALBUM
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                SharedAlbumSireCell sharedAlbumSireCellLIZIZ = C1838840xqJ.LIZIZ.LIZLLL().LIZIZ(getType(), parentView);
                Intrinsics.checkNotNull(sharedAlbumSireCellLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCell");
                return sharedAlbumSireCellLIZIZ;
            }
        };
        SHARED_ALBUM = sireCellType16;
        SireCellType sireCellType17 = new SireCellType("MEDIA_FOLD", 16) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.MEDIA_FOLD
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new C575900MbZ(parentView, type) { // from class: X.0Mba
                    public DuxTextView k;

                    @Override // X.C575900MbZ, X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        DuxTextView duxTextView;
                        super.LJFF();
                        View view = this.d;
                        if (view != null) {
                            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
                        } else {
                            duxTextView = null;
                        }
                        this.k = duxTextView;
                    }

                    @Override // X.C575900MbZ
                    public final Pair<Integer, Integer> LJIL(RefMsgHint refMsgHint) {
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        int iDp2px = DuxUnitExtensionKt.dp2px(24);
                        return new Pair<>(Integer.valueOf(iDp2px), Integer.valueOf(iDp2px));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c63);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // X.C575900MbZ, X.AbstractC576280McB
                    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        super.LIZ(refMsgHint, c1702080uHj);
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(false);
                        DuxTextView duxTextView = this.k;
                        if (duxTextView != null) {
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, c0mysLIZ.LIZLLL));
                        }
                        View view = this.d;
                        if (view != null) {
                            view.setBackgroundResource(c0mysLIZ.LIZ);
                        }
                    }

                    @Override // X.C575900MbZ
                    public final void LJIJJLI(C0MZL urlModelWrapper, Pair<Integer, Integer> targetSize) {
                        Intrinsics.checkNotNullParameter(urlModelWrapper, "urlModelWrapper");
                        Intrinsics.checkNotNullParameter(targetSize, "targetSize");
                        super.LJIJJLI(urlModelWrapper, targetSize);
                        if (urlModelWrapper.LIZJ) {
                            DuxTextView duxTextView = this.k;
                            if (duxTextView != null) {
                                duxTextView.setText(R.string.__res_0x7f1146b9);
                                return;
                            }
                            return;
                        }
                        RefMsgHint refMsgHint = this.g;
                        if (refMsgHint != null && refMsgHint.getRefMsgType() == 77) {
                            DuxTextView duxTextView2 = this.k;
                            if (duxTextView2 == null) {
                                return;
                            }
                            duxTextView2.setText(R.string.__res_0x7f1146ba);
                            return;
                        }
                        DuxTextView duxTextView3 = this.k;
                        if (duxTextView3 == null) {
                            return;
                        }
                        duxTextView3.setText(R.string.__res_0x7f1146bb);
                    }
                };
            }
        };
        MEDIA_FOLD = sireCellType17;
        SireCellType sireCellType18 = new SireCellType("MEDIA_FOLD_UI_NEW_STYLE", 17) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.MEDIA_FOLD_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0McO
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final boolean LJIL() {
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final String LJJIIJZLJL(Message currentMessage, RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        String msgHint4RefMode = null;
                        if ((refMsgContent instanceof BaseContent) && refMsgContent != null) {
                            msgHint4RefMode = refMsgContent.getMsgHint4RefMode(2);
                        }
                        if (TextUtils.isEmpty(msgHint4RefMode)) {
                            return "[消息]";
                        }
                        if (msgHint4RefMode != null) {
                            return msgHint4RefMode;
                        }
                        return "";
                    }
                };
            }
        };
        MEDIA_FOLD_UI_NEW_STYLE = sireCellType18;
        SireCellType sireCellType19 = new SireCellType("SHOOT_TOGETHER", 18) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHOOT_TOGETHER
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new ShootTogetherSireCell(parentView, getType());
            }
        };
        SHOOT_TOGETHER = sireCellType19;
        SireCellType sireCellType20 = new SireCellType("NEW_SHOOT_TOGETHER", 19) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.NEW_SHOOT_TOGETHER
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new NewShootTogetherSireCell(parentView, getType());
            }
        };
        NEW_SHOOT_TOGETHER = sireCellType20;
        SireCellType sireCellType21 = new SireCellType("NEW_SHOOT_TOGETHER_UI_NEW_STYLE", 20) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.NEW_SHOOT_TOGETHER_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0MG3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final void LJIJJ(Message currentMessage, RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                        if (refHint.getRefMsgType() == 153) {
                            C0MG0.LIZ(this.e, refHint, new ALambdaS1000S0100000_13(this, 7));
                        } else {
                            if (refHint.getRefMsgType() != 141) {
                                return;
                            }
                            C0MG1.LIZ(refHint, this.e, new ALambdaS897S0100000_13(this, 372));
                        }
                    }
                };
            }
        };
        NEW_SHOOT_TOGETHER_UI_NEW_STYLE = sireCellType21;
        SireCellType sireCellType22 = new SireCellType("SHARE_USER_CARD_UI_NEW_STYLE", 21) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHARE_USER_CARD_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0MMj
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final void LJIJJ(Message currentMessage, RefMsgHint refHint) {
                        String uid;
                        IMUser iMUser;
                        UrlModel avatar;
                        GenericDraweeHierarchy hierarchy;
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        UrlModel avatar2 = null;
                        if (!(refMsgContent instanceof ShareUserContent)) {
                            refMsgContent = null;
                        }
                        ShareUserContent shareUserContent = (ShareUserContent) refMsgContent;
                        RemoteImageView remoteImageView = this.j;
                        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                            RoundingParams roundingParams = new RoundingParams();
                            roundingParams.setRoundAsCircle(true);
                            hierarchy.setRoundingParams(roundingParams);
                        }
                        Lazy lazy = RealTimeUpdateUtil.LIZ;
                        if (shareUserContent != null) {
                            uid = shareUserContent.getUid();
                        } else {
                            uid = null;
                        }
                        Object objLIZIZ = RealTimeUpdateUtil.LIZIZ(uid);
                        if (objLIZIZ instanceof IMUser) {
                            iMUser = (IMUser) objLIZIZ;
                        } else {
                            iMUser = null;
                        }
                        if (iMUser != null) {
                            if (shareUserContent != null) {
                                avatar = shareUserContent.getAvatar();
                            } else {
                                avatar = null;
                            }
                            if (!RealTimeUpdateUtil.LJFF(avatar, iMUser.getAvatarThumb())) {
                                ImFrescoHelper.LIZ(this.j, iMUser.getAvatarThumb(), "ShareUserViewHolder");
                                return;
                            }
                        }
                        RemoteImageView remoteImageView2 = this.j;
                        if (shareUserContent != null) {
                            avatar2 = shareUserContent.getAvatar();
                        }
                        ImFrescoHelper.LIZ(remoteImageView2, avatar2, "ShareUserViewHolder");
                    }
                };
            }
        };
        SHARE_USER_CARD_UI_NEW_STYLE = sireCellType22;
        SireCellType sireCellType23 = new SireCellType("SHARE_DSP_MUSIC_INFO_UI_NEW_STYLE", 22) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHARE_DSP_MUSIC_INFO_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new C576510McY(parentView, getType());
            }
        };
        SHARE_DSP_MUSIC_INFO_UI_NEW_STYLE = sireCellType23;
        SireCellType sireCellType24 = new SireCellType("SHARE_SIMPLE_MUSIC_INFO_UI_NEW_STYLE", 23) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHARE_SIMPLE_MUSIC_INFO_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0MIc
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final int LJJII(RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        return R.drawable.im_icon_share_challenge_default_opt;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final UrlModel LJJIII(RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        if (!(refMsgContent instanceof ShareMusicContent)) {
                            refMsgContent = null;
                        }
                        ShareMusicContent shareMusicContent = (ShareMusicContent) refMsgContent;
                        if (shareMusicContent == null) {
                            return null;
                        }
                        return shareMusicContent.getCoverThumb();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        SHARE_SIMPLE_MUSIC_INFO_UI_NEW_STYLE = sireCellType24;
        SireCellType sireCellType25 = new SireCellType("SHARE_CHAPTER_UI_NEW_STYLE", 24) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHARE_CHAPTER_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0MP0
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final UrlModel LJJIII(RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        if (!(refMsgContent instanceof ChapterShareContent)) {
                            refMsgContent = null;
                        }
                        ChapterShareContent chapterShareContent = (ChapterShareContent) refMsgContent;
                        if (chapterShareContent == null || chapterShareContent.getCoverUrl() == null) {
                            return null;
                        }
                        ImImageView imImageView = this.k;
                        if (imImageView != null) {
                            imImageView.setVisibility(0);
                        }
                        return chapterShareContent.getCoverUrl();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        SHARE_CHAPTER_UI_NEW_STYLE = sireCellType25;
        SireCellType sireCellType26 = new SireCellType("SHARE_MINI_APP_UI_NEW_STYLE", 25) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHARE_MINI_APP_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0McR
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final String LJJIIJ(RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        if (!(refMsgContent instanceof ShareMiniAppContent)) {
                            refMsgContent = null;
                        }
                        ShareMiniAppContent shareMiniAppContent = (ShareMiniAppContent) refMsgContent;
                        if (shareMiniAppContent == null) {
                            return null;
                        }
                        return shareMiniAppContent.getImageUrl();
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final int LJJII(RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        if (!(refMsgContent instanceof ShareMiniAppContent)) {
                            refMsgContent = null;
                        }
                        ShareMiniAppContent shareMiniAppContent = (ShareMiniAppContent) refMsgContent;
                        if (shareMiniAppContent != null && shareMiniAppContent.isGame()) {
                            return R.drawable.im_share_mini_game_cover;
                        }
                        return R.drawable.im_share_mini_app_cover;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        SHARE_MINI_APP_UI_NEW_STYLE = sireCellType26;
        SireCellType sireCellType27 = new SireCellType("SHARE_LOCATION_UI_NEW_STYLE", 26) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHARE_LOCATION_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0MIS
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final UrlModel LJJIII(RefMsgHint refHint) {
                        SharePoiContent sharePoiContent;
                        List<UrlModel> coverUrl;
                        List<UrlModel> coverUrl2;
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        if (!(refMsgContent instanceof BaseContent)) {
                            refMsgContent = null;
                        }
                        if (refMsgContent instanceof ShareLocationContent) {
                            ShareLocationContent.CoverInfo coverInfo = ((ShareLocationContent) refMsgContent).getCoverInfo();
                            if (coverInfo == null) {
                                return null;
                            }
                            return coverInfo.getResourceUrl();
                        }
                        if (!(refMsgContent instanceof SharePoiContent) || (coverUrl = (sharePoiContent = (SharePoiContent) refMsgContent).getCoverUrl()) == null || coverUrl.size() <= 0 || (coverUrl2 = sharePoiContent.getCoverUrl()) == null) {
                            return null;
                        }
                        return coverUrl2.get(0);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        SHARE_LOCATION_UI_NEW_STYLE = sireCellType27;
        SireCellType sireCellType28 = new SireCellType("COMMENT_PAGE_SHARE_UI_NEW_STYLE", 27) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.COMMENT_PAGE_SHARE_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0MNt
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final UrlModel LJJIII(RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        if (!(refMsgContent instanceof CommentPageReplyContent)) {
                            refMsgContent = null;
                        }
                        CommentPageReplyContent commentPageReplyContent = (CommentPageReplyContent) refMsgContent;
                        if (commentPageReplyContent == null) {
                            return null;
                        }
                        return commentPageReplyContent.getYszCoverUrl();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        COMMENT_PAGE_SHARE_UI_NEW_STYLE = sireCellType28;
        SireCellType sireCellType29 = new SireCellType("COMMENT_SHARE_SHARE_UI_NEW_STYLE", 28) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.COMMENT_SHARE_SHARE_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0MGW
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final UrlModel LJJIII(RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        if (!(refMsgContent instanceof CommentShareContent)) {
                            refMsgContent = null;
                        }
                        CommentShareContent commentShareContent = (CommentShareContent) refMsgContent;
                        if (commentShareContent == null) {
                            return null;
                        }
                        return commentShareContent.getCoverUrl();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        COMMENT_SHARE_SHARE_UI_NEW_STYLE = sireCellType29;
        SireCellType sireCellType30 = new SireCellType("BULLET_UI_NEW_STYLE", 29) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.BULLET_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0MGY
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final UrlModel LJJIII(RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        if (!(refMsgContent instanceof ImBulletViewContent)) {
                            refMsgContent = null;
                        }
                        ImBulletViewContent imBulletViewContent = (ImBulletViewContent) refMsgContent;
                        if (imBulletViewContent == null) {
                            return null;
                        }
                        return imBulletViewContent.getCoverUrl();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        BULLET_UI_NEW_STYLE = sireCellType30;
        SireCellType sireCellType31 = new SireCellType("FILE_UI_NEW_STYLE", 30) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.FILE_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0MG4
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon, X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        super.LJFF();
                        AhaUtil.Companion.getClass();
                        int iLIZ = C1865690yXc.LIZ(6.0f);
                        int iLIZ2 = C1865690yXc.LIZ(2.0f);
                        RemoteImageView remoteImageView = this.j;
                        if (remoteImageView != null) {
                            remoteImageView.setPadding(iLIZ, iLIZ2, iLIZ, iLIZ2);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final int LJJII(RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        if (!(refMsgContent instanceof FileContent)) {
                            refMsgContent = null;
                        }
                        return C0L1D.LIZJ((FileContent) refMsgContent);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        FILE_UI_NEW_STYLE = sireCellType31;
        SireCellType sireCellType32 = new SireCellType("TRANSFER_UI_NEW_STYLE", 31) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.TRANSFER_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0Mca
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        TRANSFER_UI_NEW_STYLE = sireCellType32;
        SireCellType sireCellType33 = new SireCellType("SHARE_LIVE_UI_NEW_STYLE", 32) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHARE_LIVE_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                C2249311Cu6 c2249311Cu6LJIILLIIL = PlatformAbility.LIZIZ.getLive().LJIILLIIL(parentView, getType());
                if (c2249311Cu6LJIILLIIL instanceof AbstractC576280McB) {
                    return c2249311Cu6LJIILLIIL;
                }
                return new C576500McX(parentView, getType());
            }
        };
        SHARE_LIVE_UI_NEW_STYLE = sireCellType33;
        SireCellType sireCellType34 = new SireCellType("EXCHANGE_REDPACKET", 33) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.EXCHANGE_REDPACKET
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new AbstractC576280McB(parentView, type) { // from class: X.0Ma5
                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                        DuxToast.showText(C1740710vI2.LIZJ(), "活动已结束");
                        C576790Md0.LJIIJ(this.f, this.g);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c5c);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        EXCHANGE_REDPACKET = sireCellType34;
        SireCellType sireCellType35 = new SireCellType("STORY_MEDIA", 34) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.STORY_MEDIA
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new StoryMediaSireCell(parentView, getType(), R.layout.__res_0x7f0d1c68);
            }
        };
        STORY_MEDIA = sireCellType35;
        SireCellType sireCellType36 = new SireCellType("STORY_MEDIA_UI_NEW_STYLE", 35) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.STORY_MEDIA_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new StoryMediaSireCellNewStyle(parentView, getType());
            }
        };
        STORY_MEDIA_UI_NEW_STYLE = sireCellType36;
        SireCellType sireCellType37 = new SireCellType("STORY_MEDIA_FOLD", 36) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.STORY_MEDIA_FOLD
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new StoryMediaSireCell(parentView, type) { // from class: X.0Mbe
                    public DuxTextView q;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCell
                    public final void LJIJJ(boolean z, RefMsgHint refMsgHint, Pair<Integer, Integer> targetSize) {
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        Intrinsics.checkNotNullParameter(targetSize, "targetSize");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCell, X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        DuxTextView duxTextView;
                        super.LJFF();
                        View view = this.d;
                        if (view != null) {
                            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
                        } else {
                            duxTextView = null;
                        }
                        this.q = duxTextView;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCell
                    public final Pair<Integer, Integer> LJIL(RefMsgHint refMsgHint) {
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        int iDp2px = DuxUnitExtensionKt.dp2px(24);
                        return new Pair<>(Integer.valueOf(iDp2px), Integer.valueOf(iDp2px));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c63);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCell, X.AbstractC576280McB
                    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        super.LIZ(refMsgHint, c1702080uHj);
                        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(false);
                        DuxTextView duxTextView = this.q;
                        if (duxTextView != null) {
                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, c0mysLIZ.LIZLLL));
                        }
                        View view = this.d;
                        if (view != null) {
                            view.setBackgroundResource(c0mysLIZ.LIZ);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.StoryMediaSireCell
                    public final void LJIJJLI(C0MZL urlModelWrapper, String callerId, Pair<Integer, Integer> targetSize, boolean z) {
                        Intrinsics.checkNotNullParameter(urlModelWrapper, "urlModelWrapper");
                        Intrinsics.checkNotNullParameter(callerId, "callerId");
                        Intrinsics.checkNotNullParameter(targetSize, "targetSize");
                        super.LJIJJLI(urlModelWrapper, callerId, targetSize, z);
                        if (urlModelWrapper.LIZJ) {
                            DuxTextView duxTextView = this.q;
                            if (duxTextView != null) {
                                duxTextView.setText(R.string.__res_0x7f1146b9);
                                return;
                            }
                            return;
                        }
                        DuxTextView duxTextView2 = this.q;
                        if (duxTextView2 == null) {
                            return;
                        }
                        duxTextView2.setText(R.string.__res_0x7f1146bb);
                    }
                };
            }
        };
        STORY_MEDIA_FOLD = sireCellType37;
        SireCellType sireCellType38 = new SireCellType("STORY_MEDIA_FOLD_UI_NEW_STYLE", 37) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.STORY_MEDIA_FOLD_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0Mbh
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final boolean LJIL() {
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final String LJJIIJZLJL(Message currentMessage, RefMsgHint refHint) {
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                        C0MZL c0mzlGenerateCoverUrlModelWrapper = refHint.generateCoverUrlModelWrapper(currentMessage, null);
                        if (c0mzlGenerateCoverUrlModelWrapper == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("urlModelWrap is null when StoryMediaSireCell updateRef");
                            sb.append(" message->");
                            sb.append(currentMessage);
                            IMLog.LIZJ(StringBuilderCache.release(sb));
                            return "[图片]";
                        }
                        if (c0mzlGenerateCoverUrlModelWrapper.LIZJ) {
                            return "[图片]";
                        }
                        return "[视频]";
                    }
                };
            }
        };
        STORY_MEDIA_FOLD_UI_NEW_STYLE = sireCellType38;
        SireCellType sireCellType39 = new SireCellType("AUDIO", 38) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.AUDIO
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new C1750890vYS(parentView, getType(), R.layout.__res_0x7f0d1c6c);
            }
        };
        AUDIO = sireCellType39;
        SireCellType sireCellType40 = new SireCellType("AUDIO_UI_NEW_STYLE", 39) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.AUDIO_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new AudioSireCellNewStyle(parentView, getType());
            }
        };
        AUDIO_UI_NEW_STYLE = sireCellType40;
        SireCellType sireCellType41 = new SireCellType("EMOJI", 40) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.EMOJI
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new EmojiSireCell(parentView, getType());
            }
        };
        EMOJI = sireCellType41;
        SireCellType sireCellType42 = new SireCellType("EMOJI_UI_NEW_STYLE", 41) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.EMOJI_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new SireCellNewStyleWithTextAndIcon(parentView, getType()) { // from class: X.0McS

                    /* renamed from: m, reason: collision with root package name */
                    public String f1802m;
                    public boolean n;

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final boolean LJIL() {
                        return this.n;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                        RefMsgHint refMsgHint = this.g;
                        EmojiContent emojiContent = null;
                        BaseContent baseContent = null;
                        if (refMsgHint != null) {
                            BaseContent refMsgContent = refMsgHint.getRefMsgContent();
                            if (refMsgContent instanceof EmojiContent) {
                                baseContent = refMsgContent;
                            }
                            emojiContent = (EmojiContent) baseContent;
                        }
                        int i = EmojiSireCell.o;
                        EmojiSireCell.Companion.LIZIZ(this.e, this.g, this.f, emojiContent, this.d);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, i, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                        this.n = true;
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final void LJIJJ(Message currentMessage, RefMsgHint refHint) {
                        EmojiContent emojiContent;
                        UrlModel url;
                        String emojiId;
                        String emojiId2;
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                        RemoteImageView remoteImageView = this.j;
                        if (remoteImageView != null) {
                            remoteImageView.setVisibility(0);
                        }
                        RefMsgHint refMsgHint = this.g;
                        String uri = null;
                        if (refMsgHint != null) {
                            BaseContent refMsgContent = refMsgHint.getRefMsgContent();
                            if (!(refMsgContent instanceof EmojiContent)) {
                                refMsgContent = null;
                            }
                            emojiContent = (EmojiContent) refMsgContent;
                            if (emojiContent != null) {
                                if (emojiContent.getEmojiId() != null) {
                                    if (emojiContent != null) {
                                        emojiId2 = emojiContent.getEmojiId();
                                    } else {
                                        emojiId2 = null;
                                    }
                                    if (Intrinsics.areEqual((Object) null, emojiId2)) {
                                        return;
                                    }
                                }
                                if (emojiContent != null) {
                                    if (emojiContent.getEmojiId() != null) {
                                        if (emojiContent != null) {
                                            emojiId = emojiContent.getEmojiId();
                                        } else {
                                            emojiId = null;
                                        }
                                        if (Intrinsics.areEqual((Object) null, emojiId)) {
                                            return;
                                        }
                                    }
                                    if (emojiContent != null && (url = emojiContent.getUrl()) != null && (uri = url.getUri()) != null && Intrinsics.areEqual(uri, this.f1802m)) {
                                        return;
                                    }
                                }
                            }
                        } else {
                            emojiContent = null;
                        }
                        this.f1802m = uri;
                        int i = EmojiSireCell.o;
                        if (!EmojiSireCell.Companion.LIZ(emojiContent, currentMessage, this.j, false, new ALambdaS1000S0100000_13(this, 5), AFLambdaS417S0000000_4.get$arr$(64), new ALambdaS897S0100000_13(this, 371))) {
                            RemoteImageView remoteImageView2 = this.j;
                            if (remoteImageView2 != null) {
                                remoteImageView2.setVisibility(8);
                            }
                            this.n = false;
                        }
                    }
                };
            }
        };
        EMOJI_UI_NEW_STYLE = sireCellType42;
        SireCellType sireCellType43 = new SireCellType("REF_FEED", 42) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.REF_FEED
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new AbstractC576280McB(parentView, type) { // from class: X.0Mbn
                    public static final List<Integer> o = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8301, 8302, 8304, 8305});
                    public LinearLayout i;
                    public C0MZJ j;
                    public SmartImageView k;
                    public DmtTextView l;

                    /* renamed from: m, reason: collision with root package name */
                    public RefContent f1800m;
                    public C576050Mbo n;

                    @Override // X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        SmartImageView smartImageView;
                        DmtTextView dmtTextView;
                        SmartImageView smartImageView2;
                        GenericDraweeHierarchy hierarchy;
                        super.LJFF();
                        View view = this.d;
                        LinearLayout linearLayout = null;
                        if (view != null) {
                            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3);
                        } else {
                            smartImageView = null;
                        }
                        this.k = smartImageView;
                        View view2 = this.d;
                        if (view2 != null) {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ct0);
                        } else {
                            dmtTextView = null;
                        }
                        this.l = dmtTextView;
                        View view3 = this.d;
                        if (view3 != null) {
                            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.pr5);
                        }
                        this.i = linearLayout;
                        View view4 = this.d;
                        if (view4 != null) {
                            this.j = new C0MZJ(view4);
                        }
                        if (ABIMExperienceOptPart1.LJFF() && (smartImageView2 = this.k) != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
                            hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(ABIMExperienceOptPart1.LJIIL()));
                        }
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                        Message currentMsg;
                        InterfaceC576170Mc0 interfaceC576170Mc0;
                        View contentView;
                        InterfaceC576170Mc0 interfaceC576170Mc02;
                        SessionInfo sessionInfo;
                        Integer numValueOf;
                        boolean zIsShareRefContent;
                        List listEmptyList;
                        Bundle bundleLIZLLL;
                        Message currentMsg2;
                        InterfaceC576170Mc0 interfaceC576170Mc03;
                        SessionInfo sessionInfo2;
                        String str;
                        String itemId;
                        Conversation conversationLJII;
                        String strLJIL;
                        String itemId2;
                        InterfaceC576170Mc0 interfaceC576170Mc04 = this.e;
                        if (interfaceC576170Mc04 != null && (currentMsg = interfaceC576170Mc04.getCurrentMsg()) != null && (interfaceC576170Mc0 = this.e) != null && (contentView = interfaceC576170Mc0.getContentView()) != null && (interfaceC576170Mc02 = this.e) != null && (sessionInfo = interfaceC576170Mc02.getSessionInfo()) != null) {
                            Context context = contentView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            AdapterController adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(context, "DelegateAdapter");
                            Context context2 = contentView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            AbstractC1714740uc9 abstractC1714740uc9 = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(context2, "message_model");
                            C576790Md0.LJIIJ(this.f, this.g);
                            RefContent refContent = this.f1800m;
                            ShareAwemeContent.PoiTrackParams poiTrackParams = null;
                            if (refContent != null) {
                                numValueOf = Integer.valueOf(refContent.getType());
                            } else {
                                numValueOf = null;
                            }
                            String str2 = "";
                            if (CollectionsKt___CollectionsKt.contains(o, numValueOf)) {
                                IIMChatRoomFlavorService iIMChatRoomFlavorServiceLIZLLL = DefaultChatRoomFlavorService.LIZLLL();
                                RefContent refContent2 = this.f1800m;
                                if (refContent2 != null) {
                                    itemId2 = refContent2.getItemId();
                                } else {
                                    itemId2 = null;
                                }
                                RefContent refContent3 = this.f1800m;
                                if (refContent3 != null) {
                                    refContent3.getCommentId();
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(currentMsg.getIndex());
                                sb.append("");
                                StringBuilderCache.release(sb);
                                BaseContent baseContentLIZ = C576640Mcl.LIZ(currentMsg);
                                if (baseContentLIZ instanceof RefContent) {
                                    ((RefContent) baseContentLIZ).isShareRefContent();
                                }
                                if (adapterController == null || adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY) == null) {
                                    CollectionsKt__CollectionsKt.emptyList();
                                }
                                C576050Mbo c576050Mbo = this.n;
                                if (c576050Mbo != null) {
                                    c576050Mbo.LIZLLL();
                                }
                                iIMChatRoomFlavorServiceLIZLLL.LIZ(itemId2, null);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(currentMsg.getIndex());
                                sb2.append("");
                                String strRelease = StringBuilderCache.release(sb2);
                                BaseContent baseContentLIZ2 = C576640Mcl.LIZ(currentMsg);
                                if (baseContentLIZ2 instanceof RefContent) {
                                    zIsShareRefContent = ((RefContent) baseContentLIZ2).isShareRefContent();
                                } else {
                                    zIsShareRefContent = false;
                                }
                                if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                C576050Mbo c576050Mbo2 = this.n;
                                if (c576050Mbo2 != null) {
                                    bundleLIZLLL = c576050Mbo2.LIZLLL();
                                } else {
                                    bundleLIZLLL = null;
                                }
                                C1732430v4g.LJ(contentView, currentMsg, strRelease, zIsShareRefContent, abstractC1714740uc9, sessionInfo, listEmptyList, bundleLIZLLL);
                            }
                            InterfaceC576170Mc0 interfaceC576170Mc05 = this.e;
                            if (interfaceC576170Mc05 != null && (currentMsg2 = interfaceC576170Mc05.getCurrentMsg()) != null && (interfaceC576170Mc03 = this.e) != null && (sessionInfo2 = interfaceC576170Mc03.getSessionInfo()) != null) {
                                boolean zIsGroupChat = sessionInfo2.isGroupChat();
                                if (!zIsGroupChat && (conversationLJII = C1723450uqC.LIZ().LJII(currentMsg2.getConversationId())) != null && (strLJIL = ConversationExtKt.LJIL(conversationLJII)) != null) {
                                    str2 = strLJIL;
                                }
                                String str3 = "chat_video_share_click";
                                if (zIsGroupChat) {
                                    str = "group";
                                } else {
                                    str = "private";
                                }
                                String str4 = "0";
                                String conversationId = currentMsg2.getConversationId();
                                String str5 = "share_video";
                                boolean zIsSelf = currentMsg2.isSelf();
                                String strValueOf = String.valueOf(currentMsg2.getMsgId());
                                RefContent refContent4 = this.f1800m;
                                if (refContent4 != null) {
                                    itemId = refContent4.getItemId();
                                } else {
                                    itemId = null;
                                }
                                String strValueOf2 = String.valueOf(currentMsg2.getSender());
                                RefContent refContent5 = this.f1800m;
                                if (refContent5 != null) {
                                    poiTrackParams = refContent5.getPoiTrackParams();
                                }
                                Boolean boolIsGraphicOrVideoSync = currentMsg2.isGraphicOrVideoSync();
                                Intrinsics.checkNotNullExpressionValue(boolIsGraphicOrVideoSync, "isGraphicOrVideoSync(...)");
                                C1750010vX2.LIZ(new C1750020vX3(str3, str, str4, conversationId, str5, zIsSelf, str2, strValueOf, itemId, strValueOf2, sessionInfo2, poiTrackParams, "0", boolIsGraphicOrVideoSync.booleanValue(), C575930Mbc.LIZIZ(currentMsg2), currentMsg2.getLocalExt().containsKey("l:story_mask_url"), C575930Mbc.LIZ(sessionInfo2), Boolean.valueOf(C575930Mbc.LIZLLL(currentMsg2)), null, C1732790v5G.LIZJ(currentMsg2), C1709040uSx.LJIILL(currentMsg2), 3145728));
                            }
                        }
                    }

                    @Override // X.AbstractC576280McB
                    public final String LJ(Message message) {
                        int sceneType;
                        String refUid;
                        RefContent refContent;
                        Intrinsics.checkNotNullParameter(message, "message");
                        String conversationId = message.getConversationId();
                        int conversationType = message.getConversationType();
                        RefContent refContent2 = this.f1800m;
                        if (refContent2 != null) {
                            sceneType = refContent2.getSceneType();
                        } else {
                            sceneType = 0;
                        }
                        boolean zIsSelf = message.isSelf();
                        String strValueOf = String.valueOf(message.getSender());
                        RefContent refContent3 = this.f1800m;
                        ExternalRefInfo externalRefInfo = null;
                        if (refContent3 != null) {
                            refUid = refContent3.getRefUid();
                        } else {
                            refUid = null;
                        }
                        String secSender = message.getSecSender();
                        secSender.toString();
                        Boolean boolValueOf = Boolean.valueOf(MsgExtKt.LIZIZ(message));
                        RefContent refContent4 = this.f1800m;
                        if (refContent4 != null) {
                            externalRefInfo = refContent4.getExternalRefInfo();
                        }
                        boolean z = true;
                        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
                        if (!(baseContentLJLIL instanceof RefContent) || (refContent = (RefContent) baseContentLJLIL) == null || !refContent.isNotes()) {
                            z = false;
                        }
                        return C1729600v07.LIZLLL(conversationId, conversationType, sceneType, zIsSelf, strValueOf, refUid, secSender, boolValueOf, externalRefInfo, z, false, MessageExtKt.LJI(message));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c65);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // X.AbstractC576280McB
                    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
                        RefContent refContent;
                        C576050Mbo c576050Mbo;
                        Message currentMsg;
                        final Message currentMsg2;
                        Message currentMsg3;
                        int iIntValue;
                        int iIntValue2;
                        final Message currentMsg4;
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        this.g = refMsgHint;
                        BaseContent refMsgContent = refMsgHint.getRefMsgContent();
                        String strLIZ = null;
                        if (refMsgContent instanceof RefContent) {
                            refContent = (RefContent) refMsgContent;
                        } else {
                            refContent = null;
                        }
                        this.f1800m = refContent;
                        if (refContent != null && refContent.isMentionCommentContent()) {
                            final RefContent refContent2 = this.f1800m;
                            InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
                            if (interfaceC576170Mc0 != null) {
                                currentMsg4 = interfaceC576170Mc0.getCurrentMsg();
                            } else {
                                currentMsg4 = null;
                            }
                            final View view = this.d;
                            c576050Mbo = new C576050Mbo(refContent2, currentMsg4, view) { // from class: X.0Mbp
                                public final RefContent LJFF;
                                public final Message LJI;
                                public final View LJII;

                                private final boolean LJ() {
                                    RefContent refContent3;
                                    String commentId;
                                    String localExtValue;
                                    RefContent refContent4 = this.LJFF;
                                    String commentContent = null;
                                    if (refContent4 != null) {
                                        commentContent = refContent4.getCommentContent();
                                    }
                                    if (commentContent == null || commentContent.length() == 0 || (refContent3 = this.LJFF) == null || (commentId = refContent3.getCommentId()) == null || commentId.length() == 0) {
                                        return false;
                                    }
                                    Message message = this.LJI;
                                    if (message == null || (localExtValue = message.getLocalExtValue("is_show_comment")) == null || localExtValue.length() == 0 || Boolean.parseBoolean(localExtValue)) {
                                        return true;
                                    }
                                    return false;
                                }

                                @Override // X.C576050Mbo
                                public final Bundle LIZLLL() {
                                    String commentId = null;
                                    if (LJ()) {
                                        Bundle bundle = new Bundle();
                                        RefContent refContent3 = this.LJFF;
                                        if (refContent3 != null) {
                                            commentId = refContent3.getCommentId();
                                        }
                                        bundle.putString("cid", commentId);
                                        bundle.putInt("comment_list_tab", 1);
                                        return bundle;
                                    }
                                    View view2 = this.LJII;
                                    if (view2 == null) {
                                        return null;
                                    }
                                    TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0LV8
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f11443f, 0, 12);
                                        }
                                    }, 1000L);
                                    return null;
                                }

                                /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
                                @Override // X.C576050Mbo
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final java.lang.String LIZ(com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r6) {
                                    /*
                                        r5 = this;
                                        java.lang.String r0 = "refMsgHint"
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                        boolean r0 = r5.LJ()
                                        if (r0 == 0) goto L84
                                        com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent r1 = r5.LJFF
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                                        java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                                        java.lang.String r0 = r1.getCommentContent()
                                        r2.append(r0)
                                        java.lang.Integer r4 = r1.getCommentType()
                                        r3 = 32
                                        if (r4 == 0) goto L81
                                        int r1 = r4.intValue()
                                        r0 = 4
                                        if (r1 != r0) goto L47
                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                        r1.append(r3)
                                        r0 = 2131838017(0x7f114441, float:1.9309245E38)
                                        java.lang.String r0 = X.C817760Vvn.LJFF(r0)
                                        r1.append(r0)
                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                    L3f:
                                        r2.append(r0)
                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                                        return r0
                                    L47:
                                        int r1 = r4.intValue()
                                        r0 = 3
                                        if (r1 != r0) goto L64
                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                        r1.append(r3)
                                        r0 = 2131838014(0x7f11443e, float:1.930924E38)
                                        java.lang.String r0 = X.C817760Vvn.LJFF(r0)
                                        r1.append(r0)
                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                        goto L3f
                                    L64:
                                        int r1 = r4.intValue()
                                        r0 = 2
                                        if (r1 != r0) goto L81
                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                        r1.append(r3)
                                        r0 = 2131838016(0x7f114440, float:1.9309243E38)
                                        java.lang.String r0 = X.C817760Vvn.LJFF(r0)
                                        r1.append(r0)
                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                        goto L3f
                                    L81:
                                        java.lang.String r0 = ""
                                        goto L3f
                                    L84:
                                        r0 = 2131838015(0x7f11443f, float:1.9309241E38)
                                        java.lang.String r0 = X.C817760Vvn.LJFF(r0)
                                        return r0
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C576060Mbp.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint):java.lang.String");
                                }

                                {
                                    super(refContent2, currentMsg4, view);
                                    this.LJFF = refContent2;
                                    this.LJI = currentMsg4;
                                    this.LJII = view;
                                }
                            };
                        } else {
                            RefContent refContent3 = this.f1800m;
                            if (refContent3 != null && refContent3.isShareRefContent()) {
                                final RefContent refContent4 = this.f1800m;
                                InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
                                if (interfaceC576170Mc02 != null) {
                                    currentMsg2 = interfaceC576170Mc02.getCurrentMsg();
                                } else {
                                    currentMsg2 = null;
                                }
                                final View view2 = this.d;
                                c576050Mbo = new C576050Mbo(refContent4, currentMsg2, view2) { // from class: X.0Mbq
                                    public final View LJFF;
                                    public final int LJI;
                                    public final int LJII;

                                    @Override // X.C576050Mbo
                                    public final String LIZ(RefMsgHint refMsgHint2) {
                                        Intrinsics.checkNotNullParameter(refMsgHint2, "refMsgHint");
                                        return null;
                                    }

                                    @Override // X.C576050Mbo
                                    public final Bundle LIZLLL() {
                                        return null;
                                    }

                                    @Override // X.C576050Mbo
                                    public final int LIZIZ() {
                                        return this.LJI;
                                    }

                                    @Override // X.C576050Mbo
                                    public final int LIZJ() {
                                        return this.LJII;
                                    }

                                    {
                                        this.LJFF = view2;
                                        AhaUtil.Companion.getClass();
                                        this.LJI = C1865690yXc.LIZ(224.0f);
                                        this.LJII = C1865690yXc.LIZ(168.0f);
                                    }
                                };
                            } else {
                                RefContent refContent5 = this.f1800m;
                                InterfaceC576170Mc0 interfaceC576170Mc03 = this.e;
                                if (interfaceC576170Mc03 != null) {
                                    currentMsg = interfaceC576170Mc03.getCurrentMsg();
                                } else {
                                    currentMsg = null;
                                }
                                c576050Mbo = new C576050Mbo(refContent5, currentMsg, this.d);
                            }
                        }
                        this.n = c576050Mbo;
                        InterfaceC576170Mc0 interfaceC576170Mc04 = this.e;
                        if (interfaceC576170Mc04 != null && interfaceC576170Mc04.isMsgSender()) {
                            View view3 = this.d;
                            if (view3 != null) {
                                LayoutParamsExtKt.setLayoutGravity(view3, 8388613);
                            }
                            LinearLayout linearLayout = this.i;
                            if (linearLayout != null) {
                                linearLayout.setGravity(8388613);
                            }
                        } else {
                            View view4 = this.d;
                            if (view4 != null) {
                                LayoutParamsExtKt.setLayoutGravity(view4, 8388611);
                            }
                            LinearLayout linearLayout2 = this.i;
                            if (linearLayout2 != null) {
                                linearLayout2.setGravity(8388611);
                            }
                        }
                        InterfaceC576170Mc0 interfaceC576170Mc05 = this.e;
                        if (interfaceC576170Mc05 != null && (currentMsg3 = interfaceC576170Mc05.getCurrentMsg()) != null) {
                            C1732790v5G.LIZ.getClass();
                            if (!TextUtils.isEmpty(C1732790v5G.LJ(currentMsg3))) {
                                String strLJ = C1732790v5G.LJ(currentMsg3);
                                if (strLJ == null) {
                                    strLJ = "";
                                }
                                refMsgHint.setContent(strLJ);
                            }
                            C0MZL c0mzlGenerateCoverUrlModelWrapper = refMsgHint.generateCoverUrlModelWrapper(currentMsg3, null);
                            if (c0mzlGenerateCoverUrlModelWrapper == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("coverUrlModelRefWrapper is null when refContentSireCell updateRef");
                                sb.append(" msg->");
                                sb.append(currentMsg3);
                                IMLog.LIZJ(StringBuilderCache.release(sb));
                                return;
                            }
                            c0mzlGenerateCoverUrlModelWrapper.LJFF = false;
                            int i = C558920LpH.LIZ;
                            Pair<Integer, Integer> pairLJFF = MediaViewSizeHelper.LJFF(refMsgHint);
                            C0MZJ c0mzj = this.j;
                            if (c0mzj != null) {
                                C576050Mbo c576050Mbo2 = this.n;
                                if (c576050Mbo2 != null) {
                                    iIntValue = c576050Mbo2.LIZJ();
                                } else {
                                    iIntValue = pairLJFF.getFirst().intValue();
                                }
                                C576050Mbo c576050Mbo3 = this.n;
                                if (c576050Mbo3 != null) {
                                    iIntValue2 = c576050Mbo3.LIZIZ();
                                } else {
                                    iIntValue2 = pairLJFF.getSecond().intValue();
                                }
                                c0mzj.LIZ(c0mzlGenerateCoverUrlModelWrapper, iIntValue, iIntValue2, "RefContentSireCell", false, null, null, null, null);
                            }
                            C576050Mbo c576050Mbo4 = this.n;
                            if (c576050Mbo4 != null) {
                                strLIZ = c576050Mbo4.LIZ(refMsgHint);
                            }
                            SmartImageView smartImageView = this.k;
                            if (smartImageView != null && ViewExtensionsKt.isVisibile(smartImageView)) {
                                DmtTextView dmtTextView = this.l;
                                if (dmtTextView != null) {
                                    C1707880uR5.LJFF(dmtTextView);
                                }
                                if (strLIZ != null && strLIZ.length() != 0) {
                                    DmtTextView dmtTextView2 = this.l;
                                    if (dmtTextView2 == null) {
                                        return;
                                    }
                                    C1707880uR5.LJFF(dmtTextView2);
                                    dmtTextView2.setText(strLIZ);
                                    EmojiViewHelper.LJII(dmtTextView2, "RefContentSireCell.bindComment", "chat_room_msg");
                                    return;
                                }
                                DmtTextView dmtTextView3 = this.l;
                                if (dmtTextView3 == null) {
                                    return;
                                }
                                C1707880uR5.LIZLLL(dmtTextView3);
                                return;
                            }
                            DmtTextView dmtTextView4 = this.l;
                            if (dmtTextView4 == null) {
                                return;
                            }
                            C1707880uR5.LIZLLL(dmtTextView4);
                        }
                    }
                };
            }
        };
        REF_FEED = sireCellType43;
        SireCellType sireCellType44 = new SireCellType("EXTERNAL_REF_FEED", 43) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.EXTERNAL_REF_FEED
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new AbstractC576280McB(parentView, type) { // from class: X.0Mbt
                    public static final List<Integer> o = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8301, 8302, 8304, 8305});
                    public LinearLayout i;
                    public C0MZJ j;
                    public SmartImageView k;
                    public DmtTextView l;

                    /* renamed from: m, reason: collision with root package name */
                    public ExternalRefInfo f1801m;
                    public C576110Mbu n;

                    @Override // X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        SmartImageView smartImageView;
                        DmtTextView dmtTextView;
                        SmartImageView smartImageView2;
                        GenericDraweeHierarchy hierarchy;
                        super.LJFF();
                        View view = this.d;
                        LinearLayout linearLayout = null;
                        if (view != null) {
                            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3);
                        } else {
                            smartImageView = null;
                        }
                        this.k = smartImageView;
                        View view2 = this.d;
                        if (view2 != null) {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ct0);
                        } else {
                            dmtTextView = null;
                        }
                        this.l = dmtTextView;
                        View view3 = this.d;
                        if (view3 != null) {
                            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.pr5);
                        }
                        this.i = linearLayout;
                        View view4 = this.d;
                        if (view4 != null) {
                            this.j = new C0MZJ(view4);
                        }
                        if (ABIMExperienceOptPart1.LJFF() && (smartImageView2 = this.k) != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
                            hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(ABIMExperienceOptPart1.LJIIL()));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                        Message currentMsg;
                        InterfaceC576170Mc0 interfaceC576170Mc0;
                        View contentView;
                        InterfaceC576170Mc0 interfaceC576170Mc02;
                        SessionInfo sessionInfo;
                        Integer numValueOf;
                        List listEmptyList;
                        Bundle bundleLIZLLL;
                        Message currentMsg2;
                        InterfaceC576170Mc0 interfaceC576170Mc03;
                        SessionInfo sessionInfo2;
                        String str;
                        Conversation conversationLJII;
                        String strLJIL;
                        String itemId;
                        InterfaceC576170Mc0 interfaceC576170Mc04 = this.e;
                        if (interfaceC576170Mc04 != null && (currentMsg = interfaceC576170Mc04.getCurrentMsg()) != null && (interfaceC576170Mc0 = this.e) != null && (contentView = interfaceC576170Mc0.getContentView()) != null && (interfaceC576170Mc02 = this.e) != null && (sessionInfo = interfaceC576170Mc02.getSessionInfo()) != null) {
                            Context context = contentView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            AdapterController adapterController = (AdapterController) InjectionViewModelKt.LIZIZ(context, "DelegateAdapter");
                            Context context2 = contentView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            AbstractC1714740uc9 abstractC1714740uc9 = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(context2, "message_model");
                            C576790Md0.LJIIJ(this.f, this.g);
                            ExternalRefInfo externalRefInfo = this.f1801m;
                            String itemId2 = null;
                            if (externalRefInfo != null) {
                                numValueOf = Integer.valueOf(externalRefInfo.getAweType());
                            } else {
                                numValueOf = null;
                            }
                            String str2 = "";
                            if (CollectionsKt___CollectionsKt.contains(o, numValueOf)) {
                                IIMChatRoomFlavorService iIMChatRoomFlavorServiceLIZLLL = DefaultChatRoomFlavorService.LIZLLL();
                                ExternalRefInfo externalRefInfo2 = this.f1801m;
                                if (externalRefInfo2 != null) {
                                    itemId = externalRefInfo2.getItemId();
                                } else {
                                    itemId = null;
                                }
                                ExternalRefInfo externalRefInfo3 = this.f1801m;
                                if (externalRefInfo3 != null) {
                                    externalRefInfo3.getCommentId();
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(currentMsg.getIndex());
                                sb.append("");
                                StringBuilderCache.release(sb);
                                if (adapterController == null || adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY) == null) {
                                    CollectionsKt__CollectionsKt.emptyList();
                                }
                                C576110Mbu c576110Mbu = this.n;
                                if (c576110Mbu != null) {
                                    c576110Mbu.LIZLLL();
                                }
                                iIMChatRoomFlavorServiceLIZLLL.LIZ(itemId, null);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(currentMsg.getIndex());
                                sb2.append("");
                                String strRelease = StringBuilderCache.release(sb2);
                                if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                C576110Mbu c576110Mbu2 = this.n;
                                if (c576110Mbu2 != null) {
                                    bundleLIZLLL = c576110Mbu2.LIZLLL();
                                } else {
                                    bundleLIZLLL = null;
                                }
                                C1732430v4g.LJFF(contentView, currentMsg, strRelease, false, abstractC1714740uc9, sessionInfo, listEmptyList, bundleLIZLLL, false, true, null);
                            }
                            InterfaceC576170Mc0 interfaceC576170Mc05 = this.e;
                            if (interfaceC576170Mc05 != null && (currentMsg2 = interfaceC576170Mc05.getCurrentMsg()) != null && (interfaceC576170Mc03 = this.e) != null && (sessionInfo2 = interfaceC576170Mc03.getSessionInfo()) != null) {
                                boolean zIsGroupChat = sessionInfo2.isGroupChat();
                                if (!zIsGroupChat && (conversationLJII = C1723450uqC.LIZ().LJII(currentMsg2.getConversationId())) != null && (strLJIL = ConversationExtKt.LJIL(conversationLJII)) != null) {
                                    str2 = strLJIL;
                                }
                                String str3 = "chat_video_share_click";
                                if (zIsGroupChat) {
                                    str = "group";
                                } else {
                                    str = "private";
                                }
                                String str4 = "0";
                                String conversationId = currentMsg2.getConversationId();
                                String str5 = "share_video";
                                boolean zIsSelf = currentMsg2.isSelf();
                                String strValueOf = String.valueOf(currentMsg2.getMsgId());
                                ExternalRefInfo externalRefInfo4 = this.f1801m;
                                if (externalRefInfo4 != null) {
                                    itemId2 = externalRefInfo4.getItemId();
                                }
                                Boolean boolIsGraphicOrVideoSync = currentMsg2.isGraphicOrVideoSync();
                                Intrinsics.checkNotNullExpressionValue(boolIsGraphicOrVideoSync, "isGraphicOrVideoSync(...)");
                                C1750010vX2.LIZ(new C1750020vX3(str3, str, str4, conversationId, str5, zIsSelf, str2, strValueOf, itemId2, String.valueOf(currentMsg2.getSender()), sessionInfo2, null, "0", boolIsGraphicOrVideoSync.booleanValue(), C575930Mbc.LIZIZ(currentMsg2), currentMsg2.getLocalExt().containsKey("l:story_mask_url"), C575930Mbc.LIZ(sessionInfo2), Boolean.valueOf(C575930Mbc.LIZLLL(currentMsg2)), 0 == true ? 1 : 0, C1732790v5G.LIZJ(currentMsg2), C1709040uSx.LJIILL(currentMsg2), 3145728));
                            }
                        }
                    }

                    @Override // X.AbstractC576280McB
                    public final String LJ(Message message) {
                        int sceneType;
                        String refUid;
                        Intrinsics.checkNotNullParameter(message, "message");
                        String conversationId = message.getConversationId();
                        int conversationType = message.getConversationType();
                        ExternalRefInfo externalRefInfo = this.f1801m;
                        boolean zIsNotes = false;
                        if (externalRefInfo != null) {
                            sceneType = externalRefInfo.getSceneType();
                        } else {
                            sceneType = 0;
                        }
                        boolean zIsSelfStrictly = message.isSelfStrictly();
                        String strValueOf = String.valueOf(message.getSender());
                        ExternalRefInfo externalRefInfo2 = this.f1801m;
                        if (externalRefInfo2 != null) {
                            refUid = externalRefInfo2.getRefUid();
                        } else {
                            refUid = null;
                        }
                        String secSender = message.getSecSender();
                        secSender.toString();
                        Boolean boolValueOf = Boolean.valueOf(MsgExtKt.LIZIZ(message));
                        ExternalRefInfo externalRefInfo3 = this.f1801m;
                        if (externalRefInfo3 != null) {
                            zIsNotes = externalRefInfo3.isNotes();
                        }
                        return C1729600v07.LIZLLL(conversationId, conversationType, sceneType, zIsSelfStrictly, strValueOf, refUid, secSender, boolValueOf, externalRefInfo3, zIsNotes, false, MessageExtKt.LJI(message));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c65);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:91:0x016d  */
                    @Override // X.AbstractC576280McB
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r20, X.C1702080uHj r21) {
                        /*
                            Method dump skipped, instructions count: 375
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C576100Mbt.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint, X.0uHj):void");
                    }
                };
            }
        };
        EXTERNAL_REF_FEED = sireCellType44;
        SireCellType sireCellType45 = new SireCellType("EXTERNAL_REF_MATE_APPLY", 44) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.EXTERNAL_REF_MATE_APPLY
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new AbstractC576280McB(parentView, type) { // from class: X.0Mc8
                    public static final /* synthetic */ int i = 0;

                    @Override // X.AbstractC576280McB
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LIZLLL() {
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LJI() {
                        return false;
                    }

                    @Override // X.AbstractC576280McB
                    public final int LJIIJ() {
                        return 0;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                    }

                    @Override // X.AbstractC576280McB
                    public final int LJIILJJIL(boolean z) {
                        return 8388611;
                    }

                    @Override // X.AbstractC576280McB
                    public final int LJIJI(boolean z) {
                        return 8388611;
                    }

                    @Override // X.AbstractC576280McB
                    public final int LJIIJJI() {
                        InterfaceC576230Mc6.LJIIL.getClass();
                        return C576220Mc5.LIZIZ;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
                    @Override // X.AbstractC576280McB
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.String LJ(com.bytedance.im.core.model.Message r15) {
                        /*
                            r14 = this;
                            java.lang.String r0 = "message"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                            java.lang.String r2 = r15.getConversationId()
                            int r3 = r15.getConversationType()
                            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r0 = r14.g
                            if (r0 == 0) goto L69
                            com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo r0 = r0.getExternalRefInfo()
                            if (r0 == 0) goto L69
                            int r4 = r0.getSceneType()
                        L1b:
                            boolean r5 = r15.isSelfStrictly()
                            long r0 = r15.getSender()
                            java.lang.String r6 = java.lang.String.valueOf(r0)
                            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r0 = r14.g
                            r10 = 0
                            if (r0 == 0) goto L67
                            com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo r0 = r0.getExternalRefInfo()
                            if (r0 == 0) goto L67
                            java.lang.String r7 = r0.getRefUid()
                        L36:
                            java.lang.String r8 = r15.getSecSender()
                            boolean r0 = com.bytedance.im.core.utils.MsgExtKt.LIZIZ(r15)
                            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
                            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r0 = r14.g
                            if (r0 == 0) goto L4a
                            com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo r10 = r0.getExternalRefInfo()
                        L4a:
                            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r0 = r14.g
                            if (r0 == 0) goto L65
                            com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo r0 = r0.getExternalRefInfo()
                            if (r0 == 0) goto L65
                            boolean r0 = r0.isNotes()
                            r11 = 1
                            if (r0 != r11) goto L65
                        L5b:
                            boolean r13 = com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt.LJI(r15)
                            r12 = 0
                            java.lang.String r0 = X.C1729600v07.LIZLLL(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                            return r0
                        L65:
                            r11 = 0
                            goto L5b
                        L67:
                            r7 = r10
                            goto L36
                        L69:
                            r4 = 0
                            goto L1b
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C576250Mc8.LJ(com.bytedance.im.core.model.Message):java.lang.String");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c60);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // X.AbstractC576280McB
                    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
                        List<String> listEmptyList;
                        ViewGroup viewGroup;
                        String conversationId;
                        Boolean boolValueOf;
                        String strLIZ;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        int i2;
                        TextView textView;
                        TextView textView2;
                        boolean z;
                        C581270MkE c581270MkEStyleConfigOverlay;
                        C580020MiD c580020MiD;
                        MateApplyInfo mateApplyInfo;
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        this.g = refMsgHint;
                        ExternalRefInfo externalRefInfo = refMsgHint.getExternalRefInfo();
                        Context context = null;
                        if (externalRefInfo == null || (mateApplyInfo = externalRefInfo.getMateApplyInfo()) == null || (listEmptyList = mateApplyInfo.getApplyMessages()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        View view = this.d;
                        if (view != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a2e)) != null) {
                            Message currentMsg = refMsgHint.getCurrentMsg();
                            if (currentMsg != null) {
                                conversationId = currentMsg.getConversationId();
                            } else {
                                conversationId = null;
                            }
                            Message currentMsg2 = refMsgHint.getCurrentMsg();
                            if (currentMsg2 != null) {
                                boolValueOf = Boolean.valueOf(MessageExtKt.LJI(currentMsg2));
                            } else {
                                boolValueOf = null;
                            }
                            String strLIZ2 = C576270McA.LIZ(conversationId, boolValueOf, refMsgHint.getExternalRefInfo());
                            if (strLIZ2 != null) {
                                InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
                                if (interfaceC576170Mc0 != null && (c581270MkEStyleConfigOverlay = interfaceC576170Mc0.styleConfigOverlay()) != null && (c580020MiD = c581270MkEStyleConfigOverlay.LIZJ) != null && c580020MiD.LIZLLL.invoke(null).booleanValue()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                strLIZ = IMUserExtKt.LIZ(strLIZ2, z);
                            } else {
                                strLIZ = null;
                            }
                            Context context2 = this.f;
                            int iLIZ = C1743720vMt.LIZ(ZoomUtils.LJI(context2, -26), context2, false);
                            if (listEmptyList.size() < viewGroup.getChildCount()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(viewGroup, listEmptyList.size(), viewGroup.getChildCount() - listEmptyList.size());
                            } else if (listEmptyList.size() > viewGroup.getChildCount()) {
                                int size = listEmptyList.size() - viewGroup.getChildCount();
                                for (int i3 = 0; i3 < size; i3++) {
                                    DmtTextView dmtTextView = new DmtTextView(this.f);
                                    dmtTextView.setMaxLines(SettingsMateApplyConfig.LIZ().LIZIZ());
                                    dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                                    dmtTextView.setMaxWidth(iLIZ);
                                    dmtTextView.setTextSize(1, 14.0f);
                                    Intrinsics.checkNotNullExpressionValue(dmtTextView.getContext(), "getContext(...)");
                                    dmtTextView.setLineSpacing(ZoomUtils.LJI(r1, 4), 1.0f);
                                    Context context3 = dmtTextView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                    int iLJI = ZoomUtils.LJI(context3, 6);
                                    Context context4 = dmtTextView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                    dmtTextView.setPadding(iLJI, 0, ZoomUtils.LJI(context4, 16), 0);
                                    viewGroup.addView(dmtTextView, new LinearLayout.LayoutParams(-2, -2));
                                }
                            }
                            int childCount = viewGroup.getChildCount();
                            for (int i4 = 0; i4 < childCount; i4++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i4);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DmtTextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(strLIZ);
                                    sb.append(": ");
                                    sb.append((String) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, i4));
                                    textView2.setText(StringBuilderCache.release(sb));
                                }
                            }
                            View view2 = this.d;
                            if (view2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0ds_res_0x7f0aabfc);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            }
                            InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
                            if (interfaceC576170Mc02 != null) {
                                C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(interfaceC576170Mc02.isMsgSender());
                                if (interfaceC576170Mc02.getHighLight()) {
                                    i2 = c0mysLIZ.LJJIIJZLJL;
                                } else {
                                    i2 = c0mysLIZ.LJ;
                                }
                                int childCount2 = viewGroup.getChildCount();
                                for (int i5 = 0; i5 < childCount2; i5++) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i5);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "getChildAt(...)");
                                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof DmtTextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f, i2));
                                    }
                                }
                                if (interfaceC576170Mc02.getHighLight()) {
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(c0mysLIZ.LJJIIZ);
                                    }
                                } else {
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
                                    }
                                    Drawable drawableLIZ = C576210Mc4.LIZ(context, c0mysLIZ, interfaceC576170Mc02);
                                    if (drawableLIZ != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundDrawable(drawableLIZ);
                                    }
                                }
                                C576160Mbz.LJFF(interfaceC576170Mc02);
                                C576160Mbz.LIZLLL(interfaceC576170Mc02, c1702080uHj);
                            }
                        }
                    }
                };
            }
        };
        EXTERNAL_REF_MATE_APPLY = sireCellType45;
        SireCellType sireCellType46 = new SireCellType("EXTERNAL_REF_MATE_APPLY_2", 45) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.EXTERNAL_REF_MATE_APPLY_2
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new AbstractC576280McB(parentView, type) { // from class: X.0Mc9
                    public final C0MYS i;

                    @Override // X.AbstractC576280McB
                    public final boolean LIZJ() {
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                    }

                    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
                    @Override // X.AbstractC576280McB
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.String LJ(com.bytedance.im.core.model.Message r15) {
                        /*
                            r14 = this;
                            java.lang.String r0 = "message"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                            java.lang.String r2 = r15.getConversationId()
                            int r3 = r15.getConversationType()
                            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r0 = r14.g
                            if (r0 == 0) goto L69
                            com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo r0 = r0.getExternalRefInfo()
                            if (r0 == 0) goto L69
                            int r4 = r0.getSceneType()
                        L1b:
                            boolean r5 = r15.isSelfStrictly()
                            long r0 = r15.getSender()
                            java.lang.String r6 = java.lang.String.valueOf(r0)
                            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r0 = r14.g
                            r10 = 0
                            if (r0 == 0) goto L67
                            com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo r0 = r0.getExternalRefInfo()
                            if (r0 == 0) goto L67
                            java.lang.String r7 = r0.getRefUid()
                        L36:
                            java.lang.String r8 = r15.getSecSender()
                            boolean r0 = com.bytedance.im.core.utils.MsgExtKt.LIZIZ(r15)
                            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
                            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r0 = r14.g
                            if (r0 == 0) goto L4a
                            com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo r10 = r0.getExternalRefInfo()
                        L4a:
                            com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r0 = r14.g
                            if (r0 == 0) goto L65
                            com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo r0 = r0.getExternalRefInfo()
                            if (r0 == 0) goto L65
                            boolean r0 = r0.isNotes()
                            r11 = 1
                            if (r0 != r11) goto L65
                        L5b:
                            boolean r13 = com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt.LJI(r15)
                            r12 = 0
                            java.lang.String r0 = X.C1729600v07.LIZLLL(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                            return r0
                        L65:
                            r11 = 0
                            goto L5b
                        L67:
                            r7 = r10
                            goto L36
                        L69:
                            r4 = 0
                            goto L1b
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C576260Mc9.LJ(com.bytedance.im.core.model.Message):java.lang.String");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c61);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                        this.i = MessageCellStyleHelper.LIZ(false);
                    }

                    @Override // X.AbstractC576280McB
                    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
                        List<String> listEmptyList;
                        ViewGroup viewGroup;
                        String conversationId;
                        Boolean boolValueOf;
                        TextView textView;
                        boolean z;
                        C581270MkE c581270MkEStyleConfigOverlay;
                        C580020MiD c580020MiD;
                        MateApplyInfo mateApplyInfo;
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        this.g = refMsgHint;
                        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
                        if (interfaceC576170Mc0 != null && interfaceC576170Mc0.isWallpaperFinalSet()) {
                            View view = this.d;
                            if (view != null) {
                                view.setBackgroundResource(this.i.LIZJ);
                            }
                        } else {
                            View view2 = this.d;
                            if (view2 != null) {
                                view2.setBackgroundResource(this.i.LIZ);
                            }
                        }
                        ExternalRefInfo externalRefInfo = refMsgHint.getExternalRefInfo();
                        String strLIZ = null;
                        if (externalRefInfo == null || (mateApplyInfo = externalRefInfo.getMateApplyInfo()) == null || (listEmptyList = mateApplyInfo.getApplyMessages()) == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        View view3 = this.d;
                        if (view3 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.a2e)) != null) {
                            Message currentMsg = refMsgHint.getCurrentMsg();
                            if (currentMsg != null) {
                                conversationId = currentMsg.getConversationId();
                            } else {
                                conversationId = null;
                            }
                            Message currentMsg2 = refMsgHint.getCurrentMsg();
                            if (currentMsg2 != null) {
                                boolValueOf = Boolean.valueOf(MessageExtKt.LJI(currentMsg2));
                            } else {
                                boolValueOf = null;
                            }
                            String strLIZ2 = C576270McA.LIZ(conversationId, boolValueOf, refMsgHint.getExternalRefInfo());
                            if (strLIZ2 != null) {
                                InterfaceC576170Mc0 interfaceC576170Mc02 = this.e;
                                if (interfaceC576170Mc02 != null && (c581270MkEStyleConfigOverlay = interfaceC576170Mc02.styleConfigOverlay()) != null && (c580020MiD = c581270MkEStyleConfigOverlay.LIZJ) != null && c580020MiD.LIZLLL.invoke(null).booleanValue()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                strLIZ = IMUserExtKt.LIZ(strLIZ2, z);
                            }
                            int iLIZ = C1743720vMt.LIZ(0, this.f, false) - ((int) (this.f.getResources().getDimension(R.dimen.__res_0x7f0706d2) + this.f.getResources().getDimension(R.dimen.__res_0x7f0706d1)));
                            if (listEmptyList.size() < viewGroup.getChildCount()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(viewGroup, listEmptyList.size(), viewGroup.getChildCount() - listEmptyList.size());
                            } else if (listEmptyList.size() > viewGroup.getChildCount()) {
                                int size = listEmptyList.size() - viewGroup.getChildCount();
                                for (int i = 0; i < size; i++) {
                                    DmtTextView dmtTextView = new DmtTextView(this.f);
                                    dmtTextView.setMaxLines(SettingsMateApplyConfig.LIZ().LIZIZ());
                                    dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                                    dmtTextView.setMaxWidth(iLIZ);
                                    dmtTextView.setTextSize(1, 14.0f);
                                    Intrinsics.checkNotNullExpressionValue(dmtTextView.getContext(), "getContext(...)");
                                    dmtTextView.setLineSpacing(ZoomUtils.LJI(r1, 4), 1.0f);
                                    Context context = dmtTextView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    int iLJI = ZoomUtils.LJI(context, 16);
                                    Context context2 = dmtTextView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                    dmtTextView.setPadding(iLJI, 0, ZoomUtils.LJI(context2, 16), 0);
                                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextPrimary));
                                    viewGroup.addView(dmtTextView, new LinearLayout.LayoutParams(-2, -2));
                                }
                            }
                            int childCount = viewGroup.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DmtTextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(strLIZ);
                                    sb.append(": ");
                                    sb.append((String) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, i2));
                                    textView.setText(StringBuilderCache.release(sb));
                                }
                            }
                        }
                    }
                };
            }
        };
        EXTERNAL_REF_MATE_APPLY_2 = sireCellType46;
        SireCellType sireCellType47 = new SireCellType("FIRE_GO", 46) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.FIRE_GO
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new C576590Mcg(parentView, getType());
            }
        };
        FIRE_GO = sireCellType47;
        SireCellType sireCellType48 = new SireCellType("RED_PACKET_UI_NEW_STYLE", 47) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.RED_PACKET_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0McP
                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                        Context context;
                        super.LJIILIIL();
                        RemoteImageView remoteImageView = this.j;
                        if (remoteImageView != null) {
                            context = remoteImageView.getContext();
                        } else {
                            context = null;
                        }
                        C576430McQ.LIZ(context, this.g);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final void LJIJJ(Message currentMessage, RefMsgHint refHint) {
                        BaseRedPacketContent baseRedPacketContent;
                        GenericDraweeHierarchy hierarchy;
                        Intrinsics.checkNotNullParameter(refHint, "refHint");
                        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
                        BaseContent refMsgContent = refHint.getRefMsgContent();
                        if ((refMsgContent instanceof BaseRedPacketContent) && (baseRedPacketContent = (BaseRedPacketContent) refMsgContent) != null) {
                            RemoteImageView remoteImageView = this.j;
                            if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                                hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(SireCellNewStyleWithTextAndIcon.LJJ()));
                            }
                            if (StringUtilKt.isNotNullOrEmpty(baseRedPacketContent.getCoverUrl())) {
                                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.j);
                                frescoLoadParams.LIZLLL = baseRedPacketContent.getCoverUrl();
                                frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
                                frescoLoadParams.LJJIIJ = ResUtilKt.getDrawable(R.drawable.im_red_packet_cover_default);
                                frescoLoadParams.setCallerId("cause_-sire");
                                ImFrescoHelper.loadFresco(frescoLoadParams);
                                return;
                            }
                            if (StringUtilKt.isNotNullOrEmpty(baseRedPacketContent.getCoverId())) {
                                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                InterfaceC1731900v3p awemeFund = platformAbility.getAwemeFund();
                                RemoteImageView remoteImageView2 = this.j;
                                String coverId = baseRedPacketContent.getCoverId();
                                platformAbility.getAwemeFund().LJIILJJIL();
                                awemeFund.LJJIII(remoteImageView2, coverId, "im_red_packet_cover.png");
                                return;
                            }
                            FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(this.j);
                            frescoLoadParams2.LJ = R.drawable.im_red_packet_cover_default;
                            frescoLoadParams2.LJFF = SireCellNewStyleWithTextAndIcon.LJJIFFI();
                            frescoLoadParams2.LJI = SireCellNewStyleWithTextAndIcon.LJJI();
                            frescoLoadParams2.setConfig(Bitmap.Config.RGB_565);
                            frescoLoadParams2.setCallerId("cause_-sire");
                            ImFrescoHelper.loadFresco(frescoLoadParams2);
                            return;
                        }
                        RemoteImageView remoteImageView3 = this.j;
                        if (remoteImageView3 == null) {
                            return;
                        }
                        remoteImageView3.setVisibility(8);
                    }
                };
            }
        };
        RED_PACKET_UI_NEW_STYLE = sireCellType48;
        SireCellType sireCellType49 = new SireCellType("SHARE_MERGE", 48) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHARE_MERGE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new AbstractC576280McB(parentView, type) { // from class: X.0MZt
                    public DmtTextView i;

                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                        C574830MZq c574830MZq = C574830MZq.LIZ;
                        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
                        RefMsgHint refMsgHint = this.g;
                        Context context = this.f;
                        c574830MZq.getClass();
                        C574830MZq.LIZIZ(interfaceC576170Mc0, refMsgHint, context);
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJFF() throws Throwable {
                        DmtTextView dmtTextView;
                        super.LJFF();
                        View view = this.d;
                        if (view != null) {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_hint);
                        } else {
                            dmtTextView = null;
                        }
                        this.i = dmtTextView;
                        if (dmtTextView != null) {
                            dmtTextView.setMaxLines(2);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c5a);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }

                    @Override // X.AbstractC576280McB
                    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        this.g = refMsgHint;
                        DmtTextView dmtTextView = this.i;
                        if (dmtTextView != null) {
                            String content = refMsgHint.getContent();
                            if (content == null) {
                                content = "";
                            }
                            dmtTextView.setText(content);
                        }
                    }
                };
            }
        };
        SHARE_MERGE = sireCellType49;
        SireCellType sireCellType50 = new SireCellType("SHARE_MERGE_TEXT", 49) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHARE_MERGE_TEXT
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new TextSireCell(parentView, type) { // from class: X.0MZw
                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                        C574830MZq c574830MZq = C574830MZq.LIZ;
                        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
                        RefMsgHint refMsgHint = this.g;
                        Context context = this.f;
                        c574830MZq.getClass();
                        C574830MZq.LIZIZ(interfaceC576170Mc0, refMsgHint, context);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        SHARE_MERGE_TEXT = sireCellType50;
        SireCellType sireCellType51 = new SireCellType("SHARE_MERGE_TEXT_UI_NEW_STYLE", 50) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.SHARE_MERGE_TEXT_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new SireCellNewStyleWithTextAndIcon(parentView, type) { // from class: X.0MZu
                    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon
                    public final boolean LJIL() {
                        return false;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                        C574830MZq c574830MZq = C574830MZq.LIZ;
                        InterfaceC576170Mc0 interfaceC576170Mc0 = this.e;
                        RefMsgHint refMsgHint = this.g;
                        Context context = this.f;
                        c574830MZq.getClass();
                        C574830MZq.LIZIZ(interfaceC576170Mc0, refMsgHint, context);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type, R.layout.__res_0x7f0d1c59);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        SHARE_MERGE_TEXT_UI_NEW_STYLE = sireCellType51;
        SireCellType sireCellType52 = new SireCellType("FACIAL_GUESS", 51) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.FACIAL_GUESS
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return new FacialGuessCell(parentView, getType());
            }
        };
        FACIAL_GUESS = sireCellType52;
        SireCellType sireCellType53 = new SireCellType("FACIAL_GUESS_UI_NEW_STYLE", 52) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.FACIAL_GUESS_UI_NEW_STYLE
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new C576500McX(parentView, type) { // from class: X.0McZ
                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                        Lazy lazy = IMToastUtils.LIZ;
                        Activity topActivity = ActivityStack.getTopActivity();
                        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                        String string = this.f.getString(R.string.__res_0x7f113f0c);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        IMToastUtils.LIZ(topActivity, string, 1);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        FACIAL_GUESS_UI_NEW_STYLE = sireCellType53;
        SireCellType sireCellType54 = new SireCellType("MARKDOWN", 53) { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType.MARKDOWN
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.core.SireCellType
            public AbstractC576280McB generateSireCell(final ViewGroup parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                final int type = getType();
                return new C576460McT(parentView, type) { // from class: X.0McU
                    @Override // X.AbstractC576280McB
                    public final boolean LIZIZ(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final boolean LJII() {
                        return true;
                    }

                    @Override // X.AbstractC576280McB
                    public final void LJIILIIL() {
                    }

                    @Override // X.C576460McT
                    public final void LJIJJLI(RefMsgHint refMsgHint) {
                        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                        String content = refMsgHint.getContent();
                        if (content == null) {
                            content = "";
                        }
                        String strLLF = iChatRoomServiceLIZIZ.LLF(content);
                        DmtTextView dmtTextView = this.i;
                        if (dmtTextView != null) {
                            dmtTextView.setText(strLLF);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(parentView, type);
                        Intrinsics.checkNotNullParameter(parentView, "parentView");
                    }
                };
            }
        };
        MARKDOWN = sireCellType54;
        SireCellType[] sireCellTypeArr = {sireCellType, sireCellType2, sireCellType3, sireCellType4, sireCellType5, sireCellType6, sireCellType7, sireCellType8, sireCellType9, sireCellType10, sireCellType11, sireCellType12, sireCellType13, sireCellType14, sireCellType15, sireCellType16, sireCellType17, sireCellType18, sireCellType19, sireCellType20, sireCellType21, sireCellType22, sireCellType23, sireCellType24, sireCellType25, sireCellType26, sireCellType27, sireCellType28, sireCellType29, sireCellType30, sireCellType31, sireCellType32, sireCellType33, sireCellType34, sireCellType35, sireCellType36, sireCellType37, sireCellType38, sireCellType39, sireCellType40, sireCellType41, sireCellType42, sireCellType43, sireCellType44, sireCellType45, sireCellType46, sireCellType47, sireCellType48, sireCellType49, sireCellType50, sireCellType51, sireCellType52, sireCellType53, sireCellType54};
        $VALUES = sireCellTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sireCellTypeArr);
    }

    public static SireCellType valueOf(String str) {
        return (SireCellType) Enum.valueOf(SireCellType.class, str);
    }

    public SireCellType(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        int i2 = C576600Mch.LIZ + 1;
        C576600Mch.LIZ = i2;
        this.type = i2;
    }
}
