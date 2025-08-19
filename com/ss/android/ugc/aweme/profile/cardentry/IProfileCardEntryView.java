package com.ss.android.ugc.aweme.profile.cardentry;

import X.C19408410pj;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.drawee.controller.BaseControllerListener;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public interface IProfileCardEntryView {
    boolean LIZIZ(String str);

    void LIZJ(C19408410pj c19408410pj);

    boolean LIZLLL(String str, boolean z, long j, Runnable runnable);

    void LJ(UrlModel urlModel);

    void LJI(UrlModel urlModel);

    void LJII(int i);

    void LJIIIIZZ();

    void LJIIIZ(CharSequence charSequence);

    void LJIIJ(UrlModel urlModel, String str, int i, Runnable runnable);

    void LJIIL(boolean z);

    void LJIILIIL(UrlModel urlModel, BaseControllerListener baseControllerListener);

    void LJIILJJIL(CharSequence charSequence);

    void LJIILL(int i, int i2);

    void LJIILLIIL(boolean z);

    Context getContext();

    CardAppearance.CurrentPage getCurrentPage();

    boolean getPointVisible();

    CardAppearance getShowingAreaAndStyle();

    CharSequence getSubTitleText();

    int getVisibility();

    boolean post(Runnable runnable);

    boolean postDelayed(Runnable runnable, long j);

    boolean removeCallbacks(Runnable runnable);

    void setCustomSubTitleView(View view);

    void setImageDrawable(Drawable drawable);

    void setImageResource(int i);

    void setSubTitleOnClickListener(View.OnClickListener onClickListener);

    void setVisibility(int i);

    public static final class CardAppearance {
        public final CardShowingPage LIZ;
        public final CardShowingArea LIZIZ;
        public final CardShowingStyle LIZJ;
        public final CurrentPage LIZLLL;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class CardShowingArea {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ CardShowingArea[] $VALUES;
            public static final CardShowingArea FUNCTION;
            public static final CardShowingArea FUNCTION_EDIT;
            public static final CardShowingArea SERVICE;
            public static final CardShowingArea SERVICE_EDIT;

            public static EnumEntries<CardShowingArea> getEntries() {
                return $ENTRIES;
            }

            public static CardShowingArea[] values() {
                return (CardShowingArea[]) $VALUES.clone();
            }

            static {
                CardShowingArea cardShowingArea = new CardShowingArea("FUNCTION", 0);
                FUNCTION = cardShowingArea;
                CardShowingArea cardShowingArea2 = new CardShowingArea("SERVICE", 1);
                SERVICE = cardShowingArea2;
                CardShowingArea cardShowingArea3 = new CardShowingArea("FUNCTION_EDIT", 2);
                FUNCTION_EDIT = cardShowingArea3;
                CardShowingArea cardShowingArea4 = new CardShowingArea("SERVICE_EDIT", 3);
                SERVICE_EDIT = cardShowingArea4;
                CardShowingArea[] cardShowingAreaArr = {cardShowingArea, cardShowingArea2, cardShowingArea3, cardShowingArea4};
                $VALUES = cardShowingAreaArr;
                $ENTRIES = EnumEntriesKt.enumEntries(cardShowingAreaArr);
            }

            public static CardShowingArea valueOf(String str) {
                return (CardShowingArea) Enum.valueOf(CardShowingArea.class, str);
            }

            public CardShowingArea(String str, int i) {
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class CardShowingPage {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ CardShowingPage[] $VALUES;
            public static final CardShowingPage CARD_ENTRY_PAGE;
            public static final CardShowingPage FUNCTION_PAGE;
            public static final CardShowingPage MY_PROFILE;
            public static final CardShowingPage SERVICE_PAGE;
            public static final CardShowingPage USER_PROFILE;

            public static EnumEntries<CardShowingPage> getEntries() {
                return $ENTRIES;
            }

            public static CardShowingPage[] values() {
                return (CardShowingPage[]) $VALUES.clone();
            }

            static {
                CardShowingPage cardShowingPage = new CardShowingPage("USER_PROFILE", 0);
                USER_PROFILE = cardShowingPage;
                CardShowingPage cardShowingPage2 = new CardShowingPage("MY_PROFILE", 1);
                MY_PROFILE = cardShowingPage2;
                CardShowingPage cardShowingPage3 = new CardShowingPage("CARD_ENTRY_PAGE", 2);
                CARD_ENTRY_PAGE = cardShowingPage3;
                CardShowingPage cardShowingPage4 = new CardShowingPage("SERVICE_PAGE", 3);
                SERVICE_PAGE = cardShowingPage4;
                CardShowingPage cardShowingPage5 = new CardShowingPage("FUNCTION_PAGE", 4);
                FUNCTION_PAGE = cardShowingPage5;
                CardShowingPage[] cardShowingPageArr = {cardShowingPage, cardShowingPage2, cardShowingPage3, cardShowingPage4, cardShowingPage5};
                $VALUES = cardShowingPageArr;
                $ENTRIES = EnumEntriesKt.enumEntries(cardShowingPageArr);
            }

            public static CardShowingPage valueOf(String str) {
                return (CardShowingPage) Enum.valueOf(CardShowingPage.class, str);
            }

            public CardShowingPage(String str, int i) {
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes31.dex */
        public static final class CardShowingStyle {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ CardShowingStyle[] $VALUES;
            public static final CardShowingStyle DIAMOND_ICON;
            public static final CardShowingStyle DIAMOND_WITH_BACKGROUND;
            public static final CardShowingStyle LEGACY;
            public static final CardShowingStyle STYLE_A;

            public static EnumEntries<CardShowingStyle> getEntries() {
                return $ENTRIES;
            }

            public static CardShowingStyle[] values() {
                return (CardShowingStyle[]) $VALUES.clone();
            }

            static {
                CardShowingStyle cardShowingStyle = new CardShowingStyle("LEGACY", 0);
                LEGACY = cardShowingStyle;
                CardShowingStyle cardShowingStyle2 = new CardShowingStyle("STYLE_A", 1);
                STYLE_A = cardShowingStyle2;
                CardShowingStyle cardShowingStyle3 = new CardShowingStyle("DIAMOND_ICON", 2);
                DIAMOND_ICON = cardShowingStyle3;
                CardShowingStyle cardShowingStyle4 = new CardShowingStyle("DIAMOND_WITH_BACKGROUND", 3);
                DIAMOND_WITH_BACKGROUND = cardShowingStyle4;
                CardShowingStyle[] cardShowingStyleArr = {cardShowingStyle, cardShowingStyle2, cardShowingStyle3, cardShowingStyle4};
                $VALUES = cardShowingStyleArr;
                $ENTRIES = EnumEntriesKt.enumEntries(cardShowingStyleArr);
            }

            public static CardShowingStyle valueOf(String str) {
                return (CardShowingStyle) Enum.valueOf(CardShowingStyle.class, str);
            }

            public CardShowingStyle(String str, int i) {
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class CurrentPage {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ CurrentPage[] $VALUES;
            public static final CurrentPage ALL_FUNCTION;
            public static final CurrentPage ALL_SERVICE;
            public static final CurrentPage MY_PROFILE;
            public static final CurrentPage USER_PROFILE;

            public static EnumEntries<CurrentPage> getEntries() {
                return $ENTRIES;
            }

            public static CurrentPage[] values() {
                return (CurrentPage[]) $VALUES.clone();
            }

            static {
                CurrentPage currentPage = new CurrentPage("MY_PROFILE", 0);
                MY_PROFILE = currentPage;
                CurrentPage currentPage2 = new CurrentPage("ALL_FUNCTION", 1);
                ALL_FUNCTION = currentPage2;
                CurrentPage currentPage3 = new CurrentPage("ALL_SERVICE", 2);
                ALL_SERVICE = currentPage3;
                CurrentPage currentPage4 = new CurrentPage("USER_PROFILE", 3);
                USER_PROFILE = currentPage4;
                CurrentPage[] currentPageArr = {currentPage, currentPage2, currentPage3, currentPage4};
                $VALUES = currentPageArr;
                $ENTRIES = EnumEntriesKt.enumEntries(currentPageArr);
            }

            public static CurrentPage valueOf(String str) {
                return (CurrentPage) Enum.valueOf(CurrentPage.class, str);
            }

            public CurrentPage(String str, int i) {
            }
        }

        public CardAppearance(CardShowingPage page, CardShowingArea area, CardShowingStyle style) {
            Intrinsics.checkNotNullParameter(page, "page");
            Intrinsics.checkNotNullParameter(area, "area");
            Intrinsics.checkNotNullParameter(style, "style");
            CurrentPage currentPage = CurrentPage.MY_PROFILE;
            this.LIZLLL = currentPage;
            this.LIZ = page;
            this.LIZIZ = area;
            this.LIZJ = style;
            this.LIZLLL = currentPage;
        }

        public CardAppearance(CardShowingPage page, CardShowingArea area, CardShowingStyle style, CurrentPage currentPage) {
            Intrinsics.checkNotNullParameter(page, "page");
            Intrinsics.checkNotNullParameter(area, "area");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(currentPage, "currentPage");
            this.LIZLLL = CurrentPage.MY_PROFILE;
            this.LIZ = page;
            this.LIZIZ = area;
            this.LIZJ = style;
            this.LIZLLL = currentPage;
        }
    }
}
