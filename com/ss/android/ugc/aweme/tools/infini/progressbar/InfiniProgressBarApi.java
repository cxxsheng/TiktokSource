package com.ss.android.ugc.aweme.tools.infini.progressbar;

import X.AbstractC769270Tzm;
import X.AbstractC769320Tzr;
import X.InterfaceC383470Ety;
import androidx.lifecycle.MutableLiveData;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes11.dex */
public interface InfiniProgressBarApi extends InterfaceC383470Ety {
    void Lb(AbstractC769320Tzr abstractC769320Tzr);

    void SI(AbstractC769270Tzm abstractC769270Tzm);

    void aA0();

    void dP0();

    void hide();

    MutableLiveData j91();

    MutableLiveData me1();

    void qc1(boolean z, InterceptReason interceptReason);

    void show();

    void xg1(float f, int i);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InterceptReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InterceptReason[] $VALUES;
        public static final InterceptReason GenericTemplate;

        public static EnumEntries<InterceptReason> getEntries() {
            return $ENTRIES;
        }

        public static InterceptReason[] values() {
            return (InterceptReason[]) $VALUES.clone();
        }

        static {
            InterceptReason interceptReason = new InterceptReason();
            GenericTemplate = interceptReason;
            InterceptReason[] interceptReasonArr = {interceptReason};
            $VALUES = interceptReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(interceptReasonArr);
        }

        public static InterceptReason valueOf(String str) {
            return (InterceptReason) Enum.valueOf(InterceptReason.class, str);
        }
    }
}
