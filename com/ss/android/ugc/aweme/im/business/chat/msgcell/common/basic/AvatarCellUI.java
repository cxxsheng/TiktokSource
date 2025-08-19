package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C05I4;
import X.C1435805cv;
import X.C1725410utM;
import X.C555440Ljf;
import X.C568860MCr;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS640S0100000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.GestureDetectorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarState;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.exview.ImAvatarImageView;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AvatarCellUI extends AbsCellUI<AvatarState> {
    public final Lazy avatarGestureDetector$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 426));
    public ImAvatarImageView mAvatar;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public String getCellType() {
        return "avatar";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c9__res_0x7f0a1942;
    }

    public final ImAvatarImageView getAvatar() {
        ImAvatarImageView imAvatarImageView = this.mAvatar;
        if (imAvatarImageView == null) {
            return null;
        }
        return imAvatarImageView;
    }

    public final GestureDetectorCompat getAvatarGestureDetector() {
        return (GestureDetectorCompat) this.avatarGestureDetector$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ImAvatarImageView imAvatarImageView = this.mAvatar;
        if (imAvatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
            imAvatarImageView = null;
        }
        imAvatarImageView.f13802t = false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public ViewGroup.LayoutParams getLayoutParams() {
        ImAvatarImageView imAvatarImageView = this.mAvatar;
        ImAvatarImageView imAvatarImageView2 = null;
        if (imAvatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
            imAvatarImageView = null;
        }
        Context context = imAvatarImageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZ = C568860MCr.LIZ(context, 36.0d);
        ImAvatarImageView imAvatarImageView3 = this.mAvatar;
        if (imAvatarImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
        } else {
            imAvatarImageView2 = imAvatarImageView3;
        }
        Context context2 = imAvatarImageView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return new LinearLayout.LayoutParams(iLIZ, C568860MCr.LIZ(context2, 36.0d));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        ImAvatarImageView imAvatarImageView = this.mAvatar;
        ImAvatarImageView imAvatarImageView2 = null;
        if (imAvatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
            imAvatarImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(imAvatarImageView, new View.OnLongClickListener() { // from class: X.05Ir
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1372605Ir.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1372605Ir viewOnLongClickListenerC1372605Ir, View view) {
                Function1<Unit, Unit> longClickListener;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1372605Ir.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.bas1.AvatarCellUI$onSetClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_basic_AvatarCellUI$onSetClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                AvatarState mState = viewOnLongClickListenerC1372605Ir.a.getMState();
                if (mState != null && (longClickListener = mState.getLongClickListener()) != null) {
                    longClickListener.invoke(Unit.INSTANCE);
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        if (C1725410utM.LIZ.LIZLLL(true)) {
            ImAvatarImageView imAvatarImageView3 = this.mAvatar;
            if (imAvatarImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
            } else {
                imAvatarImageView2 = imAvatarImageView3;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imAvatarImageView2, new ATListenerS640S0100000_34(this, 14));
            return;
        }
        ImAvatarImageView imAvatarImageView4 = this.mAvatar;
        if (imAvatarImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
        } else {
            imAvatarImageView2 = imAvatarImageView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imAvatarImageView2, new ACListenerS40S0100000_2(this, 2398));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ImAvatarImageView imAvatarImageView = new ImAvatarImageView(context);
        this.mAvatar = imAvatarImageView;
        return imAvatarImageView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AvatarState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(AvatarState state, int i, List<? extends Object> payloads) {
        View view;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getVisibility() == 0) {
            if (state.getUri() != null) {
                ImAvatarImageView imAvatarImageView = this.mAvatar;
                if (imAvatarImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
                    imAvatarImageView = null;
                }
                ImFrescoHelper.LJ(imAvatarImageView, state.getUri(), state.getBlurAvatar(), state.getBlurRadius(), "ImFrescoHelper.bindAvatarWithBlur");
            } else if (state.getResId() != null) {
                ImAvatarImageView imAvatarImageView2 = this.mAvatar;
                if (imAvatarImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
                    imAvatarImageView2 = null;
                }
                C555440Ljf c555440Ljf = new C555440Ljf(imAvatarImageView2);
                c555440Ljf.LIZ.LJ = state.getResId().intValue();
                c555440Ljf.LIZ("cause_BasicViewHolder3");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            } else {
                ImFrescoHelper imFrescoHelper = ImFrescoHelper.LIZ;
                ImAvatarImageView imAvatarImageView3 = this.mAvatar;
                if (imAvatarImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
                    imAvatarImageView3 = null;
                }
                imFrescoHelper.getClass();
                ImFrescoHelper.LJI(imAvatarImageView3, "ImFrescoHelper.bindDefaultAvatar", -1, -1);
            }
            if (state.getShowAiIcon()) {
                ImAvatarImageView imAvatarImageView4 = this.mAvatar;
                if (imAvatarImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
                    imAvatarImageView4 = null;
                }
                imAvatarImageView4.LJIIL(6.5f, 2.0f, true);
            } else {
                ImAvatarImageView imAvatarImageView5 = this.mAvatar;
                if (imAvatarImageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
                    imAvatarImageView5 = null;
                }
                imAvatarImageView5.LJIIL(0.0f, 2.0f, false);
            }
            ImAvatarImageView imAvatarImageView6 = this.mAvatar;
            if (imAvatarImageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatar");
                imAvatarImageView6 = null;
            }
            C1435805cv.LIZJ(imAvatarImageView6, state.getContentDesc());
        }
        getMMyView().setVisibility(state.getVisibility());
        Object parent = getMMyView().getParent();
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            view.setVisibility(state.getVisibility());
        }
    }
}
