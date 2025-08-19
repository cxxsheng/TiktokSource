package kotlin.jvm.internal;

import X.C1069070dok;
import X.C1089060eKz;
import Y.ACListenerS0S0600000_24;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionInfo;
import com.ss.android.ugc.aweme.feed.model.novel.DirectlyDiversionPopupInfo;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareInputEmoticonExp;
import com.ss.android.ugc.aweme.im.share.aweme.only.comment.CommentRootPanelModelWithEditPresenter;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopItemModel;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopItemPresenter;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public class ALambdaS26S0600000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S0600000_24 aLambdaS26S0600000_24, Object obj) {
        LoopItemModel loopItemModel = ((LoopItemPresenter) aLambdaS26S0600000_24.l5).c;
        if (loopItemModel != null && ((Ref.IntRef) aLambdaS26S0600000_24.l3).element == loopItemModel.g) {
            C1089060eKz.LIZ((ShareQrCodeParams) aLambdaS26S0600000_24.l2, (ShareQrcodeConfig) aLambdaS26S0600000_24.l0, (C1069070dok) aLambdaS26S0600000_24.l1, (LiveSharePackage) aLambdaS26S0600000_24.l4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0600000_24 aLambdaS26S0600000_24, Object obj) {
        ViewTreeObserver viewTreeObserver;
        Boolean bool = (Boolean) obj;
        NestedScrollView nestedScrollView = (NestedScrollView) aLambdaS26S0600000_24.l4;
        if (nestedScrollView != null) {
            nestedScrollView.setNestedScrollingEnabled(!bool.booleanValue());
        }
        FrameLayout frameLayout = (FrameLayout) aLambdaS26S0600000_24.l1;
        Intrinsics.checkNotNull(frameLayout);
        Intrinsics.checkNotNull(bool);
        ViewExtentionKt.LIZIZ(frameLayout, bool.booleanValue());
        if (!bool.booleanValue()) {
            if (!ImShareInputEmoticonExp.LIZ()) {
                KeyboardUtils.dismissKeyboard(((CommentRootPanelModelWithEditPresenter) aLambdaS26S0600000_24.l5).getView());
            }
            View view = (View) aLambdaS26S0600000_24.l0;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            NestedScrollView nestedScrollView2 = (NestedScrollView) aLambdaS26S0600000_24.l4;
            if (nestedScrollView2 != null) {
                nestedScrollView2.smoothScrollTo(0, 0);
            }
            FrameLayout frameLayout2 = (FrameLayout) aLambdaS26S0600000_24.l1;
            if (frameLayout2 != null && (viewTreeObserver = frameLayout2.getViewTreeObserver()) != null) {
                final FrameLayout frameLayout3 = (FrameLayout) aLambdaS26S0600000_24.l1;
                final CommentRootPanelModelWithEditPresenter commentRootPanelModelWithEditPresenter = (CommentRootPanelModelWithEditPresenter) aLambdaS26S0600000_24.l5;
                final View view2 = (View) aLambdaS26S0600000_24.l3;
                final View view3 = (View) aLambdaS26S0600000_24.l2;
                final View view4 = (View) aLambdaS26S0600000_24.l0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.03xd
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        int height;
                        int height2;
                        ViewGroup.LayoutParams layoutParams;
                        ViewTreeObserver viewTreeObserver2 = frameLayout3.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                        int height3 = commentRootPanelModelWithEditPresenter.getView().getHeight();
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        View view5 = view2;
                        if (view5 != null) {
                            height = view5.getHeight();
                        } else {
                            height = 0;
                        }
                        int iRoundToInt2 = iRoundToInt + height + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        View view6 = view3;
                        if (view6 != null) {
                            height2 = view6.getHeight();
                        } else {
                            height2 = 0;
                        }
                        int i = height3 - (iRoundToInt2 + height2);
                        if (frameLayout3.getHeight() > i) {
                            View view7 = view4;
                            if (view7 != null) {
                                view7.setVisibility(0);
                            }
                            View view8 = view4;
                            if (view8 != null && (layoutParams = view8.getLayoutParams()) != null) {
                                layoutParams.height = frameLayout3.getHeight() - i;
                            }
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [T, com.ss.android.ugc.aweme.feed.bottombar.novel.DuxInfoPanelDoubleBtnWithCheckBoxActionView, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S0600000_24 aLambdaS26S0600000_24, Object obj) {
        String stayBtnText;
        String btnStr;
        String btnIconUrl;
        ?? configActionView = (DuxInfoPanelDoubleBtnWithCheckBoxActionView) obj;
        Intrinsics.checkNotNullParameter(configActionView, "$this$configActionView");
        DirectlyDiversionPopupInfo popupInfo = ((DirectlyDiversionInfo) aLambdaS26S0600000_24.l4).getPopupInfo();
        String rememberStr = null;
        if (popupInfo != null) {
            stayBtnText = popupInfo.getStayBtnText();
        } else {
            stayBtnText = null;
        }
        ACListenerS0S0600000_24 aCListenerS0S0600000_24 = new ACListenerS0S0600000_24((VideoItemParams) aLambdaS26S0600000_24.l5, (BottomBarInfo) aLambdaS26S0600000_24.l1, (DirectlyDiversionInfo) aLambdaS26S0600000_24.l4, (AppCompatActivity) aLambdaS26S0600000_24.l0, (Ref.ObjectRef) aLambdaS26S0600000_24.l3, (Ref.ObjectRef) aLambdaS26S0600000_24.l2, 0);
        configActionView.getClass();
        configActionView.a.setText(stayBtnText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(configActionView.a, aCListenerS0S0600000_24);
        DirectlyDiversionPopupInfo popupInfo2 = ((DirectlyDiversionInfo) aLambdaS26S0600000_24.l4).getPopupInfo();
        if (popupInfo2 != null) {
            btnStr = popupInfo2.getBtnStr();
        } else {
            btnStr = null;
        }
        DirectlyDiversionPopupInfo popupInfo3 = ((DirectlyDiversionInfo) aLambdaS26S0600000_24.l4).getPopupInfo();
        if (popupInfo3 != null) {
            btnIconUrl = popupInfo3.getBtnIconUrl();
        } else {
            btnIconUrl = null;
        }
        configActionView.LIZ(btnStr, btnIconUrl, new ACListenerS0S0600000_24((VideoItemParams) aLambdaS26S0600000_24.l5, (BottomBarInfo) aLambdaS26S0600000_24.l1, (DirectlyDiversionInfo) aLambdaS26S0600000_24.l4, (AppCompatActivity) aLambdaS26S0600000_24.l0, (Ref.ObjectRef) aLambdaS26S0600000_24.l3, (Ref.ObjectRef) aLambdaS26S0600000_24.l2, 1));
        DirectlyDiversionPopupInfo popupInfo4 = ((DirectlyDiversionInfo) aLambdaS26S0600000_24.l4).getPopupInfo();
        if (popupInfo4 != null) {
            rememberStr = popupInfo4.getRememberStr();
        }
        configActionView.d.setText(rememberStr);
        ((Ref.ObjectRef) aLambdaS26S0600000_24.l2).element = configActionView;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0600000_24(NestedScrollView nestedScrollView, FrameLayout frameLayout, CommentRootPanelModelWithEditPresenter commentRootPanelModelWithEditPresenter, View view, View view2, View view3, int i) {
        super(1);
        this.$t = i;
        this.l4 = nestedScrollView;
        this.l1 = frameLayout;
        this.l5 = commentRootPanelModelWithEditPresenter;
        this.l0 = view;
        this.l3 = view2;
        this.l2 = view3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S0600000_24(DirectlyDiversionInfo directlyDiversionInfo, DirectlyDiversionInfo directlyDiversionInfo2, Ref.ObjectRef<DuxInfoPanelDoubleBtnWithCheckBoxActionView> objectRef, VideoItemParams videoItemParams, BottomBarInfo bottomBarInfo, AppCompatActivity appCompatActivity, Ref.ObjectRef<DuxBasicPanel> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l4 = directlyDiversionInfo;
        this.l2 = directlyDiversionInfo2;
        this.l5 = objectRef;
        this.l1 = videoItemParams;
        this.l0 = bottomBarInfo;
        this.l3 = appCompatActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0600000_24(Ref.IntRef intRef, LoopItemPresenter loopItemPresenter, ShareQrcodeConfig shareQrcodeConfig, C1069070dok c1069070dok, ShareQrCodeParams shareQrCodeParams, LiveSharePackage liveSharePackage, int i) {
        super(1);
        this.$t = i;
        this.l3 = intRef;
        this.l5 = loopItemPresenter;
        this.l0 = shareQrcodeConfig;
        this.l1 = c1069070dok;
        this.l2 = shareQrCodeParams;
        this.l4 = liveSharePackage;
    }
}
