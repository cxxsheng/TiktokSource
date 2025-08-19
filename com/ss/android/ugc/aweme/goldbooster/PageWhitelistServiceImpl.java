package com.ss.android.ugc.aweme.goldbooster;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PageWhitelistServiceImpl implements IPageWhitelistService {
    public final String TAG;
    public final Keva keva;
    public List<String> pageWhitelist;
    public final String kevaRepo = "page_whitelist_repo";
    public final String pageWhitelistStoreKey = "key_whitelist";

    public List<String> getWhitelist() {
        return this.pageWhitelist;
    }

    public PageWhitelistServiceImpl() {
        List<String> list;
        Keva repo = Keva.getRepo("page_whitelist_repo");
        this.keva = repo;
        this.TAG = "PageWhitelistServiceImpl";
        String[] stringArray = repo.getStringArray("key_whitelist", new String[0]);
        if (stringArray != null) {
            list = ArraysKt___ArraysKt.toList(stringArray);
        } else {
            list = null;
        }
        this.pageWhitelist = list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, pageWhitelist=");
        sb.append(this.pageWhitelist);
        ALog.d("PageWhitelistServiceImpl", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService
    public boolean shouldShowInPage(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        List<String> list = this.pageWhitelist;
        if (list != null && !list.isEmpty()) {
            List<String> list2 = this.pageWhitelist;
            Intrinsics.checkNotNull(list2);
            if (!list2.contains(page)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService
    public void setWhitelist(List<String> list) {
        String[] strArr;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setWhitelist: whitelist=");
        sb.append(list);
        ALog.d(str, StringBuilderCache.release(sb));
        Keva keva = this.keva;
        String str2 = this.pageWhitelistStoreKey;
        if (list == null || (strArr = (String[]) list.toArray(new String[0])) == null) {
            strArr = new String[0];
        }
        keva.storeStringArray(str2, strArr);
        this.pageWhitelist = list;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService
    public boolean shouldShowInPageFromContentX(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        List<String> list = this.pageWhitelist;
        if (list == null || list.isEmpty()) {
            return true;
        }
        if (Intrinsics.areEqual("video_detail", page)) {
            List<String> list2 = this.pageWhitelist;
            Intrinsics.checkNotNull(list2);
            if (!list2.contains(page)) {
                return false;
            }
            List<String> list3 = this.pageWhitelist;
            Intrinsics.checkNotNull(list3);
            if (!list3.contains("multiple_content")) {
                return false;
            }
            return true;
        }
        List<String> list4 = this.pageWhitelist;
        Intrinsics.checkNotNull(list4);
        return list4.contains(page);
    }
}
