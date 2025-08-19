package com.ss.android.ugc.aweme.feed.llm.store;

import X.C411540Fy9;
import X.C704102iC;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.llm.exp.LLMInteractiveRecommendExp;
import com.ss.android.ugc.aweme.feed.llm.exp.LLMInteractiveRecommendSetting;
import com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public abstract class LLMEntrance {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LLMEntrance[] $VALUES;
    public static final LLMEntrance BAR;
    public static final LLMEntrance FEEDBACK_BAR;
    public static final LLMEntrance MULTIPLE_CARD;
    public final C704102iC<Long> lastShowTSKeva;
    public final int sAppearAt;
    public final int sDuration;
    public final float sInterval;
    public final int sMaximumShowTimesPerDay;
    public final C704102iC<Integer> showTimesTodayKeva;
    public final String type;

    public LLMEntrance() {
        throw null;
    }

    public static EnumEntries<LLMEntrance> getEntries() {
        return $ENTRIES;
    }

    public abstract boolean getEnable();

    public final int getSAppearAt() {
        return this.sAppearAt;
    }

    public final int getSDuration() {
        return this.sDuration;
    }

    public final float getSInterval() {
        return this.sInterval;
    }

    public final int getSMaximumShowTimesPerDay() {
        return this.sMaximumShowTimesPerDay;
    }

    public final String getType() {
        return this.type;
    }

    public static LLMEntrance[] values() {
        return (LLMEntrance[]) $VALUES.clone();
    }

    public final float getNextShowTs() {
        return getLastShowTS() + (this.sInterval * 60000);
    }

    public final long getLastShowTS() {
        return ((Number) this.lastShowTSKeva.LIZ($$delegatedProperties[1])).longValue();
    }

    public final int getShowTimesToday() {
        return ((Number) this.showTimesTodayKeva.LIZ($$delegatedProperties[0])).intValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(LLMEntrance.class, "showTimesToday", "getShowTimesToday()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(LLMEntrance.class, "lastShowTS", "getLastShowTS()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LLMEntrance lLMEntrance = new LLMEntrance("MULTIPLE_CARD", 0) { // from class: com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance.MULTIPLE_CARD
            @Override // com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance
            public boolean getEnable() {
                if (LLMInteractiveRecommendExp.LIZ() && ((Number) LLMInteractiveRecommendExp.LIZ.getValue()).intValue() == 2) {
                    return true;
                }
                return false;
            }

            {
                float fLJFF = LLMInteractiveRecommendSetting.LIZ().LJFF();
                int iLJI = LLMInteractiveRecommendSetting.LIZ().LJI();
                int iLIZLLL = LLMInteractiveRecommendSetting.LIZ().LIZLLL();
                int iLJ = LLMInteractiveRecommendSetting.LIZ().LJ();
            }
        };
        MULTIPLE_CARD = lLMEntrance;
        LLMEntrance lLMEntrance2 = new LLMEntrance("BAR", 1) { // from class: com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance.BAR
            @Override // com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance
            public boolean getEnable() {
                if (LLMInteractiveRecommendExp.LIZ() && ((Number) LLMInteractiveRecommendExp.LIZ.getValue()).intValue() == 1) {
                    return true;
                }
                return false;
            }

            {
                float fLIZIZ = LLMInteractiveRecommendSetting.LIZ().LIZIZ();
                int iLIZJ = LLMInteractiveRecommendSetting.LIZ().LIZJ();
                int iLJIIL = LLMInteractiveRecommendSetting.LIZ().LJIIL();
                int iLIZ = LLMInteractiveRecommendSetting.LIZ().LIZ();
            }
        };
        BAR = lLMEntrance2;
        LLMEntrance lLMEntrance3 = new LLMEntrance("FEEDBACK_BAR", 2) { // from class: com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance.FEEDBACK_BAR
            @Override // com.ss.android.ugc.aweme.feed.llm.store.LLMEntrance
            public boolean getEnable() {
                if (LLMInteractiveRecommendExp.LIZ() && ((Number) LLMInteractiveRecommendExp.LIZ.getValue()).intValue() == 1) {
                    return true;
                }
                return false;
            }

            {
                float fLJIIIZ = LLMInteractiveRecommendSetting.LIZ().LJIIIZ();
                int iLJIIJ = LLMInteractiveRecommendSetting.LIZ().LJIIJ();
                int iLJII = LLMInteractiveRecommendSetting.LIZ().LJII();
                int iLJIIIIZZ = LLMInteractiveRecommendSetting.LIZ().LJIIIIZZ();
            }
        };
        FEEDBACK_BAR = lLMEntrance3;
        LLMEntrance[] lLMEntranceArr = {lLMEntrance, lLMEntrance2, lLMEntrance3};
        $VALUES = lLMEntranceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lLMEntranceArr);
    }

    public static LLMEntrance valueOf(String str) {
        return (LLMEntrance) Enum.valueOf(LLMEntrance.class, str);
    }

    public final void setLastShowTS(long j) {
        this.lastShowTSKeva.LIZJ($$delegatedProperties[1], Long.valueOf(j));
    }

    public final void setShowTimesToday(int i) {
        this.showTimesTodayKeva.LIZJ($$delegatedProperties[0], Integer.valueOf(i));
    }

    public LLMEntrance(String str, int i, String str2, float f, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this.type = str2;
        this.sInterval = f;
        this.sMaximumShowTimesPerDay = i2;
        this.sAppearAt = i3;
        this.sDuration = i4;
        Keva keva = C411540Fy9.LIZ;
        Intrinsics.checkNotNullExpressionValue(keva, "access$getRepo$p(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append(name());
        sb.append("_show_times_today");
        this.showTimesTodayKeva = new C704102iC<>(keva, StringBuilderCache.release(sb), Integer.TYPE);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(AccountProxyService.userService().getCurUserId());
        sb2.append(name());
        sb2.append("_last_show_ts");
        this.lastShowTSKeva = new C704102iC<>(keva, StringBuilderCache.release(sb2), Long.TYPE);
        AccountProxyService.get().userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.1Ceu
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "LLMEntrance";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                C704102iC<Integer> c704102iC = this.a.showTimesTodayKeva;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.a.name());
                sb3.append("_show_times_today");
                c704102iC.LIZIZ(StringBuilderCache.release(sb3));
                C704102iC<Long> c704102iC2 = this.a.lastShowTSKeva;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.a.name());
                sb4.append("_last_show_ts");
                c704102iC2.LIZIZ(StringBuilderCache.release(sb4));
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                String uid;
                if (user != null && (uid = user.getUid()) != null) {
                    LLMEntrance lLMEntrance = this.a;
                    C704102iC<Integer> c704102iC = lLMEntrance.showTimesTodayKeva;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(uid);
                    sb3.append(lLMEntrance.name());
                    sb3.append("_show_times_today");
                    c704102iC.LIZIZ(StringBuilderCache.release(sb3));
                    C704102iC<Long> c704102iC2 = lLMEntrance.lastShowTSKeva;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(uid);
                    sb4.append(lLMEntrance.name());
                    sb4.append("_last_show_ts");
                    c704102iC2.LIZIZ(StringBuilderCache.release(sb4));
                }
            }
        });
    }
}
