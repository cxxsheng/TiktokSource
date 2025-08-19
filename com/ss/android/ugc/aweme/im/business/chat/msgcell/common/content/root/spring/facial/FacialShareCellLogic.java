package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial;

import X.C0MXR;
import X.C1704980uMP;
import X.C1750190vXK;
import X.C2201271Ayo;
import X.C693502gU;
import Y.AObjectS754S0100000_48;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.setting.FacialGuessCardData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FacialShareCellLogic extends AbsCellLogic<FacialState, FacialShareCellUI> {
    public Integer activeStatus;
    public final FacialGuessContent content;
    public final Function0<Unit> mobCallback;
    public final Function2<View, SessionInfo, Unit> onClickListener;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final Integer getActiveStatus() {
        return this.activeStatus;
    }

    public final FacialGuessContent getContent() {
        return this.content;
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
        C693502gU.LIZ("FacialShareCell-asyncUpdateState", new ALambdaS879S0100000_48(this, 185));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
        C2201271Ayo.LIZ.clear();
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialShareCellLogic.mobClick():void");
    }

    public final FacialState getCommonFacialState() {
        Drawable drawable;
        String cardTitle;
        String cardSubTitle;
        FacialGuessCardData share;
        FacialGuessCardData share2;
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
        if (facialGuessCardData == null || (share2 = facialGuessCardData.getShare()) == null || (cardTitle = share2.getCardTitle()) == null) {
            cardTitle = "一眼认出我";
        }
        FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData2 == null || (share = facialGuessCardData2.getShare()) == null || (cardSubTitle = share.getCardSubTitle()) == null) {
            cardSubTitle = "是否是真朋友，找出五官见分晓";
        }
        return new FacialState(zLJIIJJI, null, null, strUpdateCardContentBgByChatFull, drawable, cardTitle, null, cardSubTitle, null, null, null, null, null, this.onClickListener, this.mobCallback);
    }

    public final void setActiveStatus(Integer num) {
        this.activeStatus = num;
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
        NoticeSessionUtilsKt.LIZJ("FacialShareCell-onWallpaperChange", new ALambdaS879S0100000_48(this, 189), true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FacialShareCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        FacialGuessContent facialGuessContent;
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
        this.onClickListener = new AObjectS754S0100000_48(this, 2);
        this.mobCallback = new ALambdaS879S0100000_48(this, 188);
    }

    public final void setCommonCard(final FacialState facialState) {
        final String cardBtnText;
        final String cardBtnBg;
        FacialGuessCardData share;
        FacialGuessCardData share2;
        FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData == null || (share2 = facialGuessCardData.getShare()) == null || (cardBtnText = share2.getCardBtnText()) == null) {
            cardBtnText = "去看看";
        }
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse);
        FacialGuessMessageCard facialGuessCardData2 = SpringFacialSettings.LIZ().getFacialGuessCardData();
        if (facialGuessCardData2 != null && (share = facialGuessCardData2.getShare()) != null) {
            cardBtnBg = share.getCardBtnBg();
        } else {
            cardBtnBg = null;
        }
        final Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_facial_guess_card_btn_red);
        setState(new Function1<FacialState, FacialState>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialShareCellLogic.setCommonCard.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ FacialState invoke(FacialState facialState2) {
                FacialState setState = facialState2;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                FacialState facialState3 = facialState;
                return facialState3.copy(facialState3.isDarkMode, facialState3.icon, facialState3.iconDefault, facialState3.contentBg, facialState3.contentBgDefault, facialState3.title, facialState3.subNameTitle, facialState3.subTitle, cardBtnText, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), facialState3.btnTextAlpha, cardBtnBg, drawable, facialState3.onCardClick, facialState3.mobAttachCallback);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setCardInvalid(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState r13) {
        /*
            r12 = this;
            r5 = r13
            boolean r0 = r5.isDarkMode()
            if (r0 == 0) goto Lfe
            com.ss.android.ugc.aweme.im.setting.FacialData r0 = com.ss.android.ugc.aweme.im.setting.SpringFacialSettings.LIZ()
            com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard r0 = r0.getFacialGuessCardData()
            if (r0 == 0) goto L114
            com.ss.android.ugc.aweme.im.setting.FacialGuessCardData r0 = r0.getGame()
            if (r0 == 0) goto L114
            java.lang.String r9 = r0.getCardBtnBgDark()
        L1b:
            android.content.Context r1 = r12.getContext()
            r0 = 2131245779(0x7f083ad3, float:1.8108044E38)
            android.graphics.drawable.Drawable r10 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            android.content.Context r1 = r12.getContext()
            r0 = 2131100050(0x7f060192, float:1.781247E38)
            int r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            java.lang.Integer r2 = r12.activeStatus
            com.im.platform.PlatformAbility r3 = com.im.platform.PlatformAbility.LIZIZ
            X.0vPb r0 = r3.getAccount()
            boolean r0 = r0.LJIIL()
            r4 = 1
            if (r0 != 0) goto L60
            com.ss.android.ugc.aweme.im.service.model.IMUser$Companion r1 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion
            X.0vPb r0 = r3.getAccount()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r1.fromUser(r0)
            java.util.List r3 = r0.getRoleIds()
            if (r3 == 0) goto Lb8
            r0 = 42
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r3.contains(r0)
            if (r0 != r4) goto Lb8
        L60:
            com.ss.android.ugc.aweme.im.setting.FacialData r0 = com.ss.android.ugc.aweme.im.setting.SpringFacialSettings.LIZ()
            com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard r0 = r0.getFacialGuessCardData()
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.im.setting.FacialGuessCardData r0 = r0.getShare()
            if (r0 == 0) goto L76
            java.lang.String r6 = r0.getCardBtnDownInvalidText()
            if (r6 != 0) goto L78
        L76:
            java.lang.String r6 = "暂无参与资格"
        L78:
            boolean r0 = r5.isDarkMode()
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.im.setting.FacialData r0 = com.ss.android.ugc.aweme.im.setting.SpringFacialSettings.LIZ()
            com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard r0 = r0.getFacialGuessCardData()
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.im.setting.FacialGuessCardData r0 = r0.getGame()
            if (r0 == 0) goto L9c
            float r8 = r0.getAlphaDark()
        L92:
            kotlin.jvm.internal.ALambdaS0S2201001_48 r4 = new kotlin.jvm.internal.ALambdaS0S2201001_48
            r11 = 2
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r12.setState(r4)
            return
        L9c:
            r8 = 1041865114(0x3e19999a, float:0.15)
            goto L92
        La0:
            com.ss.android.ugc.aweme.im.setting.FacialData r0 = com.ss.android.ugc.aweme.im.setting.SpringFacialSettings.LIZ()
            com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard r0 = r0.getFacialGuessCardData()
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.aweme.im.setting.FacialGuessCardData r0 = r0.getGame()
            if (r0 == 0) goto Lb5
            float r8 = r0.getAlphaLight()
            goto L92
        Lb5:
            r8 = 1065353216(0x3f800000, float:1.0)
            goto L92
        Lb8:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMMangoFacialGuessBlockExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L60
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMMangoFacialGuessExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.im.service.model.ExerciseActivityStatusEnum r0 = com.ss.android.ugc.aweme.im.service.model.ExerciseActivityStatusEnum.ExerciseActivityStatusNotHit
            int r1 = r0.getValue()
            if (r2 == 0) goto Le4
            int r0 = r2.intValue()
            if (r0 != r1) goto Le4
            goto L60
        Le4:
            com.ss.android.ugc.aweme.im.setting.FacialData r0 = com.ss.android.ugc.aweme.im.setting.SpringFacialSettings.LIZ()
            com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard r0 = r0.getFacialGuessCardData()
            if (r0 == 0) goto Lfa
            com.ss.android.ugc.aweme.im.setting.FacialGuessCardData r0 = r0.getShare()
            if (r0 == 0) goto Lfa
            java.lang.String r6 = r0.getCardBtnInvalidText()
            if (r6 != 0) goto L78
        Lfa:
            java.lang.String r6 = "活动已结束"
            goto L78
        Lfe:
            com.ss.android.ugc.aweme.im.setting.FacialData r0 = com.ss.android.ugc.aweme.im.setting.SpringFacialSettings.LIZ()
            com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard r0 = r0.getFacialGuessCardData()
            if (r0 == 0) goto L114
            com.ss.android.ugc.aweme.im.setting.FacialGuessCardData r0 = r0.getGame()
            if (r0 == 0) goto L114
            java.lang.String r9 = r0.getCardBtnBg()
            goto L1b
        L114:
            r9 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialShareCellLogic.setCardInvalid(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState):void");
    }
}
