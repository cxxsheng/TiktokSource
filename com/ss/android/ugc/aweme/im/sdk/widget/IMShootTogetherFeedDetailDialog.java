package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C0FF8;
import X.C0L3Z;
import X.C0MGX;
import X.C1740710vI2;
import X.C1843260xxR;
import X.C1DEC;
import X.C20997084i;
import X.C557950Lni;
import X.C559020LpR;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.widget.IMShootTogetherFeedDetailDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public final class IMShootTogetherFeedDetailDialog extends BottomSheetDialogFragment implements IMPadComponent {
    public static final C0L3Z Companion = new Object() { // from class: X.0L3Z
    };
    public static final float DIALOG_HEIGHT_MAX = (ScreenUtils.getScreenHeight(C1740710vI2.LIZJ()) * 60) / 100.0f;
    public static final int FIXED_DIALOG_HEIGHT = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 440, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int SCREEN_WIDTH = ScreenUtils.getScreenWidth(C1740710vI2.LIZJ());
    public static final boolean isFoldDevice = PlatformAbility.LIZIZ.getPad().isFoldDevice();
    public ViewGroup bottomSheetContentView;
    public Object handle;
    public View.OnLayoutChangeListener layoutChangeListener;
    public Message msg;
    public ShootTogetherContent msgContent;
    public RecyclerView recyclerView;

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void executePadAdaptOperation() {
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public int getPadAdaptMaxHeight(float f, float f2) {
        return -1;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
        return null;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public IMShootTogetherFeedDetailDialog getPointer() {
        return this;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public boolean isNeedTopBar() {
        return true;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public Object getHandle() {
        return this.handle;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public IMPadComponent.Type type() {
        return IMPadComponent.Type.IPadDialogAdapter;
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public C1DEC getPadAdaptDialogConfig() {
        return C1843260xxR.LIZ();
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public /* bridge */ /* synthetic */ Object getPointer() {
        getPointer();
        return this;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        View.OnLayoutChangeListener onLayoutChangeListener;
        super.onDestroy();
        ViewGroup viewGroup = this.bottomSheetContentView;
        if (viewGroup != null && (onLayoutChangeListener = this.layoutChangeListener) != null) {
            viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        PlatformAbility.LIZIZ.getPad().LJIILL(this);
    }

    private final void updateLayoutOnFoldDevice() {
        ViewGroup viewGroup;
        if (isFoldDevice && (viewGroup = this.bottomSheetContentView) != null) {
            View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0Lnl
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View v, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (i == i5 && i2 == i6 && i4 == i8 && i3 == i7) {
                        return;
                    }
                    this.a.initView();
                }
            };
            this.layoutChangeListener = onLayoutChangeListener;
            viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
        }
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2928));
        }
    }

    public final void initView() {
        List<CollaboratePhotosUserInfo> userInfo;
        String string;
        String string2;
        UrlModel avatarSmall;
        if (this.recyclerView != null && this.msgContent != null) {
            ArrayList arrayList = new ArrayList();
            ShootTogetherContent shootTogetherContent = this.msgContent;
            GridLayoutManager gridLayoutManager = null;
            if (shootTogetherContent != null && (userInfo = shootTogetherContent.getUserInfo()) != null) {
                for (CollaboratePhotosUserInfo collaboratePhotosUserInfo : userInfo) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IMShootTogetherFeedDetailDialog, add user: ");
                    Long uid = collaboratePhotosUserInfo.getUid();
                    if (uid != null) {
                        string = uid.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
                    C0FF8 c0ff8 = new C0FF8();
                    Long uid2 = collaboratePhotosUserInfo.getUid();
                    if (uid2 != null) {
                        string2 = uid2.toString();
                    } else {
                        string2 = null;
                    }
                    c0ff8.LIZ.LIZ = string2;
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "shootTogetherFeedVH";
                    IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                    UrlModel urlModelCreateUrlModel = createUrlModel(collaboratePhotosUserInfo.getUrl());
                    if (iMUserLJIILJJIL != null) {
                        avatarSmall = iMUserLJIILJJIL.getAvatarSmall();
                    } else {
                        avatarSmall = null;
                    }
                    arrayList.add(new C20997084i(urlModelCreateUrlModel, avatarSmall));
                }
            }
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 2));
                C557950Lni c557950Lni = new C557950Lni();
                c557950Lni.a = arrayList;
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    gridLayoutManager = (GridLayoutManager) layoutManager;
                }
                c557950Lni.b = gridLayoutManager;
                recyclerView.setAdapter(c557950Lni);
            }
        }
    }

    @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
    public void setHandle(Object obj) {
        this.handle = obj;
    }

    private final UrlModel createUrlModel(EncryptUrlModel encryptUrlModel) {
        if (encryptUrlModel == null) {
            return null;
        }
        return C0MGX.LJ(EncryptUrlModel.convert(encryptUrlModel, ""), "");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ShootTogetherContent shootTogetherContent;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120900);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.msg = (Message) arguments.getSerializable(PushMessageHelper.KEY_MESSAGE);
            Serializable serializable = arguments.getSerializable("key_message_content");
            if (serializable instanceof ShootTogetherContent) {
                shootTogetherContent = (ShootTogetherContent) serializable;
            } else {
                shootTogetherContent = null;
            }
            this.msgContent = shootTogetherContent;
        }
        PlatformAbility.LIZIZ.getPad().LJIIL(this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0Lnk
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                ViewGroup.LayoutParams layoutParams;
                this.a.onDialogShow();
                Dialog dialog = dialogOnCreateDialog;
                View view = null;
                if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    IMShootTogetherFeedDetailDialog iMShootTogetherFeedDetailDialog = this.a;
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    }
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        ViewGroup viewGroup = iMShootTogetherFeedDetailDialog.bottomSheetContentView;
                        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rmz)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                            IMShootTogetherFeedDetailDialog.Companion.getClass();
                            layoutParams.height = IMShootTogetherFeedDetailDialog.FIXED_DIALOG_HEIGHT;
                        }
                        IMShootTogetherFeedDetailDialog.Companion.getClass();
                        bottomSheetBehaviorFrom.setPeekHeight(IMShootTogetherFeedDetailDialog.FIXED_DIALOG_HEIGHT);
                    }
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestLayout();
                    }
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0LLa
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismissAllowingStateLoss();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ShootTogetherContent shootTogetherContent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Message message = this.msg;
        if (message != null && (shootTogetherContent = this.msgContent) != null) {
            C559020LpR.LIZLLL(message, shootTogetherContent, "chat", "click_group_photo_detail", 0, "show", "");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1c54, viewGroup, false);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rou);
        initView();
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            viewGroup2 = null;
        }
        this.bottomSheetContentView = viewGroup2;
        updateLayoutOnFoldDevice();
        return this.bottomSheetContentView;
    }
}
