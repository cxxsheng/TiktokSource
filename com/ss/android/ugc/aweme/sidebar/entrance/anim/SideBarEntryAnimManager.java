package com.ss.android.ugc.aweme.sidebar.entrance.anim;

import X.AbstractC21647719h2;
import X.C085A;
import X.C0LNW;
import X.C0XOL;
import X.C0XTA;
import X.C0XTE;
import X.C0XTF;
import X.C0XUN;
import X.C0XYV;
import X.C112J;
import X.C112K;
import X.C1BN0;
import X.C853790XUo;
import X.InterfaceC1234520i7b;
import X.InterfaceC1676930tdA;
import X.InterfaceC852270XOs;
import Y.AObjectS158S0100000_20;
import Y.AObserverS250S0100000_20;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimManager;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.popview.SideBarEntryAnimTrigger;
import com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SideBarEntryAnimManager {
    public final FragmentActivity LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public C0XTA LJFF;
    public boolean LJI;

    public final void LIZ() {
        if (this.LJ) {
            PopViewManager.LIZ(SideBarEntryAnimTrigger.LIZ);
        }
    }

    public final AbstractC21647719h2 LIZIZ() {
        return (AbstractC21647719h2) this.LIZJ.getValue();
    }

    public SideBarEntryAnimManager(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 786));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 788));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 787));
        this.LIZLLL = lazy;
        C0XYV c0xyv = (C0XYV) lazy.getValue();
        AObjectS158S0100000_20 aObjectS158S0100000_20 = new AObjectS158S0100000_20(this, 130);
        c0xyv.getClass();
        c0xyv.a.observe(activity, aObjectS158S0100000_20);
        c0xyv.c.observe(activity, new AObjectS158S0100000_20(this, 131));
        c0xyv.e.observe(activity, new AObjectS158S0100000_20(this, 132));
        LIZIZ().rl1(activity, new AObserverS250S0100000_20(this, 40));
        LIZIZ().ul1(activity, new AObserverS250S0100000_20(this, 41));
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.0XUO
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    this.a.LIZ();
                }
            }, "root");
        }
    }

    public final void LIZJ(C0XTA config, final InterfaceC852270XOs interfaceC852270XOs) {
        Fragment fragmentYk1;
        InterfaceC1676930tdA mFBarContainerAbility;
        int iLIZIZ;
        int iLJIJJ;
        Bitmap.Config config2;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LJ) {
            if (interfaceC852270XOs != null) {
                interfaceC852270XOs.LIZ(SideBarEntryAnimFailReason.OTHER_ANIM_SHOWING);
            }
            String str = config.LIZ;
            String str2 = config.LIZIZ;
            int code = SideBarEntryAnimFailReason.OTHER_ANIM_SHOWING.getCode();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = "OTHER_ANIM_SHOWING".toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            SideBarMonitorHelper.LIZJ(1, code, str, str2, lowerCase);
            return;
        }
        InterfaceC852270XOs interfaceC852270XOs2 = new InterfaceC852270XOs() { // from class: X.0XOr
            @Override // X.InterfaceC852270XOs
            public final void onShowCancel() {
                String str3;
                String str4;
                this.LJI = false;
                InterfaceC852270XOs interfaceC852270XOs3 = interfaceC852270XOs;
                if (interfaceC852270XOs3 != null) {
                    interfaceC852270XOs3.onShowCancel();
                }
                C0XTA c0xta = this.LJFF;
                if (c0xta == null || (str3 = c0xta.LIZ) == null) {
                    str3 = "";
                }
                if (c0xta != null) {
                    str4 = c0xta.LIZIZ;
                } else {
                    str4 = null;
                }
                SideBarMonitorHelper.LIZJ(0, 0, str3, str4, "cancel");
                SideBarEntryAnimManager sideBarEntryAnimManager = this;
                sideBarEntryAnimManager.LJ = false;
                sideBarEntryAnimManager.LJFF = null;
            }

            @Override // X.InterfaceC852270XOs
            public final void onShowEnd() {
                String str3;
                String str4;
                this.LJI = false;
                InterfaceC852270XOs interfaceC852270XOs3 = interfaceC852270XOs;
                if (interfaceC852270XOs3 != null) {
                    interfaceC852270XOs3.onShowEnd();
                }
                C0XTA c0xta = this.LJFF;
                if (c0xta == null || (str3 = c0xta.LIZ) == null) {
                    str3 = "";
                }
                if (c0xta != null) {
                    str4 = c0xta.LIZIZ;
                } else {
                    str4 = null;
                }
                SideBarMonitorHelper.LIZJ(0, 0, str3, str4, "end");
                SideBarEntryAnimManager sideBarEntryAnimManager = this;
                sideBarEntryAnimManager.LJ = false;
                sideBarEntryAnimManager.LJFF = null;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0041 A[PHI: r3
              0x0041: PHI (r3v4 java.lang.String) = (r3v2 java.lang.String), (r3v5 java.lang.String) binds: [B:20:0x003f, B:18:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
            @Override // X.InterfaceC852270XOs
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onShowStart() {
                /*
                    r13 = this;
                    com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimManager r0 = r2
                    r8 = 1
                    r0.LJI = r8
                    X.0XOs r0 = r1
                    if (r0 == 0) goto Lc
                    r0.onShowStart()
                Lc:
                    com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimManager r1 = r2
                    X.0XTA r0 = r1.LJFF
                    java.lang.String r4 = ""
                    if (r0 == 0) goto L18
                    java.lang.String r7 = r0.LIZ
                    if (r7 != 0) goto L19
                L18:
                    r7 = r4
                L19:
                    r5 = 0
                    if (r0 == 0) goto L7a
                    java.lang.String r6 = r0.LIZIZ
                    boolean r3 = r0.LJ
                    java.lang.String r2 = r0.LJFF
                    if (r2 != 0) goto L25
                L24:
                    r2 = r4
                L25:
                    r1.getClass()
                    java.util.concurrent.ExecutorService r1 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getSerialExecutor()
                    X.0XOQ r0 = new X.0XOQ
                    r0.<init>()
                    r1.submit(r0)
                    com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimManager r0 = r2
                    X.0XTA r0 = r0.LJFF
                    if (r0 == 0) goto L3e
                    java.lang.String r3 = r0.LIZ
                    if (r3 != 0) goto L41
                L3e:
                    r3 = r4
                    if (r0 == 0) goto L43
                L41:
                    java.lang.String r5 = r0.LIZIZ
                L43:
                    java.lang.String r6 = "navigation_animation_show"
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                    if (r0 == 0) goto L55
                    java.lang.String r1 = r0.currentShowTab(r8)
                    if (r1 != 0) goto L56
                L55:
                    r1 = r4
                L56:
                    java.lang.String r0 = "enter_from"
                    r2.appendParam(r0, r1)
                    java.lang.String r0 = "biz_id"
                    r2.appendParam(r0, r3)
                    if (r5 == 0) goto L63
                    r4 = r5
                L63:
                    java.lang.String r0 = "biz_sub_id"
                    r2.appendParam(r0, r4)
                    java.util.Map r7 = r2.builder()
                    java.lang.String r8 = "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper"
                    java.lang.String r9 = "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper"
                    java.lang.String r10 = "mobEntryAnimShow"
                    java.lang.String r11 = "(Ljava/lang/String;Ljava/lang/String;)V"
                    java.lang.String r12 = "0"
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
                    return
                L7a:
                    r6 = r5
                    r3 = 1
                    goto L24
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C852260XOr.onShowStart():void");
            }

            @Override // X.InterfaceC852270XOs
            public final void LIZ(SideBarEntryAnimFailReason reason) {
                String str3;
                String str4;
                Intrinsics.checkNotNullParameter(reason, "reason");
                InterfaceC852270XOs interfaceC852270XOs3 = interfaceC852270XOs;
                if (interfaceC852270XOs3 != null) {
                    interfaceC852270XOs3.LIZ(reason);
                }
                C0XTA c0xta = this.LJFF;
                if (c0xta == null || (str3 = c0xta.LIZ) == null) {
                    str3 = "";
                }
                if (c0xta != null) {
                    str4 = c0xta.LIZIZ;
                } else {
                    str4 = null;
                }
                int code2 = reason.getCode();
                String strName = reason.name();
                Locale ROOT2 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                String lowerCase2 = strName.toLowerCase(ROOT2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                SideBarMonitorHelper.LIZJ(1, code2, str3, str4, lowerCase2);
                SideBarEntryAnimManager sideBarEntryAnimManager = this;
                sideBarEntryAnimManager.LJ = false;
                sideBarEntryAnimManager.LJFF = null;
            }
        };
        this.LJ = true;
        this.LJFF = config;
        if (config.LIZ.length() == 0 || (config.LIZJ == null && config.LIZLLL == null)) {
            interfaceC852270XOs2.LIZ(SideBarEntryAnimFailReason.PARAMS_ERROR);
            return;
        }
        String strCurrentShowTab = null;
        if (1 == 0) {
            return;
        }
        if ((ActivityStack.getTopActivity() instanceof IMainActivity) && LIZIZ().isCurrentPager("page_feed") && LIZIZ().hl1() == 0) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && (fragmentYk1 = LIZIZ().Yk1()) != null && fragmentYk1.isResumed()) {
                Fragment fragmentYk12 = LIZIZ().Yk1();
                if (fragmentYk12 != null && fragmentYk12.isVisible() && (mFBarContainerAbility = EzHomePage.INSTANCE.getMFBarContainerAbility(this.LIZ)) != null && mFBarContainerAbility.LY0() && !C853790XUo.LIZ() && !C0XUN.LIZ(this.LIZ).Yk1() && !C0XUN.LIZ(this.LIZ).Zk1() && !InnerPushService.createIInnerPushServicebyMonsterPlugin(false).isInnerPushShowing()) {
                    if (!(!PopViewManager.LJFF().isEmpty()) && !((DialogShowingManager) this.LIZIZ.getValue()).isAnyDialogShowing(true)) {
                        C0XTF style = config.LJI;
                        Intrinsics.checkNotNullParameter(style, "style");
                        if (style instanceof C0XTE) {
                            iLIZIZ = C0XOL.LIZIZ.LJIIIZ();
                        } else {
                            iLIZIZ = C0XOL.LIZIZ.LIZIZ();
                        }
                        C0XTF style2 = config.LJI;
                        Intrinsics.checkNotNullParameter(style2, "style");
                        if (style2 instanceof C0XTE) {
                            iLJIJJ = C0XOL.LIZIZ.LJIIIZ();
                        } else {
                            iLJIJJ = C0XOL.LIZIZ.LJIJJ();
                        }
                        Bitmap bitmap = config.LIZJ;
                        if (bitmap != null) {
                            float fLIZIZ = C085A.LIZIZ(iLIZIZ);
                            float fLIZIZ2 = C085A.LIZIZ(iLJIJJ);
                            int height = bitmap.getHeight();
                            int width = bitmap.getWidth();
                            Matrix matrix = new Matrix();
                            matrix.postScale(fLIZIZ / width, fLIZIZ2 / height);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, false);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            if (!bitmap.isRecycled()) {
                                bitmap.recycle();
                            }
                        } else {
                            Drawable drawable = config.LIZLLL;
                            if (drawable != null) {
                                int iLIZIZ2 = (int) C085A.LIZIZ(iLIZIZ);
                                int iLIZIZ3 = (int) C085A.LIZIZ(iLJIJJ);
                                if (drawable.getOpacity() != -1) {
                                    config2 = Bitmap.Config.ARGB_8888;
                                } else {
                                    config2 = Bitmap.Config.RGB_565;
                                }
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZIZ2, iLIZIZ3, config2);
                                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                drawable.setBounds(0, 0, iLIZIZ2, iLIZIZ3);
                                drawable.draw(canvas);
                            } else {
                                interfaceC852270XOs2.LIZ(SideBarEntryAnimFailReason.UNKNOWN);
                                return;
                            }
                        }
                        FragmentActivity fragmentActivity = this.LIZ;
                        SideBarEntryAnimTrigger sideBarEntryAnimTrigger = SideBarEntryAnimTrigger.LIZ;
                        sideBarEntryAnimTrigger.getClass();
                        PopViewManager.LJIIIIZZ(fragmentActivity, new String[]{C0LNW.LIZ(sideBarEntryAnimTrigger)}, new ALambdaS294S0300000_20(config, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, interfaceC852270XOs2, 17));
                        C112K c112k = C112J.LIZJ;
                        FragmentActivity fragmentActivity2 = this.LIZ;
                        PopViewManager.LJIIJJI(C112K.LIZ(c112k, fragmentActivity2, fragmentActivity2), sideBarEntryAnimTrigger);
                        return;
                    }
                    interfaceC852270XOs2.LIZ(SideBarEntryAnimFailReason.OTHER_POP_VIEW_SHOWING);
                    return;
                }
                interfaceC852270XOs2.LIZ(SideBarEntryAnimFailReason.ENTRANCE_IS_HIDE);
                return;
            }
        }
        interfaceC852270XOs2.LIZ(SideBarEntryAnimFailReason.NOT_IN_MAIN);
    }
}
