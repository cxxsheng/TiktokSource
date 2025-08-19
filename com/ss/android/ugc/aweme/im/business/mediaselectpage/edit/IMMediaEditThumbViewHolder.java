package com.ss.android.ugc.aweme.im.business.mediaselectpage.edit;

import X.C0XNL;
import X.C1707880uR5;
import X.C1740710vI2;
import X.C574150MXa;
import Y.ACListenerS50S0100000_13;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMMediaEditThumbViewHolder extends C574150MXa<MediaModel> {
    public static final /* synthetic */ int j = 0;
    public final IMMediaEditViewModel a;
    public final int b;
    public MediaModel c;
    public RemoteImageView d;
    public DmtTextView e;
    public ImageView f;
    public View g;
    public View h;
    public View i;

    @Override // X.C574150MXa
    public final void j2() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS50S0100000_13(this, 168));
        View view = this.i;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditThumbViewHolder$initListeners$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, IMMediaEditThumbViewHolder$initListeners$2.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(IMMediaEditThumbViewHolder$initListeners$2 iMMediaEditThumbViewHolder$initListeners$2, View view2) {
                    String simpleName;
                    IMMediaEditThumbViewHolder iMMediaEditThumbViewHolder = iMMediaEditThumbViewHolder$initListeners$2.a;
                    MediaModel mediaModel = iMMediaEditThumbViewHolder.c;
                    if (mediaModel != null) {
                        iMMediaEditThumbViewHolder.a.Bl1(mediaModel, false, AFLambdaS365S0000000_12.get$arr$(365));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(iMMediaEditThumbViewHolder$initListeners$2.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.edi.IMMediaEditThumbViewHolder$initListeners$2", "com_ss_android_ugc_aweme_im_business_mediaselectpage_edit_IMMediaEditThumbViewHolder$initListeners$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // X.C574150MXa
    public final void k2() {
        Object objH2 = h2(R.id.b3);
        Intrinsics.checkNotNullExpressionValue(objH2, "findViewById(...)");
        this.d = (RemoteImageView) objH2;
        Object objH22 = h2(R.id._2kn_res_0x7f0ab9b9);
        Intrinsics.checkNotNullExpressionValue(objH22, "findViewById(...)");
        this.e = (DmtTextView) objH22;
        Object objH23 = h2(R.id._35j_res_0x7f0ac354);
        Intrinsics.checkNotNullExpressionValue(objH23, "findViewById(...)");
        this.g = (View) objH23;
        Object objH24 = h2(R.id.mw_);
        Intrinsics.checkNotNullExpressionValue(objH24, "findViewById(...)");
        this.f = (ImageView) objH24;
        Object objH25 = h2(R.id._382_res_0x7f0ac3e1);
        Intrinsics.checkNotNullExpressionValue(objH25, "findViewById(...)");
        this.h = (View) objH25;
        this.i = (View) h2(R.id.j8__res_0x7f0a4559);
    }

    public final void l2(MediaModel data) {
        String string;
        Intrinsics.checkNotNullParameter(data, "data");
        this.c = data;
        MediaHelper.LIZ(MediaHelper.INSTANCE, data, false, false, new ALambdaS486S0200000_13(this, data, 83), 4);
        boolean z = true;
        View view = null;
        if (data.isVideo()) {
            DmtTextView dmtTextView = this.e;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLength");
                dmtTextView = null;
            }
            Long lValueOf = Long.valueOf(data.getDuration());
            if (lValueOf != null) {
                lValueOf.longValue();
                int iLongValue = (int) (lValueOf.longValue() / 1000);
                int i = iLongValue / 60;
                int i2 = iLongValue % 60;
                StringBuilder sb = new StringBuilder();
                if (i == 0) {
                    sb.append("00");
                } else if (i >= 0 && i < 10) {
                    sb.append("0");
                    sb.append(i);
                } else {
                    sb.append(i);
                }
                sb.append(Constants.COLON_SEPARATOR);
                if (i2 == 0) {
                    sb.append("00");
                } else if (i2 >= 0 && i2 < 10) {
                    sb.append("0");
                    sb.append(i2);
                } else {
                    sb.append(i2);
                }
                string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                string = "";
            }
            dmtTextView.setText(string);
            DmtTextView dmtTextView2 = this.e;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLength");
                dmtTextView2 = null;
            }
            dmtTextView2.setVisibility(0);
            View view2 = this.h;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vLayer");
                view2 = null;
            }
            view2.setBackgroundResource(R.drawable.im_media_video_time_layer);
            View view3 = this.h;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vLayer");
                view3 = null;
            }
            view3.setVisibility(0);
        } else {
            DmtTextView dmtTextView3 = this.e;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLength");
                dmtTextView3 = null;
            }
            dmtTextView3.setVisibility(8);
            View view4 = this.h;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vLayer");
                view4 = null;
            }
            view4.setVisibility(8);
            View view5 = this.h;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vLayer");
                view5 = null;
            }
            view5.setBackgroundResource(0);
        }
        if (data.getEdited()) {
            ImageView imageView = this.f;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEdit");
                imageView = null;
            }
            imageView.setImageResource(R.drawable.im_media_edit_flag);
            ImageView imageView2 = this.f;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEdit");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
        } else {
            ImageView imageView3 = this.f;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEdit");
                imageView3 = null;
            }
            imageView3.setVisibility(8);
            ImageView imageView4 = this.f;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivEdit");
                imageView4 = null;
            }
            imageView4.setImageResource(0);
        }
        MediaModel value = this.a.El1().getValue();
        if (value == null || value.getId() != data.getId()) {
            z = false;
        }
        if (z) {
            View view6 = this.g;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vBorder");
                view6 = null;
            }
            view6.setVisibility(0);
            View view7 = this.g;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vBorder");
            } else {
                view = view7;
            }
            view.setBackgroundResource(R.drawable.im_edit_chosen_border);
        } else {
            View view8 = this.g;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vBorder");
                view8 = null;
            }
            view8.setVisibility(8);
            View view9 = this.g;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vBorder");
            } else {
                view = view9;
            }
            view.setBackgroundResource(0);
        }
        View view10 = this.i;
        if (view10 != null) {
            C1707880uR5.LIZLLL(view10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMediaEditThumbViewHolder(View itemView, IMMediaEditViewModel viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = (int) UIUtils.dip2Px(C1740710vI2.LIZIZ(), 56.0f);
    }
}
