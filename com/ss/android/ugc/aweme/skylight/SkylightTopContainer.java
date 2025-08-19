package com.ss.android.ugc.aweme.skylight;

import X.C026S;
import X.C1IJ9;
import X.C2183741ARt;
import X.C2183781ARx;
import X.C2183801ARz;
import X.InterfaceC2183761ARv;
import Y.AObjectS177S0100000_40;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SkylightTopContainer implements C1IJ9 {
    public C2183741ARt a;
    public InterfaceC2183761ARv b;
    public boolean e;
    public boolean f;
    public String c = "";
    public String d = "";
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(928));

    @Override // X.C1IJ9
    public final void onPause() {
        InterfaceC2183761ARv interfaceC2183761ARv = this.b;
        if (interfaceC2183761ARv != null) {
            interfaceC2183761ARv.onPause();
        }
    }

    @Override // X.C1IJ9
    public final void onResume() {
        InterfaceC2183761ARv interfaceC2183761ARv = this.b;
        if (interfaceC2183761ARv != null) {
            interfaceC2183761ARv.onResume();
        }
    }

    @Override // X.C1IJ9
    public final void LIZ() {
        this.e = false;
        InterfaceC2183761ARv interfaceC2183761ARv = this.b;
        if (interfaceC2183761ARv != null) {
            interfaceC2183761ARv.LJFF();
        }
    }

    @Override // X.C1IJ9
    public final void LIZLLL() {
        InterfaceC2183761ARv interfaceC2183761ARv = this.b;
        if (interfaceC2183761ARv != null) {
            interfaceC2183761ARv.LJI();
        }
        this.e = true;
    }

    @Override // X.C1IJ9
    public final void LJ() {
        this.b = null;
        C2183741ARt c2183741ARt = this.a;
        if (c2183741ARt != null) {
            c2183741ARt.LJ();
        }
    }

    @Override // X.C1IJ9
    public final int getContentHeight() {
        C2183741ARt c2183741ARt = this.a;
        if (c2183741ARt != null) {
            return c2183741ARt.getContentHeight();
        }
        return 0;
    }

    @Override // X.C1IJ9
    public final boolean isShowing() {
        C2183741ARt c2183741ARt = this.a;
        if (c2183741ARt == null || !c2183741ARt.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // X.C1IJ9
    public final void setOffsetWithAnchor(int i) {
        C2183741ARt c2183741ARt = this.a;
        if (c2183741ARt != null) {
            c2183741ARt.setOffsetWithAnchor(i);
        }
    }

    @Override // X.C1IJ9
    public final void LIZIZ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C2183741ARt c2183741ARt = this.a;
        if (c2183741ARt != null) {
            c2183741ARt.LIZIZ(container);
        }
    }

    @Override // X.C1IJ9
    public final void LJI(View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        C2183741ARt c2183741ARt = this.a;
        if (c2183741ARt != null) {
            c2183741ARt.b = anchorView;
        }
        this.f = true;
    }

    @Override // X.C1IJ9
    public final void updateContentHeight(int i) {
        C2183741ARt c2183741ARt;
        if (i > 0 && (c2183741ARt = this.a) != null) {
            c2183741ARt.updateContentHeight(i);
        }
    }

    @Override // X.C1IJA
    public final void LJFF(AObjectS177S0100000_40 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C026S c026s = (C026S) this.g.getValue();
        if (c026s != null) {
            String tabId = this.c;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            c026s.Yk1(tabId).removeObserver(observer);
        }
    }

    @Override // X.C1IJ9
    public final void LJII(InterfaceC2183761ARv content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.b = content;
        C2183741ARt c2183741ARt = this.a;
        if (c2183741ARt != null) {
            c2183741ARt.LJII(content);
        }
        content.LIZJ(this);
    }

    @Override // X.C1IJ9
    public final void hide(String from) {
        String str;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!isShowing()) {
            C2183801ARz c2183801ARz = C2183801ARz.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tabId = ");
            sb.append(this.c);
            sb.append(", businessId = ");
            sb.append(this.d);
            sb.append(", from = ");
            sb.append(from);
            sb.append(", hide before show");
            c2183801ARz.LJIIIIZZ("SkylightTopContainer", StringBuilderCache.release(sb));
            String str2 = this.d;
            String str3 = this.c;
            if (!isShowing()) {
                str = "closed";
            } else {
                str = "expanded";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("from = ");
            sb2.append(from);
            sb2.append(", hide before show");
            C2183781ARx.LIZIZ(1, str2, str3, str, "closed", StringBuilderCache.release(sb2));
            return;
        }
        C2183741ARt c2183741ARt = this.a;
        if (c2183741ARt != null) {
            c2183741ARt.hide(from);
        }
        InterfaceC2183761ARv interfaceC2183761ARv = this.b;
        if (interfaceC2183761ARv != null) {
            interfaceC2183761ARv.LIZIZ(from);
        }
        C026S c026s = (C026S) this.g.getValue();
        if (c026s != null) {
            String tabId = this.c;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            c026s.Yk1(tabId).setValue(Boolean.FALSE);
        }
        String businessId = this.d;
        String tabId2 = this.c;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(tabId2, "tabId");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("from = ");
        sb3.append(from);
        C2183781ARx.LIZIZ(0, businessId, tabId2, "expanded", "closed", StringBuilderCache.release(sb3));
    }

    @Override // X.C1IJ9
    public final void show(String from) {
        boolean z;
        String strRelease;
        boolean z2;
        String str;
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.e && this.b != null) {
            if (getContentHeight() <= 0) {
                strRelease = "height < 0";
            } else if (isShowing()) {
                strRelease = "already isShowing";
            } else {
                strRelease = "";
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isViewValid = ");
            sb.append(this.e);
            sb.append(" ,hasBindContent = ");
            if (this.b != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            strRelease = StringBuilderCache.release(sb);
        }
        if (strRelease.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            String str2 = this.d;
            String str3 = this.c;
            if (isShowing()) {
                str = "expanded";
            } else {
                str = "closed";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("from = ");
            sb2.append(from);
            sb2.append(", ");
            sb2.append(strRelease);
            C2183781ARx.LIZIZ(1, str2, str3, str, "expanded", StringBuilderCache.release(sb2));
            C2183801ARz c2183801ARz = C2183801ARz.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tabId = ");
            sb3.append(this.c);
            sb3.append(", businessId = ");
            sb3.append(this.d);
            sb3.append(", from = ");
            sb3.append(from);
            sb3.append(", ");
            sb3.append(strRelease);
            c2183801ARz.LJIIIIZZ("SkylightTopContainer", StringBuilderCache.release(sb3));
            return;
        }
        if (!this.f) {
            C2183801ARz c2183801ARz2 = C2183801ARz.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("tabId = ");
            sb4.append(this.c);
            sb4.append(", businessId = ");
            sb4.append(this.d);
            sb4.append(", show without bind anchor");
            c2183801ARz2.LIZLLL("SkylightTopContainer", StringBuilderCache.release(sb4));
        }
        C2183741ARt c2183741ARt = this.a;
        if (c2183741ARt != null) {
            c2183741ARt.show(from);
        }
        InterfaceC2183761ARv interfaceC2183761ARv = this.b;
        if (interfaceC2183761ARv != null) {
            interfaceC2183761ARv.onShow(from);
        }
        C026S c026s = (C026S) this.g.getValue();
        if (c026s != null) {
            String tabId = this.c;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            c026s.Yk1(tabId).setValue(Boolean.TRUE);
        }
        String businessId = this.d;
        String tabId2 = this.c;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(tabId2, "tabId");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("from = ");
        sb5.append(from);
        C2183781ARx.LIZIZ(0, businessId, tabId2, "closed", "expanded", StringBuilderCache.release(sb5));
    }

    @Override // X.C1IJA
    public final void LIZJ(Fragment owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C026S c026s = (C026S) this.g.getValue();
        if (c026s != null) {
            String tabId = this.c;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            c026s.Yk1(tabId).observe(owner, observer);
        }
    }
}
