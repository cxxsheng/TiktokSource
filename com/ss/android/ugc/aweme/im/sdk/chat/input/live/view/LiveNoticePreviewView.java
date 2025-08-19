package com.ss.android.ugc.aweme.im.sdk.chat.input.live.view;

import X.C0FQE;
import X.C0XNL;
import X.C20841916aM;
import X.C964700b6P;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.view.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.AnnouncementSettingStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeSettingModel;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.SubscribeInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.WebcastAnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveAdvancedNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveNoticePreviewView extends ConstraintLayout {
    public Map<Integer, View> a;

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.l.v.LiveNoticePreviewView", "com_ss_android_ugc_aweme_im_sdk_chat_input_live_view_LiveNoticePreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(ImAdvancedNoticeSettingModel settingModel) {
        int i;
        String strLIZLLL;
        String str;
        String strLIZ;
        C964700b6P c964700b6PLIZJ;
        List<String> listLIZ;
        Long scheduleTime;
        String content;
        List<String> urlList;
        String str2;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        View viewD1 = D1(R.id._3_i_res_0x7f0ac46e);
        if (settingModel.LJJLIIIJLJLI() == AnnouncementSettingStatus.Verify) {
            i = 0;
        } else {
            i = 8;
        }
        viewD1.setVisibility(i);
        SubscribeInfo subscribeInfoLJ = null;
        if (settingModel.LJJLIIIJLJLI() != AnnouncementSettingStatus.Close) {
            TextView textView = (TextView) D1(R.id.oz0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("直播时间：");
            LiveAdvancedNoticeContent.Companion companion = LiveAdvancedNoticeContent.Companion;
            WebcastAnnouncementInfo webcastAnnouncementInfoLJJLL = settingModel.LJJLL();
            if (webcastAnnouncementInfoLJJLL != null) {
                scheduleTime = webcastAnnouncementInfoLJJLL.getScheduleTime();
            } else {
                scheduleTime = null;
            }
            sb.append(companion.toDisplayTime(scheduleTime));
            sb.append('\n');
            WebcastAnnouncementInfo webcastAnnouncementInfoLJJLL2 = settingModel.LJJLL();
            if (webcastAnnouncementInfoLJJLL2 != null) {
                content = webcastAnnouncementInfoLJJLL2.getContent();
            } else {
                content = null;
            }
            sb.append(content);
            textView.setText(StringBuilderCache.release(sb));
            User userLIZIZ = C0FQE.LIZIZ();
            UrlModel urlModel = userLIZIZ.avatar168x168;
            if (urlModel != null && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty()) {
                if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null) {
                    str2 = urlList2.get(0);
                } else {
                    str2 = null;
                }
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams((ImageView) D1(R.id.bck));
                frescoLoadParams.LIZLLL = str2;
                frescoLoadParams.setCallerId("cause_LiveNoticePreviewView");
                ImFrescoHelper.loadFresco(frescoLoadParams);
            }
            ((TextView) D1(R.id.sso)).setText(userLIZIZ.getNickname());
            WebcastAnnouncementInfo webcastAnnouncementInfoLJJLL3 = settingModel.LJJLL();
            if (webcastAnnouncementInfoLJJLL3 != null) {
                subscribeInfoLJ = webcastAnnouncementInfoLJJLL3.getSubscribeInfo();
            }
            H1(subscribeInfoLJ);
            return;
        }
        TextView textView2 = (TextView) D1(R.id.sso);
        C20841916aM c20841916aMLJJLIIJ = settingModel.LJJLIIJ();
        if (c20841916aMLJJLIIJ != null) {
            strLIZLLL = c20841916aMLJJLIIJ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        textView2.setText(strLIZLLL);
        FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams((ImageView) D1(R.id.bck));
        C20841916aM c20841916aMLJJLIIJ2 = settingModel.LJJLIIJ();
        if (c20841916aMLJJLIIJ2 != null && (c964700b6PLIZJ = c20841916aMLJJLIIJ2.LIZJ()) != null && (listLIZ = c964700b6PLIZJ.LIZ()) != null && Boolean.valueOf(true ^ listLIZ.isEmpty()).booleanValue()) {
            str = listLIZ.get(0);
        } else {
            str = null;
        }
        frescoLoadParams2.LIZLLL = str;
        frescoLoadParams2.setCallerId("cause_LiveNoticePreviewView2");
        ImFrescoHelper.loadFresco(frescoLoadParams2);
        TextView textView3 = (TextView) D1(R.id.oz0);
        C20841916aM c20841916aMLJJLIIJ3 = settingModel.LJJLIIJ();
        if (c20841916aMLJJLIIJ3 != null) {
            strLIZ = c20841916aMLJJLIIJ3.LIZ();
        } else {
            strLIZ = null;
        }
        textView3.setText(strLIZ);
        C20841916aM c20841916aMLJJLIIJ4 = settingModel.LJJLIIJ();
        if (c20841916aMLJJLIIJ4 != null) {
            subscribeInfoLJ = c20841916aMLJJLIIJ4.LJ();
        }
        H1(subscribeInfoLJ);
    }

    public final void H1(SubscribeInfo subscribeInfo) {
        int iIntValue;
        boolean z;
        int size;
        int size2;
        List listReversed;
        String str;
        if (subscribeInfo == null) {
            return;
        }
        TextView textView = (TextView) D1(R.id.ze9);
        StringBuilder sb = StringBuilderCache.get();
        Integer subscribeCount = subscribeInfo.getSubscribeCount();
        if (subscribeCount != null) {
            iIntValue = subscribeCount.intValue();
        } else {
            iIntValue = 0;
        }
        sb.append(iIntValue);
        sb.append("人想看");
        textView.setText(StringBuilderCache.release(sb));
        List<C964700b6P> subscribeList = subscribeInfo.getSubscribeList();
        if (subscribeList != null && !subscribeList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            D1(R.id.ze8).setVisibility(8);
            return;
        }
        D1(R.id.ze8).setVisibility(0);
        int childCount = ((ViewGroup) D1(R.id.ze8)).getChildCount();
        for (int i = 0; i < childCount; i++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) D1(R.id.ze8), i).setVisibility(8);
        }
        List<C964700b6P> subscribeList2 = subscribeInfo.getSubscribeList();
        if (subscribeList2 == null) {
            return;
        }
        List<C964700b6P> subscribeList3 = subscribeInfo.getSubscribeList();
        if (subscribeList3 != null) {
            size = subscribeList3.size();
        } else {
            size = 0;
        }
        if (size >= ((ViewGroup) D1(R.id.ze8)).getChildCount()) {
            size2 = ((ViewGroup) D1(R.id.ze8)).getChildCount();
        } else {
            List<C964700b6P> subscribeList4 = subscribeInfo.getSubscribeList();
            if (subscribeList4 != null) {
                size2 = subscribeList4.size();
            } else {
                size2 = 0;
            }
        }
        List<C964700b6P> listSubList = subscribeList2.subList(0, size2);
        if (listSubList == null || (listReversed = CollectionsKt___CollectionsKt.reversed(listSubList)) == null) {
            return;
        }
        int i2 = 0;
        for (Object obj : listReversed) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) D1(R.id.ze8), i2);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.im.infra.view.SmartAvatarBorderView");
            SmartAvatarBorderView smartAvatarBorderView = (SmartAvatarBorderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            smartAvatarBorderView.setVisibility(0);
            smartAvatarBorderView.setBorderWidth(2);
            smartAvatarBorderView.setBorderColor(R.color.white);
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartAvatarBorderView);
            List<String> listLIZ = ((C964700b6P) obj).LIZ();
            if (listLIZ == null || (str = listLIZ.get(0)) == null) {
                str = "";
            }
            frescoLoadParams.LIZLLL = str;
            frescoLoadParams.setCallerId("cause_LiveNoticePreviewView3");
            ImFrescoHelper.loadFresco(frescoLoadParams);
            i2 = i3;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveNoticePreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveNoticePreviewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        View.inflate(context, R.layout.__res_0x7f0d1cc0, this);
    }
}
