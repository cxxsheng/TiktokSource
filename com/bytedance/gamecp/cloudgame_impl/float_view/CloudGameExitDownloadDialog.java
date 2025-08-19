package com.bytedance.gamecp.cloudgame_impl.float_view;

import X.AnonymousClass1224;
import X.AnonymousClass1258;
import X.C054Y;
import X.C054Z;
import X.C08HH;
import X.C122J;
import X.C124W;
import X.C1618880s7X;
import X.C19540711Qk;
import X.C19545211Sd;
import X.C197316121v;
import X.C197349123c;
import X.C19758012Bz;
import X.C826900WPd;
import X.C846970X4i;
import X.InterfaceC13345054a;
import X.InterfaceC197314121t;
import X.InterfaceC197421125w;
import Y.ACListenerS29S1100000_2;
import Y.ACListenerS76S0100000_39;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.business.download.DownloadListManager;
import com.bytedance.android.gamecp.business.promotelist.VersionView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.utils.CloudGameContext;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class CloudGameExitDownloadDialog extends DialogFragment {
    public static final AnonymousClass1224 Companion = new Object() { // from class: X.1224
    };
    public InterfaceC197314121t action;
    public boolean closeOnKeyBack;
    public AnonymousClass1258 dialogMiddleWire;
    public TextView downloadButton;
    public C19545211Sd downloadInfo;
    public IGameDownloadListener downloadListener;
    public DownloadProvider downloadProvider;
    public Integer downloadStatus;
    public String gameIconUrl;
    public String gameId;
    public String gameName;
    public boolean hasSubscribeDownload;
    public long lastBackPressClickTime = -1;
    public String staticTitle = "";
    public String subTitle = "";
    public TextView tvTitle;

    public final InterfaceC197314121t getAction() {
        return this.action;
    }

    public final boolean getCloseOnKeyBack() {
        return this.closeOnKeyBack;
    }

    public final AnonymousClass1258 getDialogMiddleWire() {
        return this.dialogMiddleWire;
    }

    public final DownloadProvider getDownloadProvider() {
        return this.downloadProvider;
    }

    public final String getGameIconUrl() {
        return this.gameIconUrl;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final String getGameName() {
        return this.gameName;
    }

    public final long getLastBackPressClickTime() {
        return this.lastBackPressClickTime;
    }

    public final String getStaticTitle() {
        return this.staticTitle;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    private final IGameDownloadListener getDownloadListener() {
        IGameDownloadListener iGameDownloadListener = new IGameDownloadListener() { // from class: X.11n0
            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJI(String str) {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIIJ(ProgressData progressData) {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIJJI(ProgressData progressData) {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LLJJ(int i) {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void R(int i) {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onCancel() {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onError(int i) {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onInstalled(InstalledFinishData installedFinishData) {
                Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onReady() {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onUpdate() {
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJIJJ(int i) {
                this.a.setDownloadButton(Integer.valueOf(i));
            }
        };
        this.downloadListener = iGameDownloadListener;
        return iGameDownloadListener;
    }

    private final void hideDownloadButton() {
        String strLJIIJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView = this.downloadButton;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._369_res_0x7f0ac397)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        TextView textView2 = this.tvTitle;
        if (textView2 != null) {
            if (!StringsKt__StringsKt.isBlank(this.staticTitle)) {
                strLJIIJ = this.staticTitle;
            } else {
                strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113479);
            }
            textView2.setText(strLJIIJ);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        Window window2;
        super.onResume();
        Dialog dialog = getDialog();
        Window window3 = null;
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        C846970X4i.LIZ(window);
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            window3 = dialog2.getWindow();
        }
        C846970X4i.LIZIZ(window3);
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setLayout(-1, -1);
        }
    }

    private final void initDownloadElement() {
        C197316121v value;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        Context context;
        boolean z;
        VersionView versionView;
        VersionView versionView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        VersionView versionView3;
        MutableLiveData<C197316121v> mutableLiveData;
        DownloadProvider downloadProvider = this.downloadProvider;
        if (downloadProvider != null && (mutableLiveData = downloadProvider.n.LIZJ) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        View view = getView();
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dom);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (value == null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(0);
        }
        View view2 = getView();
        if (view2 == null || (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.izw)) == null || (context = getContext()) == null) {
            return;
        }
        boolean zLIZ = C122J.LIZ(getActivity());
        View view3 = getView();
        if (view3 != null && (versionView3 = (VersionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._38i_res_0x7f0ac3cc)) != null) {
            String strLIZ = C08HH.LIZ(value.LJ);
            if (strLIZ != null && strLIZ.length() != 0) {
                versionView3.setVisibility(0);
                versionView3.setVersion(strLIZ);
                versionView3.setTextSize(10.0f);
                versionView3.setTextColorRes(R.color.__res_0x7f060c87);
                versionView3.LIZIZ(null, false);
                versionView3.LIZ();
            } else {
                versionView3.setVisibility(8);
            }
        }
        View view4 = getView();
        if (view4 != null && (versionView2 = (VersionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._37u_res_0x7f0ac3b0)) != null) {
            String strLIZ2 = C08HH.LIZ(value.LIZLLL);
            if (strLIZ2 != null && strLIZ2.length() != 0) {
                versionView2.setVisibility(0);
                versionView2.setVersion(strLIZ2);
                versionView2.setTextSize(10.0f);
                versionView2.setTextColorRes(R.color.__res_0x7f060c87);
                versionView2.LIZIZ(null, false);
                if (!zLIZ) {
                    versionView2.LIZ();
                    View view5 = getView();
                    if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.f06)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(C826900WPd.LIZJ(R.color.__res_0x7f060c87));
                    }
                }
            } else {
                versionView2.setVisibility(8);
            }
        }
        View view6 = getView();
        if (view6 != null && (versionView = (VersionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._38h_res_0x7f0ac3cb)) != null) {
            String strLIZ3 = C08HH.LIZ(value.LJIIIIZZ);
            if (strLIZ3 != null && strLIZ3.length() != 0) {
                versionView.setVisibility(0);
                versionView.setVersion(strLIZ3);
                versionView.setTextSize(10.0f);
                versionView.setTextColorRes(R.color.__res_0x7f060c87);
                versionView.LIZIZ(null, false);
                if (!zLIZ) {
                    versionView.LIZ();
                }
            } else {
                versionView.setVisibility(8);
            }
        }
        String str = value.LIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            C054Y c054y = new C054Y(context, value.LIZIZ, Float.valueOf(10.0f), Integer.valueOf(R.color.__res_0x7f060c87), this.gameId);
            String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134de);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
            c054y.setContent(strLJIIJ);
            viewGroup.addView(c054y);
        }
        String str2 = value.LIZJ;
        if (str2 != null && str2.length() != 0) {
            C054Z c054z = new C054Z(context, value.LIZJ, Float.valueOf(10.0f), Integer.valueOf(R.color.__res_0x7f060c87));
            String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f1134e2);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
            c054z.setContent(strLJIIJ2);
            c054z.setAction(new InterfaceC13345054a() { // from class: X.1223
                @Override // X.InterfaceC13345054a
                public final void onClick() {
                    this.LIZ.dismissAllowingStateLoss();
                }
            });
            viewGroup.addView(c054z);
        }
        String str3 = value.LJI;
        if (str3 != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 10.0f);
            textView.setText(C826900WPd.LJIIJ(R.string.__res_0x7f1134bc));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            textView.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060c87));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS29S1100000_2(textView, str3, 10));
            viewGroup.addView(textView);
        }
    }

    public final void setAction(InterfaceC197314121t interfaceC197314121t) {
        this.action = interfaceC197314121t;
    }

    public final void setCloseOnKeyBack(boolean z) {
        this.closeOnKeyBack = z;
    }

    public final void setDialogMiddleWire(AnonymousClass1258 anonymousClass1258) {
        this.dialogMiddleWire = anonymousClass1258;
    }

    public final void setDownloadProvider(DownloadProvider downloadProvider) {
        this.downloadProvider = downloadProvider;
    }

    public final void setGameIconUrl(String str) {
        this.gameIconUrl = str;
    }

    public final void setGameId(String str) {
        this.gameId = str;
    }

    public final void setGameName(String str) {
        this.gameName = str;
    }

    public final void setLastBackPressClickTime(long j) {
        this.lastBackPressClickTime = j;
    }

    public final void setStaticTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.staticTitle = str;
    }

    public final void setSubTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subTitle = str;
    }

    public final String getTrackStatus(Integer num) {
        if (num == null || num.intValue() == 0) {
            return "download";
        }
        if (num.intValue() == 2) {
            return "continue_download";
        }
        if (num.intValue() != 3) {
            return "download";
        }
        return "install";
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.121u
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    if (System.currentTimeMillis() - this.a.getLastBackPressClickTime() < 1500) {
                        InterfaceC197314121t action = this.a.getAction();
                        if (action != null) {
                            action.LIZJ();
                        }
                        return true;
                    }
                    this.a.dismissAllowingStateLoss();
                    return true;
                }
                return false;
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.hasSubscribeDownload) {
            this.hasSubscribeDownload = false;
            C19540711Qk.LIZ.LJIIJ(getContext(), this.downloadInfo);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        Window window2 = null;
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        C846970X4i.LIZ(window);
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            window2 = dialog2.getWindow();
        }
        C846970X4i.LIZIZ(window2);
        setCancelable(false);
        View view = getView();
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            view.requestLayout();
        }
    }

    public final void setDownloadButton(Integer num) {
        TextView textView;
        if (num != null) {
            if (num.intValue() == 0) {
                TextView textView2 = this.downloadButton;
                if (textView2 != null) {
                    textView2.setText(C826900WPd.LJIIJ(R.string.__res_0x7f113498));
                }
                TextView textView3 = this.tvTitle;
                if (textView3 != null) {
                    textView3.setText(C826900WPd.LJIIJ(R.string.__res_0x7f113491));
                }
            } else if (num.intValue() == 2) {
                TextView textView4 = this.downloadButton;
                if (textView4 != null) {
                    textView4.setText(C826900WPd.LJIIJ(R.string.__res_0x7f11348c));
                }
                TextView textView5 = this.tvTitle;
                if (textView5 != null) {
                    textView5.setText(C826900WPd.LJIIJ(R.string.__res_0x7f113490));
                }
            } else if (num.intValue() == 3) {
                TextView textView6 = this.downloadButton;
                if (textView6 != null) {
                    textView6.setText(C826900WPd.LJIIJ(R.string.__res_0x7f113494));
                }
                TextView textView7 = this.tvTitle;
                if (textView7 != null) {
                    textView7.setText(C826900WPd.LJIIJ(R.string.__res_0x7f113492));
                }
            } else if (num.intValue() == 6) {
                hideDownloadButton();
            }
        }
        if ((!StringsKt__StringsKt.isBlank(this.staticTitle)) && (textView = this.tvTitle) != null) {
            textView.setText(this.staticTitle);
        }
    }

    private final void initForDownload(View view, Integer num) {
        C19545211Sd value;
        boolean z;
        MutableLiveData<C197316121v> mutableLiveData;
        C197316121v value2;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameContext.CloudScene cloudScene;
        C19545211Sd value3;
        Map<String, Object> map;
        MutableLiveData<C19545211Sd> mutableLiveData2;
        this.downloadButton = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._16l_res_0x7f0ab6e0);
        DownloadProvider downloadProvider = this.downloadProvider;
        Object obj = null;
        if (downloadProvider != null && (mutableLiveData2 = downloadProvider.n.LIZIZ) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        this.downloadInfo = value;
        if (value != null) {
            value.LJFF = "quit_end";
        }
        if (value != null) {
            value.LJJLJ = true;
        }
        DownloadProvider downloadProvider2 = this.downloadProvider;
        if (downloadProvider2 != null) {
            CloudGameContext.DownLoadPage page = CloudGameContext.DownLoadPage.LIMIT_TIME;
            Intrinsics.checkNotNullParameter(page, "page");
            C19545211Sd value4 = downloadProvider2.n.LIZIZ.getValue();
            if (value4 != null) {
                value4.LJFF = page.getValue();
            }
            C19758012Bz c19758012Bz = downloadProvider2.a;
            if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
                Map<Pair<CloudGameContext.CloudScene, CloudGameContext.DownLoadPage>, String> map2 = CloudGameContext.LIZ;
                CloudGameStartParam cloudGameStartParam = cGRuntimeContextProvider.b;
                if (cloudGameStartParam != null && (map = cloudGameStartParam.LJIIIIZZ) != null) {
                    obj = map.get("launch_scene");
                }
                if (Intrinsics.areEqual(String.valueOf(obj), "teamplay")) {
                    cloudScene = CloudGameContext.CloudScene.TEAM_PLAY;
                } else {
                    cloudScene = CloudGameContext.CloudScene.BASICS;
                }
                if (cloudScene != null && (value3 = downloadProvider2.n.LIZIZ.getValue()) != null) {
                    value3.LJLILLLLZI = CloudGameContext.LIZJ(cloudScene, page);
                }
            }
        }
        DownloadProvider downloadProvider3 = this.downloadProvider;
        if (downloadProvider3 != null && (mutableLiveData = downloadProvider3.n.LIZJ) != null && (value2 = mutableLiveData.getValue()) != null) {
            z = value2.LIZ;
        } else {
            z = false;
        }
        if (this.downloadInfo != null && !z) {
            this.hasSubscribeDownload = true;
            C19540711Qk.LIZ.LJIIIZ(getContext(), this.downloadInfo, getDownloadListener(), false);
            setDownloadButton(num);
        } else {
            hideDownloadButton();
        }
        TextView textView = this.downloadButton;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS76S0100000_39(this, 13));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Integer numValueOf;
        InterfaceC197421125w interfaceC197421125w;
        C124W c124wLIZJ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4hw_res_0x7f0ac5e7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS76S0100000_39(this, 14));
        }
        this.tvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
        DownloadProvider downloadProvider = this.downloadProvider;
        if (downloadProvider == null || (str = downloadProvider.n.LIZ) == null) {
            str = "";
        }
        C19545211Sd c19545211SdLIZIZ = DownloadListManager.LIZIZ(str);
        if (c19545211SdLIZIZ != null) {
            numValueOf = Integer.valueOf(c19545211SdLIZIZ.LJJZZIII);
        } else {
            numValueOf = null;
        }
        initForDownload(view, numValueOf);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        int i = 8;
        if (imageView != null) {
            if (this.closeOnKeyBack) {
                imageView.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS76S0100000_39(this, 15));
        }
        ImageModel imageModel = new ImageModel();
        imageModel.setUrls(CollectionsKt__CollectionsKt.arrayListOf(this.gameIconUrl));
        C1618880s7X.LIZIZ((GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_icon), imageModel);
        initDownloadElement();
        AnonymousClass1258 anonymousClass1258 = this.dialogMiddleWire;
        if (anonymousClass1258 != null && (interfaceC197421125w = anonymousClass1258.LIZ) != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJLIIIL("download_window", getTrackStatus(numValueOf));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yb6);
        if (textView != null) {
            if (!StringsKt__StringsKt.isBlank(this.subTitle)) {
                i = 0;
            }
            textView.setVisibility(i);
            textView.setText(this.subTitle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog3 = getDialog();
        if (this.closeOnKeyBack && dialog3 != null) {
            dialog3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.122C
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    InterfaceC197421125w interfaceC197421125w;
                    if (i == 4 && keyEvent.getAction() == 1) {
                        AnonymousClass1258 dialogMiddleWire = this.a.getDialogMiddleWire();
                        if (dialogMiddleWire != null && (interfaceC197421125w = dialogMiddleWire.LIZ) != null) {
                            interfaceC197421125w.LJJIIZ(CloudGameCloseReason.Companion.fromSuc("close_on_key_back", CloudGameCloseStatus.USER_STOP));
                        }
                        return true;
                    }
                    return false;
                }
            });
        }
        if (C122J.LIZ(getActivity())) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d136f, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1370, viewGroup, false);
    }
}
