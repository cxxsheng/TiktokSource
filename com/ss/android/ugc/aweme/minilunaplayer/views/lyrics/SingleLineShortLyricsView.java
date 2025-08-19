package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics;

import X.C0BE0;
import X.C0XNL;
import X.C10809044m;
import X.C2193991An4;
import Y.ATListenerS616S0100000_6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.SingleLineShortLyricsView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SingleLineShortLyricsView extends FrameLayout {
    public C2193991An4 a;
    public C0BE0 b;
    public boolean c;
    public float d;
    public float e;
    public final int f;
    public LyricTextView g;

    public final Integer getLyricViewVisibility() {
        LyricTextView lyricTextView = this.g;
        if (lyricTextView != null) {
            return Integer.valueOf(lyricTextView.getVisibility());
        }
        return null;
    }

    public final String getLyricViewText() {
        CharSequence text;
        LyricTextView lyricTextView = this.g;
        if (lyricTextView != null && (text = lyricTextView.getText()) != null) {
            return text.toString();
        }
        return null;
    }

    public void setListener(C0BE0 c0be0) {
        this.b = c0be0;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.SingleLineShortLyricsView", "com_ss_android_ugc_aweme_minilunaplayer_views_lyrics_SingleLineShortLyricsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleLineShortLyricsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = ViewConfiguration.get(AppContextManager.INSTANCE.getApplicationContext()).getScaledTouchSlop();
        C10809044m.LIZ(R.layout.__res_0x7f0d2822, this);
        LyricTextView lyricTextView = (LyricTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tl__res_0x7f0a810a);
        this.g = lyricTextView;
        if (lyricTextView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(lyricTextView, new ATListenerS616S0100000_6(this, 16));
        }
        LyricTextView lyricTextView2 = this.g;
        if (lyricTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(lyricTextView2, new View.OnLongClickListener() { // from class: X.0BDz
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC288920BDz.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC288920BDz viewOnLongClickListenerC288920BDz, View view) {
                    C0BE0 c0be0;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC288920BDz.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.SingleLineShortLyricsView$init$2", "com_ss_android_ugc_aweme_minilunaplayer_views_lyrics_SingleLineShortLyricsView$init$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    SingleLineShortLyricsView singleLineShortLyricsView = viewOnLongClickListenerC288920BDz.a;
                    singleLineShortLyricsView.c = true;
                    if (singleLineShortLyricsView.a != null && (c0be0 = singleLineShortLyricsView.b) != null) {
                        c0be0.LIZ();
                    }
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }
}
