package com.ss.android.ugc.aweme.im.sdk.notification.bean.guide;

import X.C08U7;
import X.C15H0;
import X.C15HC;
import X.C15HE;
import X.C15HF;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20534815Gt;
import X.InterfaceC20534715Gs;
import X.InterfaceC20535215Gx;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS79S0100000_42;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentHeaderView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.SimplePairImageView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.AbsPushGuideHeaderBinder;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.CommonBinderKt;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PushGuideDialogFragmentV2 extends ImHintDialogFragment implements InterfaceC20534715Gs {
    public static final C20534815Gt Companion = new Object() { // from class: X.15Gt
    };
    public boolean clickOpen;
    public String closeMethod;
    public Function1<? super String, Unit> doActionAfterCancel;
    public PushGuideDialogFragmentHeaderView headerView;
    public boolean isConfirmType;
    public C15H0 jumpToOtherPage;
    public C08U7 mAdapter;
    public DuxImageView mCloseBtn;
    public ConstraintLayout mLayoutContent;
    public DmtTextView mPushCancelBtn;
    public DmtTextView mPushConfirmBtn;
    public DmtTextView mPushHint;
    public RecyclerView mRecyclerView;
    public String permissionScene;
    public PushGuideMessage pushGuideMessage;
    public final Lazy useNewStyle$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/notification/bean/guide/PushGuideDialogFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PushGuideDialogFragmentV2";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    private final InterfaceC20535215Gx getHeaderViewCallback() {
        return new InterfaceC20535215Gx() { // from class: X.15Gw
            @Override // X.InterfaceC20535215Gx
            public final void LIZ(int i, String confirmBtnText) {
                C08U7 c08u7;
                Intrinsics.checkNotNullParameter(confirmBtnText, "confirmBtnText");
                if (i > -1 && (c08u7 = this.LIZ.mAdapter) != null) {
                    c08u7.notifyItemChanged(i, 0);
                }
                C15HG.LIZJ(this.LIZ.permissionScene);
            }
        };
    }

    private final boolean getUseNewStyle() {
        return ((Boolean) this.useNewStyle$delegate.getValue()).booleanValue();
    }

    public PushGuideDialogFragmentV2() {
        this.isConfirmType = true;
        this.pushGuideMessage = new PushGuideMessage();
        this.permissionScene = "";
        this.useNewStyle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 372));
    }

    public final void cancelDialog(String str) {
        this.closeMethod = str;
        dismissAllowingStateLoss();
    }

    @Override // X.InterfaceC20534715Gs
    public void doActionAfterCancel(Function1<? super String, Unit> onCancelAction) {
        Intrinsics.checkNotNullParameter(onCancelAction, "onCancelAction");
        this.doActionAfterCancel = onCancelAction;
    }

    @Override // X.InterfaceC20534715Gs
    public void setClickToJump(C15H0 jump) {
        Intrinsics.checkNotNullParameter(jump, "jump");
        this.jumpToOtherPage = jump;
    }

    private final void setShadow(View view) {
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                view.setOutlineSpotShadowColor(ResUtilKt.getColor(R.color.__res_0x7f0601a9));
            } else {
                view.setElevation(2.0f);
            }
        }
    }

    public final Map<String, Integer> getPushGuideActions(int i) {
        PushGuideSelection pushGuideSelection;
        List<PushGuideSelection> selections = this.pushGuideMessage.getSelections();
        if (selections != null && (pushGuideSelection = selections.get(i)) != null) {
            return pushGuideSelection.getActionMapCompat();
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (getUseNewStyle() && !this.clickOpen && (function1 = this.doActionAfterCancel) != null) {
            String str = this.closeMethod;
            if (str == null) {
                str = "click_empty";
            }
            function1.invoke(str);
        }
    }

    public final void logConfirmEvent(int i) {
        String str;
        List<PushGuideSelection> selections = this.pushGuideMessage.getSelections();
        if (selections != null && !selections.isEmpty()) {
            String selectionType = selections.get(i).getSelectionType();
            if (Intrinsics.areEqual(selectionType, "only_message")) {
                str = "im_push";
            } else if (!Intrinsics.areEqual(selectionType, "all")) {
                return;
            } else {
                str = "all_push";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("label", str);
            c1849320y7D.LJJIFFI("to_status", "on");
            C1866710yZG.LJFF("notification_switch", c1849320y7D.builder());
        }
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [X.15FB] */
    private final void initView(View view) throws Throwable {
        String rightBtnText;
        PushGuideSelection pushGuideSelection;
        List<PushGuideSelection> selections;
        int i;
        C15HE c15hc;
        if (view != null) {
            this.mRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u91);
            this.mLayoutContent = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
            this.mCloseBtn = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab);
            final PushGuideDialogFragmentHeaderView pushGuideDialogFragmentHeaderView = (PushGuideDialogFragmentHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u86);
            this.headerView = pushGuideDialogFragmentHeaderView;
            if (pushGuideDialogFragmentHeaderView != null) {
                String permissionScene = this.permissionScene;
                boolean useNewStyle = getUseNewStyle();
                PushGuideMessage pushGuideMessage = this.pushGuideMessage;
                InterfaceC20535215Gx headerViewCallback = getHeaderViewCallback();
                Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
                Intrinsics.checkNotNullParameter(pushGuideMessage, "pushGuideMessage");
                Intrinsics.checkNotNullParameter(headerViewCallback, "headerViewCallback");
                pushGuideDialogFragmentHeaderView.b = useNewStyle;
                pushGuideDialogFragmentHeaderView.c = pushGuideMessage;
                pushGuideDialogFragmentHeaderView.f = headerViewCallback;
                List<PushGuideHeaderContentModel> headerContentModels = pushGuideMessage.getHeaderContentModels();
                if (headerContentModels == null) {
                    headerContentModels = CollectionsKt__CollectionsKt.emptyList();
                }
                pushGuideDialogFragmentHeaderView.d = headerContentModels;
                pushGuideDialogFragmentHeaderView.e = permissionScene;
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(pushGuideDialogFragmentHeaderView.getContext());
                if (pushGuideDialogFragmentHeaderView.b) {
                    i = R.layout.__res_0x7f0d1b8a;
                } else {
                    i = R.layout.__res_0x7f0d1b89;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, pushGuideDialogFragmentHeaderView, true);
                final ?? r2 = new C15HF() { // from class: X.15FB
                    @Override // X.C15HF
                    public final String LJII() {
                        return pushGuideDialogFragmentHeaderView.e;
                    }

                    @Override // X.C15HF
                    public final PushGuideMessage LIZIZ() {
                        PushGuideMessage pushGuideMessage2 = pushGuideDialogFragmentHeaderView.c;
                        if (pushGuideMessage2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pushGuideMessage");
                            return null;
                        }
                        return pushGuideMessage2;
                    }

                    @Override // X.C15HF
                    public final PushGuideHeaderContentModel LJIIIIZZ(String type) {
                        Object next;
                        Intrinsics.checkNotNullParameter(type, "type");
                        Iterator<T> it = pushGuideDialogFragmentHeaderView.d.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((PushGuideHeaderContentModel) next).getSelectionType(), type)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        PushGuideHeaderContentModel pushGuideHeaderContentModel = (PushGuideHeaderContentModel) next;
                        if (pushGuideHeaderContentModel == null) {
                            PushGuideHeaderContentModel.Companion.getClass();
                            return C20527815Eb.LIZ();
                        }
                        return pushGuideHeaderContentModel;
                    }
                };
                if (Intrinsics.areEqual(pushGuideDialogFragmentHeaderView.e, "after_share_im")) {
                    c15hc = new C15HC(pushGuideDialogFragmentHeaderView, r2) { // from class: X.15HD
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(pushGuideDialogFragmentHeaderView, r2);
                            Intrinsics.checkNotNullParameter(pushGuideDialogFragmentHeaderView, "contentView");
                            Intrinsics.checkNotNullParameter(r2, "headerContext");
                        }

                        @Override // X.C15HC, X.C15HE
                        public final AbsPushGuideHeaderBinder LIZIZ(String type, final PushGuideDialogFragmentHeaderView contentView, final C15FB context) {
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(contentView, "contentView");
                            Intrinsics.checkNotNullParameter(context, "context");
                            if (Intrinsics.areEqual(type, "only_friend")) {
                                return new C15HB(this, contentView, context) { // from class: X.15I9
                                    public final /* synthetic */ C15HD LJIIJ;

                                    @Override // X.C15HB, com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.header.AbsPushGuideHeaderBinder
                                    public final void LJFF(int i2) {
                                        SmartImageView smartImageViewLIZIZ;
                                        boolean z;
                                        if (((Boolean) this.LJIIJ.LIZIZ.getValue()).booleanValue()) {
                                            LJI();
                                        }
                                        PushGuideHeaderContentModel pushGuideHeaderContentModelLJIIIIZZ = this.LIZIZ.LJIIIIZZ("only_friend");
                                        DmtTextView dmtTextViewLJ = LJ();
                                        if (dmtTextViewLJ != null) {
                                            dmtTextViewLJ.setText(pushGuideHeaderContentModelLJIIIIZZ.getTitle());
                                        }
                                        DmtTextView dmtTextViewLIZLLL = LIZLLL();
                                        if (dmtTextViewLIZLLL != null) {
                                            dmtTextViewLIZLLL.setText(pushGuideHeaderContentModelLJIIIIZZ.getContent());
                                        }
                                        SimplePairImageView simplePairImageViewLIZJ = LIZJ();
                                        if (simplePairImageViewLIZJ != null) {
                                            simplePairImageViewLIZJ.LIZ(CommonBinderKt.LIZJ);
                                        }
                                        SmartImageView smartImageViewLIZIZ2 = LIZIZ();
                                        if (smartImageViewLIZIZ2 != null) {
                                            smartImageViewLIZIZ2.setPadding(0, 0, 0, 0);
                                            smartImageViewLIZIZ2.setBackground(null);
                                        }
                                        if (((Boolean) this.LJIIJ.LIZIZ.getValue()).booleanValue()) {
                                            smartImageViewLIZIZ = LIZIZ();
                                        } else {
                                            smartImageViewLIZIZ = (SmartImageView) this.LJII.getValue();
                                        }
                                        if (pushGuideHeaderContentModelLJIIIIZZ.isFromConversation() && smartImageViewLIZIZ != null) {
                                            ViewGroup.LayoutParams layoutParams = smartImageViewLIZIZ.getLayoutParams();
                                            if (layoutParams != null) {
                                                layoutParams.width = DuxUnitExtensionKt.LJIIIIZZ(48);
                                                layoutParams.height = DuxUnitExtensionKt.LJIIIIZZ(48);
                                            }
                                            if (smartImageViewLIZIZ != null) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageViewLIZIZ, layoutParams);
                                            }
                                        }
                                        String avatarUrl = pushGuideHeaderContentModelLJIIIIZZ.getAvatarUrl();
                                        if (avatarUrl != null && avatarUrl.length() != 0) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (z) {
                                            if (smartImageViewLIZIZ != null) {
                                                smartImageViewLIZIZ.setImageDrawable(ContextCompat.getDrawable(this.LIZ.getContext(), R.drawable.__res_0x7f082893));
                                                return;
                                            }
                                            return;
                                        }
                                        if (pushGuideHeaderContentModelLJIIIIZZ.isFromConversation()) {
                                            if (smartImageViewLIZIZ == null) {
                                                return;
                                            }
                                            GenericDraweeHierarchy hierarchy = smartImageViewLIZIZ.getHierarchy();
                                            if (hierarchy != null) {
                                                RoundingParams roundingParams = new RoundingParams();
                                                roundingParams.setRoundAsCircle(false);
                                                hierarchy.setRoundingParams(roundingParams);
                                            }
                                        } else if (smartImageViewLIZIZ == null) {
                                            return;
                                        }
                                        LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load((Object) pushGuideHeaderContentModelLJIIIIZZ.getAvatarUrl());
                                        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LIZLLL(C10K4.LIZ(100));
                                        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.LJIJI = R.drawable.__res_0x7f082893;
                                        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.into(smartImageViewLIZIZ);
                                        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.display();
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(contentView, context);
                                        Intrinsics.checkNotNullParameter(contentView, "contentView");
                                        Intrinsics.checkNotNullParameter(context, "headerContext");
                                        this.LJIIJ = this;
                                    }
                                };
                            }
                            if (((Boolean) this.LIZIZ.getValue()).booleanValue()) {
                                return CommonBinderKt.LIZ(type, contentView, context);
                            }
                            return super.LIZIZ(type, contentView, context);
                        }
                    };
                } else if (!Intrinsics.areEqual(pushGuideDialogFragmentHeaderView.e, "back_to_message_tab_from_chat") && pushGuideDialogFragmentHeaderView.b) {
                    c15hc = new C15HE(pushGuideDialogFragmentHeaderView, r2) { // from class: X.15H1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(pushGuideDialogFragmentHeaderView, r2);
                            Intrinsics.checkNotNullParameter(pushGuideDialogFragmentHeaderView, "contentView");
                            Intrinsics.checkNotNullParameter(r2, "headerContext");
                        }
                    };
                } else {
                    c15hc = new C15HC(pushGuideDialogFragmentHeaderView, r2);
                }
                pushGuideDialogFragmentHeaderView.g = c15hc;
            }
            PushGuideDialogFragmentHeaderView pushGuideDialogFragmentHeaderView2 = this.headerView;
            if (pushGuideDialogFragmentHeaderView2 != null) {
                this.mAdapter = new C08U7(pushGuideDialogFragmentHeaderView2, getUseNewStyle());
            }
            this.mPushCancelBtn = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb8);
            this.mPushConfirmBtn = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sb__res_0x7f0a7949);
            C08U7 c08u7 = this.mAdapter;
            if (c08u7 != null && (selections = this.pushGuideMessage.getSelections()) != null) {
                boolean z = false;
                for (PushGuideSelection pushGuideSelection2 : selections) {
                    if (pushGuideSelection2.getSelected() == 1) {
                        if (z) {
                            pushGuideSelection2.setSelected(0);
                        }
                        z = true;
                    }
                }
                c08u7.c = selections;
                c08u7.notifyDataSetChanged();
            }
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
            }
            RecyclerView recyclerView2 = this.mRecyclerView;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(this.mAdapter);
            }
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u8__res_0x7f0a8b0e);
            this.mPushHint = dmtTextView;
            if (dmtTextView != null) {
                dmtTextView.setText(this.pushGuideMessage.getSelectionTitle());
            }
            DmtTextView dmtTextView2 = this.mPushConfirmBtn;
            if (dmtTextView2 != null) {
                if (getUseNewStyle()) {
                    List<PushGuideSelection> selections2 = this.pushGuideMessage.getSelections();
                    if (selections2 != null && (pushGuideSelection = selections2.get(0)) != null) {
                        rightBtnText = pushGuideSelection.getConfirmBtnText();
                    } else {
                        rightBtnText = null;
                    }
                } else {
                    rightBtnText = this.pushGuideMessage.getRightBtnText();
                }
                dmtTextView2.setText(rightBtnText);
            }
            DmtTextView dmtTextView3 = this.mPushCancelBtn;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(this.pushGuideMessage.getLeftBtnText());
            }
            DmtTextView dmtTextView4 = this.mPushCancelBtn;
            if (dmtTextView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS40S0100000_2(this, 2833));
            }
            DmtTextView dmtTextView5 = this.mPushConfirmBtn;
            if (dmtTextView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS79S0100000_42(this, 35));
            }
            DuxImageView duxImageView = this.mCloseBtn;
            if (duxImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 2834));
            }
            setShadow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k8d));
            setShadow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ohf));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PushGuideDialogFragmentV2(PushGuideMessage pushGuideMessage, String permissionScene) {
        this();
        Intrinsics.checkNotNullParameter(pushGuideMessage, "pushGuideMessage");
        Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
        this.pushGuideMessage = pushGuideMessage;
        this.permissionScene = permissionScene;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (getUseNewStyle()) {
            i = R.layout.__res_0x7f0d1b8d;
        } else {
            i = R.layout.__res_0x7f0d1b8c;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }
}
