package com.ss.android.ugc.aweme.search.videoabstract.detailbutton;

import X.C1211190hVy;
import X.C1211210hW0;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class AbstractSize {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AbstractSize[] $VALUES;
    public static final C1211210hW0 Companion;
    public static final AbstractSize LARGE;
    public static final AbstractSize NORMAl;
    public static final AbstractSize SUPER_LARGE;
    public final C1211190hVy data;
    public final float scale;

    public static EnumEntries<AbstractSize> getEntries() {
        return $ENTRIES;
    }

    public final C1211190hVy getData() {
        return this.data;
    }

    public final float getScale() {
        return this.scale;
    }

    public static AbstractSize[] values() {
        return (AbstractSize[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(", scale=");
        sb.append(this.scale);
        sb.append(", data=");
        sb.append(this.data);
        return StringBuilderCache.release(sb);
    }

    static {
        AbstractSize abstractSize = new AbstractSize("NORMAl", 0, 1.0f, new C1211190hVy(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        NORMAl = abstractSize;
        AbstractSize abstractSize2 = new AbstractSize("LARGE", 1, 1.15f, new C1211190hVy(TypedValue.applyDimension(1, (float) 17.18d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, (float) 15.27d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, (float) 41.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        LARGE = abstractSize2;
        AbstractSize abstractSize3 = new AbstractSize("SUPER_LARGE", 2, 1.3f, new C1211190hVy(TypedValue.applyDimension(1, (float) 19.2d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, (float) 17.28d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, (float) 44.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        SUPER_LARGE = abstractSize3;
        AbstractSize[] abstractSizeArr = {abstractSize, abstractSize2, abstractSize3};
        $VALUES = abstractSizeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(abstractSizeArr);
        Companion = new C1211210hW0();
    }

    public static AbstractSize valueOf(String str) {
        return (AbstractSize) Enum.valueOf(AbstractSize.class, str);
    }

    public AbstractSize(String str, int i, float f, C1211190hVy c1211190hVy) {
        this.scale = f;
        this.data = c1211190hVy;
    }
}
