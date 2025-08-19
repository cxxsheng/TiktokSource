package com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait;

import X.C0XNL;
import Y.ACListenerS10S0300000_9;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class LoraMultiPortraitSwitchAvatarView extends FrameLayout {
    public final SmartImageView a;
    public AiPortraitModelListResponse b;
    public boolean c;
    public String d;
    public String e;
    public String f;
    public String g;

    public final void setAigcType(String str) {
        this.g = str;
    }

    public final void setClickToSwitchPanel(boolean z) {
        this.c = z;
    }

    public final void setPortraitResp(AiPortraitModelListResponse aiPortraitModelListResponse) {
        this.b = aiPortraitModelListResponse;
    }

    public final void setAIEntrance(String entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        this.d = entrance;
    }

    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.f = enterFrom;
    }

    public final void setShootWay(String shootWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.e = shootWay;
    }

    public final void LIZ(List<String> list) {
        if (list != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
            lightenImageRequestBuilderLoad.callerId("MultiLoraPortraitSwitchAvatarView");
            lightenImageRequestBuilderLoad.into(this.a);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        setVisibility(8);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.multi_portrait.LoraMultiPortraitSwitchAvatarView", "com_ss_android_ugc_gamora_recorder_aicreation_multi_portrait_LoraMultiPortraitSwitchAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoraMultiPortraitSwitchAvatarView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        Drawable drawable;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d020a, this);
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bed);
        if (TiktokSkinHelper.isNightMode()) {
            drawable = getResources().getDrawable(R.drawable.__res_0x7f0804d7, null);
        } else {
            drawable = getResources().getDrawable(R.drawable.__res_0x7f0804d8, null);
        }
        setBackground(drawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS10S0300000_9(this, this, context, 4));
    }
}
