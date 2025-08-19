package com.ss.android.ugc.aweme.memories.ui.guide;

import X.C0HJ5;
import X.C1273304ro;
import X.C1362860lSb;
import X.C1387520m6N;
import X.C1387700m6f;
import X.C1387980m77;
import X.C1DRD;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C759160TjT;
import X.InterfaceC20089313cG;
import X.InterfaceC20176913qO;
import X.InterfaceC428000Gjb;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS531S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.memories.ui.guide.PastMemoryGuideFragment;
import com.ss.android.ugc.aweme.port.ViewZoomUtils;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.io.Serializable;
import java.lang.reflect.Field;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class PastMemoryGuideFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1387980m77 Companion = new C1387980m77();
    public final boolean inLargeFontMode = C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode();
    public Function0<Unit> onCancel;
    public Function1<? super PastMemoryGuideFragment, Unit> onGranted;
    public Function0<Unit> onNotGranted;
    public LaunchConfig playerConfig;
    public ISimPlayer simPlayer;
    public VideoSurfaceHolderImpl surfaceHolder;
    public boolean surfaceIsReady;
    public String videoPath;

    @JvmStatic
    public static final void show(FragmentActivity fragmentActivity, Function1<? super PastMemoryGuideFragment, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, LaunchConfig launchConfig) {
        Companion.getClass();
        C1387980m77.LIZ(fragmentActivity, function1, function0, function02, launchConfig);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/memories/ui/guide/PastMemoryGuideFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PastMemoryGuideFragment";
    }

    public final Function0<Unit> getOnCancel() {
        return this.onCancel;
    }

    public final Function1<PastMemoryGuideFragment, Unit> getOnGranted() {
        return this.onGranted;
    }

    public final Function0<Unit> getOnNotGranted() {
        return this.onNotGranted;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ISimPlayer iSimPlayer = this.simPlayer;
        if (iSimPlayer != null) {
            iSimPlayer.release();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ISimPlayer iSimPlayer = this.simPlayer;
        if (iSimPlayer != null) {
            iSimPlayer.pause();
        }
    }

    private final void initPlayer() {
        if (this.simPlayer == null) {
            ISimPlayer iSimPlayerCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
            this.simPlayer = iSimPlayerCreatePlayer;
            if (iSimPlayerCreatePlayer != null) {
                iSimPlayerCreatePlayer.setLoop(true);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        try {
            super.onStart();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.gu.pas1", "ost", "java/lang/Exception", ProfileManager.VERSION);
            C1387700m6f.LJFF(e);
        }
        ISimPlayer iSimPlayer = this.simPlayer;
        if (iSimPlayer != null) {
            iSimPlayer.resume();
        }
    }

    private final boolean isNeedAgreementCheck() {
        LaunchConfig launchConfig;
        LaunchConfig launchConfig2;
        UIConfig ui;
        String agreementLink;
        LaunchConfig launchConfig3 = this.playerConfig;
        if ((launchConfig3 == null || !C1387520m6N.LIZIZ(launchConfig3)) && (((launchConfig = this.playerConfig) == null || !C1387520m6N.LIZJ(launchConfig)) && (launchConfig2 = this.playerConfig) != null && (ui = launchConfig2.getUi()) != null && (agreementLink = ui.getAgreementLink()) != null && !StringsKt__StringsKt.isBlank(agreementLink))) {
            return true;
        }
        return false;
    }

    public final void playVideo() {
        String strLIZIZ;
        if (this.surfaceIsReady) {
            String str = this.videoPath;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                PrepareData prepareData = new PrepareData(this.videoPath);
                String str2 = this.videoPath;
                if (str2 == null) {
                    strLIZIZ = null;
                } else {
                    strLIZIZ = C0HJ5.LIZIZ(str2.getBytes());
                }
                prepareData.LJI = strLIZIZ;
                prepareData.LJJJLL = "";
                prepareData.LJIIIIZZ = new InterfaceC20089313cG() { // from class: X.0m7B
                    @Override // X.InterfaceC20089313cG
                    public final String getFirstFrameKey() {
                        return null;
                    }

                    @Override // X.InterfaceC20089313cG
                    public final String getPrepareKey() {
                        return null;
                    }

                    @Override // X.InterfaceC20089313cG
                    public final /* synthetic */ boolean isConfigEquals(InterfaceC20089313cG interfaceC20089313cG) {
                        return C20084313bS.LIZ(this, interfaceC20089313cG);
                    }

                    @Override // X.InterfaceC20089313cG
                    public final boolean isLoop() {
                        return true;
                    }

                    @Override // X.InterfaceC20089313cG
                    public final boolean isPlayLoop() {
                        return true;
                    }
                };
                ISimPlayer iSimPlayer = this.simPlayer;
                if (iSimPlayer != null) {
                    iSimPlayer.prepare(prepareData);
                    return;
                }
                return;
            }
            dismiss();
        }
    }

    private final String getHintTitle() {
        Boolean boolValueOf;
        UIConfig ui;
        LaunchConfig launchConfig = this.playerConfig;
        if (launchConfig == null || !C1387520m6N.LIZIZ(launchConfig)) {
            LaunchConfig launchConfig2 = this.playerConfig;
            if (launchConfig2 != null) {
                boolValueOf = Boolean.valueOf(C1387520m6N.LIZJ(launchConfig2));
            } else {
                boolValueOf = null;
            }
            if (!C759160TjT.LIZLLL(boolValueOf)) {
                LaunchConfig launchConfig3 = this.playerConfig;
                if (launchConfig3 != null && C1387520m6N.LJ(launchConfig3)) {
                    return "";
                }
                LaunchConfig launchConfig4 = this.playerConfig;
                if (launchConfig4 != null && C1387520m6N.LJFF(launchConfig4)) {
                    return "";
                }
                LaunchConfig launchConfig5 = this.playerConfig;
                if (launchConfig5 == null || (ui = launchConfig5.getUi()) == null) {
                    return null;
                }
                return ui.getPlayerTitle();
            }
        }
        if (!(!StringsKt__StringsKt.isBlank("往年今日"))) {
            return "往年今日";
        }
        return getString(R.string.__res_0x7f11579e);
    }

    private final String getPrimaryTitle() {
        LaunchConfig launchConfig;
        LaunchConfig launchConfig2;
        UIConfig ui;
        LaunchConfig launchConfig3 = this.playerConfig;
        if ((launchConfig3 != null && C1387520m6N.LIZIZ(launchConfig3)) || ((launchConfig = this.playerConfig) != null && C1387520m6N.LIZJ(launchConfig))) {
            if (!(!StringsKt__StringsKt.isBlank("往年今日"))) {
                return "往年今日";
            }
            return getString(R.string.__res_0x7f11579e);
        }
        LaunchConfig launchConfig4 = this.playerConfig;
        if ((launchConfig4 != null && C1387520m6N.LJ(launchConfig4)) || ((launchConfig2 = this.playerConfig) != null && C1387520m6N.LJFF(launchConfig2))) {
            return getString(R.string.__res_0x7f1157ae);
        }
        LaunchConfig launchConfig5 = this.playerConfig;
        if (launchConfig5 != null && (ui = launchConfig5.getUi()) != null) {
            return ui.getPlayerTitle();
        }
        return null;
    }

    private final void showDoubleConfirmDialog() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        String string = getString(R.string.__res_0x7f1157b3);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1DRD c1drd = new C1DRD();
        String string2 = getString(R.string.__res_0x7f1157b2);
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LIZIZ = string2;
        c2260271DSc.LIZ = string;
        c2260271DSc.LJIIL = 2;
        c1drd.LIZ(getString(R.string.__res_0x7f1157b1), new DialogInterface.OnClickListener() { // from class: X.0m7A
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        c1drd.LIZIZ(getString(R.string.__res_0x7f1157b0), new ACListenerS531S0100000_2(this, 30));
        InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(context, 1404, c1drd);
        Button buttonLIZLLL = interfaceC428000GjbLIZ.LIZLLL();
        if (buttonLIZLLL != null) {
            buttonLIZLLL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.white));
        }
        TextView textViewLIZ = interfaceC428000GjbLIZ.LIZ();
        if (textViewLIZ != null) {
            makeLinks(textViewLIZ, string, new Pair<>(16, 20), "#04498D");
        }
        interfaceC428000GjbLIZ.show();
    }

    public final void setOnCancel(Function0<Unit> function0) {
        this.onCancel = function0;
    }

    public final void setOnGranted(Function1<? super PastMemoryGuideFragment, Unit> function1) {
        this.onGranted = function1;
    }

    public final void setOnNotGranted(Function0<Unit> function0) {
        this.onNotGranted = function0;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        Function0<Unit> function0 = this.onCancel;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        LaunchConfig launchConfig = this.playerConfig;
        if (launchConfig != null) {
            outState.putSerializable("key_player_config", launchConfig);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog;
        boolean z;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null) {
            View viewFindViewById = bottomSheetDialog.findViewById(R.id.ehu);
            String str = this.videoPath;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                Window window = bottomSheetDialog.getWindow();
                if (window != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
                }
                Window window2 = bottomSheetDialog.getWindow();
                if (window2 != null) {
                    window2.setStatusBarColor(0);
                }
                View viewFindViewById2 = bottomSheetDialog.findViewById(R.id.wht);
                if (viewFindViewById2 == null) {
                    return;
                }
                C1273304ro.LIZ(bottomSheetDialog, viewFindViewById2);
                if (viewFindViewById == null) {
                    return;
                }
            } else if (viewFindViewById != null) {
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -1;
                }
            } else {
                return;
            }
            viewFindViewById.requestLayout();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        LaunchConfig launchConfig;
        String guideVideo;
        String guideVideo2;
        UIConfig ui;
        UIConfig ui2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String strLIZLLL = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("key_player_config");
        } else {
            serializable = null;
        }
        if (serializable instanceof LaunchConfig) {
            launchConfig = (LaunchConfig) serializable;
        } else {
            launchConfig = null;
        }
        this.playerConfig = launchConfig;
        PastMemoryGuideResManager value = PastMemoryGuideResManager.LIZ.getValue();
        LaunchConfig launchConfig2 = this.playerConfig;
        value.getClass();
        if (launchConfig2 != null && (ui2 = launchConfig2.getUi()) != null) {
            guideVideo = ui2.getGuideVideo();
        } else {
            guideVideo = null;
        }
        if (guideVideo != null && !StringsKt__StringsKt.isBlank(guideVideo)) {
            if (launchConfig2 == null || (ui = launchConfig2.getUi()) == null || (guideVideo2 = ui.getGuideVideo()) == null) {
                guideVideo2 = "";
            }
            strLIZLLL = C2268221DjV.LIZ().LJJLIIIJLJLI().LIZLLL(guideVideo2);
        }
        this.videoPath = strLIZLLL;
        if (strLIZLLL != null && !StringsKt__StringsKt.isBlank(strLIZLLL)) {
            setStyle(0, R.style.__res_0x7f1209d3);
        } else {
            setStyle(0, R.style.__res_0x7f120ccc);
        }
    }

    private final void adjustVideoViewSize(View view) {
        int iDip2Px;
        int i;
        int fullScreenHeight = ScreenUtils.getFullScreenHeight(view.getContext());
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jag);
        if (DeviceUtils.isFoldableScreenV2(view.getContext())) {
            fullScreenHeight = ScreenUtils.getScreenHeight(view.getContext());
            i = (fullScreenHeight * 1080) / 1920;
            iDip2Px = (int) (UIUtils.dip2Px(view.getContext(), 50.0f) - ScreenUtils.getNavigationBarHeight());
        } else if (fullScreenHeight <= UIUtils.dip2Px(view.getContext(), 700.0f)) {
            iDip2Px = (int) UIUtils.dip2Px(view.getContext(), 16.0f);
            i = (fullScreenHeight * 1080) / 1920;
        } else {
            iDip2Px = (int) (UIUtils.dip2Px(view.getContext(), 50.0f) - ScreenUtils.getNavigationBarHeight());
            i = (fullScreenHeight * 1080) / 1920;
        }
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kcg).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iDip2Px;
        if (viewGroup != null) {
            viewGroup.getLayoutParams().width = i;
            viewGroup.getLayoutParams().height = fullScreenHeight;
            VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(viewGroup, false);
            this.surfaceHolder = videoSurfaceHolderImplLJIIJ;
            videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0m79
                @Override // X.InterfaceC20176913qO
                public final /* synthetic */ void onSurfaceTextureSizeChanged(int i2, int i3) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                }

                @Override // X.InterfaceC20176913qO
                public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed() {
                    this.a.surfaceIsReady = false;
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                    onSurfaceDestroyed();
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(int i2, int i3) {
                    Surface surface;
                    PastMemoryGuideFragment pastMemoryGuideFragment = this.a;
                    pastMemoryGuideFragment.surfaceIsReady = true;
                    ISimPlayer iSimPlayer = pastMemoryGuideFragment.simPlayer;
                    if (iSimPlayer != null) {
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl = pastMemoryGuideFragment.surfaceHolder;
                        if (videoSurfaceHolderImpl != null) {
                            surface = videoSurfaceHolderImpl.getSurface();
                        } else {
                            surface = null;
                        }
                        iSimPlayer.setSurface(surface);
                    }
                    this.a.playVideo();
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                    onSurfaceAvailable(i2, i3);
                }
            });
        }
    }

    private final void initView(View view) throws Resources.NotFoundException {
        String guideBtnAgree;
        String string;
        UIConfig ui;
        String string2;
        UIConfig ui2;
        ViewGroup viewGroup;
        UIConfig ui3;
        UIConfig ui4;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kcs);
        LaunchConfig launchConfig = this.playerConfig;
        String guideBtnRefuse = null;
        if (launchConfig != null && (ui4 = launchConfig.getUi()) != null) {
            guideBtnAgree = ui4.getGuideBtnAgree();
        } else {
            guideBtnAgree = null;
        }
        String str = this.videoPath;
        if (str != null && !StringsKt__StringsKt.isBlank(str) && guideBtnAgree != null && !StringsKt__StringsKt.isBlank(guideBtnAgree)) {
            textView.setText(guideBtnAgree);
            textView.setContentDescription(guideBtnAgree);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 3130));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ke3);
        LaunchConfig launchConfig2 = this.playerConfig;
        if (launchConfig2 != null && (ui3 = launchConfig2.getUi()) != null) {
            guideBtnRefuse = ui3.getGuideBtnRefuse();
        }
        String str2 = this.videoPath;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && guideBtnRefuse != null && !StringsKt__StringsKt.isBlank(guideBtnRefuse)) {
            textView2.setText(guideBtnRefuse);
            textView2.setContentDescription(guideBtnRefuse);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 3131));
        C1362860lSb.LJ(0.75f, textView);
        String str3 = this.videoPath;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            initPlayer();
            adjustVideoViewSize(view);
        } else {
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2mx_res_0x7f0aba14);
            final TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2my_res_0x7f0aba15);
            if (textView3 != null) {
                LaunchConfig launchConfig3 = this.playerConfig;
                if (launchConfig3 == null || (ui2 = launchConfig3.getUi()) == null || (string2 = ui2.getGuideTitle()) == null) {
                    string2 = view.getResources().getString(R.string.__res_0x7f116648);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                textView3.setText(string2);
            }
            if (textView4 != null) {
                LaunchConfig launchConfig4 = this.playerConfig;
                if (launchConfig4 == null || (ui = launchConfig4.getUi()) == null || (string = ui.getGuideHintText()) == null) {
                    string = view.getResources().getString(R.string.__res_0x7f116649);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                SpannableString spannableString = new SpannableString(string);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0m78
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"));
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        UIConfig ui5;
                        String agreementLink;
                        UIConfig ui6;
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        LaunchConfig launchConfig5 = this.a.playerConfig;
                        String agreementLink2 = null;
                        if (launchConfig5 != null && (ui5 = launchConfig5.getUi()) != null && (agreementLink = ui5.getAgreementLink()) != null && !StringsKt__StringsKt.isBlank(agreementLink)) {
                            LaunchConfig launchConfig6 = this.a.playerConfig;
                            if (launchConfig6 != null && (ui6 = launchConfig6.getUi()) != null) {
                                agreementLink2 = ui6.getAgreementLink();
                            }
                            Intrinsics.checkNotNull(agreementLink2);
                        } else {
                            agreementLink2 = "https://api.amemv.com/magic/eco/runtime/release/6555c05f79a3f505e16cfc29?should_full_screen=1&hide_nav_bar=1&auto_play_bgm=1&container_bg_color=%23fcfcfc&loading_bg_color=%23fcfcfc&loading_duration=1000&awe_falcon=sh&_pia_=1&appType=douyin&magic_page_no=1";
                        }
                        SmartRouter.buildRoute(textView4.getContext(), agreementLink2).open();
                    }
                }, spannableString.length() - 4, spannableString.length(), 33);
                textView4.setMovementMethod(LinkMovementMethod.getInstance());
                textView4.setText(spannableString, TextView.BufferType.SPANNABLE);
            }
            C1362860lSb.LJ(0.75f, textView2);
        }
        if (this.inLargeFontMode && (view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.m9o);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewZoomUtils viewZoomUtils = ViewZoomUtils.LIZ;
                ViewZoomUtils.LIZJ(1.0f, 1.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, true, false);
            }
            C2268221DjV.LIZ().LJJLIIIJLJLI().zoomViewGroup(viewGroup, true, false);
        }
    }

    private final void showAllowingStateLoss(FragmentManager fragmentManager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (fragmentManager.isStateSaved()) {
            showAllowingStateLossUseReflect(fragmentManager, str);
        } else {
            super.show(fragmentManager, str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        showAllowingStateLoss(manager, str);
    }

    private final void setFieldUseReflect(String str, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = DialogFragment.class.getDeclaredField(str);
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            declaredField.set(this, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.gu.pas1", "sefieuseref1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void showAllowingStateLossUseReflect(FragmentManager fragmentManager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        setFieldUseReflect("mDismissed", Boolean.FALSE);
        setFieldUseReflect("mShownByMe", Boolean.TRUE);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        String str = this.videoPath;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d207e, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d20ec, viewGroup, false);
    }

    private final void makeLinks(final TextView textView, String str, Pair<Integer, Integer> pair, final String str2) {
        final String agreementLink;
        UIConfig ui;
        SpannableString spannableString = new SpannableString(str);
        LaunchConfig launchConfig = this.playerConfig;
        if (launchConfig != null && (ui = launchConfig.getUi()) != null) {
            agreementLink = ui.getAgreementLink();
            if (agreementLink == null || StringsKt__StringsKt.isBlank(agreementLink)) {
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0539
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    SmartRouter.buildRoute(textView.getContext(), agreementLink).open();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint textPaint) {
                    Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                    textPaint.setUnderlineText(true);
                    String str3 = str2;
                    if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                        textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                    }
                }
            }, pair.getFirst().intValue(), pair.getSecond().intValue(), 33);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(spannableString, TextView.BufferType.SPANNABLE);
        }
        agreementLink = null;
        if (pair.getSecond().intValue() > str.length()) {
            textView.setText(str);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0539
            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                SmartRouter.buildRoute(textView.getContext(), agreementLink).open();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                textPaint.setUnderlineText(true);
                String str3 = str2;
                if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                    textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                }
            }
        }, pair.getFirst().intValue(), pair.getSecond().intValue(), 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }
}
