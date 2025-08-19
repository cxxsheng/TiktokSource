package com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage;

import X.C1030180co1;
import X.C1690690tzM;
import X.C619670OCc;
import X.InterfaceC619680OCd;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.btm.BtmPointConst;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage.enums.MarkDialogStatusEnum;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage.view.MarkDialogFragmentLynxView;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.view.StatusView;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class MarkDialogFullFragment extends DialogFragment implements SceneInterface {
    public static final C1030180co1 Companion = new Object() { // from class: X.0co1
    };
    public final Lazy bottomAreaView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 436));
    public boolean isPlaying;
    public MarkDialogFragmentLynxView markDialogFragmentLynxView;
    public C619670OCc markDialogFragmentVO;
    public StatusView statusView;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/markanchor/page/markpage/MarkDialogFullFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MarkDialogFullFragment";
    }

    private final void gc() {
        ECLogService.INSTANCE.tag("MarkDialogFullFragment").d("gc gc gc");
    }

    private final View getBottomAreaView() {
        return (View) this.bottomAreaView$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws JSONException {
        Context context = getContext();
        if (context != null) {
            DialogShowingManager.Companion.getInstance(context).setECAnchorPanelShowing(false);
        }
        sendJSEvent("pageClose", MarkDialogStatusEnum.PAGE_CLOSE.getStatus());
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        Context context = getContext();
        if (context != null) {
            DialogShowingManager.Companion.getInstance(context).setECAnchorPanelShowing(true);
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LOE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                }
            });
        }
    }

    public final void safeDismiss() {
        try {
            dismissAllowingStateLoss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.markpage.MarkDialogFullFragment", "safdis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void initView() {
        StatusView statusView;
        View view = getView();
        MarkDialogFragmentLynxView markDialogFragmentLynxView = null;
        if (view != null) {
            statusView = (StatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        } else {
            statusView = null;
        }
        this.statusView = statusView;
        if (statusView != null) {
            StatusView.LIZ(statusView, null, 7);
            statusView.setRetryAction(new ALambdaS549S0200000_24(statusView, this, 53));
        }
        View view2 = getView();
        if (view2 != null) {
            markDialogFragmentLynxView = (MarkDialogFragmentLynxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qba);
        }
        this.markDialogFragmentLynxView = markDialogFragmentLynxView;
        if (markDialogFragmentLynxView != null) {
            markDialogFragmentLynxView.LIZ(this.markDialogFragmentVO, new InterfaceC619680OCd() { // from class: X.0dkK
                @Override // X.InterfaceC619680OCd
                public final void onFirstScreen() {
                }

                @Override // X.InterfaceC619680OCd
                public final void onClose() {
                    this.LIZ.safeDismiss();
                }

                @Override // X.InterfaceC619680OCd
                public final void onLoadFail() {
                    StatusView statusView2 = this.LIZ.statusView;
                    if (statusView2 != null) {
                        statusView2.setECStatus(2);
                    }
                }

                @Override // X.InterfaceC619680OCd
                public final void onLoadFailed() {
                    StatusView statusView2 = this.LIZ.statusView;
                    if (statusView2 != null) {
                        statusView2.setECStatus(2);
                    }
                }

                @Override // X.InterfaceC619680OCd
                public final void onLoadStart() {
                    StatusView statusView2 = this.LIZ.statusView;
                    if (statusView2 != null) {
                        statusView2.setVisibility(0);
                    }
                    StatusView statusView3 = this.LIZ.statusView;
                    if (statusView3 != null) {
                        statusView3.setECStatus(0);
                    }
                }

                @Override // X.InterfaceC619680OCd
                public final void LIZ(boolean z) {
                    StatusView statusView2 = this.LIZ.statusView;
                    if (statusView2 != null) {
                        statusView2.setVisibility(8);
                    }
                }

                @Override // X.InterfaceC619680OCd
                public final void LIZIZ(String color, boolean z) {
                    Intrinsics.checkNotNullParameter(color, "color");
                    this.LIZ.updateBottomView(color, z);
                }
            });
        }
    }

    public final void setMarkDialogFragmentVO(C619670OCc c619670OCc) {
        this.markDialogFragmentVO = c619670OCc;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.requestWindowFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (this.isPlaying) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
        }
        gc();
        super.onDismiss(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        Long l;
        super.onCreate(bundle);
        this.isPlaying = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
        setStyle(0, R.style.__res_0x7f1206d2);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        String btm = BtmPointConst.MARK_PAGE.getBtm();
        C619670OCc c619670OCc = this.markDialogFragmentVO;
        if (c619670OCc != null) {
            str = c619670OCc.LJ;
        } else {
            str = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, btm, str);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((Fragment) this);
        BcmParams bcmParams = new BcmParams();
        C619670OCc c619670OCc2 = this.markDialogFragmentVO;
        if (c619670OCc2 != null && (l = c619670OCc2.LIZIZ) != null) {
            bcmParams.put("spu_id", l.longValue());
        }
        btmSDK.setBcmPageParams(pageFinderVia, bcmParams, false);
    }

    private final void sendJSEvent(String event, String str) throws JSONException {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("MarkDialogFullFragment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendJSEvent -> status = ");
        sb.append(str);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        MarkDialogFragmentLynxView markDialogFragmentLynxView = this.markDialogFragmentLynxView;
        if (markDialogFragmentLynxView != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", str);
            Intrinsics.checkNotNullParameter(event, "event");
            IECAnnieXComponent iECAnnieXComponent = markDialogFragmentLynxView.a;
            if (iECAnnieXComponent != null) {
                iECAnnieXComponent.sendJsEvent(event, jSONObject);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 512, 512);
            window.setLayout(-1, -1);
            window.setDimAmount(0.0f);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setWindowAnimations(R.style.__res_0x7f1206d1);
        }
        initView();
    }

    public final void updateBottomView(String str, boolean z) {
        FrameLayout frameLayout;
        View bottomAreaView;
        try {
            Dialog dialog = getDialog();
            if (dialog == null || (frameLayout = (FrameLayout) dialog.findViewById(android.R.id.content)) == null || (bottomAreaView = getBottomAreaView()) == null) {
                return;
            }
            if (z) {
                if (frameLayout.indexOfChild(bottomAreaView) != -1) {
                    return;
                }
                if (str.length() != 0) {
                    bottomAreaView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                }
                frameLayout.addView(bottomAreaView);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, bottomAreaView);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.pag.markpage.MarkDialogFullFragment", "updateBottomView", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0795, viewGroup, false);
    }
}
