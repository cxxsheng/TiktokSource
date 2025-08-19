package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit;

import X.AbstractC678040Qbv;
import X.C0XNL;
import X.C1362400lRr;
import X.C1832910xgk;
import X.C1832960xgp;
import X.C397450FbQ;
import X.C817760Vvn;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS515S0100000_36;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingDialog;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.SelectValueBottomDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class GroupSettingDialog extends AbstractC678040Qbv {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public int f;
    public FragmentManager g;
    public Disposable h;

    /* JADX WARN: Multi-variable type inference failed */
    public GroupSettingDialog() {
        this(null, 0 == true ? 1 : 0, 7, 0);
    }

    public GroupSettingDialog(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    private final LinearLayout getSubMenuContainer() {
        return (LinearLayout) this.e.getValue();
    }

    public final DmtTextView getHintTitleTv() {
        return (DmtTextView) this.b.getValue();
    }

    public final LinearLayout getRootLayout() {
        return (LinearLayout) this.d.getValue();
    }

    public final DmtTextView getSelectedValueTextView() {
        return (DmtTextView) this.c.getValue();
    }

    public final DmtTextView getTitleTv() {
        return (DmtTextView) this.a.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void setFragmentManager(FragmentManager fragmentManager) {
        this.g = fragmentManager;
    }

    public final void setTitleText(String str) {
        getTitleTv().setText(str);
    }

    @Override // X.AbstractC678040Qbv, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.GroupSettingDialog", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_entrylimit_GroupSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void H1(C1832960xgp c1832960xgp, C397450FbQ c397450FbQ) {
        if (c397450FbQ == null) {
            return;
        }
        getSelectedValueTextView().setText(c397450FbQ.LIZIZ());
    }

    public GroupSettingDialog(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 375));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 371));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 373));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 372));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 374));
        this.f = -1;
        View.inflate(context, R.layout.__res_0x7f0d18b8, this);
    }

    public /* synthetic */ GroupSettingDialog(Context context, AttributeSet attributeSet, int i, int i2) {
        this((i & 1) != 0 ? null : context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // X.AbstractC678040Qbv
    public void D1(final C1832960xgp currentMenu, final String conversationId, final Function3<? super C1832960xgp, ? super String, ? super Function0<Unit>, Unit> valueModifyListener, final Function1<? super String, String> currentValueProvider, final Function0<String> limitJsonStringProvider) {
        C397450FbQ c397450FbQ;
        String strLIZJ;
        String strLIZJ2;
        Intrinsics.checkNotNullParameter(currentMenu, "currentMenu");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(valueModifyListener, "valueModifyListener");
        Intrinsics.checkNotNullParameter(currentValueProvider, "currentValueProvider");
        Intrinsics.checkNotNullParameter(limitJsonStringProvider, "limitJsonStringProvider");
        getTitleTv().setText(currentMenu.LJI());
        getHintTitleTv().setText(currentMenu.LIZLLL());
        String strLJ = currentMenu.LJ();
        String str = "";
        if (strLJ == null) {
            strLJ = "";
        }
        String strInvoke = currentValueProvider.invoke(strLJ);
        List<C397450FbQ> listLJIIIIZZ = currentMenu.LJIIIIZZ();
        C397450FbQ c397450FbQ2 = null;
        if (listLJIIIIZZ != null) {
            int i = 0;
            for (Object obj : listLJIIIIZZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C397450FbQ c397450FbQ3 = (C397450FbQ) obj;
                if (c397450FbQ3 != null) {
                    strLIZJ2 = c397450FbQ3.LIZJ();
                } else {
                    strLIZJ2 = null;
                }
                if (Intrinsics.areEqual(strLIZJ2, strInvoke)) {
                    this.f = i;
                }
                i = i2;
            }
        }
        if (this.f != -1) {
            List<C397450FbQ> listLJIIIIZZ2 = currentMenu.LJIIIIZZ();
            if (listLJIIIIZZ2 != null) {
                c397450FbQ2 = listLJIIIIZZ2.get(this.f);
            }
            H1(currentMenu, c397450FbQ2);
            List<C397450FbQ> listLJIIIIZZ3 = currentMenu.LJIIIIZZ();
            if (listLJIIIIZZ3 != null && (c397450FbQ = listLJIIIIZZ3.get(this.f)) != null && (strLIZJ = c397450FbQ.LIZJ()) != null) {
                str = strLIZJ;
            }
            E1(currentMenu, valueModifyListener, currentValueProvider, limitJsonStringProvider, str, conversationId);
        } else {
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "the currentSelectedPosition is -1", null);
        }
        IMViewExtKt.LJIIIIZZ(getSelectedValueTextView(), 0);
        final List<C397450FbQ> listLJIIIIZZ4 = currentMenu.LJIIIIZZ();
        if (listLJIIIIZZ4 == null) {
            return;
        }
        LinearLayout rootLayout = getRootLayout();
        Intrinsics.checkNotNullExpressionValue(rootLayout, "<get-rootLayout>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootLayout, new View.OnClickListener() { // from class: X.0FbN
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC397420FbN.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC397420FbN viewOnClickListenerC397420FbN, View view) {
                FragmentManager supportFragmentManager;
                FragmentActivity fragmentActivity;
                viewOnClickListenerC397420FbN.getClass();
                String simpleName = null;
                if (!C1373505Ja.LIZIZ(view, 1200)) {
                    Intrinsics.checkNotNull(view);
                    GroupSettingDialog groupSettingDialog = viewOnClickListenerC397420FbN.a;
                    if (groupSettingDialog.g == null) {
                        Context context = groupSettingDialog.getContext();
                        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                        } else {
                            supportFragmentManager = null;
                        }
                        groupSettingDialog.g = supportFragmentManager;
                    }
                    C1455505g6 c1455505g6 = SelectValueBottomDialog.Companion;
                    List<C397450FbQ> listLJIIIIZZ5 = currentMenu.LJIIIIZZ();
                    GroupSettingDialog groupSettingDialog2 = viewOnClickListenerC397420FbN.a;
                    FragmentManager fragmentManager = groupSettingDialog2.g;
                    int i3 = groupSettingDialog2.f;
                    String strLJI = currentMenu.LJI();
                    final GroupSettingDialog groupSettingDialog3 = viewOnClickListenerC397420FbN.a;
                    final List list = listLJIIIIZZ4;
                    final C1832960xgp c1832960xgp = currentMenu;
                    final String str2 = conversationId;
                    final Function1 function1 = currentValueProvider;
                    final Function0 function0 = limitJsonStringProvider;
                    final Function3 function3 = valueModifyListener;
                    Function1<Integer, Unit> function12 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingDialog$bindData$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
                        /* JADX WARN: Removed duplicated region for block: B:40:0x00b0  */
                        /* JADX WARN: Removed duplicated region for block: B:44:0x00c1 A[Catch: all -> 0x00c6, TRY_LEAVE, TryCatch #0 {all -> 0x00c6, blocks: (B:42:0x00b9, B:44:0x00c1), top: B:60:0x00b9 }] */
                        /* JADX WARN: Removed duplicated region for block: B:47:0x00ef  */
                        /* JADX WARN: Removed duplicated region for block: B:51:0x00fa  */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
                        /* JADX WARN: Removed duplicated region for block: B:58:0x012c  */
                        @Override // kotlin.jvm.functions.Function1
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Integer r19) {
                            /*
                                Method dump skipped, instructions count: 329
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.entrylimit.GroupSettingDialog$bindData$2$1.invoke(java.lang.Object):java.lang.Object");
                        }
                    };
                    c1455505g6.getClass();
                    C1455505g6.LIZ(listLJIIIIZZ5, fragmentManager, i3, strLJI, function12);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC397420FbN.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.GroupSettingDialog$bindData$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_entrylimit_GroupSettingDialog$bindData$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void E1(C1832960xgp c1832960xgp, Function3<? super C1832960xgp, ? super String, ? super Function0<Unit>, Unit> valueModifyListener, Function1<? super String, String> currentValueProvider, Function0<String> limitJsonStringProvider, String str, String str2) {
        boolean z;
        Object next;
        boolean zAreEqual;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getSubMenuContainer());
        getSubMenuContainer().setVisibility(8);
        List<C1832960xgp> listLIZJ = c1832960xgp.LIZJ();
        if (listLIZJ == null || listLIZJ.isEmpty()) {
            return;
        }
        Iterator<T> it = listLIZJ.iterator();
        while (true) {
            z = true;
            if (it.hasNext()) {
                next = it.next();
                C1832960xgp c1832960xgp2 = (C1832960xgp) next;
                if (Intrinsics.areEqual(c1832960xgp2.LJ(), "remove_not_renew_vip_user") && C1832910xgk.LIZJ(c1832960xgp2) == 2) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1832960xgp c1832960xgp3 = (C1832960xgp) next;
        if (c1832960xgp3 != null) {
            List<String> listLJIIL = c1832960xgp3.LJIIL();
            if (listLJIIL == null || !CollectionsKt___CollectionsKt.contains(listLJIIL, str)) {
                z = false;
            }
            if (z) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1362400lRr c1362400lRr = new C1362400lRr(context);
                Intrinsics.checkNotNullParameter(valueModifyListener, "valueModifyListener");
                Intrinsics.checkNotNullParameter(currentValueProvider, "currentValueProvider");
                Intrinsics.checkNotNullParameter(limitJsonStringProvider, "limitJsonStringProvider");
                c1362400lRr.d = c1832960xgp3;
                c1362400lRr.h = str2;
                c1362400lRr.e = valueModifyListener;
                c1362400lRr.f = limitJsonStringProvider;
                AppCompatTextView appCompatTextView = c1362400lRr.a;
                String strLJI = c1832960xgp3.LJI();
                if (strLJI == null) {
                    strLJI = C817760Vvn.LJFF(R.string.__res_0x7f113b80);
                }
                appCompatTextView.setText(strLJI);
                AppCompatImageView questionIconView = c1362400lRr.b;
                Intrinsics.checkNotNullExpressionValue(questionIconView, "questionIconView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(questionIconView, new ACListenerS42S0100000_4(c1832960xgp3, 351));
                String strLJ = c1832960xgp3.LJ();
                if (strLJ == null) {
                    strLJ = "";
                }
                String strInvoke = currentValueProvider.invoke(strLJ);
                SwitchCompat switchCompat = c1362400lRr.c;
                if (strInvoke != null) {
                    zAreEqual = Intrinsics.areEqual(strInvoke, ProfileManager.VERSION);
                } else {
                    zAreEqual = Intrinsics.areEqual(c1832960xgp3.LIZIZ(), ProfileManager.VERSION);
                }
                switchCompat.setChecked(zAreEqual);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(c1362400lRr.c, c1362400lRr.i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1362400lRr, new View.OnClickListener() { // from class: X.04jT
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1221604jT.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1221604jT viewOnClickListenerC1221604jT, View view) {
                        String simpleName;
                        viewOnClickListenerC1221604jT.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1221604jT.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.ui.entrylimit.AutoRemoveExpiredVipSwitchView$setup$2", "com_ss_android_ugc_aweme_im_group_impl_business_setting_ui_entrylimit_AutoRemoveExpiredVipSwitchView$setup$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                getSubMenuContainer().addView(c1362400lRr);
            } else if (Intrinsics.areEqual(c1832960xgp3.LIZ(), ProfileManager.VERSION)) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reset ");
                sb.append(c1832960xgp3.LJ());
                sb.append("'s value to default: ");
                sb.append(c1832960xgp3.LIZIZ());
                sb.append(" due to menu becomes invisible");
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                valueModifyListener.invoke(c1832960xgp3, "0", new AObjectS515S0100000_36(c1832960xgp3, 0));
            } else {
                IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("do nothing, the ");
                sb2.append(c1832960xgp3.LJ());
                sb2.append("'s value is ");
                sb2.append(c1832960xgp3.LIZ());
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            }
        }
        if (getSubMenuContainer().getChildCount() > 0) {
            getSubMenuContainer().setVisibility(0);
        }
    }
}
