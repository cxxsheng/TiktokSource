package com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpAnchorConfig {
    public static final Companion Companion = new Companion();
    public final String action;
    public final String anchorExtra;
    public final HashMap<String, String> authDialogText;
    public String backgroundColor;
    public String channel;
    public final boolean needShowAuthDialog;
    public final PopupWindowListener popupWindowListener;
    public final String replaceTitle;
    public String snapshotUrl;
    public final String title;

    public static final class Companion {
    }

    /* loaded from: classes23.dex */
    public interface PopupWindowListener {
        void onCancel(HashMap<String, String> map);

        void onConfirm(HashMap<String, String> map);

        void onShow(HashMap<String, String> map);
    }

    public static final class Builder {
        public String action = "ADD";
        public HashMap<String, String> authDialogText;
        public String backgroundColor;
        public String channel;
        public String extra;
        public boolean isNeedShowAuthDialog;
        public PopupWindowListener popupWindowListener;
        public String replaceTitle;
        public String snapShotUrl;
        public String title;

        public final String getAction() {
            return this.action;
        }

        public final HashMap<String, String> getAuthDialogText() {
            return this.authDialogText;
        }

        public final String getBackgroundColor() {
            return this.backgroundColor;
        }

        public final String getChannel() {
            return this.channel;
        }

        public final String getExtra() {
            return this.extra;
        }

        public final PopupWindowListener getPopupWindowListener() {
            return this.popupWindowListener;
        }

        public final String getReplaceTitle() {
            return this.replaceTitle;
        }

        public final String getSnapShotUrl() {
            return this.snapShotUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean isNeedShowAuthDialog() {
            return this.isNeedShowAuthDialog;
        }

        public final BdpAnchorConfig build() {
            return new BdpAnchorConfig(this);
        }

        public final Builder setAuthDialogText(HashMap<String, String> map) {
            this.authDialogText = map;
            return this;
        }

        public final Builder setBackgroundColor(String str) {
            this.backgroundColor = str;
            return this;
        }

        public final Builder setChannel(String str) {
            this.channel = str;
            return this;
        }

        public final Builder setExtra(String str) {
            this.extra = str;
            return this;
        }

        public final Builder setNeedShowAuthDialog(boolean z) {
            this.isNeedShowAuthDialog = z;
            return this;
        }

        public final Builder setPopupWindowListener(PopupWindowListener popupWindowListener) {
            this.popupWindowListener = popupWindowListener;
            return this;
        }

        public final Builder setReplaceTitle(String str) {
            this.replaceTitle = str;
            return this;
        }

        public final Builder setSnapShotUrl(String str) {
            this.snapShotUrl = str;
            return this;
        }

        public final Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public final Builder setAction(String action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
            return this;
        }
    }

    public final String getAction() {
        return this.action;
    }

    public final String getAnchorExtra() {
        return this.anchorExtra;
    }

    public final HashMap<String, String> getAuthDialogText() {
        return this.authDialogText;
    }

    public final PopupWindowListener getPopupWindowListener() {
        return this.popupWindowListener;
    }

    public final String getReplaceTitle() {
        return this.replaceTitle;
    }

    public final String getSnapshotUrl() {
        return this.snapshotUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean needShowAuthDialog() {
        return this.needShowAuthDialog;
    }

    public final String getChannel() {
        if (TextUtils.isEmpty(this.channel)) {
            this.channel = "anchor";
        }
        String str = this.channel;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final int getBackgroundColor() {
        try {
            if (!TextUtils.isEmpty(this.backgroundColor)) {
                String str = this.backgroundColor;
                Intrinsics.checkNotNull(str);
                if (str.charAt(0) != '#') {
                    this.backgroundColor = O.C("#", this.backgroundColor);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.backgroundColor);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F85959");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.bdp26.an.bdp97", "gbacol", "java/lang/Exception", ProfileManager.VERSION);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F85959");
        }
    }

    public final void setSnapshotUrl(String str) {
        this.snapshotUrl = str;
    }

    public BdpAnchorConfig(Builder builder) {
        this.action = builder.getAction();
        this.title = builder.getTitle();
        this.backgroundColor = builder.getBackgroundColor();
        this.channel = builder.getChannel();
        this.replaceTitle = builder.getReplaceTitle();
        this.snapshotUrl = builder.getSnapShotUrl();
        this.anchorExtra = builder.getExtra();
        this.authDialogText = builder.getAuthDialogText();
        this.needShowAuthDialog = builder.isNeedShowAuthDialog();
        this.popupWindowListener = builder.getPopupWindowListener();
    }
}
