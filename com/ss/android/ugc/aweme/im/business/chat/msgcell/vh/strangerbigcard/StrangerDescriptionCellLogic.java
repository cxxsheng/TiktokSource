package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.strangerbigcard;

import X.C1704980uMP;
import X.C1722330uoO;
import X.C1750190vXK;
import X.C1750750vYE;
import X.C1AK7;
import X.C570970MKu;
import Y.AObjectS171S0100000_34;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.PersonalTagStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS19S0410000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class StrangerDescriptionCellLogic extends AbsCellLogic<StrangerDescriptionState, StrangerDescriptionCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1704980uMP<C570970MKu> param;
    public final List<C1750750vYE> remoteUserTagInfoList;
    public final ReadOnlyProperty userInfoServiceLogic$delegate;

    public final C1704980uMP<C570970MKu> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C570970MKu getSplitData() {
        return (C570970MKu) this.param.LIZIZ;
    }

    private final AbsUserInfoServiceLogic getUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.userInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StrangerDescriptionCellLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        IMUser singleChatFromUser;
        SessionInfo sessionInfo = getSessionInfo();
        if (sessionInfo != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null) {
            setState(singleChatFromUser, false);
        }
    }

    private final List<C1750750vYE> getLocalTagInfo() {
        String conversationId;
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        SessionInfo sessionInfo = getSessionInfo();
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        return GsonUtil.LJIILIIL(iMKevaConfigLIZ.getStrangerTagInfo(conversationId), C1750750vYE[].class);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        C1AK7<IMUser> c1ak7LJIJ;
        super.onCreate();
        AbsUserInfoServiceLogic userInfoServiceLogic = getUserInfoServiceLogic();
        if (userInfoServiceLogic != null && (c1ak7LJIJ = userInfoServiceLogic.LJIJ()) != null) {
            c1ak7LJIJ.LIZLLL(getActivity(), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 646), 86));
        }
    }

    private final boolean filterTag(PersonalTagStruct personalTagStruct) {
        if (personalTagStruct == null || personalTagStruct.getTagType() == 0 || personalTagStruct.getTagType() == 999) {
            return true;
        }
        return false;
    }

    private final void saveTagInfo(List<C1750750vYE> list) {
        String conversationId;
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        SessionInfo sessionInfo = getSessionInfo();
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        iMKevaConfigLIZ.setStrangerTagInfo(conversationId, GsonUtil.LJIIIZ(list));
    }

    public final String getImUserStatus(IMUser iMUser) {
        if (iMUser != null) {
            if (iMUser.getFollowerStatus() == 1) {
                return "对方关注了你";
            }
            if (iMUser.getFollowStatus() == 1) {
                return "你关注了对方";
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StrangerDescriptionCellLogic(C1704980uMP<? extends C570970MKu> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.userInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.remoteUserTagInfoList = new ArrayList();
    }

    public final void setState(IMUser iMUser, boolean z) {
        Drawable drawableMutate;
        Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f080d8e);
        if (drawable != null) {
            drawableMutate = drawable.mutate();
        } else {
            drawableMutate = null;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = R.color.__res_0x7f060198;
        if (C1722330uoO.LIZ(Boolean.valueOf(getSessionInfo().getFromHalfScreen()), getSessionInfo().getConversationId()) && (drawableMutate instanceof GradientDrawable)) {
            intRef.element = R.color.ConstTextInverse;
            ((GradientDrawable) drawableMutate).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060192));
        }
        setState(new ALambdaS19S0410000_34(iMUser, this, z, drawableMutate, intRef, 1));
    }

    public final List<C1750750vYE> getTagInfo(IMUser iMUser, boolean z) {
        String lightImageUrl;
        if (iMUser == null) {
            return new ArrayList();
        }
        if (!z) {
            if (this.remoteUserTagInfoList.size() > 0) {
                return this.remoteUserTagInfoList;
            }
            List<C1750750vYE> localTagInfo = getLocalTagInfo();
            if (localTagInfo != null) {
                return localTagInfo;
            }
            return new ArrayList();
        }
        this.remoteUserTagInfoList.clear();
        List<PersonalTagStruct> personalTagList = iMUser.getPersonalTagList();
        if (personalTagList == null) {
            saveTagInfo(this.remoteUserTagInfoList);
            return this.remoteUserTagInfoList;
        }
        for (PersonalTagStruct personalTagStruct : personalTagList) {
            if (!filterTag(personalTagStruct)) {
                if (personalTagStruct.getTagType() == 4) {
                    this.remoteUserTagInfoList.add(new C1750750vYE(iMUser.getSchoolName(), null));
                } else {
                    if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                        lightImageUrl = personalTagStruct.getTagImageUrl();
                    } else {
                        lightImageUrl = personalTagStruct.getLightImageUrl();
                    }
                    this.remoteUserTagInfoList.add(new C1750750vYE(personalTagStruct.getText(), lightImageUrl));
                }
            }
        }
        saveTagInfo(this.remoteUserTagInfoList);
        return this.remoteUserTagInfoList;
    }
}
