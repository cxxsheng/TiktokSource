package com.ss.android.ugc.aweme.tools.extract.checker.frame;

import X.C0TRS;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class UploadMonitorInfo implements Serializable {
    public boolean checkAudioFrame;
    public boolean checkImageFrame;
    public boolean checkVideoFrame;
    public String contentType;
    public boolean isGreenDuet;
    public String slideCheckString = "";
    public int videoOrigin = -1;
    public List<Integer> photoDurationList = new ArrayList();
    public int awemeType = -1;
    public int videoType = -1;
    public List<C0TRS> uploadFrameInfoList = new ArrayList();

    public final int getAwemeType() {
        return this.awemeType;
    }

    public final boolean getCheckAudioFrame() {
        return this.checkAudioFrame;
    }

    public final boolean getCheckImageFrame() {
        return this.checkImageFrame;
    }

    public final boolean getCheckVideoFrame() {
        return this.checkVideoFrame;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final List<Integer> getPhotoDurationList() {
        return this.photoDurationList;
    }

    public final String getSlideCheckString() {
        return this.slideCheckString;
    }

    public final List<C0TRS> getUploadFrameInfoList() {
        return this.uploadFrameInfoList;
    }

    public final int getVideoOrigin() {
        return this.videoOrigin;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final boolean isGreenDuet() {
        return this.isGreenDuet;
    }

    public final String toJSONString() throws JSONException {
        int i;
        int i2;
        int i3;
        try {
            JSONObject jSONObject = new JSONObject();
            int i4 = 0;
            if (!TextUtils.isEmpty(this.slideCheckString)) {
                jSONObject.put("slide_check", this.slideCheckString);
            } else {
                if (this.checkVideoFrame) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("video_check", i);
                if (this.checkAudioFrame) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.put("audio_check", i2);
                if (this.checkImageFrame) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                jSONObject.put("image_check", i3);
            }
            if (!this.photoDurationList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<T> it = this.photoDurationList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((Number) it.next()).intValue());
                }
                jSONObject.put("photo_time", jSONArray.toString());
            }
            jSONObject.put("video_type", this.videoType);
            jSONObject.put("content_type", this.contentType);
            jSONObject.put("origin", this.videoOrigin);
            jSONObject.put("aweme_type", this.awemeType);
            if (this.isGreenDuet) {
                i4 = 1;
            }
            jSONObject.put("is_greenscreen_duet", i4);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext3.che.fra2.upl36", "tjsonstr", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void setAwemeType(int i) {
        this.awemeType = i;
    }

    public final void setCheckAudioFrame(boolean z) {
        this.checkAudioFrame = z;
    }

    public final void setCheckImageFrame(boolean z) {
        this.checkImageFrame = z;
    }

    public final void setCheckVideoFrame(boolean z) {
        this.checkVideoFrame = z;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setGreenDuet(boolean z) {
        this.isGreenDuet = z;
    }

    public final void setVideoOrigin(int i) {
        this.videoOrigin = i;
    }

    public final void setVideoType(int i) {
        this.videoType = i;
    }

    public final void setPhotoDurationList(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.photoDurationList = list;
    }

    public final void setSlideCheckString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.slideCheckString = str;
    }

    public final void setUploadFrameInfoList(List<C0TRS> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.uploadFrameInfoList = list;
    }
}
