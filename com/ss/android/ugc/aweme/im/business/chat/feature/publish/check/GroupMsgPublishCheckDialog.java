package com.ss.android.ugc.aweme.im.business.chat.feature.publish.check;

import X.C1723450uqC;
import X.C1755170vfM;
import X.C1830880xdT;
import X.C1835340xkf;
import X.C1846880y3H;
import X.C20433414qf;
import X.C398880Fdj;
import X.C555440Ljf;
import X.InterfaceC398910Fdm;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupMsgPublishCheckItemBlock;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupValidateInfoResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.ValidateResult;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.GroupChatBlockWrapper;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes31.dex */
public final class GroupMsgPublishCheckDialog extends BottomSheetDialogFragment {
    public static final Companion Companion = new Companion();
    public DuxTextView actionView;
    public GroupChatBlockWrapper blockManager;
    public View closeBtn;
    public String conversationId;
    public Map<String, String> mobExt = MapsKt__MapsKt.emptyMap();
    public Function0<Unit> nextListener;
    public GroupValidateInfoResponse response;
    public View rootView;
    public RemoteImageView titleView;

    @JvmStatic
    public static final void open(C1830880xdT c1830880xdT) {
        Companion.getClass();
        Companion.LIZ(c1830880xdT);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        GroupChatBlockWrapper groupChatBlockWrapper = this.blockManager;
        if (groupChatBlockWrapper != null) {
            groupChatBlockWrapper.LIZJ();
        }
        this.nextListener = null;
    }

