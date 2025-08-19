package com.ss.android.ugc.aweme.profile.ui.tab;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class FireFoxTabRegister {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FireFoxTabRegister[] $VALUES;
    public static final FireFoxTabRegister FIRE_FOX_FAV_TAB;
    public final Function1<User, Boolean> shouldAddWhenInit;
    public final int tabType = 2;
    public final String tabName = "喜欢";

    public static EnumEntries<FireFoxTabRegister> getEntries() {
        return $ENTRIES;
    }

    public final Function1<User, Boolean> getShouldAddWhenInit() {
        return this.shouldAddWhenInit;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final int getTabType() {
        return this.tabType;
    }

    public static FireFoxTabRegister[] values() {
        return (FireFoxTabRegister[]) $VALUES.clone();
    }

    static {
        FireFoxTabRegister fireFoxTabRegister = new FireFoxTabRegister(AFLambdaS396S0000000_38.get$arr$(428));
        FIRE_FOX_FAV_TAB = fireFoxTabRegister;
        FireFoxTabRegister[] fireFoxTabRegisterArr = {fireFoxTabRegister};
        $VALUES = fireFoxTabRegisterArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fireFoxTabRegisterArr);
    }

    public FireFoxTabRegister(Function1 function1) {
        this.shouldAddWhenInit = function1;
    }

    public static FireFoxTabRegister valueOf(String str) {
        return (FireFoxTabRegister) Enum.valueOf(FireFoxTabRegister.class, str);
    }
}
