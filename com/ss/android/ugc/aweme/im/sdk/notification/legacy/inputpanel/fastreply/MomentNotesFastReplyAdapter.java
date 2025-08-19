package com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply;

import X.C0B7B;
import X.C0UTU;
import X.C1407050mbs;
import X.C1848030y58;
import X.C1848050y5A;
import X.C845930X0i;
import X.InterfaceC1406930mbg;
import X.InterfaceC1828380xZR;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import com.ss.android.ugc.aweme.im.business.notes.MomentBubbleViewLayout;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.InputEditPanel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.usercenter.model.NotesType;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MomentNotesFastReplyAdapter extends C1848050y5A {
    public final IMContact LJIIL;
    public final IImShareCallback LJIILIIL;
    public final C1848030y58 LJIILJJIL;
    public View LJIILL;
    public ImageView LJIILLIIL;
    public EditText LJIIZILJ;
    public TextView LJIJ;
    public MomentBubbleViewLayout LJIJI;
    public ImageView LJIJJ;
    public InputEditPanel LJIJJLI;
    public Function0<Unit> LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;

    @Override // X.C1848050y5A, X.InterfaceC1848130y5I
    public final String LJII() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1b9e;
    }

    public final NotesInfo LJJ() {
        return (NotesInfo) this.LJJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final boolean LJ() {
        if (Intrinsics.areEqual(this.LJJI.getValue(), Boolean.TRUE) && this.LJIILJJIL.LIZ == null) {
            C1407050mbs.LIZIZ.Jc("im");
            return true;
        }
        C1407050mbs.LIZIZ.Qc(this.LJIILJJIL.LIZ);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LJFF(InputEditPanel inputEditPanel) {
        this.LJIJJLI = inputEditPanel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LJIIIIZZ(Function0<Unit> function0) {
        this.LJIL = function0;
    }

    @Override // X.C1848050y5A, com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LJIIJJI(FragmentActivity fragmentActivity) {
        InterfaceC1406930mbg interfaceC1406930mbg;
        super.LJIIJJI(fragmentActivity);
        MomentBubbleViewLayout momentBubbleViewLayout = this.LJIJI;
        if (momentBubbleViewLayout != null && (interfaceC1406930mbg = momentBubbleViewLayout.z) != null) {
            interfaceC1406930mbg.unBind();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LJIJ(FragmentActivity fragmentActivity) {
        LiveData<C0UTU> liveData;
        if (fragmentActivity != null && (liveData = this.LJIILJJIL.LJII) != null) {
            liveData.observe(fragmentActivity, new C0B7B(new ALambdaS913S0100000_29(this, 375)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter
    public final void LJIJJLI(View view) {
        ImageView imageViewLJ;
        EditText editTextLIZLLL;
        Context context;
        Integer notesType;
        String text;
        boolean hasDigg;
        int i;
        Long createTime;
        MomentBubbleViewLayout momentBubbleViewLayout;
        EditText editText;
        ImageView imageView;
        InterfaceC1828380xZR iInputPanelView;
        InterfaceC1828380xZR iInputPanelView2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJIJJLI(view);
        InputEditPanel inputEditPanel = this.LJIJJLI;
        String strPc = null;
        Context context2 = null;
        strPc = null;
        if (inputEditPanel != null && (iInputPanelView2 = inputEditPanel.getIInputPanelView()) != null) {
            imageViewLJ = iInputPanelView2.LJ();
        } else {
            imageViewLJ = null;
        }
        this.LJIILLIIL = imageViewLJ;
        InputEditPanel inputEditPanel2 = this.LJIJJLI;
        if (inputEditPanel2 != null && (iInputPanelView = inputEditPanel2.getIInputPanelView()) != null) {
            editTextLIZLLL = iInputPanelView.LIZLLL();
        } else {
            editTextLIZLLL = null;
        }
        this.LJIIZILJ = editTextLIZLLL;
        this.LJIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rif);
        this.LJIJI = (MomentBubbleViewLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rid);
        this.LJIJJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_o_res_0x7f0a4cc5);
        if (TiktokSkinHelper.isNightMode() && (imageView = this.LJIJJ) != null) {
            imageView.setImageResource(R.drawable.im_icon_dialog_close_night);
        }
        this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rig);
        ImageView imageView2 = this.LJIJJ;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS43S0100000_6(this, 509));
        }
        ImageView imageView3 = this.LJIILLIIL;
        if (imageView3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, imageView3, new ALambdaS920S0100000_36(this, 333));
        }
        View view2 = this.LJIILL;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04jY
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1222104jY.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1222104jY viewOnClickListenerC1222104jY, View view3) {
                    String simpleName;
                    viewOnClickListenerC1222104jY.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1222104jY.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.inp3.fastreply.MomentNotesFastReplyAdapter$initListener$3", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_inputpanel_fastreply_MomentNotesFastReplyAdapter$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        String editHintStr = this.LJIILJJIL.LIZIZ.getEditHintStr();
        EditText editText2 = this.LJIIZILJ;
        if (editText2 != null) {
            context = editText2.getContext();
        } else {
            context = null;
        }
        String strLIZJ = C845930X0i.LIZJ(this.LJIIZILJ, editHintStr, (ScreenUtils.getScreenWidth2(context) - DuxUnitExtensionKt.LJIIIIZZ(28)) - DuxUnitExtensionKt.LJIIIIZZ(118), 1, true);
        if (!Intrinsics.areEqual(editHintStr, strLIZJ) && (editText = this.LJIIZILJ) != null) {
            editText.setHint(strLIZJ);
        }
        NotesInfo notesInfoLJJ = LJJ();
        if (notesInfoLJJ != null) {
            notesType = notesInfoLJJ.getNotesType();
        } else {
            notesType = null;
        }
        int value = NotesType.TYPE_AUDIO.getValue();
        if (notesType != null && notesType.intValue() == value) {
            NotesInfo notesInfoLJJ2 = LJJ();
            if (notesInfoLJJ2 != null && (momentBubbleViewLayout = this.LJIJI) != null) {
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(momentBubbleViewLayout, R.id._43h_res_0x7f0ac94c);
                C1407050mbs c1407050mbs = C1407050mbs.LIZIZ;
                Context context3 = momentBubbleViewLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                InterfaceC1406930mbg interfaceC1406930mbgFc = c1407050mbs.Fc(viewStub, context3);
                interfaceC1406930mbgFc.LIZ(notesInfoLJJ2);
                momentBubbleViewLayout.z = interfaceC1406930mbgFc;
            }
        } else {
            MomentBubbleViewLayout momentBubbleViewLayout2 = this.LJIJI;
            if (momentBubbleViewLayout2 != null) {
                NotesInfo notesInfoLJJ3 = LJJ();
                if (notesInfoLJJ3 != null) {
                    text = notesInfoLJJ3.getText();
                } else {
                    text = null;
                }
                momentBubbleViewLayout2.LIZ(text);
            }
        }
        TextView textView = this.LJIJ;
        if (textView != null) {
            NotesInfo notesInfoLJJ4 = LJJ();
            if (notesInfoLJJ4 != null && (createTime = notesInfoLJJ4.getCreateTime()) != null) {
                long jLongValue = createTime.longValue();
                C1407050mbs c1407050mbs2 = C1407050mbs.LIZIZ;
                TextView textView2 = this.LJIJ;
                if (textView2 != null) {
                    context2 = textView2.getContext();
                }
                strPc = c1407050mbs2.Pc(jLongValue * 1000, context2);
            }
            textView.setText(strPc);
        }
        NotesInfo notesInfoLJJ5 = LJJ();
        if (notesInfoLJJ5 != null) {
            hasDigg = notesInfoLJJ5.getHasDigg();
        } else {
            hasDigg = false;
        }
        ImageView imageView4 = this.LJIILLIIL;
        if (imageView4 != null) {
            if (hasDigg) {
                i = R.drawable.im_ic_s_s_heart;
            } else {
                i = R.drawable.im_ic_s_s_heart_before;
            }
            imageView4.setImageResource(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentNotesFastReplyAdapter(C1848030y58 replyParams, IMContact receiver, IImShareCallback iImShareCallback) {
        super(replyParams, receiver, iImShareCallback);
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        this.LJIIL = receiver;
        this.LJIILIIL = iImShareCallback;
        this.LJIILJJIL = replyParams;
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 666));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 427));
    }
}
