package com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext;

import X.C2294661El3;
import X.C2294691El6;
import X.InterfaceC2294701El7;
import X.ViewTreeObserverOnScrollChangedListenerC2294681El5;
import Y.ATListenerS653S0100000_49;
import android.content.Context;
import android.text.Spannable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes46.dex */
public class TextSelectHelper {
    public Context LIZ;
    public final Builder LIZIZ;
    public TextView LIZJ;
    public Spannable LIZLLL;
    public int LJ;
    public C2294661El3 LJFF;
    public C2294661El3 LJI;
    public boolean LJII;
    public OnSelectListener LJIIIZ;
    public ViewTreeObserverOnScrollChangedListenerC2294681El5 LJIIJ;
    public InterfaceC2294701El7 LJIIJJI;
    public C2294691El6 LJIIL;
    public final SelectionInfo LJIIIIZZ = new SelectionInfo();
    public boolean LJIILIIL = true;

    public interface OnSelectListener {
        void onSelectCancel();

        void onTextSelected(SelectedTextInfo selectedTextInfo, int i, int i2);
    }

    public static class SelectionInfo {
        public String LIZ;
        public int end;
        public int start;
    }

    public SelectionInfo getSelectionInfo() {
        return this.LJIIIIZZ;
    }

    /* loaded from: classes38.dex */
    public static class Builder {
        public final TextView LIZ;
        public int LIZIZ;
        public int LIZJ;
        public float LIZLLL;
        public int LJ;

        public TextSelectHelper apply() {
            return new TextSelectHelper(this);
        }

        public Builder setCursorHandleColor(int i) {
            this.LIZIZ = i;
            return this;
        }

        public Builder setCursorHandleSize(float f) {
            this.LIZLLL = f;
            return this;
        }

        public Builder setSelectedColor(int i) {
            this.LIZJ = i;
            return this;
        }

        public Builder(TextView textView) {
            this.LIZ = textView;
        }
    }

