package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial;

import X.C0FF8;
import X.C0KVA;
import X.C0MXR;
import X.C1704980uMP;
import X.C1736770vBg;
import X.C1750190vXK;
import X.C1866710yZG;
import X.C2201271Ayo;
import X.C693502gU;
import Y.AObjectS754S0100000_48;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialRequestViewModel;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerGetResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.ExerciseStatusEnum;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.FacialGuessCardData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS122S0400000_48;
import kotlin.jvm.internal.ALambdaS128S1200000_48;
import kotlin.jvm.internal.ALambdaS1S3201000_48;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes44.dex */
public final class FacialResultCellLogic extends AbsCellLogic<FacialState, FacialResultCellUI> {
    public Integer activeStatus;
    public final FacialGuessContent content;
    public Integer exerciseStatus;
    public final Function0<Unit> mobCallback;
    public final Function2<View, SessionInfo, Unit> onClickListener;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final Lazy requestViewModel$delegate;
    public RecognizeSenseAnswerGetResponse response;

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
        C693502gU.LIZ("FacialResultCell-asyncUpdateState", new ALambdaS879S0100000_48(this, 180));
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

    public final void mobClick() {
        String secExerciseUid;
        String str;
        String uid;
        String conversationId;
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
        FacialGuessContent facialGuessContent = this.content;
        String str2 = "";
        if (facialGuessContent == null || (secExerciseUid = facialGuessContent.getSecExerciseUid()) == null) {
            secExerciseUid = "";
        }
        if (getSessionInfo().isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        Conversation conversation = getConversation();
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            str2 = conversationId;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = secExerciseUid;
        c0ff8.LIZ.LJ = "facial_result";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "message");
        if (iMUserLJJ != null) {
            uid = iMUserLJJ.getUid();
        } else {
            uid = null;
        }
        linkedHashMap.put("from_user_id", String.valueOf(uid));
        linkedHashMap.put("chat_type", str);
        linkedHashMap.put("conversation_id", str2);
        C1866710yZG.LJFF("facial_features_challenge_feedback_click", linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState getCommonFacialState() {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialResultCellLogic.getCommonFacialState():com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState");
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        NoticeSessionUtilsKt.LIZJ("FacialResultCell-onWallpaperChange", new ALambdaS879S0100000_48(this, 184), true);
    }

    private final String updateCardContentBgByChatFull(boolean z) {
        FacialGuessCardData result;
        FacialGuessCardData result2;
        if (z) {
            FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData == null || (result2 = facialGuessCardData.getResult()) == null) {
                return null;
            }
            return result2.getCardContentBgDark();
        }
        FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData2 == null || (result = facialGuessCardData2.getResult()) == null) {
            return null;
        }
        return result.getCardContentBg();
    }

