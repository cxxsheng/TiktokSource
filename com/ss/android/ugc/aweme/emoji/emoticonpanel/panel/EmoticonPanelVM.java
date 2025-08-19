package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.AbstractC1739910vGk;
import X.C1739000vFH;
import X.C1739040vFL;
import X.C1739920vGl;
import X.C1739990vGs;
import X.C1740420vHZ;
import X.C1740430vHa;
import X.C1740710vI2;
import X.C1740800vIB;
import X.C1740830vIE;
import X.C1740940vIP;
import X.C1741070vIc;
import X.C1741110vIg;
import X.C1741150vIk;
import X.C1741480vJH;
import X.C1742360vKh;
import X.C1745020vOz;
import X.C1849320y7D;
import X.C345001Fl;
import X.C960920b0J;
import X.InterfaceC1740010vGu;
import Y.ACallableS421S0100000_34;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.PaneViewCreator;
import com.ss.android.ugc.aweme.emoji.event.PanelHeightMode;
import com.ss.android.ugc.aweme.emoji.experiment.IMEmojiPanelHeightSetting;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiAddRecommendModuleExp;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes29.dex */
public final class EmoticonPanelVM {
    public final Context LIZ;
    public final EmojiChooseParams LIZIZ;
    public final IBaseEmojiView LIZJ;
    public final CoroutineScope LIZLLL;
    public final ViewGroup LJ;
    public final MutableSharedFlow<C1741150vIk> LJFF;
    public final MutableSharedFlow<C345001Fl> LJI;
    public final MutableSharedFlow<C1740430vHa> LJII;
    public final MutableSharedFlow<Boolean> LJIIIIZZ;
    public final MutableSharedFlow<C1740420vHZ> LJIIIZ;
    public final MutableStateFlow<Boolean> LJIIJ;
    public final MutableStateFlow<C1741070vIc> LJIIJJI;
    public final MutableSharedFlow<Boolean> LJIIL;
    public final MutableStateFlow<C960920b0J> LJIILIIL;
    public final MutableStateFlow<Boolean> LJIILJJIL;
    public final MutableStateFlow<Boolean> LJIILL;
    public AbsEmoticonPage<?> LJIILLIIL;
    public PanelHeightMode LJIIZILJ;
    public final int LJIJ;
    public volatile Integer LJIJI;
    public volatile int LJIJJ;
    public boolean LJIJJLI;
    public final Lazy LJIL;
    public volatile C1740830vIE LJJ;
    public final PaneViewCreator LJJI;

    public final AbsEmoticonPage<?> LIZ() {
        C1741070vIc value = this.LJIIJJI.getValue();
        if (value != null) {
            return value.LIZ;
        }
        return null;
    }

    public final boolean LIZIZ() {
        return ((Boolean) this.LJIL.getValue()).booleanValue();
    }

    public final int LIZJ() {
        Integer numValueOf = this.LJIJI;
        if (numValueOf == null || numValueOf.intValue() == 0) {
            Context context = this.LIZ;
            int iLJFF = 0;
            if (context != null) {
                EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
                iLJFF = EmojiColumnsHelper.LJFF(0, 0, context);
            }
            numValueOf = Integer.valueOf(iLJFF);
            this.LJIJI = numValueOf;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init phoneWidth=");
            sb.append(numValueOf);
            sb.append(", panelContext=");
            sb.append(this.LIZ);
            IMLog.i(StringBuilderCache.release(sb));
        }
        return numValueOf.intValue();
    }

    public final boolean LIZLLL() {
        InterfaceC1740010vGu interfaceC1740010vGu;
        IBaseEmojiView iBaseEmojiView = this.LIZJ;
        if (iBaseEmojiView instanceof InterfaceC1740010vGu) {
            interfaceC1740010vGu = (InterfaceC1740010vGu) iBaseEmojiView;
        } else {
            interfaceC1740010vGu = null;
        }
        if (interfaceC1740010vGu != null) {
            boolean zLIZ = interfaceC1740010vGu.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isDanmuEmojiEntranceShow =");
            sb.append(zLIZ);
            sb.append(", paramsValue=");
            sb.append(this.LIZIZ.showDanmuEmojiEntrance);
            IMLog.i("Mango_Danmu", StringBuilderCache.release(sb));
            return zLIZ;
        }
        IMLog.i("Mango_Danmu", "inputApi is null");
        return false;
    }