    public void hideSelection() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(this.LIZJ.getViewTreeObserver(), this.LJIIJ);
        if (!this.LJFF.n && !this.LJI.n && this.LJII) {
            this.LJII = false;
            SelectionInfo selectionInfo = this.LJIIIIZZ;
            selectionInfo.LIZ = null;
            selectionInfo.start = -1;
            selectionInfo.end = -1;
            this.LIZJ.invalidate();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LJFF.a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LJI.a);
        }
    }

    public void show() {
        this.LJ = this.LIZJ.getText().length();
        if (this.LIZJ.getText() instanceof Spannable) {
            this.LIZLLL = (Spannable) this.LIZJ.getText();
        }
        int i = this.LJ;
        this.LJII = false;
        SelectionInfo selectionInfo = this.LJIIIIZZ;
        selectionInfo.LIZ = null;
        selectionInfo.start = -1;
        selectionInfo.end = -1;
        this.LIZJ.invalidate();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LJFF.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(this.LJI.a);
        this.LJII = true;
        LIZJ(0, i);
        this.LJFF.LIZLLL();
        this.LJI.LIZLLL();
        LIZIZ(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(this.LIZJ.getViewTreeObserver(), this.LJIIJ);
    }

    public void setSelectListener(OnSelectListener onSelectListener) {
        this.LJIIIZ = onSelectListener;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1El5] */
    public TextSelectHelper(Builder builder) {
        this.LIZIZ = builder;
        TextView textView = builder.LIZ;
        this.LIZJ = textView;
        this.LIZ = textView.getContext();
        this.LJFF = new C2294661El3(this, true);
        this.LJI = new C2294661El3(this, false);
        this.LJFF.a.setTouchInterceptor(new ATListenerS653S0100000_49(this, 11));
        this.LJI.a.setTouchInterceptor(new ATListenerS653S0100000_49(this, 12));
        this.LJI.a.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.1El4
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                TextSelectHelper textSelectHelper = this.a;
                textSelectHelper.LJII = false;
                TextSelectHelper.SelectionInfo selectionInfo = textSelectHelper.LJIIIIZZ;
                selectionInfo.LIZ = null;
                selectionInfo.start = -1;
                selectionInfo.end = -1;
                textSelectHelper.LIZJ.invalidate();
                TextSelectHelper.OnSelectListener onSelectListener = this.a.LJIIIZ;
                if (onSelectListener != null) {
                    onSelectListener.onSelectCancel();
                }
            }
        });
        this.LJIIJ = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.1El5
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                TextSelectHelper textSelectHelper = this.a;
                C2294661El3 c2294661El3 = textSelectHelper.LJFF;
                if (c2294661El3 != null) {
                    c2294661El3.LJ();
                }
                C2294661El3 c2294661El32 = textSelectHelper.LJI;
                if (c2294661El32 != null) {
                    c2294661El32.LJ();
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(boolean r6) {
        /*
            r5 = this;
            boolean r0 = r5.LJII
            if (r0 != 0) goto L5
            return
        L5:
            com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$OnSelectListener r0 = r5.LJIIIZ
            r3 = 0
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$SelectionInfo r2 = r5.LJIIIIZZ
            int r0 = r2.start
            r1 = -1
            if (r0 == r1) goto Lc2
            int r0 = r2.end
            if (r0 == r1) goto Lc2
            r1 = 1
        L16:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.service.experiment.ImTextSelectLocalSetting.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lbe
            com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$OnSelectListener r0 = r5.LJIIIZ
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$SelectionInfo r1 = r5.LJIIIIZZ
            int r0 = r1.start
            if (r0 < 0) goto Lbd
            int r1 = r1.end
            if (r1 < 0) goto Lbd
            if (r0 > r1) goto Lbd
            android.text.Spannable r0 = r5.LIZLLL
            int r0 = r0.length()
            if (r1 > r0) goto Lbd
        L3c:
            android.text.Spannable r2 = r5.LIZLLL
            com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$SelectionInfo r0 = r5.LJIIIIZZ
            int r1 = r0.start
            int r0 = r0.end
            java.lang.CharSequence r2 = r2.subSequence(r1, r0)
            r4 = 2
            int[] r1 = new int[r4]
            android.widget.TextView r0 = r5.LIZJ
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(r0, r1)
            android.widget.TextView r0 = r5.LIZJ
            android.text.Layout r1 = r0.getLayout()
            if (r1 == 0) goto L63
            com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$SelectionInfo r0 = r5.LJIIIIZZ
            int r0 = r0.start
            int r0 = r1.getLineForOffset(r0)
            r1.getLineTop(r0)
        L63:
            int[] r1 = new int[r4]
            android.widget.TextView r0 = r5.LIZJ
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(r0, r1)
            android.widget.TextView r0 = r5.LIZJ
            android.text.Layout r1 = r0.getLayout()
            if (r1 == 0) goto L7d
            com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$SelectionInfo r0 = r5.LJIIIIZZ
            int r0 = r0.end
            int r0 = r1.getLineForOffset(r0)
            r1.getLineBottom(r0)
        L7d:
            com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$SelectionInfo r0 = r5.LJIIIIZZ
            int r1 = r0.start
            android.widget.TextView r0 = r5.LIZJ
            android.text.Layout r0 = r0.getLayout()
            if (r0 == 0) goto L8c
            r0.getPrimaryHorizontal(r1)
        L8c:
            com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$SelectionInfo r1 = r5.LJIIIIZZ
            int r0 = r1.start
            if (r0 > 0) goto L98
            int r1 = r1.end
            int r0 = r5.LJ
            if (r1 >= r0) goto L99
        L98:
            r3 = 1
        L99:
            com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$SelectedTextInfo r4 = new com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$SelectedTextInfo
            r4.<init>(r2, r3)
            if (r6 != 0) goto Lbd
            com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper$OnSelectListener r3 = r5.LJIIIZ
            X.1El3 r0 = r5.LJFF
            int r1 = r0.q
            X.1El3 r0 = r5.LJI
            int r0 = r0.q
            int r2 = java.lang.Math.min(r1, r0)
            X.1El3 r0 = r5.LJFF
            int r1 = r0.q
            X.1El3 r0 = r5.LJI
            int r0 = r0.q
            int r0 = java.lang.Math.max(r1, r0)
            r3.onTextSelected(r4, r2, r0)
        Lbd:
            return
        Lbe:
            if (r1 == 0) goto Lbd
            goto L3c
        Lc2:
            r1 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper.LIZIZ(boolean):void");
    }

    public static class SelectedTextInfo {
        public final boolean LIZ;
        public CharSequence subSequence;

        public SelectedTextInfo(CharSequence charSequence, boolean z) {
            this.subSequence = charSequence;
            this.LIZ = z;
        }
    }

    public final void LIZJ(int i, int i2) {
        if (!this.LJII) {
            IMLog.i("not showing ignore position");
            return;
        }
        if (i != -1) {
            this.LJIIIIZZ.start = i;
        }
        if (i2 != -1) {
            this.LJIIIIZZ.end = i2;
        }
        SelectionInfo selectionInfo = this.LJIIIIZZ;
        int i3 = selectionInfo.start;
        int i4 = selectionInfo.end;
        if (i3 > i4) {
            selectionInfo.start = i4;
            selectionInfo.end = i3;
        }
        Spannable spannable = this.LIZLLL;
        if (spannable != null) {
            selectionInfo.LIZ = spannable.subSequence(selectionInfo.start, selectionInfo.end).toString();
            this.LIZJ.setHighlightColor(this.LIZIZ.LIZJ);
            this.LIZJ.invalidate();
        }
    }

    public static boolean LIZ(int i, int i2, View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int width = view.getWidth() + i3;
        int height = view.getHeight() + i4;
        if (i < i3 || i > width || i2 < i4 || i2 > height) {
            return false;
        }
        return true;
    }
}