    public final void processData(FacialState facialState) {
        String secExerciseAnswerId;
        FacialState basicFacialState = getBasicFacialState(facialState);
        IMFacialRequestViewModel requestViewModel = getRequestViewModel();
        if (requestViewModel == null) {
            setState(new ALambdaS932S0100000_48(basicFacialState, 166));
            return;
        }
        FacialGuessContent facialGuessContent = this.content;
        if (facialGuessContent == null || (secExerciseAnswerId = facialGuessContent.getSecExerciseAnswerId()) == null) {
            secExerciseAnswerId = "";
        }
        requestViewModel.al1(secExerciseAnswerId, new ALambdaS122S0400000_48(this, facialState, requestViewModel, basicFacialState, 5));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FacialResultCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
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
        this.requestViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 105));
        this.onClickListener = new AObjectS754S0100000_48(this, 1);
        this.mobCallback = new ALambdaS879S0100000_48(this, 183);
    }

    private final void setCardInvalid(FacialState facialState) {
        String cardBtnInvalidText;
        String cardBtnBgInvalid;
        FacialGuessCardData result;
        FacialGuessCardData result2;
        FacialGuessCardData result3;
        FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData == null || (result3 = facialGuessCardData.getResult()) == null || (cardBtnInvalidText = result3.getCardBtnInvalidText()) == null) {
            cardBtnInvalidText = "结果已失效";
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601b6);
        FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
        String defaultCardIcon = null;
        if (facialGuessCardData2 != null && (result2 = facialGuessCardData2.getResult()) != null) {
            cardBtnBgInvalid = result2.getCardBtnBgInvalid();
        } else {
            cardBtnBgInvalid = null;
        }
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_facial_guess_card_btn_invalid);
        FacialGuessMessageCard facialGuessCardData3 = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData3 != null && (result = facialGuessCardData3.getResult()) != null) {
            defaultCardIcon = result.getDefaultCardIcon();
        }
        setState(new ALambdaS1S3201000_48(facialState, defaultCardIcon, cardBtnInvalidText, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, cardBtnBgInvalid, drawable, 0));
    }

    private final FacialState getBasicFacialState(FacialState facialState) {
        String cardBtnBgInvalid;
        Drawable drawable;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String cardBtnInvalidText;
        FacialGuessCardData result;
        FacialGuessCardData result2;
        FacialGuessCardData result3;
        FacialGuessCardData result4;
        FacialGuessCardData result5;
        FacialGuessCardData result6;
        String defaultCardIcon = null;
        if (IMFacialManager.LJFF(this.activeStatus, this.exerciseStatus)) {
            IMLog2.LIZ(IMModuleTag.CHAT_MANGGUO_CARD, "result card isActive true", null);
            FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData == null || (result6 = facialGuessCardData.getResult()) == null || (cardBtnInvalidText = result6.getCardBtnText()) == null) {
                cardBtnInvalidText = "查看挑战结果";
            }
            FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData2 != null && (result5 = facialGuessCardData2.getResult()) != null) {
                cardBtnBgInvalid = result5.getCardBtnBg();
            } else {
                cardBtnBgInvalid = null;
            }
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_facial_guess_card_btn_red);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse);
            FacialGuessMessageCard facialGuessCardData3 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData3 != null && (result4 = facialGuessCardData3.getResult()) != null) {
                defaultCardIcon = result4.getDefaultCardIcon();
            }
        } else {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("result card isActive false, activeStatus: ");
            sb.append(this.activeStatus);
            sb.append(", exerciseStatus: ");
            sb.append(this.exerciseStatus);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            FacialGuessMessageCard facialGuessCardData4 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData4 != null && (result3 = facialGuessCardData4.getResult()) != null) {
                cardBtnBgInvalid = result3.getCardBtnBgInvalid();
            } else {
                cardBtnBgInvalid = null;
            }
            drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_facial_guess_card_btn_invalid);
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601b6);
            FacialGuessMessageCard facialGuessCardData5 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData5 == null || (result2 = facialGuessCardData5.getResult()) == null || (cardBtnInvalidText = result2.getCardBtnInvalidText()) == null) {
                cardBtnInvalidText = "结果已失效";
            }
            FacialGuessMessageCard facialGuessCardData6 = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData6 != null && (result = facialGuessCardData6.getResult()) != null) {
                defaultCardIcon = result.getDefaultCardIcon();
            }
        }
        return facialState.copy(facialState.isDarkMode, facialState.icon, defaultCardIcon, facialState.contentBg, facialState.contentBgDefault, facialState.title, facialState.subNameTitle, facialState.subTitle, cardBtnInvalidText, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), facialState.btnTextAlpha, cardBtnBgInvalid, drawable, facialState.onCardClick, facialState.mobAttachCallback);
    }

    private final void setMessageLocalExt(String str, String str2) {
        if (!Intrinsics.areEqual(getCurrentMessage().getLocalExt().get(str), str2)) {
            Map<String, String> localExt = getCurrentMessage().getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put(str, str2);
            C1736770vBg.LJJII(getCurrentMessage());
        }
    }

    public final void proccessResponse(RecognizeSenseAnswerGetResponse response, FacialState commonFacialState) {
        FacialGuessCardData result;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(commonFacialState, "commonFacialState");
        this.response = response;
        this.activeStatus = response.LJJLIIIJLJLI();
        this.exerciseStatus = response.LJJLIIIJLLLLLLLZ();
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ret card proccessResponse, activeStatus: ");
        sb.append(this.activeStatus);
        sb.append(", exerciseStatus: ");
        sb.append(this.exerciseStatus);
        String defaultCardIcon = null;
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        Integer num = this.activeStatus;
        if (num != null) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setFacialGuessStatus(num.intValue());
        }
        FacialState basicFacialState = getBasicFacialState(commonFacialState);
        if (!IMFacialManager.LIZJ()) {
            IMLog2.LIZ(iMModuleTag, "ret card proccessResponse, allActive false", null);
            setCardInvalid(basicFacialState);
            return;
        }
        if (!IMFacialManager.LIZIZ(num)) {
            IMLog2.LIZ(iMModuleTag, "ret card proccessResponse, activeStatus false", null);
            setCardInvalid(basicFacialState);
            return;
        }
        Integer numLJJLIIIJLLLLLLLZ = response.LJJLIIIJLLLLLLLZ();
        if (numLJJLIIIJLLLLLLLZ != null) {
            setMessageLocalExt("a:ex_topic_status", String.valueOf(numLJJLIIIJLLLLLLLZ.intValue()));
        }
        Integer numLJJLIIIJLLLLLLLZ2 = response.LJJLIIIJLLLLLLLZ();
        int value = ExerciseStatusEnum.ExerciseStatusDelete.getValue();
        if (numLJJLIIIJLLLLLLLZ2 == null || numLJJLIIIJLLLLLLLZ2.intValue() != value) {
            int value2 = ExerciseStatusEnum.ExerciseStatusExpired.getValue();
            if (numLJJLIIIJLLLLLLLZ2 == null || numLJJLIIIJLLLLLLLZ2.intValue() != value2) {
                IMLog2.LIZ(iMModuleTag, "ret card proccessResponse, exerciseStatus default", null);
                C0KVA c0kvaLJJLIIJ = response.LJJLIIJ();
                FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
                if (facialGuessCardData != null && (result = facialGuessCardData.getResult()) != null) {
                    defaultCardIcon = result.getDefaultCardIcon();
                }
                setState(new ALambdaS128S1200000_48(basicFacialState, c0kvaLJJLIIJ, defaultCardIcon, 4));
                return;
            }
        }
        IMLog2.LIZ(iMModuleTag, "ret card proccessResponse, exerciseStatus delete or expired", null);
        setCardInvalid(basicFacialState);
    }
}
