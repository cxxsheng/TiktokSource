package com.ss.android.ugc.aweme.forward.view;

import X.C0XNL;
import X.C1065410diq;
import X.InterfaceC1064050dge;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ForwardMentionEditText extends MentionEditText {
    public InterfaceC1064050dge p;

    public final void setOnSelectionChangedListener(InterfaceC1064050dge interfaceC1064050dge) {
        this.p = interfaceC1064050dge;
    }

    @Override // com.ss.android.ugc.aweme.social.at.MentionEditText, com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            zOnTouchEvent = super.onTouchEvent(event);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.v.ForwardMentionEditText", "com_ss_android_ugc_aweme_forward_view_ForwardMentionEditText__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.for1.v.ForwardMentionEditText", "com_ss_android_ugc_aweme_forward_view_ForwardMentionEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.social.at.MentionEditText
    public void setTextExtraList(List<? extends TextExtraStruct> list) {
        List<C1065410diq> list2;
        super.setTextExtraList(list);
        if (CollectionUtils.isEmpty(list)) {
            List<C1065410diq> list3 = this.f12702m;
            if (list3 != null) {
                list3.clear();
            }
            Editable text = getText();
            MentionEditText.MentionSpan[] mentionText = getMentionText();
            if (text != null && mentionText != null && !TextUtils.isEmpty(text.toString())) {
                Iterator it = ArrayIteratorKt.iterator(mentionText);
                while (it.hasNext()) {
                    MentionEditText.MentionSpan mentionSpan = (MentionEditText.MentionSpan) it.next();
                    int spanStart = text.getSpanStart(mentionSpan);
                    int spanEnd = text.getSpanEnd(mentionSpan);
                    C1065410diq c1065410diq = new C1065410diq(spanStart, spanEnd);
                    if (!TextUtils.equals(text.subSequence(spanStart, spanEnd).toString(), mentionSpan.b)) {
                        text.removeSpan(mentionSpan);
                    } else if (mentionSpan.c == 0 && (list2 = this.f12702m) != null) {
                        list2.add(c1065410diq);
                    }
                }
            }
        }
    }

    public ForwardMentionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.ss.android.ugc.aweme.social.at.MentionEditText, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        InterfaceC1064050dge interfaceC1064050dge = this.p;
        if (interfaceC1064050dge != null) {
            interfaceC1064050dge.LIZ();
        }
    }
}
