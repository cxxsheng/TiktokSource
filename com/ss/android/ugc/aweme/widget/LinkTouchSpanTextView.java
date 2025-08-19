package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import X.C1210860hVR;
import android.content.Context;
import android.text.Layout;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes54.dex */
public class LinkTouchSpanTextView extends DuxTextView {
    public float i;
    public String j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Function1<? super CharSequence, Unit> f13709m;

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnTouchEvent = super.onTouchEvent(event);
        MovementMethod movementMethod = getMovementMethod();
        if (movementMethod instanceof C1210860hVR) {
            if (((C1210860hVR) movementMethod).LIZ != null) {
                zOnTouchEvent = true;
            } else {
                zOnTouchEvent = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.lin39", "com_ss_android_ugc_aweme_widget_LinkTouchSpanTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkTouchSpanTextView(Context context, AttributeSet attrs) {
        super(context, attrs, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.i = -1.0f;
        this.j = "";
        this.k = UserPublishActiveness.INVALID_VALUE;
    }

    public final void LJIJJLI(String text, String tail, Function1 relayoutAction) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tail, "tail");
        Intrinsics.checkNotNullParameter(relayoutAction, "relayoutAction");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
        setText(text);
        this.j = tail;
        this.f13709m = relayoutAction;
        this.k = 2;
        this.l = true;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        CharSequence charSequenceSubSequence;
        super.onLayout(z, i, i2, i3, i4);
        if (SettingsManager.getInstance().getBooleanValue("mate_apply_msg_dynamic_calculate", true) && this.l) {
            this.l = false;
            int i6 = this.k;
            int lineCount = getLineCount();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("...");
            sb.append(this.j);
            this.i = Layout.getDesiredWidth(StringBuilderCache.release(sb), getPaint());
            if (i6 > 0) {
                if (lineCount > i6) {
                    int i7 = i6 - 1;
                    int lineEnd = getLayout().getLineEnd(i7);
                    CharSequence text = getText();
                    Intrinsics.checkNotNull(text);
                    CharSequence charSequenceSubSequence2 = StringsKt__StringsKt.removeSuffix(text, this.j).subSequence(0, Math.min(lineEnd, text.length()));
                    if (getLayout().getLineRight(i7) + this.i > getLayout().getWidth()) {
                        float lineRight = (getLayout().getLineRight(i7) + this.i) - getLayout().getWidth();
                        i5 = 1;
                        while (true) {
                            int i8 = lineEnd - i5;
                            if (i8 < 0 || Layout.getDesiredWidth(getText().subSequence(i8, lineEnd), getPaint()) >= lineRight) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    } else if (StringsKt__StringsKt.endsWith$default(charSequenceSubSequence2, (CharSequence) "\n", false, 2, (Object) null)) {
                        i5 = 1;
                    } else {
                        i5 = 0;
                    }
                    int iMax = Math.max(0, lineEnd - i5);
                    Intrinsics.checkNotNullParameter(charSequenceSubSequence2, "<this>");
                    try {
                        int length = charSequenceSubSequence2.length();
                        int i9 = iMax - 1;
                        if (i9 < 0 || i9 >= length || !Character.isHighSurrogate(charSequenceSubSequence2.charAt(i9)) || i9 < 0) {
                            i9 = iMax;
                        }
                        charSequenceSubSequence = charSequenceSubSequence2.subSequence(0, i9);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.w.lin39", "subseqavoem", "java/lang/Throwable", ProfileManager.VERSION);
                        charSequenceSubSequence = charSequenceSubSequence2.subSequence(0, iMax);
                    }
                    StringBuilder sb2 = new StringBuilder(charSequenceSubSequence);
                    sb2.append("..." + this.j);
                    String string = sb2.toString();
                    Function1<? super CharSequence, Unit> function1 = this.f13709m;
                    if (function1 != null) {
                        Intrinsics.checkNotNull(string);
                        function1.invoke(string);
                        return;
                    }
                    return;
                }
                Function1<? super CharSequence, Unit> function12 = this.f13709m;
                if (function12 != null) {
                    CharSequence text2 = getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                    function12.invoke(text2);
                }
            }
        }
    }
}
