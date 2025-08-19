package com.ss.android.ugc.aweme.im;

import X.C1716830ufW;
import X.C2361111HNy;
import X.ViewOnFocusChangeListenerC2361121HNz;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.im.TypingLogRecord;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TypingLogRecord {
    public DmtEditText LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final C2361111HNy LJ = new TextWatcher() { // from class: X.1HNy
        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.a.LIZIZ += Math.abs(i2 - i3);
        }
    };
    public final ViewOnFocusChangeListenerC2361121HNz LJFF = new View.OnFocusChangeListener() { // from class: X.1HNz
        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            if (z) {
                TypingLogRecord typingLogRecord = this.a;
                if (typingLogRecord.LIZ != null) {
                    typingLogRecord.LIZLLL = System.currentTimeMillis();
                    return;
                }
            }
            TypingLogRecord typingLogRecord2 = this.a;
            if (typingLogRecord2.LIZLLL == 0) {
                return;
            }
            long j = typingLogRecord2.LIZJ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            TypingLogRecord typingLogRecord3 = this.a;
            typingLogRecord2.LIZJ = j + (jCurrentTimeMillis - typingLogRecord3.LIZLLL);
            typingLogRecord3.LIZLLL = 0L;
        }
    };

    public final void LIZIZ() {
        if (!C1716830ufW.LIZ) {
            return;
        }
        ThreadExtensionKt.LIZ(new ALambdaS882S0100000_51(this, 245));
    }

    public final Map<String, String> LIZJ() {
        long jCurrentTimeMillis;
        if (!C1716830ufW.LIZ) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (this.LIZIZ == 0) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (this.LIZLLL != 0) {
            this.LIZJ += System.currentTimeMillis() - this.LIZLLL;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("typing_time", String.valueOf(this.LIZJ));
        linkedHashMap.put("speed", String.valueOf(this.LIZJ / this.LIZIZ));
        this.LIZIZ = 0;
        DmtEditText dmtEditText = this.LIZ;
        if (dmtEditText != null && dmtEditText.hasFocus()) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        this.LIZLLL = jCurrentTimeMillis;
        this.LIZJ = 0L;
        return linkedHashMap;
    }

    public final void LIZ(DmtEditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        if (!C1716830ufW.LIZ) {
            return;
        }
        ThreadExtensionKt.LIZ(new ALambdaS576S0200000_51(this, editText, 55));
    }
}
