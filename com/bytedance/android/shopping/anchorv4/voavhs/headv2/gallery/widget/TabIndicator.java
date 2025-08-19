package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget;

import X.C331280Crz;
import X.C332790CuQ;
import X.C333250CvA;
import X.C357840Dtj;
import X.InterfaceC332230CtW;
import X.InterfaceC333270CvC;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TabIndicator {
    public static final int LJIILJJIL = C357840Dtj.LIZ(44);
    public static final String LJIILL = "top_right_find_same";
    public final Function0<Unit> LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public final C331280Crz LIZJ;
    public final InterfaceC332230CtW LIZLLL;
    public final InterfaceC333270CvC LJ;
    public List<C332790CuQ> LJFF;
    public ViewGroup LJI;
    public View LJII;
    public GalleryContext LJIIIIZZ;
    public ImageView LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public C333250CvA LJIIL;
    public final TabIndicator$bubbleRunnable$1 LJIILIIL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.TabIndicator$bubbleRunnable$1] */
    public TabIndicator(Function0<Unit> onClose, Function1<? super Integer, Unit> trySelectPage, C331280Crz eventManager, InterfaceC332230CtW interfaceC332230CtW, InterfaceC333270CvC interfaceC333270CvC) {
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(trySelectPage, "trySelectPage");
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        this.LIZ = onClose;
        this.LIZIZ = trySelectPage;
        this.LIZJ = eventManager;
        this.LIZLLL = interfaceC332230CtW;
        this.LJ = interfaceC333270CvC;
        this.LJFF = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIJ = true;
        this.LJIILIIL = new Runnable() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.TabIndicator$bubbleRunnable$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r18 = this;
                    r0 = r18
                    com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.TabIndicator r7 = r0.a
                    X.0CvA r6 = r7.LJIIL
                    if (r6 == 0) goto Lc6
                    android.widget.ImageView r3 = r7.LJIIIZ
                    com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext r0 = r7.LJIIIIZZ
                    r11 = 0
                    if (r0 == 0) goto Lc3
                    android.content.Context r13 = r0.LIZJ
                L11:
                    boolean r0 = r13 instanceof android.app.Activity
                    if (r0 != 0) goto L16
                    r13 = r11
                L16:
                    X.0CvC r2 = r7.LJ
                    kotlin.jvm.internal.ALambdaS838S0100000_7 r5 = new kotlin.jvm.internal.ALambdaS838S0100000_7
                    r0 = 472(0x1d8, float:6.61E-43)
                    r5.<init>(r7, r0)
                    if (r3 == 0) goto Lc6
                    if (r13 == 0) goto Lc6
                    com.bytedance.android.ec.sdk.helper.ECSPService r12 = com.bytedance.android.ec.sdk.helper.ECSPService.INSTANCE
                    java.lang.String r10 = "anchor_v4_find_similar_bubble_last_show_time"
                    r0 = -1
                    long r16 = r12.getLong(r10, r0)
                    long r0 = java.lang.System.currentTimeMillis()
                    r4 = 1000(0x3e8, float:1.401E-42)
                    long r8 = (long) r4
                    long r0 = r0 / r8
                    r8 = 0
                    int r4 = (r16 > r8 ? 1 : (r16 == r8 ? 0 : -1))
                    if (r4 <= 0) goto L47
                    long r14 = r0 - r16
                    long r8 = X.C333150Cv0.LIZJ
                    int r4 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
                    if (r4 >= 0) goto L47
                L43:
                    r4 = 0
                L44:
                    r7.LJIIJJI = r4
                    return
                L47:
                    r4 = 1
                    if (r2 == 0) goto L53
                    java.lang.String r8 = X.C333460CvV.y
                    boolean r2 = r2.checkBubbleShow(r8)
                    if (r2 != r4) goto L53
                    goto L43
                L53:
                    r12.setLong(r10, r0)
                    android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r13)
                    r0 = 2131561679(0x7f0d0ccf, float:1.8748765E38)
                    android.view.View r0 = r1.inflate(r0, r11)
                    r6.LIZIZ = r0
                    android.widget.PopupWindow r2 = new android.widget.PopupWindow
                    android.view.View r1 = r6.LIZIZ
                    r0 = -2
                    r2.<init>(r1, r0, r0, r4)
                    r6.LIZ = r2
                    r2.setTouchable(r4)
                    android.widget.PopupWindow r0 = r6.LIZ
                    r2 = 0
                    if (r0 == 0) goto L78
                    r0.setFocusable(r2)
                L78:
                    android.widget.PopupWindow r1 = r6.LIZ
                    if (r1 == 0) goto L84
                    android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
                    r0.<init>(r2)
                    r1.setBackgroundDrawable(r0)
                L84:
                    android.widget.PopupWindow r1 = r6.LIZ
                    if (r1 == 0) goto L96
                    r0 = 79
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    int r0 = X.C357840Dtj.LIZ(r0)
                    int r0 = -r0
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(r1, r3, r0, r2)
                L96:
                    android.widget.PopupWindow r0 = r6.LIZ
                    if (r0 == 0) goto L9d
                    r0.setOutsideTouchable(r4)
                L9d:
                    android.widget.PopupWindow r1 = r6.LIZ
                    if (r1 == 0) goto La9
                    X.0Cv1 r0 = new X.0Cv1
                    r0.<init>()
                    r1.setOnDismissListener(r0)
                La9:
                    android.view.View r3 = r6.LIZIZ
                    if (r3 == 0) goto Lb4
                    X.0Cv7 r2 = r6.LIZJ
                    r0 = 3000(0xbb8, double:1.482E-320)
                    t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
                Lb4:
                    android.view.View r2 = r6.LIZIZ
                    if (r2 == 0) goto L44
                    Y.ACListenerS16S0200000_2 r1 = new Y.ACListenerS16S0200000_2
                    r0 = 156(0x9c, float:2.19E-43)
                    r1.<init>(r6, r5, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
                    goto L44
                Lc3:
                    r13 = r11
                    goto L11
                Lc6:
                    r4 = 0
                    goto L44
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.TabIndicator$bubbleRunnable$1.run():void");
            }
        };
    }
}
