package com.ss.android.ugc.aweme.im.sparktoyguide;

import X.C0FF8;
import X.C15L6;
import X.C15L7;
import X.C1750190vXK;
import X.C1866710yZG;
import X.C537801wT;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.button.MaterialButton;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discovery.service.DuoshanViewBgSize;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.sparktoyguide.GuideCommonKt;
import com.ss.android.ugc.aweme.im.sparktoyguide.IMMayaGuideRewardPopupSettings;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS218S1100000_42;
import kotlin.jvm.internal.ALambdaS90S1200000_8;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GuideRewardPopupKt {
    public static final void LIZIZ(final C15L6 c15l6, final Function1<? super Boolean, Unit> function1) {
        final Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null) {
            final C15L7 c15l7 = new C15L7();
            C537801wT.LIZIZ(new Runnable() { // from class: X.15L8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(validTopActivity);
                    duxAlertDialogBuilder.customButton(new StyleController() { // from class: X.03p4
                        @Override // com.bytedance.dux.dialog.alert.StyleController
                        public final void attachToDialog(DuxAlertDialog dialog) {
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                        }

                        @Override // com.bytedance.dux.dialog.alert.StyleController
                        public final void attachToParent(Context context, FrameLayout parent) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            parent.setVisibility(8);
                        }
                    });
                    final C15L6 c15l62 = c15l6;
                    final C15L7 c15l72 = c15l7;
                    duxAlertDialogBuilder.body(new StyleController() { // from class: X.15L5
                        @Override // com.bytedance.dux.dialog.alert.StyleController
                        public final void attachToDialog(DuxAlertDialog dialog) {
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                        }

                        @Override // com.bytedance.dux.dialog.alert.StyleController
                        public final void attachToParent(Context context, FrameLayout parent) throws Throwable {
                            C1920020zxF c1920020zxF;
                            String strLIZ;
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(parent);
                            ViewExtensionFunctionsKt.setMargin(parent, 0, 0, 0, -1);
                            parent.setPadding(-1, 0, -1, -1);
                            C15L6 c15l63 = c15l62;
                            C15L7 c15l73 = c15l72;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1b93, parent, true);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kj__res_0x7f0a47b0);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cya);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zdh);
                            SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zdj);
                            SimpleDraweeView simpleDraweeView3 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zdk);
                            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zdm);
                            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zdl);
                            SimpleDraweeView simpleDraweeView4 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zdn);
                            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zdi);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zde);
                            SimpleDraweeView simpleDraweeView5 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zdg);
                            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zdf);
                            RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cu9);
                            MaterialButton materialButton = (MaterialButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sic);
                            try {
                                IMMayaGuideRewardPopupSettings.LIZ.getClass();
                                c1920020zxF = (C1920020zxF) GsonUtil.LJ(C1920020zxF.class, GsonUtil.LJIIL(((Map) IMMayaGuideRewardPopupSettings.LIZJ.getValue()).get(c15l63.LIZ)));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sparktoyguide.GuideRewardPopupKt", "cv", "java/lang/Exception", ProfileManager.VERSION);
                                IMModuleTag iMModuleTag = IMModuleTag.GuideMaya;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("parse config failed, ");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("source: ");
                                sb2.append(c15l63.LIZ);
                                sb2.append(", ");
                                sb.append(StringBuilderCache.release(sb2));
                                String strRelease = StringBuilderCache.release(sb);
                                Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
                                IMLog2.LIZLLL(iMModuleTag, strRelease, e);
                                c1920020zxF = null;
                            }
                            String strLIZIZ = null;
                            Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
                            if (fontSync == null) {
                                fontSync = Typeface.DEFAULT;
                            }
                            if (textView != null) {
                                textView.setTypeface(fontSync);
                            }
                            if (textView2 != null) {
                                textView2.setTypeface(fontSync);
                            }
                            if (textView3 != null) {
                                textView3.setTypeface(fontSync);
                            }
                            if (textView4 != null) {
                                textView4.setTypeface(fontSync);
                            }
                            if (textView5 != null) {
                                textView5.setTypeface(fontSync);
                            }
                            if (roundedFrameLayout != null) {
                                roundedFrameLayout.setRadius((int) UExKt.dp(8));
                            }
                            if (c1920020zxF != null) {
                                String strLJFF = c1920020zxF.LJFF();
                                if (strLJFF != null && textView != null) {
                                    textView.setText(strLJFF);
                                }
                                strLIZIZ = c1920020zxF.LIZIZ();
                            }
                            GuideCommonKt.LIZLLL(simpleDraweeView, strLIZIZ);
                            if (c15l63.LIZIZ) {
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                                }
                                ImFrescoHelper.LIZ(simpleDraweeView2, AccountProxyService.userService().getCurUser().getAvatarThumb(), "SparkToyGuideRewardPopup - setConfig - curUser");
                                ImFrescoHelper.LIZ(simpleDraweeView3, c15l63.LIZJ, "SparkToyGuideRewardPopup - setConfig - targetUser");
                                if (textView2 != null) {
                                    textView2.setText("你和" + c15l63.LIZLLL);
                                }
                                if (c1920020zxF != null) {
                                    String strLJ = c1920020zxF.LJ();
                                    if (strLJ != null && textView3 != null) {
                                        textView3.setText(strLJ);
                                    }
                                    String strLIZJ = c1920020zxF.LIZJ();
                                    if (strLIZJ != null) {
                                        GuideCommonKt.LIZLLL(simpleDraweeView4, strLIZJ);
                                    }
                                    String strLIZLLL = c1920020zxF.LIZLLL();
                                    if (strLIZLLL != null && textView4 != null) {
                                        textView4.setText(strLIZLLL);
                                    }
                                }
                            } else {
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                                }
                                if (c1920020zxF != null) {
                                    String strLIZJ2 = c1920020zxF.LIZJ();
                                    if (strLIZJ2 != null) {
                                        GuideCommonKt.LIZLLL(simpleDraweeView5, strLIZJ2);
                                    }
                                    String strLIZLLL2 = c1920020zxF.LIZLLL();
                                    if (strLIZLLL2 != null && textView5 != null) {
                                        textView5.setText(strLIZLLL2);
                                    }
                                }
                            }
                            if (materialButton != null) {
                                materialButton.setBackgroundTintList(null);
                                C816960VuV.LIZIZ.LIZIZ(materialButton, DuoshanViewBgSize.DEFAULT);
                            }
                            if (c1920020zxF != null && (strLIZ = c1920020zxF.LIZ()) != null && materialButton != null) {
                                materialButton.setText(strLIZ);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS926S0100000_42(c15l73, 292));
                            }
                            if (materialButton != null) {
                                ViewExtensionFunctionsKt.onDebounceClick(500L, materialButton, new ALambdaS926S0100000_42(c15l73, 291));
                            }
                        }
                    });
                    final C15L6 c15l63 = c15l6;
                    final C15L7 c15l73 = c15l7;
                    final Function1<Boolean, Unit> function12 = function1;
                    duxAlertDialogBuilder.onDismiss(new DialogInterface.OnDismissListener() { // from class: X.15L9
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            Pair[] pairArr = new Pair[4];
                            pairArr[0] = TuplesKt.to("device_id", DeviceRegisterManager.getDeviceId());
                            pairArr[1] = TuplesKt.to("user_id", AccountProxyService.userService().getCurUserId());
                            pairArr[2] = TuplesKt.to("source", c15l63.LIZ);
                            String str = c15l73.LIZ;
                            if (str == null) {
                                str = "closed_button";
                            }
                            pairArr[3] = TuplesKt.to("click_location", str);
                            C1866710yZG.LJFF("maya_landing_success_popup_click", MapsKt__MapsKt.mapOf(pairArr));
                            function12.invoke(Boolean.valueOf(c15l73.LIZIZ));
                        }
                    });
                    DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
                    c15l7.LIZJ = new WeakReference<>(duxAlertDialogBuild);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
                }
            });
            C1866710yZG.LJFF("maya_landing_success_popup_show", MapsKt__MapsKt.mapOf(TuplesKt.to("device_id", DeviceRegisterManager.getDeviceId()), TuplesKt.to("user_id", AccountProxyService.userService().getCurUserId()), TuplesKt.to("source", c15l6.LIZ)));
            String strLIZIZ = GuideCommonKt.LIZIZ(c15l6.LIZ, null, true);
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setSparkToyGuide(strLIZIZ);
        }
    }

    public static final void LIZ(String source, String targetUID, Function1<? super Boolean, Unit> runOnDismiss) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(targetUID, "targetUID");
        Intrinsics.checkNotNullParameter(runOnDismiss, "runOnDismiss");
        ALambdaS167S1100000_42 aLambdaS167S1100000_42 = new ALambdaS167S1100000_42(source, (String) runOnDismiss, (Function1<? super Boolean, Unit>) 11);
        ALambdaS218S1100000_42 aLambdaS218S1100000_42 = new ALambdaS218S1100000_42(source, (String) runOnDismiss, (Function1<? super Boolean, Unit>) 2);
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "SparkToyGuideRewardPopup - create (companion) - cache db";
        userRequestParam.LIZ = targetUID;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS90S1200000_8((Function1) aLambdaS167S1100000_42, (Function1<? super IMUser, Unit>) targetUID, (String) aLambdaS218S1100000_42, (Function0<Unit>) 3));
    }
}
