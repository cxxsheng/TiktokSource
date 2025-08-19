package com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel;

import X.C434901fs;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public final class ShoppingGuideActivityViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public String a = UIType.NORMAL.getValue();
    public boolean b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData d;
    public final MutableLiveData<Boolean> e;
    public final Lazy f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UIType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UIType[] $VALUES;
        public static final UIType MIX;
        public static final UIType NEW;
        public static final UIType NORMAL;
        public final String value;

        public static EnumEntries<UIType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static UIType[] values() {
            return (UIType[]) $VALUES.clone();
        }

        static {
            UIType uIType = new UIType("NORMAL", 0, "0");
            NORMAL = uIType;
            UIType uIType2 = new UIType("NEW", 1, ProfileManager.VERSION);
            NEW = uIType2;
            UIType uIType3 = new UIType("MIX", 2, "2");
            MIX = uIType3;
            UIType[] uITypeArr = {uIType, uIType2, uIType3};
            $VALUES = uITypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(uITypeArr);
        }

        public static UIType valueOf(String str) {
            return (UIType) Enum.valueOf(UIType.class, str);
        }

        public UIType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public ShoppingGuideActivityViewModel() {
        Boolean bool = Boolean.FALSE;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(bool);
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        this.e = new MutableLiveData<>(bool);
        this.f = LazyKt__LazyJVMKt.lazy((ShoppingGuideActivityViewModel$commonKeva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideActivityViewModel$commonKeva$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Keva invoke() {
                return C434901fs.LIZ("commerce_llm_shopping_guide");
            }
        });
    }
}
