package com.ss.android.ugc.aweme.comment.widget;

import X.C1065410diq;
import X.InterfaceC1064020dgb;
import X.InterfaceC1064030dgc;
import X.InterfaceC1064040dgd;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ArrayIteratorKt;

/* loaded from: classes18.dex */
public final class CommentMentionEditText extends MentionEditText {
    public InterfaceC1064030dgc p;
    public InterfaceC1064040dgd q;

    public final void setOnClipPasteListener(InterfaceC1064020dgb interfaceC1064020dgb) {
    }

    @Override // com.ss.android.ugc.aweme.social.at.MentionEditText
    public ArrayList<TextExtraStruct> getTextExtraStructList() {
        return LJ(0);
    }

    public final void setOnPasteListener(InterfaceC1064030dgc interfaceC1064030dgc) {
        this.p = interfaceC1064030dgc;
    }

    public final void setOnSelectionChangedListener(InterfaceC1064040dgd interfaceC1064040dgd) {
        this.q = interfaceC1064040dgd;
    }

    @Override // android.widget.TextView
    public void setImeOptions(int i) {
        super.setImeOptions(i | a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        InterfaceC1064030dgc interfaceC1064030dgc;
        if (i == 16908322 && (interfaceC1064030dgc = this.p) != null) {
            interfaceC1064030dgc.LIZ();
        }
        return super.onTextContextMenuItem(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
    @Override // com.ss.android.ugc.aweme.social.at.MentionEditText, com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r5 = "c.s.a.u.aw.com4.w.com117"
            java.lang.String r4 = "1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_comment_widget_CommentMentionEditText__onTouchEvent$___twin___"
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = super.onTouchEvent(r7)     // Catch: java.lang.NullPointerException -> L10 java.lang.IllegalArgumentException -> L1a java.lang.IndexOutOfBoundsException -> L24
            goto L2e
        L10:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NullPointerException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r2, r0, r4)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r1)
            goto L2d
        L1a:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IllegalArgumentException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r2, r0, r4)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r1)
            goto L2d
        L24:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IndexOutOfBoundsException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r2, r0, r4)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r1)
        L2d:
            r0 = 0
        L2e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L58
            boolean r3 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L57
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4f
            if (r0 == 0) goto L57
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L4f
            defpackage.v2.LIZJ(r3, r7, r6)     // Catch: java.lang.Exception -> L4f
            return r3
        L4f:
            r2 = move-exception
            java.lang.String r1 = "com_ss_android_ugc_aweme_comment_widget_CommentMentionEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r4)
        L57:
            return r3
        L58:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText.onTouchEvent(android.view.MotionEvent):boolean");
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

    public CommentMentionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.ss.android.ugc.aweme.social.at.MentionEditText, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        InterfaceC1064040dgd interfaceC1064040dgd = this.q;
        if (interfaceC1064040dgd != null) {
            interfaceC1064040dgd.onSelectionChanged(i, i2);
        }
    }
}
