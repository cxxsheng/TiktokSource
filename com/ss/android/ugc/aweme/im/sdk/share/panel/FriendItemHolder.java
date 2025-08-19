package com.ss.android.ugc.aweme.im.sdk.share.panel;

import X.AbstractC1069060doj;
import X.AbstractC1081740e9B;
import X.C1065070diI;
import X.C1081060e85;
import X.C1081160e8F;
import X.C1081590e8w;
import X.C1081800e9H;
import X.C1086920eHX;
import X.C15NY;
import X.C1841960xvL;
import X.C1849310y7C;
import X.C20553215Nv;
import X.C20647315k4;
import X.C20647415k5;
import X.C774220UIn;
import X.C970203k1;
import X.InterfaceC1081860e9N;
import X.InterfaceC1082350eAA;
import X.InterfaceC1861020yQ5;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.share.panel.FriendItemHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.utils.SocialStatus;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class FriendItemHolder extends AbstractC1081740e9B {
    public String A;
    public final C1081800e9H B;
    public final boolean h;
    public final C1086920eHX i;
    public CircleImageView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f10860m;
    public boolean n;
    public View o;
    public DuxCheckBox p;
    public View q;
    public DuxPopover r;
    public SocialFriendItemModel s;

    /* renamed from: t, reason: collision with root package name */
    public final int f10861t;
    public InterfaceC1861020yQ5 u;
    public boolean v;
    public boolean w;
    public final Lazy x;
    public final C1081160e8F y;
    public SpannableStringBuilder z;

    public final void j2() {
        View view;
        DuxCheckBox duxCheckBox = this.p;
        if (duxCheckBox != null) {
            duxCheckBox.setVisibility(8);
        }
        View view2 = this.o;
        if (view2 != null && !IMExtKt.LJIIIIZZ(view2) && (view = this.q) != null) {
            view.setVisibility(8);
        }
        DuxCheckBox duxCheckBox2 = this.p;
        if (duxCheckBox2 != null) {
            duxCheckBox2.setChecked(false);
        }
        l2();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l2() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel r0 = r5.s
            if (r0 != 0) goto L5
            return
        L5:
            com.ss.android.ugc.aweme.im.service.model.IMContact r1 = r0.v
            if (r1 == 0) goto L11
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils.LIZ
            java.lang.String r4 = com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils.LIZ(r1)
            if (r4 != 0) goto L13
        L11:
            java.lang.String r4 = ""
        L13:
            android.widget.TextView r0 = r5.l
            if (r0 == 0) goto L59
            java.lang.CharSequence r3 = r0.getText()
        L1b:
            r2 = 1
            if (r3 == 0) goto L37
            int r0 = r3.length()
            if (r0 == 0) goto L37
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = ", "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L37:
            com.bytedance.dux.widget.DuxCheckBox r0 = r5.p
            if (r0 == 0) goto L51
            boolean r0 = r0.isChecked()
            if (r0 != r2) goto L51
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = ", 已选中"
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L51:
            com.ss.android.ugc.aweme.base.ui.CircleImageView r0 = r5.j
            if (r0 == 0) goto L58
            r0.setContentDescription(r4)
        L58:
            return
        L59:
            r3 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.panel.FriendItemHolder.l2():void");
    }

    public final void k2(InterfaceC1081860e9N interfaceC1081860e9N) {
        int i = C774220UIn.LIZ[this.d.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    interfaceC1081860e9N.LIZ();
                    return;
                }
                return;
            }
            interfaceC1081860e9N.LIZ();
            return;
        }
        if (!interfaceC1081860e9N.LIZJ()) {
            return;
        }
        i2(SocialStatus.LONG_PRESS_SELECTED);
        interfaceC1081860e9N.LIZIZ();
    }

    public final void i2(SocialStatus toStatus) {
        int i;
        Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        int i2 = C774220UIn.LIZ[toStatus.ordinal()];
        int i3 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    CircleImageView circleImageView = this.j;
                    if (circleImageView != null) {
                        circleImageView.setAlpha(1.0f);
                    }
                    j2();
                }
            } else {
                CircleImageView circleImageView2 = this.j;
                if (circleImageView2 != null) {
                    circleImageView2.setAlpha(0.5f);
                }
                DuxCheckBox duxCheckBox = this.p;
                if (duxCheckBox != null) {
                    duxCheckBox.setVisibility(0);
                }
                View view = this.q;
                if (view != null) {
                    view.setVisibility(0);
                }
                DuxCheckBox duxCheckBox2 = this.p;
                if (duxCheckBox2 != null) {
                    duxCheckBox2.setChecked(true);
                }
                l2();
            }
        } else {
            if (!this.v) {
                TextView textView = this.l;
                if (textView != null) {
                    if (this.n) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    textView.setVisibility(i);
                }
                InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.u;
                if (interfaceC1861020yQ5 != null) {
                    if (!this.n) {
                        i3 = 8;
                    }
                    interfaceC1861020yQ5.setViewVisibility(i3);
                }
            }
            CircleImageView circleImageView3 = this.j;
            if (circleImageView3 != null) {
                circleImageView3.setAlpha(1.0f);
            }
        }
        this.d = toStatus;
    }

    public final void m2(String str) {
        IMContact iMContact;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IMContact iMContact2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentText=");
        sb.append(str);
        sb.append(", incentiveChatSpan=");
        sb.append((Object) this.z);
        String strRelease = StringBuilderCache.release(sb);
        SocialFriendItemModel socialFriendItemModel = this.s;
        String strLIZIZ = null;
        if (socialFriendItemModel != null) {
            iMContact = socialFriendItemModel.v;
        } else {
            iMContact = null;
        }
        IMProxy.get().getShareService().LJJJJLL(iMContact, "IMViewOptAdapter", "show status text", strRelease);
        this.A = str;
        SocialFriendItemModel socialFriendItemModel2 = this.s;
        if (socialFriendItemModel2 != null && (iMContact2 = socialFriendItemModel2.v) != null) {
            strLIZIZ = C1841960xvL.LIZIZ(iMContact2);
        }
        o2(0, this.z, str);
        if (strLIZIZ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_m)) != null) {
            if (this.u == null) {
                this.u = C20553215Nv.LIZIZ.LJIILLIIL();
            }
            StreakUIConfigParams.Companion.getClass();
            C1849310y7C c1849310y7C = new C1849310y7C();
            c1849310y7C.LIZ.setIconWidth(11);
            c1849310y7C.LIZ.setIconHeight(14);
            c1849310y7C.LIZ.setIcon2TextMargin(2);
            c1849310y7C.LIZ.setAdaptLargeFontMode(this.h);
            c1849310y7C.LIZ.setTextSizeDp(10);
            C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
            if (c20647415k5.LIZ()) {
                c1849310y7C.LIZ.setLargeFontModeOpt(Float.valueOf(c20647415k5.getBigFontScale()));
            }
            C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strLIZIZ, "more_share", false, c1849310y7C.LIZ, (WeakReference<InterfaceC1082350eAA>) new WeakReference(this.B));
            InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.u;
            if (interfaceC1861020yQ5 != null) {
                interfaceC1861020yQ5.setViewVisibility(0);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.u;
            if (interfaceC1861020yQ52 != null) {
                interfaceC1861020yQ52.LIZ(c15ny);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x030d  */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0e9E] */
    @Override // X.AbstractC1081740e9B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.AbstractC1069140dor r13) {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.panel.FriendItemHolder.h2(X.0dor):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o2(int r15, android.text.SpannableStringBuilder r16, java.lang.String r17) {
        /*
            r14 = this;
            r7 = r16
            if (r15 != 0) goto L7
            if (r7 != 0) goto L7
            return
        L7:
            r13 = 0
            r5 = 1
            if (r15 == 0) goto L38
            if (r7 == 0) goto L3a
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            java.lang.String r0 = " "
            r1.<init>(r0)
            android.text.SpannableStringBuilder r7 = r1.append(r7)
        L18:
            android.widget.TextView r0 = r14.l
            if (r0 == 0) goto L1f
            r0.setText(r7)
        L1f:
            r14.n = r5
            android.widget.TextView r0 = r14.l
            if (r0 == 0) goto L28
            r0.setVisibility(r13)
        L28:
            com.ss.android.ugc.aweme.im.sdk.share.panel.utils.SocialStatusNew r1 = r14.e
            com.ss.android.ugc.aweme.im.sdk.share.panel.utils.SocialStatusNew r0 = com.ss.android.ugc.aweme.im.sdk.share.panel.utils.SocialStatusNew.SEND_MSG_STATE
            if (r1 != r0) goto L37
            android.widget.TextView r1 = r14.l
            if (r1 == 0) goto L37
            r0 = 8
            r1.setVisibility(r0)
        L37:
            return
        L38:
            if (r7 != 0) goto L18
        L3a:
            boolean r0 = r14.w
            if (r0 == 0) goto L86
            if (r15 == 0) goto L86
            android.text.SpannableStringBuilder r7 = new android.text.SpannableStringBuilder
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " · "
            r1.append(r0)
            r0 = r17
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.<init>(r0)
            int r9 = r14.f10861t
            int r9 = r9 - r15
            android.widget.TextView r0 = r14.l
            if (r0 == 0) goto L66
            android.text.TextPaint r8 = r0.getPaint()
        L62:
            if (r9 >= 0) goto L68
            r9 = 0
            goto L68
        L66:
            r8 = 0
            goto L62
        L68:
            android.text.StaticLayout r6 = new android.text.StaticLayout     // Catch: java.lang.Exception -> L79
            android.text.Layout$Alignment r10 = android.text.Layout.Alignment.ALIGN_NORMAL     // Catch: java.lang.Exception -> L79
            r11 = 1065353216(0x3f800000, float:1.0)
            r12 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L79
            int r0 = r6.getLineCount()     // Catch: java.lang.Exception -> L79
            if (r0 != r5) goto L86
            goto L18
        L79:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.sha.pa.FriendItemHolder"
            java.lang.String r2 = "gtelin1cou"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L18
        L86:
            java.lang.String r7 = ""
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.share.panel.FriendItemHolder.o2(int, android.text.SpannableStringBuilder, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.0e9H] */
    public FriendItemHolder(View itemView, SharePanelModel mRootModel, QContext qContext, boolean z, C970203k1 c970203k1, C1086920eHX c1086920eHX) {
        TextView textView;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxCheckBox duxCheckBox;
        CircleImageView circleImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        DialogFragment dialogFragment;
        SocialIMViewModel socialIMViewModel;
        MutableLiveData<Boolean> mutableLiveData;
        DialogFragment dialogFragment2;
        C1081060e85 c1081060e85;
        MutableLiveData<Boolean> mutableLiveData2;
        DialogFragment dialogFragment3;
        C1081060e85 c1081060e852;
        MutableLiveData<Boolean> mutableLiveData3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        boolean z2;
        super(itemView, mRootModel, qContext, c970203k1);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mRootModel, "mRootModel");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.h = z;
        this.i = c1086920eHX;
        this.f10861t = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a34);
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(this, qContext, 80));
        this.y = new C1081160e8F(this, mRootModel, itemView, qContext);
        View view = this.itemView;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yog);
        } else {
            textView = null;
        }
        this.k = textView;
        View view2 = this.itemView;
        if (view2 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._33p_res_0x7f0ac30a);
        } else {
            textView2 = null;
        }
        this.l = textView2;
        View view3 = this.itemView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.yn3);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view4 = this.itemView;
        if (view4 != null) {
            duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.xn__res_0x7f0a9ab3);
        } else {
            duxCheckBox = null;
        }
        this.p = duxCheckBox;
        View view5 = this.itemView;
        if (view5 != null) {
            circleImageView = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.yn4);
        } else {
            circleImageView = null;
        }
        this.j = circleImageView;
        View view6 = this.itemView;
        if (view6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.y0o);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.f10860m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view7 = this.itemView;
        if (view7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.kzo);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView textView3 = this.l;
        if (textView3 != null) {
            textView3.setImportantForAccessibility(2);
        }
        View view8 = this.o;
        if (view8 != null) {
            view8.setImportantForAccessibility(2);
        }
        TextView textView4 = this.k;
        if (textView4 != null) {
            textView4.setImportantForAccessibility(2);
        }
        DuxCheckBox duxCheckBox2 = this.p;
        if (duxCheckBox2 != null) {
            duxCheckBox2.setImportantForAccessibility(2);
        }
        View view9 = this.q;
        if (view9 != null) {
            view9.setImportantForAccessibility(2);
        }
        if (z) {
            View view10 = this.itemView;
            if (view10 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.bpz);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
            }
            C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
            if (c20647415k5.enableElderMode()) {
                View view11 = this.itemView;
                if (view11 != null) {
                    C20647315k4.LIZLLL(view11, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 123, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                }
                TextView textView5 = this.k;
                if (textView5 != null) {
                    C20647315k4.LIZJ(textView5, Float.valueOf(18.0f));
                }
                CircleImageView circleImageView2 = this.j;
                if (circleImageView2 != null) {
                    C20647315k4.LIZLLL(circleImageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                TextView textView6 = this.l;
                if (textView6 != null) {
                    C20647315k4.LIZJ(textView6, Float.valueOf(13.0f));
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                View view12 = this.o;
                if (view12 != null) {
                    C20647315k4.LIZLLL(view12, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                DuxCheckBox duxCheckBox3 = this.p;
                if (duxCheckBox3 != null) {
                    duxCheckBox3.setSize(1);
                }
                View view13 = this.q;
                if (view13 != null) {
                    C20647315k4.LIZLLL(view13, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
            } else {
                float bigFontScale = c20647415k5.getBigFontScale();
                if (bigFontScale == 1.15f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (c20647415k5.LIZ()) {
                        View view14 = this.itemView;
                        if (view14 != null) {
                            C20647315k4.LIZLLL(view14, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                    } else {
                        View view15 = this.itemView;
                        if (view15 != null) {
                            C20647315k4.LIZLLL(view15, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 109, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                        CircleImageView circleImageView3 = this.j;
                        if (circleImageView3 != null) {
                            C20647315k4.LIZLLL(circleImageView3, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                    }
                    TextView textView7 = this.k;
                    if (textView7 != null) {
                        C20647315k4.LIZJ(textView7, Float.valueOf(14.0f));
                    }
                    TextView textView8 = this.l;
                    if (textView8 != null) {
                        C20647315k4.LIZJ(textView8, Float.valueOf(12.0f));
                    }
                } else if (bigFontScale == 1.3f) {
                    View view16 = this.itemView;
                    if (view16 != null) {
                        C20647315k4.LIZLLL(view16, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 111, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                    }
                    TextView textView9 = this.k;
                    if (textView9 != null) {
                        C20647315k4.LIZJ(textView9, Float.valueOf(15.0f));
                    }
                    CircleImageView circleImageView4 = this.j;
                    if (circleImageView4 != null) {
                        C20647315k4.LIZLLL(circleImageView4, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                    }
                    TextView textView10 = this.l;
                    if (textView10 != null) {
                        C20647315k4.LIZJ(textView10, Float.valueOf(13.0f));
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                    }
                    View view17 = this.o;
                    if (view17 != null) {
                        C20647315k4.LIZLLL(view17, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                    }
                    DuxCheckBox duxCheckBox4 = this.p;
                    if (duxCheckBox4 != null) {
                        duxCheckBox4.setSize(1);
                    }
                    View view18 = this.q;
                    if (view18 != null) {
                        C20647315k4.LIZLLL(view18, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                    }
                }
            }
        }
        SharePanelModel sharePanelModel = this.a;
        AbstractC1069060doj abstractC1069060doj = sharePanelModel.l;
        if (abstractC1069060doj != null && (dialogFragment3 = abstractC1069060doj.LIZLLL) != null && (c1081060e852 = (C1081060e85) C1065070diI.LIZ(sharePanelModel, C1081060e85.class, null)) != null && (mutableLiveData3 = c1081060e852.d) != null) {
            mutableLiveData3.observe(dialogFragment3, new C1081590e8w(new ALambdaS908S0100000_24(this, 519)));
        }
        SharePanelModel sharePanelModel2 = this.a;
        AbstractC1069060doj abstractC1069060doj2 = sharePanelModel2.l;
        if (abstractC1069060doj2 != null && (dialogFragment2 = abstractC1069060doj2.LIZLLL) != null && (c1081060e85 = (C1081060e85) C1065070diI.LIZ(sharePanelModel2, C1081060e85.class, null)) != null && (mutableLiveData2 = c1081060e85.b) != null) {
            mutableLiveData2.observe(dialogFragment2, new C1081590e8w(new ALambdaS903S0100000_19(this, 505)));
        }
        SharePanelModel sharePanelModel3 = this.a;
        AbstractC1069060doj abstractC1069060doj3 = sharePanelModel3.l;
        if (abstractC1069060doj3 != null && (dialogFragment = abstractC1069060doj3.LIZLLL) != null && (socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(sharePanelModel3, SocialIMViewModel.class, null)) != null && (mutableLiveData = socialIMViewModel.a) != null) {
            mutableLiveData.observe(dialogFragment, new C1081590e8w(new ALambdaS903S0100000_19(this, 506)));
        }
        this.B = new InterfaceC1082350eAA() { // from class: X.0e9H
            @Override // X.InterfaceC1082350eAA
            public final void LIZ(int i, String str) {
                String strLIZIZ;
                IMContact iMContact;
                SocialFriendItemModel socialFriendItemModel = this.LIZ.s;
                if (socialFriendItemModel != null && (iMContact = socialFriendItemModel.v) != null) {
                    strLIZIZ = C1841960xvL.LIZIZ(iMContact);
                } else {
                    strLIZIZ = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, str)) {
                    FriendItemHolder friendItemHolder = this.LIZ;
                    friendItemHolder.o2(i, friendItemHolder.z, friendItemHolder.A);
                }
            }
        };
    }
}
