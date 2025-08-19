package com.ss.android.ugc.aweme.hotspot.searchlegacy;

import X.C0XNL;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotSearchTitleTextView extends DmtTextView {
    public HotSearchItem a;

    public HotSearchTitleTextView() {
        throw null;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.searchlegacy.HotSearchTitleTextView", "com_ss_android_ugc_aweme_hotspot_searchlegacy_HotSearchTitleTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setHotSearchItem(HotSearchItem item) {
        int i;
        boolean z;
        int i2;
        boolean z2;
        Intrinsics.checkNotNullParameter(item, "item");
        this.a = item;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (item.getType() == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            String word = item.getWord();
            Intrinsics.checkNotNull(word);
            int length = word.length() - 1;
            int i3 = 0;
            boolean z3 = false;
            while (i3 <= length) {
                if (!z3) {
                    i2 = i3;
                } else {
                    i2 = length;
                }
                if (Intrinsics.compare((int) word.charAt(i2), 32) <= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z3) {
                    if (!z2) {
                        z3 = true;
                    } else {
                        i3++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            spannableStringBuilder.append((CharSequence) word.subSequence(i3, length + 1).toString());
        } else if (item.getType() == 0) {
            String word2 = item.getWord();
            Intrinsics.checkNotNull(word2);
            int length2 = word2.length() - 1;
            int i4 = 0;
            boolean z4 = false;
            while (i4 <= length2) {
                if (!z4) {
                    i = i4;
                } else {
                    i = length2;
                }
                if (Intrinsics.compare((int) word2.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z4) {
                    if (!z) {
                        z4 = true;
                    } else {
                        i4++;
                    }
                } else if (!z) {
                    break;
                } else {
                    length2--;
                }
            }
            spannableStringBuilder.append((CharSequence) word2.subSequence(i4, length2 + 1).toString());
        }
        setText(spannableStringBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSearchTitleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        HotSearchItem hotSearchItem;
        super.onMeasure(i, i2);
        if (getLayout().getEllipsisCount(r1.getLineCount() - 1) > 0 && (hotSearchItem = this.a) != null) {
            Intrinsics.checkNotNull(hotSearchItem);
            if (hotSearchItem.getType() == 0) {
                CharSequence text = getText();
                HotSearchItem hotSearchItem2 = this.a;
                Intrinsics.checkNotNull(hotSearchItem2);
                if (!TextUtils.equals(text, hotSearchItem2.getWord())) {
                    HotSearchItem hotSearchItem3 = this.a;
                    Intrinsics.checkNotNull(hotSearchItem3);
                    setText(hotSearchItem3.getWord());
                }
            }
        }
    }
}
