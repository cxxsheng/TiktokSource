package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial;

import X.C0MXR;
import X.C1704980uMP;
import X.C1736770vBg;
import X.C1750190vXK;
import X.C2201271Ayo;
import X.C693502gU;
import Y.AObjectS754S0100000_48;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.mangguo.answer.IMFacialPicDownloadViewModel2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialRequestViewModel;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseExerciseGetResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.ExerciseStatusEnum;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.FacialGuessCardData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S2201001_48;
import kotlin.jvm.internal.ALambdaS122S0400000_48;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes44.dex */
public final class FacialGameCellLogic extends AbsCellLogic<FacialState, FacialGameCellUI> {
    public Integer activeStatus;
    public final FacialGuessContent content;
    public final Lazy downloadViewModel$delegate;
    public Integer exerciseStatus;
    public final Function0<Unit> mobCallback;
    public final Function2<View, SessionInfo, Unit> onClickListener;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final Lazy requestViewModel$delegate;
    public RecognizeSenseExerciseGetResponse response;

    public final Integer getActiveStatus() {
        return this.activeStatus;
    }

    public final FacialGuessContent getContent() {
        return this.content;
    }

    public final Integer getExerciseStatus() {
        return this.exerciseStatus;
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        C693502gU.LIZ("FacialGameCell-asyncUpdateState", new ALambdaS879S0100000_48(this, 175));
    }

    public final IMFacialPicDownloadViewModel2 getDownloadViewModel() {
        return (IMFacialPicDownloadViewModel2) this.downloadViewModel$delegate.getValue();
    }

