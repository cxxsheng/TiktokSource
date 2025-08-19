package com.ss.android.ugc.aweme.challenge.api;

import X.C1330500kcP;
import X.C1338930kq0;
import X.C1338970kq4;
import X.C21426618mT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.topic.util.ServiceDelegateUtils;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes22.dex */
public final class ChallengeApiUtils {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TemplateType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TemplateType[] $VALUES;
        public static final TemplateType AIGC;
        public static final TemplateType ImageText;
        public static final TemplateType LokiEffect;
        public static final TemplateType Pixel;
        public static final TemplateType Unknown;
        public static final TemplateType Vimo;
        public static final TemplateType Xingtu;
        public final int num;

        public static EnumEntries<TemplateType> getEntries() {
            return $ENTRIES;
        }

        public final int getNum() {
            return this.num;
        }

        public static TemplateType[] values() {
            return (TemplateType[]) $VALUES.clone();
        }

        static {
            TemplateType templateType = new TemplateType("LokiEffect", 0, 1);
            LokiEffect = templateType;
            TemplateType templateType2 = new TemplateType("Xingtu", 1, 2);
            Xingtu = templateType2;
            TemplateType templateType3 = new TemplateType("Vimo", 2, 3);
            Vimo = templateType3;
            TemplateType templateType4 = new TemplateType("Pixel", 3, 4);
            Pixel = templateType4;
            TemplateType templateType5 = new TemplateType("ImageText", 4, 5);
            ImageText = templateType5;
            TemplateType templateType6 = new TemplateType("AIGC", 5, 6);
            AIGC = templateType6;
            TemplateType templateType7 = new TemplateType("Unknown", 6, 99);
            Unknown = templateType7;
            TemplateType[] templateTypeArr = {templateType, templateType2, templateType3, templateType4, templateType5, templateType6, templateType7};
            $VALUES = templateTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(templateTypeArr);
        }

        public static TemplateType valueOf(String str) {
            return (TemplateType) Enum.valueOf(TemplateType.class, str);
        }

        public TemplateType(String str, int i, int i2) {
            this.num = i2;
        }
    }

    public static ChallengeDetail LIZIZ(C1338930kq0 requestParams) throws ExecutionException, InterruptedException {
        String str;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        if (requestParams.LIZLLL) {
            str = ChallengeApi.LIZLLL;
            C21426618mT.LIZ("商业化挑战页", "请求挑战赛详情页数据");
        } else {
            str = ChallengeApi.LIZ;
        }
        ChallengeDetail challengeDetail = ChallengeApi.LJII.getChallengeDetail(str, CommonUtilsKt.LJIIIZ(requestParams.LJ)).get();
        BaseHttpRequestInfo<?> requestInfo = challengeDetail.getRequestInfo();
        if (requestInfo != null) {
            long j = requestInfo.totalTime;
            if (C1330500kcP.LJII == 0) {
                C1330500kcP.LJII = j;
            }
        }
        return challengeDetail;
    }

    public static C1338930kq0 LIZ(int i, String str, String str2, boolean z) {
        String string;
        User curUser;
        boolean zLJIIJ = ServiceDelegateUtils.LIZ().LJIIJ(str);
        C1338930kq0 c1338930kq0 = new C1338930kq0(zLJIIJ);
        Pair value = TuplesKt.to(str, Boolean.valueOf(z));
        Intrinsics.checkNotNullParameter(value, "value");
        Object first = value.getFirst();
        String strValueOf = String.valueOf(((Boolean) value.getSecond()).booleanValue() ? 1 : 0);
        C1338970kq4 c1338970kq4 = c1338930kq0.LJFF;
        KProperty<?>[] kPropertyArr = C1338930kq0.LJIILJJIL;
        c1338970kq4.LIZJ(c1338930kq0, kPropertyArr[0], strValueOf);
        C1338970kq4 c1338970kq42 = c1338930kq0.LJFF;
        KProperty<?> property = kPropertyArr[0];
        c1338970kq42.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        if (Intrinsics.areEqual(c1338970kq42.LIZ(c1338930kq0), ProfileManager.VERSION)) {
            c1338930kq0.LJI.LIZJ(c1338930kq0, kPropertyArr[1], first);
        } else {
            c1338930kq0.LJII.LIZJ(c1338930kq0, kPropertyArr[2], first);
        }
        if (zLJIIJ && str2 != null && str2.length() != 0) {
            c1338930kq0.LJIIIIZZ.LIZJ(c1338930kq0, kPropertyArr[3], str2);
        }
        c1338930kq0.LJIIIZ.LIZJ(c1338930kq0, kPropertyArr[4], String.valueOf(i));
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
            string = Integer.valueOf(curUser.recommendAgeStage).toString();
        } else {
            string = null;
        }
        c1338930kq0.LJIIJ.LIZJ(c1338930kq0, kPropertyArr[5], string);
        return c1338930kq0;
    }
}
