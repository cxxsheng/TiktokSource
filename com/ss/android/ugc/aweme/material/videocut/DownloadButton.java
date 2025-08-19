package com.ss.android.ugc.aweme.material.videocut;

import X.C0XNL;
import X.C1325600kUV;
import X.InterfaceC1325310kU2;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class DownloadButton extends LinearLayout {
    public final ImageView a;
    public final TextView b;
    public final View c;
    public boolean d;
    public final String e;
    public String f;
    public InterfaceC1325310kU2 g;
    public VideoCutDetailFeedParamNew h;
    public Function1<? super Boolean, Unit> i;

    public final void LIZ() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
        }
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        VideoCutDetailUtils.LJFF();
    }

    public final boolean LIZIZ() {
        return ToolUtils.isInstalledApp(getContext(), this.e);
    }

    public final void LIZLLL() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(ResUtilKt.getString(R.string.__res_0x7f1123f5));
        }
        setDownloadProgress(100);
    }

    public final void LJ() {
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        if (VideoCutDetailUtils.LIZJ()) {
            View view = this.c;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.c;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 3115));
            }
        }
    }

    private final void setDownloadProgress(int i) {
        ImageView imageView = this.a;
        Drawable drawable = null;
        if (imageView != null) {
            drawable = imageView.getDrawable();
        }
        if ((drawable instanceof ClipDrawable) && drawable != null) {
            drawable.setLevel(i * 100);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat.vid45.DownloadButton", "com_ss_android_ugc_aweme_material_videocut_DownloadButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(String str) {
        int i;
        long templateId;
        String authorId;
        String fromGroupId;
        TemplateInfo templateInfo;
        TemplateInfo templateInfo2;
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zLJIIIZ = VideoCutDetailUtils.LJIIIZ(context);
        VideoCutDetailFeedParamNew videoCutDetailFeedParamNew = this.h;
        if (videoCutDetailFeedParamNew != null && (templateInfo2 = videoCutDetailFeedParamNew.getTemplateInfo()) != null && templateInfo2.getItemType() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        int i2 = i ^ 1;
        VideoCutDetailFeedParamNew videoCutDetailFeedParamNew2 = this.h;
        if (videoCutDetailFeedParamNew2 != null) {
            templateId = videoCutDetailFeedParamNew2.getTemplateId();
        } else {
            templateId = 0;
        }
        VideoCutDetailFeedParamNew videoCutDetailFeedParamNew3 = this.h;
        String str2 = "";
        if (videoCutDetailFeedParamNew3 == null || (templateInfo = videoCutDetailFeedParamNew3.getTemplateInfo()) == null || (authorId = templateInfo.getAuthorId()) == null) {
            authorId = "";
        }
        VideoCutDetailFeedParamNew videoCutDetailFeedParamNew4 = this.h;
        if (videoCutDetailFeedParamNew4 != null && (fromGroupId = videoCutDetailFeedParamNew4.getFromGroupId()) != null) {
            str2 = fromGroupId;
        }
        VideoCutDetailUtils.LJIIL(str, zLJIIIZ ? 1 : 0, i2, templateId, authorId, str2, null, null, null, 448);
    }

    @Subscribe
    public final void onVideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent event) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = null;
        switch (C1325600kUV.LIZ[event.LIZ.ordinal()]) {
            case 1:
                LIZJ("download_start");
                break;
            case 2:
                setDownloadProgress(event.LIZJ);
                TextView textView = this.b;
                if (textView != null) {
                    Resources resources = getContext().getResources();
                    if (resources != null) {
                        string = resources.getString(R.string.__res_0x7f112458, Integer.valueOf(event.LIZJ));
                    }
                    textView.setText(string);
                }
                LJ();
                this.d = true;
                Lazy lazy = VideoCutDetailUtils.LIZIZ;
                VideoCutDetailUtils.LJFF();
                break;
            case 3:
                setDownloadProgress(event.LIZJ);
                TextView textView2 = this.b;
                if (textView2 != null) {
                    Lazy lazy2 = VideoCutDetailUtils.LIZIZ;
                    if (VideoCutDetailUtils.LIZLLL()) {
                        Resources resources2 = getContext().getResources();
                        if (resources2 != null) {
                            string = resources2.getString(R.string.__res_0x7f112456);
                        }
                    } else {
                        Resources resources3 = getContext().getResources();
                        if (resources3 != null) {
                            string = resources3.getString(R.string.__res_0x7f112457, Integer.valueOf(event.LIZJ));
                        }
                    }
                    textView2.setText(string);
                }
                LJ();
                this.d = true;
                LIZJ("download_suspend");
                break;
            case 4:
                LIZLLL();
                InterfaceC1325310kU2 interfaceC1325310kU2 = this.g;
                if (interfaceC1325310kU2 != null) {
                    interfaceC1325310kU2.LIZ(true);
                }
                LIZ();
                this.d = false;
                break;
            case 5:
                LIZLLL();
                LIZ();
                this.d = false;
                LIZJ("download_finish");
                break;
            case 6:
                LIZLLL();
                LIZ();
                if (this.d) {
                    LIZJ("download_cancel");
                }
                this.d = false;
                break;
            default:
                LIZLLL();
                LIZ();
                break;
        }
        setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadButton(Context context, AttributeSet attrs) throws Throwable {
        int i;
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.e = "com.lemon.lv";
        this.f = "";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1099, this, true);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m36);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2ct_res_0x7f0ab87a);
        textView.setTextSize(1, UIUtils.px2dip(context, textView.getTextSize() / LargeFontModeService.LIZ().getCurrentFontScale()) * 1.0f);
        this.b = textView;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv__res_0x7f0a3cff);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS19S0200000_6(this, context, 102));
        if (LIZIZ()) {
            i = 0;
        } else {
            i = 4;
        }
        setVisibility(i);
    }
}
