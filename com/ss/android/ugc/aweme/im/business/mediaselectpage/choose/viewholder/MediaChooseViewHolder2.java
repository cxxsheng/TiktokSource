package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder;

import X.C0M6U;
import X.C0M7I;
import X.C0M7L;
import X.C1407705We;
import X.C1435805cv;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C193200hz;
import X.C560700Ls9;
import X.C574150MXa;
import X.InterfaceC560750LsE;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS73S0110000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class MediaChooseViewHolder2 extends C574150MXa<MediaModel> {
    public final MediaChooseViewModel2 a;
    public RemoteImageView b;
    public View c;
    public DmtTextView d;
    public View e;
    public ImageView f;
    public DmtTextView g;
    public ImageView h;
    public MediaModel i;
    public InterfaceC560750LsE j;
    public View k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C0M6U f10534m;
    public boolean n;
    public final AObjectS151S0100000_13 o;

    public void r2(boolean z) {
    }

    public boolean q2() {
        return this.n;
    }

    public final RemoteImageView o2() {
        RemoteImageView remoteImageView = this.b;
        if (remoteImageView != null) {
            return remoteImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        return null;
    }

    public final DmtTextView p2() {
        DmtTextView dmtTextView;
        if (q2() && (dmtTextView = this.d) != null) {
            return dmtTextView;
        }
        return this.g;
    }

    @Override // X.C574150MXa
    public void j2() {
        View view = this.c;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2502));
        }
        View view2 = this.e;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 2503));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(o2(), new ACListenerS40S0100000_2(this, 2500));
        View view3 = this.k;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 2501));
        }
    }

    public final boolean m2() {
        MediaModel mediaModel = this.i;
        if (mediaModel == null) {
            return false;
        }
        MediaChooseViewModel2 mediaChooseViewModel2 = this.a;
        Context context = this.itemView.getContext();
        mediaChooseViewModel2.getClass();
        if (MediaChooseViewModel2.xl1(mediaModel)) {
            MediaChooseViewModel2.Cl1(context);
            return false;
        }
        MediaChooseViewModel2 mediaChooseViewModel22 = this.a;
        Context context2 = this.itemView.getContext();
        mediaChooseViewModel22.getClass();
        if (MediaChooseViewModel2.ll1(mediaModel, context2)) {
            return false;
        }
        return true;
    }

    public final void onAttachedToWindow() {
        LifecycleOwner lifecycleOwnerI2;
        if (C193200hz.LIZ) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            lifecycleOwnerI2 = ViewTreeLifecycleOwner.get(itemView);
            if (lifecycleOwnerI2 == null) {
                lifecycleOwnerI2 = i2();
            }
            this.a.ul1().observe(lifecycleOwnerI2, this.o);
            v2();
        }
        lifecycleOwnerI2 = i2();
        if (lifecycleOwnerI2 != null) {
            this.a.ul1().observe(lifecycleOwnerI2, this.o);
        }
        v2();
    }

    public final void t2() {
        int i;
        int i2;
        MediaModel mediaModel = this.i;
        if (mediaModel != null) {
            this.l = true;
            boolean z = !this.a.wl1(mediaModel);
            this.a.Bl1(mediaModel, z, new ALambdaS73S0110000_2(z, this, 1));
            u2(this.i, z);
            boolean zIsVideo = mediaModel.isVideo();
            Context context = this.itemView.getContext();
            if (zIsVideo) {
                i = R.string.__res_0x7f113b2f;
            } else {
                i = R.string.__res_0x7f1142fe;
            }
            String string = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Context context2 = this.itemView.getContext();
            if (z) {
                i2 = R.string.__res_0x7f114930;
            } else {
                i2 = R.string.__res_0x7f11455e;
            }
            String string2 = context2.getString(i2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            View view = this.itemView;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(getLayoutPosition() + 1);
            sb.append(", ");
            sb.append(string2);
            C1435805cv.LIZ(view, StringBuilderCache.release(sb));
        }
    }

    @Override // X.C574150MXa
    public void k2() {
        Object objH2 = h2(R.id.b3);
        Intrinsics.checkNotNullExpressionValue(objH2, "findViewById(...)");
        RemoteImageView remoteImageView = (RemoteImageView) objH2;
        Intrinsics.checkNotNullParameter(remoteImageView, "<set-?>");
        this.b = remoteImageView;
        this.k = (View) h2(R.id.k9t);
        this.c = (View) h2(R.id.og4);
        this.d = (DmtTextView) h2(R.id._29r_res_0x7f0abdaf);
        this.e = (View) h2(R.id.og3);
        this.f = (ImageView) h2(R.id.nhy);
        this.g = (DmtTextView) h2(R.id._5gy_res_0x7f0acef1);
        this.h = (ImageView) h2(R.id.mw_);
        if (q2()) {
            View view = this.c;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.e;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        View view3 = this.c;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.e;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(0);
    }

    public final void v2() {
        int iIndexOf;
        if (!this.a.f.getSupportMultiSelect()) {
            View view = this.e;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.k;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        MediaModel mediaModel = this.i;
        if (mediaModel == null) {
            return;
        }
        boolean z = true;
        if (this.a.ml1(mediaModel) < 0) {
            boolean z2 = !(this instanceof C560700Ls9);
            C1407705We.LIZ(o2(), this.k, this.f, p2(), -1, z2, z2, q2(), false, 256);
            View view4 = this.k;
            if (view4 != null) {
                view4.setBackgroundResource(R.color.__res_0x7f060097);
            }
            View view5 = this.k;
            if (view5 != null) {
                view5.setAlpha(1.0f);
            }
            View view6 = this.k;
            if (view6 != null) {
                view6.setVisibility(0);
                return;
            }
            return;
        }
        List<MediaModel> value = this.a.ul1().getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        if (value.contains(mediaModel)) {
            iIndexOf = value.indexOf(mediaModel) + 1;
        } else {
            iIndexOf = -1;
        }
        boolean z3 = !(this instanceof C560700Ls9);
        C1407705We.LIZ(o2(), this.k, this.f, p2(), iIndexOf, z3, z3, q2(), false, 256);
        if (iIndexOf <= 0) {
            z = false;
        }
        u2(mediaModel, z);
    }

    public void s2(View view) {
        MediaModel mediaModel = this.i;
        if (mediaModel != null && mediaModel.isVideo() && !this.a.f.getSupportVideo()) {
            C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f114568, 0, 12);
            return;
        }
        Cursor cursorYl1 = this.a.yl1();
        if (cursorYl1 == null) {
            C0M6U c0m6u = this.f10534m;
            if (c0m6u != null) {
                cursorYl1 = c0m6u.a;
            } else {
                cursorYl1 = null;
            }
        }
        FragmentActivity fragmentActivityI2 = i2();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityI2, "getActivity(...)");
        C0M7I.LIZLLL(fragmentActivityI2, this.a, this.i, cursorYl1, "click_pic", null, null, view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaChooseViewHolder2(View itemView, MediaChooseViewModel2 viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.n = true;
        this.o = new AObjectS151S0100000_13(this, 86);
    }

    public void u2(MediaModel mediaModel, boolean z) {
        String string;
        if (z) {
            string = this.itemView.getContext().getString(R.string.__res_0x7f113d96);
        } else {
            string = this.itemView.getContext().getString(R.string.__res_0x7f113d97);
        }
        Intrinsics.checkNotNull(string);
        C1435805cv.LIZIZ(this.e, string);
        C1435805cv.LIZIZ(this.c, string);
    }

    public void l2(final MediaModel data, int i, int i2, final Cursor cursor, final int i3) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        View view = this.k;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.0LsB
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC560720LsB.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(ViewOnLongClickListenerC560720LsB viewOnLongClickListenerC560720LsB, View view2) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC560720LsB.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.vie.MediaChooseViewHolder2$bind$1", "com_ss_android_ugc_aweme_im_business_mediaselectpage_choose_viewholder_MediaChooseViewHolder2$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    InterfaceC560750LsE interfaceC560750LsE = viewOnLongClickListenerC560720LsB.a.j;
                    if (interfaceC560750LsE != null) {
                        interfaceC560750LsE.LIZ(cursor, i3, data);
                    }
                    if (Boolean.FALSE != null) {
                        return false;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(o2(), new View.OnLongClickListener() { // from class: X.0LsC
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view2);
                }
                OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC560730LsC.class.getName());
                return LIZ(this, view2);
            }

            public static boolean LIZ(ViewOnLongClickListenerC560730LsC viewOnLongClickListenerC560730LsC, View view2) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC560730LsC.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.vie.MediaChooseViewHolder2$bind$2", "com_ss_android_ugc_aweme_im_business_mediaselectpage_choose_viewholder_MediaChooseViewHolder2$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                InterfaceC560750LsE interfaceC560750LsE = viewOnLongClickListenerC560730LsC.a.j;
                if (interfaceC560750LsE != null) {
                    interfaceC560750LsE.LIZ(cursor, i3, data);
                }
                if (Boolean.FALSE != null) {
                    return false;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        View view2 = this.c;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view2, new View.OnLongClickListener() { // from class: X.0LsD
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view3) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view3);
                    }
                    OperateMonitor.onLongClick(view3, ViewOnLongClickListenerC560740LsD.class.getName());
                    return LIZ(this, view3);
                }

                public static boolean LIZ(ViewOnLongClickListenerC560740LsD viewOnLongClickListenerC560740LsD, View view3) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC560740LsD.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.vie.MediaChooseViewHolder2$bind$3", "com_ss_android_ugc_aweme_im_business_mediaselectpage_choose_viewholder_MediaChooseViewHolder2$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    InterfaceC560750LsE interfaceC560750LsE = viewOnLongClickListenerC560740LsD.a.j;
                    if (interfaceC560750LsE != null) {
                        interfaceC560750LsE.LIZ(cursor, i3, data);
                    }
                    if (Boolean.FALSE != null) {
                        return false;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        MediaChooseViewModel2 mediaChooseViewModel2 = this.a;
        if (i3 > mediaChooseViewModel2.j) {
            mediaChooseViewModel2.j = i3;
        }
        this.i = data;
        if (data.getEdited()) {
            ImageView imageView = this.h;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.im_media_edit_flag);
            }
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
        } else {
            ImageView imageView3 = this.h;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            ImageView imageView4 = this.h;
            if (imageView4 != null) {
                imageView4.setImageResource(0);
            }
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = context.getString(R.string.__res_0x7f114642);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (data.isVideo()) {
            String string2 = context.getString(R.string.__res_0x7f114cad);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string2);
            int duration = ((int) data.getDuration()) / 1000;
            int i4 = duration % 60;
            int i5 = duration / 60;
            int i6 = i5 / 60;
            int i7 = i5 % 60;
            if (i7 == 0) {
                Locale locale = Locale.CHINA;
                String string3 = context.getString(R.string.__res_0x7f112399);
                Objects.requireNonNull(string3);
                Intrinsics.checkNotNullExpressionValue(string3, "requireNonNull(...)");
                str = String.format(locale, string3, Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else if (i6 == 0) {
                Locale locale2 = Locale.CHINA;
                String string4 = context.getString(R.string.__res_0x7f112384);
                Objects.requireNonNull(string4);
                Intrinsics.checkNotNullExpressionValue(string4, "requireNonNull(...)");
                str = String.format(locale2, string4, Arrays.copyOf(new Object[]{Integer.valueOf(i7), Integer.valueOf(i4)}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } else {
                Locale locale3 = Locale.CHINA;
                String string5 = context.getString(R.string.__res_0x7f112380);
                Objects.requireNonNull(string5);
                Intrinsics.checkNotNullExpressionValue(string5, "requireNonNull(...)");
                str = String.format(locale3, string5, Arrays.copyOf(new Object[]{Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i4)}, 3));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
            sb.append(str);
            string = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string);
        sb2.append(context.getString(R.string.__res_0x7f1123a7));
        MediaModel.Companion.getClass();
        sb2.append(C0M7L.LIZIZ(data));
        o2().setContentDescription(StringBuilderCache.release(sb2));
        u2(data, this.a.wl1(data));
    }
}
