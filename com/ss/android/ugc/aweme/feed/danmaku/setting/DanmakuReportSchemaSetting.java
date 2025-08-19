package com.ss.android.ugc.aweme.feed.danmaku.setting;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@SettingsKey("feed_danmaku_report_schema")
/* loaded from: classes50.dex */
public final class DanmakuReportSchemaSetting {
    public static final Lazy LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;

    public static final class ReportSchemaStruct {

        @SerializedName("report_url")
        public String reportUrl = "https://api.amemv.com/falcon/fe_douyin_security_react/mortise/307be037-0e09-4308-8fe7-68e03fe6145a";

        @SerializedName("report_schema_portrait")
        public String reportSchemaPortrait = "aweme://webview_popup/?hide_source=1&keyboard_adjust=1&use_bdx=1&close_by_gesture=1&refer=scan&popup_enter_type=bottom&height_percent=100&action_source=0&hybrid_sdk_version=bullet&show_loading=0&mask_color=00000080&radius=0";

        @SerializedName("report_schema_landscape")
        public String reportSchemaLandscape = "aweme://webview_popup/?hide_source=1&keyboard_adjust=1&close_by_mask=1&use_bdx=1&close_by_gesture=1&refer=scan&popup_enter_type=right&action_source=0&hybrid_sdk_version=bullet&show_loading=0&mask_color=00000000&height_percent=100&radius=0";

        @SerializedName("report_schema_pad")
        public String reportSchemaPad = "aweme://webview_popup/?hide_source=1&keyboard_adjust=1&close_by_mask=1&use_bdx=1&close_by_gesture=1&refer=scan&popup_enter_type=center&action_source=0&hybrid_sdk_version=bullet&show_loading=0&&height_percent=99&width_percent=100&mask_color=00000000";

        public final String getReportSchemaLandscape() {
            return this.reportSchemaLandscape;
        }

        public final String getReportSchemaPad() {
            return this.reportSchemaPad;
        }

        public final String getReportSchemaPortrait() {
            return this.reportSchemaPortrait;
        }

        public final String getReportUrl() {
            return this.reportUrl;
        }

        public final void setReportSchemaLandscape(String str) {
            this.reportSchemaLandscape = str;
        }

        public final void setReportSchemaPad(String str) {
            this.reportSchemaPad = str;
        }

        public final void setReportSchemaPortrait(String str) {
            this.reportSchemaPortrait = str;
        }

        public final void setReportUrl(String str) {
            this.reportUrl = str;
        }
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(264));
        LIZ = lazy;
        String reportUrl = ((ReportSchemaStruct) lazy.getValue()).getReportUrl();
        if (reportUrl == null) {
            reportUrl = "https://api.amemv.com/falcon/fe_douyin_security_react/mortise/307be037-0e09-4308-8fe7-68e03fe6145a";
        }
        LIZIZ = reportUrl;
        String reportSchemaPortrait = ((ReportSchemaStruct) lazy.getValue()).getReportSchemaPortrait();
        if (reportSchemaPortrait == null) {
            reportSchemaPortrait = "aweme://webview_popup/?hide_source=1&keyboard_adjust=1&use_bdx=1&close_by_gesture=1&refer=scan&popup_enter_type=bottom&height_percent=100&action_source=0&hybrid_sdk_version=bullet&show_loading=0&mask_color=00000080&radius=0";
        }
        LIZJ = reportSchemaPortrait;
        String reportSchemaLandscape = ((ReportSchemaStruct) lazy.getValue()).getReportSchemaLandscape();
        if (reportSchemaLandscape == null) {
            reportSchemaLandscape = "aweme://webview_popup/?hide_source=1&keyboard_adjust=1&close_by_mask=1&use_bdx=1&close_by_gesture=1&refer=scan&popup_enter_type=right&action_source=0&hybrid_sdk_version=bullet&show_loading=0&mask_color=00000000&height_percent=100&radius=0";
        }
        LIZLLL = reportSchemaLandscape;
        String reportSchemaPad = ((ReportSchemaStruct) lazy.getValue()).getReportSchemaPad();
        if (reportSchemaPad == null) {
            reportSchemaPad = "aweme://webview_popup/?hide_source=1&keyboard_adjust=1&close_by_mask=1&use_bdx=1&close_by_gesture=1&refer=scan&popup_enter_type=center&action_source=0&hybrid_sdk_version=bullet&show_loading=0&&height_percent=99&width_percent=100&mask_color=00000000";
        }
        LJ = reportSchemaPad;
    }
}
