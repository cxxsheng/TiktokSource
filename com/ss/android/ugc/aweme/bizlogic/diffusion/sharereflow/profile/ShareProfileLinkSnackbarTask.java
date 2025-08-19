package com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.profile;

import X.AbstractC19823812aX;
import X.AbstractC21647719h2;
import X.C0G0D;
import X.C1018403rn;
import X.C112J;
import X.C1489305lY;
import X.C1BSL;
import X.C20692615rN;
import X.C2082007yx;
import X.C556350Ll8;
import X.C565630M0g;
import X.InterfaceC2285111EPq;
import android.util.TypedValue;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.PublishLandingHomeService;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class ShareProfileLinkSnackbarTask extends AbstractC19823812aX<PopupWindow> {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 111));

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public final void LJFF(String str) {
        RelationLog.i("ShareProfileLinkSnackbarTask", str);
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        User user;
        FragmentActivity fragmentActivityLIZJ;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        C2082007yx c2082007yx = (C2082007yx) this.b.getValue();
        if (c2082007yx != null && (user = c2082007yx.LIZ) != null && (fragmentActivityLIZJ = context.LIZJ()) != null) {
            C556350Ll8 c556350Ll8 = C556350Ll8.LIZ;
            final C1018403rn c1018403rn = new C1018403rn(fragmentActivityLIZJ, context.LIZIZ, user);
            c556350Ll8.getClass();
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            final DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(c1018403rn.LIZ, new NoticeBiz() { // from class: X.15ws
            });
            builder.setLeftIconAttrs(new ALambdaS885S0100000_1(c1018403rn, 61));
            builder.setCloseLastNotice(true);
            builder.setLeftTextAttrs(AFLambdaS401S0000000_42.get$arr$(18));
            builder.setRightTextAttrs(new ALambdaS515S0200000_42(c1018403rn, builder, 35));
            builder.setDuration(C20692615rN.LIZ().LIZ());
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.15rL
                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    C2264311DdC.LIZIZ.LJIILL().LIZJ(builder.getPopupNoticeDelegate(), true);
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    InterfaceC19335410dx interfaceC19335410dxLJIILL = C2264311DdC.LIZIZ.LJIILL();
                    final DuxPopupNotice.Builder builder2 = builder;
                    final C1018403rn c1018403rn2 = c1018403rn;
                    interfaceC19335410dxLJIILL.LIZIZ(new C11AN() { // from class: X.15rM
                        @Override // X.C11AN
                        public final boolean LIZIZ() {
                            return true;
                        }

                        @Override // X.C11AN
                        public final Object LIZ() {
                            return builder2.getPopupNoticeDelegate();
                        }

                        @Override // X.C11AN
                        public final LifecycleOwner getLifecycleOwner() {
                            return c1018403rn2.LIZIZ;
                        }

                        @Override // X.C11AN
                        public final void hide() {
                            DuxPopupNotice popupNoticeDelegate = builder2.getPopupNoticeDelegate();
                            if (popupNoticeDelegate != null) {
                                popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                            }
                        }
                    });
                    C556350Ll8 c556350Ll82 = C556350Ll8.LIZ;
                    String uid = c1018403rn.LIZJ.getUid();
                    c556350Ll82.getClass();
                    C556350Ll8.LIZ("show", uid);
                }
            });
            C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
            if (iMPFPageAbility != null) {
                boolValueOf = Boolean.valueOf(iMPFPageAbility.Vz(true, false, false));
            } else {
                boolValueOf = null;
            }
            if (!C0G0D.LIZLLL(boolValueOf)) {
                builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            DuxPopupNotice duxPopupNoticeBuild = builder.build();
            duxPopupNoticeBuild.show();
            Object objOriginImpl = duxPopupNoticeBuild.originImpl();
            if (objOriginImpl instanceof PopupWindow) {
                return objOriginImpl;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        User user;
        String uid;
        ShareInfo shareInfo;
        ShareInfo shareInfo2;
        String shareUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowBySync: activity=");
        sb.append(fragmentActivityLIZJ);
        LJFF(StringBuilderCache.release(sb));
        PublishLandingHomeService.LIZ.getClass();
        PublishLandingHomeService.Companion.LIZ().LIZ();
        if (!ABManager.getInstance().getBooleanValue(true, "enable_share_link_on_profile_screen_shot", 31744, false)) {
            LJFF("canShowBySync: 未命中实验，不出");
            return false;
        }
        if (fragmentActivityLIZJ != null) {
            AbstractC21647719h2.w.getClass();
            if (C565630M0g.LIZ(fragmentActivityLIZJ).isCurrentPager("page_setting")) {
                LJFF("canShowBySync: 个人页侧边栏正在展示，不出");
                return false;
            }
        }
        C2082007yx c2082007yx = (C2082007yx) this.b.getValue();
        String shareUrl2 = null;
        if (c2082007yx != null) {
            user = c2082007yx.LIZ;
            if (user != null && (shareInfo2 = user.getShareInfo()) != null && (shareUrl = shareInfo2.getShareUrl()) != null && !StringsKt__StringsKt.isBlank(shareUrl)) {
                if (!Intrinsics.areEqual(user.getUid(), AccountProxyService.userService().getCurUser().getUid()) && user.isSecret()) {
                    LJFF("canShowBySync: 当前他人主页用户是私密账号，不出");
                    return false;
                }
                FragmentActivity fragmentActivityLIZJ2 = context.LIZJ();
                if ((fragmentActivityLIZJ2 instanceof FragmentActivity) && fragmentActivityLIZJ2 != null) {
                    FragmentManager supportFragmentManager = fragmentActivityLIZJ2.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    if (C1489305lY.LIZ(supportFragmentManager)) {
                        LJFF("canShowBySync: 当前有 DialogFragment 在 showing，不出");
                        return false;
                    }
                }
                return true;
            }
        } else {
            user = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canShowBySync: uid=");
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb2.append(uid);
        sb2.append(", shareUrl=");
        if (user != null && (shareInfo = user.getShareInfo()) != null) {
            shareUrl2 = shareInfo.getShareUrl();
        }
        sb2.append(shareUrl2);
        sb2.append(", user 不合法，不出");
        LJFF(StringBuilderCache.release(sb2));
        return false;
    }
}
