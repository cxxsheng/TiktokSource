package com.ss.android.ugc.aweme.luckycat.ui;

import X.AbstractC1141970fiK;
import X.AbstractC1145400fnr;
import X.C0WGD;
import X.C0WGM;
import X.C0WJ2;
import X.C1142530fjE;
import X.C1143180fkH;
import X.C1143340fkX;
import X.C1145390fnq;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.BaseBinderDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.PolarisUtilsKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class NewInviteCodeDialog extends BaseBinderDialog<C1145390fnq> implements DialogInterface.OnShowListener, C0WGM {
    public static final C1143340fkX Companion = new Object() { // from class: X.0fkX
    };
    public C0WGD callback;
    public final Activity ctx;
    public C1145390fnq data;
    public C0WJ2 mDialogInfo;
    public final IGoldBoosterDialog mIGoldBoosterDialog;
    public AbstractC1141970fiK<C1145390fnq> viewBinder;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public C1145390fnq getData() {
        return this.data;
    }

    private final boolean isViewValid() {
        return !this.ctx.isFinishing();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        PolarisUtilsKt.LIZ(new ALambdaS856S0100000_25(this, 228));
    }

    public final void onRealDismiss() {
        AbstractC1141970fiK<C1145390fnq> viewBinder = getViewBinder();
        if (viewBinder != null) {
            viewBinder.LIZLLL(this);
        }
        super.dismiss();
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public AbstractC1141970fiK<C1145390fnq> getViewBinder() {
        Integer numValueOf;
        AbstractC1141970fiK<C1145390fnq> abstractC1141970fiK = this.viewBinder;
        if (abstractC1141970fiK != null) {
            return abstractC1141970fiK;
        }
        C1145390fnq data = getData();
        AbstractC1145400fnr<C1145390fnq> abstractC1145400fnr = null;
        if (data != null && (numValueOf = Integer.valueOf(data.LJIIIZ())) != null) {
            if (numValueOf.intValue() == 0) {
                abstractC1145400fnr = new AbstractC1145400fnr<C1145390fnq>(this) { // from class: X.0fnp
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "dialog");
                    }

                    @Override // X.AbstractC1141970fiK
                    public final void LIZ(Object obj) {
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                        C1145390fnq c1145390fnq = (C1145390fnq) obj;
                        View viewLJIIIIZZ = LJIIIIZZ(C1142530fjE.LJ);
                        if (viewLJIIIIZZ != null) {
                            if (c1145390fnq != null) {
                                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id._0xs_res_0x7f0aaf36);
                                if (imageView != null) {
                                    imageView.setVisibility(0);
                                }
                                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id._0xs_res_0x7f0aaf36);
                                if (imageView2 != null) {
                                    imageView2.setImageResource(R.drawable.__res_0x7f0823a6);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7t);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7u);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                                }
                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7t);
                                if (textView != null) {
                                    textView.setText(c1145390fnq.LIZ());
                                }
                                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7u);
                                if (textView2 != null) {
                                    textView2.setText(c1145390fnq.LJIIL());
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.jf4);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.fns);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                                }
                                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7q);
                                if (textView3 != null) {
                                    textView3.setText(c1145390fnq.LJIIJJI());
                                }
                                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7q);
                                if (textView4 != null) {
                                    textView4.setTextSize(1, 16.0f);
                                }
                                if (StringUtilsKt.isNonNullOrEmpty(c1145390fnq.LIZIZ())) {
                                    ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.avatar);
                                    if (imageView3 != null) {
                                        imageView3.setVisibility(0);
                                    }
                                    FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.avatar), c1145390fnq.LIZIZ());
                                } else {
                                    ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.avatar);
                                    if (imageView4 != null) {
                                        imageView4.setVisibility(8);
                                    }
                                }
                                TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l67);
                                if (textView5 != null) {
                                    textView5.setText(c1145390fnq.LIZJ());
                                }
                                LJIIIZ(viewLJIIIIZZ, c1145390fnq.LJFF());
                            }
                            Window window = this.LIZ.getWindow();
                            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.invalidate();
                            }
                            Window window2 = this.LIZ.getWindow();
                            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.requestLayout();
                            }
                        }
                    }
                };
            } else if (numValueOf.intValue() == 1) {
                abstractC1145400fnr = new AbstractC1145400fnr<C1145390fnq>(this) { // from class: X.0fno
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "dialog");
                    }

                    @Override // X.AbstractC1141970fiK
                    public final void LIZ(Object obj) {
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                        C1145390fnq c1145390fnq = (C1145390fnq) obj;
                        View viewLJIIIIZZ = LJIIIIZZ(C1142530fjE.LJ);
                        if (viewLJIIIIZZ != null) {
                            if (c1145390fnq != null) {
                                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id._0xs_res_0x7f0aaf36);
                                if (imageView != null) {
                                    imageView.setVisibility(0);
                                }
                                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id._0xs_res_0x7f0aaf36);
                                if (imageView2 != null) {
                                    imageView2.setImageResource(R.drawable.__res_0x7f082310);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7t);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7u);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                                }
                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7t);
                                if (textView != null) {
                                    textView.setText(c1145390fnq.LIZ());
                                }
                                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7u);
                                if (textView2 != null) {
                                    textView2.setText(c1145390fnq.LJIIL());
                                }
                                if (StringUtilsKt.isNonNullOrEmpty(c1145390fnq.LJ())) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.jf4);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                                    }
                                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.jf4);
                                    if (textView3 != null) {
                                        textView3.setText(c1145390fnq.LJ());
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.jf4);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS26S0200000_13(this, c1145390fnq, 93));
                                    }
                                } else {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.jf4);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
                                    }
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.fns);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
                                }
                                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7q);
                                if (textView4 != null) {
                                    textView4.setText(c1145390fnq.LJIIJJI());
                                }
                                TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7q);
                                if (textView5 != null) {
                                    textView5.setTextSize(1, 16.0f);
                                }
                                if (StringUtilsKt.isNonNullOrEmpty(c1145390fnq.LIZIZ())) {
                                    ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.avatar);
                                    if (imageView3 != null) {
                                        imageView3.setVisibility(0);
                                    }
                                    FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.avatar), c1145390fnq.LIZIZ());
                                } else {
                                    ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.avatar);
                                    if (imageView4 != null) {
                                        imageView4.setVisibility(8);
                                    }
                                }
                                TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l67);
                                if (textView6 != null) {
                                    textView6.setText(c1145390fnq.LIZJ());
                                }
                                LJIIIZ(viewLJIIIIZZ, c1145390fnq.LJFF());
                            }
                            Window window = this.LIZ.getWindow();
                            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.invalidate();
                            }
                            Window window2 = this.LIZ.getWindow();
                            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.requestLayout();
                            }
                        }
                    }
                };
            } else if (numValueOf.intValue() == 2) {
                abstractC1145400fnr = new AbstractC1145400fnr<C1145390fnq>(this) { // from class: X.0fnn
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "dialog");
                    }

                    @Override // X.AbstractC1141970fiK
                    public final void LIZ(Object obj) {
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                        C1145390fnq c1145390fnq = (C1145390fnq) obj;
                        View viewLJIIIIZZ = LJIIIIZZ(C1142530fjE.LJ);
                        if (viewLJIIIIZZ != null) {
                            if (c1145390fnq != null) {
                                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id._0xs_res_0x7f0aaf36);
                                if (imageView != null) {
                                    imageView.setVisibility(8);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7t);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7u);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.jf4);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                                }
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.fns);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                                }
                                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.fns);
                                if (textView != null) {
                                    textView.setText(c1145390fnq.LJIIJ());
                                }
                                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7q);
                                if (textView2 != null) {
                                    textView2.setText(c1145390fnq.LJIIJJI());
                                }
                                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l7q);
                                if (textView3 != null) {
                                    textView3.setTextSize(1, 18.0f);
                                }
                                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.avatar);
                                if (imageView2 != null) {
                                    imageView2.setVisibility(8);
                                }
                                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.l67);
                                if (textView4 != null) {
                                    textView4.setText(c1145390fnq.LIZJ());
                                }
                                LJIIIZ(viewLJIIIIZZ, c1145390fnq.LJFF());
                            }
                            Window window = this.LIZ.getWindow();
                            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.invalidate();
                            }
                            Window window2 = this.LIZ.getWindow();
                            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.requestLayout();
                            }
                        }
                    }
                };
            }
        }
        this.viewBinder = abstractC1145400fnr;
        return abstractC1145400fnr;
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public void setData(C1145390fnq c1145390fnq) {
        this.data = c1145390fnq;
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public void setViewBinder(AbstractC1141970fiK<C1145390fnq> abstractC1141970fiK) {
        this.viewBinder = abstractC1141970fiK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewInviteCodeDialog(Activity ctx) {
        super(ctx, R.style.__res_0x7f120830);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
        this.mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();
        this.mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.NEW_INVITE_CODE.getValue(), -1);
    }

    public final void mocEvent(String str) {
        JSONObject jSONObject = new JSONObject();
        C1145390fnq data = getData();
        JsonElement jsonElementLJIIIIZZ = null;
        if (data != null) {
            jsonElementLJIIIIZZ = data.LJIIIIZZ();
        }
        if ((jsonElementLJIIIIZZ instanceof JsonObject) && jsonElementLJIIIIZZ != null) {
            jSONObject = FastJSONObject.LIZIZ(jsonElementLJIIIIZZ);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonElementToJSONObject(...)");
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.luckycat.ui.NewInviteCodeDialog", "com.ss.android.ugc.aweme.luckycat.ui.NewInviteCodeDialog", "mocEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        C1143180fkH c1143180fkHLJII;
        String strLIZJ;
        if (!isViewValid()) {
            this.mIGoldBoosterDialog.mobShowFailureEvent("activity is finish", this.mDialogInfo, false);
            return;
        }
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
        C1145390fnq data = getData();
        if (data != null && (c1143180fkHLJII = data.LJII()) != null && (strLIZJ = c1143180fkHLJII.LIZJ()) != null) {
            mocEvent(strLIZJ);
        }
        AbstractC1141970fiK<C1145390fnq> viewBinder = getViewBinder();
        if (viewBinder != null) {
            viewBinder.LJ(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mIGoldBoosterDialog.mobTriggerEvent(null, this.mDialogInfo, false);
        View view = view(C1142530fjE.LIZIZ);
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0100000_13(this, 203));
        }
        View view2 = view(C1142530fjE.LIZJ);
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS50S0100000_13(this, 204));
        }
        setCanceledOnTouchOutside(false);
        View view3 = view(C1142530fjE.LIZ);
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new View.OnClickListener() { // from class: X.04gy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, ViewOnClickListenerC1206104gy.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1206104gy viewOnClickListenerC1206104gy, View view4) {
                    String simpleName;
                    viewOnClickListenerC1206104gy.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1206104gy.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lu.ui.NewInviteCodeDialog$onCreate$3", "com_ss_android_ugc_aweme_luckycat_ui_NewInviteCodeDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view4 = view(C1142530fjE.LJ);
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS50S0100000_13(this, 205));
        }
        setOnShowListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    @Override // X.C0WGM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initDialog(X.C0WGE r7, X.C0WGD r8) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L4
            goto L6
        L4:
            r1 = r5
            goto L10
        L6:
            org.json.JSONObject r1 = r7.LIZJ     // Catch: org.json.JSONException -> L1a
            if (r1 == 0) goto L4
            java.lang.String r0 = "popup_data"
            java.lang.String r1 = r1.optString(r0)     // Catch: org.json.JSONException -> L1a
        L10:
            java.lang.Class<X.0fnq> r0 = X.C1145390fnq.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: org.json.JSONException -> L1a
            X.0fnq r0 = (X.C1145390fnq) r0     // Catch: org.json.JSONException -> L1a
            r5 = r0
            goto L26
        L1a:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.lu.ui.new88"
            java.lang.String r0 = "indi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L26:
            r6.setData(r5)
            r6.callback = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.luckycat.ui.NewInviteCodeDialog.initDialog(X.0WGE, X.0WGD):void");
    }
}
