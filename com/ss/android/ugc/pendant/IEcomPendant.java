package com.ss.android.ugc.pendant;

import X.C1130850fQO;
import android.app.Activity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public interface IEcomPendant {
    boolean LIZ(Aweme aweme);

    QUIModule LIZIZ();

    void LIZJ(MainPendantStyle mainPendantStyle, Activity activity);

    void LIZLLL(String str);

    void LJ();

    C1130850fQO LJFF();

    void LJI(CharSequence charSequence, CharSequence charSequence2, int i, boolean z);

    void LJII(Function0<? extends QUIModule> function0);

    void LJIIIIZZ(CharSequence charSequence, CharSequence charSequence2, ExtendAreaTextUpdateAnimationType extendAreaTextUpdateAnimationType);

    void LJIIIZ(Activity activity);

    MutableLiveData<Boolean> LJIIJ();

    void LJIIJJI(ExtendAreaUIStyle extendAreaUIStyle);

    boolean isInitialized();

    void release();

    void setProgress(float f);

    void show(Activity activity);

    @Deprecated(message = "线上从未使用，准备废弃")
    void startPendantCount();

    @Deprecated(message = "线上从未使用，准备废弃")
    void stopPendantCount();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExtendAreaTextUpdateAnimationType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExtendAreaTextUpdateAnimationType[] $VALUES;
        public static final ExtendAreaTextUpdateAnimationType DIRECTLY;
        public static final ExtendAreaTextUpdateAnimationType FADE;

        public static EnumEntries<ExtendAreaTextUpdateAnimationType> getEntries() {
            return $ENTRIES;
        }

        public static ExtendAreaTextUpdateAnimationType[] values() {
            return (ExtendAreaTextUpdateAnimationType[]) $VALUES.clone();
        }

        static {
            ExtendAreaTextUpdateAnimationType extendAreaTextUpdateAnimationType = new ExtendAreaTextUpdateAnimationType("DIRECTLY", 0);
            DIRECTLY = extendAreaTextUpdateAnimationType;
            ExtendAreaTextUpdateAnimationType extendAreaTextUpdateAnimationType2 = new ExtendAreaTextUpdateAnimationType("FADE", 1);
            FADE = extendAreaTextUpdateAnimationType2;
            ExtendAreaTextUpdateAnimationType[] extendAreaTextUpdateAnimationTypeArr = {extendAreaTextUpdateAnimationType, extendAreaTextUpdateAnimationType2};
            $VALUES = extendAreaTextUpdateAnimationTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(extendAreaTextUpdateAnimationTypeArr);
        }

        public static ExtendAreaTextUpdateAnimationType valueOf(String str) {
            return (ExtendAreaTextUpdateAnimationType) Enum.valueOf(ExtendAreaTextUpdateAnimationType.class, str);
        }

        public ExtendAreaTextUpdateAnimationType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExtendAreaUIStyle {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExtendAreaUIStyle[] $VALUES;
        public static final ExtendAreaUIStyle V1;
        public static final ExtendAreaUIStyle V2;

        public static EnumEntries<ExtendAreaUIStyle> getEntries() {
            return $ENTRIES;
        }

        public static ExtendAreaUIStyle[] values() {
            return (ExtendAreaUIStyle[]) $VALUES.clone();
        }

        static {
            ExtendAreaUIStyle extendAreaUIStyle = new ExtendAreaUIStyle("V1", 0);
            V1 = extendAreaUIStyle;
            ExtendAreaUIStyle extendAreaUIStyle2 = new ExtendAreaUIStyle("V2", 1);
            V2 = extendAreaUIStyle2;
            ExtendAreaUIStyle[] extendAreaUIStyleArr = {extendAreaUIStyle, extendAreaUIStyle2};
            $VALUES = extendAreaUIStyleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(extendAreaUIStyleArr);
        }

        public static ExtendAreaUIStyle valueOf(String str) {
            return (ExtendAreaUIStyle) Enum.valueOf(ExtendAreaUIStyle.class, str);
        }

        public ExtendAreaUIStyle(String str, int i) {
        }
    }
}
