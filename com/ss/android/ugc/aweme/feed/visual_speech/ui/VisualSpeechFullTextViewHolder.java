package com.ss.android.ugc.aweme.feed.visual_speech.ui;

import Y.AObjectS157S0100000_19;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class VisualSpeechFullTextViewHolder extends RecyclerView.ViewHolder {
    public final TextView a;
    public final View b;
    public int c;
    public Companion.SectionStatus d;
    public long e;
    public final AObjectS157S0100000_19 f;

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class SectionStatus {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ SectionStatus[] $VALUES;
            public static final SectionStatus LIVE;
            public static final SectionStatus PLAY;

            public static EnumEntries<SectionStatus> getEntries() {
                return $ENTRIES;
            }

            public static SectionStatus[] values() {
                return (SectionStatus[]) $VALUES.clone();
            }

            static {
                SectionStatus sectionStatus = new SectionStatus("PLAY", 0);
                PLAY = sectionStatus;
                SectionStatus sectionStatus2 = new SectionStatus("LIVE", 1);
                LIVE = sectionStatus2;
                SectionStatus[] sectionStatusArr = {sectionStatus, sectionStatus2};
                $VALUES = sectionStatusArr;
                $ENTRIES = EnumEntriesKt.enumEntries(sectionStatusArr);
            }

            public static SectionStatus valueOf(String str) {
                return (SectionStatus) Enum.valueOf(SectionStatus.class, str);
            }

            public SectionStatus(String str, int i) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechFullTextViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jr_res_0x7f0abfe3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4e__res_0x7f0ac57b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = -2;
        this.d = Companion.SectionStatus.PLAY;
        this.e = -1L;
        this.f = new AObjectS157S0100000_19(this, 60);
    }

    public final void h2(Integer num) {
        Companion.SectionStatus sectionStatus;
        Companion.SectionStatus sectionStatus2;
        int i = this.c;
        if (num != null && num.intValue() == i && (sectionStatus2 = Companion.SectionStatus.LIVE) != this.d) {
            this.d = sectionStatus2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id._4e__res_0x7f0ac57b).setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f0815d5));
            return;
        }
        int i2 = this.c;
        if ((num != null && num.intValue() == i2) || (sectionStatus = Companion.SectionStatus.PLAY) == this.d) {
            return;
        }
        this.d = sectionStatus;
        this.b.setBackground(null);
    }
}
