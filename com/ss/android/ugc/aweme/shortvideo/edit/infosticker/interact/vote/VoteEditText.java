package com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.vote;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class VoteEditText extends AppCompatEditText {
    public boolean a;
    public long b;
    public final ArrayList<TextWatcher> c;
    public final String d;

    public final String getRealInput() {
        return String.valueOf(getText());
    }

    public final void LIZ() {
        Iterator<TextWatcher> it = this.c.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            TextWatcher next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            removeTextChangedListener(next);
        }
    }

    public final void setMode(boolean z) {
        this.a = z;
    }

    @Override // android.widget.TextView
    public final void addTextChangedListener(TextWatcher watcher) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        super.addTextChangedListener(watcher);
        this.c.add(watcher);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a) {
            this.b = System.currentTimeMillis();
            zOnTouchEvent = false;
        } else {
            zOnTouchEvent = super.onTouchEvent(event);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.vot2.VoteEditText", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_vote_VoteEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoteEditText(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new ArrayList<>();
        String string = context.getResources().getString(R.string.__res_0x7f11b803);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("*|");
        sb.append(' ');
        sb.append(string);
        this.d = StringBuilderCache.release(sb);
        new TextWatcher() { // from class: X.0Wsz
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
                Intrinsics.areEqual(String.valueOf(this.a.getText()), this.a.d);
                s.toString();
            }
        };
    }
}