    public final IMFacialRequestViewModel getRequestViewModel() {
        return (IMFacialRequestViewModel) this.requestViewModel$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
        C2201271Ayo.LIZ.clear();
        IMFacialRequestViewModel requestViewModel = getRequestViewModel();
        if (requestViewModel != null) {
            requestViewModel.onDestroy();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobClick() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.getSessionInfo()
            com.ss.android.ugc.aweme.im.service.model.IMUser r3 = r0.getSingleChatFromUser()
            if (r3 == 0) goto L6a
            int r0 = r3.getFollowStatus()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L12:
            r1 = 1
            java.lang.String r4 = ""
            if (r2 == 0) goto L68
            int r0 = r2.intValue()
            if (r0 != 0) goto L55
            int r0 = r3.getFollowerStatus()
            if (r0 != r1) goto L52
            java.lang.String r3 = "3"
        L25:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.Long> r0 = X.C2201271Ayo.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent r0 = r5.content
            if (r0 == 0) goto L31
            java.lang.String r2 = r0.getSecExerciseUid()
            if (r2 != 0) goto L32
        L31:
            r2 = r4
        L32:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r5.getSessionInfo()
            boolean r0 = r0.isGroupChat()
            if (r0 == 0) goto L4f
            java.lang.String r1 = "group"
        L3e:
            com.bytedance.im.core.model.Conversation r0 = r5.getConversation()
            if (r0 == 0) goto L4b
            java.lang.String r0 = r0.getConversationId()
            if (r0 == 0) goto L4b
            r4 = r0
        L4b:
            X.C2201271Ayo.LIZ(r2, r1, r3, r4)
            return
        L4f:
            java.lang.String r1 = "private"
            goto L3e
        L52:
            java.lang.String r3 = "0"
            goto L25
        L55:
            int r0 = r2.intValue()
            if (r0 != r1) goto L5e
            java.lang.String r3 = "1"
            goto L25
        L5e:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L68
            java.lang.String r3 = "2"
            goto L25
        L68:
            r3 = r4
            goto L25
        L6a:
            r2 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic.mobClick():void");
    }

    public final FacialState getCommonState() {
        Drawable drawable;
        String cardTitle;
        String cardSubTitle;
        FacialGuessCardData game;
        FacialGuessCardData game2;
        StateHelper stateHelper = StateHelper.LIZ;
        String conversationId = getSessionInfo().getConversationId();
        Boolean boolValueOf = Boolean.valueOf(getSessionInfo().getFromHalfScreen());
        Boolean boolValueOf2 = Boolean.valueOf(getSessionInfo().getChatWallpaperSet());
        stateHelper.getClass();
        boolean zLJIIJJI = StateHelper.LJIIJJI(boolValueOf, boolValueOf2, conversationId);
        String strUpdateCardContentBgByChatFull = updateCardContentBgByChatFull(zLJIIJJI);
        if (zLJIIJJI) {
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_face_guess_card_bg_dark_3);
        } else {
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_face_guess_card_bg_light_3);
        }
        FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData == null || (game2 = facialGuessCardData.getGame()) == null || (cardTitle = game2.getCardTitle()) == null) {
            cardTitle = "一眼认出我";
        }
        FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData2 == null || (game = facialGuessCardData2.getGame()) == null || (cardSubTitle = game.getCardSubTitle()) == null) {
            cardSubTitle = "是否是真朋友，找出五官见分晓";
        }
        return new FacialState(zLJIIJJI, null, null, strUpdateCardContentBgByChatFull, drawable, cardTitle, null, cardSubTitle, null, null, null, null, null, this.onClickListener, this.mobCallback);
    }

    public final void setActiveStatus(Integer num) {
        this.activeStatus = num;
    }

    public final void setExerciseStatus(Integer num) {
        this.exerciseStatus = num;
    }

    private final String getMessageLocalExt(String str) {
        return getCurrentMessage().getLocalExt().get(str);
    }

    private final Integer getMasterGroupChatBtnTextFromMessage(String str) {
        String str2 = getCurrentMessage().getExt().get(str);
        if (str2 != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
        }
        return null;
    }

    private final String updateCardContentBgByChatFull(boolean z) {
        if (z) {
            FacialGuessContent facialGuessContent = this.content;
            if (facialGuessContent == null) {
                return null;
            }
            return facialGuessContent.getBackgroundDarkUrl();
        }
        FacialGuessContent facialGuessContent2 = this.content;
        if (facialGuessContent2 == null) {
            return null;
        }
        return facialGuessContent2.getBackgroundUrl();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        NoticeSessionUtilsKt.LIZJ("FacialGameCell-onWallpaperChange", new ALambdaS879S0100000_48(this, 179), true);
    }

    private final String getMasterSingleChatBtnTextFromMessage(String str) {
        FacialGuessCardData game;
        String cardExerciseWaitBtnText;
        FacialGuessCardData game2;
        String cardExerciseFinishedBtnText;
        if (getCurrentMessage().getExt().get(str) != null) {
            FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData == null || (game2 = facialGuessCardData.getGame()) == null || (cardExerciseFinishedBtnText = game2.getCardExerciseFinishedBtnText()) == null) {
                return "已挑战";
            }
            return cardExerciseFinishedBtnText;
        }
        FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData2 != null && (game = facialGuessCardData2.getGame()) != null && (cardExerciseWaitBtnText = game.getCardExerciseWaitBtnText()) != null) {
            return cardExerciseWaitBtnText;
        }
        return "待挑战";
    }

    public final void processFromGuest(FacialState facialState) {
        String secExerciseId;
        FacialState basicGuestFacialState = getBasicGuestFacialState(facialState);
        IMFacialRequestViewModel requestViewModel = getRequestViewModel();
        if (requestViewModel == null) {
            setState(new ALambdaS932S0100000_48(basicGuestFacialState, BalanceExecutionNormalLow.ID));
            return;
        }
        FacialGuessContent facialGuessContent = this.content;
        if (facialGuessContent == null || (secExerciseId = facialGuessContent.getSecExerciseId()) == null) {
            secExerciseId = "";
        }
        requestViewModel.bl1(secExerciseId, new ALambdaS122S0400000_48(this, facialState, requestViewModel, basicGuestFacialState, 3));
    }

    public final void processFromMaster(FacialState facialState) {
        String secExerciseId;
        FacialState basicMasterFacialState = getBasicMasterFacialState(facialState);
        IMFacialRequestViewModel requestViewModel = getRequestViewModel();
        if (requestViewModel == null) {
            setState(new ALambdaS932S0100000_48(basicMasterFacialState, 162));
            return;
        }
        FacialGuessContent facialGuessContent = this.content;
        if (facialGuessContent == null || (secExerciseId = facialGuessContent.getSecExerciseId()) == null) {
            secExerciseId = "";
        }
        requestViewModel.bl1(secExerciseId, new ALambdaS122S0400000_48(this, facialState, requestViewModel, basicMasterFacialState, 4));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FacialGameCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        FacialGuessContent facialGuessContent;
        int value;
        Integer intOrNull;
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        if (t2 instanceof FacialGuessContent) {
            facialGuessContent = (FacialGuessContent) t2;
        } else {
            facialGuessContent = null;
        }
        this.content = facialGuessContent;
        IMKevaConfig.Companion.getClass();
        this.activeStatus = Integer.valueOf(C1750190vXK.LIZ().getFacialGuessStatus());
        String messageLocalExt = getMessageLocalExt("a:ex_topic_status");
        if (messageLocalExt != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(messageLocalExt)) != null) {
            value = intOrNull.intValue();
        } else {
            value = ExerciseStatusEnum.ExerciseStatusDefault.getValue();
        }
        this.exerciseStatus = Integer.valueOf(value);
        this.requestViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 104));
        this.downloadViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 101));
        this.onClickListener = new AObjectS754S0100000_48(this, 0);
        this.mobCallback = new ALambdaS879S0100000_48(this, 178);
    }

    private final String getGroupChatBtnTextFromMaster(Integer num) {
        String cardMasterGroupChatBtnText1;
        String cardMasterGroupChatBtnText2;
        FacialGuessCardData game;
        FacialGuessCardData game2;
        if (num == null) {
            return null;
        }
        num.intValue();
        if (num.intValue() <= 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData == null || (game2 = facialGuessCardData.getGame()) == null || (cardMasterGroupChatBtnText1 = game2.getCardMasterGroupChatBtnText1()) == null) {
            cardMasterGroupChatBtnText1 = "群内";
        }
        sb.append(cardMasterGroupChatBtnText1);
        sb.append(num);
        FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData2 == null || (game = facialGuessCardData2.getGame()) == null || (cardMasterGroupChatBtnText2 = game.getCardMasterGroupChatBtnText2()) == null) {
            cardMasterGroupChatBtnText2 = "人已挑战";
        }
        sb.append(cardMasterGroupChatBtnText2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01b1 A[PHI: r1 r2 r15 r19
      0x01b1: PHI (r1v4 java.lang.String) = (r1v2 java.lang.String), (r1v2 java.lang.String), (r1v7 java.lang.String), (r1v7 java.lang.String) binds: [B:82:0x01a3, B:84:0x01a9, B:44:0x00e7, B:46:0x00ed] A[DONT_GENERATE, DONT_INLINE]
      0x01b1: PHI (r2v6 int) = (r2v5 int), (r2v5 int), (r2v12 int), (r2v12 int) binds: [B:82:0x01a3, B:84:0x01a9, B:44:0x00e7, B:46:0x00ed] A[DONT_GENERATE, DONT_INLINE]
      0x01b1: PHI (r15v3 java.lang.String) = (r15v1 java.lang.String), (r15v1 java.lang.String), (r15v6 java.lang.String), (r15v6 java.lang.String) binds: [B:82:0x01a3, B:84:0x01a9, B:44:0x00e7, B:46:0x00ed] A[DONT_GENERATE, DONT_INLINE]
      0x01b1: PHI (r19v1 android.graphics.drawable.Drawable) = 
      (r19v0 android.graphics.drawable.Drawable)
      (r19v0 android.graphics.drawable.Drawable)
      (r19v3 android.graphics.drawable.Drawable)
      (r19v3 android.graphics.drawable.Drawable)
     binds: [B:82:0x01a3, B:84:0x01a9, B:44:0x00e7, B:46:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState getBasicMasterFacialState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState r23) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic.getBasicMasterFacialState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState):com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState");
    }

    private final FacialState getBasicGuestFacialState(FacialState facialState) {
        Integer intOrNull;
        int iIntValue;
        String cardAnswerStartBtnText;
        FacialGuessCardData game;
        Drawable drawable;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Float fValueOf;
        FacialGuessCardData game2;
        FacialGuessCardData game3;
        FacialGuessCardData game4;
        FacialGuessCardData game5;
        FacialGuessCardData game6;
        FacialGuessCardData game7;
        FacialGuessCardData game8;
        FacialGuessCardData game9;
        FacialGuessCardData game10;
        FacialGuessCardData game11;
        FacialGuessCardData game12;
        FacialGuessCardData game13;
        String messageLocalExt = getMessageLocalExt("a:ex_topic_status");
        String cardBtnBgAnswerStartLight = null;
        if (messageLocalExt != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(messageLocalExt);
        } else {
            intOrNull = null;
        }
        int iIntValue2 = 0;
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num = this.exerciseStatus;
        if (num != null) {
            iIntValue2 = num.intValue();
        }
        int iMax = Math.max(iIntValue, iIntValue2);
        float alphaDark = 0.15f;
        float alphaLight = 1.0f;
        if (!IMFacialManager.LJ(this.activeStatus, Integer.valueOf(iMax))) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("game card isActive false activeStatus: ");
            sb.append(this.activeStatus);
            sb.append(", exerciseStatus: ");
            sb.append(this.exerciseStatus);
            sb.append(", extStatus: ");
            sb.append(intOrNull);
            sb.append(", finalStatus: ");
            sb.append(iMax);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (facialState.isDarkMode()) {
                FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData != null && (game13 = facialGuessCardData.getGame()) != null) {
                    cardBtnBgAnswerStartLight = game13.getCardBtnBgDark();
                }
            } else {
                FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData2 != null && (game9 = facialGuessCardData2.getGame()) != null) {
                    cardBtnBgAnswerStartLight = game9.getCardBtnBg();
                }
            }
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_facial_guess_card_btn_white);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060192);
            FacialGuessMessageCard facialGuessCardData3 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData3 == null || (game12 = facialGuessCardData3.getGame()) == null || (cardAnswerStartBtnText = game12.getCardBtnInvalidText()) == null) {
                cardAnswerStartBtnText = "挑战已失效";
            }
            if (facialState.isDarkMode()) {
                FacialGuessMessageCard facialGuessCardData4 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData4 != null && (game11 = facialGuessCardData4.getGame()) != null) {
                    alphaDark = game11.getAlphaDark();
                }
                fValueOf = Float.valueOf(alphaDark);
            } else {
                FacialGuessMessageCard facialGuessCardData5 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData5 != null && (game10 = facialGuessCardData5.getGame()) != null) {
                    alphaLight = game10.getAlphaLight();
                }
                fValueOf = Float.valueOf(alphaLight);
            }
        } else if (iMax == ExerciseStatusEnum.ExerciseStatusDone.getValue()) {
            IMModuleTag iMModuleTag2 = IMModuleTag.CHAT_MANGGUO_CARD;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("game card isActive true activeStatus: ");
            sb2.append(this.activeStatus);
            sb2.append(", exerciseStatus: ");
            sb2.append(this.exerciseStatus);
            sb2.append(", status: ");
            sb2.append(iMax);
            IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            if (facialState.isDarkMode()) {
                FacialGuessMessageCard facialGuessCardData6 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData6 != null && (game8 = facialGuessCardData6.getGame()) != null) {
                    cardBtnBgAnswerStartLight = game8.getCardBtnBgAnswerAgainDark();
                }
            } else {
                FacialGuessMessageCard facialGuessCardData7 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData7 != null && (game4 = facialGuessCardData7.getGame()) != null) {
                    cardBtnBgAnswerStartLight = game4.getCardBtnBgAnswerAgainLight();
                }
            }
            if (facialState.isDarkMode()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ea6);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ea7);
            }
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_facial_guess_card_btn_white);
            FacialGuessMessageCard facialGuessCardData8 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData8 == null || (game7 = facialGuessCardData8.getGame()) == null || (cardAnswerStartBtnText = game7.getCardAnswerAgainBtnText()) == null) {
                cardAnswerStartBtnText = "再次挑战";
            }
            if (facialState.isDarkMode()) {
                FacialGuessMessageCard facialGuessCardData9 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData9 != null && (game6 = facialGuessCardData9.getGame()) != null) {
                    alphaDark = game6.getAlphaDark();
                }
                fValueOf = Float.valueOf(alphaDark);
            } else {
                FacialGuessMessageCard facialGuessCardData10 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData10 != null && (game5 = facialGuessCardData10.getGame()) != null) {
                    alphaLight = game5.getAlphaLight();
                }
                fValueOf = Float.valueOf(alphaLight);
            }
        } else {
            IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_MANGGUO_CARD;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("game card isActive true activeStatus: ");
            sb3.append(this.activeStatus);
            sb3.append(", exerciseStatus: ");
            sb3.append(this.exerciseStatus);
            sb3.append(", status: ");
            sb3.append(iMax);
            IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            FacialGuessMessageCard facialGuessCardData11 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData11 == null || (game3 = facialGuessCardData11.getGame()) == null || (cardAnswerStartBtnText = game3.getCardAnswerStartBtnText()) == null) {
                cardAnswerStartBtnText = "开始挑战";
            }
            if (facialState.isDarkMode()) {
                FacialGuessMessageCard facialGuessCardData12 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData12 != null && (game2 = facialGuessCardData12.getGame()) != null) {
                    cardBtnBgAnswerStartLight = game2.getCardBtnBgAnswerStartDark();
                }
            } else {
                FacialGuessMessageCard facialGuessCardData13 = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData13 != null && (game = facialGuessCardData13.getGame()) != null) {
                    cardBtnBgAnswerStartLight = game.getCardBtnBgAnswerStartLight();
                }
            }
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_facial_guess_card_btn_red);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse);
            fValueOf = Float.valueOf(1.0f);
        }
        return facialState.copy(facialState.isDarkMode, facialState.icon, facialState.iconDefault, facialState.contentBg, facialState.contentBgDefault, facialState.title, facialState.subNameTitle, facialState.subTitle, cardAnswerStartBtnText, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), fValueOf, cardBtnBgAnswerStartLight, drawable, this.onClickListener, this.mobCallback);
    }

    private final void setMessageLocalExt(String str, String str2) {
        if (!Intrinsics.areEqual(getCurrentMessage().getLocalExt().get(str), str2)) {
            Map<String, String> localExt = getCurrentMessage().getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put(str, str2);
            C1736770vBg.LJJII(getCurrentMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateTextIfHasDone(int r4, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState r5) {
        /*
            r3 = this;
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r3.getSessionInfo()
            boolean r0 = r0.isGroupChat()
            if (r0 == 0) goto L2a
            if (r4 <= 0) goto L1b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.String r0 = r3.getGroupChatBtnTextFromMaster(r0)
            r2.element = r0
        L1b:
            T r0 = r2.element
            if (r0 == 0) goto L29
            kotlin.jvm.internal.ALambdaS520S0200000_48 r1 = new kotlin.jvm.internal.ALambdaS520S0200000_48
            r0 = 46
            r1.<init>(r5, r2, r0)
            r3.setState(r1)
        L29:
            return
        L2a:
            com.ss.android.ugc.aweme.im.setting.FacialData r0 = com.ss.android.ugc.aweme.im.setting.SpringFacialSettings.LIZ()
            com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard r0 = r0.getFacialGuessCardData()
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.im.setting.FacialGuessCardData r0 = r0.getGame()
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.getCardExerciseFinishedBtnText()
            if (r0 != 0) goto L42
        L40:
            java.lang.String r0 = "已挑战"
        L42:
            r2.element = r0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialGameCellLogic.updateTextIfHasDone(int, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState):void");
    }

    private final void setCardInvalid(FacialState facialState, boolean z) {
        FacialGuessCardData game;
        String cardBtnInvalidText;
        float alphaLight;
        FacialGuessCardData game2;
        FacialGuessCardData game3;
        FacialGuessCardData game4;
        FacialGuessCardData game5;
        String cardBtnBg = null;
        if (z) {
            FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData != null && (game5 = facialGuessCardData.getGame()) != null) {
                cardBtnBg = game5.getCardBtnBgDark();
            }
        } else {
            FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData2 != null && (game = facialGuessCardData2.getGame()) != null) {
                cardBtnBg = game.getCardBtnBg();
            }
        }
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_facial_guess_card_btn_white);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060192);
        FacialGuessMessageCard facialGuessCardData3 = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData3 == null || (game4 = facialGuessCardData3.getGame()) == null || (cardBtnInvalidText = game4.getCardBtnInvalidText()) == null) {
            cardBtnInvalidText = "挑战已失效";
        }
        if (z) {
            FacialGuessMessageCard facialGuessCardData4 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData4 != null && (game3 = facialGuessCardData4.getGame()) != null) {
                alphaLight = game3.getAlphaDark();
            } else {
                alphaLight = 0.15f;
            }
        } else {
            FacialGuessMessageCard facialGuessCardData5 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData5 != null && (game2 = facialGuessCardData5.getGame()) != null) {
                alphaLight = game2.getAlphaLight();
            } else {
                alphaLight = 1.0f;
            }
        }
        setState(new ALambdaS0S2201001_48(facialState, cardBtnInvalidText, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, alphaLight, cardBtnBg, drawable, 0));
    }

    private final void updateTextWhenGuestDone(boolean z, FacialState facialState) {
        String cardAnswerAgainBtnText;
        FacialGuessCardData game;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        float alphaLight;
        FacialGuessCardData game2;
        FacialGuessCardData game3;
        FacialGuessCardData game4;
        FacialGuessCardData game5;
        FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData == null || (game5 = facialGuessCardData.getGame()) == null || (cardAnswerAgainBtnText = game5.getCardAnswerAgainBtnText()) == null) {
            cardAnswerAgainBtnText = "再次挑战";
        }
        String cardBtnBgAnswerAgainLight = null;
        if (z) {
            FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData2 != null && (game4 = facialGuessCardData2.getGame()) != null) {
                cardBtnBgAnswerAgainLight = game4.getCardBtnBgAnswerAgainDark();
            }
        } else {
            FacialGuessMessageCard facialGuessCardData3 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData3 != null && (game = facialGuessCardData3.getGame()) != null) {
                cardBtnBgAnswerAgainLight = game.getCardBtnBgAnswerAgainLight();
            }
        }
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ea6);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ea7);
        }
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_facial_guess_card_btn_white);
        if (z) {
            FacialGuessMessageCard facialGuessCardData4 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData4 != null && (game3 = facialGuessCardData4.getGame()) != null) {
                alphaLight = game3.getAlphaDark();
            } else {
                alphaLight = 0.15f;
            }
        } else {
            FacialGuessMessageCard facialGuessCardData5 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData5 != null && (game2 = facialGuessCardData5.getGame()) != null) {
                alphaLight = game2.getAlphaLight();
            } else {
                alphaLight = 1.0f;
            }
        }
        setState(new ALambdaS0S2201001_48(facialState, cardAnswerAgainBtnText, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, alphaLight, cardBtnBgAnswerAgainLight, drawable, 1));
    }

    public final void processMasterResponse(RecognizeSenseExerciseGetResponse recognizeSenseExerciseGetResponse, FacialState facialState) {
        int iIntValue;
        Integer intOrNull;
        this.response = recognizeSenseExerciseGetResponse;
        Integer numLJJLIIIJLJLI = recognizeSenseExerciseGetResponse.LJJLIIIJLJLI();
        this.activeStatus = numLJJLIIIJLJLI;
        if (numLJJLIIIJLJLI != null) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setFacialGuessStatus(numLJJLIIIJLJLI.intValue());
        }
        FacialState basicMasterFacialState = getBasicMasterFacialState(facialState);
        if (!IMFacialManager.LIZJ()) {
            IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "processMasterResponse isAllActive false", null);
            setCardInvalid(basicMasterFacialState, facialState.isDarkMode());
            return;
        }
        if (!IMFacialManager.LIZIZ(numLJJLIIIJLJLI)) {
            IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "processMasterResponse isActiveValid false", null);
            setCardInvalid(basicMasterFacialState, facialState.isDarkMode());
            return;
        }
        Integer numLJJLIIJ = recognizeSenseExerciseGetResponse.LJJLIIJ();
        if (numLJJLIIJ != null) {
            setMessageLocalExt("a:ex_topic_status", String.valueOf(numLJJLIIJ.intValue()));
        }
        String groupChatBtnTextFromMaster = getGroupChatBtnTextFromMaster(getMasterGroupChatBtnTextFromMessage("a:ex_answer_cnt"));
        boolean z = false;
        if (groupChatBtnTextFromMaster != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(groupChatBtnTextFromMaster)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        int iMax = Math.max(recognizeSenseExerciseGetResponse.LJJLIIIJLLLLLLLZ(), iIntValue);
        if (getMessageLocalExt("a:ex_answer") != null) {
            z = true;
        }
        Integer numLJJLIIJ2 = recognizeSenseExerciseGetResponse.LJJLIIJ();
        int value = ExerciseStatusEnum.ExerciseStatusDone.getValue();
        if (numLJJLIIJ2 != null && numLJJLIIJ2.intValue() == value) {
            IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "processMasterResponse exerciseStatus done", null);
            updateTextIfHasDone(iMax, basicMasterFacialState);
            return;
        }
        int value2 = ExerciseStatusEnum.ExerciseStatusDelete.getValue();
        if (numLJJLIIJ2 == null || numLJJLIIJ2.intValue() != value2) {
            int value3 = ExerciseStatusEnum.ExerciseStatusExpired.getValue();
            if (numLJJLIIJ2 == null || numLJJLIIJ2.intValue() != value3) {
                if (!z && iMax <= 0) {
                    IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "processMasterResponse default", null);
                    setState(new ALambdaS932S0100000_48(basicMasterFacialState, 165));
                    return;
                } else {
                    IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "processMasterResponse hasDone or cnt > 0", null);
                    updateTextIfHasDone(iMax, basicMasterFacialState);
                    return;
                }
            }
        }
        IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "processMasterResponse exerciseStatus delete or expired", null);
        setCardInvalid(basicMasterFacialState, facialState.isDarkMode());
    }

    public final void processGuestResponse(RecognizeSenseExerciseGetResponse recognizeSenseExerciseGetResponse, boolean z, FacialState facialState) {
        boolean z2;
        this.response = recognizeSenseExerciseGetResponse;
        this.activeStatus = recognizeSenseExerciseGetResponse.LJJLIIIJLJLI();
        this.exerciseStatus = recognizeSenseExerciseGetResponse.LJJLIIJ();
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processGuestResponse, activeStatus: ");
        sb.append(this.activeStatus);
        sb.append(", exerciseStatus: ");
        sb.append(this.exerciseStatus);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Integer num = this.activeStatus;
        if (num != null) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setFacialGuessStatus(num.intValue());
        }
        Integer numLJJLIIJ = recognizeSenseExerciseGetResponse.LJJLIIJ();
        if (numLJJLIIJ != null) {
            setMessageLocalExt("a:ex_topic_status", String.valueOf(numLJJLIIJ.intValue()));
        }
        FacialState basicGuestFacialState = getBasicGuestFacialState(facialState);
        if (!IMFacialManager.LIZJ()) {
            IMLog2.LIZ(iMModuleTag, "game card processGuestResponse isAllActive false", null);
            setCardInvalid(basicGuestFacialState, facialState.isDarkMode());
            return;
        }
        if (!IMFacialManager.LIZIZ(num)) {
            IMLog2.LIZ(iMModuleTag, "game card processGuestResponse isActiveValid false", null);
            setCardInvalid(basicGuestFacialState, facialState.isDarkMode());
            return;
        }
        if (getMessageLocalExt("a:ex_answer") != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        Integer numLJJLIIJ2 = recognizeSenseExerciseGetResponse.LJJLIIJ();
        int value = ExerciseStatusEnum.ExerciseStatusDone.getValue();
        if (numLJJLIIJ2 != null && numLJJLIIJ2.intValue() == value) {
            IMLog2.LIZ(iMModuleTag, "game card processGuestResponse ExerciseStatusDone", null);
            updateTextWhenGuestDone(z, basicGuestFacialState);
            if (SpringFacialSettings.LIZ().getPreDownloadEnable() && getSessionInfo().isSingleChat()) {
                NoticeSessionUtilsKt.LIZJ("downloadAndDecryptPic", new ALambdaS843S0100000_12(this, 103), true);
                return;
            }
            return;
        }
        int value2 = ExerciseStatusEnum.ExerciseStatusDelete.getValue();
        if (numLJJLIIJ2 == null || numLJJLIIJ2.intValue() != value2) {
            int value3 = ExerciseStatusEnum.ExerciseStatusExpired.getValue();
            if (numLJJLIIJ2 == null || numLJJLIIJ2.intValue() != value3) {
                if (z2) {
                    IMLog2.LIZ(iMModuleTag, "game card processGuestResponse hasDone", null);
                    updateTextWhenGuestDone(z, basicGuestFacialState);
                    return;
                } else {
                    IMLog2.LIZ(iMModuleTag, "game card processGuestResponse default", null);
                    setState(new ALambdaS932S0100000_48(basicGuestFacialState, 164));
                    return;
                }
            }
        }
        IMLog2.LIZ(iMModuleTag, "game card processGuestResponse ExerciseStatusDelete or ExerciseStatusExpired", null);
        setCardInvalid(basicGuestFacialState, facialState.isDarkMode());
    }
}
