package com.ss.android.ugc.aweme.bizlogic.lightinteraction;

import X.InterfaceC19438010uV;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.widget.CenterImageSpan;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class RemoteImageSpanLoader implements InterfaceC19438010uV {
    public final TextView LIZ;
    public final CharSequence LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;

    @Override // X.InterfaceC19438010uV
    public final void LIZ() {
        this.LIZLLL = false;
    }

    @Override // X.InterfaceC19438010uV
    public final void LIZIZ() {
        if (this.LJ > 0 && this.LJFF > 0 && this.LIZJ.length() != 0) {
            this.LIZLLL = true;
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RemoteImageSpanLoader$display$1(this, null), 2, null);
        } else {
            this.LIZ.setText(this.LIZIZ);
        }
    }

    public final CharSequence LIZJ(CenterImageSpan centerImageSpan) {
        String strRelease;
        int i = this.LJ;
        int i2 = this.LJFF;
        centerImageSpan.a = i;
        centerImageSpan.b = i2;
        WeakReference<Drawable> weakReference = centerImageSpan.e;
        if (weakReference != null) {
            weakReference.clear();
        }
        centerImageSpan.LIZ(this.LJII, this.LJIIIIZZ);
        int i3 = this.LJI;
        if (i3 != 0) {
            if (i3 != 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("## ");
                sb.append((Object) this.LIZIZ);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((Object) this.LIZIZ);
                sb2.append("##");
                strRelease = StringBuilderCache.release(sb2);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("##");
            sb3.append((Object) this.LIZIZ);
            strRelease = StringBuilderCache.release(sb3);
        }
        SpannableString spannableString = new SpannableString(strRelease);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, centerImageSpan, StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, "##", 0, false, 6, (Object) null), StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, "##", 0, false, 6, (Object) null) + 2, 17);
        return spannableString;
    }

    public RemoteImageSpanLoader(TextView textView, CharSequence displayText, String imgUrl) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        this.LIZ = textView;
        this.LIZIZ = displayText;
        this.LIZJ = imgUrl;
        this.LIZLLL = true;
    }
}
