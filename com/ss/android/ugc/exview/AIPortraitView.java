package com.ss.android.ugc.exview;

import X.C0FDZ;
import X.C0XNL;
import X.C1750190vXK;
import X.C1754270vdu;
import X.C555440Ljf;
import X.C562910Lvi;
import Y.ACListenerS2S2400000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AIPortraitView extends LinearLayout {
    public static final /* synthetic */ int e = 0;
    public View a;
    public View b;
    public RemoteImageView c;
    public DuxTextView d;

    public final boolean LIZ() {
        boolean z;
        DuxTextView duxTextView = this.d;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            duxTextView = null;
        }
        CharSequence text = duxTextView.getText();
        if (text != null && text.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static void LIZIZ(UrlModel urlModel) {
        String strLJIIIZ;
        if (urlModel != null) {
            try {
                strLJIIIZ = GsonUtil.LJIIIZ(urlModel);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.exv.aip", "sto1porurmod", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        } else {
            strLJIIIZ = "";
        }
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().storeDefaultAiPortraitImgUrl(strLJIIIZ);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.exv.aip", "com_ss_android_ugc_exview_AIPortraitView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIPortraitView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1679, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._g_res_0x7f0a0681);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._b_res_0x7f0a067c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._h_res_0x7f0a0682);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._c_res_0x7f0a067d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, kotlin.jvm.functions.Function0 r21, boolean r22) {
        /*
            r16 = this;
            java.lang.String r0 = "defaultContent"
            r6 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "hasPortraitContent"
            r7 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            java.lang.String r1 = r0.getDefaultAiPortraitImgUrl()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            java.lang.Integer r9 = r0.getDefaultAiPortraitGender()
            r5 = r16
            if (r1 == 0) goto L2d
            int r0 = r1.length()
            if (r0 != 0) goto L45
        L2d:
            if (r9 == 0) goto L38
            int r0 = r9.intValue()
            if (r0 == 0) goto L38
            if (r1 == 0) goto L60
            goto L45
        L38:
            r7 = 0
            r11 = 0
            r14 = 254(0xfe, float:3.56E-43)
            r8 = r7
            r9 = r7
            r10 = r7
            r12 = r7
            r13 = r7
            LIZJ(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        L45:
            int r0 = r1.length()     // Catch: java.lang.Exception -> L54
            if (r0 == 0) goto L60
            java.lang.Class<com.ss.android.ugc.aweme.base.model.UrlModel> r0 = com.ss.android.ugc.aweme.base.model.UrlModel.class
            java.lang.Object r8 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LIZ(r1, r0)     // Catch: java.lang.Exception -> L54
            com.ss.android.ugc.aweme.base.model.UrlModel r8 = (com.ss.android.ugc.aweme.base.model.UrlModel) r8     // Catch: java.lang.Exception -> L54
            goto L61
        L54:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.exv.aip"
            java.lang.String r2 = "ucon2fca"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L60:
            r8 = 0
        L61:
            r14 = 0
            r15 = 128(0x80, float:1.794E-43)
            r12 = r22
            r13 = r21
            r11 = r20
            r10 = r19
            r6 = r5
            LIZJ(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.exview.AIPortraitView.LIZLLL(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, boolean):void");
    }

    public static void LIZJ(AIPortraitView aIPortraitView, String content, UrlModel urlModel, Integer num, String str, String str2, boolean z, Function0 function0, Map map, int i) {
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        int i3;
        List<String> urlList;
        List<String> urlList2;
        Map map2 = map;
        String str3 = str2;
        String str4 = str;
        Function0 function02 = function0;
        UrlModel urlModel2 = urlModel;
        View view = null;
        if ((i & 2) != 0) {
            urlModel2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        if ((i & 64) != 0) {
            function02 = null;
        }
        if ((i & 128) != 0) {
            map2 = null;
        }
        aIPortraitView.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        DuxTextView duxTextView = aIPortraitView.d;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            duxTextView = null;
        }
        duxTextView.setText(content);
        DuxTextView duxTextView2 = aIPortraitView.d;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            duxTextView2 = null;
        }
        if (content.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ViewExtensionsKt.LJIIJJI(duxTextView2, z2);
        DuxTextView duxTextView3 = aIPortraitView.d;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            duxTextView3 = null;
        }
        Resources resources = aIPortraitView.getContext().getResources();
        if (z) {
            i2 = R.color.__res_0x7f060f50;
        } else {
            i2 = R.color.__res_0x7f06028c;
        }
        duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2));
        if (urlModel2 != null && (urlList2 = urlModel2.getUrlList()) != null && !urlList2.isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3 || (num != null && num.intValue() != 0)) {
            RemoteImageView remoteImageView = aIPortraitView.c;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
                remoteImageView = null;
            }
            remoteImageView.setVisibility(0);
            View view2 = aIPortraitView.b;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatarViewContainer");
                view2 = null;
            }
            view2.setVisibility(0);
            if (urlModel2 != null && (urlList = urlModel2.getUrlList()) != null && !urlList.isEmpty()) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z4) {
                RemoteImageView remoteImageView2 = aIPortraitView.c;
                if (remoteImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
                    remoteImageView2 = null;
                }
                int iLIZ = C0FDZ.LIZ(20);
                int iLIZ2 = C0FDZ.LIZ(20);
                if (remoteImageView2 != null) {
                    if (C562910Lvi.LIZ(urlModel2)) {
                        ImFrescoHelper.LIZ.getClass();
                        ImFrescoHelper.LJI(remoteImageView2, "ImFrescoHelper.bindAvatar1", iLIZ, iLIZ2);
                    } else {
                        C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cause_");
                        sb.append("ImFrescoHelper.bindAvatar1");
                        c555440Ljf.LIZ(StringBuilderCache.release(sb));
                        c555440Ljf.LIZ.setUrlModel(urlModel2);
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LJFF = iLIZ;
                        frescoLoadParams.LJI = iLIZ2;
                        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                        FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                        frescoLoadParams2.LJJI = true;
                        ImFrescoHelper.loadFresco(frescoLoadParams2);
                    }
                }
            } else if (num != null) {
                RemoteImageView remoteImageView3 = aIPortraitView.c;
                if (remoteImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
                    remoteImageView3 = null;
                }
                C555440Ljf c555440Ljf2 = new C555440Ljf(remoteImageView3);
                c555440Ljf2.LIZ.LJFF = C0FDZ.LIZ(20);
                c555440Ljf2.LIZ.LJI = C0FDZ.LIZ(20);
                int iIntValue = num.intValue();
                FrescoLoadParams frescoLoadParams3 = c555440Ljf2.LIZ;
                frescoLoadParams3.LJ = iIntValue;
                ImFrescoHelper.loadFresco(frescoLoadParams3);
            }
            Resources resources2 = aIPortraitView.getContext().getResources();
            if (z) {
                i3 = R.drawable.im_ic_arrow_right_light_3x;
            } else {
                i3 = R.drawable.im_ic_arrow_right_gray;
            }
            Drawable drawable = resources2.getDrawable(i3);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            DuxTextView duxTextView4 = aIPortraitView.d;
            if (duxTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                duxTextView4 = null;
            }
            View view3 = null;
            duxTextView4.setCompoundDrawables(null, null, drawable, null);
            View view4 = aIPortraitView.a;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            } else {
                view3 = view4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS2S2400000_2(view3, function02, aIPortraitView, str4, str3, map2, 2));
            return;
        }
        View view5 = aIPortraitView.a;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            view5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new View.OnClickListener() { // from class: X.04iQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                ViewEventTracker.onViewClick(view6);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view6);
                } else {
                    OperateMonitor.onClick(view6, ViewOnClickListenerC1215104iQ.class.getName());
                    LIZ(this, view6);
                }
            }

            public static void LIZ(ViewOnClickListenerC1215104iQ viewOnClickListenerC1215104iQ, View view6) {
                String simpleName;
                viewOnClickListenerC1215104iQ.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC1215104iQ.toString());
                        sb2.append(',');
                        if (view6 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view6.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.exv.AIPortraitView$updateContent$2", "com_ss_android_ugc_exview_AIPortraitView$updateContent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        DuxTextView duxTextView5 = aIPortraitView.d;
        if (duxTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            duxTextView5 = null;
        }
        duxTextView5.setCompoundDrawables(null, null, null, null);
        RemoteImageView remoteImageView4 = aIPortraitView.c;
        if (remoteImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            remoteImageView4 = null;
        }
        remoteImageView4.setVisibility(8);
        View view6 = aIPortraitView.b;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarViewContainer");
        } else {
            view = view6;
        }
        view.setVisibility(8);
    }
}
