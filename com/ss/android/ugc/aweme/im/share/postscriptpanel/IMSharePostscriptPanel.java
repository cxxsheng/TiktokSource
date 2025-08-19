package com.ss.android.ugc.aweme.im.share.postscriptpanel;

import X.C0XNL;
import X.C1034450cuu;
import X.C1844310xz8;
import X.C1846430y2Y;
import X.C1847230y3q;
import X.C1847670y4Y;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ShareEmojiPanelComponent;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMSharePanelEnableBigEmoji;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import defpackage.v2;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes31.dex */
public final class IMSharePostscriptPanel extends ConstraintLayout {
    public final String a;
    public C1846430y2Y b;
    public C1034450cuu c;
    public DuxButton d;
    public EditText e;
    public DuxButton f;
    public DuxButton g;
    public RemoteImageView h;
    public FrameLayout i;
    public ShareEmojiPanelComponent j;
    public C1847230y3q k;
    public C1844310xz8 l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f10898m;
    public ViewStub n;
    public ViewStub o;
    public final Lazy p;

    public final boolean getEnableBigEmoji() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1844310xz8 c1844310xz8 = this.l;
        if (c1844310xz8 != null) {
            c1844310xz8.destroy();
        }
        this.l = null;
    }

    public final void P1() {
        SharePackage sharePackage;
        if (ABIMSharePanelEnableBigEmoji.LIZIZ()) {
            RemoteImageView remoteImageView = this.h;
            if (remoteImageView != null) {
                ViewExtensionsKt.LJIIJJI(remoteImageView, false);
                return;
            }
            return;
        }
        C1846430y2Y c1846430y2Y = this.b;
        if (c1846430y2Y != null && c1846430y2Y.LJFF) {
            RemoteImageView remoteImageView2 = this.h;
            if (remoteImageView2 != null) {
                ViewExtensionsKt.LJIIJJI(remoteImageView2, true);
            }
            IShareAbility share = PlatformAbility.LIZIZ.getShare();
            RemoteImageView remoteImageView3 = this.h;
            C1846430y2Y c1846430y2Y2 = this.b;
            if (c1846430y2Y2 != null) {
                sharePackage = c1846430y2Y2.LIZJ;
            } else {
                sharePackage = null;
            }
            share.setSharePanelImage(remoteImageView3, sharePackage);
        }
    }

    public final void D1() {
        EditText editText = this.e;
        if (editText != null) {
            editText.setTextSize(1, 17.0f);
        }
        DuxButton duxButton = this.f;
        if (duxButton != null) {
            duxButton.setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 51, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxButton.setTextSize(1, 17.0f);
        }
        DuxButton duxButton2 = this.d;
        if (duxButton2 != null) {
            duxButton2.setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 51, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxButton2.setTextSize(1, 17.0f);
        }
        DuxButton duxButton3 = this.g;
        if (duxButton3 != null) {
            duxButton3.setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 51, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            duxButton3.setTextSize(1, 17.0f);
        }
    }

    public final void setEditContainerHeight(int i) {
        IMExtKt.setHeight(this.f10898m, i);
    }

    public final void setSendAndCreateButtonBottomMargin(int i) {
        DuxButton duxButton = this.d;
        if (duxButton != null) {
            IMViewExtKt.setBottomMargin(duxButton, i);
        }
        DuxButton duxButton2 = this.f;
        if (duxButton2 != null) {
            IMViewExtKt.setBottomMargin(duxButton2, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMSharePostscriptPanel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "IMSharePostscriptPanel";
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 805));
    }

    public static void E1(IMSharePostscriptPanel iMSharePostscriptPanel) {
        ShareEmojiPanelComponent shareEmojiPanelComponent = iMSharePostscriptPanel.j;
        if (shareEmojiPanelComponent != null) {
            shareEmojiPanelComponent.LIZJ(false);
        }
        C1847230y3q c1847230y3q = iMSharePostscriptPanel.k;
        if (c1847230y3q != null && c1847230y3q.LIZLLL) {
            KeyboardUtils.dismissKeyboard(c1847230y3q.LIZ.LIZIZ);
        }
    }

    public final void H1(String str) {
        int size;
        List<IMContact> listZk1;
        SharePackage sharePackage;
        Bundle extras;
        String string;
        Set<String> set = C1847670y4Y.LIZ;
        C1846430y2Y c1846430y2Y = this.b;
        String str2 = "";
        if (c1846430y2Y != null && (sharePackage = c1846430y2Y.LIZJ) != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString("enter_from", "")) != null) {
            str2 = string;
        }
        C1034450cuu c1034450cuu = this.c;
        if (c1034450cuu != null && (listZk1 = c1034450cuu.Zk1()) != null) {
            size = listZk1.size();
        } else {
            size = 0;
        }
        C1847670y4Y.LJFF(1, str2, str, size, Boolean.TRUE);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.postscriptpanel.IMSharePostscriptPanel", "com_ss_android_ugc_aweme_im_share_postscriptpanel_IMSharePostscriptPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void I1(String str, boolean z) {
        SharePackage sharePackage;
        Set<String> set = C1847670y4Y.LIZ;
        C1846430y2Y c1846430y2Y = this.b;
        List<IMContact> listZk1 = null;
        if (c1846430y2Y != null) {
            sharePackage = c1846430y2Y.LIZJ;
        } else {
            sharePackage = null;
        }
        C1034450cuu c1034450cuu = this.c;
        if (c1034450cuu != null) {
            listZk1 = c1034450cuu.Zk1();
        }
        C1847670y4Y.LJII(z, 4, sharePackage, str, null, listZk1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L1(com.ss.android.ugc.aweme.feed.model.Aweme r22, java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.postscriptpanel.IMSharePostscriptPanel.L1(com.ss.android.ugc.aweme.feed.model.Aweme, java.util.List, boolean):void");
    }
}
