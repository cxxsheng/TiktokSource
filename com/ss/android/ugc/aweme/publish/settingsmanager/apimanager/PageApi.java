package com.ss.android.ugc.aweme.publish.settingsmanager.apimanager;

import X.C0TDE;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes11.dex */
public interface PageApi {
    void LIZ(RequestToken requestToken, C0TDE c0tde);

    FragmentActivity getActivity();

    PageType getPageType();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PageType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PageType[] $VALUES;
        public static final PageType OTHER_PAGE;
        public static final PageType PUBLISH_PAGE;

        public static EnumEntries<PageType> getEntries() {
            return $ENTRIES;
        }

        public static PageType[] values() {
            return (PageType[]) $VALUES.clone();
        }

        static {
            PageType pageType = new PageType("PUBLISH_PAGE", 0);
            PUBLISH_PAGE = pageType;
            PageType pageType2 = new PageType("OTHER_PAGE", 1);
            OTHER_PAGE = pageType2;
            PageType[] pageTypeArr = {pageType, pageType2};
            $VALUES = pageTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pageTypeArr);
        }

        public static PageType valueOf(String str) {
            return (PageType) Enum.valueOf(PageType.class, str);
        }

        public PageType(String str, int i) {
        }
    }
}