    public final void LJFF(PanelHeightMode panelHeightMode) {
        Intrinsics.checkNotNullParameter(panelHeightMode, "<set-?>");
        this.LJIIZILJ = panelHeightMode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(RemoteImageView view, BaseEmoji emoji, AbstractC1739910vGk emojiType, int i) {
        String str;
        boolean z;
        String imprId;
        long jLongValue;
        Long toUserId;
        Emoji detailEmoji;
        LogPbBean logPb;
        String authorId;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean boolIsGroupChat;
        int stickerType;
        Emoji detailEmoji2;
        Object obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(emojiType, "emojiType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendBigEmoji() called with: view = ");
        sb.append(view);
        sb.append(", emoji = ");
        sb.append(emoji);
        sb.append(", emojiType = ");
        sb.append(emojiType);
        sb.append(", position = ");
        sb.append(i);
        IMLog.LIZIZ("EmoticonPanelVM", StringBuilderCache.release(sb));
        if (emojiType.LIZIZ() == 3 && C1741480vJH.LJIILLIIL(this.LIZIZ)) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f112b0d, 0, 12);
            return;
        }
        if (1 != this.LIZIZ.getCallerType() && emoji.LIZ() && emojiType.LIZIZ() == 4) {
            boolean z2 = C1741110vIg.LJIIIZ;
            Task.call(new ACallableS421S0100000_34(emoji.getDetailEmoji(), 7), Task.BACKGROUND_EXECUTOR);
        }
        if (emoji.LIZ()) {
            Emoji detailEmoji3 = emoji.getDetailEmoji();
            Intrinsics.checkNotNull(detailEmoji3);
            detailEmoji3.setEmojiType(emojiType.LIZIZ());
        }
        HashMap map = new HashMap();
        String str2 = "click_emoji_panel";
        map.put("mob_emoji_enter_method", "click_emoji_panel");
        String enterFrom = "chat_half";
        if (this.LIZIZ.isIMScene()) {
            if (this.LIZIZ.isIMHalfScreen) {
                obj = "chat_half";
            } else {
                obj = "chat";
            }
            map.put("enter_from", obj);
        }
        if (ABIMEmojiMobOpt.LIZ() && IMExtensionsKt.isNonNullOrEmpty(emoji.LJIIIIZZ)) {
            String str3 = emoji.LJIIIIZZ;
            if (str3 != null) {
                str2 = str3;
            }
            map.put("mob_emoji_enter_method", str2);
            str = emoji.LJIIIIZZ;
        } else {
            str = "select";
        }
        if (SelfEmojiAddRecommendModuleExp.LIZ() && emojiType.LIZIZ() == 3 && ((detailEmoji2 = emoji.getDetailEmoji()) == null || detailEmoji2.getStickerType() != 2)) {
            map.put("emoji_self_recommend_method", "emoji_self_recommend_method");
        }
        this.LIZJ.sendBigEmoji(view, emoji, emojiType.LIZIZ(), i, map);
        if (this.LIZIZ.getCallerType() == 0) {
            z = true;
        } else {
            z = false;
        }
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        String enterFrom2 = null;
        String strLJFF = EmojiBusinessMobHelper.LJFF(emojiType.LIZIZ(), emoji, null);
        if (emojiType.LIZIZ() == 17) {
            Emoji detailEmoji4 = emoji.getDetailEmoji();
            if (detailEmoji4 != null) {
                stickerType = detailEmoji4.getStickerType();
            } else {
                stickerType = 1;
            }
            strLJFF = EmojiBusinessMobHelper.LJJIII(Integer.valueOf(stickerType));
        }
        Emoji detailEmoji5 = emoji.getDetailEmoji();
        if (detailEmoji5 != null && detailEmoji5.getStickerType() == 18) {
            emoji.LJIIIZ = "ai_emoji";
        }
        if (emojiType.LIZIZ() == 25) {
            Emoji detailEmoji6 = emoji.getDetailEmoji();
            if (detailEmoji6 == null || (authorId = detailEmoji6.getAuthorId()) == null) {
                authorId = "";
            }
            int callerType = this.LIZIZ.getCallerType();
            EmojiExtParams emojiExtParams = this.LIZIZ.extParams;
            if (emojiExtParams != null && (boolIsGroupChat = emojiExtParams.isGroupChat()) != null) {
                zBooleanValue = boolIsGroupChat.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJJIFFI("anchor_id", authorId);
            if (boolValueOf != null) {
                zBooleanValue2 = boolValueOf.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            String strLIZLLL = C1740800vIB.LIZLLL(callerType, zBooleanValue2);
            if (strLIZLLL != null) {
                c1849320y7DLJI.LJJIFFI("panel_type", strLIZLLL);
            }
            c1849320y7DLJI.LJJIFFI("room_id", "");
            platformAbility.getMobEvent().onEventV3("livesdk_livevip_emoji_send", c1849320y7DLJI.builder());
        } else {
            String strLJI = EmojiBusinessMobHelper.LJI(this.LIZIZ);
            C1739040vFL c1739040vFL = new C1739040vFL();
            c1739040vFL.LIZ(strLJFF);
            c1739040vFL.LIZ.LIZLLL = str;
            this.LIZIZ.getCallerType();
            c1739040vFL.LIZ.getClass();
            C1739000vFH c1739000vFH = c1739040vFL.LIZ;
            c1739000vFH.LJIILLIIL = strLJI;
            c1739000vFH.LJJI = true;
            Emoji detailEmoji7 = emoji.getDetailEmoji();
            if (detailEmoji7 != null && (logPb = detailEmoji7.getLogPb()) != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            c1739040vFL.LIZ.LJJII = imprId;
            if (z) {
                if (this.LIZIZ.isIMHalfScreen) {
                    enterFrom2 = "chat_half";
                } else {
                    enterFrom2 = "chat";
                }
            } else {
                EmojiExtParams emojiExtParams2 = this.LIZIZ.extParams;
                if (emojiExtParams2 != null) {
                    enterFrom2 = emojiExtParams2.getEnterFrom();
                }
            }
            if (emojiType.LIZIZ() != 8 && emojiType.LIZIZ() != 24) {
                if (emojiType.LIZIZ() == 17) {
                    c1739040vFL.LIZ.LJJIIJ = "avatar";
                } else {
                    Emoji detailEmoji8 = emoji.getDetailEmoji();
                    if (detailEmoji8 != null && detailEmoji8.getStickerType() == 23 && (detailEmoji = emoji.getDetailEmoji()) != null) {
                        detailEmoji.getElfEmojiStatus();
                    }
                }
            } else {
                c1739040vFL.LIZ.LJJIIJ = "system_provider";
            }
            EmojiChooseParams emojiChooseParams = this.LIZIZ;
            if (!emojiChooseParams.isIMHalfScreen) {
                enterFrom = "chat";
            }
            EmojiExtParams emojiExtParams3 = emojiChooseParams.extParams;
            if (emojiExtParams3 != null) {
                Intrinsics.checkNotNull(emojiExtParams3);
                if (!TextUtils.isEmpty(emojiExtParams3.getEnterFrom())) {
                    EmojiExtParams emojiExtParams4 = this.LIZIZ.extParams;
                    Intrinsics.checkNotNull(emojiExtParams4);
                    enterFrom = emojiExtParams4.getEnterFrom();
                }
                c1739040vFL.LIZ.LIZ = enterFrom2;
                EmojiExtParams emojiExtParams5 = this.LIZIZ.extParams;
                Intrinsics.checkNotNull(emojiExtParams5);
                c1739040vFL.LIZ.LJFF = emojiExtParams5.getAwemeId();
                EmojiExtParams emojiExtParams6 = this.LIZIZ.extParams;
                Intrinsics.checkNotNull(emojiExtParams6);
                c1739040vFL.LIZ.LJI = emojiExtParams6.getCommentId();
                EmojiExtParams emojiExtParams7 = this.LIZIZ.extParams;
                Intrinsics.checkNotNull(emojiExtParams7);
                c1739040vFL.LIZ.LJII = emojiExtParams7.getGroupId();
                EmojiExtParams emojiExtParams8 = this.LIZIZ.extParams;
                Intrinsics.checkNotNull(emojiExtParams8);
                c1739040vFL.LIZ.LJIJJLI = emojiExtParams8.getSearchParams();
                EmojiExtParams emojiExtParams9 = this.LIZIZ.extParams;
                Intrinsics.checkNotNull(emojiExtParams9);
                c1739040vFL.LIZ.LJJ = emojiExtParams9.getFromPage();
                EmojiExtParams emojiExtParams10 = this.LIZIZ.extParams;
                Intrinsics.checkNotNull(emojiExtParams10);
                c1739040vFL.LIZ.LJIIJ = emojiExtParams10.getChatType();
                EmojiExtParams emojiExtParams11 = this.LIZIZ.extParams;
                Intrinsics.checkNotNull(emojiExtParams11);
                c1739040vFL.LIZ.LJIIIIZZ = emojiExtParams11.getConvId();
                EmojiExtParams emojiExtParams12 = this.LIZIZ.extParams;
                Intrinsics.checkNotNull(emojiExtParams12);
                Long convShortId = emojiExtParams12.getConvShortId();
                if (convShortId != null) {
                    jLongValue = convShortId.longValue();
                } else {
                    jLongValue = -1;
                }
                c1739040vFL.LIZ.LJIIIZ = jLongValue;
                EmojiExtParams emojiExtParams13 = this.LIZIZ.extParams;
                Intrinsics.checkNotNull(emojiExtParams13);
                c1739040vFL.LIZ.LJIIZILJ = emojiExtParams13.getGroupType();
                c1739040vFL.LIZ.LJIIL = C1740940vIP.LIZLLL();
                EmojiExtParams emojiExtParams14 = this.LIZIZ.extParams;
                Intrinsics.checkNotNull(emojiExtParams14);
                if (emojiExtParams14.getToUserId() != null) {
                    EmojiExtParams emojiExtParams15 = this.LIZIZ.extParams;
                    Intrinsics.checkNotNull(emojiExtParams15);
                    toUserId = emojiExtParams15.getToUserId();
                } else {
                    toUserId = -1L;
                }
                Intrinsics.checkNotNull(toUserId);
                c1739040vFL.LIZ.LJIIJJI = toUserId.longValue();
            } else {
                c1739040vFL.LIZ.LIZ = enterFrom;
            }
            if (Intrinsics.areEqual(strLJI, UGCMonitor.EVENT_COMMENT)) {
                for (Map.Entry entry : PlatformAbility.LIZIZ.getAwemeComment().LJJII(enterFrom).entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullParameter(key, "key");
                    c1739040vFL.LIZ.LJJIIJZLJL.put(key, value);
                }
            }
            EmojiBusinessMobHelper.LJIIIZ(emojiType.LIZIZ(), c1739040vFL.LIZ, emoji, i);
        }
        if (this.LIZIZ.enableRecentEmoji) {
            BaseEmoji baseEmoji = new BaseEmoji[]{emoji}[0];
            if (baseEmoji.LIZ()) {
                C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
                Emoji detailEmoji9 = baseEmoji.getDetailEmoji();
                List<Emoji> listLIZIZ = C1742360vKh.LIZIZ(Emoji[].class, c1739920vGlLIZ.LIZ.getString("recent_emoji_data", ""));
                if (listLIZIZ.isEmpty()) {
                    listLIZIZ.add(detailEmoji9);
                } else {
                    listLIZIZ.remove(detailEmoji9);
                    listLIZIZ.add(0, detailEmoji9);
                    if (listLIZIZ.size() > 20) {
                        listLIZIZ = listLIZIZ.subList(0, 20);
                    }
                }
                c1739920vGlLIZ.LIZ.edit().putString("recent_emoji_data", C1742360vKh.LIZJ(listLIZIZ)).commit();
                Intrinsics.checkNotNullExpressionValue(listLIZIZ, "setRecentEmojiData(...)");
                C1739990vGs.LIZ = listLIZIZ;
            }
        }
    }

    public EmoticonPanelVM(Context panelContext, EmojiChooseParams params, IBaseEmojiView inputApi, CoroutineScope panelScope, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(inputApi, "inputApi");
        Intrinsics.checkNotNullParameter(panelScope, "panelScope");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = panelContext;
        this.LIZIZ = params;
        this.LIZJ = inputApi;
        this.LIZLLL = panelScope;
        this.LJ = parent;
        BufferOverflow bufferOverflow = BufferOverflow.DROP_OLDEST;
        this.LJFF = SharedFlowKt.MutableSharedFlow(0, 1, bufferOverflow);
        this.LJI = SharedFlowKt.MutableSharedFlow(0, 1, bufferOverflow);
        this.LJII = SharedFlowKt.MutableSharedFlow(0, 1, bufferOverflow);
        this.LJIIIIZZ = SharedFlowKt.MutableSharedFlow(0, 1, bufferOverflow);
        this.LJIIIZ = SharedFlowKt.MutableSharedFlow(0, 1, bufferOverflow);
        this.LJIIJ = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this.LJIIJJI = StateFlowKt.MutableStateFlow(null);
        this.LJIIL = SharedFlowKt.MutableSharedFlow(0, 1, bufferOverflow);
        this.LJIILIIL = StateFlowKt.MutableStateFlow(new C960920b0J(params.hasChatWallpaperSet));
        Boolean bool = Boolean.FALSE;
        this.LJIILJJIL = StateFlowKt.MutableStateFlow(bool);
        this.LJIILL = StateFlowKt.MutableStateFlow(bool);
        this.LJIIZILJ = PanelHeightMode.NORMAL;
        this.LJIJ = IMEmojiPanelHeightSetting.LIZ();
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 34));
        this.LJJI = new PaneViewCreator(params.preloadView, panelContext);
    }
}
