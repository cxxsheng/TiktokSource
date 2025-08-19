package com.ss.android.ugc.aweme.services.external;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes5.dex */
public interface IScanExtService {

    public static final class DefaultImpls {
    }

    Observable<Unit> deleteScanHistory(List<String> list);

    Observable<List<ScanHistory>> getScanHistory();

    void handleQRCode(FragmentActivity fragmentActivity, Object obj, boolean z, String str, String str2);

    void publishScanHistory(Activity activity, ScanHistory scanHistory, String str, Parcelable parcelable, boolean z);

    void routeToSearchResultPage(Activity activity, Builder builder, ScanHistory scanHistory, MobBuilder mobBuilder);

    Observable<ArrayList<?>> scanOnlyQRCode(FragmentActivity fragmentActivity, String str, String str2, String str3, Bitmap bitmap, boolean z);

    Observable<Unit> scanQRCode(FragmentActivity fragmentActivity, String str, String str2, String str3, Bitmap bitmap, boolean z);

    /* loaded from: classes9.dex */
    public static final class Builder {
        public String authorId;
        public Long clickSearchAt;
        public String enterFrom;
        public String enterFromSecond;
        public String groupId;
        public Boolean noPageRatio2;
        public Float pageRatio;
        public String pageType;
        public String qrcodeEnterMethod;
        public String scanTabName;
        public String searchFrom;
        public Integer showBg;
        public Integer showSelector;
        public Integer supportPublish;
        public String tosUri;

        public final String getAuthorId() {
            return this.authorId;
        }

        public final Long getClickSearchAt() {
            return this.clickSearchAt;
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final String getEnterFromSecond() {
            return this.enterFromSecond;
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final Boolean getNoPageRatio2() {
            return this.noPageRatio2;
        }

        public final Float getPageRatio() {
            return this.pageRatio;
        }

        public final String getPageType() {
            return this.pageType;
        }

        public final String getQrcodeEnterMethod() {
            return this.qrcodeEnterMethod;
        }

        public final String getScanTabName() {
            return this.scanTabName;
        }

        public final String getSearchFrom() {
            return this.searchFrom;
        }

        public final Integer getShowBg() {
            return this.showBg;
        }

        public final Integer getShowSelector() {
            return this.showSelector;
        }

        public final Integer getSupportPublish() {
            return this.supportPublish;
        }

        public final String getTosUri() {
            return this.tosUri;
        }

        public final Builder noPageRatio2() {
            this.noPageRatio2 = Boolean.TRUE;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.pageType;
            if (str != null) {
                StringsKt.append(sb, "page_type=", str);
            }
            Integer num = this.supportPublish;
            if (num != null) {
                StringsKt.append(sb, ",support_publish=", Integer.valueOf(num.intValue()));
            }
            Integer num2 = this.showBg;
            if (num2 != null) {
                StringsKt.append(sb, ",show_bg=", Integer.valueOf(num2.intValue()));
            }
            String str2 = this.tosUri;
            if (str2 != null) {
                StringsKt.append(sb, ",tos_uri=", str2);
            }
            String str3 = this.enterFrom;
            if (str3 != null) {
                StringsKt.append(sb, ",enter_from=", str3);
            }
            String str4 = this.enterFromSecond;
            if (str4 != null) {
                StringsKt.append(sb, ",enter_from_second=", str4);
            }
            String str5 = this.qrcodeEnterMethod;
            if (str5 != null) {
                StringsKt.append(sb, ",qrcode_enter_method=", str5);
            }
            String str6 = this.groupId;
            if (str6 != null) {
                StringsKt.append(sb, ",group_id=", str6);
            }
            String str7 = this.authorId;
            if (str7 != null) {
                StringsKt.append(sb, ",author_id", str7);
            }
            String str8 = this.searchFrom;
            if (str8 != null) {
                StringsKt.append(sb, ",search_from=", str8);
            }
            Integer num3 = this.showSelector;
            if (num3 != null) {
                StringsKt.append(sb, ",show_selector=", Integer.valueOf(num3.intValue()));
            }
            Long l = this.clickSearchAt;
            if (l != null) {
                StringsKt.append(sb, ",click_search_at=", Long.valueOf(l.longValue()));
            }
            String str9 = this.scanTabName;
            if (str9 != null) {
                StringsKt.append(sb, ", scan_tab_name=", str9);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public final Builder authorId(String str) {
            this.authorId = str;
            return this;
        }

        public final Builder enterFrom(String str) {
            this.enterFrom = str;
            return this;
        }

        public final Builder enterFromSecond(String str) {
            this.enterFromSecond = str;
            return this;
        }

        public final Builder groupId(String str) {
            this.groupId = str;
            return this;
        }

        public final Builder qrcodeEnterMethod(String str) {
            this.qrcodeEnterMethod = str;
            return this;
        }

        public final Builder searchFrom(String str) {
            this.searchFrom = str;
            return this;
        }

        public final void setAuthorId(String str) {
            this.authorId = str;
        }

        public final void setClickSearchAt(Long l) {
            this.clickSearchAt = l;
        }

        public final void setEnterFrom(String str) {
            this.enterFrom = str;
        }

        public final void setEnterFromSecond(String str) {
            this.enterFromSecond = str;
        }

        public final void setGroupId(String str) {
            this.groupId = str;
        }

        public final void setNoPageRatio2(Boolean bool) {
            this.noPageRatio2 = bool;
        }

        public final void setPageRatio(Float f) {
            this.pageRatio = f;
        }

        public final void setPageType(String str) {
            this.pageType = str;
        }

        public final void setQrcodeEnterMethod(String str) {
            this.qrcodeEnterMethod = str;
        }

        public final void setScanTabName(String str) {
            this.scanTabName = str;
        }

        public final void setSearchFrom(String str) {
            this.searchFrom = str;
        }

        public final void setShowBg(Integer num) {
            this.showBg = num;
        }

        public final void setShowSelector(Integer num) {
            this.showSelector = num;
        }

        public final void setSupportPublish(Integer num) {
            this.supportPublish = num;
        }

        public final void setTosUri(String str) {
            this.tosUri = str;
        }

        public final Builder clickSearchAt(long j) {
            this.clickSearchAt = Long.valueOf(j);
            return this;
        }

        public final Builder pageRatio(float f) {
            this.pageRatio = Float.valueOf(f);
            return this;
        }

        public final Builder pageType(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.pageType = type;
            return this;
        }

        public final Builder scanTabName(String tabName) {
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            this.scanTabName = tabName;
            return this;
        }

        public final Builder showBg(int i) {
            this.showBg = Integer.valueOf(i);
            return this;
        }

        public final Builder showSelector(int i) {
            this.showSelector = Integer.valueOf(i);
            return this;
        }

        public final Builder supportPublish(int i) {
            this.supportPublish = Integer.valueOf(i);
            return this;
        }

        public final Builder tosUri(String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.tosUri = uri;
            return this;
        }
    }

    /* loaded from: classes9.dex */
    public static final class MobBuilder {
        public String enterFrom = "";
        public String label;
        public String scanId;
        public String scanType;
        public String species;

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getScanId() {
            return this.scanId;
        }

        public final String getScanType() {
            return this.scanType;
        }

        public final String getSpecies() {
            return this.species;
        }

        public final void setLabel(String str) {
            this.label = str;
        }

        public final void setScanId(String str) {
            this.scanId = str;
        }

        public final void setScanType(String str) {
            this.scanType = str;
        }

        public final void setSpecies(String str) {
            this.species = str;
        }

        public final void setEnterFrom(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.enterFrom = str;
        }
    }
}
