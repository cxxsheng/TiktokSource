package com.ss.android.download.api.settings;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes35.dex */
public final class TTDownloadSettingsModel {
    public static final Companion Companion = new Companion();

    @SerializedName("disable_delay_market_jump")
    public final int disableDelayMarketJump;

    @SerializedName("enable_business_download_file")
    public final int enableBusinessDownloadFile;

    @SerializedName("enable_default_tag")
    public final int enableDefaultTag;

    @SerializedName("enable_download_chain_process_opt")
    public final int enableDownloadChainProcessOpt;

    @SerializedName("enable_download_scheme_opt")
    public final int enableDownloadSchemeOpt;

    @SerializedName("enable_fix_download_pause")
    public final int enableFixDownloadPause;

    @SerializedName("enable_read_download_info_opt")
    public final int enableReadDownloadInfoOpt;

    @SerializedName("enable_scheme_checker_opt")
    public final int enableSchemeCheckerOpt;

    @SerializedName("enable_send_install_finish_by_miui_market_broadcast")
    public final int enableSendInstallFinishByMiuiMarketBroadcast;

    @SerializedName("fix_samsung_market_package")
    public final int fixSamsungMarketPackage;

    @SerializedName("fix_soft_listener")
    public final int fixSoftListener;

    @SerializedName("fix_update_delete")
    public final int fixUpdateDelete;

    @SerializedName("fix_web_track_point")
    public final int fixWebTrackPoint;

    @SerializedName("toast_backup")
    public final int toastBackup;

    @SerializedName("mimarket_detail_style")
    public final int mimarketDetailStyle = 1;

    @SerializedName("market_intent_jump_prohibit_toast")
    public final int marketIntentJumpProhibitToast = 1;

    @SerializedName("enable_check_market_sign")
    public final int enableCheckMarketSign = 1;

    @SerializedName("enable_update_delete_for_game")
    public final int enableUpdateDeleteForGame = 1;

    @SerializedName("enable_delete_download_and_model")
    public final int enableDeleteDownloadAndModel = 1;

    @SerializedName("enable_miui_market_download_listener_opt")
    public final int enableMiuiMarketDownloadListenerOpt = 1;

    public static final class Companion {
    }

    public final int getDisableDelayMarketJump() {
        return this.disableDelayMarketJump;
    }

    public final int getEnableBusinessDownloadFile() {
        return this.enableBusinessDownloadFile;
    }

    public final int getEnableCheckMarketSign() {
        return this.enableCheckMarketSign;
    }

    public final int getEnableDefaultTag() {
        return this.enableDefaultTag;
    }

    public final int getEnableDeleteDownloadAndModel() {
        return this.enableDeleteDownloadAndModel;
    }

    public final int getEnableDownloadChainProcessOpt() {
        return this.enableDownloadChainProcessOpt;
    }

    public final int getEnableDownloadSchemeOpt() {
        return this.enableDownloadSchemeOpt;
    }

    public final int getEnableFixDownloadPause() {
        return this.enableFixDownloadPause;
    }

    public final int getEnableMiuiMarketDownloadListenerOpt() {
        return this.enableMiuiMarketDownloadListenerOpt;
    }

    public final int getEnableReadDownloadInfoOpt() {
        return this.enableReadDownloadInfoOpt;
    }

    public final int getEnableSchemeCheckerOpt() {
        return this.enableSchemeCheckerOpt;
    }

    public final int getEnableSendInstallFinishByMiuiMarketBroadcast() {
        return this.enableSendInstallFinishByMiuiMarketBroadcast;
    }

    public final int getEnableUpdateDeleteForGame() {
        return this.enableUpdateDeleteForGame;
    }

    public final int getFixSamsungMarketPackage() {
        return this.fixSamsungMarketPackage;
    }

    public final int getFixSoftListener() {
        return this.fixSoftListener;
    }

    public final int getFixUpdateDelete() {
        return this.fixUpdateDelete;
    }

    public final int getFixWebTrackPoint() {
        return this.fixWebTrackPoint;
    }

    public final int getMarketIntentJumpProhibitToast() {
        return this.marketIntentJumpProhibitToast;
    }

    public final int getMimarketDetailStyle() {
        return this.mimarketDetailStyle;
    }

    public final int getToastBackup() {
        return this.toastBackup;
    }
}
