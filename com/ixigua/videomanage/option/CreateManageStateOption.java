package com.ixigua.videomanage.option;

import X.C2353241GxL;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PUBLISH_FAILED' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes48.dex */
public final class CreateManageStateOption {
    public static final /* synthetic */ CreateManageStateOption[] $VALUES;
    public static final CreateManageStateOption FAIL;
    public static final CreateManageStateOption PUBLISHED;
    public static final CreateManageStateOption PUBLISHED_TOP;
    public static final CreateManageStateOption PUBLISHED_UNTOP;
    public static final CreateManageStateOption PUBLISH_FAILED;
    public static final CreateManageStateOption REVIEWING;
    public static final CreateManageStateOption REVIEWING_AGAIN;
    public static final CreateManageStateOption SELF_SHOW;
    public static final CreateManageStateOption TIME_PUBLISH;
    public static final CreateManageStateOption TRANSCODEIND;
    public final List<C2353241GxL> optionList;

    public static CreateManageStateOption valueOf(String str) {
        return (CreateManageStateOption) Enum.valueOf(CreateManageStateOption.class, str);
    }

    public static CreateManageStateOption[] values() {
        return (CreateManageStateOption[]) $VALUES.clone();
    }

    public final List<C2353241GxL> getOptionList() {
        return this.optionList;
    }

    static {
        C2353241GxL c2353241GxL = C2353241GxL.LIZIZ;
        C2353241GxL c2353241GxL2 = C2353241GxL.LJIIIIZZ;
        CreateManageStateOption createManageStateOption = new CreateManageStateOption("PUBLISH_FAILED", 0, CollectionsKt__CollectionsKt.arrayListOf(c2353241GxL2));
        PUBLISH_FAILED = createManageStateOption;
        C2353241GxL c2353241GxL3 = C2353241GxL.LIZIZ;
        CreateManageStateOption createManageStateOption2 = new CreateManageStateOption("TRANSCODEIND", 1, CollectionsKt__CollectionsKt.arrayListOf(c2353241GxL3, c2353241GxL2));
        TRANSCODEIND = createManageStateOption2;
        C2353241GxL c2353241GxL4 = C2353241GxL.LJIIIZ;
        CreateManageStateOption createManageStateOption3 = new CreateManageStateOption("REVIEWING", 2, CollectionsKt__CollectionsKt.arrayListOf(c2353241GxL4, c2353241GxL3, c2353241GxL2));
        REVIEWING = createManageStateOption3;
        CreateManageStateOption createManageStateOption4 = new CreateManageStateOption("REVIEWING_AGAIN", 3, CollectionsKt__CollectionsKt.arrayListOf(c2353241GxL4, c2353241GxL3, c2353241GxL2));
        REVIEWING_AGAIN = createManageStateOption4;
        CreateManageStateOption createManageStateOption5 = new CreateManageStateOption("FAIL", 4, CollectionsKt__CollectionsKt.arrayListOf(c2353241GxL4, c2353241GxL3, c2353241GxL2));
        FAIL = createManageStateOption5;
        C2353241GxL c2353241GxL5 = C2353241GxL.LIZLLL;
        C2353241GxL c2353241GxL6 = C2353241GxL.LJFF;
        CreateManageStateOption createManageStateOption6 = new CreateManageStateOption("PUBLISHED", 5, CollectionsKt__CollectionsKt.arrayListOf(c2353241GxL3, c2353241GxL4, c2353241GxL5, c2353241GxL6, c2353241GxL2));
        PUBLISHED = createManageStateOption6;
        CreateManageStateOption createManageStateOption7 = new CreateManageStateOption("PUBLISHED_TOP", 6, CollectionsKt__CollectionsKt.arrayListOf(c2353241GxL3, c2353241GxL4, c2353241GxL5, c2353241GxL6, C2353241GxL.LJI, c2353241GxL2));
        PUBLISHED_TOP = createManageStateOption7;
        CreateManageStateOption createManageStateOption8 = new CreateManageStateOption("PUBLISHED_UNTOP", 7, CollectionsKt__CollectionsKt.arrayListOf(c2353241GxL3, c2353241GxL4, c2353241GxL5, c2353241GxL6, C2353241GxL.LJII, c2353241GxL2));
        PUBLISHED_UNTOP = createManageStateOption8;
        CreateManageStateOption createManageStateOption9 = new CreateManageStateOption("TIME_PUBLISH", 8, CollectionsKt__CollectionsKt.arrayListOf(c2353241GxL3, C2353241GxL.LIZJ, c2353241GxL4, c2353241GxL2));
        TIME_PUBLISH = createManageStateOption9;
        CreateManageStateOption createManageStateOption10 = new CreateManageStateOption("SELF_SHOW", 9, CollectionsKt__CollectionsKt.arrayListOf(c2353241GxL3, C2353241GxL.LJ, c2353241GxL4, c2353241GxL2));
        SELF_SHOW = createManageStateOption10;
        $VALUES = new CreateManageStateOption[]{createManageStateOption, createManageStateOption2, createManageStateOption3, createManageStateOption4, createManageStateOption5, createManageStateOption6, createManageStateOption7, createManageStateOption8, createManageStateOption9, createManageStateOption10};
    }

    public CreateManageStateOption(String str, int i, List list) {
        this.optionList = list;
    }
}
