package com.ss.android.ugc.aweme.enterprise.downloadlist;

import X.C08R6;
import X.C0XNL;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS533S0100000_4;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadingListAdapter;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes45.dex */
public final class DownloadingListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final CertificateTaskViewModel a;
    public final Context b;
    public final List<CertificateTaskStruct> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.c.get(i).getStatus();
    }

    public static String LLLLIL(String str) {
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
        if (iLastIndexOf$default <= 0) {
            return "";
        }
        String strSubstring = str.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final class DownloadingFailureViewHolder extends C08R6 {
        public final TextView a;
        public final ImageView b;
        public final ImageView c;
        public final /* synthetic */ DownloadingListAdapter d;

        @Override // X.C08R6
        public final void h2(final CertificateTaskStruct certificateTaskInfo) {
            Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
            TextView textView = this.a;
            DownloadingListAdapter downloadingListAdapter = this.d;
            String fileName = certificateTaskInfo.getFileName();
            downloadingListAdapter.getClass();
            textView.setText(DownloadingListAdapter.LLLLIL(fileName));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS18S0200000_4(this.d, certificateTaskInfo, 124));
            ImageView imageView = this.c;
            final DownloadingListAdapter downloadingListAdapter2 = this.d;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadingListAdapter$DownloadingFailureViewHolder$bind$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Resources.NotFoundException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, DownloadingListAdapter$DownloadingFailureViewHolder$bind$2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(DownloadingListAdapter$DownloadingFailureViewHolder$bind$2 downloadingListAdapter$DownloadingFailureViewHolder$bind$2, View view) throws Resources.NotFoundException {
                    String simpleName;
                    DownloadingListAdapter downloadingListAdapter3 = downloadingListAdapter2;
                    downloadingListAdapter3.LLLLJI(new ALambdaS529S0200000_4(downloadingListAdapter3, certificateTaskInfo, 25));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(downloadingListAdapter$DownloadingFailureViewHolder$bind$2.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.DownloadingListAdapter$DownloadingFailureViewHolder$bind$2", "com_ss_android_ugc_aweme_enterprise_downloadlist_DownloadingListAdapter$DownloadingFailureViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DownloadingFailureViewHolder(DownloadingListAdapter downloadingListAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.d = downloadingListAdapter;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v6p);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fu__res_0x7f0a2a0b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
    }

    public final class GeneratingFailureViewHolder extends C08R6 {
        public final TextView a;
        public final ImageView b;
        public final ImageView c;
        public final /* synthetic */ DownloadingListAdapter d;

        @Override // X.C08R6
        public final void h2(final CertificateTaskStruct certificateTaskInfo) {
            Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
            TextView textView = this.a;
            DownloadingListAdapter downloadingListAdapter = this.d;
            String fileName = certificateTaskInfo.getFileName();
            downloadingListAdapter.getClass();
            textView.setText(DownloadingListAdapter.LLLLIL(fileName));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS18S0200000_4(this.d, certificateTaskInfo, 125));
            ImageView imageView = this.c;
            final DownloadingListAdapter downloadingListAdapter2 = this.d;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadingListAdapter$GeneratingFailureViewHolder$bind$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Resources.NotFoundException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, DownloadingListAdapter$GeneratingFailureViewHolder$bind$2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(DownloadingListAdapter$GeneratingFailureViewHolder$bind$2 downloadingListAdapter$GeneratingFailureViewHolder$bind$2, View view) throws Resources.NotFoundException {
                    String simpleName;
                    DownloadingListAdapter downloadingListAdapter3 = downloadingListAdapter2;
                    downloadingListAdapter3.LLLLJI(new ALambdaS529S0200000_4(downloadingListAdapter3, certificateTaskInfo, 26));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(downloadingListAdapter$GeneratingFailureViewHolder$bind$2.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.DownloadingListAdapter$GeneratingFailureViewHolder$bind$2", "com_ss_android_ugc_aweme_enterprise_downloadlist_DownloadingListAdapter$GeneratingFailureViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GeneratingFailureViewHolder(DownloadingListAdapter downloadingListAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.d = downloadingListAdapter;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v6q);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fu__res_0x7f0a2a0b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
    }

    public final void LLLLJI(Function0<Unit> function0) throws Resources.NotFoundException {
        String string;
        Resources resources;
        DmtDialog.Builder builder = new DmtDialog.Builder(this.b);
        Context context = this.b;
        if (context != null && (resources = context.getResources()) != null) {
            string = resources.getString(R.string.__res_0x7f112b99);
        } else {
            string = null;
        }
        builder.setMessage(string);
        builder.setPositiveButton(R.string.__res_0x7f11230c, new ACListenerS533S0100000_4(function0, 4));
        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
        builder.create().showDmtDialog();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((C08R6) holder).h2(this.c.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fba, parent, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            return new C08R6(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.08R8
                                public final TextView a;
                                public final /* synthetic */ DownloadingListAdapter b;

                                @Override // X.C08R6
                                public final void h2(CertificateTaskStruct certificateTaskInfo) {
                                    Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
                                    TextView textView = this.a;
                                    DownloadingListAdapter downloadingListAdapter = this.b;
                                    String fileName = certificateTaskInfo.getFileName();
                                    downloadingListAdapter.getClass();
                                    textView.setText(DownloadingListAdapter.LLLLIL(fileName));
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                                    this.b = this;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vz6);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                    this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                }
                            };
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fb9, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        return new DownloadingFailureViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    }
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fb8, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                    return new C08R6(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.08R7
                        public final TextView a;
                        public final /* synthetic */ DownloadingListAdapter b;

                        @Override // X.C08R6
                        public final void h2(CertificateTaskStruct certificateTaskInfo) {
                            Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
                            TextView textView = this.a;
                            DownloadingListAdapter downloadingListAdapter = this.b;
                            String fileName = certificateTaskInfo.getFileName();
                            downloadingListAdapter.getClass();
                            textView.setText(DownloadingListAdapter.LLLLIL(fileName));
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "view");
                            this.b = this;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.vz6);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        }
                    };
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fbb, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                return new GeneratingFailureViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fb7, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
            return new C08R6(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5) { // from class: X.08R5
                public final TextView a;
                public final ImageView b;
                public final /* synthetic */ DownloadingListAdapter c;

                @Override // X.C08R6
                public final void h2(CertificateTaskStruct certificateTaskInfo) {
                    Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
                    TextView textView = this.a;
                    DownloadingListAdapter downloadingListAdapter = this.c;
                    String fileName = certificateTaskInfo.getFileName();
                    downloadingListAdapter.getClass();
                    textView.setText(DownloadingListAdapter.LLLLIL(fileName));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS18S0200000_4(this.c, certificateTaskInfo, 126));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "view");
                    this.c = this;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, R.id.vz6);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, R.id.gd__res_0x7f0a2dac);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fba, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
        return new C08R6(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6) { // from class: X.08R8
            public final TextView a;
            public final /* synthetic */ DownloadingListAdapter b;

            @Override // X.C08R6
            public final void h2(CertificateTaskStruct certificateTaskInfo) {
                Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
                TextView textView = this.a;
                DownloadingListAdapter downloadingListAdapter = this.b;
                String fileName = certificateTaskInfo.getFileName();
                downloadingListAdapter.getClass();
                textView.setText(DownloadingListAdapter.LLLLIL(fileName));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "view");
                this.b = this;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, R.id.vz6);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
        };
    }

    public DownloadingListAdapter(CertificateTaskViewModel viewModel, Context context, List<CertificateTaskStruct> certificateTaskInfoList) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(certificateTaskInfoList, "certificateTaskInfoList");
        this.a = viewModel;
        this.b = context;
        this.c = certificateTaskInfoList;
    }
}
