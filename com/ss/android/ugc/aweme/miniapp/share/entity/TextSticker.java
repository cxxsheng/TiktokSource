package com.ss.android.ugc.aweme.miniapp.share.entity;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes5.dex */
public class TextSticker extends Sticker {

    @SerializedName("startTime")
    public int LJII;

    @SerializedName("text")
    public String LJ = "";

    @SerializedName("color")
    public String LJFF = "#FFFFFFFF";

    @SerializedName("fontSize")
    public int LJI = 28;

    @SerializedName("endTime")
    public int LJIIIIZZ = 2147483646;

    @Override // com.ss.android.ugc.aweme.miniapp.share.entity.Sticker
    public final boolean LIZ() {
        if (TextUtils.isEmpty(this.LJ)) {
            return false;
        }
        String str = this.LJFF;
        if (str != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.sha.ent1.TextSticker", "checkInvalid", "java/lang/Exception", ProfileManager.VERSION);
                this.LJFF = "#FFFFFFFF";
            }
        } else {
            this.LJFF = "#FFFFFFFF";
        }
        if (this.LJII < 0) {
            this.LJII = 0;
        }
        if (this.LJIIIIZZ < 0) {
            this.LJIIIIZZ = 2147483646;
        }
        if (this.LJII >= this.LJIIIIZZ) {
            this.LJII = 0;
            this.LJIIIIZZ = 2147483646;
        }
        if (this.LJI <= 0) {
            this.LJI = 28;
        }
        super.LIZ();
        return true;
    }
}
