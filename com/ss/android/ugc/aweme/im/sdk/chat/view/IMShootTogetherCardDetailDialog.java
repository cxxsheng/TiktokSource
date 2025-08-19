package com.ss.android.ugc.aweme.im.sdk.chat.view;

import X.C0CVU;
import X.C0FF8;
import X.C0MGX;
import X.C1273204rn;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C20433414qf;
import X.C20456814uR;
import X.C2256591DDy;
import X.C2405581IzZ;
import X.C2405591Iza;
import X.C557770LnQ;
import X.C557850LnY;
import X.C557860LnZ;
import X.C557930Lng;
import X.C559020LpR;
import X.InterfaceC2256481DDn;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMShootTogetherCardDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.exview.ImImageView;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class IMShootTogetherCardDetailDialog extends BottomSheetDialogFragment implements InterfaceC2256481DDn {
    public static final int BOTTOM_LINK_HEIGHT;
    public static final C557770LnQ Companion = new C557770LnQ();
    public static final int GROUP_CHAT_ADDITION_HEIGHT;
    public static final int GROUP_CHAT_DIALOG_HEIGHT;
    public static float MAX_HEIGHT;
    public static final int PRIVATE_CHAT_DIALOG_HEIGHT;
    public static int SCREEN_WIDTH;
    public static final int SINGLE_CHAT_ADDITION_HEIGHT;
    public static final boolean isFoldDevice;
    public ViewGroup bottomLink;
    public ViewGroup bottomSheetContentView;
    public boolean clickedToJoin;
    public ImImageView closeIv;
    public String enterFrom = "";
    public String enterMethod = "";
    public int fromPanel;
    public DuxTextView headerDescTv;
    public DuxTextView headerTitleTv;
    public View.OnLayoutChangeListener layoutChangeListener;
    public Message msg;
    public ShootTogetherContent msgContent;
    public RecyclerView recyclerView;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.clickedToJoin) {
            dismissAllowingStateLoss();
        }
    }

    private final void updateLayoutOnFoldDevice() {
        ViewGroup viewGroup;
        if (isFoldDevice && (viewGroup = this.bottomSheetContentView) != null) {
            View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0LnW
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View v, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    AppCompatDialog appCompatDialog;
                    View viewFindViewById;
                    ViewParent parent;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    ViewGroup.LayoutParams layoutParams;
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (i == i5 && i2 == i6 && i4 == i8 && i3 == i7) {
                        return;
                    }
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null) {
                        IMShootTogetherCardDetailDialog iMShootTogetherCardDetailDialog = this.a;
                        int iCalculateDialogHeight = (int) iMShootTogetherCardDetailDialog.calculateDialogHeight(iMShootTogetherCardDetailDialog.msg, iMShootTogetherCardDetailDialog.msgContent);
                        if (iCalculateDialogHeight > 0) {
                            View view = null;
                            if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                                Object parent2 = viewFindViewById.getParent();
                                if (parent2 instanceof CoordinatorLayout) {
                                    view = (View) parent2;
                                }
                                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                                if (bottomSheetBehaviorFrom != null) {
                                    ViewGroup viewGroup2 = iMShootTogetherCardDetailDialog.bottomSheetContentView;
                                    if (viewGroup2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.rmz)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                                        layoutParams.height = iCalculateDialogHeight;
                                    }
                                    bottomSheetBehaviorFrom.setPeekHeight(iCalculateDialogHeight);
                                }
                                if (view != null && (parent = view.getParent()) != null) {
                                    parent.requestLayout();
                                }
                            }
                        }
                    }
                    this.a.bindPictures();
                }
            };
            this.layoutChangeListener = onLayoutChangeListener;
            viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        View.OnLayoutChangeListener onLayoutChangeListener;
        super.onDestroy();
        ViewGroup viewGroup = this.bottomSheetContentView;
        if (viewGroup != null && (onLayoutChangeListener = this.layoutChangeListener) != null) {
            viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
        EventBusWrapper.unregister(this);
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2682));
        }
    }

    static {
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        GROUP_CHAT_DIALOG_HEIGHT = eCDensityUtil.getDp(585);
        PRIVATE_CHAT_DIALOG_HEIGHT = eCDensityUtil.getDp(342);
        SCREEN_WIDTH = ScreenUtils.getScreenWidth(C1740710vI2.LIZJ());
        isFoldDevice = IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
        MAX_HEIGHT = (ScreenUtils.getScreenHeight(C1740710vI2.LIZJ()) * 90) / 100.0f;
        SINGLE_CHAT_ADDITION_HEIGHT = eCDensityUtil.getDp(145);
        GROUP_CHAT_ADDITION_HEIGHT = eCDensityUtil.getDp(195);
        BOTTOM_LINK_HEIGHT = eCDensityUtil.getDp(40);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v2, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.ss.android.ugc.aweme.base.model.UrlModel] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.ss.android.ugc.aweme.base.model.UrlModel] */
    public final void bindPictures() {
        int iIntValue;
        int iIntValue2;
        GridLayoutManager gridLayoutManager;
        List<CollaboratePhotosUserInfo> userInfo;
        Integer playProgressDenominator;
        Integer playProgressNumerator;
        if (this.recyclerView != null && this.msgContent != null) {
            ArrayList arrayList = new ArrayList();
            ShootTogetherContent shootTogetherContent = this.msgContent;
            if (shootTogetherContent != null && (playProgressNumerator = shootTogetherContent.getPlayProgressNumerator()) != null) {
                iIntValue = playProgressNumerator.intValue();
            } else {
                iIntValue = 0;
            }
            ShootTogetherContent shootTogetherContent2 = this.msgContent;
            if (shootTogetherContent2 != null && (playProgressDenominator = shootTogetherContent2.getPlayProgressDenominator()) != null) {
                iIntValue2 = playProgressDenominator.intValue();
            } else {
                iIntValue2 = 0;
            }
            ShootTogetherContent shootTogetherContent3 = this.msgContent;
            ?? avatarSmall = 0;
            if (shootTogetherContent3 != null && (userInfo = shootTogetherContent3.getUserInfo()) != null) {
                for (CollaboratePhotosUserInfo collaboratePhotosUserInfo : userInfo) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(collaboratePhotosUserInfo.getUid());
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "shootTogetherFeedVH";
                    IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, avatarSmall);
                    UrlModel urlModelCreateUrlModel = createUrlModel(collaboratePhotosUserInfo.getUrl());
                    if (iMUserLJIILJJIL != null) {
                        avatarSmall = iMUserLJIILJJIL.getAvatarSmall();
                    }
                    arrayList.add(new C557930Lng(1, urlModelCreateUrlModel, avatarSmall, this.msgContent, this.enterFrom, this.enterMethod, this.fromPanel));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IMShootTogetherCardDetailDialog, add user: ");
                    sb.append(collaboratePhotosUserInfo.getUid());
                    ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
                    avatarSmall = 0;
                }
            }
            if (this.msg != null && iIntValue < iIntValue2) {
                arrayList.add(0, new C557930Lng(0, null, null, this.msgContent, this.enterFrom, this.enterMethod, this.fromPanel));
                ShootTogetherHelper.LJIILLIIL("IMShootTogetherCardDetailDialog, add to join to data");
            }
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 2));
                C557860LnZ c557860LnZ = new C557860LnZ();
                c557860LnZ.a = arrayList;
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    gridLayoutManager = (GridLayoutManager) layoutManager;
                } else {
                    gridLayoutManager = null;
                }
                c557860LnZ.b = gridLayoutManager;
                c557860LnZ.c = this.msg;
                c557860LnZ.d = new ALambdaS844S0100000_13(this, 560);
                recyclerView.setAdapter(c557860LnZ);
            }
        }
    }

    private final UrlModel createUrlModel(EncryptUrlModel encryptUrlModel) {
        if (encryptUrlModel == null) {
            return null;
        }
        return C0MGX.LJ(EncryptUrlModel.convert(encryptUrlModel, ""), "");
    }

    private final void bindBottomLinkText(C557850LnY c557850LnY) {
        TextView textView;
        ViewGroup viewGroup = this.bottomLink;
        if (viewGroup != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ovt)) != null) {
            textView.setText(c557850LnY.LIZLLL);
        }
        ViewGroup viewGroup2 = this.bottomLink;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS26S0200000_13(viewGroup2, this, 56));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String string;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        Message message = this.msg;
        if (message != null) {
            string = Long.valueOf(message.getConversationShortId()).toString();
        } else {
            string = null;
        }
        ShootTogetherHelper.LJIJI(string, false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C0CVU event) {
        String conversationId;
        Intrinsics.checkNotNullParameter(event, "event");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Message message = this.msg;
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII != null && Intrinsics.areEqual(event.LIZ, conversationLJII.getConversationId())) {
            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMShootTogetherDetailDialog CloseSTDetailPageEvent dismissAllowingStateLoss, event=");
            sb.append(event);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            dismissAllowingStateLoss();
        }
    }

    private final void bindHeader(C557850LnY c557850LnY) {
        String string;
        Integer playProgressDenominator;
        String string2;
        Integer playProgressNumerator;
        DuxTextView duxTextView = this.headerTitleTv;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        DuxTextView duxTextView2 = this.headerDescTv;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
        ImImageView imImageView = this.closeIv;
        if (imImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imImageView, new ACListenerS26S0200000_13(imImageView, this, 57));
        }
        DuxTextView duxTextView3 = this.headerTitleTv;
        if (duxTextView3 != null && !TextUtils.isEmpty(c557850LnY.LIZ)) {
            duxTextView3.setVisibility(0);
            duxTextView3.setText(c557850LnY.LIZ);
        }
        DuxTextView duxTextView4 = this.headerDescTv;
        if (duxTextView4 != null && !TextUtils.isEmpty(c557850LnY.LIZIZ)) {
            duxTextView4.setVisibility(0);
            String str = c557850LnY.LIZIZ;
            ShootTogetherContent shootTogetherContent = this.msgContent;
            String str2 = "0";
            if (shootTogetherContent == null || (playProgressNumerator = shootTogetherContent.getPlayProgressNumerator()) == null || (string = playProgressNumerator.toString()) == null) {
                string = "0";
            }
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "{0}", string, false, 4, (Object) null);
            ShootTogetherContent shootTogetherContent2 = this.msgContent;
            if (shootTogetherContent2 != null && (playProgressDenominator = shootTogetherContent2.getPlayProgressDenominator()) != null && (string2 = playProgressDenominator.toString()) != null) {
                str2 = string2;
            }
            duxTextView4.setText(StringsKt__StringsJVMKt.replace$default(strReplace$default, "{1}", str2, false, 4, (Object) null));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0LnX
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                ViewGroup.LayoutParams layoutParams;
                this.a.onDialogShow();
                IMShootTogetherCardDetailDialog iMShootTogetherCardDetailDialog = this.a;
                int iCalculateDialogHeight = (int) iMShootTogetherCardDetailDialog.calculateDialogHeight(iMShootTogetherCardDetailDialog.msg, iMShootTogetherCardDetailDialog.msgContent);
                if (iCalculateDialogHeight > 0) {
                    Dialog dialog = dialogOnCreateDialog;
                    View view = null;
                    if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                        IMShootTogetherCardDetailDialog iMShootTogetherCardDetailDialog2 = this.a;
                        Object parent2 = viewFindViewById.getParent();
                        if (parent2 instanceof CoordinatorLayout) {
                            view = (View) parent2;
                        }
                        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                        if (bottomSheetBehaviorFrom != null) {
                            ViewGroup viewGroup = iMShootTogetherCardDetailDialog2.bottomSheetContentView;
                            if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rmz)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                                layoutParams.height = iCalculateDialogHeight;
                            }
                            bottomSheetBehaviorFrom.setPeekHeight(iCalculateDialogHeight);
                        }
                        if (view != null && (parent = view.getParent()) != null) {
                            parent.requestLayout();
                        }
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
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0LnS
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

    private final void initView(View view) {
        boolean zLIZIZ;
        C557850LnY c557850LnY;
        this.closeIv = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab);
        this.headerTitleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kmh);
        this.headerDescTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.klq);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou);
        this.bottomLink = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ovy);
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        Message message = this.msg;
        if (message != null) {
            zLIZIZ = C20456814uR.LIZIZ(message);
        } else {
            zLIZIZ = true;
        }
        Message message2 = this.msg;
        String str = "";
        if (message2 != null) {
            Long.valueOf(message2.getConversationShortId()).toString();
        }
        if (zLIZIZ) {
            C2405581IzZ c2405581IzZ = (C2405581IzZ) ShootTogetherHelper.LJI().getFirst();
            String strLJIIIZ = c2405581IzZ.LJIIIZ();
            if (strLJIIIZ == null) {
                strLJIIIZ = "";
            }
            String strLJI = c2405581IzZ.LJI();
            if (strLJI == null) {
                strLJI = "";
            }
            String strLJII = c2405581IzZ.LJII();
            if (strLJII == null) {
                strLJII = "";
            }
            String strLJIIIIZZ = c2405581IzZ.LJIIIIZZ();
            if (strLJIIIIZZ != null) {
                str = strLJIIIIZZ;
            }
            c557850LnY = new C557850LnY(strLJIIIZ, strLJI, strLJII, str);
        } else {
            C2405591Iza c2405591Iza = (C2405591Iza) ShootTogetherHelper.LJI().getSecond();
            String strLJIIIZ2 = c2405591Iza.LJIIIZ();
            if (strLJIIIZ2 == null) {
                strLJIIIZ2 = "";
            }
            String strLJI2 = c2405591Iza.LJI();
            if (strLJI2 == null) {
                strLJI2 = "";
            }
            String strLJII2 = c2405591Iza.LJII();
            if (strLJII2 == null) {
                strLJII2 = "";
            }
            String strLJIIIIZZ2 = c2405591Iza.LJIIIIZZ();
            if (strLJIIIIZZ2 != null) {
                str = strLJIIIIZZ2;
            }
            c557850LnY = new C557850LnY(strLJIIIZ2, strLJI2, strLJII2, str);
        }
        bindHeader(c557850LnY);
        bindPictures();
        bindBottomLinkText(c557850LnY);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ShootTogetherContent shootTogetherContent;
        Long lValueOf;
        super.onCreate(bundle);
        this.clickedToJoin = false;
        setStyle(1, R.style.__res_0x7f120900);
        Bundle arguments = getArguments();
        String string = null;
        if (arguments != null) {
            this.msg = (Message) arguments.getSerializable(PushMessageHelper.KEY_MESSAGE);
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(this.msg, true);
            if (baseContentLJLIL instanceof ShootTogetherContent) {
                shootTogetherContent = (ShootTogetherContent) baseContentLJLIL;
            } else {
                shootTogetherContent = null;
            }
            this.msgContent = shootTogetherContent;
            Serializable serializable = arguments.getSerializable("key_enter_from");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.String");
            this.enterFrom = (String) serializable;
            Serializable serializable2 = arguments.getSerializable("key_enter_method");
            Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type kotlin.String");
            this.enterMethod = (String) serializable2;
            Serializable serializable3 = arguments.getSerializable("key_from_panel");
            Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type kotlin.Int");
            this.fromPanel = ((Integer) serializable3).intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMShootTogetherCardDetailDialog, messageId=");
            Message message = this.msg;
            if (message != null) {
                lValueOf = Long.valueOf(message.getMsgId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        }
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        Message message2 = this.msg;
        if (message2 != null) {
            string = Long.valueOf(message2.getConversationShortId()).toString();
        }
        ShootTogetherHelper.LJIJI(string, true);
        EventBusWrapper.register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ShootTogetherContent shootTogetherContent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Message message = this.msg;
        if (message != null && (shootTogetherContent = this.msgContent) != null) {
            C559020LpR.LIZLLL(message, shootTogetherContent, this.enterFrom, this.enterMethod, this.fromPanel, "show", "");
        }
    }

    public final float calculateDialogHeight(Message message, ShootTogetherContent shootTogetherContent) {
        int size;
        if (message != null && shootTogetherContent != null && SCREEN_WIDTH >= 1) {
            if (isFoldDevice) {
                SCREEN_WIDTH = ScreenUtils.getScreenWidth(C1740710vI2.LIZJ());
                MAX_HEIGHT = (ScreenUtils.getScreenHeight(C1740710vI2.LIZJ()) * 90) / 100.0f;
            }
            int dp = (SCREEN_WIDTH - ECDensityUtil.INSTANCE.getDp(16)) / 2;
            List<CollaboratePhotosUserInfo> userInfo = shootTogetherContent.getUserInfo();
            if (userInfo != null) {
                size = userInfo.size();
            } else {
                size = 1;
            }
            return RangesKt___RangesKt.coerceAtMost((dp * ((size / 2) + 1)) + GROUP_CHAT_ADDITION_HEIGHT, MAX_HEIGHT);
        }
        return -1.0f;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1c50, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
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