    private final boolean isPadOrFold() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getPad().isPad() && !platformAbility.getPad().isFoldDevice()) {
            return false;
        }
        return true;
    }

    private final void adapterWidthForPad() {
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        if (isPadOrFold()) {
            float fDp = UExKt.dp(390);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = RangesKt___RangesKt.coerceAtMost((int) fDp, UIUtils.getScreenWidth(getContext()));
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }

    private final void bindDescView() {
        MsgPublishPanelInfo msgPublishPanelInfoLJJLIIIJLJLI;
        GroupValidateInfoResponse groupValidateInfoResponse = this.response;
        if (groupValidateInfoResponse != null && (msgPublishPanelInfoLJJLIIIJLJLI = groupValidateInfoResponse.LJJLIIIJLJLI()) != null) {
            View view = this.rootView;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v02)).setText(msgPublishPanelInfoLJJLIIIJLJLI.LIZLLL());
            View view3 = this.rootView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                view2 = view3;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fns)).setText(msgPublishPanelInfoLJJLIIIJLJLI.LIZIZ());
        }
    }

    private final void initParams() {
        String string;
        GroupValidateInfoResponse groupValidateInfoResponse;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("conversation_id")) == null) {
            string = "";
        }
        this.conversationId = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            groupValidateInfoResponse = (GroupValidateInfoResponse) arguments2.getParcelable("group_validate_info");
        } else {
            groupValidateInfoResponse = null;
        }
        this.response = groupValidateInfoResponse;
    }

    private final void bindTitleView() {
        MsgPublishPanelInfo msgPublishPanelInfoLJJLIIIJLJLI;
        View view = this.rootView;
        RemoteImageView remoteImageView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u7g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.titleView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GroupValidateInfoResponse groupValidateInfoResponse = this.response;
        if (groupValidateInfoResponse != null && (msgPublishPanelInfoLJJLIIIJLJLI = groupValidateInfoResponse.LJJLIIIJLJLI()) != null) {
            RemoteImageView remoteImageView2 = this.titleView;
            if (remoteImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
            } else {
                remoteImageView = remoteImageView2;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ("cause_GroupMsgPublishCheckDialog");
            c555440Ljf.LIZ.setUrlModel(msgPublishPanelInfoLJJLIIIJLJLI.LIZJ());
            c555440Ljf.LIZ.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0QdA
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    int height;
                    int width;
                    ImageInfo imageInfo = (ImageInfo) obj;
                    super.onFinalImageSet(str, imageInfo, animatable);
                    if (imageInfo != null) {
                        height = imageInfo.getHeight();
                        width = imageInfo.getWidth();
                    } else {
                        height = 276;
                        width = 390;
                    }
                    RemoteImageView remoteImageView3 = this.LIZ.titleView;
                    RemoteImageView remoteImageView4 = null;
                    if (remoteImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleView");
                        remoteImageView3 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = remoteImageView3.getLayoutParams();
                    layoutParams.height = (int) (((height * 1.0d) / width) * 1.0d * UIUtils.getScreenWidth(this.LIZ.getContext()));
                    RemoteImageView remoteImageView5 = this.LIZ.titleView;
                    if (remoteImageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleView");
                    } else {
                        remoteImageView4 = remoteImageView5;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView4, layoutParams);
                }
            });
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
    }

    private final void initBlock() {
        String string;
        C398880Fdj c398880Fdj = new C398880Fdj();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        FragmentActivity activity = ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846880y3H.LIZ);
        Intrinsics.checkNotNullParameter(activity, "activity");
        c398880Fdj.LIZ = activity;
        String convID = this.conversationId;
        if (convID == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            convID = null;
        }
        Intrinsics.checkNotNullParameter(convID, "convID");
        c398880Fdj.LIZJ = convID;
        c398880Fdj.LJ = new C1755170vfM() { // from class: X.0vfY
            @Override // X.C1755170vfM, X.C1755260vfV, X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // X.C1755170vfM
            public final C1755200vfP LJJJI() {
                C1755200vfP c1755200vfP = new C1755200vfP() { // from class: X.0vfX
                    @Override // X.C1755200vfP, X.C1755260vfV, X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // X.C1755200vfP, X.C1755260vfV, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
                    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
                        View viewLJIIZILJ = super.LJIIZILJ(context, layoutConfig);
                        viewLJIIZILJ.setBackgroundResource(R.drawable.im_bg_msg_publish_group);
                        return viewLJIIZILJ;
                    }
                };
                LJJIIZ(c1755200vfP, true);
                return c1755200vfP;
            }
        };
        final GroupValidateInfoResponse groupValidateInfoResponse = this.response;
        c398880Fdj.LIZLLL = new InterfaceC398910Fdm<C1755170vfM>(groupValidateInfoResponse) { // from class: X.0vfZ
            public final GroupValidateInfoResponse LIZ;

            {
                this.LIZ = groupValidateInfoResponse;
            }

            @Override // X.InterfaceC398910Fdm
            public final void LIZ(C1755170vfM rootBlock) {
                List<ValidateResult> listLJJLIIJ;
                Intrinsics.checkNotNullParameter(rootBlock, "rootBlock");
                C1755200vfP c1755200vfPLJJJI = rootBlock.LJJJI();
                GroupValidateInfoResponse groupValidateInfoResponse2 = this.LIZ;
                if (groupValidateInfoResponse2 != null && (listLJJLIIJ = groupValidateInfoResponse2.LJJLIIJ()) != null) {
                    Iterator<T> it = listLJJLIIJ.iterator();
                    while (it.hasNext()) {
                        GroupMsgPublishCheckItemBlock groupMsgPublishCheckItemBlock = new GroupMsgPublishCheckItemBlock((ValidateResult) it.next());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, UExKt.LIZIZ(52));
                        layoutParams.leftMargin = C0FDZ.LIZ(16);
                        layoutParams.rightMargin = C0FDZ.LIZ(16);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams2.leftMargin = C0FDZ.LIZ(16);
                        layoutParams2.rightMargin = C0FDZ.LIZ(16);
                        c1755200vfPLJJJI.getClass();
                        if (((ArrayList) c1755200vfPLJJJI.s).size() > 0) {
                            C0FQ7 c0fq7 = new C0FQ7(null, null, 0, 63);
                            c0fq7.LJFF = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("disable_padding", ProfileManager.VERSION));
                            C1755310vfa c1755310vfa = new C1755310vfa(c0fq7);
                            groupMsgPublishCheckItemBlock.c = c1755310vfa;
                            c1755200vfPLJJJI.LJJIIJZLJL(c1755310vfa, layoutParams2, true);
                            c1755200vfPLJJJI.LJJIIJZLJL(groupMsgPublishCheckItemBlock, layoutParams, true);
                        } else {
                            c1755200vfPLJJJI.LJJIIJZLJL(groupMsgPublishCheckItemBlock, layoutParams, true);
                        }
                        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("block added, child = ");
                        sb.append(GroupMsgPublishCheckItemBlock.class.getSimpleName());
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    }
                }
            }
        };
        c398880Fdj.LIZJ(GroupChatBlockWrapper.FROM.MSG_PUBLISH_CHECK);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        c398880Fdj.LIZIZ("enter_from", string);
        this.blockManager = c398880Fdj.LIZ();
    }

    private final void initView() {
        View viewLIZIZ;
        adapterWidthForPad();
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k89);
        GroupChatBlockWrapper groupChatBlockWrapper = this.blockManager;
        if (groupChatBlockWrapper != null) {
            Intrinsics.checkNotNull(viewGroup);
            viewLIZIZ = groupChatBlockWrapper.LIZIZ(viewGroup);
        } else {
            viewLIZIZ = null;
        }
        if (viewLIZIZ != null) {
            viewLIZIZ.setVisibility(0);
        }
        if (viewGroup != null) {
            viewGroup.addView(viewLIZIZ, 0);
        }
        View view2 = this.rootView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.k87);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.closeBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS73S0100000_36(this, 18));
        bindTitleView();
        bindActionView();
        bindDescView();
    }

    private final void bindActionView() {
        String string;
        MsgPublishPanelInfo msgPublishPanelInfoLJJLIIIJLJLI;
        String string2;
        MsgPublishPanelInfo msgPublishPanelInfoLJJLIIIJLJLI2;
        List<ValidateResult> listLJJLIIJ;
        View view = this.rootView;
        DuxTextView duxTextView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k88);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.actionView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GroupValidateInfoResponse groupValidateInfoResponse = this.response;
        boolean z = false;
        if (groupValidateInfoResponse != null && (listLJJLIIJ = groupValidateInfoResponse.LJJLIIJ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJJLIIJ) {
                if (Intrinsics.areEqual(((ValidateResult) obj).LIZIZ(), Boolean.FALSE)) {
                    arrayList.add(obj);
                }
            }
            if (!(!arrayList.isEmpty())) {
                z = true;
            }
        }
        DuxTextView duxTextView2 = this.actionView;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionView");
            duxTextView2 = null;
        }
        duxTextView2.setEnabled(z);
        if (z) {
            DuxTextView duxTextView3 = this.actionView;
            if (duxTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionView");
                duxTextView3 = null;
            }
            GroupValidateInfoResponse groupValidateInfoResponse2 = this.response;
            if (groupValidateInfoResponse2 == null || (msgPublishPanelInfoLJJLIIIJLJLI2 = groupValidateInfoResponse2.LJJLIIIJLJLI()) == null || (string2 = msgPublishPanelInfoLJJLIIIJLJLI2.LIZ()) == null) {
                Context context = getContext();
                if (context != null) {
                    string2 = context.getString(R.string.__res_0x7f114b34);
                } else {
                    string2 = null;
                }
            }
            duxTextView3.setText(string2);
            DuxTextView duxTextView4 = this.actionView;
            if (duxTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionView");
            } else {
                duxTextView = duxTextView4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS73S0100000_36(this, 17));
            return;
        }
        DuxTextView duxTextView5 = this.actionView;
        if (duxTextView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionView");
            duxTextView5 = null;
        }
        GroupValidateInfoResponse groupValidateInfoResponse3 = this.response;
        if (groupValidateInfoResponse3 == null || (msgPublishPanelInfoLJJLIIIJLJLI = groupValidateInfoResponse3.LJJLIIIJLJLI()) == null || (string = msgPublishPanelInfoLJJLIIIJLJLI.LIZ()) == null) {
            Context context2 = getContext();
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f114b35);
            } else {
                string = null;
            }
        }
        duxTextView5.setText(string);
        DuxTextView duxTextView6 = this.actionView;
        if (duxTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionView");
            duxTextView6 = null;
        }
        duxTextView6.setBackgroundResource(R.drawable.im_group_bg_msg_publish_icon_disable);
        DuxTextView duxTextView7 = this.actionView;
        if (duxTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionView");
        } else {
            duxTextView = duxTextView7;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new View.OnClickListener() { // from class: X.04jF
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1220204jF.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1220204jF viewOnClickListenerC1220204jF, View view2) {
                String simpleName;
                viewOnClickListenerC1220204jF.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1220204jF.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.pu.che1.GroupMsgPublishCheckDialog$bindActionView$2", "com_ss_android_ugc_aweme_im_business_chat_feature_publish_check_GroupMsgPublishCheckDialog$bindActionView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void setOnNextListener(Function0<Unit> function0) {
        this.nextListener = function0;
    }

    public final void setMobExt(Map<String, String> mobExt) {
        Intrinsics.checkNotNullParameter(mobExt, "mobExt");
        this.mobExt = mobExt;
    }

    /* loaded from: classes23.dex */
    public static class InnerDialog extends BaseBottomShareDialog {
        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
        @Deprecated(message = "不走这里")
        public int getContentResId() {
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            super.onStateChanged(lifecycleOwner, event);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(Context context) {
            super(context, R.style.__res_0x7f1208c9);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            Window window = getWindow();
            if (window != null) {
                int screenHeight = UIUtils.getScreenHeight(window.getContext());
                if (screenHeight == 0) {
                    screenHeight = -1;
                }
                window.setLayout(-1, screenHeight);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
                window.setStatusBarColor(0);
                window.setGravity(80);
                WindowManager.LayoutParams attributes = window.getAttributes();
                window.getAttributes().gravity = 80;
                window.setAttributes(attributes);
                setBottomSheetView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu));
                View bottomSheetView = getBottomSheetView();
                if (bottomSheetView != null) {
                    bottomSheetView.setBackgroundDrawable(new ColorDrawable(0));
                }
                setCanceledOnTouchOutside(true);
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.v9__res_0x7f0a9185);
                if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, new ACListenerS40S0100000_2(this, 2375));
                }
            }
            BottomSheetBehavior.from(getBottomSheetView()).setPeekHeight(UIUtils.getScreenHeight(getContext()));
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        adapterWidthForPad();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new InnerDialog(contextRequireContext);
    }

    public static final class Companion {
        @JvmStatic
        public static void LIZ(C1830880xdT params) {
            FragmentActivity fragmentActivity;
            FragmentManager supportFragmentManager;
            Intrinsics.checkNotNullParameter(params, "params");
            GroupMsgPublishCheckDialog groupMsgPublishCheckDialog = new GroupMsgPublishCheckDialog();
            Bundle bundle = new Bundle();
            bundle.putString("conversation_id", params.LIZIZ);
            bundle.putString("enter_from", params.LIZJ);
            bundle.putParcelable("group_validate_info", params.LJ);
            groupMsgPublishCheckDialog.setArguments(bundle);
            groupMsgPublishCheckDialog.setMobExt(params.LIZLLL);
            groupMsgPublishCheckDialog.setOnNextListener(new ALambdaS867S0100000_36(params, 271));
            Context context = params.LIZ;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                groupMsgPublishCheckDialog.show(supportFragmentManager, "GroupActiveTagsRulesDialog");
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        String strLJJLIIIJLLLLLLLZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initParams();
        initBlock();
        initView();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("enter_from", "")) == null) {
            string = "";
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String str2 = this.conversationId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conversationId");
            str2 = null;
        }
        C1835340xkf c1835340xkf = new C1835340xkf("im_message_publish_onboarding_page_show", c20433414qfLIZ.LJII(str2), string, "");
        Map<String, String> map = this.mobExt;
        GroupValidateInfoResponse groupValidateInfoResponse = this.response;
        if (groupValidateInfoResponse != null && (strLJJLIIIJLLLLLLLZ = groupValidateInfoResponse.LJJLIIIJLLLLLLLZ()) != null) {
            str = strLJJLIIIJLLLLLLLZ;
        }
        c1835340xkf.LJIIL(str, map);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, C1846880y3H.LIZ)), R.layout.__res_0x7f0d1799, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
