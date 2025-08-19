package com.ss.android.ugc.aweme.setting.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes17.dex */
public class PopupSetting extends BaseResponse {

    @SerializedName("count")
    public int count;

    @SerializedName("id")
    public String id;

    @SerializedName("text")
    public PopupText popupText;

    @SerializedName("show_interval")
    public int showInterval;

    @SerializedName("show_time")
    public int show_time;

    public static class ButtonActionStruct {

        @SerializedName("action_type")
        public int actionType;

        @SerializedName("target")
        public String target;
    }

    public static class ButtonStruct {

        @SerializedName("action")
        public ButtonActionStruct buttonActionStruct;

        @SerializedName("style")
        public StyleType style;

        @SerializedName("text")
        public String text;

        public final String LIZ() {
            return this.text;
        }
    }

    public static class PopupText {

        @SerializedName("buttons")
        public List<ButtonStruct> buttons;

        @SerializedName("context")
        public String context;

        @SerializedName("image")
        public UrlStruct image;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;

        public final List<ButtonStruct> LIZ() {
            return this.buttons;
        }

        public final String LIZIZ() {
            return this.context;
        }

        public final UrlStruct LIZJ() {
            return this.image;
        }

        public final String LIZLLL() {
            return this.title;
        }
    }

    public static class UrlStruct {

        @SerializedName("height")
        public int height;

        @SerializedName("uri")
        public String uri;

        @SerializedName("url_key")
        public String url_key;

        @SerializedName("url_list")
        public String[] url_list;

        @SerializedName("width")
        public int width;

        public final String[] LIZ() {
            return this.url_list;
        }
    }

    public final PopupText LJJLIIJ() {
        return this.popupText;
    }

    public final int LJJLL() {
        return this.showInterval;
    }

    public final int getCount() {
        return this.count;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes11.dex */
    public static final class ShowTime {
        public static final /* synthetic */ ShowTime[] $VALUES;
        public static final ShowTime CREATE_AWEME;
        public int value = 1;

        static {
            ShowTime showTime = new ShowTime();
            CREATE_AWEME = showTime;
            $VALUES = new ShowTime[]{showTime};
        }

        public static ShowTime[] values() {
            return (ShowTime[]) $VALUES.clone();
        }

        public static ShowTime valueOf(String str) {
            return (ShowTime) Enum.valueOf(ShowTime.class, str);
        }
    }

    public final String LJJLIIIJLJLI() {
        try {
            return this.popupText.buttons.get(1).text;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.mo.pop4", "gnegbutte", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final String LJJLIIIJLLLLLLLZ() {
        try {
            return this.popupText.context;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.mo.pop4", "gpopcon2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final String LJJLJ() {
        try {
            return this.popupText.title;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.mo.pop4", "gpoptit", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final String LJJLJLI() {
        try {
            return this.popupText.buttons.get(0).text;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.mo.pop4", "gpos3butte", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public enum StyleType {
        STYLE_ACTION(1),
        STYLE_NORMAL(2),
        STYLE_GREY(3);

        public int value;

        StyleType(int i) {
            this.value = i;
        }
    }
}
